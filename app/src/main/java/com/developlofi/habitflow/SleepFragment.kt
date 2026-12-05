package com.developlofi.habitflow

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TimePicker

class SleepFragment : Fragment(R.layout.fragment_sleep) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val picker = view.findViewById<TimePicker>(R.id.timePicker)
        picker.setIs24HourView(false)

        //Restore previously selected time if available.

        val prefs = requireActivity().getSharedPreferences(
            "HabitFlowPrefs", Context.MODE_PRIVATE
        )

        picker.hour = prefs.getInt("sleepHour",22)
        picker.minute = prefs.getInt("sleepMinute",0)


        view.findViewById<Button>(R.id.btnNext).setOnClickListener {
            prefs.edit()
                .putInt("sleepHour",picker.hour)
                .putInt("sleepMinute",picker.minute)
                .apply()

            (activity as? OnboardingActivity)?.nextPage()
        }
    }




}