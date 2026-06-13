// tl-session.jsx — the unified Study Session engine for TutAI
// One reusable arc: LEARN → CHECK → DONE, instead of separate Topic / Revision / Quiz screens.
//
// Demonstrates the "content-first, model-assist" recommendations:
//   (a) renders AUTHORED lesson content instantly (window.lessonFor); the 0.8B model only
//       fills gaps — generated slots get a "thinking" state + regenerate + "check your book".
//   (b) one engine: the LEARN step teaches, the CHECK step is the shared local-graded MCQ
//       runner (window.TLExam.qFor — zero inference to grade), DONE writes shared MASTERY.
//   (d) language chips swap authored text with zero inference; for generated text, switching
//       language re-runs the simulated model call.
//   (e) inference is simulated as a single, explicit, bounded "thinking" pass — never silent,
//       never in the background.

window.makeSessionScreens = function (deps) {
  const { useState, useEffect } = React;
  const { WF, Box, Btn, Chip, Ico, Ring, Slot, Bars, Status } = window;
  const { ScreenShell, Row, BackArrow, CHAPTERS, subjOf, topicsOf, useProfile } = deps;
  const LANGS = ['English', 'हिंदी', 'Hinglish'];
  const LETTERS = ['A', 'B', 'C', 'D'];
  const THINK_MS = 750; // simulated single inference pass

  // small "source" tag: authored content vs. model-generated
  function SourceTag({ generated }) {
    return (
      <span style={{ display: 'inline-flex', alignItems: 'center', gap: 6, fontFamily: WF.mono, fontSize: 10, letterSpacing: 0.8,
        color: generated ? WF.accent : WF.ink60 }}>
        <span style={{ width: 9, height: 9, borderRadius: 9, flexShrink: 0,
          background: generated ? 'transparent' : WF.accent, border: `2px solid ${generated ? WF.accent : WF.accent}` }} />
        {generated ? 'AI HELPER · CHECK YOUR BOOK' : 'FROM YOUR TEXTBOOK'}
      </span>
    );
  }

  function Thinking({ lines = 3 }) {
    return (
      <div style={{ display: 'flex', flexDirection: 'column', gap: 9, animation: 'wf-fade .25s ease' }}>
        <span style={{ fontFamily: WF.mono, fontSize: 11, color: WF.ink40 }}>thinking<span className="tl-dots" /></span>
        <Bars n={lines} w={['100%', '92%', '70%']} />
      </div>
    );
  }

  // ── CHECK step: shared MCQ runner, graded locally (no inference) ──
  function CheckStep({ topic, onFinish, onExit }) {
    const qs = (window.TLExam.qFor(topic) || []).slice(0, 3);
    const [i, setI] = useState(0);
    const [sel, setSel] = useState(null);
    const [checked, setChecked] = useState(false);
    const [score, setScore] = useState(0);
    const item = qs[i];
    const isRight = checked && sel === item.correct;

    const check = () => { if (sel == null) return; setChecked(true); if (sel === item.correct) setScore((s) => s + 1); };
    const next = () => {
      if (i + 1 >= qs.length) { onFinish(score, qs.length); return; }
      setI(i + 1); setSel(null); setChecked(false);
    };

    return (
      <>
        <Row style={{ gap: 8, marginBottom: 6 }}>
          <span style={{ fontSize: 18, cursor: 'pointer' }} onClick={onExit}>✕</span>
          <div style={{ flex: 1, display: 'flex', gap: 5 }}>
            {qs.map((_, k) => <span key={k} style={{ flex: 1, height: 8, borderRadius: 6, background: k < i ? WF.accent : (k === i ? WF.ink40 : WF.ink25) }} />)}
          </div>
          <span style={{ fontSize: 13, color: WF.ink60 }}>{i + 1}/{qs.length}</span>
        </Row>
        <div style={{ fontSize: 13, color: WF.ink60, marginBottom: 12 }}>Quick check · {topic}</div>

        <Box r={1} style={{ padding: '16px', marginBottom: 12, textAlign: 'center' }}>
          <div style={{ fontSize: 18 }}>{item.q}</div>
        </Box>

        <div style={{ display: 'flex', flexDirection: 'column', gap: 9, marginBottom: 'auto' }}>
          {item.opts.map((o, k) => {
            const right = checked && k === item.correct, wrong = checked && sel === k && k !== item.correct;
            return (
              <Box key={o} r={(k % 3) + 1} className="wf-tap" onClick={() => !checked && setSel(k)}
                style={{ padding: '12px 13px', display: 'flex', alignItems: 'center', gap: 11, fontSize: 15,
                  background: right ? WF.accentSoft : wrong ? '#f4e3dc' : sel === k ? WF.accentSoft : WF.paper,
                  borderColor: right ? WF.accent : sel === k ? WF.accent : WF.ink }}>
                <span style={{ width: 24, height: 24, borderRadius: 24, border: `2px solid ${WF.ink}`, fontSize: 12, flexShrink: 0, display: 'flex', alignItems: 'center', justifyContent: 'center' }}>{LETTERS[k]}</span>
                <span style={{ flex: 1 }}>{o}</span>
                {right && <span style={{ color: WF.accent }}>✓</span>}
                {wrong && <span style={{ color: WF.ink }}>✕</span>}
              </Box>
            );
          })}
        </div>

        {checked &&
          <Box r={2} soft style={{ padding: '11px 13px', margin: '12px 0 0', display: 'flex', gap: 9, alignItems: 'flex-start', background: WF.paper2 }}>
            <span style={{ fontSize: 14, color: WF.accent }}>{isRight ? '✓' : 'ℹ'}</span>
            <div style={{ fontSize: 13.5, lineHeight: 1.3 }}>{item.ph ? <Bars n={2} w={['100%', '70%']} /> : item.why}</div>
          </Box>}

        {!checked
          ? <Btn solid className="wf-tap" onClick={check} style={{ padding: '14px', fontSize: 16, marginTop: 12, opacity: sel == null ? 0.45 : 1 }}>Check answer</Btn>
          : <Btn solid className="wf-tap" onClick={next} style={{ padding: '14px', fontSize: 16, marginTop: 12 }}>{i + 1 >= qs.length ? 'Finish' : 'Next →'}</Btn>}
      </>
    );
  }

  // ── the session ──
  function StudySession({ nav, p }) {
    const { profile } = useProfile();
    const subj = subjOf(p.id);
    const ch = p.ch || (CHAPTERS[subj.id] || CHAPTERS.math)[0];
    const topic = p.topic || topicsOf(ch)[0];
    const allTopics = topicsOf(ch);

    const [phase, setPhase] = useState('learn');  // learn | check | done
    const [lang, setLang] = useState(profile.lang || 'English');
    const [full, setFull] = useState(false);      // Simple ↔ Full
    const [nonce, setNonce] = useState(0);         // regenerate
    const [result, setResult] = useState({ score: 0, total: 0 });

    const lesson = window.lessonFor(topic, lang);
    const generated = lesson.source === 'generated';

    // remember where the student is, so Subject's "Continue" can jump straight back here (2 taps)
    useEffect(() => {
      try {
        const m = JSON.parse(localStorage.getItem('tutai-continue') || '{}');
        m[subj.id] = { ch, topic };
        localStorage.setItem('tutai-continue', JSON.stringify(m));
      } catch {}
    }, [subj.id, ch, topic]);

    // simulated single inference pass — only for generated content, only on explicit change
    const [thinking, setThinking] = useState(generated);
    useEffect(() => {
      if (phase !== 'learn') return;
      if (generated) { setThinking(true); const t = setTimeout(() => setThinking(false), THINK_MS); return () => clearTimeout(t); }
      setThinking(false);
    }, [generated, lang, nonce, topic, phase]);

    const finishCheck = (score, total) => {
      const { MASTERY, mkey } = window.TLExam;
      const prev = MASTERY[mkey(ch, topic)];
      if (!prev || score > prev.correct) MASTERY[mkey(ch, topic)] = { correct: score, total };
      setResult({ score, total });
      setPhase('done');
    };

    // ===== DONE =====
    if (phase === 'done') {
      const idx = allTopics.indexOf(topic);
      const nextTopic = allTopics[(idx + 1) % allTopics.length];
      const moreLeft = idx > -1 && idx < allTopics.length - 1;
      const pct = result.total ? Math.round((result.score / result.total) * 100) : 0;
      return (
        <ScreenShell>
          <Status />
          <Row style={{ marginBottom: 8 }}><span style={{ fontSize: 18, cursor: 'pointer' }} onClick={nav.back}>✕</span></Row>
          <div style={{ flex: 1, display: 'flex', flexDirection: 'column', alignItems: 'center', justifyContent: 'center', gap: 14 }}>
            <Ring pct={pct} size={112} label={`${result.score}/${result.total}`} />
            <div style={{ fontSize: 21, textAlign: 'center' }}>{topic}</div>
            <div style={{ fontSize: 14, color: WF.ink60, textAlign: 'center' }}>Learned and checked — topic marked done.</div>
          </div>
          {moreLeft &&
            <Btn solid className="wf-tap" onClick={() => nav.go('session', { id: subj.id, ch, topic: nextTopic })}
              style={{ padding: '14px', fontSize: 16, marginBottom: 8 }}>Next topic: {nextTopic} →</Btn>}
          <Btn className="wf-tap" onClick={nav.back} style={{ padding: '13px', fontSize: 15 }}>Back to chapter</Btn>
        </ScreenShell>
      );
    }

    // ===== CHECK =====
    if (phase === 'check') {
      return (
        <ScreenShell>
          <Status />
          <CheckStep topic={topic} onFinish={finishCheck} onExit={() => setPhase('learn')} />
        </ScreenShell>
      );
    }

    // ===== LEARN =====
    return (
      <ScreenShell>
        <Status />
        <Row style={{ gap: 8, marginBottom: 8 }}>
          <BackArrow onClick={nav.back} />
          <span style={{ fontSize: 13, color: WF.ink60, flex: 1, lineHeight: 1.1 }}>{subj.label} › {ch}</span>
        </Row>
        <div style={{ fontSize: 22, marginBottom: 8, lineHeight: 1.15 }}>{topic}</div>

        {/* language (instant for authored) + Simple/Full level */}
        <div style={{ display: 'flex', gap: 6, marginBottom: 8, flexWrap: 'wrap' }}>
          {LANGS.map((l) => <Chip key={l} active={lang === l} onClick={() => setLang(l)}>{l}</Chip>)}
        </div>
        <div style={{ display: 'flex', gap: 6, marginBottom: 12 }}>
          <Chip active={!full} onClick={() => setFull(false)}>Simple</Chip>
          <Chip active={full} onClick={() => setFull(true)}>Full</Chip>
        </div>

        <div style={{ flex: 1, minHeight: 0, overflowY: 'auto', display: 'flex', flexDirection: 'column', gap: 12, paddingRight: 2 }}>
          {/* explanation */}
          <div>
            <div style={{ marginBottom: 6 }}><SourceTag generated={generated} /></div>
            {thinking
              ? <Thinking lines={4} />
              : <div style={{ fontSize: 16, lineHeight: 1.4, animation: 'wf-fade .25s ease' }}>
                  {lesson.explanation || <Bars n={4} w={['100%', '94%', '88%', '60%']} />}
                </div>}
          </div>

          {/* worked example — authored figures stay authored; generated → slot */}
          {full && (
            <Box r={2} soft style={{ padding: '12px 14px', display: 'flex', flexDirection: 'column', gap: 8, background: WF.accentSoft }}>
              <span style={{ fontSize: 13.5 }}>Worked example</span>
              {thinking
                ? <Slot label="[ AI is preparing an example ]" h={48} />
                : lesson.example
                  ? <div style={{ fontSize: 14.5, lineHeight: 1.35 }}>{lesson.example}</div>
                  : <Slot label="[ worked example ]" h={48} />}
            </Box>
          )}

          {/* key points */}
          <div style={{ display: 'flex', flexDirection: 'column', gap: 9 }}>
            <span style={{ fontSize: 13.5, color: WF.ink60 }}>Key points</span>
            {thinking
              ? <Bars n={3} w={['90%', '78%', '84%']} h={9} />
              : (lesson.keyPoints || [null, null, null]).map((kp, k) => (
                  <div key={k} style={{ display: 'flex', gap: 9, alignItems: 'flex-start' }}>
                    <span style={{ width: 18, height: 18, borderRadius: 18, background: WF.accent, color: '#fff', fontSize: 11, flexShrink: 0, display: 'flex', alignItems: 'center', justifyContent: 'center', marginTop: 1 }}>{k + 1}</span>
                    {kp ? <span style={{ fontSize: 14, lineHeight: 1.3 }}>{kp}</span> : <Bars n={1} w={[['90%', '78%', '84%'][k]]} h={8} />}
                  </div>
                ))}
          </div>

          {/* model-assist affordances for generated content (UI compensates for the small model) */}
          {generated && !thinking && (
            <div style={{ display: 'flex', gap: 8 }}>
              <Btn className="wf-tap" onClick={() => setNonce((n) => n + 1)} style={{ flex: 1, padding: '10px', fontSize: 13 }}>↻ Try another</Btn>
              <Btn className="wf-tap" onClick={() => nav.go('answer', { q: `Explain ${topic}`, mode: 'teacher', fresh: true })} style={{ flex: 1, padding: '10px', fontSize: 13 }}>Ask about this</Btn>
            </div>
          )}
        </div>

        <Btn solid className="wf-tap" onClick={() => setPhase('check')} style={{ padding: '14px', fontSize: 16, marginTop: 12, opacity: thinking ? 0.5 : 1, pointerEvents: thinking ? 'none' : 'auto' }}>
          Check what you learned →
        </Btn>
      </ScreenShell>
    );
  }

  // animated thinking dots (one-time CSS)
  if (!document.getElementById('tl-session-css')) {
    const s = document.createElement('style'); s.id = 'tl-session-css';
    s.textContent = `@keyframes tl-dots{0%{content:''}25%{content:'.'}50%{content:'..'}75%{content:'...'}}
      .tl-dots::after{content:'';animation:tl-dots 1.1s steps(1) infinite;}`;
    document.head.appendChild(s);
  }

  return { session: StudySession };
};
