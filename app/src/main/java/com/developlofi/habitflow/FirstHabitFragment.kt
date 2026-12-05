package com.developlofi.habitflow

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.cardview.widget.CardView
import com.google.android.material.textfield.TextInputEditText

class FirstHabitFragment : Fragment(R.layout.fragment_first_habit) {

    private val selectedHabits = mutableSetOf<String>()

    private val habitOptions = mapOf(
        R.id.cardsSleepHabit to "Sleep over 8h",
        R.id.cardFoodHabit to "Have a healthy meal",
        R.id.cardWaterHabit to "Drink 8 cups of water",
        R.id.cardWorkoutHabit to "Workout",
        R.id.cardWalkingHabit to "Walking",
        R.id.cardMeditationHabit to "Practice meditation"
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs = requireActivity().getSharedPreferences("HabitFlowPrefs", Context.MODE_PRIVATE)

        val customHabit = view.findViewById<TextInputEditText>(R.id.tieCustomHabit)

        val nextButton = view.findViewById<Button>(R.id.btnNext)

        val skipButton = view.findViewById<TextView>(R.id.tvSkip)

        //Restore previously saved selections.

        selectedHabits.clear()
        selectedHabits.addAll(
            prefs.getStringSet("firstHabits",emptySet()) ?:emptySet()
        )

        customHabit.setText(
            prefs.getString("customHabit","")
        )

        //Configure selectable habit cards.
        habitOptions.forEach{(cardId,habitName) ->


            val card = view.findViewById<CardView>(cardId)

            updateCardAppearance(card,habitName in selectedHabits)

            card.setOnClickListener {

                if(selectedHabits.contains(habitName)){
                    selectedHabits.remove(habitName)
                }else{
                    selectedHabits.add(habitName)
                }

                updateCardAppearance(card,habitName in selectedHabits)
            }
        }

        //Next button.
        nextButton.setOnClickListener {

            val customName = customHabit.text ?.toString() ?.trim() .orEmpty()

            if(selectedHabits.isEmpty() && customName.isEmpty()){
                Toast.makeText(requireContext(),"Please select a habit or enter your own", Toast.LENGTH_SHORT).show()

                return@setOnClickListener
            }

            //Save onboarding habits.
            prefs.edit()
                .putStringSet("firstHabits",selectedHabits.toSet())
                .putString("customHabit",customName)
                .apply()

            (activity as? OnboardingActivity)?.nextPage()
        }

        //Skip button.
        skipButton.setOnClickListener {
            selectedHabits.clear()
            customHabit.setText("")

            prefs.edit()
                .remove("firstHabits")
                .remove("customHabit")
                .apply()

            (activity as? OnboardingActivity)?.nextPage()
        }
    }

    private fun updateCardAppearance(card: CardView,selected: Boolean){
        if(selected){
            card.setCardBackgroundColor(android.graphics.Color.parseColor("#DCEBDD"))
            card.cardElevation = 4f
        }else{
            card.setCardBackgroundColor(android.graphics.Color.WHITE)
            card.cardElevation = 0f
        }
    }







}