package com.yourname.gamehub

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ValueAnimator
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RadialGradient
import android.graphics.Shader
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.hypot

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = FrameLayout(this)
        root.setBackgroundColor(Color.BLACK)

        val eye = EyeView()
        root.addView(eye, FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT,
            FrameLayout.LayoutParams.MATCH_PARENT
        ))

        val title = TextView(this)
        title.text = "GameHub 跑起来了"
        title.setTextColor(Color.WHITE)
        title.textSize = 22f
        title.gravity = Gravity.CENTER
        title.alpha = 0f
        root.addView(title, FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT,
            FrameLayout.LayoutParams.MATCH_PARENT
        ))

        setContentView(root)

        val anim = ValueAnimator.ofFloat(0f, 1f)
        anim.duration = 2500L
        anim.addUpdateListener { eye.progress = it.animatedValue as Float }
        anim.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                title.animate().alpha(1f).setDuration(500).start()
                eye.animate().alpha(0f).setDuration(450).start()
            }
        })
        anim.start()
    }

    private inner class EyeView : View(this@MainActivity) {
        var progress: Float = 0f
            set(value) {
                field = value
                invalidate()
            }

        private val glowPaint = Paint(Paint.ANTI_ALIAS_FLAG)
        private val eyePaint = Paint(Paint.ANTI_ALIAS_FLAG)
        private val pupilPaint = Paint(Paint.ANTI_ALIAS_FLAG)

        override fun onDraw(canvas: Canvas) {
            canvas.drawColor(Color.BLACK)
            if (width == 0 || height == 0) return

            val cx = width / 2f
            val cy = height / 2f
            val p = progress.coerceIn(0f, 1f)
            val maxR = hypot(width.toFloat(), height.toFloat())

            val glowR = maxR * (0.04f + 0.96f * p)
            val a = (255 * (0.10f + 0.90f * p)).toInt().coerceIn(0, 255)

            glowPaint.shader = RadialGradient(
                cx, cy, glowR,
                intArrayOf(
                    Color.argb(a, 212, 10, 10),
                    Color.argb((a * 0.45f).toInt(), 128, 0, 0),
                    Color.TRANSPARENT
                ),
                floatArrayOf(0f, 0.45f, 1f),
                Shader.TileMode.CLAMP
            )
            canvas.drawCircle(cx, cy, glowR, glowPaint)

            val eyeW = width * (0.10f + 0.95f * p)
            val eyeH = eyeW * 0.40f
            eyePaint.color = Color.argb(a, 238, 26, 26)
            canvas.drawOval(
                cx - eyeW / 2f, cy - eyeH / 2f,
                cx + eyeW / 2f, cy + eyeH / 2f,
                eyePaint
            )

            pupilPaint.color = Color.argb(a, 45, 0, 0)
            canvas.drawOval(
                cx - eyeW * 0.085f, cy - eyeH * 0.45f,
                cx + eyeW * 0.085f, cy + eyeH * 0.45f,
                pupilPaint
            )
        }
    }
}
