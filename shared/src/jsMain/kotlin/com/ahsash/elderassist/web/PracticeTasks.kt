package com.ahsash.elderassist.web

import com.ahsash.elderassist.guidance.GuidanceStep
import com.ahsash.elderassist.guidance.GuidanceTask
import com.ahsash.elderassist.guidance.Matcher
import com.ahsash.elderassist.guidance.Tasks

/**
 * Tasks for the browser "practice phone". The two Settings tasks are the SAME objects the
 * Android app uses (Tasks.connectToWifi / Tasks.makeTextBigger); the practice Settings screens
 * reuse the labels from our real capture dump. The ride task targets a made-up practice ride app
 * (no real brand), written the same way as the real ride task in Tasks.kt.
 */
object PracticeTasks {
    const val RIDE_APP = "demo.practice.rides"

    val getARide = GuidanceTask(
        id = "practice_ride",
        title = "Get a ride",
        targetPackage = RIDE_APP,
        examples = listOf("get a ride", "go somewhere", "book a car", "call a taxi", "need a ride", "call a cab"),
        steps = listOf(
            GuidanceStep(
                instruction = "Tap the search box at the top and choose where you're going.",
                matchers = listOf(Matcher.TextEquals("Where to?")),
            ),
            GuidanceStep(
                instruction = "Pick the place you want from the list.",
                matchers = listOf(Matcher.ContentDescContains("Destination result")),
            ),
            GuidanceStep(
                instruction = "Standard is usually the cheapest, but choose whichever ride you like.",
                matchers = listOf(Matcher.ContentDescContains("Standard,Fare")),
            ),
        ),
        // Same rule as the real app: guidance never points at the button that books a real ride,
        // and Help may only press it after a spoken "yes".
        finalActionMatchers = listOf(Matcher.ViewIdEquals("confirm_ride_button")),
    )

    val all: List<GuidanceTask> = listOf(getARide, Tasks.connectToWifi, Tasks.makeTextBigger)
}
