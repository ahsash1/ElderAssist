"""Build the HerdAhead PPTX from rendered slide PNGs, with speaker notes (about a 2-minute talk)."""
from pptx import Presentation
from pptx.util import Emu
import sys, os

slides_dir, out = sys.argv[1], sys.argv[2]

NOTES = [
    "Hi, we're [team]. HerdAhead warns the village a herd of elephants is walking toward, and only that village.",
    "India's environment ministry counted 2,841 people killed by elephants in five years, more than one a day. And 1,765 elephants have died since 2009, two-thirds of them electrocuted. Most people die doing ordinary things: walking to work at dawn, cycling home at dusk.",
    "Early warning already works. Valparai's SMS network cut deaths from about three a year to one, and AI cameras in West Bengal cut response time from hours to 18 minutes. But spotters miss herds at night, camera systems mostly alert officials, and in Hassan two people died in 2018 after ignoring alerts.",
    "HerdAhead does six things: cameras see, residents report with a free missed call, the server fuses both into one track, it warns only the hamlets ahead, it sends all clear, and it learns from 'press 1 if you saw them, 2 if you didn't'.",
    "Everything is built from open parts: Microsoft's SPARROWmini node design, MegaDetector and SpeciesNet, Asterisk for calls and OpenStreetMap. The tracking rules are simple enough for forest staff to audit. Images of people are deleted on the camera.",
    "The response team sees the herd's track, the predicted path, which hamlets were warned and who replied.",
    "None of the parts is new, and we say so. What's new is fusing cameras and people into one track, path-only alerts, all clear, and resident feedback.",
    "The core bet: fewer, sharper alerts get believed. With only one sighting we fall back to today's radius alert, so we're never worse than current practice.",
    "It's feasible: the stack exists, the software is free, and path-only alerts mean fewer paid calls. We start with a desk pilot on a partner's historic sighting logs, before installing anything.",
    "We'd measure deaths and injuries, warning lead time, false alarms, alerts per person, trust and response time. These are hypotheses, not results.",
    "Privacy and consent come first: person images never leave the node, exact locations stay with the response team, and placement is agreed with the gram sabha.",
    "Desk pilot, field pilot, then an open toolkit for forest divisions. HerdAhead: warn the right village, at the right time, then say all clear. Thank you.",
    "References for every figure in the deck. Full URLs are in the proposal PDF.",
]

prs = Presentation()
prs.slide_width, prs.slide_height = Emu(12192000), Emu(6858000)  # 16:9
blank = prs.slide_layouts[6]
files = sorted(f for f in os.listdir(slides_dir) if f.endswith('.png'))
for i, f in enumerate(files):
    s = prs.slides.add_slide(blank)
    s.shapes.add_picture(os.path.join(slides_dir, f), 0, 0, prs.slide_width, prs.slide_height)
    s.notes_slide.notes_text_frame.text = NOTES[i] if i < len(NOTES) else ""
prs.save(out)
print(f"{len(files)} slides -> {out}")
