# Step 2: What the elderassist repo does

Repo: <https://github.com/ahsash1/ElderAssist> (public; default branch `master`; 3 commits, Sep 20 – Oct 1, 2026). I read every source file and ran the unit tests on 2 Dec 2026.

## In one paragraph

ElderAssist (README title: "Voice-Guided Accessibility Overlay"; on-device app label: "Guidance") is an Android app for older and less confident smartphone users. The user says or picks a task ("get a ride"). The app opens the target app and, as an accessibility overlay, draws a pulsing ring around the exact element to tap next, shows the instruction in a large banner and reads it aloud. If the user gets stuck or lost, it gives hints and then asks an LLM for a hedged suggestion. A "Help" button lets the user ask a free-form question. By default the app only points; it can act on the user's behalf only if they explicitly ask, and irreversible actions need a spoken "yes".

## Who it's for

Older adults, and anyone with low digital confidence, who own an Android phone but get lost in unfamiliar apps. It's also useful to the family members who currently do this "tech support".

## What already works (verified from code and tests)

| Area | Files | Notes |
|---|---|---|
| Guidance state machine | `shared/.../guidance/GuidanceEngine.kt` | Idle → Pointing → Stuck (8 s) → Lost (15 s) → Finished. Pure Kotlin with no Android APIs; the caller passes in the time, so it is fully unit-testable |
| Element matching | `Matcher.kt`, `ScreenElement.kt` | Text, content description and view-id matchers with normalisation; prefers clickable, larger, higher elements; finds the clickable ancestor by geometry |
| Task library | `Tasks.kt` | **1 verified task**, "Get a ride" in a ride-hailing app, built from a real Capture Mode dump. It stops deliberately before the real ride-request button. The file also documents how to write new tasks |
| Voice task selection | `VoiceTaskMatcher.kt`, `speech/VoiceTaskRecognizer.kt` | Deterministic phrase and word-overlap matching; no LLM |
| Screen reading | `accessibility/GuidanceAccessibilityService.kt`, `NodeWalker.kt` | Reads any foreground app; debounced; pauses when the user leaves the target app |
| Overlay | `overlay/OverlayView.kt`, `OverlayController.kt`, `HelpButtonOverlay.kt` | Pulsing ring (orange = verified, purple = AI guess); 46 px bold banners (dark / orange stuck / red lost / green done); draggable "Help" button |
| Speech | `speech/SpeechController.kt` | Text-to-speech; each instruction is spoken once |
| AI rescue when lost | `llm/AnthropicLostRescuer.kt` | Claude Haiku 4.5; once per Lost episode; hard ~3 s limit; sends up to 60 on-screen text labels plus the remaining steps; answer prefixed "I'm not certain, but try: …" |
| Help Q&A | `llm/OpenAiHelpService.kt` | GPT-4o mini; ~4 s limit; default is "tell them what to do"; may return type/tap actions only if the user explicitly asked |
| Safety gate | `ConfirmationMatcher.kt`, `LiveActionPerformer.kt`, `Tasks.kt` (`finalActionMatchers`) | An action flagged consequential (by the AI or by a human-verified per-task list) requires a spoken "yes"; anything unclear counts as "no" |
| Capture Mode | `capture/CaptureLogger.kt` | Dumps screen element trees so new tasks can be authored |
| Launcher UI | `ui/LauncherScreen.kt` | Large task cards (22 sp), mic button, red STOP button, link to accessibility settings |
| Feature flags | `FeatureFlags.kt` | Kill switches for AI rescue and voice selection |

**Tests:** `./gradlew :shared:jvmTest` → **BUILD SUCCESSFUL, 18 tests, 0 failures** (GuidanceEngine 7, VoiceTaskMatcher 6, ConfirmationMatcher 3, plus 2 template tests). The README's "16 tests" refers to the 16 guidance tests.

**Size:** about 2,600 lines of Kotlin (excluding tests and template code) plus 279 lines of tests. Kotlin 2.4.20, AGP 9.1.1, minSdk 24, targetSdk 37.

I didn't build or run the Android APK, because there is no Android SDK in this environment.

## Gaps and inconsistencies worth knowing (and fixing)

1. **Personal data in a public repo.** `guidance_capture.txt` (6,053 lines, committed) contains several of your email addresses from a Google account picker, plus screen dumps from a clinic app and a ride-hailing app. **Fixed 3 Dec 2026:** removed from all git history. `run_stdout.log` / `run_stderr.log` are build logs that don't need to be in the repo either.
2. **API keys compiled into the APK.** `BuildConfig.LLM_API_KEY` / `OPENAI_API_KEY` come from `local.properties` (good, not committed), but anyone can extract them from a distributed APK. That's fine for a demo but not for release. The proposal plans a small proxy.
3. **Two LLM providers.** Anthropic for rescue and OpenAI for Help. It works, but consolidating on one would simplify keys, privacy review and cost.
4. **Wording mismatch.** `strings.xml` says the service "never presses anything for you", but the Help flow *can* tap or type when the user explicitly asks (with confirmation for consequential actions). Update the description.
5. **README example vs. shipped tasks.** The README's example is "make the text bigger", but `Tasks.kt` currently ships only "Get a ride". Capture logs show Settings tasks ("Make the text bigger", "Connect to Wi-Fi") existed during development.
6. **Naming.** Repo "ElderAssist", README "Voice-Guided Accessibility Overlay", app label "Guidance". Pick one name for the submission (the drafts use **ElderAssist**).
7. **No LICENSE file**, and no screenshots in the repo. Real device screenshots would strengthen the deck.
8. `desktopApp/` is unused template scaffolding (the README says so).
