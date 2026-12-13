package com.ahsash.elderassist.guidance

/**
 * Deterministic yes/no reading of a spoken confirmation reply -- no network/LLM call, used to
 * gate a consequential Help-performed action. Anything that isn't clearly affirmative is treated
 * as "no": the safe default when unsure is to NOT act.
 *
 * Any negation or hesitation anywhere in the reply wins over an affirmative word. Without this,
 * "I'm not sure" read as yes (it contains "sure") and "no, don't confirm" read as yes (it
 * contains "confirm") -- exactly the replies where acting would be most wrong.
 */
object ConfirmationMatcher {
    private val AFFIRMATIVE_WORDS = setOf("yes", "yeah", "yep", "yup", "confirm", "confirmed", "sure", "ok", "okay", "correct")
    private val AFFIRMATIVE_PHRASES = listOf("go ahead", "do it", "please do")

    // Matched as whole words after normalizeForMatch(), which strips apostrophes ("don't" -> "dont").
    private val NEGATIVE_WORDS = setOf(
        "no", "nope", "nah", "not", "dont", "cant", "wont", "never", "cancel", "stop",
        "wait", "hold", "wrong", "maybe", "unsure", "later",
    )
    private val NEGATIVE_PHRASES = listOf("do not", "hold on", "hang on", "not sure", "i dont know", "dont know")

    fun isAffirmative(text: String): Boolean {
        val normalized = normalizeForMatch(text)
        if (normalized.isBlank()) return false
        val words = normalized.split(' ').filter { it.isNotBlank() }
        if (words.any { it in NEGATIVE_WORDS } || NEGATIVE_PHRASES.any { normalized.contains(it) }) return false
        if (words.any { it in AFFIRMATIVE_WORDS }) return true
        return AFFIRMATIVE_PHRASES.any { normalized.contains(it) }
    }
}
