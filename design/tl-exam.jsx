// tl-exam.jsx — differentiated study modes for TutAI
// Built as a factory so it can reuse tl-app's closure-local shells/data.
//   Revise           → Flashcards (flip + swipe, active recall)
//   Chapter Revision → topic-wise question practice w/ per-topic mastery
//   Mock Test        → sealed exam sim (timer toggle, question palette, report)

window.makeExamScreens = function (deps) {
  const { useState, useEffect, useRef } = React;
  const { WF, Box, Btn, Chip, Ico, Ring, Bar, Slot, Bars, Status } = window;
  const { ScreenShell, Row, BackArrow, CHAPTERS, subjOf, topicsOf, useProfile } = deps;

  // one-time CSS for flip cards + palette
  if (!document.getElementById('tl-exam-css')) {
    const s = document.createElement('style'); s.id = 'tl-exam-css';
    s.textContent = `
      .fc-scene{perspective:1300px;flex:1;min-height:0;}
      .fc-card{position:relative;width:100%;height:100%;transform-style:preserve-3d;
        transition:transform .42s cubic-bezier(.2,.7,.3,1);}
      .fc-card.flip{transform:rotateY(180deg);}
      .fc-face{position:absolute;inset:0;backface-visibility:hidden;-webkit-backface-visibility:hidden;
        display:flex;flex-direction:column;padding:20px;box-sizing:border-box;}
      .fc-back{transform:rotateY(180deg);}
      @keyframes pop-in{from{opacity:0;transform:scale(.9)}to{opacity:1;transform:scale(1)}}
    `;
    document.head.appendChild(s);
  }

  // ── content banks (Maths fleshed out; others generate gracefully) ──
  const FCARDS = {
    'What is a fraction?': [
      ['What is a fraction?', 'A number that shows a part of a whole.'],
      ['What is the top number called?', 'Numerator — how many parts you have.'],
      ['What is the bottom number called?', 'Denominator — the total equal parts.'],
      ['What does 3/4 mean?', '3 out of 4 equal parts.'],
    ],
    'Equivalent fractions': [
      ['Equivalent fractions are…', 'Different fractions with the same value. 1/2 = 2/4.'],
      ['How do you make one?', 'Multiply the top and bottom by the same number.'],
      ['Is 2/4 the same as 1/2?', 'Yes — both are one half.'],
    ],
    'Comparing fractions': [
      ['Same bottom — which is bigger?', 'The one with the bigger top number.'],
      ['Which is bigger: 3/5 or 2/5?', '3/5 is bigger.'],
      ['Different bottoms — what first?', 'Make the denominators equal, then compare.'],
    ],
    'Adding & subtracting': [
      ['1/4 + 1/4 = ?', '2/4, which is the same as 1/2.'],
      ['Rule for the same bottom?', 'Add the tops, keep the bottom the same.'],
      ['One whole = how many quarters?', '4/4.'],
    ],
  };
  const genCards = (topic) => [
    [`${topic}: the big idea`, null],
    [`${topic}: an example`, null],
    [`${topic}: quick recall`, null],
  ];
  const cardsFor = (topic) => (FCARDS[topic] || genCards(topic)).map(([front, back]) => ({ front, back, topic }));

  const QBANK = {
    'What is a fraction?': [
      { q: 'A fraction shows…', opts: ['Part of a whole', 'A whole number', 'Only halves', 'A shape'], correct: 0, why: 'A fraction is a part of a whole.' },
      { q: 'The top number is the…', opts: ['Denominator', 'Numerator', 'Divisor', 'Total'], correct: 1, why: 'The top number is the numerator.' },
      { q: '3/4 means…', opts: ['3 of 4 parts', '4 of 3 parts', '3 wholes', 'Nothing'], correct: 0, why: '3 out of 4 equal parts.' },
    ],
    'Equivalent fractions': [
      { q: '1/2 is equal to…', opts: ['2/4', '1/4', '3/4', '2/3'], correct: 0, why: '1/2 and 2/4 are the same amount.' },
      { q: 'To make equivalent fractions you…', opts: ['Multiply top & bottom equally', 'Add 1', 'Flip it', 'Subtract'], correct: 0, why: 'Multiply both parts by the same number.' },
      { q: '2/4 simplifies to…', opts: ['1/2', '1/4', '2/2', '4/2'], correct: 0, why: 'Divide both by 2 → 1/2.' },
    ],
    'Comparing fractions': [
      { q: 'Which is bigger?', opts: ['3/5', '2/5', '1/5', '0/5'], correct: 0, why: 'Same bottom → bigger top wins.' },
      { q: '1/2 ___ 1/4', opts: ['Greater than', 'Less than', 'Equal to', "Can't tell"], correct: 0, why: 'A half is more than a quarter.' },
    ],
    'Adding & subtracting': [
      { q: '1/4 + 1/4 = ?', opts: ['2/4', '1/8', '2/8', '1/4'], correct: 0, why: 'Add tops, keep the bottom: 2/4.' },
      { q: '3/4 − 1/4 = ?', opts: ['2/4', '4/4', '0', '2/8'], correct: 0, why: '3 − 1 = 2 → 2/4.' },
    ],
  };
  const genQ = (topic) => [1, 2, 3].map((n) => ({ q: `${topic} — practice question ${n}`, opts: ['Option A', 'Option B', 'Option C', 'Option D'], correct: 0, why: 'Worked explanation appears here.', ph: true }));
  const qFor = (topic) => QBANK[topic] || genQ(topic);

  const MOCK = [
    { ch: 'Fractions', q: '1/2 + 1/2 = ?', opts: ['1', '1/4', '2/4', '0'], correct: 0 },
    { ch: 'Fractions', q: 'Which is bigger: 3/5 or 2/5?', opts: ['3/5', '2/5', 'Equal', '0'], correct: 0 },
    { ch: 'Fractions', q: '2/4 is the same as…', opts: ['1/2', '1/4', '3/4', '2/2'], correct: 0 },
    { ch: 'Multiplication', q: '7 × 6 = ?', opts: ['42', '36', '48', '40'], correct: 0 },
    { ch: 'Multiplication', q: '9 × 8 = ?', opts: ['72', '64', '81', '70'], correct: 0 },
    { ch: 'Multiplication', q: '12 × 10 = ?', opts: ['120', '112', '100', '144'], correct: 0 },
    { ch: 'Multiplication', q: '8 × 5 = ?', opts: ['40', '45', '35', '48'], correct: 0 },
    { ch: 'Shapes & Angles', q: 'A right angle is…', opts: ['90°', '45°', '180°', '60°'], correct: 0 },
    { ch: 'Shapes & Angles', q: 'A triangle has how many sides?', opts: ['3', '4', '5', '2'], correct: 0 },
    { ch: 'Shapes & Angles', q: 'An angle less than 90° is…', opts: ['Acute', 'Obtuse', 'Right', 'Straight'], correct: 0 },
    { ch: 'Time & Money', q: 'How many minutes in an hour?', opts: ['60', '100', '30', '24'], correct: 0 },
    { ch: 'Time & Money', q: '₹50 + ₹25 = ?', opts: ['₹75', '₹70', '₹85', '₹65'], correct: 0 },
    { ch: 'Time & Money', q: 'Half past 3 is…', opts: ['3:30', '3:15', '2:30', '3:45'], correct: 0 },
    { ch: 'Patterns', q: '2, 4, 6, __ ?', opts: ['8', '7', '9', '10'], correct: 0 },
    { ch: 'Patterns', q: 'Next: 5, 10, 15, __', opts: ['20', '25', '16', '30'], correct: 0 },
  ];

  // session-only mastery memory (topic-wise revision feeds the dots)
  const MASTERY = {};
  const mkey = (ch, t) => `${ch}::${t}`;

  // share question bank + mastery store so the unified Study Session can reuse them
  // (one MCQ engine + one mastery record across Revision, Study Session, and the dots)
  window.TLExam = { qFor, cardsFor, MASTERY, mkey };

  const LETTERS = ['A', 'B', 'C', 'D'];

  // ════════════════════════════════════════════════════════════
  //  FLASHCARDS  (Revise)
  // ════════════════════════════════════════════════════════════
  function Flashcards({ nav, p }) {
    const subj = subjOf(p.id);
    const ch = p.ch || (CHAPTERS[subj.id] || CHAPTERS.math)[0];
    const baseTopics = (p.topics && p.topics.length) ? p.topics : topicsOf(ch);
    const fullDeck = baseTopics.flatMap((t) => cardsFor(t));

    const [deck, setDeck] = useState(fullDeck);
    const [i, setI] = useState(0);
    const [flip, setFlip] = useState(false);
    const [got, setGot] = useState([]);
    const [again, setAgain] = useState([]);
    const [done, setDone] = useState(false);
    const [dx, setDx] = useState(0);
    const [drag, setDrag] = useState(false);
    const start = useRef(0);
    const moved = useRef(false);

    const card = deck[i];
    const advance = (keep) => {
      const nGot = keep ? got : [...got, card];
      const nAgain = keep ? [...again, card] : again;
      setGot(nGot); setAgain(nAgain);
      setDx(0); setFlip(false);
      if (i + 1 >= deck.length) { setDone(true); }
      else setTimeout(() => setI(i + 1), 60);
    };
    const onDown = (e) => { setDrag(true); start.current = e.clientX; moved.current = false; };
    const onMove = (e) => { if (!drag) return; const d = e.clientX - start.current; if (Math.abs(d) > 4) moved.current = true; setDx(d); };
    const onUp = () => {
      if (!drag) return; setDrag(false);
      if (dx > 90) return advance(false);      // swipe right = got it
      if (dx < -90) return advance(true);       // swipe left = review again
      if (!moved.current) setFlip((f) => !f);   // tap = flip
      setDx(0);
    };

    if (done) {
      const total = deck.length;
      return (
        <ScreenShell>
          <Status />
          <Row style={{ marginBottom: 8 }}><span style={{ fontSize: 18, cursor: 'pointer' }} onClick={nav.back}>✕</span></Row>
          <div style={{ flex: 1, display: 'flex', flexDirection: 'column', alignItems: 'center', justifyContent: 'center', gap: 16 }}>
            <Ring pct={Math.round((got.length / total) * 100)} size={118} label={`${got.length}/${total}`} />
            <div style={{ fontSize: 22 }}>Deck reviewed!</div>
            <div style={{ display: 'flex', gap: 20, fontSize: 14 }}>
              <span style={{ color: WF.accent }}>✓ {got.length} got it</span>
              <span style={{ color: WF.ink60 }}>↻ {again.length} to review</span>
            </div>
          </div>
          {again.length > 0 &&
            <Btn solid className="wf-tap" onClick={() => { setDeck(again); setGot([]); setAgain([]); setI(0); setFlip(false); setDone(false); }}
              style={{ padding: '14px', fontSize: 16, marginBottom: 8 }}>↻ &nbsp;Review {again.length} again</Btn>}
          <Btn className="wf-tap" onClick={nav.back} style={{ padding: '13px', fontSize: 15 }}>Done</Btn>
        </ScreenShell>
      );
    }

    return (
      <ScreenShell>
        <Status />
        <Row style={{ gap: 8, marginBottom: 10 }}>
          <span style={{ fontSize: 18, cursor: 'pointer' }} onClick={nav.back}>✕</span>
          <div style={{ flex: 1, display: 'flex', gap: 4 }}>
            {deck.map((_, k) => <span key={k} style={{ flex: 1, height: 6, borderRadius: 6, background: k < i ? WF.accent : (k === i ? WF.ink40 : WF.ink25) }} />)}
          </div>
          <span style={{ fontSize: 13, color: WF.ink60 }}>{i + 1}/{deck.length}</span>
        </Row>
        <div style={{ fontSize: 13, color: WF.ink60, marginBottom: 10 }}>Revise · {card.topic} · tap to flip</div>

        <div onPointerDown={onDown} onPointerMove={onMove} onPointerUp={onUp} onPointerLeave={onUp}
          style={{ flex: 1, minHeight: 0, display: 'flex', touchAction: 'none', userSelect: 'none', cursor: 'grab',
            transform: `translateX(${dx}px) rotate(${dx / 36}deg)`, transition: drag ? 'none' : 'transform .25s ease' }}>
          <div className="fc-scene">
            <div className={'fc-card' + (flip ? ' flip' : '')}>
              <Box r={1} className="fc-face fc-front" style={{ alignItems: 'center', justifyContent: 'center', textAlign: 'center', gap: 14 }}>
                <span style={{ fontFamily: WF.mono, fontSize: 10.5, color: WF.ink40, letterSpacing: 1 }}>QUESTION</span>
                <div style={{ fontSize: 23, lineHeight: 1.2 }}>{card.front}</div>
                <span style={{ position: 'absolute', bottom: 16, fontSize: 12, color: WF.ink40 }}>tap to reveal ↻</span>
              </Box>
              <Box r={1} className="fc-face fc-back" style={{ alignItems: 'center', justifyContent: 'center', textAlign: 'center', gap: 14, background: WF.accentSoft }}>
                <span style={{ fontFamily: WF.mono, fontSize: 10.5, color: WF.ink60, letterSpacing: 1 }}>ANSWER</span>
                {card.back
                  ? <div style={{ fontSize: 21, lineHeight: 1.25 }}>{card.back}</div>
                  : <div style={{ width: '80%', display: 'flex', flexDirection: 'column', gap: 10, alignItems: 'center' }}>
                      <Slot label="[ key answer ]" h={40} style={{ width: '100%' }} />
                      <Bars n={2} w={['90%', '64%']} />
                    </div>}
              </Box>
            </div>
          </div>
        </div>

        <Row style={{ gap: 10, marginTop: 12 }}>
          <Btn className="wf-tap" onClick={() => advance(true)} style={{ flex: 1, padding: '14px', fontSize: 15 }}>↻ &nbsp;Review again</Btn>
          <Btn solid className="wf-tap" onClick={() => advance(false)} style={{ flex: 1, padding: '14px', fontSize: 15 }}>✓ &nbsp;Got it</Btn>
        </Row>
        <div style={{ textAlign: 'center', fontSize: 11, color: WF.ink40, marginTop: 8 }}>← swipe to review · swipe to keep →</div>
      </ScreenShell>
    );
  }

  // ════════════════════════════════════════════════════════════
  //  CHAPTER REVISION  (topic-wise questions)
  // ════════════════════════════════════════════════════════════
  function ChapRevision({ nav, p }) {
    const subj = subjOf(p.id);
    const chapters = CHAPTERS[subj.id] || CHAPTERS.math;
    const [ch, setCh] = useState(p.ch || chapters[0]);
    const topics = topicsOf(ch);

    const stat = (t) => MASTERY[mkey(ch, t)];
    const chDone = topics.reduce((a, t) => a + (stat(t) ? 1 : 0), 0);
    const chPct = Math.round(topics.reduce((a, t) => { const s = stat(t); return a + (s ? s.correct / s.total : 0); }, 0) / topics.length * 100);

    return (
      <ScreenShell>
        <Status />
        <Row style={{ gap: 8, marginBottom: 12 }}>
          <BackArrow onClick={nav.back} />
          <span style={{ fontSize: 16 }}>Practice Questions</span>
        </Row>

        <Box r={1} style={{ padding: '12px 14px', marginBottom: 14, display: 'flex', alignItems: 'center', gap: 12, background: WF.accentSoft }}>
          <Ring pct={chDone ? chPct : 0} size={50} label={`${chDone}/${topics.length}`} />
          <div style={{ flex: 1 }}>
            <div style={{ fontSize: 15 }}>Practise topic by topic</div>
            <div style={{ fontSize: 12, color: WF.ink60 }}>{chDone ? `${chDone} of ${topics.length} topics done` : 'Pick a topic to start a focused set'}</div>
          </div>
        </Box>

        <div style={{ fontSize: 13, color: WF.ink60, marginBottom: 8 }}>Chapter</div>
        <div style={{ display: 'flex', flexWrap: 'wrap', gap: 8, marginBottom: 16 }}>
          {chapters.map((c) => <Chip key={c} active={ch === c} onClick={() => setCh(c)}>{c}</Chip>)}
        </div>

        <div style={{ fontSize: 13, color: WF.ink60, marginBottom: 8 }}>Topics in {ch}</div>
        <div style={{ display: 'flex', flexDirection: 'column', gap: 8, marginBottom: 'auto' }}>
          {topics.map((t, idx) => {
            const s = stat(t);
            const qn = qFor(t).length;
            return (
              <Box key={t} r={(idx % 3) + 1} className="wf-tap" onClick={() => nav.go('topicq', { id: subj.id, ch, topic: t })}
                style={{ padding: '12px 13px', display: 'flex', alignItems: 'center', gap: 11 }}>
                <span style={{ width: 26, height: 26, borderRadius: 26, border: `2px solid ${s ? WF.accent : WF.ink}`, fontSize: 12, flexShrink: 0,
                  display: 'flex', alignItems: 'center', justifyContent: 'center', background: s ? WF.accent : 'transparent', color: s ? '#fff' : WF.ink }}>{s ? '✓' : idx + 1}</span>
                <div style={{ flex: 1 }}>
                  <div style={{ fontSize: 15, lineHeight: 1.15 }}>{t}</div>
                  <div style={{ fontSize: 11.5, color: WF.ink60, marginTop: 2 }}>{s ? `Best ${s.correct}/${s.total}` : `${qn} questions`}</div>
                </div>
                <span style={{ fontSize: 18 }}>›</span>
              </Box>
            );
          })}
        </div>
      </ScreenShell>
    );
  }

  // focused per-topic question runner (reveal + explanation = revision flavour)
  function TopicQ({ nav, p }) {
    const subj = subjOf(p.id);
    const ch = p.ch || 'Fractions';
    const topic = p.topic || topicsOf(ch)[0];
    const qs = qFor(topic);
    const allTopics = topicsOf(ch);

    const [i, setI] = useState(0);
    const [sel, setSel] = useState(null);
    const [checked, setChecked] = useState(false);
    const [score, setScore] = useState(0);
    const [done, setDone] = useState(false);
    const item = qs[i];

    const check = () => { if (sel == null) return; setChecked(true); if (sel === item.correct) setScore((s) => s + 1); };
    const next = () => {
      if (i + 1 >= qs.length) {
        const prev = MASTERY[mkey(ch, topic)];
        if (!prev || score > prev.correct) MASTERY[mkey(ch, topic)] = { correct: score, total: qs.length };
        setDone(true); return;
      }
      setI(i + 1); setSel(null); setChecked(false);
    };

    if (done) {
      const nextTopic = allTopics[(allTopics.indexOf(topic) + 1) % allTopics.length];
      const moreLeft = allTopics.indexOf(topic) < allTopics.length - 1;
      return (
        <ScreenShell>
          <Status />
          <Row style={{ marginBottom: 8 }}><span style={{ fontSize: 18, cursor: 'pointer' }} onClick={nav.back}>✕</span></Row>
          <div style={{ flex: 1, display: 'flex', flexDirection: 'column', alignItems: 'center', justifyContent: 'center', gap: 14 }}>
            <Ring pct={Math.round((score / qs.length) * 100)} size={110} label={`${score}/${qs.length}`} />
            <div style={{ fontSize: 20, textAlign: 'center' }}>{topic}</div>
            <div style={{ fontSize: 14, color: WF.ink60, textAlign: 'center' }}>Topic marked as revised.</div>
          </div>
          {moreLeft &&
            <Btn solid className="wf-tap" onClick={() => nav.go('topicq', { id: subj.id, ch, topic: nextTopic })}
              style={{ padding: '14px', fontSize: 16, marginBottom: 8 }}>Next topic: {nextTopic} →</Btn>}
          <Btn className="wf-tap" onClick={nav.back} style={{ padding: '13px', fontSize: 15 }}>Back to chapter</Btn>
        </ScreenShell>
      );
    }

    const isRight = checked && sel === item.correct;
    return (
      <ScreenShell>
        <Status />
        <Row style={{ gap: 8, marginBottom: 6 }}>
          <span style={{ fontSize: 18, cursor: 'pointer' }} onClick={nav.back}>✕</span>
          <div style={{ flex: 1, display: 'flex', gap: 5 }}>
            {qs.map((_, k) => <span key={k} style={{ flex: 1, height: 8, borderRadius: 6, background: k < i ? WF.accent : (k === i ? WF.ink40 : WF.ink25) }} />)}
          </div>
          <span style={{ fontSize: 13, color: WF.ink60 }}>{i + 1}/{qs.length}</span>
        </Row>
        <div style={{ fontSize: 13, color: WF.ink60, marginBottom: 12 }}>{topic}</div>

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
            <div style={{ fontSize: 13.5, lineHeight: 1.3 }}>{item.ph ? null : item.why}{item.ph && <Bars n={2} w={['100%', '70%']} />}</div>
          </Box>}

        {!checked
          ? <Btn solid className="wf-tap" onClick={check} style={{ padding: '14px', fontSize: 16, marginTop: 12, opacity: sel == null ? 0.45 : 1 }}>Check answer</Btn>
          : <Btn solid className="wf-tap" onClick={next} style={{ padding: '14px', fontSize: 16, marginTop: 12 }}>{i + 1 >= qs.length ? 'Finish topic' : 'Next →'}</Btn>}
      </ScreenShell>
    );
  }

  // ════════════════════════════════════════════════════════════
  //  MOCK TEST  (setup → sealed runner w/ palette → report)
  // ════════════════════════════════════════════════════════════
  function MockSetup({ nav, p }) {
    const subj = subjOf(p.id);
    const [count, setCount] = useState(15);
    const [timed, setTimed] = useState(true);
    const mins = count; // ~1 min/question
    return (
      <ScreenShell>
        <Status />
        <Row style={{ gap: 8, marginBottom: 14 }}>
          <BackArrow onClick={nav.back} />
          <span style={{ fontSize: 16 }}>Mock Test</span>
        </Row>

        <Box r={1} style={{ padding: '14px', marginBottom: 16, display: 'flex', alignItems: 'center', gap: 12, background: WF.accentSoft }}>
          <Ico sym="◇" size={44} fill={WF.paper} />
          <div style={{ flex: 1 }}>
            <div style={{ fontSize: 16 }}>Exam simulation</div>
            <div style={{ fontSize: 12, color: WF.ink60 }}>Whole syllabus · answers stay sealed till you submit</div>
          </div>
        </Box>

        <div style={{ fontSize: 13, color: WF.ink60, marginBottom: 8 }}>How many questions?</div>
        <div style={{ display: 'flex', gap: 9, marginBottom: 18 }}>
          {[10, 15].map((n) => (
            <Btn key={n} solid={count === n} className="wf-tap" onClick={() => setCount(n)} style={{ flex: 1, padding: '14px', fontSize: 16 }}>{n} Qs</Btn>
          ))}
        </div>

        <div onClick={() => setTimed((v) => !v)} className="wf-tap"
          style={{ display: 'flex', alignItems: 'center', gap: 11, padding: '13px 14px', marginBottom: 12, border: `2px solid ${WF.ink}`, borderRadius: '15px 225px 15px 255px/255px 15px 225px 15px' }}>
          <Ico sym="◷" size={32} />
          <div style={{ flex: 1 }}>
            <div style={{ fontSize: 15 }}>Timer</div>
            <div style={{ fontSize: 12, color: WF.ink60 }}>{timed ? `${mins} min · beat the clock` : 'Off · take your time'}</div>
          </div>
          <span style={{ width: 44, height: 24, borderRadius: 20, border: `2px solid ${WF.ink}`, background: timed ? WF.accent : WF.paper, position: 'relative', flexShrink: 0 }}>
            <span style={{ position: 'absolute', top: 2, left: timed ? 22 : 2, width: 16, height: 16, borderRadius: 16, background: '#fff', border: `2px solid ${WF.ink}`, transition: 'left .15s' }} />
          </span>
        </div>

        <Box soft r={2} style={{ padding: '11px 13px', display: 'flex', gap: 8, alignItems: 'center', fontSize: 12, color: WF.ink60, marginBottom: 'auto' }}>
          <span style={{ fontSize: 14 }}>⚑</span> Jump around, flag questions, and submit when ready — just like the real paper.
        </Box>

        <Btn solid className="wf-tap" onClick={() => nav.go('mocktest', { id: subj.id, count, timed })} style={{ padding: '15px', fontSize: 17, marginTop: 12 }}>Start mock test →</Btn>
      </ScreenShell>
    );
  }

  function MockTest({ nav, p }) {
    const subj = subjOf(p.id);
    const count = Math.min(p.count || 15, MOCK.length);
    const timed = p.timed !== false;
    const qsRef = useRef(null);
    if (!qsRef.current) qsRef.current = MOCK.slice(0, count);
    const qs = qsRef.current;

    const [i, setI] = useState(0);
    const [ans, setAns] = useState(() => Array(count).fill(null));
    const [marked, setMarked] = useState(() => Array(count).fill(false));
    const [palette, setPalette] = useState(false);
    const [secs, setSecs] = useState(count * 60);
    const item = qs[i];

    useEffect(() => {
      if (!timed) return;
      const t = setInterval(() => setSecs((s) => { if (s <= 1) { clearInterval(t); submit(); return 0; } return s - 1; }), 1000);
      return () => clearInterval(t);
    }, [timed]);
    const mmss = `${Math.floor(secs / 60)}:${String(secs % 60).padStart(2, '0')}`;
    const low = secs <= 30;

    const pick = (k) => setAns((a) => { const n = [...a]; n[i] = k; return n; });
    const toggleMark = () => setMarked((m) => { const n = [...m]; n[i] = !n[i]; return n; });
    const answered = ans.filter((x) => x != null).length;
    const submit = () => {
      const score = qs.reduce((a, q, k) => a + (ans[k] === q.correct ? 1 : 0), 0);
      nav.go('mockreport', { id: subj.id, score, total: count, qs, ans, timeUsed: count * 60 - secs, timed });
    };

    return (
      <ScreenShell>
        <Status label="MOCK TEST" />
        <Row style={{ gap: 8, marginBottom: 12 }}>
          <span style={{ fontSize: 18, cursor: 'pointer' }} onClick={nav.back}>✕</span>
          <span style={{ flex: 1, fontSize: 14 }}>Question {i + 1} <span style={{ color: WF.ink40 }}>/ {count}</span></span>
          {timed && <span style={{ display: 'flex', alignItems: 'center', gap: 4, fontSize: 13, padding: '3px 10px', flexShrink: 0,
            border: `2px solid ${low ? WF.accent : WF.ink}`, borderRadius: '30px 8px 26px 8px/8px 24px 8px 30px',
            color: low ? WF.accent : WF.ink, background: low ? WF.accentSoft : 'transparent' }}>◷ {mmss}</span>}
          <span onClick={() => setPalette(true)} className="wf-tap" style={{ fontSize: 18, cursor: 'pointer', padding: '0 2px' }}>▦</span>
        </Row>

        <div style={{ fontFamily: WF.mono, fontSize: 10.5, color: WF.ink40, letterSpacing: 1, marginBottom: 8 }}>{item.ch.toUpperCase()}</div>
        <Box r={1} style={{ padding: '16px', marginBottom: 14, textAlign: 'center' }}>
          <div style={{ fontSize: 18 }}>{item.q}</div>
        </Box>

        <div style={{ display: 'flex', flexDirection: 'column', gap: 9, marginBottom: 'auto' }}>
          {item.opts.map((o, k) => (
            <Box key={o} r={(k % 3) + 1} className="wf-tap" onClick={() => pick(k)}
              style={{ padding: '12px 13px', display: 'flex', alignItems: 'center', gap: 11, fontSize: 15,
                background: ans[i] === k ? WF.accentSoft : WF.paper, borderColor: ans[i] === k ? WF.accent : WF.ink }}>
              <span style={{ width: 24, height: 24, borderRadius: 24, border: `2px solid ${ans[i] === k ? WF.accent : WF.ink}`, fontSize: 12, flexShrink: 0, display: 'flex', alignItems: 'center', justifyContent: 'center', background: ans[i] === k ? WF.accent : 'transparent', color: ans[i] === k ? '#fff' : WF.ink }}>{LETTERS[k]}</span>
              <span style={{ flex: 1 }}>{o}</span>
            </Box>
          ))}
        </div>

        <Row style={{ gap: 9, marginTop: 12 }}>
          <Btn className="wf-tap" onClick={toggleMark}
            style={{ padding: '13px', fontSize: 13.5, flex: '0 0 auto', background: marked[i] ? WF.accentSoft : WF.paper, borderColor: marked[i] ? WF.accent : WF.ink }}>⚑ {marked[i] ? 'Marked' : 'Mark'}</Btn>
          {i > 0 && <Btn className="wf-tap" onClick={() => setI(i - 1)} style={{ padding: '13px', fontSize: 14, flex: 1 }}>← Prev</Btn>}
          {i + 1 < count
            ? <Btn solid className="wf-tap" onClick={() => setI(i + 1)} style={{ padding: '13px', fontSize: 14, flex: 1 }}>Next →</Btn>
            : <Btn solid className="wf-tap" onClick={() => setPalette(true)} style={{ padding: '13px', fontSize: 14, flex: 1 }}>Review & submit</Btn>}
        </Row>

        {palette && (
          <div style={{ position: 'absolute', inset: 0, background: 'rgba(43,40,36,0.45)', display: 'flex', flexDirection: 'column', justifyContent: 'flex-end', animation: 'wf-fade .2s ease' }} onClick={() => setPalette(false)}>
            <div onClick={(e) => e.stopPropagation()} style={{ background: WF.paper, borderTop: `2.5px solid ${WF.ink}`, borderRadius: '24px 24px 0 0', padding: 18, animation: 'pop-in .22s ease' }}>
              <Row style={{ marginBottom: 6 }}>
                <span style={{ fontSize: 16 }}>Question palette</span>
                <span onClick={() => setPalette(false)} style={{ fontSize: 18, cursor: 'pointer' }}>✕</span>
              </Row>
              <div style={{ display: 'flex', gap: 14, fontSize: 11.5, color: WF.ink60, marginBottom: 12 }}>
                <span style={{ display: 'flex', alignItems: 'center', gap: 5 }}><span style={{ width: 12, height: 12, borderRadius: 12, background: WF.accent }} /> answered</span>
                <span style={{ display: 'flex', alignItems: 'center', gap: 5 }}><span style={{ width: 12, height: 12, borderRadius: 12, border: `2px solid ${WF.accent}` }} /> marked</span>
                <span style={{ display: 'flex', alignItems: 'center', gap: 5 }}><span style={{ width: 12, height: 12, borderRadius: 12, border: `2px solid ${WF.ink25}` }} /> blank</span>
              </div>
              <div style={{ display: 'grid', gridTemplateColumns: 'repeat(6, 1fr)', gap: 9, marginBottom: 14 }}>
                {qs.map((_, k) => {
                  const a = ans[k] != null, m = marked[k], cur = k === i;
                  return (
                    <span key={k} onClick={() => { setI(k); setPalette(false); }} className="wf-tap"
                      style={{ aspectRatio: '1', borderRadius: 12, display: 'flex', alignItems: 'center', justifyContent: 'center', fontSize: 14, cursor: 'pointer',
                        background: a ? WF.accent : 'transparent', color: a ? '#fff' : WF.ink,
                        border: `2px solid ${cur ? WF.ink : m ? WF.accent : a ? WF.accent : WF.ink25}`, boxShadow: cur ? `0 0 0 2px ${WF.ink}` : 'none' }}>{k + 1}</span>
                  );
                })}
              </div>
              <div style={{ fontSize: 13, color: WF.ink60, marginBottom: 12, textAlign: 'center' }}>{answered} of {count} answered{answered < count ? ` · ${count - answered} blank` : ''}</div>
              <Btn solid className="wf-tap" onClick={submit} style={{ padding: '15px', fontSize: 16 }}>Submit test</Btn>
            </div>
          </div>
        )}
      </ScreenShell>
    );
  }

  function MockReport({ nav, p }) {
    const subj = subjOf(p.id);
    const { score, total, qs, ans, timeUsed, timed } = p;
    const pct = Math.round((score / total) * 100);
    // group by chapter
    const byCh = {};
    qs.forEach((q, k) => {
      (byCh[q.ch] = byCh[q.ch] || { c: 0, t: 0 });
      byCh[q.ch].t++; if (ans[k] === q.correct) byCh[q.ch].c++;
    });
    const rows = Object.entries(byCh).map(([ch, v]) => ({ ch, pct: Math.round((v.c / v.t) * 100), ...v }));
    const weak = rows.filter((r) => r.pct < 60).map((r) => r.ch);
    const tm = `${Math.floor(timeUsed / 60)}m ${timeUsed % 60}s`;

    return (
      <ScreenShell>
        <Status />
        <Row style={{ marginBottom: 10 }}><span style={{ fontSize: 18, cursor: 'pointer' }} onClick={() => nav.back()}>✕</span><span style={{ fontSize: 13, color: WF.ink60 }}>Report card</span></Row>

        <Box r={1} style={{ padding: '16px', marginBottom: 14, display: 'flex', alignItems: 'center', gap: 16, background: WF.accentSoft }}>
          <Ring pct={pct} size={84} label={`${pct}%`} />
          <div style={{ flex: 1 }}>
            <div style={{ fontSize: 22, lineHeight: 1 }}>{score} / {total}</div>
            <div style={{ fontSize: 13, color: WF.ink60, marginTop: 4 }}>{pct >= 60 ? 'Well done!' : 'Keep practising'}</div>
            {timed && <div style={{ fontSize: 12, color: WF.ink60, marginTop: 2 }}>◷ Time used {tm}</div>}
          </div>
        </Box>

        <div style={{ fontSize: 14, marginBottom: 8 }}>By chapter</div>
        <div style={{ display: 'flex', flexDirection: 'column', gap: 9, marginBottom: 14 }}>
          {rows.map((r) => (
            <div key={r.ch} style={{ display: 'flex', alignItems: 'center', gap: 10 }}>
              <span style={{ fontSize: 13.5, width: 110, lineHeight: 1.1 }}>{r.ch}</span>
              <Bar pct={r.pct} h={9} style={{ flex: 1 }} />
              <span style={{ fontSize: 12, color: WF.ink60, width: 38, textAlign: 'right' }}>{r.c}/{r.t}</span>
            </div>
          ))}
        </div>

        {weak.length > 0 && (
          <>
            <div style={{ fontSize: 14, marginBottom: 8 }}>Revisit these</div>
            <div style={{ display: 'flex', flexWrap: 'wrap', gap: 8, marginBottom: 'auto' }}>
              {weak.map((c) => <Chip key={c} onClick={() => nav.go('flashcards', { id: subj.id, ch: c })}>↻ {c}</Chip>)}
            </div>
          </>
        )}
        {weak.length === 0 && <div style={{ marginBottom: 'auto' }} />}

        <Row style={{ gap: 9, marginTop: 12 }}>
          <Btn className="wf-tap" onClick={() => nav.go('mocksetup', { id: subj.id })} style={{ flex: 1, padding: '14px', fontSize: 15 }}>Try again</Btn>
          <Btn solid className="wf-tap" onClick={nav.back} style={{ flex: 1, padding: '14px', fontSize: 15 }}>Done</Btn>
        </Row>
      </ScreenShell>
    );
  }

  return { flashcards: Flashcards, chaprevision: ChapRevision, topicq: TopicQ, mocksetup: MockSetup, mocktest: MockTest, mockreport: MockReport };
};
