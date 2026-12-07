# SPARK: idea shortlist (none of them about elder care)

> **Update (7 Dec 2026):** we chose idea 1. **"Herdwatch" turned out to be an existing livestock-management app** (Ireland and UK), so the idea is now called **HerdAhead**. The research brief also found that local-language voice alerts already exist (Hassan, Karnataka), so the originality claim changed: see `03-competitor-scan.md`. Death figures below were later replaced with the government's primary data (PIB), which differ slightly from the Business Standard series.

Each idea remixes something with **real traction**: a peer-reviewed result, a deployed system or a popular open-source project. It adds a new angle and is buildable from named open-source tools. Every number below was checked against the linked source on 3 Dec 2026. Names are working titles; I'll check for clashes before we commit to one.

---

## 1. HerdWatch: community early warning for elephant encounters ⭐ recommended
**Problem.** Elephants killed **2,853 people in India from 2019 to 2023**: 587, 471, 557, 610 and 628 per year, rising (government data tabled in Parliament, [Business Standard](https://business-standard.com/india-news/over-2-500-people-died-in-5-years-in-human-elephant-conflicts-govt-data-124072600517_1.html)).

**What it borrows (proven pieces):**
- **Valparai Elephant Information Network** (Nature Conservation Foundation, Tamil Nadu): bulk SMS to residents within ~2 km of a herd, local-TV crawls, and red LED beacons triggered by a missed call. Coverage credits it with cutting deaths from about 3 a year to about 1 ([Mongabay India](https://india.mongabay.com/2019/03/ping-elephants-ahead-reducing-human-elephant-conflict-one-sms-at-a-time/amp/), [National Geographic](https://www.nationalgeographic.com/animals/article/151229-elephant-early-warning-text-system-india-tamil-nadu-conservation)). The weakness: it depends on human spotters.
- **MegaDetector** (animal/person/vehicle detector for camera traps; code MIT; [repo](https://github.com/agentmorris/MegaDetector)) and **Google SpeciesNet** (species classifier, Apache-2.0; [repo](https://github.com/google/cameratrapai)).
- **AI cameras for railways** already run in Tamil Nadu (Madukkarai) and on Indian Railways ([IndiaAI](https://indiaai.gov.in/article/tamil-nadu-officially-launches-ai-to-prevent-elephant-death-on-railway-tracks)). That proves detection works, but it protects *trains*, not villages.

**Our new angle.** Bring automated detection to the **village and plantation edge**, where the people die. Low-cost solar camera nodes at known crossing points run detection on-device and send an alert to the community network. The alert goes out by **automated voice call in the local language** (for people who can't read SMS), by SMS and by beacon. Community members can also report sightings with one button. Each alert says *where* the herd is and *which way it's heading*.

**Buildable with:** MegaDetector / SpeciesNet, Raspberry Pi-class hardware, LoRa or GSM, open-source SMS/voice gateways, OpenStreetMap.

**Why it scores well.** It's original (village-scale and voice-first, combining a proven human network with open AI), backed by hard government data, has a clear impact metric (encounters and deaths per village), and has strong visuals. Main risks to address: false alarms, power and connectivity in forests, and privacy (camera nodes also see people, so person detections are discarded on the device).

---

## 2. ShadeShift: hour-by-hour heat-safe work plans for outdoor crews
**Problem.** The ILO estimates **2.41 billion workers** face excessive heat. Heat causes about **22.85 million occupational injuries and 18,970 deaths a year**, and **83.6% of workers in the Arab States** are exposed ([ILO](https://www.ilo.org/resource/news/climate-change-creates-cocktail-serious-health-hazards-70-cent-worlds)). The UAE's rule is a *calendar* rule: no outdoor work in direct sun from 12:30 to 15:00, 15 June to 15 September ([MoHRE](https://mohre.gov.ae/en/media-center/news/3/6/2025/mohre-to-implement-midday-break-for-the-21st-consecutive-year-from-15-june-to-15-september-2025)). But real heat stress depends on humidity, sun and workload, and doesn't stop at 15:00 or on 15 September.

**What it borrows:**
- **HEAT-SHIELD**, an EU occupational heat-warning platform with personalised risk by workload and clothing (peer-reviewed, [IJERPH 2019](https://pmc.ncbi.nlm.nih.gov/articles/PMC6718993/)).
- **OSHA-NIOSH Heat Safety Tool**, English and Spanish only, and no longer receiving updates ([CDC](https://www.cdc.gov/niosh/heat-stress/communication-resources/app.html)).
- **thermofeel**, ECMWF's WBGT/UTCI library (Apache-2.0, [repo](https://github.com/ecmwf/thermofeel)).
- **Open-Meteo** forecast data (CC BY 4.0; free API for non-commercial use only).

**Our new angle.** A foreman gets a forecast-based work/rest timetable for the crew. Workers get voice alerts in their own language (Hindi, Urdu, Bengali, Nepali, Malayalam) when to drink and rest.

**Honest caution.** This space is crowded at hackathons: HeatReserve on Devpost, JalTaap (multilingual heat guidance for Indian workers), Off the Heat. **Originality (25%) would be hard to win.**

---

## 3. TutorBox: an AI maths tutor that works with no internet
**Problem.** Refugee learners' gross enrolment was **37% in secondary and 9% in tertiary education** in 2024 ([UNHCR Refugee Education Report 2025](https://www.unhcr.org/sites/default/files/2025-08/refugee-education-report-2025.pdf)). Camps often have little or no internet.

**What it borrows:**
- **Rori**, a WhatsApp maths tutor in Ghana. A study of about 1,000 students found an effect size of **0.37** at about **$5 per student** ([Henkel et al., arXiv:2402.09809](https://arxiv.org/abs/2402.09809)). But it needs WhatsApp and data.
- **Kolibri**, an offline-first learning platform (MIT, [Learning Equality](https://learningequality.org/kolibri/)).
- **llama.cpp**, which runs small language models offline (MIT).

**Our new angle.** One Raspberry Pi or old laptop serves a classroom over local Wi-Fi. It runs Kolibri plus a small local model that gives Rori-style hints, in the learners' language, and never just the answer.

**Honest caution.** Learning Equality is already pursuing offline AI for Kolibri ([their blog](https://blog.learningequality.org/cutting-edge-ai-for-education-at-the-edge-8d3d8794fdbd)), and AI tutors are everywhere, so originality is weaker. Feasibility and evidence are strong.

---

## Recommendation
**HerdWatch.** It has the clearest originality story for the 25% criterion. Its evidence is government data and a documented working precedent. It's feasible on named open-source models (MegaDetector, SpeciesNet). And it's far enough from ElderAssist that the two entries are obviously different projects. ShadeShift is the strongest local fit for the UAE, but it would compete against several near-identical hackathon projects.
