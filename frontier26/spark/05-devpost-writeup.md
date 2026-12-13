# SPARK (Ideathon): Devpost submission text for HerdAhead

Paste each block into the matching Devpost field. Fill in the `[BRACKETS]` yourself. Every figure comes from `02-research-brief.md` and is linked inline.

---

## Project name
HerdAhead

## Tagline (under 200 characters)
Open camera nodes and residents' missed-call reports track elephant herds, then warn only the villages in their path, by local-language call, SMS or beacon, and say "all clear" after.

## Track
**SPARK (Ideathon)**

## Attachments and links
- **Proposal PDF:** `HerdAhead-FRONTIER26-proposal.pdf` (10 pages, 19 references)
- **Slide deck:** `HerdAhead-FRONTIER26-deck.pdf` (also as `.pptx` with speaker notes)
- **Visuals for the gallery:** `build/diagram.png` (architecture), `build/mockups.png` (resident alerts), `build/dashboard.png` (response-team map)
- **Pitch video (optional):** [YOUR VIDEO LINK]
- **Source files:** https://github.com/ahsash1/ElderAssist/tree/master/frontier26/spark (needs the branch merged to master first; until then use the branch URL)

---

## Problem
**Elephant encounters kill more than one person a day in India.**
- India's environment ministry reported **2,841 deaths from 2019-20 to 2023-24**. That is a minimum, since some states have unreported years ([PIB, Lok Sabha reply, 2024](https://pib.gov.in/PressReleasePage.aspx?PRID=2035046)).
- Odisha, Jharkhand, West Bengal and Assam account for most of them.
- The elephants lose too: **1,765** have died since 2009-10, **67% of them electrocuted** ([PTI via ThePrint, 2026](https://theprint.in/india/electrocution-train-hits-poaching-and-poisoning-behind-1765-elephant-deaths-since-2009-rti-reply/3100249/)).
- In Karnataka alone, 2019–21 saw about 35,000 crop raids and over 50 deaths ([Muliya et al., 2025](https://www.frontiersin.org/journals/conservation-science/articles/10.3389/fcosc.2025.1640741/full)).

**Early warning works.**
- In Valparai, SMS and beacon alerts helped cut deaths from about three a year to one ([Mongabay India](https://india.mongabay.com/2019/03/ping-elephants-ahead-reducing-human-elephant-conflict-one-sms-at-a-time/)).
- In West Bengal, AI cameras cut response-team response time from 1–5 hours to 18 minutes ([JICA](https://www.jica.go.jp/english/about/dx/jicadx/dxlab/project/detail_2/index.html)).

**But three gaps remain:**
- Human spotters miss herds at night.
- Camera systems mostly alert officials.
- Alerts get ignored. In Hassan, two people died in 2018 after ignoring them ([Mongabay India](https://india.mongabay.com/2019/03/ping-elephants-ahead-reducing-human-elephant-conflict-one-sms-at-a-time/)).

## Solution
HerdAhead joins what works today into one open system:
1. **See.** Solar camera nodes at known crossings run MegaDetector, then SpeciesNet, on the device. The design follows Microsoft's open SPARROWmini node. **Images of people are deleted on the node.**
2. **Hear.** Residents report a herd with one **free missed call** to their hamlet's number, from any phone.
3. **Track.** A server fuses camera and human sightings into one herd track: where, how many, which way.
4. **Warn ahead.** Only the hamlets **in the herd's path** get a voice call in the local language, plus SMS and a junction beacon, with an arrival band: *"may reach the school road in about 30 minutes."*
5. **All clear.** The same hamlets hear when it's over.
6. **Learn.** Every call ends with "press 1 if you saw elephants, 2 if you didn't". That measures false alarms per camera and per hamlet, and gives the evaluation current systems say they lack.

## Key features
- Camera and people sightings fused into one track
- Path-only alerts with an arrival band (falls back to today's radius alert when there's no heading)
- "All clear" messages
- Works on basic phones: local-language voice, SMS, missed-call reports
- A live map for the response team
- A built-in feedback loop
- Privacy by design
- Fully open source

## What's original
The parts are proven, and we credit them: AI cameras (TrailGuard, ElephantWatch), local-language SMS and voice alerts (Hassan), beacons (Valparai). What we couldn't find anywhere is their combination with three new design choices:
- **path-aware targeting**
- **all-clear messages**
- **a resident confirm/deny loop**

All three aim at the documented "ignored alert" problem. The comparison table is in the proposal.

## Feasibility
- **Open stack:**
  - MegaDetector (MIT) and SpeciesNet (Apache-2.0)
  - SPARROWmini and SPARROW (MIT, including the bill of materials)
  - Asterisk for calls (GPL-2.0)
  - OpenStreetMap (ODbL)
  - Our own tracker: simple rules, no black box
- **Cost:** the software is free. We don't quote a hardware price until we've priced a full kit, because Raspberry Pi prices rose in 2026. Path-only alerts mean fewer paid calls and SMS than region-wide alerts.
- **Rollout:**
  1. A desk pilot replaying a partner's historic sighting logs.
  2. A ~10-node field pilot running alongside existing alerts, with gram sabha consent.
  3. An open toolkit for forest divisions.

## Impact and measurement
- **Main goal:** fewer deaths and injuries than in comparable villages.
- **We'd also track:**
  - warning lead time
  - false-alarm rate
  - alerts per person per week
  - trust (surveys)
  - response time
- Every encounter avoided also protects elephants from retaliation.
- These are hypotheses to test, not results.

## Risks and ethics
- **Privacy:**
  - Person images never leave the node.
  - Exact herd locations stay with the response team, which also makes the data less useful to poachers.
  - Phone numbers are opt-in and held locally.
- **Never a replacement:** HerdAhead never replaces existing networks.
- **Clear messaging:** every message says "no alert does not mean no elephants".

## Research and references
19 sources, including government data, peer-reviewed papers, project pages and reporting. See the proposal PDF. Key sources are linked above.

---

## Team members and roles
| Name | Role |
|---|---|
| [NAME] | [e.g. research and problem framing] |
| [NAME] | [e.g. system design and feasibility] |
| [NAME] | [e.g. design: mockups, deck] |
| [NAME] | [e.g. ethics and community engagement plan] |

## Built with (Devpost tags)
megadetector · speciesnet · pytorch-wildlife · raspberry-pi · sparrow · asterisk · openstreetmap · python · sms · ivr · edge-ai · computer-vision · playwright · html · css · svg

## Tools and technologies (credit list)
- **Proposed system:**
  - MegaDetector (MIT)
  - SpeciesNet (Google, Apache-2.0)
  - SPARROW and SPARROWmini, with Pytorch-Wildlife models (Microsoft AI for Good Lab, MIT)
  - Asterisk (GPL-2.0)
  - Meshtastic (optional, GPL-3.0)
  - OpenStreetMap (ODbL)
  - Python
- **Making the submission:** HTML, CSS and SVG for the diagram, mockups and slides; Playwright (Apache-2.0) to render them; python-markdown and python-pptx to build the PDF and PPTX.
- **AI assistance:** Claude Code (Anthropic) helped find and check sources, draft the proposal and writeup, and build the diagram, mockups and slides. The team chose the idea, reviewed every claim and edited the text. [ADD any other AI tools you used, or "none".]
- **Ideas credited:**
  - Nature Conservation Foundation's Elephant Information Network (Valparai)
  - the Hassan early-warning system
  - RESOLVE's TrailGuard AI work in West Bengal
  - the Karnataka collar network
  - EarthRanger
  - HaatiApp
  - Amrita ElephantWatch

## Name note
We first called this idea "HerdWatch", but Herdwatch is an existing livestock-management app, so we renamed it HerdAhead.
