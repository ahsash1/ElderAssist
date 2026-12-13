package com.ahsash.elderassist.guidance

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class AskAPersonTest {
    private val privateLabel = ScreenElement(
        "Dr. Example, 12 Private Street", null, null, "android.widget.TextView", 0, 0, 100, 50, true, true,
    )
    private val task = Tasks.connectToWifi

    @Test
    fun `message names the task and step`() {
        val msg = AskAPerson.message(GuidanceState.Stuck(task, 1, task.steps[1]))!!
        assertTrue(msg.contains("Connect to Wi-Fi"))
        assertTrue(msg.contains("step 2 of 4"))
        assertTrue(msg.contains(task.steps[1].instruction))
    }

    @Test
    fun `message never contains anything read from the screen`() {
        val msg = AskAPerson.message(GuidanceState.Pointing(task, 0, task.steps[0], privateLabel))!!
        assertFalse(msg.contains("Private Street"))
        assertFalse(msg.contains("Dr. Example"))
    }

    @Test
    fun `lost state says so and idle has nothing to share`() {
        assertTrue(AskAPerson.message(GuidanceState.Lost(task, 2))!!.contains("got lost"))
        assertNull(AskAPerson.message(GuidanceState.Idle))
        assertNull(AskAPerson.message(GuidanceState.Finished(task)))
    }
}
