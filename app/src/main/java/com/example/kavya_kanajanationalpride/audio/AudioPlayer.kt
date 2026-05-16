package com.example.kavya_kanajanationalpride.audio

import android.content.Context
import android.media.MediaPlayer
import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import java.util.Locale

class AudioPlayer(private val context: Context) : TextToSpeech.OnInitListener {
    private var mediaPlayer: MediaPlayer? = null
    private var tts: TextToSpeech? = null
    private var isTtsInitialized = false
    
    private val _isPlaying = mutableStateOf(false)
    val isPlaying: State<Boolean> = _isPlaying

    init {
        try {
            tts = TextToSpeech(context, this)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale("kn", "IN"))
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Toast.makeText(context, "Kannada voice data missing or not supported", Toast.LENGTH_SHORT).show()
                // Try a generic locale if Kannada fails, though it won't sound right
                tts?.setLanguage(Locale.US)
            } else {
                isTtsInitialized = true
            }
        } else {
            Toast.makeText(context, "Text-to-Speech initialization failed", Toast.LENGTH_SHORT).show()
        }
    }

    fun play(fileName: String?, fallbackText: String? = null) {
        // Stop any existing playback
        stop()

        val resId = if (fileName != null) {
            context.resources.getIdentifier(fileName, "raw", context.packageName)
        } else 0
        
        if (resId != 0) {
            try {
                mediaPlayer = MediaPlayer.create(context, resId).apply {
                    setOnCompletionListener {
                        _isPlaying.value = false
                    }
                    start()
                }
                _isPlaying.value = true
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(context, "Error playing audio file", Toast.LENGTH_SHORT).show()
            }
        } else if (isTtsInitialized && !fallbackText.isNullOrBlank()) {
            val result = tts?.speak(fallbackText, TextToSpeech.QUEUE_FLUSH, null, "PoemTTS")
            if (result == TextToSpeech.SUCCESS) {
                _isPlaying.value = true
                // Since TTS doesn't have an easy completion listener in this version, 
                // we'll simulate completion or just leave it playing state
            } else {
                Toast.makeText(context, "Voice playback failed", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(context, "Audio not available for this poem", Toast.LENGTH_SHORT).show()
        }
    }

    fun stop() {
        try {
            mediaPlayer?.stop()
            mediaPlayer?.release()
            mediaPlayer = null
        } catch (e: Exception) {
            e.printStackTrace()
        }
        
        try {
            tts?.stop()
        } catch (e: Exception) {
            e.printStackTrace()
        }
        
        _isPlaying.value = false
    }

    fun onDestroy() {
        stop()
        tts?.shutdown()
    }
}
