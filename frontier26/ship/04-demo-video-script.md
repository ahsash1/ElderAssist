# SHIP demo video: script and shot list (about 2 min 30 s)

**Recording setup:** screen-record the live demo (https://ahsash1.github.io/ElderAssist/) in Chrome at 1360×900 with "Read steps aloud" on. Record the voiceover separately and lay it over the footage. If you have an Android phone with the APK, film one short real-device clip for shot 7, since judges value seeing it on hardware. Keep text on screen large and unhurried.

| # | Time | Shot (what's on screen) | Voiceover |
|---|---|---|---|
| 1 | 0:00–0:15 | Close-up of a phone Settings screen, cursor hovering and unsure. Title card: **ElderAssist**. | "My grandmother has a smartphone. What she doesn't have is someone next to her every time an app changes. So when she gets stuck, she waits, she gives up, or she hands the phone to someone. Sometimes that someone is a scammer." |
| 2 | 0:15–0:30 | Practice phone. Type **"I can't read the screen"** and press Go. The event log shows `VoiceTaskMatcher.match(...)`. | "ElderAssist is a coach that lives on top of the apps you already use. You just say what you want." |
| 3 | 0:30–0:55 | The ring appears on **Display**; tap it. The ring moves to **Font size and style**; tap it, drag the slider, and the green "All done!" banner appears. | "It draws a ring around the exact thing to tap next, and reads the step out loud. After each tap it reads the new screen and moves on. It points; it doesn't press. That's how people actually learn." |
| 4 | 0:55–1:15 | Start **Connect to Wi-Fi** and turn on **Show what the engine sees**. The dashed boxes and the "Under the hood" panel are visible. Step through to the network list. | "This isn't a recording. The guidance comes from our real Kotlin engine, compiled to JavaScript. These dashed boxes are exactly what the engine sees, the same labels Android's accessibility service gives us on a real phone." |
| 5 | 1:15–1:40 | **Get a ride** → choose a destination → open Help → **Book it for me**. Type **"I'm not sure"** → "Okay, I won't book anything." Repeat with **"yes"** → booked. | "Help can press buttons for you, but anything that books or pays needs a clear yes. While building this we found a bug: 'I'm not sure' counted as yes, because it contains the word 'sure'. Now any hesitation means no." |
| 6 | 1:40–1:58 | **Open the gift card screen** → the blue **Scam pause** banner appears and is read aloud. | "Scammers ask for remote-access apps and gift-card codes. When ElderAssist sees those screens, it calmly asks you to stop and check with someone you trust. It runs entirely on the phone." |
| 7 | 1:58–2:15 | Wait on a wrong screen: orange hint, then red "lost", then the purple suggestion. Tap **Ask someone** to show the prepared message. *(Optional: real phone clip of the ring over Settings.)* | "If you get stuck it gives you a hint, then an AI suggestion in purple, so a guess never looks like a fact. Or tap Ask someone to message family. It shares only the task and step, never your screen." |
| 8 | 2:15–2:30 | The GitHub README: architecture diagram, "Built before vs. added", 31 tests passing in CI. End card with the demo URL. | "Android app, shared Kotlin core, thirty-one tests on the JVM and in JavaScript, and a demo anyone can open. ElderAssist: help that shows you, not does it for you." |

**Honesty notes for the edit:**
- Say "practice phone" or "browser demo" whenever showing the web version. Don't imply it's a real phone.
- The purple answers in the web demo are simulated. If you show one, keep its "simulated AI" label on screen.
- Don't show real people's personal data, phone numbers or real network names.
- If you use music, use a royalty-free track and credit it in the Devpost description.
