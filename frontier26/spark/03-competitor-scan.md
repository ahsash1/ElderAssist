# HerdAhead: competitor scan and originality

Sources for every row are in `02-research-brief.md`. "?" means we couldn't confirm it from a public source.

## Comparison

| | Who detects the herd | Who gets the alert | Says *where it's heading* | Only alerts people in the path | "All clear" message | Residents confirm / deny alerts | Open source, low cost | Evaluated? |
|---|---|---|---|---|---|---|---|---|
| **Valparai EIN** (NCF, Tamil Nadu) | Human spotters | Residents (SMS, TV, LED beacons) | Partly (in the message text) | Rough (~2 km of the herd) | ? | No | Low cost; not a software product | Deaths reported falling from ~3 to ~1 a year |
| **Hassan system** (Karnataka Forest Dept.) | Human spotters + task force | Residents (SMS, voice, LED, WhatsApp, boards; in Kannada) | ? | No (scheduled region-wide alerts + ad hoc) | ? | No | Government-run | Two deaths in 2018 where alerts were ignored |
| **Karnataka collars** | Satellite collars on 25 elephants | Response teams, planters, communities | Yes (GPS track) | Partly | ? | No | Collars are costly and need a vet team | Authors say "pending" |
| **TrailGuard AI** (RESOLVE, West Bengal) | AI cameras | Forest officers + communities | Location of camera | No | ? | No | Run by RESOLVE and partners | Response 1–5 h → 18 min; no deaths near cameras in pilot |
| **Railway AI cameras** (Madukkarai) | AI cameras / sensors | Train crews, control room | n/a | n/a | n/a | No | Government | Railway-focused |
| **Amrita ElephantWatch** | AI camera nodes | Rural communities (SMS + image) | ? | ? | ? | ? | ? | ? |
| **HaatiApp** (Aaranyak, Assam) | Tracking + resident reports | App users near herds | ? | Proximity-based | ? | Residents can report | App (needs smartphone) | ? |
| **EarthRanger virtual fence** (Malawi) | Collars | Rangers + village response units | Yes | Geofence crossing | ? | No | Collars are costly; software terms not checked | ? |
| **HerdAhead (ours, proposed)** | **AI camera nodes + resident missed-call reports, fused** | **Only hamlets ahead of the herd** (voice, SMS, LED) | **Yes: direction + rough ETA** | **Yes (path-aware)** | **Yes** | **Yes: 1 = saw it, 2 = didn't** | **Yes, all named OSS** | **Built-in measurement plan** |

## Where HerdAhead is honestly new

None of the individual parts are new. Camera detection exists (TrailGuard, ElephantWatch), as do local-language voice and SMS alerts (Hassan) and LED beacons (Valparai). What we haven't found in any source is the **combination**, plus three design choices:

1. **Fusion of machines and people.** Camera nodes and residents' one-tap / missed-call reports feed the same herd track. Cameras cover the night and thick cover that human spotters miss, and people cover the ground between cameras.
2. **Path-aware alerts.** From two or more sightings, HerdAhead estimates heading and warns only the hamlets **ahead** of the herd, with an ETA band ("within about 30 minutes"). It then sends **"all clear"** when the herd has passed. The aim is fewer, sharper alerts, a direct answer to the alert-fatigue problem documented in Hassan.
3. **A trust feedback loop.** Every alert asks recipients to press 1 if they saw elephants and 2 if they didn't. That measures false alarms per node and per village, tunes thresholds, and gives an evaluation that the Karnataka paper says is still missing.

We also keep it **open and cheap**: MIT/Apache detectors, SPARROWmini-style nodes and open telephony. A forest division or NGO can then run it without being tied to one vendor.

## Prior hackathon projects
"AI camera plus SMS alert" is an obvious idea, and other student teams may have built versions of it. We didn't use any other team's hackathon project, text or design. Our originality claim rests on path-aware alerting, all-clear messages and the confirm/deny loop, not on "AI camera + SMS".
