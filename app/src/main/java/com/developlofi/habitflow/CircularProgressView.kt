package com.developlofi.habitflow

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import kotlin.math.min

class CircularProgressView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
): View(context,attrs) {

    private var progress = 0

    private val trackPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = 0xFFDCEBDD.toInt()
        style = Paint.Style.STROKE
        strokeWidth = dp(18f)
        strokeCap = Paint.Cap.ROUND
    }

    private val progressPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = 0xFF526B54.toInt()
        style = Paint.Style.STROKE
        strokeWidth = dp(18f)
        strokeCap = Paint.Cap.ROUND
    }

    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = 0xFF304A36.toInt()
        textSize = dp(48f)
        textAlign = Paint.Align.CENTER
        typeface = android.graphics.Typeface.create(
            "sans-serif",
            android.graphics.Typeface.BOLD
        )
    }

    fun setProgress(value:Int){
        progress = value.coerceIn(0,100)
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val centerX = width / 2f
        val centerY = height / 2f

        val radius = min(width,height) / 2f - dp(20f)

        val rect = RectF(
            centerX - radius,
            centerY - radius,
            centerX + radius,
            centerY + radius
        )

        //Background circle

        canvas.drawArc(
            rect,
            -90f,
            -360f,
            false,
            trackPaint
        )

        //Animated progress arc
        canvas.drawArc(
            rect,
            -90f,
            360f * progress / 100f,
            false,
            progressPaint
        )

        //Percentage text

        val textY = centerY -
                (textPaint.ascent() + textPaint.descent()) / 2f

        canvas.drawText(
            "$progress%",
            centerX,
            textY,
            textPaint
        )
    }
    private fun dp(value: Float): Float{
        return value * resources.displayMetrics.density
    }
}