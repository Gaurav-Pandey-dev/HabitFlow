package com.developlofi.habitflow

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.NumberPicker
import android.widget.TextView
import android.widget.TimePicker
import android.widget.Toast
import androidx.fragment.app.Fragment

class StartDayTimeFragment: Fragment(R.layout.start_day_time_fragment) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //val timePicker = view.findViewById<ImageView>(R.id.start_day_fragmentTimePicker)

//        val hourPicker = view.findViewById<NumberPicker>(R.id.start_day_time_fragmentHourPicker)
//        val minutePicker = view.findViewById<NumberPicker>(R.id.start_day_time_fragmentMinutePicker)
//
//        //Hour picker: 00 to 23
//
//        hourPicker.minValue = 0
//        hourPicker.maxValue = 23
//        hourPicker.setFormatter {value ->
//            String.format("%02d",value)
//        }
//
//        //Minute picker: 00 to 59
//
//        minutePicker.minValue = 0
//        minutePicker.maxValue = 59
//        minutePicker.setFormatter {value ->
//            String.format("%02d",value)
//        }
//
//        // Set default time
//
//        hourPicker.value = 8
//        minutePicker.value = 0
//
//        //Get selected time
//        val timeListener = NumberPicker.OnValueChangeListener{_,_,_ ->
//            val hour = hourPicker.value
//            val minute = minutePicker.value
//
//            val selectedTime = String.format("%02d:%02d",hour,minute)
//
//            Toast.makeText(context,"Selected Time:$selectedTime", Toast.LENGTH_SHORT).show()
//        }
//
//        hourPicker.setOnValueChangedListener(timeListener)
//        minutePicker.setOnValueChangedListener(timeListener)


//        val timepicker = view.findViewById<TimePicker>(R.id.timePicker)
//
//        timepicker.setIs24HourView(false)
//
//        view.findViewById<Button>(R.id.btnNext)
//            .setOnClickListener {
//                val hour = timepicker.hour
//                val minute = timepicker.minute
//
//                (activity as OnboardingActivity)
//                    .finishOnboarding(hour,minute)
//            }
//
//        view.findViewById<TextView>(R.id.tvSkip)
//            .setOnClickListener {
//                (activity as OnboardingActivity)
//                    .finishOnboarding(
//                        timepicker.hour,
//                        timepicker.minute
//                    )
//            }

        val timePicker = view.findViewById<TimePicker>(R.id.timePicker)

        timePicker.setIs24HourView(false)

        view.findViewById<Button>(R.id.btnNext)
            .setOnClickListener {

                save("wakeHour",timePicker.hour)
                save("wakeMinute",timePicker.minute)

                (activity as? OnboardingActivity)?.nextPage()
            }

        view.findViewById<TextView>(R.id.tvSkip)
            .setOnClickListener {

                saveWakeUpTime(
                    timePicker.hour,
                    timePicker.minute
                )

                (activity as OnboardingActivity)
                    .gotoNextPage()


            }
    }

    private fun saveWakeUpTime(hour:Int,minute:Int){

        val prefs = requireActivity().getSharedPreferences(
            "HabitFlowPrefs",
            android.content.Context.MODE_PRIVATE
        )

        prefs.edit()
            .putInt("wakeHour",hour)
            .putInt("wakeMinute",minute)
            .apply()
    }

    private fun save(key:String,value:Int){
        requireActivity()
            .getSharedPreferences("HabitFlowPrefs",Context.MODE_PRIVATE)
            .edit()
            .putInt(key,value)
            .apply()
    }
}