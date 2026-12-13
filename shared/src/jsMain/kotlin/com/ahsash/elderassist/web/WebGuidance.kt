@file:OptIn(ExperimentalJsExport::class)

package com.ahsash.elderassist.web

import com.ahsash.elderassist.guidance.AskAPerson
import com.ahsash.elderassist.guidance.ConfirmationMatcher
import com.ahsash.elderassist.guidance.GuidanceEngine
import com.ahsash.elderassist.guidance.GuidanceState
import com.ahsash.elderassist.guidance.GuidanceTask
import com.ahsash.elderassist.guidance.ScamGuard
import com.ahsash.elderassist.guidance.ScreenElement
import com.ahsash.elderassist.guidance.VoiceTaskMatcher
import com.ahsash.elderassist.guidance.matches

/** One task, as the web page needs it. */
@JsExport
class WebTask(val id: String, val title: String, val targetPackage: String, val stepCount: Int)

/** A snapshot of the engine's state after a screen update, flattened for JavaScript. */
@JsExport
class WebState(
    /** "idle", "pointing", "waiting", "stuck", "lost" or "finished". */
    val kind: String,
    val stepIndex: Int,
    val stepCount: Int,
    val message: String,
    /** Target rectangle, in the same coordinates the page passed in. -1 when there's no target. */
    val left: Int,
    val top: Int,
    val right: Int,
    val bottom: Int,
    /** Non-null when ScamGuard wants to pause the person on this screen. */
    val scamMessage: String?,
    /** The "Ask someone" message for this moment, or null. */
    val askSomeoneText: String?,
)

/**
 * The browser's door into the shared Kotlin guidance core. The page describes what is on the
 * practice phone's screen (one [addElement] call per visible label/button, using
 * getBoundingClientRect coordinates), then calls [update]. Everything after that (matching,
 * step advancing, stuck/lost timing, scam checks, the ask-someone text, the yes/no check) is the
 * same Kotlin code the Android app runs.
 */
@JsExport
class WebGuidance {
    private val engine = GuidanceEngine()
    private val pending = mutableListOf<ScreenElement>()
    private var lastElements: List<ScreenElement> = emptyList()
    private var activeTask: GuidanceTask? = null

    fun tasks(): Array<WebTask> =
        PracticeTasks.all.map { WebTask(it.id, it.title, it.targetPackage, it.steps.size) }.toTypedArray()

    fun start(taskId: String, nowMillis: Double): Boolean {
        val task = PracticeTasks.all.firstOrNull { it.id == taskId } ?: return false
        activeTask = task
        engine.start(task, nowMillis.toLong())
        return true
    }

    fun stop() {
        activeTask = null
        engine.stop()
    }

    fun beginScreen() = pending.clear()

    fun addElement(
        text: String?,
        contentDescription: String?,
        viewId: String?,
        left: Int,
        top: Int,
        right: Int,
        bottom: Int,
        clickable: Boolean,
    ) {
        pending += ScreenElement(
            text = text?.takeIf { it.isNotBlank() },
            contentDescription = contentDescription?.takeIf { it.isNotBlank() },
            viewId = viewId?.takeIf { it.isNotBlank() },
            className = if (clickable) "button" else "text",
            left = left, top = top, right = right, bottom = bottom,
            isClickable = clickable,
            isVisible = true,
        )
    }

    /** Feed the screen built since [beginScreen]. Call again with no new screen to let time pass. */
    fun update(packageName: String, nowMillis: Double, newScreen: Boolean): WebState {
        if (newScreen) lastElements = pending.toList()
        val scam = ScamGuard.check(packageName, lastElements)?.message
        val task = activeTask
        if (task != null && packageName == task.targetPackage) {
            engine.onScreenElements(lastElements, nowMillis.toLong())
        } else if (task != null) {
            engine.resume(nowMillis.toLong()) // like the phone: pause while in another app
        }
        return toWeb(engine.state.value, scam)
    }

    /** Id of the task a spoken/typed request matches, or null. */
    fun matchRequest(transcript: String): String? =
        VoiceTaskMatcher.match(transcript, PracticeTasks.all)?.id

    fun isAffirmative(reply: String): Boolean = ConfirmationMatcher.isAffirmative(reply)

    /** True if the element with this id is one the active task marks as consequential. */
    fun isConsequential(viewId: String?, text: String?, contentDescription: String?): Boolean {
        val task = activeTask ?: return false
        val e = ScreenElement(text, contentDescription, viewId, "button", 0, 0, 1, 1, true, true)
        return task.finalActionMatchers.any { it.matches(e) }
    }

    private fun toWeb(state: GuidanceState, scam: String?): WebState {
        val ask = AskAPerson.message(state)
        return when (state) {
            is GuidanceState.Idle -> WebState("idle", 0, activeTask?.steps?.size ?: 0, "", -1, -1, -1, -1, scam, ask)
            is GuidanceState.Pointing -> WebState(
                "pointing", state.stepIndex, state.task.steps.size, state.step.instruction,
                state.element.left, state.element.top, state.element.right, state.element.bottom, scam, ask,
            )
            is GuidanceState.Waiting -> WebState(
                "waiting", state.stepIndex, state.task.steps.size, state.step.instruction, -1, -1, -1, -1, scam, ask,
            )
            is GuidanceState.Stuck -> WebState(
                "stuck", state.stepIndex, state.task.steps.size, state.step.scrollHint ?: state.step.instruction,
                -1, -1, -1, -1, scam, ask,
            )
            is GuidanceState.Lost -> WebState(
                "lost", state.stepIndex, state.task.steps.size,
                "I'm not sure where we are. Try going back, or tap Ask someone.", -1, -1, -1, -1, scam, ask,
            )
            is GuidanceState.Finished -> WebState("finished", state.task.steps.size, state.task.steps.size, "All done!", -1, -1, -1, -1, scam, ask)
        }
    }
}
