// wf-kit.jsx — low-fi sketchy wireframe primitives for TutAI
// Hand-drawn vibe: paper white + charcoal ink + one warm accent.
// Exposes WF + components on window for the direction files to use.

const WF = {
  paper:  '#fbfaf6',
  paper2: '#f3f0e8',
  ink:    '#2b2824',
  ink60:  'rgba(43,40,36,0.6)',
  ink40:  'rgba(43,40,36,0.4)',
  ink25:  'rgba(43,40,36,0.22)',
  accent: '#d8693a',          // oklch(~0.66 0.15 45) warm clay
  accentSoft: '#f3d9c8',
  font:   '"Patrick Hand", "Comic Sans MS", cursive',
  mono:   'ui-monospace, "SF Mono", Menlo, monospace',
};

// one-time sketchy CSS
if (typeof document !== 'undefined' && !document.getElementById('wf-styles')) {
  const s = document.createElement('style');
  s.id = 'wf-styles';
  s.textContent = `
  .wf-box{border:2px solid ${WF.ink};background:${WF.paper};
    border-radius:255px 12px 225px 15px/15px 225px 18px 255px;}
  .wf-box.r1{border-radius:15px 225px 15px 255px/255px 15px 225px 15px;}
  .wf-box.r2{border-radius:200px 18px 12px 220px/14px 210px 16px 240px;}
  .wf-box.r3{border-radius:18px;}
  .wf-soft{border:2px solid ${WF.ink25};}
  .wf-dash{border-bottom:2px dashed ${WF.ink25};}
  .wf-btn{border:2px solid ${WF.ink};background:${WF.paper};color:${WF.ink};
    border-radius:140px 10px 130px 12px/12px 120px 14px 150px;
    font-family:${WF.font};cursor:pointer;display:flex;align-items:center;
    justify-content:center;gap:7px;line-height:1;}
  .wf-btn.solid{background:${WF.accent};border-color:${WF.ink};color:#fff;}
  .wf-btn.soft{background:${WF.accentSoft};}
  .wf-u{position:relative;}
  .wf-u::after{content:"";position:absolute;left:-2px;right:-2px;bottom:-4px;height:5px;
    background:${WF.accent};border-radius:60% 40% 55% 45%;opacity:.85;}
  .wf-scribble{background:${WF.ink25};border-radius:3px;display:block;}
  .wf-tap{cursor:pointer;transition:transform .09s ease;}
  .wf-tap:active{transform:scale(.96);}
  .wf-btn{cursor:pointer;}
  `;
  document.head.appendChild(s);
}

// ── Phone screen shell ───────────────────────────────────────
function Screen({ children, pad = 16, style }) {
  return (
    <div style={{ width: '100%', height: '100%', background: WF.paper, color: WF.ink,
      fontFamily: WF.font, display: 'flex', flexDirection: 'column',
      padding: pad, boxSizing: 'border-box', position: 'relative', ...style }}>
      {children}
    </div>
  );
}

function Status({ label }) {
  return (
    <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center',
      fontSize: 12, color: WF.ink40, marginBottom: 10, flexShrink: 0 }}>
      <span>9:41</span>
      <span style={{ fontSize: 11, letterSpacing: 1 }}>{label || ''}</span>
      <span style={{ display: 'flex', gap: 3, alignItems: 'center' }}>
        <Dot/><Dot/><Dot/><span style={{ fontSize: 11 }}>▮</span>
      </span>
    </div>
  );
}
function Dot({ c }) { return <span style={{ width: 5, height: 5, borderRadius: 5, background: c || WF.ink40, display: 'inline-block' }} />; }

// ── text placeholders ────────────────────────────────────────
function Bars({ n = 3, w = ['100%', '92%', '70%'], h = 7, gap = 7, color }) {
  return (
    <div style={{ display: 'flex', flexDirection: 'column', gap }}>
      {Array.from({ length: n }).map((_, i) => (
        <span key={i} className="wf-scribble"
          style={{ width: w[i % w.length], height: h, background: color || WF.ink25 }} />
      ))}
    </div>
  );
}

// ── sketchy primitives ───────────────────────────────────────
function Box({ children, r = 0, soft, className = '', style, ...p }) {
  return <div className={`wf-box${r ? ' r' + r : ''}${soft ? ' wf-soft' : ''}${className ? ' ' + className : ''}`} style={style} {...p}>{children}</div>;
}
function Btn({ children, solid, soft, className = '', style, ...p }) {
  return <div className={`wf-btn${solid ? ' solid' : ''}${soft ? ' soft' : ''}${className ? ' ' + className : ''}`} style={style} {...p}>{children}</div>;
}
function Chip({ children, active, style, onClick }) {
  return (
    <span onClick={onClick} style={{ display: 'inline-flex', alignItems: 'center', gap: 5, padding: '5px 11px',
      border: `2px solid ${active ? WF.ink : WF.ink25}`, borderRadius: '40px 12px 36px 10px/10px 30px 12px 40px',
      background: active ? WF.accentSoft : 'transparent', fontSize: 14, color: WF.ink, whiteSpace: 'nowrap',
      cursor: onClick ? 'pointer' : 'default', ...style }}>
      {children}
    </span>
  );
}

// simple-shape icon in a sketchy circle (no complex SVG)
function Ico({ sym, size = 40, fill, color, ring = true, style }) {
  return (
    <div style={{ width: size, height: size, flexShrink: 0, display: 'flex', alignItems: 'center', justifyContent: 'center',
      border: ring ? `2px solid ${WF.ink}` : 'none', background: fill || 'transparent',
      borderRadius: '60% 40% 55% 45%/50% 55% 45% 50%', fontSize: size * 0.42, color: color || WF.ink, ...style }}>
      {sym}
    </div>
  );
}

// progress ring (two SVG circles — allowed simple shape)
function Ring({ pct = 60, size = 46, label }) {
  const r = (size - 8) / 2, c = 2 * Math.PI * r;
  return (
    <div style={{ position: 'relative', width: size, height: size, flexShrink: 0 }}>
      <svg width={size} height={size}>
        <circle cx={size/2} cy={size/2} r={r} fill="none" stroke={WF.ink25} strokeWidth="5" />
        <circle cx={size/2} cy={size/2} r={r} fill="none" stroke={WF.accent} strokeWidth="5"
          strokeDasharray={c} strokeDashoffset={c * (1 - pct/100)} strokeLinecap="round"
          transform={`rotate(-90 ${size/2} ${size/2})`} />
      </svg>
      <span style={{ position: 'absolute', inset: 0, display: 'flex', alignItems: 'center', justifyContent: 'center',
        fontSize: size * 0.26 }}>{label ?? pct + '%'}</span>
    </div>
  );
}

// thin progress bar
function Bar({ pct = 50, h = 9, style }) {
  return (
    <div style={{ height: h, border: `2px solid ${WF.ink}`, borderRadius: 20, background: WF.paper, overflow: 'hidden', ...style }}>
      <div style={{ width: pct + '%', height: '100%', background: WF.accent }} />
    </div>
  );
}

// back / header bar with simple chevron (line path allowed)
function BackBar({ title, right }) {
  return (
    <div style={{ display: 'flex', alignItems: 'center', gap: 10, marginBottom: 12, flexShrink: 0 }}>
      <svg width="16" height="16" viewBox="0 0 16 16" fill="none" stroke={WF.ink} strokeWidth="2.4" strokeLinecap="round" strokeLinejoin="round"><path d="M10 3L5 8l5 5"/></svg>
      <span style={{ fontSize: 17, flex: 1 }}>{title}</span>
      {right}
    </div>
  );
}

// streak flag (accent dot + count) — no emoji
function Streak({ n = 5, style }) {
  return (
    <span style={{ display: 'inline-flex', alignItems: 'center', gap: 5, fontSize: 13, color: WF.ink, whiteSpace: 'nowrap', ...style }}>
      <span style={{ width: 14, height: 14, background: WF.accent, display: 'inline-block',
        borderRadius: '60% 40% 50% 50%/55% 50% 50% 45%' }} />
      {n} day streak
    </span>
  );
}

// monospace placeholder tag for an illustration/diagram slot
function Slot({ label, h = 70, style }) {
  return (
    <div style={{ height: h, border: `2px dashed ${WF.ink25}`, borderRadius: 8,
      display: 'flex', alignItems: 'center', justifyContent: 'center', gap: 8,
      background: 'repeating-linear-gradient(135deg, transparent, transparent 7px, rgba(43,40,36,0.04) 7px, rgba(43,40,36,0.04) 14px)',
      fontFamily: WF.mono, fontSize: 10.5, color: WF.ink40, letterSpacing: 0.3, textAlign: 'center', padding: 8, ...style }}>
      {label}
    </div>
  );
}

// bottom tab bar with simple-shape icons
function TabBar({ active = 0 }) {
  const items = [['◉', 'Home'], ['▰', 'Learn'], ['◇', 'Practice'], ['▲', 'Progress']];
  return (
    <div style={{ display: 'flex', justifyContent: 'space-around', alignItems: 'center',
      borderTop: `2px solid ${WF.ink}`, paddingTop: 9, marginTop: 'auto', flexShrink: 0 }}>
      {items.map(([ic, l], i) => (
        <div key={l} style={{ display: 'flex', flexDirection: 'column', alignItems: 'center', gap: 3,
          color: i === active ? WF.accent : WF.ink40, fontSize: 11 }}>
          <span style={{ fontSize: 17 }}>{ic}</span>{l}
        </div>
      ))}
    </div>
  );
}

// subject metadata shared across directions
const SUBJECTS = [
  { id: 'math', label: 'Maths',   sym: '÷', pct: 60 },
  { id: 'eng',  label: 'English', sym: 'A', pct: 45 },
  { id: 'hin',  label: 'Hindi',   sym: 'अ', pct: 30 },
  { id: 'evs',  label: 'EVS',     sym: '♣', pct: 80 },
  { id: 'sci',  label: 'Science', sym: '✦', pct: 20 },
  { id: 'sst',  label: 'Social',  sym: '◍', pct: 10 },
  { id: 'cs',   label: 'Computer',sym: '▢', pct: 0 },
  { id: 'gk',   label: 'GK',      sym: '?', pct: 50 },
];

Object.assign(window, { WF, Screen, Status, Dot, Bars, Box, Btn, Chip, Ico, Ring, Bar, BackBar, Streak, Slot, TabBar, SUBJECTS });
