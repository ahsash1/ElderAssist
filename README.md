# ElderAssist

**A voice coach for people who find phones confusing.** You say what you want ("make the text bigger"). ElderAssist then draws a ring around the exact thing to tap next, inside the apps you already use, and reads each step aloud. It only points. If you ask Help to press something important for you, it asks you to say "yes" first.

**▶ Try it in your browser:** https://ahsash1.github.io/ElderAssist/ (no install, no sign-in)

The web demo is a *practice phone*. Its guidance comes from the same Kotlin engine as the Android app, compiled to JavaScript. Only the apps on the practice phone are mock-ups.

| Points at the next tap | Says no to "I'm not sure" | Scam pause |
|---|---|---|
| ![Ring around Connections in Settings](docs/screenshots/01-pointing.png) | ![Safety check before booking a ride](docs/screenshots/02-safety-check.png) | ![Calm warning on a gift card code screen](docs/screenshots/03-scam-pause.png) |

![The practice phone with "Show what the engine sees" turned on: every label sent to the engine is outlined](docs/screenshots/00-overview.png)

*Screenshots are of the web practice phone. The Android app draws the same ring and banners as an accessibility overlay.*

---

## What it does

- **Points, then speaks.** A pulsing ring marks the next thing to tap, and a large banner shows the step and reads it aloud.
- **Ask in your own words.** Say or type "I can't read the screen" and it picks *Make the text bigger*.
- **Notices when you're stuck.** After about 8 seconds with nothing matching it gives a hint, and after about 15 seconds it says it's lost. With an API key, an AI model then suggests a way back, shown in purple so it never looks like a verified step.
- **Help can act, carefully.** You can ask Help to tap or type for you. Anything consequential, like the button that books a ride, needs a spoken "yes". "I'm not sure" or "no, don't confirm" count as **no**.
- **Scam pause.** If a remote-access app (the kind "tech support" scammers ask for) is opened or about to be installed, or a gift-card code screen appears, a calm blue banner asks you to stop and check with someone you trust. This runs on the phone and sends nothing anywhere.
- **Ask someone.** One tap opens your normal share sheet (SMS, WhatsApp, email) with a ready-made message: "I'm trying to 'Connect to Wi-Fi' and I'm stuck at step 2 of 4: 'Tap Wi-Fi.'" The message holds only the task and step, never anything from your screen.
- **Voice stays on the phone when it can.** On Android 12+ with the language pack installed, speech is recognised on-device. If it can't be, it falls back to the phone's normal recognizer.

Tasks today: **Get a ride** (a ride-hailing app), **Connect to Wi-Fi** and **Make the text bigger** (Android Settings).

## How it works

```mermaid
flowchart LR
  subgraph Phone["Android app (androidApp/)"]
    A11y["AccessibilityService<br/>reads the screen tree"] --> Engine
    Engine --> Overlay["Overlay: ring + banner"]
    Engine --> TTS["Text-to-speech"]
    Mic["On-device speech recognition"] --> Matcher
    Engine -. Lost .-> LLM["Optional AI: Claude Haiku 4.5 (rescue)<br/>GPT-4o mini (Help)"]
  end
  subgraph Core["shared/ - pure Kotlin, no platform code"]
    Engine["GuidanceEngine<br/>Idle → Pointing → Waiting → Stuck → Lost"]
    Matcher["VoiceTaskMatcher"]
    Tasks["Tasks.kt<br/>steps + matchers + screen guards"]
    Safety["ConfirmationMatcher · ScamGuard · AskAPerson"]
  end
  subgraph Web["Web demo (webDemo/)"]
    Page["Practice phone DOM<br/>labels + bounds"] --> Engine
  end
```

1. **Read.** The accessibility service turns the screen into a flat list of elements: text, content description, view id, bounds and whether it's clickable.
2. **Match.** Each task step has several `Matcher`s (exact text, text contains, description contains, view id) and optional *screen guards* that say which screen the step belongs to.
3. **Advance.** `GuidanceEngine` moves forward whenever a later step's element appears, prefers the current step if both match, and never reads the clock itself. Every timeout is unit-testable with no device.
4. **Draw.** The overlay rings the element, or its nearest clickable parent, and speaks the instruction once.

The web demo does step 1 with `getBoundingClientRect()` on the practice phone's elements and hands the list to the same engine (`shared/src/jsMain/.../WebGuidance.kt`).

## Built before vs. added for FRONTIER//26

ElderAssist began at a JetBrains hackathon at NYU Abu Dhabi in September 2026 (placed 3rd of about 40 teams). For FRONTIER//26 (SHIP track) we kept that core and built on it. All the added work is in commits from 7 December 2026 onward, and `git log` shows exactly what changed.

**Already had (September 2026):** the Android accessibility service and overlay; `GuidanceEngine` with Stuck/Lost timing; text, description and view-id matchers; the verified ride-app task; voice task selection; the AI Lost-rescue (Claude) and Help (OpenAI) flows; the spoken-confirmation gate; Capture Mode for recording screen dumps; 16 unit tests.

**Added for FRONTIER//26:**
- **Safety fix:** the yes/no check read "I'm not sure" and "no, don't confirm" as **yes** (they contain "sure" and "confirm"). Any negation or hesitation now means no, with regression tests.
- **Engine fix:** the ring could stay for up to 8 seconds over a spot whose target had left the screen. A new `Waiting` state keeps the instruction but drops the ring.
- **Screen guards** (`onlyWhenScreenShows` / `notWhenScreenShows`), which fix the "same label on two screens" trap the original notes describe.
- **New tasks:** *Connect to Wi-Fi* and *Make the text bigger*, written from a real Settings capture dump.
- **Scam pause** (`ScamGuard`), **Ask someone** (`AskAPerson` plus a notification action) and **on-device voice**.
- **Web practice phone:** a JavaScript build of the shared engine, deployed with GitHub Pages.
- Clean-up: removed the unused desktop/Compose template, made `shared/` pure Kotlin, named the app "ElderAssist" everywhere, added `.env` key support, an MIT licence and CI (tests on the JVM and in JavaScript, plus a debug APK build).
- Tests: 16 → 31, all run on both the JVM and Node.

## Run it

**Web demo (locally):** needs JDK 17+.
```bash
bash webDemo/build.sh
```
```bash
python3 -m http.server -d webDemo/dist 8000
```
Then open http://localhost:8000.

**Android app:** needs JDK 17+ and the Android SDK (compile SDK 37, min SDK 24).
```bash
./gradlew :androidApp:assembleDebug
```
Install `androidApp/build/outputs/apk/debug/androidApp-debug.apk`, open ElderAssist, and turn on its service under **Settings → Accessibility**. No "draw over other apps" permission is needed, because the overlay is an accessibility overlay. A debug APK is also attached to every CI run.

**AI keys (optional).** Copy `.env.example` to `.env` (gitignored) and fill in `ANTHROPIC_API_KEY` and/or `OPENAI_API_KEY`. Without keys the app still guides you step by step; only the AI Lost-rescue and free-form Help stay off.

**Tests:**
```bash
./gradlew :shared:jvmTest :shared:jsNodeTest
```

## Project layout

```
shared/src/commonMain/.../guidance/   Engine, matchers, tasks, ScamGuard, ConfirmationMatcher, AskAPerson (pure Kotlin)
shared/src/commonTest/                31 tests, run on the JVM and on Node
shared/src/jsMain/.../web/            @JsExport facade + practice tasks for the browser
androidApp/.../accessibility          Screen reading, task session, Help actions, scam pause
androidApp/.../overlay                Ring, banners, floating Help button
androidApp/.../speech                 On-device speech recognition and text-to-speech
androidApp/.../llm                    Optional AI rescue (Claude) and Help (OpenAI)
webDemo/                              Practice phone (HTML/CSS/JS) and build script
.github/workflows/                    CI and GitHub Pages deploy
frontier26/                           Hackathon write-ups, research and slides
```

## Privacy and safety

- Screen contents stay on the phone unless you set an AI key **and** use Help or AI rescue. Then the visible labels of the current screen are sent to that provider (Anthropic or OpenAI) to answer you.
- Scam pause, matching, the yes/no check and the Ask-someone message are fully on-device.
- The Ask-someone message is built only from our own task text, never from what's on your screen (there's a test for this).
- Guidance never points at a button that books, pays or sends. That's a deliberate design line written into each task.

## Honest status

- Prototype. The new Android code for this round (scam pause, Ask someone, on-device voice, the Waiting state, the Settings tasks) builds and is unit-tested, but **has not yet been tried on a physical phone.**
- The Settings tasks use labels from one Samsung (One UI) phone. The "Font size and style" label and the stock-Android fallbacks are marked *unverified* in `Tasks.kt`.
- The remote-access app ids in `ScamGuard` were checked on Google Play in December 2026. The Play Store "Install" label check hasn't been confirmed from a dump yet.
- English only for now. Speech uses the voices installed on the device.
- Roadmap: more tasks recorded with Capture Mode, other languages, a fully offline recognizer (e.g. Vosk) for phones without an on-device pack, and a family "helper" view.

## Acknowledgements / Built on

Code and libraries (licences kept as published):
- [Kotlin](https://kotlinlang.org/) and Kotlin Multiplatform, including Kotlin/JS: Apache-2.0, JetBrains
- [kotlinx.coroutines](https://github.com/Kotlin/kotlinx.coroutines): Apache-2.0
- [Compose Multiplatform](https://github.com/JetBrains/compose-multiplatform) (launcher UI): Apache-2.0
- [AndroidX](https://developer.android.com/jetpack/androidx) Core, Activity and Lifecycle: Apache-2.0
- Android platform APIs: AccessibilityService, SpeechRecognizer, TextToSpeech
- Browser APIs in the web demo: Web Speech API (speech synthesis and, where available, recognition) and Web Share API
- [Gradle](https://gradle.org/) and the Android Gradle Plugin: Apache-2.0
- GitHub Actions: `actions/checkout`, `actions/setup-java`, `gradle/actions`, `actions/upload-artifact`, `actions/upload-pages-artifact`, `actions/deploy-pages` (MIT)
- [Playwright](https://playwright.dev/) (Apache-2.0), used to drive the web demo in tests and to take the screenshots above

AI models and services (optional at runtime, user-supplied keys):
- Anthropic **Claude Haiku 4.5** (`claude-haiku-4-5-20251001`) for Lost-rescue suggestions
- OpenAI **GPT-4o mini** for the free-form Help answers

AI assistance in building this project:
- **Claude Code** (Anthropic) helped write and test the FRONTIER//26 additions listed above (code, tests, web demo and docs). Our team reviewed and directed the work.

Guidance and sources:
- Scam pause wording follows US Federal Trade Commission consumer advice: anyone who demands payment by gift card is a scammer ([FTC consumer alert](https://consumer.ftc.gov/consumer-alerts/2018/05/asked-pay-gift-card-dont)), and don't give remote access to someone who contacts you unexpectedly ([FTC: tech support scams](https://consumer.ftc.gov/articles/how-spot-avoid-and-report-tech-support-scams)).
- Remote-access app package ids were checked against their Google Play listings.

The practice ride app, shop and Wi-Fi network names in the web demo are made up. No real company's branding is used.

## Licence

MIT. See [LICENSE](LICENSE).
