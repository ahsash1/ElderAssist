package com.ahsash.elderassist.guidance

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ConfirmationMatcherTest {

    @Test
    fun `recognises plain affirmative words`() {
        assertTrue(ConfirmationMatcher.isAffirmative("yes"))
        assertTrue(ConfirmationMatcher.isAffirmative("Yeah."))
        assertTrue(ConfirmationMatcher.isAffirmative("Sure, okay"))
    }

    @Test
    fun `recognises affirmative phrases`() {
        assertTrue(ConfirmationMatcher.isAffirmative("go ahead"))
        assertTrue(ConfirmationMatcher.isAffirmative("yeah do it"))
    }

    @Test
    fun `treats anything else as not affirmative`() {
        assertFalse(ConfirmationMatcher.isAffirmative("no"))
        assertFalse(ConfirmationMatcher.isAffirmative("cancel that"))
        assertFalse(ConfirmationMatcher.isAffirmative("what did you say"))
        assertFalse(ConfirmationMatcher.isAffirmative(""))
        assertFalse(ConfirmationMatcher.isAffirmative("   "))
    }

    @Test
    fun `negation or hesitation always wins over an affirmative word`() {
        // Regressions: each of these contains an affirmative word ("sure", "confirm", "ok",
        // "yes", "do it") and used to be read as YES.
        assertFalse(ConfirmationMatcher.isAffirmative("I'm not sure"))
        assertFalse(ConfirmationMatcher.isAffirmative("no, don't confirm"))
        assertFalse(ConfirmationMatcher.isAffirmative("it's not ok"))
        assertFalse(ConfirmationMatcher.isAffirmative("yes... no wait"))
        assertFalse(ConfirmationMatcher.isAffirmative("don't do it"))
        assertFalse(ConfirmationMatcher.isAffirmative("maybe later"))
        assertFalse(ConfirmationMatcher.isAffirmative("hold on"))
    }
}
