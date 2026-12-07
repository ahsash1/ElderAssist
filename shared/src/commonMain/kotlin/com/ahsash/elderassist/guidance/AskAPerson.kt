package com.ahsash.elderassist.guidance

/**
 * "Ask a person": the text of a message the user can send (through any app they choose) to a
 * family member or friend when they're stuck.
 *
 * Privacy by construction: it is built ONLY from the task's own title and the step's own
 * instruction (both written by us in Tasks.kt). It never includes anything read from the
 * screen (names, messages, addresses, codes), so there is nothing private to leak.
 */
object AskAPerson {
    fun message(state: GuidanceState): String? {
        val (task, stepIndex) = when (state) {
            is GuidanceState.Pointing -> state.task to state.stepIndex
            is GuidanceState.Waiting -> state.task to state.stepIndex
            is GuidanceState.Stuck -> state.task to state.stepIndex
            is GuidanceState.Lost -> state.task to state.stepIndex
            is GuidanceState.Idle, is GuidanceState.Finished -> return null
        }
        val step = task.steps.getOrNull(stepIndex) ?: return null
        val where = if (state is GuidanceState.Lost) "I got lost around" else "I'm on"
        return "Hi! I'm trying to \"${task.title}\" on my phone and I need a hand. " +
            "$where step ${stepIndex + 1} of ${task.steps.size}: \"${step.instruction}\" " +
            "Could you call me when you have a minute? " +
            "(Sent from ElderAssist. It only shares the task and step, nothing from my screen.)"
    }
}
