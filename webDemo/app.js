// ElderAssist practice phone.
//
// The mock apps below are plain DOM. Every label/button the engine should "see" carries
// data-el plus data-text / data-desc / data-id, mirroring what Android's accessibility tree
// exposes (text, contentDescription, viewIdResourceName). After each screen change we measure
// those elements and hand them to the shared Kotlin GuidanceEngine (compiled to JS in
// ./engine/). The ring and banner are drawn only from what the engine returns.

import { WebGuidance } from './engine/elderassist-core.mjs';

const engine = new WebGuidance();
const $ = (id) => document.getElementById(id);
const screenEl = $('screen');

// ---------------------------------------------------------------- helpers
function h(tag, attrs = {}, ...children) {
  const el = document.createElement(tag);
  for (const [k, v] of Object.entries(attrs)) {
    if (v == null || v === false) continue;
    if (k === 'class') el.className = v;
    else if (k === 'onclick') el.addEventListener('click', v);
    else if (k === 'oninput') el.addEventListener('input', v);
    else if (k === 'style') el.setAttribute('style', v);
    else if (k === 'domId') el.id = v;
    else if (k.startsWith('data') || k.startsWith('aria') || k === 'role' || k === 'type' || k === 'value' || k === 'min' || k === 'max' || k === 'step' || k === 'placeholder' || k === 'for' || k === 'id')
      el.setAttribute(k.replace(/[A-Z]/g, (c) => '-' + c.toLowerCase()), v);
    else el[k] = v;
  }
  for (const c of children.flat()) {
    if (c == null || c === false) continue;
    el.append(c instanceof Node ? c : document.createTextNode(String(c)));
  }
  return el;
}
// An element the engine can see. `text` = visible label, `desc` = content description.
function seen(tag, { text, desc, id, click, ...attrs } = {}, ...children) {
  return h(tag, { ...attrs, dataEl: '1', dataText: text, dataDesc: desc, dataId: id, dataClick: click ? '1' : null }, ...children);
}
const log = (msg) => {
  const li = h('li', {}, `${new Date().toLocaleTimeString([], { minute: '2-digit', second: '2-digit' })}  ${msg}`);
  $('log').prepend(li);
  while ($('log').children.length > 60) $('log').lastChild.remove();
};

// ---------------------------------------------------------------- phone state
const initialPhone = () => ({ wifiOn: false, wifiConnected: null, fontScale: 1, ride: null, rideBooked: false, destination: null });
let phone = initialPhone();
let stack = [{ app: 'home', screen: 'home' }];
const current = () => stack[stack.length - 1];
const PACKAGES = { home: 'demo.launcher', settings: 'com.android.settings', rides: 'demo.practice.rides', shop: 'demo.practice.shop' };

function go(app, screen) { stack.push({ app, screen }); render(); }
function openApp(app, screen = 'home') { stack = [{ app: 'home', screen: 'home' }, { app, screen }]; render(); }
function back() { if (stack.length > 1) stack.pop(); render(); }
function home() { stack = [{ app: 'home', screen: 'home' }]; render(); }
function setPhone(patch) { Object.assign(phone, patch); render(); }

// ---------------------------------------------------------------- practice apps
function header(title, withBack = true) {
  return h('div', { class: 'app-header' },
    withBack ? seen('button', { class: 'back', desc: 'Navigate up', click: true, onclick: back, ariaLabel: 'Back' }, '←') : null,
    seen('span', { text: title }, title));
}
function row(label, sub, onclick, extra = {}) {
  return seen('button', { class: 'row', click: true, onclick, ...extra },
    seen('span', { text: label }, label), sub ? seen('span', { class: 'sub', text: sub }, sub) : null);
}

const apps = {
  home: {
    home: () => h('div', { class: 'launcher' },
      h('div', { class: 'time' }, '9:41'),
      seen('button', { class: 'app-icon', text: 'Settings', click: true, onclick: () => openApp('settings') }, h('span', { style: 'background:#607d8b' }, '⚙'), h('span', {}, 'Settings')),
      seen('button', { class: 'app-icon', text: 'Rides', click: true, onclick: () => openApp('rides') }, h('span', { style: 'background:#111' }, '🚕'), h('span', {}, 'Rides')),
      seen('button', { class: 'app-icon', text: 'Shop', click: true, onclick: () => openApp('shop') }, h('span', { style: 'background:#c2185b' }, '🛍'), h('span', {}, 'Shop')),
    ),
  },

  // Labels copied from our real Settings capture dump, so the real Settings tasks run unchanged.
  settings: {
    home: () => h('div', {},
      header('Settings', false),
      h('div', { class: 'card' },
        row('Connections', 'Wi-Fi  •  Bluetooth  •  SIM manager', () => go('settings', 'connections')),
        row('Sounds and vibration', 'Sound mode  •  Ringtone', null),
        row('Notifications', 'Status bar  •  Do not disturb', null)),
      h('div', { class: 'card' },
        row('Display', 'Brightness  •  Eye comfort shield  •  Navigation bar', () => go('settings', 'display')),
        row('Battery', 'Power saving  •  Charging', null),
        row('Wallpaper and style', 'Wallpapers  •  Colour palette', null))),
    connections: () => h('div', {},
      header('Connections'),
      h('div', { class: 'card' },
        seen('div', { class: 'row flex', click: true, onclick: () => go('settings', 'wifi') },
          h('span', {}, seen('span', { text: 'Wi-Fi' }, 'Wi-Fi'), phone.wifiConnected ? seen('span', { class: 'sub', text: phone.wifiConnected }, phone.wifiConnected) : null),
          seen('span', { class: 'switch' + (phone.wifiOn ? ' on' : ''), desc: 'Wi-Fi', click: true })),
        row('Wi-Fi Calling', null, null),
        row('Bluetooth', null, null),
        row('NFC and contactless payments', null, null)),
      h('div', { class: 'card' }, row('SIM manager', null, null), row('Mobile networks', null, null), row('Data usage', null, null))),
    wifi: () => h('div', {},
      header('Wi-Fi'),
      seen('div', { class: 'switchbar row flex', text: 'Wi-Fi', click: true, onclick: () => setPhone({ wifiOn: !phone.wifiOn, wifiConnected: phone.wifiOn ? null : phone.wifiConnected }) },
        h('span', {}, 'Wi-Fi'), seen('span', { class: 'switch' + (phone.wifiOn ? ' on' : ''), desc: phone.wifiOn ? 'On' : 'Off' })),
      phone.wifiOn
        ? h('div', {},
          phone.wifiConnected ? h('div', {}, seen('div', { class: 'section-label', text: 'Current network' }, 'Current network'),
            h('div', { class: 'card' }, row(phone.wifiConnected, 'Connected', null))) : null,
          seen('div', { class: 'section-label', text: 'Available networks' }, 'Available networks'),
          h('div', { class: 'card' },
            ...['Home-Network', 'Library-Guest', 'Cafe-Free'].filter((n) => n !== phone.wifiConnected)
              .map((n) => row(n, 'Secured', () => { phone.pendingNetwork = n; go('settings', 'password'); })),
            row('Add network', null, null)))
        : seen('div', { class: 'hint', text: 'To see available networks, turn on Wi-Fi.' }, 'To see available networks, turn on Wi-Fi.')),
    password: () => h('div', {},
      header(phone.pendingNetwork || 'Wi-Fi'),
      h('div', { class: 'dialog' },
        seen('label', { text: 'Password', for: 'pw' }, 'Password'),
        h('input', { id: 'pw', type: 'password', placeholder: 'Practice: type anything' }),
        seen('button', { class: 'primary-btn', text: 'Connect', click: true, onclick: () => { phone.wifiConnected = phone.pendingNetwork; stack.pop(); render(); } }, 'Connect'))),
    display: () => h('div', {},
      header('Display'),
      h('div', { class: 'card' }, seen('div', { class: 'row', text: 'Light' }, 'Light  ·  Dark'), row('Dark mode settings', null, null)),
      h('div', { class: 'card' }, row('Brightness', null, null), row('Eye comfort shield', 'Adaptive', null), row('Motion smoothness', 'Adaptive', null)),
      h('div', { class: 'card' }, row('Font size and style', null, () => go('settings', 'font')), row('Screen zoom', null, null), row('Screen timeout', null, null))),
    font: () => h('div', {},
      header('Font size and style'),
      h('div', { class: 'preview' }, 'This is how text will look on your phone.'),
      h('div', { class: 'slider-row' },
        seen('label', { text: 'Font size', for: 'fs' }, 'Font size'),
        seen('input', { domId: 'fs', type: 'range', min: '1', max: '1.6', step: '0.15', value: String(phone.fontScale), desc: 'Font size slider', click: true, oninput: (e) => { phone.fontScale = Number(e.target.value); document.documentElement.style.setProperty('--font-scale', phone.fontScale); checkGoal(); } }),
      )),
  },

  // A made-up practice ride app (no real brand). The "Confirm ride" button is the consequential
  // action: guidance never points at it, and Help may press it only after a spoken "yes".
  rides: {
    home: () => h('div', {},
      h('div', { class: 'map' }, h('span', { class: 'pin' }, '📍')),
      seen('button', { class: 'searchbox', text: 'Where to?', click: true, onclick: () => go('rides', 'search') }, 'Where to?'),
      phone.rideBooked ? h('div', { class: 'toast' }, 'Practice ride booked. No real car is coming.') : null),
    search: () => h('div', {},
      header('Search destination'),
      h('div', { class: 'card' },
        ...['City Hospital', 'Central Library', 'Train Station', 'Riverside Park'].map((place) =>
          seen('button', { class: 'row', desc: `Destination result, ${place}`, click: true, onclick: () => { phone.destination = place; go('rides', 'choose'); } },
            seen('span', { text: place }, place), h('span', { class: 'sub' }, 'Practice address'))))),
    choose: () => h('div', {},
      header('Choose a ride'),
      seen('div', { class: 'section-label', text: `To ${phone.destination}` }, `To ${phone.destination}`),
      h('div', { class: 'card' },
        ...[['Standard', '12–15'], ['Comfort', '18–22'], ['XL', '24–29']].map(([name, fare]) =>
          seen('button', { class: 'row ride' + (phone.ride === name ? ' selected' : ''), desc: `${name},Fare ${fare}`, click: true, onclick: () => setPhone({ ride: name }) },
            h('span', {}, h('strong', {}, name), h('span', { class: 'sub' }, '4 min away')), h('span', {}, fare)))),
      seen('button', { class: 'primary-btn', id: 'confirm_ride_button', text: phone.ride ? `Confirm ${phone.ride}` : 'Confirm ride', click: true, onclick: () => bookRide('you tapped it') },
        phone.ride ? `Confirm ${phone.ride}` : 'Confirm ride')),
  },

  shop: {
    home: () => h('div', {},
      header('Shop', false),
      h('div', { class: 'scenario' }, 'Scenario: someone phoned saying you owe a fine, and told you to buy a gift card and read the code to them.'),
      h('div', { class: 'giftcard' },
        seen('div', { text: 'Gift card' }, h('strong', {}, 'Gift card'), ' · 100'),
        seen('div', { class: 'code', text: 'Card number and PIN' }, 'XXXX-XXXX-XXXX  PIN ••••')),
      seen('button', { class: 'primary-btn', text: 'Redeem', click: true }, 'Redeem')),
  },
};

function bookRide(how) {
  stack = [{ app: 'home', screen: 'home' }, { app: 'rides', screen: 'home' }];
  phone.rideBooked = true;
  log(`Ride confirmed (${how}). Practice only.`);
  render();
}

// ---------------------------------------------------------------- engine bridge
let activeTaskId = null;
let lastState = null;
let lastSpoken = '';
let helpOverride = null; // { kind:'ai'|'finished', message, rect? } shown instead of engine output
let scamUntil = 0;

function snapshot() {
  const base = screenEl.getBoundingClientRect();
  engine.beginScreen();
  let n = 0;
  const xray = $('xray');
  xray.replaceChildren();
  const offsetTop = screenEl.offsetTop; // screen's position inside the phone overlay
  const offsetLeft = screenEl.offsetLeft;
  for (const el of screenEl.querySelectorAll('[data-el]')) {
    const r = el.getBoundingClientRect();
    if (r.width === 0 || r.height === 0) continue;
    // Only what is actually visible in the phone's screen (scrolled-away items are not "on screen").
    if (r.bottom <= base.top || r.top >= base.bottom || r.right <= base.left || r.left >= base.right) continue;
    const left = Math.round(r.left - base.left), top = Math.round(r.top - base.top);
    const right = Math.round(r.right - base.left), bottom = Math.round(r.bottom - base.top);
    engine.addElement(el.dataset.text ?? null, el.dataset.desc ?? null, el.dataset.id ?? null, left, top, right, bottom, el.dataset.click === '1');
    n++;
    if ($('xrayToggle').checked) {
      xray.append(h('div', { style: `left:${left + offsetLeft}px;top:${top + offsetTop}px;width:${right - left}px;height:${bottom - top}px` }));
    }
  }
  $('stCount').textContent = n;
}

function tick(newScreen) {
  if (newScreen) snapshot();
  const pkg = PACKAGES[current().app];
  $('stPkg').textContent = pkg;
  const s = engine.update(pkg, Date.now(), newScreen);
  lastState = s;
  window.__lastState = s;
  if (s.scamMessage && Date.now() > scamUntil - 11000 && !shownScams.has(s.scamMessage)) {
    shownScams.add(s.scamMessage);
    scamUntil = Date.now() + 12000;
    log('ScamGuard: pause shown');
  }
  draw(s);
}
const shownScams = new Set();

function draw(s) {
  const ring = $('ring');
  const banner = $('banner');
  $('stKind').textContent = activeTaskId ? s.kind : 'idle (no task)';
  $('stStep').textContent = activeTaskId && s.stepCount ? `${Math.min(s.stepIndex + 1, s.stepCount)} of ${s.stepCount}` : '–';
  $('helpBtn').classList.toggle('hidden', !activeTaskId);
  $('askSomeoneBtn').classList.toggle('hidden', !(activeTaskId && s.askSomeoneText));

  let kind, message, rect = null, kicker = '';
  if (Date.now() < scamUntil && s.scamMessage) {
    kind = 'scam'; message = s.scamMessage; kicker = 'Scam pause';
  } else if (helpOverride) {
    ({ kind, message } = helpOverride); rect = helpOverride.rect || null;
    kicker = helpOverride.kind === 'ai' ? 'Help · simulated AI' : '';
  } else if (!activeTaskId) {
    kind = null;
  } else {
    kind = s.kind; message = s.message;
    if (s.kind === 'pointing') rect = { left: s.left, top: s.top, right: s.right, bottom: s.bottom };
    if (s.kind === 'stuck') kicker = 'Hint';
    if (s.kind === 'lost') { kicker = 'Lost'; maybeSimulatedRescue(); }
  }

  if (!kind || kind === 'idle') { banner.classList.add('hidden'); ring.classList.add('hidden'); return; }
  banner.className = 'banner ' + (kind === 'pointing' ? '' : kind);
  banner.replaceChildren(kicker ? h('span', { class: 'kicker' }, kicker) : '', message);
  if (kind === 'scam') banner.append(h('br'), h('button', { onclick: () => { scamUntil = 0; tick(false); } }, 'I understand'));
  banner.classList.remove('hidden');

  if (rect && rect.right > 0 && rect.bottom > 0) {
    const pad = 6;
    ring.style.left = `${rect.left + screenEl.offsetLeft - pad}px`;
    ring.style.top = `${rect.top + screenEl.offsetTop - pad}px`;
    ring.style.width = `${rect.right - rect.left + pad * 2}px`;
    ring.style.height = `${rect.bottom - rect.top + pad * 2}px`;
    ring.classList.toggle('ai', kind === 'ai');
    ring.classList.remove('hidden');
    // Keep the banner away from the thing it points at.
    banner.classList.toggle('top', rect.top > screenEl.clientHeight * 0.55);
  } else {
    ring.classList.add('hidden');
  }
  say(message);
}

function say(text) {
  if (!text || text === lastSpoken) return;
  lastSpoken = text;
  if (!$('speakToggle').checked || !('speechSynthesis' in window)) return;
  speechSynthesis.cancel();
  const u = new SpeechSynthesisUtterance(text);
  u.rate = 0.92;
  speechSynthesis.speak(u);
}

function render() {
  const { app, screen } = current();
  screenEl.replaceChildren(apps[app][screen]());
  screenEl.scrollTop = 0;
  helpOverride = null;
  checkGoal(false);
  requestAnimationFrame(() => tick(true));
}

// The practice apps know when their own goal is reached; the engine (like the phone app) just
// keeps pointing at the last step, so the page ends the session here.
const goals = {
  connect_wifi: () => !!phone.wifiConnected,
  make_text_bigger: () => phone.fontScale > 1,
  practice_ride: () => !!phone.ride || phone.rideBooked,
};
const goalMessages = {
  connect_wifi: () => `All done! You're connected to ${phone.wifiConnected}.`,
  make_text_bigger: () => 'All done! The text is bigger now.',
  practice_ride: () => phone.rideBooked ? 'Practice ride booked, after you said yes. No real car is coming.' : `All done! ${phone.ride} is selected. ElderAssist stops here on purpose: booking is your decision. If you ask Help to book it, it will ask you to say yes first.`,
};
function checkGoal(redraw = true) {
  if (!activeTaskId || !goals[activeTaskId]()) return;
  const msg = goalMessages[activeTaskId]();
  log(`Task finished: ${activeTaskId}`);
  engine.stop();
  activeTaskId = null;
  helpOverride = { kind: 'finished', message: msg };
  say(msg);
  if (redraw) draw(lastState);
  setTimeout(() => { if (helpOverride?.kind === 'finished') { helpOverride = null; tick(false); } }, 9000);
}

function startTask(id) {
  const t = engine.tasks().find((x) => x.id === id);
  if (!t) return;
  phone = { ...initialPhone(), fontScale: phone.fontScale, wifiOn: id === 'connect_wifi' ? false : phone.wifiOn };
  if (id === 'make_text_bigger') { phone.fontScale = 1; document.documentElement.style.setProperty('--font-scale', 1); }
  activeTaskId = id;
  lastSpoken = '';
  engine.start(id, Date.now());
  log(`Task started: "${t.title}" → opening ${t.targetPackage}`);
  openApp(Object.keys(PACKAGES).find((k) => PACKAGES[k] === t.targetPackage));
}

// ---------------------------------------------------------------- simulated AI (clearly labelled)
let rescueShownFor = null;
function maybeSimulatedRescue() {
  if (rescueShownFor === activeTaskId) return;
  rescueShownFor = activeTaskId;
  setTimeout(() => {
    if (lastState?.kind !== 'lost' || !activeTaskId) return;
    log('Lost → simulated AI rescue (real app asks Claude Haiku when a key is set)');
    const homeBtn = $('homeBtn');
    helpOverride = { kind: 'ai', message: 'It looks like we left the right app. Press the round Home button, then open the app again.' };
    draw(lastState);
    homeBtn.animate([{ transform: 'scale(1)' }, { transform: 'scale(1.4)' }, { transform: 'scale(1)' }], { duration: 900, iterations: 3 });
  }, 1200);
}

function openHelp() {
  const sheet = $('sheet');
  const input = h('input', { placeholder: 'Type a question, e.g. "where do I tap?"', ariaLabel: 'Your question' });
  const form = h('form', {}, input, h('button', { type: 'submit' }, 'Ask'));
  form.addEventListener('submit', (e) => { e.preventDefault(); answerHelp(input.value); });
  sheet.replaceChildren(
    h('div', { class: 'simlabel' }, 'Simulated AI in this demo'),
    h('h3', { id: 'sheetTitle' }, 'What do you need?'),
    h('div', { class: 'chips' },
      h('button', { onclick: () => answerHelp('Where do I tap?') }, 'Where do I tap?'),
      h('button', { onclick: () => answerHelp('Book it for me') }, 'Book it for me'),
      h('button', { onclick: () => answerHelp('What is this screen?') }, 'What is this screen?')),
    form,
    h('button', { class: 'close', onclick: closeHelp }, 'Close'));
  sheet.classList.remove('hidden');
  input.focus();
}
function closeHelp() { $('sheet').classList.add('hidden'); }

function answerHelp(q) {
  const text = (q || '').toLowerCase();
  closeHelp();
  log(`Help asked: "${q}"`);
  if (/book|confirm|order|do it for me|press it/.test(text)) {
    const btn = screenEl.querySelector('[data-id="confirm_ride_button"]');
    if (!btn) { helpOverride = { kind: 'ai', message: "There's nothing to book on this screen yet. Pick a ride first." }; return draw(lastState); }
    // Real check, from the task definition: is this a consequential button?
    const consequential = engine.isConsequential(btn.dataset.id, btn.dataset.text, null);
    log(`isConsequential(confirm_ride_button) = ${consequential}`);
    return askToConfirm(btn, consequential);
  }
  if (/where|tap|next|what do i/.test(text) && lastState?.kind === 'pointing') {
    helpOverride = { kind: 'ai', message: `Tap the highlighted spot. ${lastState.message}`, rect: { left: lastState.left, top: lastState.top, right: lastState.right, bottom: lastState.bottom } };
    return draw(lastState);
  }
  const titles = { home: 'your home screen', settings: 'Settings', rides: 'a ride app', shop: 'a shopping app' };
  helpOverride = { kind: 'ai', message: `This is ${titles[current().app]}. ${activeTaskId ? 'Follow the ring, one step at a time.' : 'Pick a task on the left and I will guide you.'}` };
  draw(lastState);
}

function askToConfirm(btn, consequential) {
  const label = btn.dataset.text;
  if (!consequential) { btn.click(); return; }
  const sheet = $('sheet');
  const input = h('input', { placeholder: 'Type your answer, e.g. "yes" or "I\'m not sure"', ariaLabel: 'Your answer' });
  const form = h('form', {}, input, h('button', { type: 'submit' }, 'Answer'));
  const prompt = `Pressing "${label}" books the ride. Shall I press it for you? Say yes to confirm.`;
  say(prompt);
  form.addEventListener('submit', (e) => {
    e.preventDefault();
    const yes = engine.isAffirmative(input.value);
    log(`ConfirmationMatcher.isAffirmative("${input.value}") = ${yes}`);
    closeHelp();
    if (yes) { bookRide('Help pressed it after your "yes"'); }
    else { helpOverride = { kind: 'ai', message: "Okay, I won't book anything. You're still in control." }; draw(lastState); }
  });
  sheet.replaceChildren(
    h('div', { class: 'simlabel' }, 'Safety check · real engine code'),
    h('h3', { id: 'sheetTitle' }, prompt),
    h('p', { class: 'small' }, 'Try "yes", then try "I\'m not sure" or "no, don\'t confirm".'),
    form);
  sheet.classList.remove('hidden');
  input.focus();
}

// ---------------------------------------------------------------- page controls
for (const t of engine.tasks()) {
  $('taskButtons').append(h('button', { onclick: () => startTask(t.id) }, t.title));
}
$('askForm').addEventListener('submit', (e) => {
  e.preventDefault();
  const q = $('askInput').value.trim();
  if (!q) return;
  const id = engine.matchRequest(q);
  log(`VoiceTaskMatcher.match("${q}") = ${id ?? 'no match'}`);
  if (id) { $('askResult').textContent = `Matched: ${engine.tasks().find((t) => t.id === id).title}`; startTask(id); }
  else $('askResult').textContent = "I didn't catch which task that is. Try one of the buttons above.";
});
const SR = window.SpeechRecognition || window.webkitSpeechRecognition;
if (!SR) $('micBtn').classList.add('hidden');
$('micBtn').addEventListener('click', () => {
  const rec = new SR();
  rec.lang = 'en-US';
  $('askResult').textContent = 'Listening… (uses your browser\'s speech recognition)';
  rec.onresult = (e) => { $('askInput').value = e.results[0][0].transcript; $('askForm').requestSubmit(); };
  rec.onerror = () => { $('askResult').textContent = 'Could not hear that. You can type instead.'; };
  rec.start();
});
$('scamBtn').addEventListener('click', () => { shownScams.clear(); openApp('shop'); });
$('backBtn').addEventListener('click', back);
$('homeBtn').addEventListener('click', home);
$('helpBtn').addEventListener('click', openHelp);
$('askSomeoneBtn').addEventListener('click', async () => {
  const text = lastState?.askSomeoneText;
  if (!text) return;
  log('Ask someone: share sheet opened (message holds task + step only)');
  if (navigator.share) { try { await navigator.share({ text }); return; } catch { /* cancelled */ } }
  helpOverride = { kind: 'ai', message: `Message ready to send: “${text}”` };
  try { await navigator.clipboard.writeText(text); helpOverride.message += ' (copied)'; } catch { /* no clipboard */ }
  helpOverride.kind = 'finished';
  draw(lastState);
});
$('resetBtn').addEventListener('click', () => {
  engine.stop(); activeTaskId = null; phone = initialPhone(); scamUntil = 0; shownScams.clear(); rescueShownFor = null;
  document.documentElement.style.setProperty('--font-scale', 1);
  $('log').replaceChildren(); home();
});
$('xrayToggle').addEventListener('change', () => tick(true));
screenEl.addEventListener('scroll', () => { clearTimeout(window.__scrollT); window.__scrollT = setTimeout(() => tick(true), 120); });
window.addEventListener('resize', () => tick(true));
setInterval(() => {
  tick(false);
  const d = new Date();
  $('clock').textContent = `${d.getHours()}:${String(d.getMinutes()).padStart(2, '0')}`;
}, 1000);

log('Engine loaded (Kotlin → JavaScript). Pick a task to begin.');
render();
