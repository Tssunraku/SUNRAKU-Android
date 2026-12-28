
package com.sunraku.ai

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class SpeechHelper(
    context: Context
) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var isReady = false
    private var isEnabled = true

    init {
        tts = TextToSpeech(context, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale("hi", "IN"))
            isReady = result != TextToSpeech.LANG_MISSING_DATA &&
                      result != TextToSpeech.LANG_NOT_SUPPORTED
        }
    }

    fun speak(text: String) {
        if (isEnabled && isReady && text.isNotBlank()) {
            tts?.speak(
                text,
                TextToSpeech.QUEUE_FLUSH,
                null,
                "SUNRAKU_AI"
            )
        }
    }

    fun setEnabled(enabled: Boolean) {
        isEnabled = enabled
        if (!enabled) {
            stop()
        }
    }

    fun setVoice(isMale: Boolean) {
        val voices = tts?.voices ?: return

        val selectedVoice = voices.firstOrNull {
            it.locale.language == "hi" &&
            it.isNetworkConnectionRequired == false &&
            (if (isMale) {
                it.name.contains("male", ignoreCase = true)
            } else {
                it.name.contains("female", ignoreCase = true)
            })
        }

        selectedVoice?.let {
            tts?.voice = it
        }
    }

    fun stop() {
        tts?.stop()
    }

    fun destroy() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
