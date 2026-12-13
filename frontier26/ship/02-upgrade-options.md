# SHIP: upgrade options for one week (pick 3–5)

Ranked by **demo impact ÷ effort**. Licences were checked on 3 Dec 2026; "verify" means I couldn't confirm the licence text yet and will check it before copying any code.

| Rank | Upgrade | What it borrows (licence) | Demo impact | Effort | Notes |
|---|---|---|---|---|---|
| **1** | **Browser "practice phone" demo.** Compile the real `shared/` guidance engine to Kotlin/Wasm and run it on a simulated phone (ride app + Settings screens) in the browser. Judges tap through it, see the ring, hear the voice, trigger "stuck/lost", and hit the safety gate. Deploy free on GitHub Pages via Actions. | Kotlin/Wasm + Compose Multiplatform web (Apache-2.0); JetBrains' `kotlin-wasm-compose-template` pattern for Pages deploys | ★★★★★ | Medium (2–3 days) | **Effectively required:** this becomes the working demo link. It uses the *same engine code* as the Android app, so it's a real prototype, not a mockup. AI rescue in the browser either goes through a key proxy or uses a scripted answer clearly labelled "simulated". |
| **2** | **Scam pause.** If a remote-access app (AnyDesk, TeamViewer, RustDesk, QuickSupport…) opens during a session, or a screen asks for gift-card codes, ElderAssist calmly says "Let's pause. Someone asking for remote access or gift cards is a common scam" and offers to call a trusted contact. | List of remote-access tools from LOLRMM (magicsword-io/LOLRMM, **licence: verify**; otherwise we curate our own list of package names); FTC guidance that tech-support scammers ask for remote access | ★★★★★ | Low–medium (1–2 days) | Ties directly to the FBI/FTC scam stats we already have. It's on-device and deterministic, with no AI needed. Easy to show in the web demo too. |
| **3** | **More verified tasks: "Make text bigger" and "Connect to Wi-Fi"** (Android Settings), plus the existing ride task. | Your own September Capture Mode dumps of Settings screens (used locally, never committed) | ★★★★ | Low–medium | Makes the README example true. Settings labels vary by phone brand, so we test on stock Android labels and say so. |
| **4** | **"Ask a person" button.** Sends a family member an SMS/WhatsApp text via Android's share sheet: "I'm stuck on step 3 of *Get a ride*. The screen says *Choose a ride*." No screen sharing and no remote control. | Android share intents (platform API) | ★★★ | Low (½ day) | No server, no account, no cost. Reinforces the scam-resistance story. |
| **5** | **Offline voice with Vosk.** Speech recognition works without Google services or internet. | Vosk API (alphacep/vosk-api, Apache-2.0); small offline English model (~40 MB, **licence: verify**) | ★★ | Medium–high | Nice privacy story but a bigger APK, and judges won't see the difference in a demo. Lower priority. |

## Always-do fixes (not optional; small)
- Merge PR #1 (verified today: builds, 18/18 tests pass), then close the conflicting "ElderlyAssist" branch. **I need your OK to merge.**
- One consistent name (ElderAssist) in the README, app label and `strings.xml`. Fix the "never presses" wording.
- GitHub Actions CI: run the tests and build the APK on every push (free for public repos). Attach the APK to a GitHub Release so judges with Android phones can install it.
- A **no-key mode** so the published APK and web demo never ship a real API key. Optional: a free-tier key proxy (Cloudflare Workers or similar). **This needs an account, so I'll ask first.**
- LICENSE (MIT or Apache-2.0, your choice), README with setup, screenshots, architecture, "already had vs. added", and acknowledgements.

## Considered but not recommended
- **Medication reminders** (e.g. MedTimer, github.com/Futsch1/medTimer, MIT, a mature offline app). It's a different product. Bolting it on would dilute the "guide me through any app" story, and MedTimer already does it well. ElderAssist could instead *guide someone through setting up* a reminder in an existing app.
- **Fall detection.** Needs sensor tuning and real-world validation, is impossible to demo safely in a browser, and is unrelated to the core idea.
- **Caregiver dashboard.** Needs accounts and a backend, and remote monitoring conflicts with our "no remote watching" ethics stance. The "Ask a person" message gives most of the benefit.

## My suggestion
Do **1 + 2 + 3 + 4** plus the always-do fixes. That fits a week and gives a demo with three scenes: (a) a guided task with the ring and voice, (b) getting lost → AI suggestion → safety gate, (c) the scam pause. It also adds a real technical-depth story: one Kotlin engine running in both the Android app and the browser.
