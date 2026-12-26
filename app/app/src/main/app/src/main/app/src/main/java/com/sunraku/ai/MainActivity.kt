
package com.sunraku.ai

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.view.Gravity
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(25, 30, 25, 30)
        layout.setBackgroundColor(Color.rgb(9, 8, 23))

        val title = TextView(this)
        title.text = "SUNRAKU AI"
        title.textSize = 32f
        title.setTextColor(Color.rgb(181, 138, 255))
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "YOUR PERSONAL AI ASSISTANT"
        subtitle.textSize = 13f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER

        val status = TextView(this)
        status.text = "SUNRAKU READY"
        status.textSize = 18f
        status.setTextColor(Color.GREEN)
        status.gravity = Gravity.CENTER
        status.setPadding(0, 40, 0, 30)

        val startButton = Button(this)
        startButton.text = "START VOICE ASSISTANT"

        startButton.setOnClickListener {
            status.text = "VOICE ASSISTANT READY"
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(startButton)

        setContentView(layout)
    }
}
