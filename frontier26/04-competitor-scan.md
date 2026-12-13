# Step 4: Competitor scan and originality

Bracketed numbers refer to the proposal's reference list.

## Comparison table

| Approach (examples) | Works inside the apps you already use? | Shows you where to tap, you stay in control? | Does the task for you? | Needs another person or special device/plan? | Status |
|---|---|---|---|---|---|
| **Senior phones and tablets** (Lively Jitterbug, GrandPad) [19, 20] | Its own simplified phone or closed tablet | No | No | Dedicated device + service plan/subscription; Jitterbug plans include a 24/7 human support team; GrandPad family admins manage features | Commercial |
| **Simplified modes and launchers** (Apple Assistive Access, Samsung Easy Mode, BaldPhone, Elder Launcher) [17, 18, 21] | Simplifies the home screen and, for Assistive Access, offers streamlined versions of selected apps; doesn't guide inside other apps | No | No | Assistive Access is set up by a "trusted supporter" | Built-in or free / open source |
| **AI phone agents** (Google Gemini screen automation; research: AppAgent, AutoDroid) [13, 14, 15] | Yes (Gemini: *select* apps only) | No | **Yes** | Gemini: recent devices only (e.g. Pixel 10/11, Galaxy S26 series), 18+, selected countries; confirms before purchases, but Google lists "completing a purchase … without your permission" as a known mistake | Beta / research |
| **Remote support** (a relative or technician takes control via a remote-access app) [7, 16] | Yes | No | Yes, by a human | Another person; scammers use the same channel ("ask for remote access") | Widely available |
| **Research guidance prototypes** (Synapse, IMWUT 2022; GuideMe, CHI 2026) [11, 12] | Yes (overlay / floating window) | **Yes** | Synapse's Basic mode can tap the highlighted item | Synapse: a help-giver records each tutorial by demonstration; GuideMe uses a VLM | Lab studies (Synapse: 18 participants aged 60–74) |
| **ElderAssist** | **Yes** | **Yes** (default) | Only if explicitly asked; irreversible actions need a spoken "yes", triggered by the AI **and** a human-verified button list | **No**: on an ordinary Android phone, no helper or remote access | Working prototype, public repo |

## The gap ElderAssist fills

1. **Teach, don't take over, inside real apps.** Simplified phones and modes make the phone easier but don't help with the app you actually need, such as a clinic's booking app. AI agents and remote support finish the task but take control away, and teach nothing.
2. **Safety as the organising idea.** ElderAssist pairs a verified-first engine (AI shown in a different colour, with hedged wording) with a two-layer confirmation gate. That directly addresses the "agent pressed buy without asking" failure that Google itself lists [15].
3. **Scam-resistant by design.** ElderAssist never needs a stranger or remote access. That's the pretext tech-support scammers rely on, and older adults are over four times more likely to report losing money to those scams [7].
4. **What's honestly *not* new.** In-context, step-by-step overlay guidance for older adults is established in research (Synapse, GuideMe), and those papers show it works. Our originality claim is the **combination** of that guidance with the safety gate, verified-first design with visible AI confidence, and scam resistance, plus the proposed **community recipe library, scam pause, fading support and no-control helper message**.

## Not included (couldn't verify well enough)
ElliQ, Be My Eyes / Be My AI, enterprise digital-adoption platforms (WalkMe, Whatfix) and Gemini Live screen sharing. They're relevant but I didn't verify their current features in enough detail to put them in the table. You can add them if you check them yourself.
