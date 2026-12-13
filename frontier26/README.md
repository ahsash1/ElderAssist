# FRONTIER//26 submission pack

> **Plan change (3 Dec 2026):** ElderAssist is now our **SHIP (Buildathon)** entry, and **SPARK** gets a new, non-elder-care idea.
> - `ship/` holds the SHIP work: audit, upgrade options, the Devpost writeup (`03-devpost-writeup.md`), the demo video script (`04-demo-video-script.md`) and the final checklist (`05-final-checklist.md`).
> - `spark/` holds the new SPARK idea, **HerdAhead** (first called HerdWatch, renamed because Herdwatch is an existing livestock app): research, competitor scan, proposal PDF, deck (PDF and PPTX), Devpost text, pitch script and checklist. See `spark/README.md`.
> - The ElderAssist proposal, deck and research below were first written for SPARK. They're **not** submitted to SPARK; they're background for the SHIP entry.

The app's own code lives in the rest of this repo.

## Deliverables
| File | What it is |
|---|---|
| `ElderAssist-FRONTIER26-proposal.pdf` | Full proposal (11 pages): problem, users, solution, originality, feasibility, impact, ethics, roadmap, 24 references |
| `ElderAssist-FRONTIER26-deck.pdf` | 12-slide deck + reference slide (16:9) |
| `ElderAssist-FRONTIER26-deck.pptx` | Same deck as PowerPoint, with speaker notes |
| `proposal.md` | Editable source of the proposal |
| `05-devpost-submission.md` | Text to paste into the Devpost form |
| `06-pitch-video-script.md` | Optional 2-minute video script |
| `07-final-checklist.md` | Pre-submission checklist |

## Working notes
| File | What it is |
|---|---|
| `01-rules-and-schedule.md` | What to check in the rules (deadline, timezone, prior work, AI disclosure) |
| `02-repo-summary.md` | What the prototype does and what's built, tested or missing |
| `03-research-brief.md` | Every statistic used, with its source and how it was checked |
| `04-competitor-scan.md` | Comparison table and originality argument |

## Rebuilding the visuals
Run these from `frontier26/` (needs Node with Playwright, plus Python with `markdown` and `python-pptx`):

```bash
node build/render_svg.js build/diagram.svg build/diagram.png 1600 780
```

```bash
node build/render_svg.js build/mockups.html build/mockups.png 1500 900
```

```bash
node build/render_deck.js build/deck.html ElderAssist-FRONTIER26-deck.pdf build/slides
```

```bash
python3 build/make_pptx.py build/slides ElderAssist-FRONTIER26-deck.pptx
```

```bash
python3 build/render_proposal.py proposal.md build/proposal.html && node build/html2pdf.js build/proposal.html ElderAssist-FRONTIER26-proposal.pdf
```

The phone images are illustrative mockups recreated from the prototype's code, not device screenshots.
