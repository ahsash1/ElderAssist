# SHIP: elderassist codebase audit (3 Dec 2026)

Repo: <https://github.com/ahsash1/ElderAssist>, public, default branch `master`. Before this hackathon the repo had 3 commits (20 Sep – 1 Oct 2026), all from the JetBrains hackathon at NYU Abu Dhabi.

## What it does
An Android **accessibility overlay** for people who get lost in apps. You say or pick a task ("get a ride"). ElderAssist then:
- reads the current screen through Android's accessibility API;
- draws a pulsing ring around the next button to tap;
- shows the instruction in a large banner and reads it aloud;
- moves to the next step after each tap.

If you're stuck it gives a hint. If you're lost it asks an LLM for a suggestion, shown hedged and in purple. A floating Help button answers free-form questions. It points rather than presses: it acts only when you ask, and anything irreversible needs a spoken "yes".

## Tech stack
| Layer | What |
|---|---|
| Language / build | Kotlin 2.4.20, Kotlin Multiplatform, Gradle (AGP 9.1.1), minSdk 24, compile/target SDK 37 |
| Shared logic (`shared/`) | Pure Kotlin: guidance state machine, element matchers, voice-to-task matcher, yes/no matcher, task library. No Android imports, so it's unit-testable on the JVM |
| Android app (`androidApp/`) | AccessibilityService, overlay windows (Canvas), Jetpack Compose launcher, SpeechRecognizer, TextToSpeech, foreground notification |
| AI | Anthropic Claude Haiku 4.5 (rescue when lost, ~3 s limit), OpenAI GPT-4o mini (Help questions, ~4 s limit) |
| Unused | `desktopApp/` (template scaffolding) |

Size: about 2,600 lines of Kotlin plus 279 lines of tests.

## What works (verified today)
- **`master` builds a debug APK** (`:androidApp:assembleDebug`, 12.6 MB) with the Android SDK installed in this environment.
- **18/18 unit tests pass** (guidance engine 7, voice matcher 6, confirmation 3, template 2).
- **Your open PR** (`cleanup/remove-logs-rename-package` → `master`) **also builds, and its 18 tests pass.** Its description says this was never checked. It renames the package to `com.ahsash.elderassist` and deletes the log files. It's safe to merge.
- In code, end to end: screen reading, the step engine (Pointing → Stuck 8 s → Lost 15 s → Done), ring and banners, TTS, voice task selection, AI rescue, Help Q&A, the spoken-confirmation safety gate, Capture Mode, and the STOP button.

I couldn't run the app on a phone or emulator here, so everything above is verified by build, tests and code reading.

## Broken or half-done
| # | Issue | Why it matters for SHIP |
|---|---|---|
| 1 | **No demo a judge can open.** It's an Android accessibility service, so it only runs on a real phone after manually enabling accessibility. A link to an APK isn't something a logged-out judge on a laptop can use. | **A working demo link is required.** This is the biggest gap. |
| 2 | **Only 1 verified task** ("Get a ride"). The README's example ("make the text bigger") isn't shipped. | A thin demo, and the README misleads. |
| 3 | **API keys are compiled into the APK** from `local.properties`. They're not committed, but anyone can extract them from a shared APK. | Can't publish the APK with real keys. Needs a proxy or no-key mode. |
| 4 | **Two LLM providers** (Anthropic + OpenAI). | Two keys, two privacy reviews. Simpler with one. |
| 5 | **Naming is inconsistent**: repo "ElderAssist", README "Voice-Guided Accessibility Overlay", app label "Guidance". A second unmerged branch (`claude/zealous-albattani-eujse1`) renames everything to "ElderlyAssist" and conflicts with PR #1. | Confusing for judges. Pick one and close the other branch. |
| 6 | **`strings.xml` says it "never presses anything for you"**, but Help can tap or type when explicitly asked. | Wording is inaccurate (and matters for Play policy). |
| 7 | **`run_stdout.log` / `run_stderr.log`** are still on `master`. PR #1 removes them. | Clutter. |
| 8 | **No LICENSE, no screenshots, no setup steps for keys** in the README. | Presentation score; reuse rules. |
| 9 | **No CI.** Tests only run by hand. | An easy technical-implementation win. |
| 10 | Some apps (a clinic app, Zoom) expose empty accessibility trees, so tasks can't be written for them. | A known limit; mention it honestly. |

## What already existed vs. what we add (for the README)
Before FRONTIER//26 (Sep 2026): everything in "What works" above. During FRONTIER//26: the fixes above plus whichever upgrades you pick (see `02-upgrade-options.md`). Each will be logged with dates in the README.
