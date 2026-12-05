package com.developlofi.habitflow

import android.content.Intent
import android.os.Bundle
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import android.os.Handler
import android.os.PersistableBundle

class SplashActivity: AppCompatActivity() {

    private val splashDelay = 2000L
//
//    private val handler = Handler(Looper.getMainLooper())
//
//    private val navigateRunnable = Runnable{
//
//        startActivity(Intent(this, OnboardingActivity::class.java))
//        finish()
//    }

    private val handler = Handler(Looper.getMainLooper())

    private val navigateRunnable = Runnable{
        val prefs = getSharedPreferences(
            "HabitFlowPrefs",
            MODE_PRIVATE
        )

        val completed = prefs.getBoolean(
            "onboardingCompleted",
            false
        )

        val destination = if(completed){
            MainActivity::class.java
        }else{
            OnboardingActivity::class.java
        }

        startActivity(Intent(this,destination))
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_splash)

        handler.postDelayed(
            navigateRunnable,splashDelay
        )
    }

    override fun onDestroy() {
        handler.removeCallbacks { navigateRunnable }
        super.onDestroy()
    }

}