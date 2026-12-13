# SPARK entry: HerdAhead

Open camera nodes and residents' missed-call reports track elephant herds. Only the hamlets in a herd's path are then warned, by a local-language call, an SMS or a beacon, and told "all clear" afterwards.

## Submit these
| File | What it is |
|---|---|
| `HerdAhead-FRONTIER26-proposal.pdf` | Full proposal (10 pages): problem, solution, diagram, mockups, originality, feasibility, impact, risks and ethics, roadmap, 19 references |
| `HerdAhead-FRONTIER26-deck.pdf` | 12 slides + a references slide (16:9) |
| `HerdAhead-FRONTIER26-deck.pptx` | Same deck, with speaker notes |
| `05-devpost-writeup.md` | Text to paste into the Devpost form |
| `06-pitch-script.md` | Optional 2-minute video script |
| `07-final-checklist.md` | Pre-submission checklist |

## Working notes
| File | What it is |
|---|---|
| `01-idea-shortlist.md` | The three ideas we considered, and why we picked this one |
| `02-research-brief.md` | Every number used, with its source, plus what we couldn't verify |
| `03-competitor-scan.md` | Comparison table and the honest originality argument |
| `proposal.md` | Editable source of the proposal |

## Rebuilding the visuals
Run these from `frontier26/spark/`. They need Node with Playwright, and Python with `markdown` and `python-pptx`.

```bash
node ../build/render_svg.js build/diagram.svg build/diagram.png 1600 840
```

```bash
node ../build/render_svg.js build/mockups.html build/mockups.png 1600 700
```

```bash
node ../build/render_svg.js build/dashboard.html build/dashboard.png 1600 900
```

```bash
node ../build/render_deck.js build/deck.html HerdAhead-FRONTIER26-deck.pdf build/slides
```

```bash
python3 build/make_pptx.py build/slides HerdAhead-FRONTIER26-deck.pptx
```

```bash
python3 build/render_proposal.py proposal.md build/proposal.html && node build/html2pdf.js build/proposal.html HerdAhead-FRONTIER26-proposal.pdf
```

All phone, beacon and map images are illustrative mockups, and the place names in them are invented.
