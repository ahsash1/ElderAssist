package com.ahsash.elderassist.speech

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.os.Build
import android.os.Handler
import android.os.Looper
import com.ahsash.elderassist.guidance.FeatureFlags
import android.speech.SpeechRecognizer
import android.util.Log

/**
 * Captures one spoken utterance via [SpeechRecognizer]. Callback-based, and
 * guarantees exactly one call to [listenOnce]'s callback per invocation --
 * "no match" is a value (null), never a silent no-op.
 */
class VoiceTaskRecognizer(private val context: Context) {

    private var recognizer: SpeechRecognizer? = null
    private val handler = Handler(Looper.getMainLooper())

    fun isAvailable(): Boolean = SpeechRecognizer.isRecognitionAvailable(context)

    /**
     * True when this phone can recognise speech entirely on the device (Android 12+, with the
     * language pack installed). Then no audio leaves the phone.
     */
    private fun canUseOnDevice(): Boolean =
        FeatureFlags.preferOnDeviceSpeech &&
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
            SpeechRecognizer.isOnDeviceRecognitionAvailable(context)

    /** [onResult] receives the transcript, or null on failure/no speech/not available. */
    fun listenOnce(onResult: (String?) -> Unit) = listenOnce(onDevice = canUseOnDevice(), onResult = onResult)

    private fun listenOnce(onDevice: Boolean, onResult: (String?) -> Unit) {
        if (!onDevice && !isAvailable()) {
            onResult(null)
            return
        }

        destroy() // guard against a stray prior session still active

        val r = if (onDevice && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            SpeechRecognizer.createOnDeviceSpeechRecognizer(context)
        } else {
            SpeechRecognizer.createSpeechRecognizer(context)
        }
        recognizer = r
        Log.i(TAG, "listening onDevice=$onDevice")

        var answered = false
        fun complete(text: String?) {
            if (answered) return
            answered = true
            onResult(text)
        }

        r.setRecognitionListener(object : RecognitionListener {
            override fun onResults(results: Bundle?) {
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                complete(matches?.firstOrNull())
            }

            override fun onError(error: Int) {
                Log.w(TAG, "recognition error=$error onDevice=$onDevice")
                // On-device pack missing or unsupported for this language: retry once with the
                // phone's normal recognizer rather than failing the person's request.
                if (onDevice && !answered && error in ON_DEVICE_FALLBACK_ERRORS) {
                    answered = true
                    handler.post { listenOnce(onDevice = false, onResult = onResult) }
                    return
                }
                complete(null)
            }

            override fun onReadyForSpeech(params: Bundle?) {}
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            // Older phones: ask the normal recognizer to stay offline if it can.
            if (FeatureFlags.preferOnDeviceSpeech) putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, true)
        }

        try {
            r.startListening(intent)
        } catch (t: Throwable) {
            Log.w(TAG, "startListening failed", t)
            complete(null)
        }
    }

    /** Safe to call even if no session is active. */
    fun destroy() {
        try {
            recognizer?.stopListening()
            recognizer?.destroy()
        } catch (t: Throwable) {
            // Best-effort cleanup; nothing to recover.
        } finally {
            recognizer = null
        }
    }

    companion object {
        private const val TAG = "VoiceTaskRecognizer"

        // SpeechRecognizer.ERROR_SERVER_DISCONNECTED (11), ERROR_LANGUAGE_NOT_SUPPORTED (12),
        // ERROR_LANGUAGE_UNAVAILABLE (13), ERROR_CANNOT_CHECK_SUPPORT (14). Literal values so
        // this compiles against minSdk 24; they only ever arrive from the API 31+ path.
        private val ON_DEVICE_FALLBACK_ERRORS = setOf(11, 12, 13, 14)
    }
}
