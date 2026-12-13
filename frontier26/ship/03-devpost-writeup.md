# SHIP (Buildathon): Devpost submission text for ElderAssist

Paste each block into the matching Devpost field. Fill in `[BRACKETS]` yourself. Every statistic below was checked against its source for `../03-research-brief.md` and is linked inline.

---

## Project name
ElderAssist

## Tagline (under 200 characters)
A voice coach that rings the next button to tap inside the apps you already use. It reads the step aloud, pauses you when a screen looks like a scam, and won't book or pay without your "yes".

## Track
**SHIP (Buildathon)**

## Links (all public, no sign-in needed)
- **Live demo (works in any browser):** https://ahsash1.github.io/ElderAssist/
- **Source code:** https://github.com/ahsash1/ElderAssist
- **Android APK:** [link to the GitHub Release, or "download from the latest CI run"]
- **Demo video:** [YOUR VIDEO LINK]
- **Screenshots:** in the repo README (`docs/screenshots/`); upload the same four images to the Devpost gallery

---

## Problem
Booking a ride, joining Wi-Fi, making text readable and paying a bill all happen in apps now. Most older adults own the phone: 78% of U.S. adults aged 65+ have a smartphone ([Pew Research Center, 2026](https://www.pewresearch.org/short-reads/2026/01/08/internet-use-smartphone-ownership-digital-divides-in-u-s/)). Far fewer have the skills to get through an unfamiliar app. In the EU, only 25% of women and 34% of men aged 65–74 had at least basic digital skills in 2023 ([Eurostat](https://ec.europa.eu/eurostat/web/products-eurostat-news/w/ddn-20240222-1)).

When they get stuck, people usually **wait for family**, **give up**, or **hand control to someone**. The last option is exactly what "tech support" scammers ask for ([FTC](https://consumer.ftc.gov/articles/how-spot-avoid-and-report-tech-support-scams)). In 2025, people aged 60+ reported $7.748 billion in losses to the FBI, including about $1.04 billion to tech and customer-support fraud ([FBI IC3 2025](https://www.ic3.gov/AnnualReport/Reports/2025_IC3Report.pdf)).

## Solution
ElderAssist is an Android accessibility overlay. You say what you want ("I can't read the screen"). It opens the right app, draws a pulsing ring around the exact thing to tap next, and shows and speaks the instruction. After each tap it reads the new screen and moves on. It **points rather than presses**, so you learn the app and stay in control.

## What we built for FRONTIER//26
ElderAssist started at a JetBrains hackathon at NYU Abu Dhabi in September 2026, with the overlay, the guidance engine, one verified ride task and the AI rescue. For SHIP we turned it into something a judge can try and an older adult can trust:

1. **A live demo for everyone.** We compiled our Kotlin guidance engine to JavaScript and built a *practice phone* in the browser. The ring, steps, hints, "lost" detection, scam pause and safety check are the engine's real output. The practice phone even has a "Show what the engine sees" switch.
2. **A safety bug, fixed.** The spoken-confirmation check read "I'm not sure" and "no, don't confirm" as **yes**, because they contain "sure" and "confirm". Now any negation or hesitation means no, with regression tests.
3. **Scam pause.** If a remote-access app is opened or about to be installed, or a gift-card code screen appears, ElderAssist calmly asks you to stop and check with someone you trust. It runs entirely on the phone. The wording follows FTC advice: anyone who demands gift-card payment is a scammer ([FTC](https://consumer.ftc.gov/consumer-alerts/2018/05/asked-pay-gift-card-dont)).
4. **Ask someone.** A button that opens your usual messaging app with "I'm stuck at step 2 of 4: 'Tap Wi-Fi'". The message holds only the task and step, never your screen.
5. **More tasks, built on real screens:** *Connect to Wi-Fi* and *Make the text bigger*, written from a real Settings capture.
6. **Engine improvements:** screen guards, which fix a documented trap where the same label on two screens left guidance stuck, and a `Waiting` state, so the ring never hovers over a button that has already left the screen.
7. **On-device voice** on Android 12+ (audio stays on the phone), with an automatic fallback.
8. **Engineering:** 16 → 31 tests, run on both the JVM and JavaScript; GitHub Actions CI; GitHub Pages deploy; keys in a gitignored `.env`; MIT licence.

## Key features
- Ring and voice guidance inside the apps people already use. No special launcher or "senior phone".
- Ask in your own words, by voice or text.
- Hint after ~8 s, "lost" after ~15 s, then an optional AI suggestion shown in **purple** so a guess never looks like a verified step.
- Two-layer safety gate: a human-verified list of dangerous buttons for each task, plus the AI's own flag, then a spoken "yes".
- Scam pause and Ask someone, both on-device.

## Main functionality (how the prototype works)
- **Android:** an `AccessibilityService` turns the current screen into a list of elements (text, description, view id, bounds, clickable). The shared `GuidanceEngine` matches each task step against them and moves the overlay ring.
- **Shared core:** pure Kotlin with no platform code. It never reads the clock, so every timeout is unit-tested without a device.
- **Web:** the same engine via Kotlin/JS. The page measures its practice-phone elements with `getBoundingClientRect()` and passes them in, the way the phone passes accessibility nodes.

## Intended impact
Fewer "can you come over and fix my phone" calls, more independence, and fewer people handing control of their phone to strangers. We'd measure success by task completion without outside help, time to finish, how often people needed the AI rescue or Ask someone, and how many scam pauses were followed by the person stopping. That needs an ethics-approved pilot, which is our next step.

## Challenges
- **Same words, different screens.** Settings shows "Wi-Fi" as a row on one screen and as the title of the next, so a naive matcher never advances. We added screen guards and tested them against replayed screens.
- **Safety wording is subtle.** "I'm not sure" contains "sure". We now treat any hesitation as no.
- **A demo judges can actually use.** An accessibility service can't run in a browser, so we compiled the engine itself to JavaScript and built a practice phone around it.

## What's next
Test the new features on real phones with older adults, add tasks recorded with Capture Mode, add more languages, and offer a fully offline recognizer for phones without an on-device language pack.

---

## Team members and roles
| Name | Role |
|---|---|
| [NAME] | [e.g. Android & engine: accessibility service, guidance engine, tasks] |
| [NAME] | [e.g. Safety & AI: confirmation gate, scam pause, AI rescue/Help] |
| [NAME] | [e.g. Web demo & design: practice phone, overlay UX, screenshots] |
| [NAME] | [e.g. Research & pitch: problem research, writeup, video] |

## Built with (Devpost tags)
kotlin · kotlin-multiplatform · kotlin-js · android · accessibility-service · jetpack-compose · speech-recognition · text-to-speech · web-speech-api · javascript · html5 · css3 · anthropic-claude · openai · github-actions · github-pages · gradle · playwright

## Tools and technologies (credit list)
- **Languages:** Kotlin (Android and shared core, compiled to JVM, Android and JavaScript), JavaScript, HTML, CSS.
- **Frameworks and libraries:** Kotlin Multiplatform, Kotlin/JS, kotlinx.coroutines, Compose Multiplatform and AndroidX (launcher UI), Gradle and the Android Gradle Plugin.
- **Platform APIs:** Android AccessibilityService, SpeechRecognizer (on-device where available), TextToSpeech, share intents. In the browser: Web Speech API and Web Share API.
- **AI models (optional at runtime, user-supplied keys):** Anthropic Claude Haiku 4.5 for Lost-rescue suggestions; OpenAI GPT-4o mini for free-form Help. The public demo uses fixed, clearly labelled "simulated" answers instead.
- **Infrastructure:** GitHub Actions (CI, tests, APK build) and GitHub Pages (demo hosting), both free tiers.
- **Testing:** kotlin-test on the JVM and Node; Playwright for browser end-to-end checks and screenshots.
- **AI assistance in development:** Claude Code (Anthropic) helped write and test this round's additions (code, tests, web demo and docs) and drafted this text. The team reviewed and directed the work. [ADD any AI tools used on the original September code, or "none".]
- **Guidance sources:** U.S. FTC consumer advice (scam-pause wording); Google Play listings (remote-access app ids).

## Prior-work disclosure
> ElderAssist's first version was built at a JetBrains hackathon at NYU Abu Dhabi in September 2026. Everything listed under "What we built for FRONTIER//26" was added during this event. The repository README has a "Built before vs. added" section, and the git history shows each change.
