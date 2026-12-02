package com.githubinandroid.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val screen = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.rgb(245, 246, 248))
            setPadding(24, 24, 24, 24)
        }

        val replaceButton = Button(this).apply {
            text = "Replace"
            textSize = 16f
            setTypeface(typeface, Typeface.BOLD)
            isAllCaps = false
            minWidth = 180
            minHeight = 52
        }

        screen.addView(
            replaceButton,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        )

        setContentView(screen)
    }
}
