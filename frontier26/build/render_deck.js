const { chromium } = require('playwright');
const path = require('path');
(async () => {
  const [,, html, pdfOut, pngDir] = process.argv;
  const b = await chromium.launch();
  const p = await b.newPage({ viewport: { width: 1920, height: 1080 }, deviceScaleFactor: 1 });
  await p.goto('file://' + path.resolve(html));
  await p.evaluate(() => document.fonts.ready);
  await p.pdf({ path: pdfOut, width: '1920px', height: '1080px', printBackground: true, preferCSSPageSize: true });
  if (pngDir) {
    const els = await p.$$('.slide');
    for (let i = 0; i < els.length; i++) {
      await els[i].screenshot({ path: `${pngDir}/slide-${String(i + 1).padStart(2, '0')}.png` });
    }
    const over = await p.$$eval('.slide', ss => ss.map((s, i) => {
      const r = s.getBoundingClientRect();
      const bad = [];
      s.querySelectorAll('*').forEach(e => {
        const q = e.getBoundingClientRect();
        if (q.bottom > r.bottom + 1 || q.right > r.right + 1) bad.push(e.tagName + '.' + e.className);
      });
      return bad.length ? `slide ${i + 1}: ${bad.slice(0, 5).join(',')}` : null;
    }).filter(Boolean));
    console.log(over.length ? over.join('\n') : 'no overflow');
  }
  await b.close();
})();
