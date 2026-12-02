# ElderAssist: point, don't press

**A voice-guided coach that shows older adults the next tap inside the apps they already use, and never presses a risky button for them.**

FRONTIER//26 · SPARK (Ideathon) track · Proof of concept: <https://github.com/ahsash1/ElderAssist>

> Draft prepared for the SPARK submission. Every statistic below comes from the numbered source in the References section. Section 8 explains which parts are already built and which are only proposed.

---

## 1. The problem

Everyday tasks have moved onto phones: booking a ride, seeing a doctor, paying a bill, joining a family video call. Researchers now call these *digital activities of daily living*. Older adults increasingly have to manage them through apps that were not designed with them in mind [9].

**The population that needs this is large and growing.** By 2030, one in six people in the world will be aged 60 or over, and that group is projected to reach 2.1 billion by 2050 [1].

**Owning a phone is not the same as being able to use it.** In the U.S., 78% of adults aged 65 and over own a smartphone, compared with 97% of adults under 50 [4]. In the EU, only 25% of women and 34% of men aged 65–74 had at least basic digital skills in 2023 [5]. Many older adults have the device but not the confidence or skills to get through an unfamiliar app.

**Help usually depends on another person.** A 2026 systematic review describes support for older adults' digital tasks as *technology caregiving*: relational and ongoing work, usually done by family. It carries a real burden, and that burden grows each time apps change [9]. It falls on a population of caregivers that is already stretched: 63 million Americans, one in four adults, provide ongoing care, up by 20 million since 2015 [8].

**When trusted help isn't available, scammers fill the gap.** In 2025 the FBI received 201,266 complaints from people aged 60 and over, reporting $7.748 billion in losses, up 59% on 2024 [6]. "Tech/customer support" fraud was their second-largest loss category, at roughly $1.04 billion [6]. The FTC found that older adults were over four times (324%) more likely than younger people to report losing money to a tech-support scam [7]. These scams pose as the helpful expert who will "fix your phone", typically by getting the victim to grant remote access [16].

**Isolation is part of the picture too.** WHO estimates that social isolation and loneliness affect about a quarter of older people [2]. Loneliness is linked to more than 871,000 deaths a year worldwide [3]. For someone in that position, a phone they can't operate is one more barrier to staying in touch.

**The problem in one sentence:** older adults are expected to do essential tasks in apps they find confusing, and their main options are to wait for a relative, hand control to a stranger, or give up.

## 2. Who it affects

| Group | How the problem shows up |
|---|---|
| **Older adults** with a smartphone but low digital confidence | Can't complete a task alone; feel dependent or embarrassed; are exposed to fake "help" |
| **Family technology caregivers** | Repeated calls and visits to walk a parent through the same screens; worry about scams [8, 9] |
| **Clinics, transport and public services** moving online | People miss services because they can't book or check in through an app |
| **Community organisations** (libraries, senior centres, NGOs) | Teach classes, but the help disappears once the learner is home alone with the phone |

Out of scope: ElderAssist does not address falls, medication adherence or medical monitoring. Those problems are real, but they need different tools. We focus on one problem: **getting through an app, safely, without a person beside you.**

## 3. The solution

ElderAssist is an Android companion that sits on top of whatever app is open, as an *accessibility overlay*. Its design follows what older adults tell researchers they prefer: clear, step-by-step instructions [10, as summarised in 11].

1. **Ask.** The user taps a large floating **Help** button, or picks a task card, and says what they want in plain words: *"I need a ride."*
2. **Point.** ElderAssist reads the current screen through Android's accessibility API and draws a pulsing ring around **the exact button to tap next**. It also shows the instruction in large, high-contrast text and reads it aloud.
3. **Follow.** After each tap it checks the new screen and moves to the next step. If the user switches to another app, guidance pauses and then picks up again when they come back.
4. **Recover.** If nothing matches for 8 seconds, it gives a hint. After 15 seconds it asks an AI model where the user has ended up. The answer is shown in a **different colour** (purple, not orange) and opens with *"I'm not certain, but try…"*, so a guess never looks like a fact.
5. **Stay safe.** ElderAssist **points but does not press.** It acts only when the user explicitly asks it to ("type that for me"). Any action that is irreversible or costs money needs a spoken **"yes"**. That requirement is triggered by the AI's own judgment *and* by a list of dangerous buttons that a person has checked for each app, such as a ride-request button.

![ElderAssist architecture and user flow](build/diagram.png)

*Figure 1. How ElderAssist works. Solid boxes are built and tested in the proof of concept. Dashed boxes are proposed in this submission.*

![Three overlay states: verified step, AI suggestion, safety gate](build/mockups.png)

*Figure 2. What the user sees: a verified step (orange), an AI suggestion when lost (purple, hedged), and the safety gate. Illustrative mockups recreated from the prototype's code. These are not device screenshots, and a generic app is shown.*

### Key features

- **Works inside the apps people already have.** You don't need a special phone, tablet or simplified replacement app.
- **Voice in, voice and visuals out.** Requests are spoken, and every instruction is both spoken and shown in large type.
- **Verified scripts first, AI second.** Common tasks follow step lists checked against real app screens. AI only steps in when the user is lost or asks a free-form question, which keeps answers predictable and keeps costs low.
- **Confidence colours.** Orange means "verified step"; purple means "AI suggestion". The user can always see how much to trust a prompt.
- **Human-verified safety gate.** Payment, booking and sending buttons are blocked behind a spoken confirmation. ElderAssist never asks for remote access.
- **Help without a helper.** ElderAssist doesn't need a family member or technician to take control of the screen, so a scammer has no "just let me in" opening.

## 4. What makes it original

Several tools try to help older adults with phones, but each one gives up something important (detail in the competitor scan, Appendix A):

- **Simplified phones and modes** (Jitterbug, GrandPad, Apple Assistive Access, Samsung Easy Mode, open-source senior launchers) make the phone easier by **replacing or hiding** parts of it [17, 18, 19, 20, 21]. They don't help with the ordinary app someone actually needs, such as their clinic's booking app.
- **AI agents** (Google's Gemini screen automation and research agents like AppAgent and AutoDroid) **do the task for you** [13, 14, 15]. That's convenient, but the user learns nothing and has to trust the agent with money and messages. Google's own help page lists *completing a purchase without your permission* among the mistakes the agent can make [15].
- **Remote support** lets a human take control. It's the same channel that tech-support scammers exploit [7, 16].
- **Research prototypes** come closest. *Synapse* (IMWUT 2022) shows overlay guidance recorded by a family "help-giver" [11], and *GuideMe* (CHI 2026) uses a vision-language model to guide older adults step by step [12]. Both show that in-context guidance works for this group. Neither is built around the safety and scam problems described above.

**ElderAssist's contribution is the combination, with safety as the organising principle:**

1. **Point, don't press.** It teaches the user and leaves them in control by default, and acts only on explicit request.
2. **A two-layer safety gate on irreversible actions.** The AI's judgment is backed by a human-verified list of dangerous buttons for each app, plus a spoken "yes".
3. **Verified first, AI second, with visible confidence.** Deterministic scripts handle known tasks, and the AI handles everything else in a distinct colour with hedged wording.
4. **Scam-resistant help.** No remote access and no human in the loop, so there is no "let me in" step to exploit.

**New in this proposal (not yet built):**

5. **Community-verified task library.** A family member, librarian or volunteer records a task once with the built-in *Capture Mode*. A reviewer checks it, and it ships as a shared "recipe" for everyone. Opt-in health signals flag a recipe when an app update breaks it.
6. **Scam pause.** Because the overlay already understands the screen, it can watch for well-known scam steps, such as being told to install a remote-access app or buy gift cards, and calmly suggest pausing to check with a trusted person. Detection accuracy is an open research question, so we treat this as an experiment, not a promise.
7. **Fading support.** After a user completes a task several times, ElderAssist switches from pointing, to hints, to standing by. The aim is independence rather than permanent reliance. This follows the finding in the Synapse study that trial-and-error practice helped older adults make fewer mistakes later [11].
8. **Ask a person, without giving away the phone.** The user can send a family helper a short text description of *where* they're stuck, with no screen sharing or remote control.

In our scan we did not find a product or open-source project that combines on-device pointing inside arbitrary apps, verified scripts with a visible AI fallback, and a human-verified confirmation gate for irreversible actions.

## 5. Feasibility

### What's already built (proof of concept)

The prototype was built in September 2026 at a JetBrains hackathon at NYU Abu Dhabi, where it placed 3rd of about 40 teams. It runs on a real Android phone. Code review and a test run on 2 Dec 2026 confirm the following:

| Component | Status |
|---|---|
| Accessibility service that reads any foreground app's screen and pauses when the user leaves the target app | Built |
| Guidance engine: step matching, *Pointing → Stuck (8 s) → Lost (15 s) → Finished*, optional steps | Built, written in plain Kotlin with no Android dependencies, covered by unit tests |
| Overlay: pulsing ring around the target, large banner (orange for verified, purple for AI, red for lost, green for done) | Built |
| Spoken instructions (text-to-speech) and voice task selection | Built |
| AI rescue when lost: one call, hard 3-second limit, hedged answer | Built (Anthropic Claude Haiku 4.5) |
| Free-form "Help" question with point / tell / act responses | Built (OpenAI GPT-4o mini) |
| Spoken yes/no confirmation gate and per-task list of irreversible actions | Built; the yes/no matcher defaults to "no" |
| Capture Mode for authoring new tasks from real screen dumps | Built |
| Task library | **One verified task** ("Get a ride" in a ride-hailing app). It deliberately stops before the real ride-request button |
| Automated tests | **18 JVM unit tests pass** (16 guidance tests and 2 template tests) |

Size: about 2,600 lines of Kotlin across a Kotlin Multiplatform project (Android app plus a shared logic module).

**Lessons from building it:**

- Some apps render screens that the accessibility API can't see. The team tried a clinic-booking app and a video-meeting app and dropped both because key screens came back empty. Task authors need to check each app first.
- Text that repeats across screens can stall a step script. The authoring guide in `Tasks.kt` documents how to avoid this.

### Tech stack

Kotlin Multiplatform · Android AccessibilityService and overlay windows · Android SpeechRecognizer and TextToSpeech · Jetpack Compose (launcher) · LLM APIs, called only on the "lost" and "help" paths.

### Cost

- **The core path is free to run.** Matching, pointing and speech all happen on the phone with no network calls.
- **AI calls are rare and small.** A rescue call sends up to 60 short text labels from the screen. We estimate about 1,500 input tokens and 60 output tokens per call. At published prices for Claude Haiku 4.5 ($1 / $5 per million input / output tokens) that is about **$0.002 per call**. With the newer Claude Haiku 5.5 ($0.10 / $0.50) it is about **$0.0002–0.0003**, because its newer tokenizer produces up to about 30% more tokens for the same text [24]. These figures are our estimates, not measurements.
- **Before public release** the API keys must move off the phone, because the prototype compiles them into the app. A small serverless proxy would hold them, add rate limits and strip personal data. Free hosting tiers are likely to cover a pilot, but we would confirm that before committing.

### Rollout plan

| Phase | Timing | Work |
|---|---|---|
| 0. Prototype | Done (Sep 2026) | Engine, overlay, voice, AI rescue, safety gate, 1 verified task |
| 1. Harden | Months 0–3 | Key proxy and redaction; one LLM provider; 10 common tasks (enlarge text, Wi-Fi, WhatsApp video call, ride booking, clinic check-in…); English and Arabic voices first; the in-app disclosure and consent screen required by Google Play [22] |
| 2. Pilot | Months 3–6 | 20–30 older adults through a senior centre or university community programme, with ethics approval and informed consent; measure the outcomes in Section 6 |
| 3. Community | Months 6–12 | Recipe library and reviewer workflow, fading support, helper message; scam-pause experiment; open-source release and partnerships with libraries and NGOs |

## 6. Impact

**Who benefits:** older adults gain independence and confidence; family caregivers get fewer repeat "how do I…" calls; scammers lose a pretext; services reach people who would otherwise drop off.

**How we'll measure it (pilot, Phase 2):**

| Outcome | Measure |
|---|---|
| Task success | % of set tasks completed without human help, with vs. without ElderAssist |
| Efficiency | Time on task; number of wrong taps |
| Skill growth | Change on the Mobile Device Proficiency Questionnaire (MDPQ), a validated measure for older adults [23] |
| Caregiver load | Weekly count of "phone help" requests to family (short diary) |
| Trust and safety | Count of consequential actions taken without confirmation (target: zero); share of AI suggestions that were right |
| Usability and confidence | Standard usability questionnaire and a self-confidence rating after each session |

These are hypotheses for the pilot to test. We are not claiming any results yet.

## 7. Risks and ethics

| Risk | Mitigation |
|---|---|
| **Privacy.** An accessibility service can see everything on screen. | Matching runs on the phone. Only short text labels (no images) are sent, and only on the "lost" or "help" path. Numbers and emails are redacted before sending (Phase 1). Nothing is logged by default. Capture Mode is for task authors only and its dumps stay on the device. Our own prototype showed how easily raw screen dumps pick up personal details, which is why we treat them as sensitive data. |
| **Consent and dignity** | The older adult enables the service themselves and can stop it at any time with a large STOP button. Caregivers can't switch it on or watch remotely. Wording is respectful, never childish. |
| **Wrong guidance or AI mistakes** | Verified scripts come first. AI suggestions are visibly marked and hedged. Irreversible actions always need a spoken "yes". |
| **Misuse as spyware** (accessibility services are a known malware vector) | No remote viewing, no data upload beyond the minimal AI call, and open-source code that anyone can audit. |
| **Accessibility for seniors** | Large type (46 px banners), high contrast, every instruction spoken, one step at a time, a movable Help button. Still to do: test with users who have hearing, vision, tremor and cognitive impairments, and with multiple languages and low-cost phones. |
| **Platform policy** | Google Play requires a prominent in-app disclosure and a policy declaration for apps using the AccessibilityService API [22]. We will follow that path rather than rely on any exemption. |
| **Apps change** | Opt-in recipe health signals and community review; the AI fallback covers the gap until a recipe is fixed. |
| **Over-reliance** | Fading support aims for independence (Section 4, item 7). |

## 8. Roadmap

- **Built:** Section 5 table.
- **Next 3 months:** safety and privacy hardening, 10 tasks, two languages, Play-ready consent flow.
- **3–6 months:** ethics-approved pilot.
- **6–12 months:** community recipe library, fading support, helper message, scam-pause experiment.
- **Later:** on-device language models for the AI fallback (so screen text never leaves the phone), more languages, and an iOS version if Apple's accessibility APIs allow it.

## 9. References

1. World Health Organization. *Ageing and health* (fact sheet), 1 October 2025. <https://www.who.int/news-room/fact-sheets/detail/ageing-and-health>
2. World Health Organization. *Mental health of older adults* (fact sheet), 20 July 2026. <https://www.who.int/news-room/fact-sheets/detail/mental-health-of-older-adults>
3. World Health Organization. *Social connection linked to improved health and reduced risk of early death* (news release on the WHO Commission on Social Connection report), 30 June 2025. <https://www.who.int/news/item/30-06-2025-social-connection-linked-to-improved-heath-and-reduced-risk-of-early-death>
4. Pew Research Center. *What we know about internet use, smartphone ownership and digital divides in the U.S.*, 8 January 2026 (survey of U.S. adults, Feb 5–June 18, 2025). <https://www.pewresearch.org/short-reads/2026/01/08/internet-use-smartphone-ownership-digital-divides-in-u-s/>
5. Eurostat. *Digital skills in 2023: impact of education and age*, 22 February 2024. <https://ec.europa.eu/eurostat/web/products-eurostat-news/w/ddn-20240222-1>
6. Federal Bureau of Investigation, Internet Crime Complaint Center. *2025 IC3 Annual Report* (Elder Fraud section, pp. 44–47), 2026. <https://www.ic3.gov/AnnualReport/Reports/2025_IC3Report.pdf>
7. U.S. Federal Trade Commission. *Protecting Older Consumers 2025–2026: A Report of the Federal Trade Commission*, 19 October 2026. <https://www.ftc.gov/reports/protecting-older-consumers-2025-2026-report-federal-trade-commission>
8. National Alliance for Caregiving and AARP. *Caregiving in the US 2025*. <https://www.caregiving.org/research/caregiving-in-the-us/>
9. Chattopadhyay, D. & Mubashshira, T. *Technology Caregiving: Reframing How Older Adults Are Supported in Everyday Digital Activities*. arXiv:2608.23751, 2026 (systematic review of 36 articles). <https://arxiv.org/abs/2608.23751>
10. Pang, C., Wang, Z. C., McGrenere, J., Leung, R., Dai, J. & Moffatt, K. *Technology Adoption and Learning Preferences for Older Adults: Evolving Perceptions, Ongoing Challenges, and Emerging Design Opportunities*. CHI 2021. doi:10.1145/3411764.3445702
11. Jin, X., Hu, X., Wei, X. & Fan, M. *Synapse: Interactive Guidance by Demonstration with Trial-and-Error Support for Older Adults to Use Smartphone Apps*. Proc. ACM IMWUT 6(3), Article 121, 2022. doi:10.1145/3550321 · <https://arxiv.org/abs/2209.09596>
12. Fang, K., Zhang, J., Ni, S.-T., Hui, P. & Wang, Y. *GuideMe: A VLM-Based System Assisting Independent Smartphone Learning for Older Adults*. CHI 2026. doi:10.1145/3772318.3791448
13. *AppAgent: Multimodal Agents as Smartphone Users*. arXiv:2312.13771, 2023. <https://arxiv.org/abs/2312.13771>
14. *AutoDroid: LLM-powered Task Automation in Android*. arXiv:2308.15272, 2023. <https://arxiv.org/abs/2308.15272>
15. Google. *Android's Agentic Future: Building Gemini Intelligence on a Foundation of Security & Privacy*, 12 May 2026, <https://blog.google/security/android-gemini-intelligence-security-privacy/>; and Gemini Apps Help, *Ask Gemini to handle your multi-step tasks in select Android apps*, <https://support.google.com/gemini/answer/16940971>
16. U.S. Federal Trade Commission, Consumer Advice. *How To Spot, Avoid, and Report Tech Support Scams*. <https://consumer.ftc.gov/articles/how-spot-avoid-and-report-tech-support-scams>
17. Apple. *About Assistive Access on iPhone*. <https://support.apple.com/guide/assistive-access-iphone/iphb86e84e2baa/ios>
18. Samsung. *Using Easy Mode on my Samsung Phone*. <https://www.samsung.com/ae/support/mobile-devices/using-easy-mode-on-my-samsung-phone>
19. Lively. *Jitterbug smartphones for seniors* (product pages). <https://shop.lively.com/>
20. TechRadar. *GrandPad senior tablet review*. <https://www.techradar.com/reviews/grandpad>
21. Open-source senior launchers: *BaldPhone* (<https://github.com/UriahShaulMandel/BaldPhone>) and *Elder Launcher* (<https://github.com/itsarjunsinh/elder_launcher>).
22. Google Play Console Help. *Use of the AccessibilityService API*. <https://support.google.com/googleplay/android-developer/answer/10964491>
23. Roque, N. A. & Boot, W. R. *A New Tool for Assessing Mobile Device Proficiency in Older Adults: The Mobile Device Proficiency Questionnaire*. Journal of Applied Gerontology, 2018. PMID 27255686.
24. Anthropic. *Claude API pricing*. <https://platform.claude.com/docs/en/about-claude/pricing> (rates checked 2 December 2026).

## Appendix A. Competitor scan (summary)

| Approach (examples) | Works inside the apps you already use? | Shows you where to tap, you stay in control? | Does the task for you? | Needs another person or special device/plan? | Status |
|---|---|---|---|---|---|
| **Senior phones and tablets** (Lively Jitterbug, GrandPad) [19, 20] | Its own simplified phone or closed tablet | No | No | Dedicated device + service plan/subscription; Jitterbug plans include a 24/7 human support team; GrandPad family admins manage features | Commercial |
| **Simplified modes and launchers** (Apple Assistive Access, Samsung Easy Mode, BaldPhone, Elder Launcher) [17, 18, 21] | Simplifies the home screen and, for Assistive Access, offers streamlined versions of selected apps; doesn't guide inside other apps | No | No | Assistive Access is set up by a "trusted supporter" | Built-in or free / open source |
| **AI phone agents** (Google Gemini screen automation; research: AppAgent, AutoDroid) [13, 14, 15] | Yes (Gemini: *select* apps only) | No | **Yes** | Gemini: recent devices only (e.g. Pixel 10/11, Galaxy S26 series), 18+, selected countries; confirms before purchases, but Google lists "completing a purchase … without your permission" as a known mistake | Beta / research |
| **Remote support** (a relative or technician takes control via a remote-access app) [7, 16] | Yes | No | Yes, by a human | Another person; scammers use the same channel ("ask for remote access") | Widely available |
| **Research guidance prototypes** (Synapse, IMWUT 2022; GuideMe, CHI 2026) [11, 12] | Yes (overlay / floating window) | **Yes** | Synapse's Basic mode can tap the highlighted item | Synapse: a help-giver records each tutorial by demonstration; GuideMe uses a VLM | Lab studies (Synapse: 18 participants aged 60–74) |
| **ElderAssist** | **Yes** | **Yes** (default) | Only if explicitly asked; irreversible actions need a spoken "yes", triggered by the AI **and** a human-verified button list | **No**: on an ordinary Android phone, no helper or remote access | Working prototype, public repo |

The positioning is our own assessment, based on the cited product pages and papers. `04-competitor-scan.md` in the repo has more detail.

## Acknowledgements and AI disclosure

- **Runtime AI services in the prototype:** Anthropic Claude Haiku 4.5 (lost-user rescue) and OpenAI GPT-4o mini (Help questions).
- **AI help with this proposal:** research gathering, drafting and editing were assisted by Claude (Anthropic) via Claude Code. The team checked every statistic against its source, and all final wording and decisions are ours.
- **Open-source building blocks:** Kotlin Multiplatform and Compose Multiplatform (JetBrains), Android SDK, Gradle.
- **Prior work:** the prototype was first built at a JetBrains hackathon at NYU Abu Dhabi in September 2026. This FRONTIER//26 submission is the expanded proposal, and the repo is linked as proof of concept.
