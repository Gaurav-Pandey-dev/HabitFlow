package com.developlofi.habitflow

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment

class LastOnboardingFragment : Fragment(R.layout.activity_last_onboarding_fragment) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<Button>(R.id.BtnStartNow)
            .setOnClickListener {
                (activity as OnboardingActivity)
                    ?.completeOnboarding()
            }
    }

}