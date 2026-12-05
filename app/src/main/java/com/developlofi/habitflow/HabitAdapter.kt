package com.developlofi.habitflow

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.developlofi.habitflow.data.Habit
import com.google.android.material.checkbox.MaterialCheckBox

class HabitAdapter(
    private val onCompletionChanged:(Habit, Boolean) -> Unit,
    private val onHabitLongClick:(Habit) -> Unit
): RecyclerView.Adapter<HabitAdapter.HabitViewHolder>() {

    private var habits = listOf<Habit>()
    private var completedIds = emptySet<Int>()

    fun submitHabits(newHabits:List<Habit>, completed:Set<Int>){
        habits = newHabits
        completedIds = completed
        notifyDataSetChanged()
    }

    inner class HabitViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        private val tvHabitName: TextView = itemView.findViewById(R.id.tvHabitName)
        private val tvHabitCategory: TextView = itemView.findViewById(R.id.tvHabitCategory)
        private val tvHabitReminder: TextView = itemView.findViewById(R.id.tvHabitReminder)

        private val checkHabit: MaterialCheckBox = itemView.findViewById(R.id.checkHabit)

        fun bind(habit: Habit, completed: Boolean){
            tvHabitName.text = habit.name
            tvHabitCategory.text = habit.category

            tvHabitReminder.text = if(habit.reminderTime.isNotEmpty()){
                "Reminder ` ${habit.reminderTime}"
            }else{
                habit.frequency
            }

            checkHabit.setOnCheckedChangeListener(null)
            checkHabit.isChecked = completed

            checkHabit.setOnCheckedChangeListener { _, checked, ->
                onCompletionChanged(habit,checked)
            }

            itemView.setOnLongClickListener {
                onHabitLongClick(habit)
                true
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): HabitAdapter.HabitViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_habit,parent,false)
        return HabitViewHolder(view)
    }

    override fun onBindViewHolder(holder: HabitAdapter.HabitViewHolder, position: Int) {
        val habit = habits[position]
        val isCompleted = habit.habitId in completedIds

        holder.bind(habit,isCompleted)
    }

    override fun getItemCount(): Int {
        return habits.size
    }
}