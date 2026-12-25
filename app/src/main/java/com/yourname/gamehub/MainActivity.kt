package com.yourname.gamehub

import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.widget.FrameLayout
import android.widget.TextView
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = FrameLayout(this)
        root.setBackgroundColor(Color.BLACK)

        val video = VideoView(this)
        root.addView(video, FrameLayout.LayoutParams(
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

        val uri = Uri.parse("android.resource://$packageName/raw/eye_splash")
        video.setVideoURI(uri)
        video.setOnPreparedListener { mp -> mp.isLooping = false }
        video.setOnErrorListener { _, _, _ ->
            title.alpha = 1f
            true
        }
        video.setOnCompletionListener {
            title.animate().alpha(1f).setDuration(400).start()
            video.animate().alpha(0f).setDuration(400)
                .withEndAction { video.setVisibility(android.view.View.GONE) }
                .start()
        }
        video.start()
    }
}
