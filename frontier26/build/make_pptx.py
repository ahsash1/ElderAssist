"""Build the PPTX from rendered slide PNGs, with speaker notes (a ~2-minute talk track)."""
from pptx import Presentation
from pptx.util import Emu
import sys, os

slides_dir, out = sys.argv[1], sys.argv[2]

NOTES = [
    "Hi, we're [team]. ElderAssist is a voice-guided coach for older adults. Our idea in three words: point, don't press.",
    "Essential tasks like booking a ride, checking in at a clinic or joining a video call now happen in apps. Most older adults own a smartphone, but many lack the skills to follow unfamiliar apps. Scammers exploit that gap: people 60+ reported $7.7 billion in online fraud losses in the U.S. in 2025, and they are four times more likely to lose money to tech-support scams.",
    "Today the options are to wait for family, hand control to someone else, which is exactly what tech-support scammers ask for, or give up. Family 'technology caregiving' is a real and ongoing burden.",
    "With ElderAssist you say what you need. An orange ring shows exactly where to tap, a big banner and a voice explain it, and it follows you screen by screen. If you get lost, an AI suggestion appears in purple, clearly marked as a guess. For anything paid or irreversible, it needs your spoken yes.",
    "Under the hood, verified step scripts run on the phone with no network. AI is used only when you're lost or ask a question, it gets text labels and never images, and everything passes a two-layer safety gate.",
    "Here is what the user sees: orange for verified, purple for AI guesses, and a confirmation gate before anything consequential. These are illustrative mockups recreated from the prototype's code.",
    "What's different: senior phones and launchers replace or simplify the phone; AI agents and remote support take over. Research prototypes show overlay guidance works. We combine it with point-don't-press, a two-layer safety gate, visible AI confidence and scam resistance.",
    "The comparison shows the gap: in-app guidance that keeps the user in control, needs no helper, and no special device.",
    "Our proposal adds four new ideas: community-verified task recipes, a scam pause experiment, fading support that builds independence, and asking a person for help without giving them control.",
    "It's feasible: the prototype already runs on a real Android phone, with 18 passing unit tests. The core path costs nothing to run, and AI calls cost fractions of a cent. Our rollout goes harden, pilot, community.",
    "We'll measure task success, time, skill growth on a validated questionnaire, caregiver help requests, and safety, with a target of zero unconfirmed consequential actions. These are hypotheses, not results.",
    "Privacy, consent and dignity come first: on-device matching, no remote viewing, the user switches it on and can stop it any time. Point, don't press: help that teaches, protects, and never asks for the keys. Thank you.",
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
