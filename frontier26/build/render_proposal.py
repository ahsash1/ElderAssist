import markdown, sys
md = open(sys.argv[1], encoding='utf-8').read()
body = markdown.markdown(md, extensions=['tables', 'sane_lists'])
css = """
@page { size: A4; margin: 18mm 17mm 20mm; }
body { font-family: Inter, 'DejaVu Sans', sans-serif; color: #1B1F24; font-size: 10.4pt; line-height: 1.5; }
h1 { font-size: 26pt; margin: 0 0 6pt; letter-spacing: -.5px; }
h1 + p strong { font-size: 12.5pt; color: #E8590C; }
h2 { font-size: 15pt; margin: 22pt 0 6pt; padding-top: 6pt; border-top: 2px solid #E2DCD0; break-after: avoid; }
h3 { font-size: 12pt; margin: 14pt 0 4pt; break-after: avoid; }
p, li { margin: 0 0 6pt; }
a { color: #1565C0; text-decoration: none; word-break: break-all; }
blockquote { margin: 8pt 0; padding: 6pt 12pt; background: #FFF1E7; border-left: 4px solid #E8590C; color: #3A3F47; }
table { border-collapse: collapse; width: 100%; margin: 8pt 0 10pt; font-size: 9pt; break-inside: auto; }
th, td { border: 1px solid #D9D3C7; padding: 4pt 6pt; vertical-align: top; text-align: left; }
th { background: #F4F1EA; }
tr { break-inside: avoid; }
img { width: 100%; margin: 6pt 0 2pt; break-inside: avoid; }
p:has(img) + p em { color: #5A5F68; font-size: 9pt; }
code { font-size: 9pt; background: #F4F1EA; padding: 0 3px; border-radius: 3px; }
hr { border: 0; border-top: 1px solid #E2DCD0; margin: 10pt 0; }
ol li { margin-bottom: 3pt; font-size: 9.2pt; }
"""
html = f'<!doctype html><html lang="en"><head><meta charset="utf-8"><base href="../"><title>ElderAssist proposal</title><style>{css}</style></head><body>{body}</body></html>'
open(sys.argv[2], 'w', encoding='utf-8').write(html)
