package com.ahsash.elderassist.guidance

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ScamGuardTest {
    private fun el(text: String? = null, desc: String? = null) =
        ScreenElement(text, desc, null, "android.widget.TextView", 0, 0, 100, 50, false, true)

    @Test
    fun `opening a remote access app triggers a pause`() {
        val w = ScamGuard.check("com.anydesk.anydeskandroid", listOf(el("Your address")))
        assertEquals(ScamSignal.REMOTE_ACCESS_APP_OPEN, w?.signal)
        assertTrue(w!!.message.contains("AnyDesk"))
    }

    @Test
    fun `play store install page for a remote access app triggers a pause`() {
        val w = ScamGuard.check("com.android.vending", listOf(el("TeamViewer QuickSupport"), el("Install")))
        assertEquals(ScamSignal.REMOTE_ACCESS_APP_INSTALL, w?.signal)
    }

    @Test
    fun `ordinary play store pages and ordinary apps stay quiet`() {
        assertNull(ScamGuard.check("com.android.vending", listOf(el("WhatsApp Messenger"), el("Install"))))
        assertNull(ScamGuard.check("com.android.vending", listOf(el("AnyDesk Remote Desktop"), el("Open")))) // already installed, not installing
        assertNull(ScamGuard.check("com.android.settings", listOf(el("Wi-Fi"), el("Bluetooth"))))
        assertNull(ScamGuard.check(null, emptyList()))
    }

    @Test
    fun `gift card code screens trigger a pause but a gift card mention alone does not`() {
        assertEquals(
            ScamSignal.GIFT_CARD_CODES,
            ScamGuard.check("com.example.shop", listOf(el("Gift card"), el("Redeem"))).let { it?.signal },
        )
        assertEquals(
            ScamSignal.GIFT_CARD_CODES,
            ScamGuard.check("com.example.shop", listOf(el("Your gift card is ready"), el("Card number and PIN"))).let { it?.signal },
        )
        assertNull(ScamGuard.check("com.example.shop", listOf(el("Gift cards"), el("Shop now"))))
        // "pin" must be a whole word, not part of "shipping".
        assertNull(ScamGuard.check("com.example.shop", listOf(el("Gift card"), el("Free shipping"))))
    }

    @Test
    fun `throttle shows each warning once per cooldown`() {
        val throttle = ScamPauseThrottle(cooldownMillis = 1_000)
        val w = ScamWarning(ScamSignal.GIFT_CARD_CODES, "x")
        assertTrue(throttle.shouldShow(w, 0))
        assertFalse(throttle.shouldShow(w, 500))
        assertTrue(throttle.shouldShow(ScamWarning(ScamSignal.REMOTE_ACCESS_APP_OPEN, "y"), 500))
        assertTrue(throttle.shouldShow(w, 1_500))
    }
}
