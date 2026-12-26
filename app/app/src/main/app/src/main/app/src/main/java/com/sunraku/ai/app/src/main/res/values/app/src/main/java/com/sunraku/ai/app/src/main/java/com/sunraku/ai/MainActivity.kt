
package com.sunraku.ai

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private lateinit var voice: VoiceAssistant
    private lateinit var status: TextView

    private val permissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) {
                voice.startListening()
                status.text = "🎤 सुन रहा हूँ..."
            } else {
                status.text = "Microphone permission जरूरी है।"
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        voice = VoiceAssistant(this) { result ->
            runOnUiThread {
                status.text = "आपने कहा: $result"
            }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(25, 30, 25, 30)
            setBackgroundColor(Color.rgb(9, 8, 23))
        }

        val title = TextView(this).apply {
            text = "SUNRAKU AI"
            textSize = 32f
            setTextColor(Color.rgb(181, 138, 255))
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "SUNRAKU READY"
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 35, 0, 25)
        }

        val start = Button(this).apply {
            text = "🎤 START LISTENING"
            setOnClickListener {
                if (ContextCompat.checkSelfPermission(
                        this@MainActivity,
                        Manifest.permission.RECORD_AUDIO
                    ) == PackageManager.PERMISSION_GRANTED
                ) {
                    voice.startListening()
                    status.text = "🎤 सुन रहा हूँ..."
                } else {
                    permissionLauncher.launch(
                        Manifest.permission.RECORD_AUDIO
                    )
                }
            }
        }

        val stop = Button(this).apply {
            text = "STOP LISTENING"
            setOnClickListener {
                voice.stopListening()
                status.text = "Listening बंद है।"
            }
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(start)
        layout.addView(stop)

        setContentView(layout)
    }

    override fun onDestroy() {
        voice.destroy()
        super.onDestroy()
    }
}
