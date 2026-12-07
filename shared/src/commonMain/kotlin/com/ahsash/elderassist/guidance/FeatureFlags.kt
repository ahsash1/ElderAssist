package com.ahsash.elderassist.guidance

/**
 * Kill switches for the additive, higher-risk layers. Everything else in
 * the app works with all of these off. Flip one off here (no other file
 * needs to change) if it proves unreliable in testing.
 */
object FeatureFlags {
    /** LLM fallback attempted once per Lost episode. Never overrides a working matcher-based step. */
    var lostRescueEnabled: Boolean = true

    /** Mic button in the launcher for picking a task by voice instead of tapping a card. */
    var voiceTaskSelectionEnabled: Boolean = true

    /** Calm on-device warning when a screen matches a common phone-scam pattern (see ScamGuard). */
    var scamPauseEnabled: Boolean = true

    /** Use the phone's on-device speech recognizer when it has one, so voice audio stays on the phone. */
    var preferOnDeviceSpeech: Boolean = true
}
