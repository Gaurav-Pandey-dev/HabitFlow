package com.developlofi.habitflow

import android.app.AlertDialog
import android.content.Intent
import android.icu.util.Calendar
import android.os.Bundle
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.developlofi.habitflow.data.Habit
import com.developlofi.habitflow.data.HabitDatabase
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var habitAdapter: HabitAdapter

    private lateinit var tvProgressCount: TextView
    private lateinit var tvProgressMessage: TextView
    private lateinit var tvHabitTotal: TextView
    private lateinit var tvEmptyHabits: TextView
    private lateinit var dailyProgress: ProgressBar

    private var currentHabits = listOf<Habit>()
    private val completedIds = mutableSetOf<Int>()

    private val database by lazy{
        HabitDatabase.getDatabase(this)
    }

    private val prefs by lazy{
        getSharedPreferences("HabitFlowPrefs",MODE_PRIVATE)
    }

    private fun getTodayKey():String{
        return SimpleDateFormat(
            "yyyy-MM-dd",
            Locale.getDefault()
        ).format(Date())
    }

    private fun loadCompletedIds(){
        val saved = prefs.getStringSet(
            "completed_${getTodayKey()}",
            emptySet()
        )?:emptySet()

        completedIds.clear()
        completedIds.addAll(saved.mapNotNull{it.toIntOrNull()})
    }

    private fun saveCompletedIds(){
        prefs.edit()
            .putStringSet(
                "completed_${getTodayKey()}",
                completedIds.map { it.toString() }.toSet()
            )
            .apply()
    }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //OnboardingActivity(Fragments) -- store data. function
        importOnboardingHabits()


        tvProgressCount = findViewById(R.id.tvProgressCount)
        tvProgressMessage = findViewById(R.id.tvProgressMessage)
        tvHabitTotal = findViewById(R.id.tvHabitTotal)
        tvEmptyHabits = findViewById(R.id.tvEmptyHabits)
        dailyProgress = findViewById(R.id.dailyProgress)

        setupGreeting()
        setupRecyclerView()
        setupAddButton()
        observerHabits()

    }

    override fun onResume(){
        super.onResume()

        loadCompletedIds()

        if(::habitAdapter.isInitialized){
            updateDashboard()
        }
    }

    private fun setupGreeting(){
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR_OF_DAY)

        val greeting = when{
            hour < 12 -> "Good morning! \uD83C\uDF3F"
            hour < 17 -> "Good afternoon! \uD83C\uDF3F"
            else -> "Good evening! \uD83C\uDF3F"
        }

        findViewById<TextView>(R.id.tvGreeting).text = greeting

        val dateFormat = SimpleDateFormat(
            "EEEE, dd MMMM",
            Locale.getDefault()
        )

        findViewById<TextView>(R.id.tvCurrentDate).text = dateFormat.format(Date()).uppercase(Locale.getDefault())
    }

    private fun setupRecyclerView(){
        val recyclerView = findViewById<RecyclerView>(R.id.rvHabits)

        habitAdapter = HabitAdapter(onCompletionChanged = {habit,isChecked ->
            if(isChecked){
                completedIds.add(habit.habitId)
            }else{
                completedIds.remove(habit.habitId)
            }

            saveCompletedIds()
            updateDashboard()
        },
            onHabitLongClick = {habit ->
                showDeleteDialog(habit)
            }
            )
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = habitAdapter
    }

    private fun setupAddButton(){
        findViewById<FloatingActionButton>(R.id.fabAddHabit)
            .setOnClickListener {
                startActivity(Intent(this, AddHabitActivity::class.java))
            }
    }

    private fun observerHabits(){
        lifecycleScope.launch {
            database.habitDao().getActiveHabits().collectLatest { habits ->
                currentHabits = habits

                //Remove completion IDs belonging to deleted/inactive habits

                val activeIds = habits.map{it.habitId}.toSet()
                completedIds.retainAll(activeIds)
                saveCompletedIds()

                updateDashboard()
            }
        }
    }

    private fun updateDashboard(){
        if(!::habitAdapter.isInitialized) return

        habitAdapter.submitHabits(
            currentHabits,
            completedIds.toSet()
        )

        val total = currentHabits.size
        val completed = currentHabits.count{
            it.habitId in completedIds
        }

        val percentage = if(total > 0){
            (completed * 100) / total
        }else{
            0
        }

        tvProgressCount.text = "$completed/$total"
        tvHabitTotal.text = "$total habits"
        dailyProgress.progress = percentage

        tvProgressMessage.text = when{
            total == 0 -> "Start your first habit today!"
            completed == total -> "Amazing! All habits completed \uD83C\uDF89"
            completed == 0 -> "Every small step counts. Let's begin!"
            else -> "You're making progress. Keep going! \uD83C\uDF31"
        }

        tvEmptyHabits.visibility =
            if(total == 0) android.view.View.VISIBLE
            else android.view.View.GONE
    }


    private fun showDeleteDialog(habit: Habit){
        AlertDialog.Builder(this)
            .setTitle("Remove habits?")
            .setMessage(
                "Do you want to remove \"${habit.name}\" from your active habits?"
            )
            .setNegativeButton("Cancel",null)
            .setPositiveButton("Remove"){_,_ ->
                lifecycleScope.launch {
                    database.habitDao()
                        .deactivateHabit(habit.habitId)

                    completedIds.remove(habit.habitId)
                    saveCompletedIds()
                }
            }

            .show()
    }

    private fun importOnboardingHabits(){

        val prefs = getSharedPreferences(
            "HabitFlowPrefs",
            MODE_PRIVATE
        )

        //check whether onboarding habits were already imported

        val alreadyImported = prefs.getBoolean("onboardingHabitsImported",false)

        if(alreadyImported) return

        lifecycleScope.launch {

            try {
                //Get habits selected during onboarding
                val selectedHabits = prefs.getStringSet(
                    "firstHabits",
                    emptySet()
                )?.toList() ?:emptyList()

                //Get custom habit entered during onboarding

                val customHabit = prefs.getString("customHabit","")?.trim().orEmpty()

                //Combine selected and custom habits
                val habitNames = (selectedHabits + customHabit)
                    .map { it.trim() }
                    .filter { it.isNotEmpty() }
                    .distinctBy { it.lowercase() }

                //Convert names into Room Habit objects
                val habitsToInsert = habitNames.map { name ->
                    Habit(
                        name = name,
                        description = "",
                        category = "Personal",
                        frequency = "Everyday",
                        selectedDays = "",
                        reminderTime = "",
                        isActive = true
                    )
                }

                //Insert habits into Room

                if(habitsToInsert.isNotEmpty()){

                    val database = HabitDatabase.getDatabase(applicationContext)

                    database.habitDao().insertHabits(habitsToInsert)
                }

                //Mark onboarding habits as imported

                prefs.edit()
                    .putBoolean("onboardingHabitsImported",true)
                    .apply()
            }catch (e: Exception){
                e.printStackTrace()
            }


        }
    }
}