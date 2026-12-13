package com.ahsash.elderassist.guidance

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull

/**
 * Replays the Settings screens our Capture Mode dump recorded (labels and clickability copied
 * from the dump; positions simplified; nothing personal such as account or network names).
 */
class SettingsTasksTest {
    private fun el(text: String? = null, desc: String? = null, top: Int = 0, clickable: Boolean = false) =
        ScreenElement(text, desc, null, "android.widget.TextView", 0, top, 1000, top + 70, clickable, true)

    // A clickable row container that holds the label, as Settings renders it.
    private fun row(top: Int) = ScreenElement(null, null, null, "android.widget.LinearLayout", 0, top - 10, 1080, top + 150, true, true)

    private val settingsHome = listOf(
        el(text = "Settings", top = 146),
        row(324), el(text = "Connections", top = 330), el(text = "Wi-Fi  •  Bluetooth  •  SIM manager", top = 400),
        row(1173), el(text = "Display", top = 1173), el(text = "Brightness  •  Eye comfort shield  •  Navigation bar", top = 1242),
        el(desc = "Search settings", top = 106, clickable = true),
    )
    private val connections = listOf(
        el(text = "Connections", top = 146), el(desc = "Navigate up", top = 106, clickable = true),
        row(330), el(text = "Wi-Fi", top = 330), el(desc = "Wi-Fi", top = 330, clickable = true),
        el(text = "Wi-Fi Calling", top = 500), el(text = "Bluetooth", top = 650),
    )
    private val wifiOff = listOf(
        el(text = "Wi-Fi", top = 146), el(text = "Wi-Fi", top = 300, clickable = true), el(desc = "Off", top = 300),
        el(text = "To see available networks, turn on Wi-Fi.", top = 500),
    )
    private val wifiOn = listOf(
        el(text = "Wi-Fi", top = 146), el(text = "Wi-Fi", top = 300, clickable = true), el(desc = "On", top = 300),
        el(desc = "Scan QR code", top = 106, clickable = true), el(text = "Available networks", top = 700),
        el(text = "Add network", top = 900),
    )

    @Test
    fun `connect to wifi walks every recorded screen without getting stuck on a repeated label`() {
        val engine = GuidanceEngine()
        engine.start(Tasks.connectToWifi, 0)

        engine.onScreenElements(settingsHome, 100)
        assertEquals(0, (engine.state.value as GuidanceState.Pointing).stepIndex)

        engine.onScreenElements(connections, 200)
        assertEquals(1, (engine.state.value as GuidanceState.Pointing).stepIndex)

        engine.onScreenElements(wifiOff, 300) // "Wi-Fi" again, but this is the switch screen
        val off = engine.state.value as GuidanceState.Pointing
        assertEquals(2, off.stepIndex)
        assertEquals(300, off.element.top) // the switch bar, not the page title

        engine.onScreenElements(wifiOn, 400)
        assertEquals(3, (engine.state.value as GuidanceState.Pointing).stepIndex)
    }

    @Test
    fun `wifi already on skips straight to the network list`() {
        val engine = GuidanceEngine()
        engine.start(Tasks.connectToWifi, 0)
        engine.onScreenElements(connections, 100)
        engine.onScreenElements(wifiOn, 200)
        assertEquals(3, (engine.state.value as GuidanceState.Pointing).stepIndex)
    }

    @Test
    fun `make text bigger points at the Display row, not a title`() {
        val engine = GuidanceEngine()
        engine.start(Tasks.makeTextBigger, 0)
        engine.onScreenElements(settingsHome, 100)
        val p = assertIs<GuidanceState.Pointing>(engine.state.value)
        assertEquals(0, p.stepIndex)
        assertEquals(1163, p.element.top) // resolved to the clickable Display row
    }

    @Test
    fun `make text bigger moves on from the Display screen even though its title says Display`() {
        val displayScreen = listOf(
            el(text = "Display", top = 146), el(desc = "Navigate up", top = 106, clickable = true),
            el(text = "Dark mode settings", top = 828), el(text = "Motion smoothness", top = 1505),
            row(1700), el(text = "Font size and style", top = 1710),
        )
        val engine = GuidanceEngine()
        engine.start(Tasks.makeTextBigger, 0)
        engine.onScreenElements(settingsHome, 100)
        engine.onScreenElements(displayScreen, 200)
        val p = assertIs<GuidanceState.Pointing>(engine.state.value)
        assertEquals(1, p.stepIndex)
        assertEquals(1690, p.element.top) // the Font size row, not the "Display" title
    }

    @Test
    fun `screen guards block a step on the wrong screen`() {
        val wifiRowStep = Tasks.connectToWifi.steps[1]
        assertNull(wifiRowStep.findElement(wifiOn))
        assertNull(Tasks.connectToWifi.steps[2].findElement(wifiOn))
    }
}
