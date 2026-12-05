package com.developlofi.habitflow

import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class OnboardingAdapter(activity: AppCompatActivity): FragmentStateAdapter(activity) {

    override fun createFragment(position: Int): Fragment {

        return when(position){
            0-> StartDayTimeFragment()
            1 -> SleepFragment()
            2 -> TargetFragment()
            3 -> FirstHabitFragment()
            4 -> GeneratingPlanFragment()
            5 -> LastOnboardingFragment()
            else -> StartDayTimeFragment()
        }
    }

    override fun getItemCount(): Int {
        return 6
    }
}