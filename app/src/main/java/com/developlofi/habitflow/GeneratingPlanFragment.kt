package com.developlofi.habitflow

import android.animation.Animator
import android.animation.ValueAnimator
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import org.w3c.dom.Text

class GeneratingPlanFragment : Fragment(R.layout.fragment_generating_plan) {

    private var animator: ValueAnimator? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val progressView = view.findViewById<CircularProgressView>(R.id.circularProgress)

        val statusText = view.findViewById<TextView>(R.id.tvGeneratingStatus)

        animator = ValueAnimator.ofInt(0,100).apply {

            duration = 6000L

            addUpdateListener { animation ->

                val progress = animation.animatedValue as Int

                progressView.setProgress(progress)

                statusText.text = when{
                    progress < 20 ->
                        "Analyzing your time schedule..."

                    progress < 40 ->
                        "Understanding your sleep routine..."

                    progress < 60 ->
                        "Preparing your daily goals..."

                    progress < 80 ->
                        "Organizing your first habit..."

                    progress < 100 ->
                        "Finalizing your habit plan..."

                    else ->
                        "Your habit plan is ready! \uD83C\uDF31"
                }
            }

            addListener(
                object :android.animation.AnimatorListenerAdapter(){

                    override fun onAnimationEnd(
                        animator: android.animation.Animator
                    ){
                        if(isAdded){
                            (activity as? OnboardingActivity)
                                ?.nextPage()
                        }
                    }
                }
            )
            start()
        }
    }

    override fun onDestroyView() {
        animator?.cancel()
        animator = null
        super.onDestroyView()
    }



}