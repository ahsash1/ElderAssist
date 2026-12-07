# HerdAhead: warn the village the herd is walking toward

**Open, low-cost camera nodes and residents' one-tap reports are fused into a live herd track. Only the hamlets *ahead* of the herd get a local-language voice call, SMS or beacon with a direction and a rough arrival time. Each alert asks "did you see them?", so the system learns which alerts to trust.**

FRONTIER//26 · SPARK (Ideathon) track · [Team name]

> Every statistic below comes from a numbered source in the References section. Where we couldn't verify a number, such as hardware prices today, we say so instead of guessing. HerdAhead is a proposal: nothing here has been deployed.

---

## 1. The problem

**Elephant encounters kill more than one person a day in India.** India's environment ministry told Parliament that elephants killed **2,841 people in the five years from 2019-20 to 2023-24**. That is 2,727 in the states listed together plus 114 in Kerala, listed separately. Some states have unreported years, so the real total is higher [1].

- Deaths are concentrated in a few states:
  - Odisha 624
  - Jharkhand 474
  - West Bengal 436
  - Assam 383
- Chhattisgarh, Tamil Nadu and Karnataka also had dozens of deaths every year [1].
- The government raised compensation for a death to ₹10 lakh in December 2023, and recommends rapid response teams [1].

**The elephants lose too.** An RTI reply counted 1,765 elephant deaths between 2009-10 and 2025-26 [2]:
- electrocution 67%
- train hits 16%
- poaching 13%
- poisoning 5%

Electrified fences and poisoning are often how people defend crops, so every encounter that's avoided protects both sides.

**The damage is broader than deaths.** In Karnataka alone, 2019–2021 saw about **35,000 crop-raiding incidents** and over **50 deaths**, and about **USD 4.1 million** was paid in compensation [3].

**Most deaths happen in ordinary moments:** walking to work at dawn, going to the toilet at night, cycling home past a plantation. Many of these people would have changed route or stayed inside if they'd known a herd was close and heading their way.

### Who it affects
| Group | How the problem shows up |
|---|---|
| **Villagers and plantation workers** at the forest edge | Walk or cycle through elephant paths at dawn and dusk; often have only a basic phone; may not read SMS comfortably |
| **Forest department rapid response teams** | Have to know where a herd is *now* to move people and guide the herd; hours of delay cost lives [5] |
| **Families of victims and farmers** | Loss of life, crops and homes; compensation claims |
| **The elephants** | Retaliation, electrocution and poisoning [2] |

## 2. What already works, and the gap

Early warning is **proven** in India:

- **Valparai, Tamil Nadu.** Nature Conservation Foundation's Elephant Information Network sends SMS alerts, TV crawls and red LED beacons, all based on human spotters. Mongabay reports that average annual deaths fell from three to one [4].
- **Hassan, Karnataka (copied from Valparai, launched 2017).**
  - Sends SMS alerts, **automated voice calls in Kannada**, LED lights and WhatsApp alerts to more than 35,000 registered numbers [4].
  - Before the system, about five people a year were killed [4].
  - **Two people still died in 2018**, and officials said the victims had **ignored the alerts** [4].
- **TrailGuard AI cameras in Jhargram, West Bengal.**
  - Cut the response team's response time from **1–5 hours to a mean of 18 minutes**. No one was killed or injured near the 30 cameras during the trial, compared with three deaths in the two years before [5].
  - Alerts arrived about **42 seconds** after an image was captured [6].
- **Satellite collars in Karnataka** feed alerts to teams and communities. The authors note that the system's efficacy "is pending" a quantitative assessment [3].

Three gaps remain:
1. **Human spotters miss things.** Valparai- and Hassan-style networks need someone to see the herd, which is hard at night and in thick cover.
2. **Camera systems mostly alert officials.** TrailGuard works, but it is a specialised system run by RESOLVE and its partners. Railway AI cameras protect trains, not villages [7]. Neither gives a forest division an open design it can build and adapt itself.
3. **Alerts that aren't about *you* get ignored.** A region-wide "elephants in the area" message, repeated every day, teaches people to tune out. Hassan's two 2018 deaths are the warning sign [4].

## 3. The solution: HerdAhead

HerdAhead connects three things that exist separately today, using only open tools:

1. **See.** Solar **camera nodes** sit at known crossings: stream beds, plantation gaps, village edges.
   - Each runs the open **MegaDetector** model on-device, based on Microsoft's open **SPARROWmini** design [8–10].
   - The detector flags an "animal". A second open model, **SpeciesNet**, confirms *elephant* [11].
   - Nodes relay tiny messages over a **radio mesh** (SPARROWmini nodes reach up to about 10 km in open terrain) to a gateway with mobile or satellite backhaul [9].
   - **Images of people are discarded on the device and never sent.**
2. **Hear.** Residents, watchers and forest staff report a herd with **one missed call** to a hamlet-specific number, or with one button in a basic app. A missed call costs nothing and works on any phone.
3. **Track.** A small server fuses camera detections and reports into a **herd track**: last seen where, how many, moving which way. It overlays the track on OpenStreetMap paths and the hamlets at the forest edge.
4. **Warn ahead.** When a track has a direction, HerdAhead warns **only the hamlets ahead of the herd**, with a rough arrival band.
   - Message: *"Elephants, about 6, near the stream crossing, moving toward Kallar. May reach the school road in about 30 minutes. Stay inside, avoid the school road."*
   - Channels: an automated **voice call in the local language**, SMS, and LED beacons at junctions, the channels Valparai and Hassan already proved [4].
   - The rapid response team gets the same alert on a map, with the camera thumbnail.
5. **All clear.** When no new sighting has come in for a set time, or the herd is seen beyond the village, the same hamlets get **"all clear"**. People learn that alerts end, which makes the next one worth listening to.
6. **Learn.** Every voice alert ends with *"Press 1 if you saw elephants, 2 if you didn't."*
   - Those answers measure false alarms per node and per hamlet, and tune thresholds.
   - They also give the forest department **evidence** that the system works, which current deployments say they lack [3].

![HerdAhead architecture and alert flow](build/diagram.png)

*Figure 1. How HerdAhead works. Everything is built from named open-source parts. Person images never leave the camera node.*

![Mockups: resident voice call and SMS, LED beacon, response-team map, missed-call report](build/mockups.png)

*Figure 2. What residents see and hear: a voice call in the local language, an SMS followed by "all clear", a missed-call report and an LED beacon. Illustrative mockups; the place names are invented.*

![Mockup of the rapid response team's live map](build/dashboard.png)

*Figure 3. The rapid response team's map: herd track, predicted path, which hamlets were alerted, replies and node health. Illustrative mockup; the places and numbers are invented.*

### Key features
- **Fusion:** camera nodes cover night and thick cover, and people cover the ground between cameras.
- **Path-aware alerts:** fewer, more relevant alerts, each with a direction and an arrival band.
- **"All clear"** messages, so alerts don't feel never-ending.
- **Works on any phone:** voice calls in the local language, SMS and missed-call reporting, with no smartphone or reading needed.
- **Response-team map** with camera thumbnails and herd tracks.
- **Built-in evaluation:** the press-1/press-2 feedback loop.
- **Privacy by design:** person detections are discarded on the node, and phone numbers stay with the local forest division.
- **Open and vendor-neutral:** MIT, Apache and GPL components that a forest division or NGO can run itself.

## 4. Originality

The individual parts are proven, and we say so. AI camera detection exists (TrailGuard [5], Amrita ElephantWatch [12]). So do local-language SMS and voice alerts (Hassan [4]), LED beacons (Valparai [4]) and collar-based geofences (EarthRanger in Malawi [13]). We haven't found any source describing all four of the following together:

1. **Machine and human sightings fused into one track**, rather than separate camera or spotter systems.
2. **Path-aware targeting:** alerts go only to hamlets ahead of the herd, with an arrival band.
3. **"All clear"** messages that close each alert.
4. **A resident confirm/deny loop** that measures false alarms and trust in the field.

Points 2 to 4 attack the documented "ignored alert" problem [4] directly, and point 4 answers the evaluation gap [3]. The full comparison is in `03-competitor-scan.md`.

## 5. Feasibility

### Built entirely on existing open-source parts
| Layer | Component | Licence |
|---|---|---|
| Detection | MegaDetector [8] → SpeciesNet [11] | MIT / Apache-2.0 |
| Node design | SPARROWmini: Pi Zero 2 W, solar, XBee DigiMesh radio [9] | MIT (software, docs, bill of materials) |
| Gateway / backhaul | SPARROW hub: 4G or LEO satellite [10] | MIT |
| Voice calls, missed calls | Asterisk + a SIP trunk or GSM gateway [14] | GPL-2.0 |
| Optional low-cost messaging mesh | Meshtastic (LoRa) [15] | GPL-3.0 |
| Maps | OpenStreetMap [16] | ODbL |
| Track + alert server | Our code: a small Python service with a database and rules | (would be MIT) |

### How the tracking works (deliberately simple)
- Each sighting records place, time, count and source (camera or person).
- Sightings within about 1 km and 1 hour of each other join one track. Two or more points give a heading.
- From the heading, HerdAhead takes the paths and hamlets inside a forward cone. It estimates an arrival band from walking speed, which is set conservatively and tuned with local staff.
- With only one sighting there's no heading, so every hamlet within a set radius gets the alert. That is today's behaviour, so we're never worse than the current practice.

No machine learning is needed for tracking. That makes it explainable to forest staff and easy to audit.

### Cost structure (honest)
- **Camera nodes.** SPARROWmini publishes a full bill of materials [9]. Raspberry Pi prices rose in 2026 because of memory shortages [17], so we **don't quote a per-node figure** until we've priced a kit with an Indian supplier. The design uses one of the cheapest boards in the range (Pi Zero 2 W).
- **Software:** free and open.
- **Messages:** SMS and voice calls are paid per message to a local carrier or gateway. Path-aware targeting *reduces* this cost compared with region-wide alerts, because fewer people are called.
- **Staff time:** a local coordinator and volunteers, as in Valparai and Hassan [4].

### Rollout
1. **Desk pilot (months 0–3).** Partner with a forest division or NGO that already runs alerts. Replay their historic sighting logs through the tracker to test whether path-aware alerts would have warned the right hamlets, *before* anything is installed.
2. **Field pilot (months 3–12).** Put about 10 nodes at known crossings near a few hamlets. Run HerdAhead *alongside* the existing alert system rather than replacing it. Agree consent and data rules with the village councils (*gram sabhas*).
3. **Scale (year 2+).** Hand the open stack to forest divisions, with a setup guide and training.

## 6. Impact and how we'd measure it

**Goal:** fewer people meet a herd unexpectedly. That means fewer deaths and injuries, and fewer elephants killed in retaliation.

| Measure | How | Why it matters |
|---|---|---|
| Deaths and injuries in pilot vs. comparable villages | Forest department records [1] | The outcome that matters most (slow to show at small scale) |
| **Warning lead time** | Alert time vs. the herd's arrival at the hamlet (camera or report) | TrailGuard shows that time matters [5] |
| **False-alarm rate** | Press 2 answers ÷ all answers, per node and per hamlet | Directly targets alert fatigue |
| **Alerts per person per week** | System logs | Should *fall* vs. region-wide alerts |
| Trust | Short surveys at the start and after 6 months | Will people act on the next alert? |
| Response time | Alert → response team on site | Compare with the 1–5 h baseline reported in West Bengal [5] |

These are **hypotheses to test, not results.**

## 7. Risks and ethics
| Risk | Mitigation |
|---|---|
| **A missed herd** (no camera, no report) | HerdAhead *adds* to existing networks and never replaces them. If there's no heading, it falls back to radius alerts. The ranger map shows coverage gaps. |
| **False alarms** (cattle, shadows) | Two-stage detection (MegaDetector then SpeciesNet), a confidence threshold, and the press-2 feedback loop per node |
| **Privacy:** cameras see people | Person detections are dropped on-device. Images are never stored or sent. Cameras point at crossings, not homes. This is agreed with the *gram sabha* before installation. |
| **Phone numbers** | Held only by the local forest division or partner NGO, with opt-in and opt-out by missed call. Never shared or sold. |
| **Theft or damage to nodes** | Community ownership: nodes sit on land residents choose, and they know what the nodes do |
| **Power and connectivity** | Solar plus battery. Mesh relays to one gateway. Satellite backhaul where there's no mobile network [9, 10]. |
| **Radio rules** | Use radios and bands approved for India. The SPARROWmini radio comes in 868 MHz and 900 MHz versions [9]; we'd check approval or choose an approved alternative. |
| **Poachers using the data** | Herd locations are visible only to the response team. Resident alerts name a landmark and direction, not GPS coordinates. Alerts end with "all clear". |
| **Over-reliance** ("no call means safe") | Every message and training session says: *no alert does not mean no elephants.* |

## 8. Roadmap
| Stage | What | When |
|---|---|---|
| Now | Research, design, this proposal | FRONTIER//26 |
| 1 | Track-and-alert server prototype; replay historic sightings (desk pilot) | 0–3 months |
| 2 | One SPARROWmini-style node on the bench: elephant images in, alert out, person images discarded | 1–3 months |
| 3 | Field pilot with a partner forest division or NGO, alongside their existing alerts | 3–12 months |
| 4 | Evaluate (section 6), publish results and the open setup guide | 12–18 months |
| Later | Other species, such as bears and big cats, with SpeciesNet; other countries with human-elephant conflict | 2+ years |

## 9. Team
| Name | Role |
|---|---|
| [NAME] | [e.g. research and problem framing] |
| [NAME] | [e.g. system design and feasibility] |
| [NAME] | [e.g. design: mockups, deck] |
| [NAME] | [e.g. ethics and community engagement plan] |

## 10. Acknowledgements / Built on
- **Proposed components:**
  - MegaDetector (MIT)
  - SpeciesNet (Apache-2.0)
  - SPARROW and SPARROWmini (MIT, Microsoft AI for Good Lab)
  - Asterisk (GPL-2.0)
  - Meshtastic (GPL-3.0)
  - OpenStreetMap (ODbL)
- **Ideas we build on and credit:**
  - Nature Conservation Foundation's Elephant Information Network (Valparai)
  - the Hassan early-warning system
  - RESOLVE's TrailGuard AI work with the West Bengal Forest Department
  - the Karnataka collar network
  - EarthRanger
  - HaatiApp
- **AI assistance:** Claude Code (Anthropic) helped research sources, draft this proposal and build the diagram, mockups and slides. The team chose the idea, reviewed every claim and edited the text.
- Mockups are illustrative. Place names in them are invented.

## References
1. Ministry of Environment, Forest and Climate Change. Lok Sabha written reply, 22 Jul 2024, Annexure I (human deaths by elephants, 2019-20 to 2023-24). PIB. https://pib.gov.in/PressReleasePage.aspx?PRID=2035046
2. PTI via ThePrint (Nov 2026). "Electrocution, train hits, poaching and poisoning behind 1,765 elephant deaths since 2009: RTI reply." https://theprint.in/india/electrocution-train-hits-poaching-and-poisoning-behind-1765-elephant-deaths-since-2009-rti-reply/3100249/
3. Muliya, S. K., Kolipakam, V., … Qureshi, Q. (2025). Satellite-telemetry and mass communication based early warning system for human-elephant coexistence in Southern India's agroforestry landscapes. *Frontiers in Conservation Science*, 6. https://www.frontiersin.org/journals/conservation-science/articles/10.3389/fcosc.2025.1640741/full
4. Sridharan, V. (5 Mar 2019). "Ping! Elephants ahead: reducing human-elephant conflict, one SMS at a time." Mongabay India. https://india.mongabay.com/2019/03/ping-elephants-ahead-reducing-human-elephant-conflict-one-sms-at-a-time/
5. JICA DX Lab. TrailGuard AI proof of concept with the West Bengal Forest Department (Aug 2023 – Feb 2024). https://www.jica.go.jp/english/about/dx/jicadx/dxlab/project/detail_2/index.html
6. RESOLVE. "Supporting coexistence through real-time intelligence: a collaboration in West Bengal." https://www.resolve.ngo/news/supporting-coexistence-through-real-time-intelligence-a-collaboration-in-west-bengal
7. IndiaAI. "Tamil Nadu officially launches AI to prevent elephant death on railway tracks." https://indiaai.gov.in/article/tamil-nadu-officially-launches-ai-to-prevent-elephant-death-on-railway-tracks
8. Beery, S., Morris, D., & Yang, S. (2019). Efficient pipeline for camera trap image review. arXiv:1907.06772. Code: https://github.com/agentmorris/MegaDetector
9. Microsoft AI for Good Lab. SPARROWmini (software, documentation and bill of materials, MIT). https://github.com/microsoft/SPARROWmini
10. Microsoft AI for Good Lab. SPARROW. https://github.com/microsoft/SPARROW . Models via Pytorch-Wildlife: Hernandez, A., et al. (2024). Pytorch-Wildlife: A collaborative deep learning framework for conservation. arXiv:2405.12930. https://arxiv.org/abs/2405.12930
11. Gadot, T., et al. (2024). To crop or not to crop: comparing whole-image and cropped classification on a large dataset of camera trap images. *IET Computer Vision*, 18(8), 1193–1208. Code (SpeciesNet): https://github.com/google/cameratrapai
12. Amrita Vishwa Vidyapeetham. ElephantWatch: AI-enhanced elephant detection system. https://www.amrita.edu/project/elephantwatch-ai-enhanced-elephant-detection-system/
13. IFAW. "How an app is helping keep people and elephants safe" (EarthRanger, Kasungu, Malawi). https://www.ifaw.org/international/journal/app-helping-people-elephants-safe-malawi-zambia
14. Asterisk open-source telephony. https://www.asterisk.org/
15. Meshtastic. https://meshtastic.org/
16. OpenStreetMap contributors. https://www.openstreetmap.org/copyright
17. Raspberry Pi Ltd (Feb 2026). "More memory-driven price rises." https://www.raspberrypi.com/news/more-memory-driven-price-rises/
18. CNBC via NBC DFW (13 Aug 2024). "India launches app to lower deaths caused by wild elephants" (HaatiApp, Aaranyak). https://www.nbcdfw.com/news/business/money-report/india-launches-app-to-lower-deaths-caused-by-wild-elephants/3620823/
19. National Geographic. "Text messages prevent deaths by elephants in India." https://www.nationalgeographic.com/animals/article/151229-elephant-early-warning-text-system-india-tamil-nadu-conservation
