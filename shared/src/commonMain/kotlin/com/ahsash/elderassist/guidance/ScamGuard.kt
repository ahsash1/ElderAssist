package com.ahsash.elderassist.guidance

/** What made [ScamGuard] ask the user to pause. */
enum class ScamSignal { REMOTE_ACCESS_APP_OPEN, REMOTE_ACCESS_APP_INSTALL, GIFT_CARD_CODES }

data class ScamWarning(val signal: ScamSignal, val message: String)

/**
 * "Scam pause": a calm, dismissable warning shown when the screen matches a pattern that phone
 * scams commonly rely on. It never blocks or presses anything; it only asks the person to stop
 * and check with someone they trust.
 *
 * Deterministic and on-device: it reads only the package name and the visible labels that the
 * accessibility service already sees, and sends nothing anywhere.
 *
 * Patterns (see README for sources):
 *  - a remote-access app that lets another person see/control THIS phone is open, or its Play
 *    Store page is showing an Install button (tech-support / refund scams ask for this);
 *  - a gift-card screen that shows or asks for a code/PIN (scammers ask to be paid in gift cards).
 */
object ScamGuard {
    /** Package ids checked on Google Play (Dec 2026). Apps for controlling OTHER devices are left out. */
    val REMOTE_ACCESS_APPS: Map<String, String> = mapOf(
        "com.anydesk.anydeskandroid" to "AnyDesk",
        "com.teamviewer.quicksupport.market" to "TeamViewer QuickSupport",
        "com.teamviewer.host.market" to "TeamViewer Host",
        "com.sand.airdroid" to "AirDroid",
    )

    private const val PLAY_STORE = "com.android.vending"
    private val REMOTE_ACCESS_NAMES = listOf("AnyDesk", "QuickSupport", "TeamViewer", "AirDroid")
    private val GIFT_CARD_CODE_WORDS = listOf("redeem", "claim code", "card number", "pin", "scratch", "gift code")

    fun check(packageName: String?, elements: List<ScreenElement>): ScamWarning? {
        val labels = elements.filter { it.isVisible }
            .flatMap { listOfNotNull(it.text, it.contentDescription) }
            .map { normalizeForMatch(it) }
            .filter { it.isNotEmpty() }

        REMOTE_ACCESS_APPS[packageName]?.let { name ->
            return ScamWarning(
                ScamSignal.REMOTE_ACCESS_APP_OPEN,
                "Pause for a moment. $name lets another person see and control this phone. " +
                    "If someone phoned you and asked you to open it, hang up and call a family member first.",
            )
        }

        if (packageName == PLAY_STORE) {
            // "Install" is the Play Store button label; not yet confirmed from one of our own dumps.
            val hasInstall = labels.any { it == "install" }
            val name = REMOTE_ACCESS_NAMES.firstOrNull { n -> labels.any { it.contains(normalizeForMatch(n)) } }
            if (hasInstall && name != null) {
                return ScamWarning(
                    ScamSignal.REMOTE_ACCESS_APP_INSTALL,
                    "Pause for a moment. $name would let another person control this phone. " +
                        "If a caller asked you to install it, it is very likely a scam. Ask someone you trust first.",
                )
            }
        }

        val giftCard = labels.any { it.contains("gift card") || it.contains("giftcard") }
        val asksForCode = labels.any { label ->
            GIFT_CARD_CODE_WORDS.any { word -> label == word || label.split(' ').containsAll(word.split(' ')) }
        }
        if (giftCard && asksForCode) {
            return ScamWarning(
                ScamSignal.GIFT_CARD_CODES,
                "Pause for a moment. Real companies and government offices don't ask to be paid with gift card codes. " +
                    "If someone asked you to buy gift cards or read out the numbers, it is a scam. Don't share them.",
            )
        }
        return null
    }
}

/** Show each kind of warning at most once per [cooldownMillis], so it never nags. */
class ScamPauseThrottle(private val cooldownMillis: Long = 10 * 60_000L) {
    private val lastShown = mutableMapOf<ScamSignal, Long>()

    fun shouldShow(warning: ScamWarning, nowMillis: Long): Boolean {
        val last = lastShown[warning.signal]
        if (last != null && nowMillis - last < cooldownMillis) return false
        lastShown[warning.signal] = nowMillis
        return true
    }
}
