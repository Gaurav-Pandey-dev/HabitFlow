package com.developlofi.habitflow

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager.widget.ViewPager
import androidx.viewpager2.widget.ViewPager2

class OnboardingActivity : AppCompatActivity() {

    lateinit var viewPager2: ViewPager2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onboarding)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewPager2 = findViewById(R.id.onboardingViewPager2)
        val adapter = OnboardingAdapter(this)

        viewPager2.adapter = adapter
        viewPager2.isUserInputEnabled = false






    }

    fun nextPage(){
        if(viewPager2.currentItem < 5){
            viewPager2.currentItem += 1
        }
    }
    fun completeOnboarding(){
        getSharedPreferences("HabitFlowPrefs",MODE_PRIVATE)
            .edit()
            .putBoolean("onboardingCompleted",true)
            .apply()

        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    fun gotoNextPage(){
        if(viewPager2.currentItem < 1){
            viewPager2.currentItem += 1
        }
    }

    fun finishOnboarding(){
        val prefs = getSharedPreferences("HabitFlowPref",MODE_PRIVATE)

        prefs.edit()
            .putBoolean("onboardingCompleted",true)
            .apply()

        val intent = Intent(this, MainActivity::class.java)

        startActivity(intent)
        finish()
    }


}