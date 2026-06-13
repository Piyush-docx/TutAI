// tl-app.jsx — TutAI · Tile Launcher · clickable low-fi prototype
// Subject-first launcher. Tap tiles to navigate. Sketchy wireframe fidelity.

(function () {
  const { useState, useEffect, useContext, createContext } = React;
  const { WF, Status, Bars, Box, Btn, Chip, Ico, Ring, Bar, Streak, Slot, SUBJECTS } = window;

  const PW = 340, PH = 716;
  const NAV_KEY = 'tutai-tl-nav';
  const PROFILE_KEY = 'tutai-profile';
  const LANGS = ['English', 'हिंदी', 'Hinglish'];

  const CHAPTERS = {
    math: ['Fractions', 'Multiplication', 'Shapes & Angles', 'Time & Money', 'Patterns'],
    eng:  ['Nouns', 'Verbs', 'Story: The Kind Crow', 'Tenses', 'Letter Writing'],
    hin:  ['स्वर और व्यंजन', 'मात्राएँ', 'कविता: चिड़िया', 'गिनती', 'वाक्य रचना'],
    evs:  ['Plants Around Us', 'Our Body', 'Water', 'Family & Friends', 'Safety'],
    sci:  ['Light', 'Sound', 'Force & Motion', 'Living Things', 'Materials'],
    sst:  ['Our Country', 'Maps', 'Early Humans', 'Government', 'Resources'],
    cs:   ['Parts of a Computer', 'Using the Mouse', 'Paint', 'Typing', 'Internet Safety'],
    gk:   ['World Around Us', 'Sports', 'Science Facts', 'Famous People', 'Nature'],
  };
  const subjOf = (id) => SUBJECTS.find((s) => s.id === id) || SUBJECTS[0];

  // topics within a chapter (key chapters fleshed out; others fall back to generic)
  const TOPICS = {
    'Fractions': ['What is a fraction?', 'Equivalent fractions', 'Comparing fractions', 'Adding & subtracting'],
    'Multiplication': ['Times tables', 'Multiplying by 10s', 'Word problems', 'Long multiplication'],
    'Shapes & Angles': ['Lines & line segments', 'Types of angles', 'Triangles', 'Circles & curves'],
    'Time & Money': ['Reading a clock', 'AM & PM', 'Counting money', 'Making change'],
    'Patterns': ['Number patterns', 'Shape patterns', 'Growing patterns', 'Making your own'],
    'Light': ['Sources of light', 'How we see things', 'Shadows', 'Reflection'],
    'Sound': ['How sound travels', 'Loud & soft', 'High & low', 'Making music'],
  };
  const topicsOf = (ch) => TOPICS[ch] || ['Introduction', 'Key ideas', 'Worked examples', 'Practice problems'];

  // ── profile ─────────────────────────────────────────────────
  const ProfileCtx = createContext(null);
  const useProfile = () => useContext(ProfileCtx);

  // ── tiny router ─────────────────────────────────────────────
  function useNav() {
    const [stack, setStack] = useState(() => {
      try { const s = JSON.parse(localStorage.getItem(NAV_KEY)); if (s && s.length) return s; } catch {}
      const hasProfile = (() => { try { return !!localStorage.getItem(PROFILE_KEY); } catch { return false; } })();
      return [{ s: hasProfile ? 'home' : 'onboarding', p: {} }];
    });
    const [dir, setDir] = useState('fwd');
    useEffect(() => { try { localStorage.setItem(NAV_KEY, JSON.stringify(stack)); } catch {} }, [stack]);
    const go = (s, p = {}) => { setDir('fwd'); setStack((st) => [...st, { s, p }]); };
    const back = () => { setDir('back'); setStack((st) => (st.length > 1 ? st.slice(0, -1) : st)); };
    const home = () => { setDir('back'); setStack([{ s: 'home', p: {} }]); };
    return { stack, dir, go, back, home, top: stack[stack.length - 1] };
  }

  function Tile({ onClick, children, style, r = 0, className = '', soft }) {
    return <Box r={r} soft={soft} className={'wf-tap ' + className} style={style} onClick={onClick}>{children}</Box>;
  }

  // ══ CORE LOOP SCREENS ══════════════════════════════════════
  function Home({ nav }) {
    const { profile } = useProfile();
    return (
      <ScreenShell>
        <Status />
        <Row style={{ marginBottom: 12 }}>
          <Row style={{ gap: 10, justifyContent: 'flex-start' }}>
            <Tile r={3} onClick={() => nav.go('settings')} style={{ width: 42, height: 42, padding: 0, display: 'flex', alignItems: 'center', justifyContent: 'center', flexShrink: 0 }}>
              <span style={{ fontSize: 18 }}>{(profile.name || 'A')[0]}</span>
            </Tile>
            <div>
              <div style={{ fontSize: 20, lineHeight: 1.05, whiteSpace: 'nowrap' }}>Hi, {profile.name}!</div>
              <div style={{ fontSize: 12.5, color: WF.ink60, whiteSpace: 'nowrap' }}>Class {profile.cls}</div>
            </div>
          </Row>
          <Tile r={2} onClick={() => nav.go('progress')} style={{ padding: '7px 11px' }}><Streak n={5} /></Tile>
        </Row>

        <Tile r={2} onClick={() => nav.go('ask')}
          style={{ padding: '13px 14px', marginBottom: 14, display: 'flex', alignItems: 'center', gap: 11 }}>
          <Ico sym="?" size={30} fill={WF.accentSoft} />
          <div style={{ flex: 1 }}>
            <div style={{ fontSize: 15.5, lineHeight: 1.05 }}>Ask a question</div>
            <div style={{ fontSize: 12, color: WF.ink60, marginTop: 2 }}>Questions or homework — explained, with steps</div>
          </div>
          <span style={{ fontSize: 18 }}>›</span>
        </Tile>

        <div style={{ fontSize: 14, marginBottom: 8 }}>Pick a subject</div>
        <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: 10 }}>
          {SUBJECTS.slice(0, 6).map((s, i) => (
            <Tile key={s.id} r={(i % 3) + 1} onClick={() => nav.go('subject', { id: s.id })}
              style={{ padding: '11px 11px', display: 'flex', flexDirection: 'column', gap: 7, alignItems: 'flex-start' }}>
              <Ico sym={s.sym} size={32} fill={s.pct > 0 ? WF.accentSoft : 'transparent'} />
              <div style={{ fontSize: 15.5 }}>{s.label}</div>
              <Bar pct={s.pct} h={6} style={{ width: '100%' }} />
            </Tile>
          ))}
        </div>

        <Tile r={1} onClick={() => nav.go('chaprevision', { id: 'math' })}
          style={{ marginTop: 12, padding: '12px 14px', display: 'flex', alignItems: 'center', gap: 12, background: WF.accentSoft }}>
          <Ico sym="◇" size={32} />
          <div style={{ flex: 1 }}>
            <div style={{ fontSize: 15.5 }}>Daily Practice</div>
            <div style={{ fontSize: 12, color: WF.ink60 }}>A few quick questions for today</div>
          </div>
          <span style={{ fontSize: 20 }}>›</span>
        </Tile>
      </ScreenShell>
    );
  }

  function Subject({ nav, p }) {
    const { profile } = useProfile();
    const subj = subjOf(p.id);
    const chapters = CHAPTERS[subj.id] || CHAPTERS.math;
    // Fast path: jump straight into a Study Session (2 taps from Home). Resume the last
    // topic if there is one; otherwise start the first chapter's first topic.
    const firstCh = chapters[0];
    const cont = (() => { try { return (JSON.parse(localStorage.getItem('tutai-continue') || '{}'))[subj.id] || null; } catch { return null; } })();
    const learn = cont || { ch: firstCh, topic: topicsOf(firstCh)[0] };
    return (
      <ScreenShell>
        <Status />
        <Row style={{ gap: 10, marginBottom: 14 }}>
          <BackArrow onClick={nav.back} />
          <Ico sym={subj.sym} size={40} fill={WF.accentSoft} />
          <div style={{ flex: 1 }}>
            <div style={{ fontSize: 21, lineHeight: 1 }}>{subj.label}</div>
            <div style={{ fontSize: 12, color: WF.ink60 }}>Class {profile.cls} · {subj.pct}% done</div>
          </div>
          <Ring pct={subj.pct} size={44} />
        </Row>

        <Tile r={2} onClick={() => nav.go('session', { id: subj.id, ch: learn.ch, topic: learn.topic })}
          style={{ padding: '14px 15px', marginBottom: 9, display: 'flex', alignItems: 'center', gap: 12 }}>
          <Ico sym="◉" size={38} fill={WF.accentSoft} />
          <div style={{ flex: 1, minWidth: 0 }}>
            <div style={{ fontSize: 16.5, lineHeight: 1.05 }}>{cont ? 'Continue learning' : 'Start learning'}</div>
            <div style={{ fontSize: 12, color: WF.ink60, marginTop: 3, whiteSpace: 'nowrap', overflow: 'hidden', textOverflow: 'ellipsis' }}>{learn.ch} · {learn.topic}</div>
          </div>
          <span style={{ fontSize: 20 }}>›</span>
        </Tile>

        <Tile r={3} onClick={() => nav.go('revselect', { id: subj.id })}
          style={{ padding: '12px 14px', marginBottom: 10, display: 'flex', alignItems: 'center', gap: 11 }}>
          <Ico sym="▤" size={28} />
          <span style={{ flex: 1, fontSize: 15 }}>Revise</span>
          <span style={{ fontSize: 17 }}>›</span>
        </Tile>

        <Tile r={1} onClick={() => nav.go('exam', { id: subj.id })}
          style={{ padding: '14px 14px', marginBottom: 14, display: 'flex', alignItems: 'center', gap: 11, background: WF.accentSoft }}>
          <Ico sym="★" size={30} />
          <div style={{ flex: 1 }}>
            <div style={{ fontSize: 15.5, lineHeight: 1.05 }}>Exam Prep</div>
            <div style={{ fontSize: 12, color: WF.ink60, marginTop: 2 }}>Practice questions · mock test · important Qs</div>
          </div>
          <span style={{ fontSize: 18 }}>›</span>
        </Tile>

        <div style={{ fontSize: 14, marginBottom: 8 }}>Chapters</div>
        <div style={{ display: 'flex', flexDirection: 'column', gap: 8 }}>
          {chapters.slice(0, 4).map((c, i) => (
            <Tile key={c} r={3} onClick={() => nav.go('chapter', { id: subj.id, ch: c })}
              style={{ padding: '11px 12px', display: 'flex', alignItems: 'center', gap: 10 }}>
              <span style={{ width: 22, height: 22, borderRadius: 22, border: `2px solid ${WF.ink}`, fontSize: 12, flexShrink: 0,
                display: 'flex', alignItems: 'center', justifyContent: 'center', background: i < 2 ? WF.accent : 'transparent', color: i < 2 ? '#fff' : WF.ink }}>{i < 2 ? '✓' : i + 1}</span>
              <span style={{ flex: 1, fontSize: 15 }}>{c}</span>
              <span style={{ fontSize: 18 }}>›</span>
            </Tile>
          ))}
        </div>
      </ScreenShell>
    );
  }

  function Topic({ nav, p }) {
    const { profile } = useProfile();
    const subj = subjOf(p.id);
    const ch = p.ch || 'Fractions';
    const topic = p.topic || ch;
    const small = [
      ['◯', 'Simplify', () => nav.go('answer', { q: `${topic} in simple words`, mode: 'simplify' })],
      ['▤', 'Key points', () => nav.go('revision', { id: subj.id, ch, topics: [topic] })],
      ['◇', 'Practice', () => nav.go('topicq', { id: subj.id, ch, topic })],
    ];
    return (
      <ScreenShell>
        <Status />
        <Row style={{ gap: 8, marginBottom: 10 }}>
          <BackArrow onClick={nav.back} />
          <span style={{ fontSize: 13, color: WF.ink60 }}>{subj.label} › {ch}</span>
        </Row>
        <div style={{ fontSize: 22, marginBottom: 10, lineHeight: 1.15 }}>{topic}</div>
        <Slot label="[ topic illustration ]" h={60} style={{ marginBottom: 12 }} />

        <Btn solid className="wf-tap" onClick={() => nav.go('session', { id: subj.id, ch, topic })}
          style={{ padding: '15px 14px', fontSize: 17, marginBottom: 10, flexDirection: 'column', gap: 4, alignItems: 'flex-start' }}>
          <span style={{ display: 'flex', alignItems: 'center', gap: 8 }}><span style={{ fontSize: 20 }}>◉</span> Learn this topic</span>
          <span style={{ fontSize: 12, fontWeight: 400, opacity: .9 }}>Read, then check yourself · Class {profile.cls}</span>
        </Btn>

        <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr 1fr', gap: 8, marginBottom: 14 }}>
          {small.map(([ic, l, fn]) => (
            <Tile key={l} r={2} onClick={fn}
              style={{ padding: '12px 6px', display: 'flex', flexDirection: 'column', alignItems: 'center', gap: 6 }}>
              <Ico sym={ic} size={28} />
              <span style={{ fontSize: 12.5, textAlign: 'center' }}>{l}</span>
            </Tile>
          ))}
        </div>

        <Box r={1} style={{ padding: '12px 14px', flex: 1, display: 'flex', flexDirection: 'column', gap: 9 }}>
          <span style={{ fontSize: 14 }}>You'll learn</span>
          <Bars n={4} w={['95%', '100%', '80%', '60%']} />
        </Box>
      </ScreenShell>
    );
  }

  function Chapter({ nav, p }) {
    const subj = subjOf(p.id);
    const ch = p.ch || 'Fractions';
    const topics = topicsOf(ch);
    return (
      <ScreenShell>
        <Status />
        <Row style={{ gap: 8, marginBottom: 10 }}>
          <BackArrow onClick={nav.back} />
          <span style={{ fontSize: 13, color: WF.ink60 }}>{subj.label} › Chapter</span>
        </Row>
        <div style={{ fontSize: 22, marginBottom: 2, lineHeight: 1.15 }}>{ch}</div>
        <div style={{ fontSize: 13, color: WF.ink60, marginBottom: 12 }}>{topics.length} topics · pick one to learn</div>
        <Slot label="[ chapter illustration ]" h={56} style={{ marginBottom: 14 }} />

        <div style={{ fontSize: 14, marginBottom: 8 }}>Topics</div>
        <div style={{ display: 'flex', flexDirection: 'column', gap: 8, marginBottom: 'auto' }}>
          {topics.map((t, i) => (
            <Tile key={t} r={(i % 3) + 1} onClick={() => nav.go('topic', { id: subj.id, ch, topic: t })}
              style={{ padding: '12px 13px', display: 'flex', alignItems: 'center', gap: 11 }}>
              <span style={{ width: 24, height: 24, borderRadius: 24, border: `2px solid ${WF.ink}`, fontSize: 12, flexShrink: 0,
                display: 'flex', alignItems: 'center', justifyContent: 'center', background: i === 0 ? WF.accent : 'transparent', color: i === 0 ? '#fff' : WF.ink }}>{i === 0 ? '✓' : i + 1}</span>
              <span style={{ flex: 1, fontSize: 15 }}>{t}</span>
              <span style={{ fontSize: 18 }}>›</span>
            </Tile>
          ))}
        </div>

        <Btn className="wf-tap" onClick={() => nav.go('chaprevision', { id: subj.id, ch })} style={{ padding: '13px', fontSize: 15, marginTop: 12 }}>◇ &nbsp;Practice this chapter</Btn>
      </ScreenShell>
    );
  }

  function Answer({ nav, p }) {
    const { profile } = useProfile();
    const [q, setQ] = useState(p.q || 'Why does ice float on water?');
    const [mode, setMode] = useState(p.mode || 'ask');
    const [lang, setLang] = useState(profile.lang || 'English');
    const [seed, setSeed] = useState(0);
    const [draft, setDraft] = useState('');
    const ask = (nq, m = 'ask') => { if (!nq || !nq.trim()) return; setQ(nq.trim()); setMode(m); setSeed((s) => s + 1); };
    const submitDraft = () => { ask(draft); setDraft(''); };
    const followups = ['What is density?', 'Give me an example', 'Quiz me on this'];

    const Lbl = ({ children }) => <span style={{ fontSize: 13.5, color: WF.ink60 }}>{children}</span>;
    const NumStep = ({ n, w }) => (
      <div style={{ display: 'flex', gap: 9, alignItems: 'center' }}>
        <span style={{ width: 18, height: 18, borderRadius: 18, background: WF.accent, color: '#fff', fontSize: 11, flexShrink: 0, display: 'flex', alignItems: 'center', justifyContent: 'center' }}>{n}</span>
        <Bars n={1} w={[w]} h={8} />
      </div>
    );

    const headerByMode = {
      teacher: ['◉', 'Teaching you, step by step'],
      simplify: ['◯', 'In the simplest words'],
      homework: ['✎', 'Step-by-step solution'],
      ask: ['◉', "Here's the answer"],
    };
    const [hIco, hTxt] = headerByMode[mode] || headerByMode.ask;

    return (
      <ScreenShell>
        <Status />
        <Row style={{ gap: 8, marginBottom: 10 }}>
          <BackArrow onClick={nav.back} />
          <span style={{ flex: 1 }} />
        </Row>

        <Box r={2} style={{ padding: '10px 12px', display: 'flex', alignItems: 'center', gap: 8, marginBottom: 10, background: WF.accentSoft }}>
          <span style={{ fontSize: 15 }}>“{q}”</span>
        </Box>

        <div style={{ display: 'flex', gap: 6, marginBottom: 10 }}>
          {LANGS.map((l) => <Chip key={l} active={lang === l} onClick={() => setLang(l)}>{l}</Chip>)}
        </div>

        <Box key={seed} r={3} style={{ padding: '14px', flex: 1, minHeight: 0, overflowY: 'auto', display: 'flex', flexDirection: 'column', gap: 10, animation: 'wf-fade .35s ease' }}>
          <div style={{ display: 'flex', alignItems: 'center', gap: 8 }}>
            <Ico sym={hIco} size={26} fill={WF.accentSoft} />
            <span style={{ fontSize: 14 }}>{hTxt}</span>
          </div>

          {mode === 'teacher' && (<>
            <Lbl>What it is</Lbl>
            <Bars n={2} w={['100%', '78%']} />
            <Lbl>Step by step</Lbl>
            <NumStep n={1} w="92%" /><NumStep n={2} w="84%" /><NumStep n={3} w="70%" />
            <Lbl>Example</Lbl>
            <Slot label="[ worked example ]" h={48} />
            <Lbl>Quick check</Lbl>
            <Bars n={1} w={['88%']} />
          </>)}

          {mode === 'simplify' && (<>
            <Bars n={2} w={['100%', '64%']} h={11} gap={10} />
            <Box r={1} style={{ padding: '12px 13px', background: WF.accentSoft, display: 'flex', flexDirection: 'column', gap: 8 }}>
              <span style={{ fontSize: 13.5 }}>Think of it like…</span>
              <Bars n={2} w={['90%', '70%']} h={9} />
            </Box>
            <Tile r={2} onClick={() => ask(q.replace(/in simple words/i, '').trim() + ' like my teacher', 'teacher')}
              style={{ padding: '10px 12px', fontSize: 13.5, display: 'flex', alignItems: 'center', gap: 8, marginTop: 2 }}>
              <span style={{ color: WF.accent }}>◉</span> Still stuck? Teach me properly
            </Tile>
          </>)}

          {(mode === 'ask' || mode === 'homework') && (<>
            <Bars n={4} w={['100%', '90%', '96%', '70%']} />
            <Lbl>Step by step</Lbl>
            <NumStep n={1} w="90%" /><NumStep n={2} w="82%" /><NumStep n={3} w="66%" />
            <Lbl>Answer</Lbl>
            <Box r={2} style={{ padding: '10px 12px', background: WF.accentSoft, fontFamily: WF.mono, fontSize: 14 }}>= 1</Box>
            <Slot label="[ simple diagram ]" h={50} />
          </>)}
        </Box>

        <Box soft style={{ padding: '7px 11px', display: 'flex', gap: 7, alignItems: 'center', fontSize: 11, color: WF.ink60, margin: '10px 0' }}>
          <span style={{ fontSize: 13 }}>↻</span> Each answer is fresh — no chat memory between questions
        </Box>

        <Box r={2} style={{ padding: '4px 6px 4px 14px', display: 'flex', alignItems: 'center', gap: 8, marginBottom: 10 }}>
          <input value={draft} onChange={(e) => setDraft(e.target.value)} onKeyDown={(e) => { if (e.key === 'Enter') submitDraft(); }}
            placeholder="Ask your own question…"
            style={{ flex: 1, border: 'none', outline: 'none', background: 'transparent', fontFamily: WF.font, fontSize: 14.5, color: WF.ink, padding: '9px 0' }} />
          <Tile r={3} onClick={submitDraft} style={{ width: 38, height: 38, padding: 0, flexShrink: 0, display: 'flex', alignItems: 'center', justifyContent: 'center', background: draft.trim() ? WF.accent : WF.paper }}>
            <span style={{ fontSize: 17, color: draft.trim() ? '#fff' : WF.ink40 }}>↑</span>
          </Tile>
        </Box>

        <div style={{ fontSize: 12, color: WF.ink60, marginBottom: 7 }}>Or try a follow-up</div>
        <div style={{ display: 'flex', flexDirection: 'column', gap: 7 }}>
          {followups.map((f, i) => (
            <Tile key={f} r={(i % 3) + 1} onClick={() => f === 'Quiz me on this' ? nav.go('chaprevision', {}) : ask(f)}
              style={{ padding: '9px 12px', fontSize: 14, display: 'flex', justifyContent: 'space-between' }}>
              {f}<span style={{ color: WF.accent }}>↗</span>
            </Tile>
          ))}
        </div>
      </ScreenShell>
    );
  }

  function RevSelect({ nav, p }) {
    const subj = subjOf(p.id);
    const chapters = CHAPTERS[subj.id] || CHAPTERS.math;
    const [ch, setCh] = useState(p.ch || chapters[0]);
    const topics = topicsOf(ch);
    const [sel, setSel] = useState([]);
    const toggle = (t) => setSel((s) => s.includes(t) ? s.filter((x) => x !== t) : [...s, t]);
    const pickChapter = (c) => { setCh(c); setSel([]); };
    const allOn = sel.length === topics.length;
    const toggleAll = () => setSel(allOn ? [] : [...topics]);
    const count = sel.length || topics.length;

    return (
      <ScreenShell>
        <Status />
        <Row style={{ gap: 8, marginBottom: 12 }}>
          <BackArrow onClick={nav.back} />
          <span style={{ fontSize: 16 }}>What to revise</span>
        </Row>

        <div style={{ fontSize: 13, color: WF.ink60, marginBottom: 8 }}>Choose a chapter</div>
        <div style={{ display: 'flex', flexWrap: 'wrap', gap: 8, marginBottom: 16 }}>
          {chapters.map((c) => <Chip key={c} active={ch === c} onClick={() => pickChapter(c)}>{c}</Chip>)}
        </div>

        <Row style={{ marginBottom: 8 }}>
          <span style={{ fontSize: 13, color: WF.ink60 }}>Pick topics</span>
          <span onClick={toggleAll} className="wf-tap" style={{ fontSize: 13, color: WF.accent, cursor: 'pointer' }}>{allOn ? 'Clear all' : 'Select all'}</span>
        </Row>
        <div style={{ display: 'flex', flexDirection: 'column', gap: 8, marginBottom: 'auto' }}>
          {topics.map((t, i) => {
            const on = sel.includes(t);
            return (
              <Tile key={t} r={(i % 3) + 1} onClick={() => toggle(t)}
                style={{ padding: '12px 13px', display: 'flex', alignItems: 'center', gap: 11, background: on ? WF.accentSoft : WF.paper, borderColor: on ? WF.accent : WF.ink }}>
                <span style={{ width: 22, height: 22, borderRadius: 6, border: `2px solid ${on ? WF.accent : WF.ink}`, background: on ? WF.accent : 'transparent', color: '#fff', fontSize: 13, flexShrink: 0, display: 'flex', alignItems: 'center', justifyContent: 'center' }}>{on ? '✓' : ''}</span>
                <span style={{ flex: 1, fontSize: 15 }}>{t}</span>
              </Tile>
            );
          })}
        </div>

        <Btn solid className="wf-tap" onClick={() => nav.go('flashcards', { id: subj.id, ch, topics: sel.length ? sel : topics })}
          style={{ padding: '14px', fontSize: 16, marginTop: 12 }}><span>Flip through {count} topic{count > 1 ? 's' : ''} →</span></Btn>
      </ScreenShell>
    );
  }

  function Revision({ nav, p }) {
    const subj = subjOf(p.id);
    const ch = p.ch || 'Fractions';
    const topics = p.topics && p.topics.length ? p.topics : null;
    return (
      <ScreenShell>
        <Status />
        <Row style={{ gap: 8, marginBottom: 12 }}>
          <BackArrow onClick={nav.back} />
          <span style={{ fontSize: 13, color: WF.ink60 }}>Revise · {subj.label}</span>
        </Row>
        <div style={{ fontSize: 22, marginBottom: 2 }}>{ch}</div>
        <div style={{ fontSize: 13, color: WF.ink60, marginBottom: 12 }}>{topics ? `${topics.length} topic${topics.length > 1 ? 's' : ''} to revise` : 'Quick summary before your test'}</div>

        {topics && (
          <div style={{ display: 'flex', flexWrap: 'wrap', gap: 7, marginBottom: 12 }}>
            {topics.map((t) => <Chip key={t} active>{t}</Chip>)}
          </div>
        )}

        <Box r={1} style={{ padding: '13px 14px', marginBottom: 10, display: 'flex', flexDirection: 'column', gap: 10 }}>
          <span style={{ fontSize: 14 }}>Key points</span>
          {[0, 1, 2].map((k) => (
            <div key={k} style={{ display: 'flex', gap: 9, alignItems: 'flex-start' }}>
              <span style={{ width: 18, height: 18, borderRadius: 18, background: WF.accent, color: '#fff', fontSize: 11, flexShrink: 0, display: 'flex', alignItems: 'center', justifyContent: 'center', marginTop: 1 }}>{k + 1}</span>
              <Bars n={1} w={[['90%', '78%', '84%'][k]]} h={8} />
            </div>
          ))}
        </Box>

        <Box r={2} soft style={{ padding: '13px 14px', marginBottom: 10, display: 'flex', flexDirection: 'column', gap: 9, background: WF.accentSoft }}>
          <span style={{ fontSize: 14 }}>Remember this</span>
          <div style={{ fontFamily: WF.mono, fontSize: 14, letterSpacing: 0.5 }}>1/2 = 2/4 = 0.5</div>
          <div style={{ fontFamily: WF.mono, fontSize: 14, letterSpacing: 0.5 }}>numerator / denominator</div>
        </Box>

        <Box r={3} style={{ padding: '12px 14px', marginBottom: 'auto', display: 'flex', flexDirection: 'column', gap: 8 }}>
          <span style={{ fontSize: 14 }}>In one line</span>
          <Bars n={2} w={['100%', '64%']} />
        </Box>

        <Btn solid className="wf-tap" onClick={() => nav.go('chaprevision', { id: subj.id, ch })} style={{ padding: '14px', fontSize: 16, marginTop: 12 }}>◇ &nbsp;Test yourself</Btn>
      </ScreenShell>
    );
  }

  function Exam({ nav, p }) {
    const subj = subjOf(p.id);
    const ch = (CHAPTERS[subj.id] || CHAPTERS.math);
    const pair = [
      ['★', 'Important Questions', 'Most-asked Qs', () => nav.go('answer', { q: `Important questions for ${subj.label}`, fresh: true })],
      ['▤', 'Practice Questions', 'Topic-wise · with answers', () => nav.go('chaprevision', { id: subj.id })],
    ];
    return (
      <ScreenShell>
        <Status />
        <Row style={{ gap: 8, marginBottom: 14 }}>
          <BackArrow onClick={nav.back} />
          <span style={{ fontSize: 13, color: WF.ink60 }}>{subj.label}</span>
        </Row>
        <div style={{ fontSize: 23, marginBottom: 12 }}>Exam Prep</div>

        <Box r={1} style={{ padding: '13px 14px', marginBottom: 14, display: 'flex', alignItems: 'center', gap: 12, background: WF.accentSoft }}>
          <Ring pct={65} size={52} label="65%" />
          <div style={{ flex: 1 }}>
            <div style={{ fontSize: 15 }}>You're getting ready</div>
            <div style={{ fontSize: 12, color: WF.ink60 }}>Exam in 6 days · keep practising</div>
          </div>
        </Box>

        <Tile r={1} onClick={() => nav.go('mocksetup', { id: subj.id })}
          style={{ padding: '15px 16px', marginBottom: 10, display: 'flex', alignItems: 'center', gap: 13, background: WF.accentSoft }}>
          <Ico sym="◇" size={40} fill={WF.paper} />
          <div style={{ flex: 1 }}>
            <div style={{ fontSize: 17, lineHeight: 1.05 }}>Mock Test</div>
            <div style={{ fontSize: 12, color: WF.ink60, marginTop: 2 }}>Full exam sim · sealed · timer optional</div>
          </div>
          <span style={{ fontSize: 20 }}>›</span>
        </Tile>

        <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: 10 }}>
          {pair.map(([ic, t, sub, fn], i) => (
            <Tile key={t} r={(i % 3) + 1} onClick={fn}
              style={{ padding: '14px 12px', display: 'flex', flexDirection: 'column', gap: 8, alignItems: 'flex-start', minHeight: 96 }}>
              <Ico sym={ic} size={30} />
              <div>
                <div style={{ fontSize: 15, lineHeight: 1.1 }}>{t}</div>
                <div style={{ fontSize: 11.5, color: WF.ink60, marginTop: 3 }}>{sub}</div>
              </div>
            </Tile>
          ))}
        </div>

        <div style={{ fontSize: 13, color: WF.ink60, margin: '14px 0 8px' }}>Weak chapters to focus</div>
        <div style={{ display: 'flex', gap: 8, flexWrap: 'wrap' }}>
          <Chip onClick={() => nav.go('chaprevision', { id: subj.id, ch: ch[1] })}>{ch[1]}</Chip>
          <Chip onClick={() => nav.go('chaprevision', { id: subj.id, ch: ch[3] })}>{ch[3]}</Chip>
        </div>
      </ScreenShell>
    );
  }

  // ══ NEW SCREENS ════════════════════════════════════════════
  function Onboarding({ nav }) {
    const { setProfile } = useProfile();
    const [step, setStep] = useState(0);
    const [name, setName] = useState('Aarav');
    const [cls, setCls] = useState(4);
    const [lang, setLang] = useState('English');
    const total = 4;
    const nextStep = () => setStep((s) => Math.min(total - 1, s + 1));
    const prevStep = () => setStep((s) => Math.max(0, s - 1));
    const finish = () => { setProfile({ name: name.trim() || 'Friend', cls, lang }); nav.home(); };

    return (
      <ScreenShell>
        <Row style={{ marginBottom: 18 }}>
          {step > 0 ? <BackArrow onClick={prevStep} /> : <span style={{ width: 18 }} />}
          <div style={{ display: 'flex', gap: 6 }}>
            {Array.from({ length: total }).map((_, k) => (
              <span key={k} style={{ width: k === step ? 20 : 8, height: 8, borderRadius: 6, background: k <= step ? WF.accent : WF.ink25, transition: 'width .2s' }} />
            ))}
          </div>
          <span onClick={finish} style={{ fontSize: 13, color: WF.ink40, cursor: 'pointer' }}>{step < total - 1 ? 'Skip' : ''}</span>
        </Row>

        {step === 0 && (
          <div style={{ flex: 1, display: 'flex', flexDirection: 'column' }}>
            <div style={{ flex: 1, display: 'flex', flexDirection: 'column', justifyContent: 'center', alignItems: 'center', gap: 18, textAlign: 'center' }}>
              <Ico sym="◉" size={84} fill={WF.accentSoft} style={{ fontSize: 38 }} />
              <div>
                <div style={{ fontSize: 30 }}>TutAI</div>
                <div style={{ fontSize: 15, color: WF.ink60, marginTop: 4 }}>Your pocket teacher</div>
              </div>
              <Box soft r={2} style={{ padding: '8px 12px', display: 'flex', gap: 7, alignItems: 'center', fontSize: 12, color: WF.ink60 }}>
                <span style={{ fontSize: 14 }}>⤓</span> Works fully offline · no internet needed
              </Box>
            </div>
            <Btn solid className="wf-tap" onClick={nextStep} style={{ padding: '15px', fontSize: 17 }}>Get started</Btn>
          </div>
        )}

        {step === 1 && (
          <div style={{ flex: 1, display: 'flex', flexDirection: 'column' }}>
            <div style={{ fontSize: 24, marginBottom: 4 }}>What's your name?</div>
            <div style={{ fontSize: 14, color: WF.ink60, marginBottom: 20 }}>So TutAI can greet you</div>
            <Box r={2} style={{ padding: '4px 14px', display: 'flex', alignItems: 'center' }}>
              <input value={name} onChange={(e) => setName(e.target.value)} placeholder="Type your name"
                style={{ border: 'none', outline: 'none', background: 'transparent', fontFamily: WF.font, fontSize: 19, color: WF.ink, width: '100%', padding: '12px 0' }} />
            </Box>
            <div style={{ flex: 1 }} />
            <Btn solid className="wf-tap" onClick={nextStep} style={{ padding: '15px', fontSize: 17 }}>Next</Btn>
          </div>
        )}

        {step === 2 && (
          <div style={{ flex: 1, display: 'flex', flexDirection: 'column' }}>
            <div style={{ fontSize: 24, marginBottom: 4 }}>Which class?</div>
            <div style={{ fontSize: 14, color: WF.ink60, marginBottom: 18 }}>TutAI teaches at your level</div>
            <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr 1fr 1fr', gap: 10 }}>
              {[1, 2, 3, 4, 5, 6, 7, 8].map((n) => (
                <Tile key={n} r={(n % 3) + 1} onClick={() => setCls(n)}
                  style={{ padding: '0', height: 60, display: 'flex', alignItems: 'center', justifyContent: 'center', fontSize: 22,
                    background: cls === n ? WF.accent : WF.paper, color: cls === n ? '#fff' : WF.ink, borderColor: cls === n ? WF.accent : WF.ink }}>{n}</Tile>
              ))}
            </div>
            <div style={{ flex: 1 }} />
            <Btn solid className="wf-tap" onClick={nextStep} style={{ padding: '15px', fontSize: 17 }}>Next</Btn>
          </div>
        )}

        {step === 3 && (
          <div style={{ flex: 1, display: 'flex', flexDirection: 'column' }}>
            <div style={{ fontSize: 24, marginBottom: 4 }}>Pick a language</div>
            <div style={{ fontSize: 14, color: WF.ink60, marginBottom: 18 }}>You can change this any time</div>
            <div style={{ display: 'flex', flexDirection: 'column', gap: 11 }}>
              {LANGS.map((l, i) => (
                <Tile key={l} r={(i % 3) + 1} onClick={() => setLang(l)}
                  style={{ padding: '16px 16px', display: 'flex', alignItems: 'center', gap: 12,
                    background: lang === l ? WF.accentSoft : WF.paper, borderColor: lang === l ? WF.accent : WF.ink }}>
                  <span style={{ width: 22, height: 22, borderRadius: 22, border: `2px solid ${lang === l ? WF.accent : WF.ink}`, background: lang === l ? WF.accent : 'transparent', flexShrink: 0 }} />
                  <span style={{ fontSize: 18 }}>{l}</span>
                </Tile>
              ))}
            </div>
            <div style={{ flex: 1 }} />
            <Btn solid className="wf-tap" onClick={finish} style={{ padding: '15px', fontSize: 17 }}>Start learning</Btn>
          </div>
        )}
      </ScreenShell>
    );
  }

  function Progress({ nav }) {
    const { profile } = useProfile();
    const badges = [['★', 'First quiz', true], ['◆', '5-day streak', true], ['◉', '10 topics', true], ['▲', 'Math whiz', false], ['◇', 'Speed star', false]];
    return (
      <ScreenShell>
        <Status />
        <Row style={{ gap: 8, marginBottom: 12 }}>
          <BackArrow onClick={nav.back} />
          <span style={{ fontSize: 16 }}>Your progress</span>
        </Row>

        <Box r={1} style={{ padding: '14px', marginBottom: 12, display: 'flex', alignItems: 'center', gap: 14, background: WF.accentSoft }}>
          <Ico sym="" size={48} fill={WF.accent} style={{ borderRadius: '60% 40% 50% 50%/55% 50% 50% 45%' }} />
          <div style={{ flex: 1 }}>
            <div style={{ fontSize: 22, lineHeight: 1 }}>5 day streak</div>
            <div style={{ fontSize: 12.5, color: WF.ink60, marginTop: 2 }}>Keep it going — learn a bit today</div>
          </div>
        </Box>

        <div style={{ display: 'flex', gap: 5, marginBottom: 14 }}>
          {['M', 'T', 'W', 'T', 'F', 'S', 'S'].map((d, i) => (
            <div key={i} style={{ flex: 1, textAlign: 'center', fontSize: 10, color: WF.ink60 }}>
              <span style={{ display: 'block', width: 22, height: 22, margin: '0 auto 4px', borderRadius: 22,
                border: `2px solid ${i < 5 ? WF.accent : WF.ink25}`, background: i < 5 ? WF.accent : 'transparent', color: '#fff', fontSize: 11, lineHeight: '20px' }}>{i < 5 ? '✓' : ''}</span>{d}
            </div>
          ))}
        </div>

        <div style={{ fontSize: 14, marginBottom: 8 }}>Milestones</div>
        <div style={{ display: 'flex', gap: 9, marginBottom: 14 }}>
          {badges.map(([ic, l, earned], i) => (
            <div key={i} style={{ display: 'flex', flexDirection: 'column', alignItems: 'center', gap: 4, flex: 1 }}>
              <Ico sym={ic} size={42} fill={earned ? WF.accentSoft : 'transparent'} color={earned ? WF.ink : WF.ink25}
                style={{ borderColor: earned ? WF.ink : WF.ink25, opacity: earned ? 1 : 0.5 }} />
              <span style={{ fontSize: 9.5, textAlign: 'center', color: earned ? WF.ink : WF.ink40, lineHeight: 1.1 }}>{l}</span>
            </div>
          ))}
        </div>

        <div style={{ fontSize: 14, marginBottom: 8 }}>By subject</div>
        <div style={{ display: 'flex', flexDirection: 'column', gap: 8, marginBottom: 12 }}>
          {SUBJECTS.slice(0, 3).map((s) => (
            <Box key={s.id} r={3} style={{ padding: '9px 12px', display: 'flex', alignItems: 'center', gap: 10 }}>
              <Ico sym={s.sym} size={26} />
              <span style={{ fontSize: 14, width: 70 }}>{s.label}</span>
              <Bar pct={s.pct} h={8} style={{ flex: 1 }} />
              <span style={{ fontSize: 12, color: WF.ink60, width: 32, textAlign: 'right' }}>{s.pct}%</span>
            </Box>
          ))}
        </div>

        <Tile r={2} onClick={() => nav.go('revision', { id: 'math', ch: 'Time & Money' })}
          style={{ padding: '12px 14px', display: 'flex', alignItems: 'center', gap: 10, borderColor: WF.accent }}>
          <span style={{ fontSize: 18, color: WF.accent }}>!</span>
          <div style={{ flex: 1 }}>
            <div style={{ fontSize: 14 }}>Weak spot: Time & Money</div>
            <div style={{ fontSize: 12, color: WF.ink60 }}>Revise to boost your score</div>
          </div>
          <span style={{ fontSize: 18 }}>›</span>
        </Tile>
      </ScreenShell>
    );
  }

  function AskHelp({ nav }) {
    const [text, setText] = useState('');
    // One feature. No "is this a question or homework?" pre-sort — TutAI just answers:
    // an explanation, plus the worked steps when it's a problem.
    const go = (q) => nav.go('answer', { q: q || text.trim() || 'Ask me anything…', fresh: true });
    return (
      <ScreenShell>
        <Status />
        <Row style={{ gap: 8, marginBottom: 14 }}>
          <BackArrow onClick={nav.back} />
          <span style={{ fontSize: 16 }}>Ask TutAI</span>
        </Row>

        <div style={{ fontSize: 23, lineHeight: 1.12, marginBottom: 6 }}>What do you want to know?</div>
        <div style={{ fontSize: 14, color: WF.ink60, marginBottom: 16 }}>Ask a question or type a problem — TutAI explains it and shows the steps.</div>

        <Box r={2} style={{ padding: '14px', marginBottom: 12, minHeight: 116, display: 'flex' }}>
          <textarea value={text} onChange={(e) => setText(e.target.value)}
            placeholder={'e.g. Why does ice float on water?\nor   Solve: 3/4 + 1/4 = ?'}
            style={{ border: 'none', outline: 'none', background: 'transparent', fontFamily: WF.font, fontSize: 16, lineHeight: 1.4, color: WF.ink, width: '100%', resize: 'none' }} rows={4} />
        </Box>

        <div style={{ display: 'flex', alignItems: 'center', gap: 10, margin: '0 0 12px', color: WF.ink40, fontSize: 12 }}>
          <span style={{ flex: 1, height: 2, background: WF.ink25 }} /> or snap a photo <span style={{ flex: 1, height: 2, background: WF.ink25 }} />
        </div>

        <Tile r={1} onClick={() => go('Question from photo')}
          style={{ padding: '15px', marginBottom: 'auto', display: 'flex', alignItems: 'center', justifyContent: 'center', gap: 12,
            border: `2px dashed ${WF.ink25}`, background: 'repeating-linear-gradient(135deg, transparent, transparent 8px, rgba(43,40,36,0.03) 8px, rgba(43,40,36,0.03) 16px)' }}>
          <Ico sym="◎" size={40} />
          <div>
            <div style={{ fontSize: 15 }}>Snap a photo</div>
            <div style={{ fontSize: 12, color: WF.ink60 }}>Point at a question in your book</div>
          </div>
        </Tile>

        <Box soft style={{ padding: '8px 11px', display: 'flex', gap: 7, alignItems: 'center', fontSize: 11, color: WF.ink60, margin: '12px 0' }}>
          <span style={{ fontSize: 13 }}>↻</span> Each answer is fresh — no chat memory between questions
        </Box>

        <Btn solid className="wf-tap" onClick={() => go()} style={{ padding: '15px', fontSize: 17 }}>Ask TutAI</Btn>
      </ScreenShell>
    );
  }

  function Settings({ nav }) {
    const { profile, setProfile } = useProfile();
    const [sound, setSound] = useState(true);
    const [big, setBig] = useState(false);
    return (
      <ScreenShell>
        <Status />
        <Row style={{ gap: 8, marginBottom: 14 }}>
          <BackArrow onClick={nav.back} />
          <span style={{ fontSize: 16 }}>Profile & Settings</span>
        </Row>

        <Box r={1} style={{ padding: '14px', marginBottom: 14, display: 'flex', alignItems: 'center', gap: 12 }}>
          <Ico sym={(profile.name || 'A')[0]} size={50} fill={WF.accentSoft} />
          <div style={{ flex: 1 }}>
            <div style={{ fontSize: 19 }}>{profile.name}</div>
            <div style={{ fontSize: 13, color: WF.ink60 }}>Class {profile.cls} · {profile.lang}</div>
          </div>
          <Chip onClick={() => nav.go('onboarding')}>Edit</Chip>
        </Box>

        <div style={{ fontSize: 13, color: WF.ink60, marginBottom: 8 }}>Language</div>
        <div style={{ display: 'flex', gap: 7, marginBottom: 16 }}>
          {LANGS.map((l) => <Chip key={l} active={profile.lang === l} onClick={() => setProfile({ ...profile, lang: l })}>{l}</Chip>)}
        </div>

        <div style={{ fontSize: 13, color: WF.ink60, marginBottom: 8 }}>Preferences</div>
        <div style={{ display: 'flex', flexDirection: 'column', gap: 2 }}>
          <SwitchRow label="Sound effects" on={sound} onToggle={() => setSound((v) => !v)} />
          <SwitchRow label="Bigger text" on={big} onToggle={() => setBig((v) => !v)} />
          <NavRow label="Offline models" value="Downloaded · 1.2 GB" />
          <NavRow label="Reset progress" value="" danger />
        </div>

        <Tile r={2} onClick={() => nav.go('onboarding')} style={{ padding: '12px 14px', marginTop: 14, display: 'flex', alignItems: 'center', gap: 10 }}>
          <span style={{ fontSize: 16 }}>↻</span><span style={{ fontSize: 14 }}>Replay setup</span>
        </Tile>

        <div style={{ textAlign: 'center', fontSize: 11, color: WF.ink40, marginTop: 'auto', paddingTop: 12 }}>TutAI · offline learning · v0.1</div>
      </ScreenShell>
    );
  }

  // ── shared bits ─────────────────────────────────────────────
  function ScreenShell({ children }) {
    return <div style={{ width: '100%', height: '100%', background: WF.paper, color: WF.ink, fontFamily: WF.font,
      display: 'flex', flexDirection: 'column', padding: 18, boxSizing: 'border-box' }}>{children}</div>;
  }
  function Row({ children, style }) {
    return <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', ...style }}>{children}</div>;
  }
  function BackArrow({ onClick }) {
    return (
      <span onClick={onClick} className="wf-tap" style={{ display: 'inline-flex', cursor: 'pointer', padding: 2 }}>
        <svg width="18" height="18" viewBox="0 0 16 16" fill="none" stroke={WF.ink} strokeWidth="2.4" strokeLinecap="round" strokeLinejoin="round"><path d="M10 3L5 8l5 5"/></svg>
      </span>
    );
  }
  function SwitchRow({ label, on, onToggle }) {
    return (
      <div onClick={onToggle} className="wf-tap" style={{ display: 'flex', alignItems: 'center', gap: 10, padding: '12px 2px', borderBottom: `2px dashed ${WF.ink25}` }}>
        <span style={{ flex: 1, fontSize: 15 }}>{label}</span>
        <span style={{ width: 44, height: 24, borderRadius: 20, border: `2px solid ${WF.ink}`, background: on ? WF.accent : WF.paper, position: 'relative', transition: 'background .15s' }}>
          <span style={{ position: 'absolute', top: 2, left: on ? 22 : 2, width: 16, height: 16, borderRadius: 16, background: '#fff', border: `2px solid ${WF.ink}`, transition: 'left .15s' }} />
        </span>
      </div>
    );
  }
  function NavRow({ label, value, danger }) {
    return (
      <div className="wf-tap" style={{ display: 'flex', alignItems: 'center', gap: 10, padding: '12px 2px', borderBottom: `2px dashed ${WF.ink25}` }}>
        <span style={{ flex: 1, fontSize: 15, color: danger ? WF.accent : WF.ink }}>{label}</span>
        {value && <span style={{ fontSize: 12.5, color: WF.ink60 }}>{value}</span>}
        <span style={{ fontSize: 16, color: WF.ink40 }}>›</span>
      </div>
    );
  }

  const sharedDeps = { ScreenShell, Row, BackArrow, CHAPTERS, subjOf, topicsOf, useProfile };
  const examScreens = (window.makeExamScreens ? window.makeExamScreens(sharedDeps) : {});
  const sessionScreens = (window.makeSessionScreens ? window.makeSessionScreens(sharedDeps) : {});
  const SCREENS = { home: Home, subject: Subject, chapter: Chapter, topic: Topic, answer: Answer, revselect: RevSelect, revision: Revision, exam: Exam, onboarding: Onboarding, progress: Progress, ask: AskHelp, homework: AskHelp, settings: Settings, ...examScreens, ...sessionScreens };

  // ── stage ───────────────────────────────────────────────────
  function App() {
    const nav = useNav();
    const [profile, setProfileState] = useState(() => {
      try { const p = JSON.parse(localStorage.getItem(PROFILE_KEY)); if (p) return p; } catch {}
      return { name: 'Aarav', cls: 4, lang: 'English' };
    });
    const setProfile = (p) => { setProfileState(p); try { localStorage.setItem(PROFILE_KEY, JSON.stringify(p)); } catch {} };

    const [scale, setScale] = useState(1);
    useEffect(() => {
      const fit = () => setScale(Math.min(1, (window.innerHeight - 56) / PH, (window.innerWidth - 40) / PW));
      fit(); window.addEventListener('resize', fit); return () => window.removeEventListener('resize', fit);
    }, []);
    const Cur = SCREENS[nav.top.s] || Home;
    const depth = nav.stack.length;
    const onboarding = nav.top.s === 'onboarding';

    return (
      <ProfileCtx.Provider value={{ profile, setProfile }}>
        <div style={{ position: 'fixed', inset: 0, background: '#efece4', display: 'flex', flexDirection: 'column',
          alignItems: 'center', justifyContent: 'center', gap: 14, fontFamily: WF.font }}>
          <div style={{ width: PW * scale, height: PH * scale }}>
            <div style={{ width: PW, height: PH, transform: `scale(${scale})`, transformOrigin: 'top left',
              border: `2.5px solid ${WF.ink}`, borderRadius: 38, overflow: 'hidden', background: WF.paper,
              boxShadow: '0 18px 50px rgba(43,40,36,0.16)', position: 'relative' }}>
              <div key={nav.top.s + '-' + depth}
                style={{ position: 'absolute', inset: 0, animation: `${nav.dir === 'fwd' ? 'wf-in-fwd' : 'wf-in-back'} .26s cubic-bezier(.2,.7,.3,1)` }}>
                <Cur nav={nav} p={nav.top.p} />
              </div>
            </div>
          </div>
          <div style={{ fontSize: 12.5, color: WF.ink40, display: 'flex', gap: 14, alignItems: 'center' }}>
            <span>TutAI · Tile Launcher (tap tiles to navigate)</span>
            {depth > 1 && !onboarding && <span onClick={nav.home} style={{ cursor: 'pointer', textDecoration: 'underline' }}>reset to home</span>}
          </div>
        </div>
      </ProfileCtx.Provider>
    );
  }

  if (!document.getElementById('tl-anim')) {
    const s = document.createElement('style'); s.id = 'tl-anim';
    s.textContent = `
      @keyframes wf-in-fwd{from{transform:translateX(16%);opacity:0}to{transform:translateX(0);opacity:1}}
      @keyframes wf-in-back{from{transform:translateX(-12%);opacity:0}to{transform:translateX(0);opacity:1}}
      @keyframes wf-fade{from{opacity:0;transform:translateY(6px)}to{opacity:1;transform:translateY(0)}}`;
    document.head.appendChild(s);
  }

  window.TLApp = App;
})();
