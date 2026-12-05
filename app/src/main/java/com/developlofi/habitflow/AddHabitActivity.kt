package com.developlofi.habitflow

import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TimePicker
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.developlofi.habitflow.data.Habit
import com.developlofi.habitflow.data.HabitDatabase
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch
import java.util.Calendar

class AddHabitActivity : AppCompatActivity() {

    private lateinit var etHabitName: TextInputEditText
    private lateinit var etDescription: TextInputEditText
    private lateinit var spinnerCategory: Spinner
    private lateinit var spinnerFrequency: Spinner
    private lateinit var btnReminder: Button

    private var reminderTime = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_habit)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etHabitName = findViewById(R.id.etHabitName)
        etDescription = findViewById(R.id.etDescription)
        spinnerCategory = findViewById(R.id.spinnerCategory)
        spinnerFrequency = findViewById(R.id.spinnerFrequency)
        btnReminder = findViewById(R.id.btnReminder)

        val btnSave = findViewById<Button>(R.id.btnSaveHabit)
        val btnCancel = findViewById<Button>(R.id.btnCancelHabit)

        setupSpinners()

        btnReminder.setOnClickListener {
            showReminderPicker()
        }

        btnSave.setOnClickListener {
            saveHabit()
        }

        btnCancel.setOnClickListener {
            finish()
        }
    }

    private fun setupSpinners(){
        val categories = listOf(
            "Health",
            "Fitness",
            "Study",
            "Productivity",
            "Mindfulness",
            "Personal"
        )

        val frequencies = listOf(
            "Everyday",
            "Weekdays",
            "Weekends"
        )

        spinnerCategory.adapter = ArrayAdapter(this,android.R.layout.simple_spinner_dropdown_item,categories)

        spinnerFrequency.adapter = ArrayAdapter(this,android.R.layout.simple_spinner_dropdown_item,frequencies)


    }

    private fun showReminderPicker(){
        val calendar = Calendar.getInstance()

        TimePickerDialog(
            this,
            {_,hour,minute ->
                reminderTime = String.format(
                    java.util.Locale.getDefault(),
                    "%02d:%02d",
                    hour,
                    minute
                )
                btnReminder.text = "Reminder: $reminderTime"
            },
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            false
        ).show()
    }

    private fun saveHabit(){
        val name = etHabitName.text.toString().trim()
        val description = etDescription.text.toString().trim()

        if(name.isEmpty()){
            etHabitName.error = "Please enter a habit name"
            etHabitName.requestFocus()
            return
        }

        val habit = Habit(
            name = name,
            description = description,
            category = spinnerCategory.selectedItem.toString(),
            frequency = spinnerFrequency.selectedItem.toString(),
            selectedDays = "",
            reminderTime = reminderTime
        )

        val database = HabitDatabase.getDatabase(this)

        lifecycleScope.launch {
            try {
                database.habitDao().insertHabit(habit)

                Toast.makeText(this@AddHabitActivity,"Habit added successfully!", Toast.LENGTH_SHORT).show()
                finish()
            }catch (e: Exception){
                Toast.makeText(this@AddHabitActivity,"Unable to save habit: ${e.localizedMessage}",
                    Toast.LENGTH_SHORT).show()
            }
        }
    }
}