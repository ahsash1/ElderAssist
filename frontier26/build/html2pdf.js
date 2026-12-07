const { chromium } = require('playwright');
const path = require('path');
(async () => {
  const [,, html, out] = process.argv;
  const b = await chromium.launch();
  const p = await b.newPage();
  await p.goto('file://' + path.resolve(html));
  await p.evaluate(() => document.fonts.ready);
  await p.pdf({ path: out, format: 'A4', printBackground: true, displayHeaderFooter: true,
    headerTemplate: '<span></span>',
    footerTemplate: '<div style="font-size:8px;width:100%;padding:0 17mm;color:#888;font-family:sans-serif;display:flex;justify-content:space-between"><span>ElderAssist · FRONTIER//26 SPARK proposal</span><span><span class="pageNumber"></span> / <span class="totalPages"></span></span></div>',
    margin: { top: '18mm', bottom: '20mm', left: '17mm', right: '17mm' } });
  await b.close();
})();
