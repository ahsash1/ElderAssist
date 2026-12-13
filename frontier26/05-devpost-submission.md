# Step 7: Devpost submission draft

Copy each block into the matching Devpost field. Bracketed text like `[TEAM NAME]` is for you to fill in. Every number cites the proposal's reference list. Devpost doesn't render footnotes, so the key sources are linked inline and the full list is in the PDF.

---

## Project name
ElderAssist: point, don't press

## Tagline / elevator pitch (under 200 characters)
A voice-guided coach that shows older adults the next tap inside the apps they already use, and never presses a risky button for them.

*(134 characters)*

## Track
SPARK (Ideathon)

## Links
- **Proof of concept (code):** https://github.com/ahsash1/ElderAssist
- **Proposal PDF:** upload `ElderAssist-FRONTIER26-proposal.pdf`
- **Slide deck:** upload `ElderAssist-FRONTIER26-deck.pdf` (a `.pptx` with speaker notes is also provided)
- **Video (optional):** [YOUR VIDEO LINK]

---

## About the project

### The problem
Booking a ride, checking in at a clinic, paying a bill and joining a family video call have all moved into apps. Most older adults now have the phone: 78% of U.S. adults aged 65+ own a smartphone ([Pew Research Center, 2026](https://www.pewresearch.org/short-reads/2026/01/08/internet-use-smartphone-ownership-digital-divides-in-u-s/)). Far fewer have the skills to get through an unfamiliar app. In the EU, only 25% of women and 34% of men aged 65–74 had at least basic digital skills in 2023 ([Eurostat](https://ec.europa.eu/eurostat/web/products-eurostat-news/w/ddn-20240222-1)). The group keeps growing: by 2030, one in six people worldwide will be 60 or older ([WHO](https://www.who.int/news-room/fact-sheets/detail/ageing-and-health)).

When an older adult gets stuck, there are three options:
1. **Wait for family.** Researchers call this ongoing work *technology caregiving*, and it gets heavier every time an app changes ([Chattopadhyay & Mubashshira, 2026](https://arxiv.org/abs/2608.23751)).
2. **Hand control to someone.** That's exactly what tech-support scammers ask for ([FTC](https://consumer.ftc.gov/articles/how-spot-avoid-and-report-tech-support-scams)). In 2025, people 60+ reported $7.748 billion in losses to the FBI, including about $1.04 billion to tech and customer-support fraud ([FBI IC3 2025 report](https://www.ic3.gov/AnnualReport/Reports/2025_IC3Report.pdf)). Older adults were over four times more likely than younger people to report losing money to a tech-support scam ([FTC, 2026](https://www.ftc.gov/reports/protecting-older-consumers-2025-2026-report-federal-trade-commission)).
3. **Give up.**

### Our solution
ElderAssist is an Android accessibility overlay that runs on top of whatever app is open.

1. **Ask.** Tap the big Help button and say what you need: *"I need a ride."*
2. **Point.** An orange ring appears around the exact button to tap next, with the instruction in large type and read aloud.
3. **Follow.** After each tap, ElderAssist checks the new screen and moves to the next step.
4. **Recover.** Stuck for 8 seconds? You get a hint. Lost for 15? An AI suggestion appears in **purple** and starts with *"I'm not certain, but try…"*, so a guess never looks like a fact.
5. **Stay safe.** ElderAssist points but doesn't press. Anything paid or irreversible needs a spoken **"yes"**. That check is triggered both by the AI and by a human-verified list of dangerous buttons for each app.

### Key features
- **Works inside the apps you already have.** No special phone, tablet or replacement launcher.
- **Voice in; voice and big visuals out.**
- **Verified scripts first, AI second.** Known tasks follow step lists checked against real screens. AI is called only when the user is lost or asks a question, and it receives short text labels, never screenshots.
- **Confidence colours.** Orange means verified, purple means an AI guess.
- **Two-layer safety gate** before any irreversible action.
- **Scam-resistant by design.** No remote access and no stranger in control.

**New in this proposal (not yet built):**
- **Community-verified recipes.** A grandchild, librarian or volunteer records a task once with Capture Mode, a reviewer checks it, and everyone gets it.
- **Scam pause.** An experiment: spot known scam steps (installing a remote-access app, buying gift cards) and suggest pausing to check with someone trusted.
- **Fading support.** Point → hint → stand by, so users become independent.
- **Ask a person, keep your phone.** Send a helper a short note saying *where* you're stuck, with no screen sharing.

### What makes it original
Senior phones and simplified modes **replace or hide** parts of the phone. AI agents and remote support **take over**. Research prototypes such as Synapse (IMWUT 2022) and GuideMe (CHI 2026) show that in-app overlay guidance works for older adults, and we build on that. Our contribution is the **combination, with safety as the organising principle**: point-don't-press, a two-layer human-verified confirmation gate, verified-first guidance with visible AI confidence, and scam resistance. Add the community recipe library and fading support on top. In our scan we found no product or open-source project that combines these. The full comparison table is in the proposal.

### Feasibility and proof of concept
The prototype was built at a JetBrains hackathon at NYU Abu Dhabi in September 2026 (3rd of about 40 teams) and **runs on a real Android phone**. It includes:
- the accessibility service
- a guidance engine in plain Kotlin (*Pointing → Stuck → Lost → Done*)
- the overlay ring and banners
- text-to-speech and voice task selection
- AI rescue with a 3-second limit and a Help Q&A
- the spoken-confirmation gate
- Capture Mode for authoring new tasks

**18/18 unit tests pass.** It currently ships one verified task, ride booking, which deliberately stops before the real "request" button.

- **Cost.** The core path is free (on-device). An AI call costs about $0.002 on Claude Haiku 4.5 by our estimate from published prices.
- **Rollout.**
  1. Harden (0–3 months): key proxy, redaction, 10 tasks, English and Arabic, Play consent flow.
  2. Ethics-approved pilot with 20–30 older adults (3–6 months).
  3. Community recipe library and open-source release (6–12 months).

### Intended impact and how we'll measure it
- **Older adults:** finish essential tasks on their own, with more confidence.
- **Families:** fewer repeated "how do I…" calls.
- **Everyone:** one less opening for scammers.

In the pilot we'll measure:
- task success without human help
- time on task and wrong taps
- change on the Mobile Device Proficiency Questionnaire (Roque & Boot, 2018)
- weekly help requests to family
- a safety target of **zero** consequential actions without confirmation

These are hypotheses; we don't claim any results yet.

### Risks and ethics
- **Privacy.** Matching runs on the phone. Only short text labels go to the AI, and only when needed. Redaction of numbers and emails is planned for Phase 1, and nothing is logged by default.
- **Consent and dignity.** The older adult turns ElderAssist on themselves and can stop it any time with a big STOP button. Caregivers can't watch remotely.
- **AI mistakes.** Verified scripts come first, AI guesses are clearly marked, and irreversible actions always need a spoken "yes".
- **Platform rules.** We follow Google Play's AccessibilityService disclosure and consent requirements.

### Challenges we ran into
- Some apps (we tried a clinic-booking app and a video-meeting app) render key screens that Android's accessibility API can't read, so task authors must test each app first.
- Text that repeats across screens can stall a step script.
- Our own screen dumps showed how easily accessibility data picks up personal details, which is why privacy became a design priority.

### What's next
Harden the prototype, run an ethics-approved pilot, then open the community recipe library.

---

## Team
| Name | Role |
|---|---|
| [NAME] | [e.g. Product lead & research: problem framing, sources, proposal] |
| [NAME] | [e.g. Android engineer: accessibility service, overlay, guidance engine] |
| [NAME] | [e.g. AI & safety: LLM rescue, confirmation gate, evaluation plan] |
| [NAME] | [e.g. Design & accessibility: overlay UX, pilot protocol, deck] |

## Built with (Devpost tags)
kotlin · kotlin-multiplatform · android · accessibility-service · jetpack-compose · speech-recognition · text-to-speech · anthropic-claude · openai · gradle

## Tools, APIs and AI used (credit list)
- **Runtime AI in the prototype:** Anthropic Claude Haiku 4.5 (lost-user rescue) and OpenAI GPT-4o mini (Help questions).
- **Platform APIs:** Android AccessibilityService, SpeechRecognizer, TextToSpeech.
- **Frameworks:** Kotlin Multiplatform, Compose Multiplatform / Jetpack Compose (JetBrains, Google), Gradle.
- **AI assistance on this submission:** Claude (Anthropic) via Claude Code helped gather research, draft and edit the proposal, deck and this text, and render the diagrams. The team checked every statistic against its source; final wording and decisions are ours.
- **AI assistance on the original code (Sep 2026):** [FILL IN any tools used: e.g. GitHub Copilot, ChatGPT, Claude, JetBrains AI Assistant, or "none"].
- **Data sources:** WHO, Pew Research Center, Eurostat, FBI IC3, U.S. FTC, NAC/AARP, peer-reviewed papers. The full list with links is in the proposal PDF.

## Acknowledgements
- The organisers of the JetBrains hackathon at NYU Abu Dhabi (September 2026), where the prototype was first built.
- The researchers whose work shaped our design, especially the Synapse (Jin et al., 2022) and GuideMe (Fang et al., 2026) teams, and Pang et al. (CHI 2021) on older adults' learning preferences.
- [Anyone else: mentors, testers, family members who tried it]

## Prior-work disclosure (paste if the form asks, or add to the description)
> The working prototype linked above was built before FRONTIER//26, at a JetBrains hackathon at NYU Abu Dhabi in September 2026. Our SPARK entry is the proposal: the expanded problem research, competitor analysis, the new features (community-verified recipes, scam pause, fading support, ask-a-person messaging), the rollout and pilot plan, and the ethics analysis. All of these were developed for this event. The repo is linked only as proof of concept.
