package com.developlofi.habitflow

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.cardview.widget.CardView


class TargetFragment : Fragment(R.layout.fragment_target) {

    private val selectedGoals = mutableSetOf<String>()

    private val goalCards = mapOf(
        R.id.cardHealthy to "Live healthier",
        R.id.cardPressure to "Relieve pressure",
        R.id.cardNewThings to "Try new things",
        R.id.cardFocus to "Be more focused",
        R.id.cardRelationship to "Better relationship",
        R.id.cardSleep to "Sleep better"
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs = requireActivity().getSharedPreferences(
            "HabitFlowPrefs",
            Context.MODE_PRIVATE
        )
        selectedGoals.clear()
        selectedGoals.addAll(
            prefs.getStringSet("selectedGoals",emptySet()) ?: emptySet()


        )

        //Restore previously selected cards.

        goalCards.forEach{(cardId,goalName) ->

            val card =view.findViewById<CardView>(cardId)

            updateCardAppearance(card,goalName in selectedGoals)

            card.setOnClickListener {

                if(selectedGoals.contains(goalName)){
                    selectedGoals.remove(goalName)
                }else{
                    selectedGoals.add(goalName)
                }

                updateCardAppearance(card,goalName in selectedGoals)
            }
        }

        //Next button

        view.findViewById<Button>(R.id.BtnStartNow)
            .setOnClickListener {

                if(selectedGoals.isEmpty()){
                    Toast.makeText(requireContext(),"Please select at least one goal", Toast.LENGTH_SHORT).show()

                    return@setOnClickListener
                }
                prefs.edit()
                    .putStringSet("selectGoals",
                        selectedGoals.toSet()).apply()

                (activity as? OnboardingActivity)?.nextPage()
            }
    }

    private fun updateCardAppearance(
        card: CardView,
        isSelected: Boolean
    ){
        card.setCardBackgroundColor(
            if(isSelected){
                android.graphics.Color.parseColor("#DCEBDD")
            }else{
                android.graphics.Color.WHITE
            }
        )

        card.cardElevation  = if(isSelected) 4f else 0f
    }




}