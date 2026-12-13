"""Build 3:2 Devpost gallery images (1800x1200 CSS px, rendered at 2x)."""
import os, subprocess, html
ROOT = os.path.dirname(os.path.abspath(__file__))
REPO = os.path.abspath(os.path.join(ROOT, '..', '..'))
CSS = """*{box-sizing:border-box;margin:0;padding:0}
body{width:1800px;height:1200px;background:#FBF8F3;font-family:Inter,'DejaVu Sans',sans-serif;color:#1B1F24;display:flex;flex-direction:column;padding:56px 70px 44px}
.k{font-size:22px;font-weight:700;letter-spacing:2.5px;text-transform:uppercase;color:ACC}
h1{font-size:50px;line-height:1.12;font-weight:800;letter-spacing:-.8px;margin:10px 0 8px}
p{font-size:25px;color:#4A4F58;line-height:1.35}
.img{flex:1;min-height:0;display:flex;gap:40px;align-items:center;justify-content:center;margin-top:28px}
.img img{max-width:100%;max-height:100%;object-fit:contain;border-radius:14px;box-shadow:0 10px 30px rgba(0,0,0,.10)}
.f{font-size:17px;color:#8A8F98;margin-top:16px}"""
def page(out, kicker, title, sub, imgs, foot, acc):
    tags = ''.join(f'<img src="file://{os.path.join(REPO, i)}">' for i in imgs)
    doc = f'<!doctype html><html><head><meta charset="utf-8"><style>{CSS.replace("ACC", acc)}</style></head><body><div class="k">{kicker}</div><h1>{html.escape(title)}</h1><p>{sub}</p><div class="img">{tags}</div><div class="f">{foot}</div></body></html>'
    hp = out.replace('.png', '.html'); open(hp, 'w').write(doc)
    subprocess.run(['node', os.path.join(REPO, 'frontier26/build/render_svg.js'), hp, out, '1800', '1200'], check=True)
    os.remove(hp)

S = 'docs/screenshots/'; WEB = 'Web practice phone running the real ElderAssist engine (Kotlin compiled to JavaScript).'
O = '#E8590C'
ship = [
 ('01-overview', 'ElderAssist · FRONTIER//26 SHIP', 'Point, don\'t press: a voice coach that shows the next tap', 'Try it live: ahsash1.github.io/ElderAssist · "Show what the engine sees" outlines every label the engine reads.', [S+'00-overview.png'], WEB),
 ('02-three-features', 'What it does', 'Points at the next tap · says no to "I\'m not sure" · pauses scams', 'Three of the safety and guidance features, all running on-device.', [S+'01-pointing.png', S+'02-safety-check.png', S+'03-scam-pause.png'], WEB),
 ('03-pointing', 'Guidance', 'A ring around the exact thing to tap next, read aloud', 'It follows you screen by screen inside the apps you already use. It points; it never presses for you.', [S+'01-pointing.png'], WEB),
 ('04-safety-check', 'Safety fix', '"I\'m not sure" used to count as yes. Now any hesitation means no', 'Anything that books or pays needs a clear spoken "yes". Regression tests cover phrases like "no, don\'t confirm" and "maybe later".', [S+'02-safety-check.png'], WEB),
 ('05-scam-pause', 'Scam pause', 'Gift-card code screen? Remote-access app? Stop and check first', 'A calm on-device warning, worded from US FTC advice. Nothing is sent anywhere.', [S+'03-scam-pause.png'], WEB),
]
for n, k, t, s, i, f in ship:
    page(os.path.join(ROOT, 'ship', n + '.png'), k, t, s, i, f, O)

B = 'frontier26/spark/build/'; G = '#2E7D32'; M = 'Illustrative mockup. Place names and numbers are invented.'
spark = [
 ('01-title', 'HerdAhead · FRONTIER//26 SPARK', 'Warn the village the herd is walking toward', 'Camera nodes + residents\' missed calls → one herd track → alerts only for the hamlets ahead, then "all clear".', [B+'mockups.png'], M),
 ('02-problem', 'The problem', '2,841 people killed by elephants in India in five years', 'MoEFCC data tabled in Parliament (2019-20 to 2023-24, a minimum). 1,765 elephants have died since 2009-10, 67% electrocuted (RTI via PTI).', [B+'slides/slide-02.png'], 'Sources: PIB release 2035046; ThePrint/PTI, Nov 2026; Muliya et al., Front. Conserv. Sci. 2025.'),
 ('03-architecture', 'How it works', 'See + hear → track → warn ahead, then learn', 'Open-source parts: MegaDetector, SpeciesNet, SPARROWmini, Asterisk, OpenStreetMap. Person images are deleted on the camera node.', [B+'diagram.png'], 'Proposed design. Nothing has been deployed yet.'),
 ('04-response-map', 'For the rapid response team', 'Live track, predicted path, who was warned, who replied', 'Every call ends "press 1 if you saw elephants, 2 if you didn\'t", which measures false alarms per camera and per hamlet.', [B+'dashboard.png'], M),
 ('05-originality', 'Originality', 'Every part is proven. The combination is new', 'Path-only alerts, "all clear" and resident feedback target the documented problem of ignored alerts.', [B+'slides/slide-07.png'], 'Full comparison and sources in the proposal PDF.'),
]
for n, k, t, s, i, f in spark:
    page(os.path.join(ROOT, 'spark', n + '.png'), k, t, s, i, f, G)
print('done')
