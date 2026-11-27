package com.lalu.app.voice

import kotlinx.coroutines.flow.StateFlow

/**
 * Voice input/output contract (bn-BD SpeechRecognizer + TextToSpeech).
 * Full Bengali speech recognition is wired in Phase 6; TTS read-aloud works from Phase 1.
 */
interface VoiceController {
    val isSpeaking: StateFlow<Boolean>
    val isMuted: StateFlow<Boolean>

    fun speak(text: String)
    fun stopSpeaking()
    fun setMuted(muted: Boolean)
    fun release()
}
