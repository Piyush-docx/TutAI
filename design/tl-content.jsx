// tl-content.jsx — authored content layer for TutAI
// Embodies the "content-first, model-assist" architecture:
//   • Authored lessons (correct, curriculum-checked) render INSTANTLY and offline.
//   • The 0.8B model only fills the gaps where no authored content exists.
//   • Each lesson is authored in English / Hindi / Hinglish for the core (Maths · Fractions).
//   • lessonFor() returns a `source` flag ('authored' | 'generated') so the UI can
//     show authored text immediately, and reserve the "thinking / regenerate" treatment
//     for genuinely model-generated slots.

(function () {
  const langKey = (lang) => (lang === 'हिंदी' ? 'hi' : lang === 'Hinglish' ? 'hing' : 'en');

  // ── Authored lessons. Each field is { en, hi, hing }. keyPoints values are arrays. ──
  const LESSONS = {
    'What is a fraction?': {
      explanation: {
        en: 'A fraction shows a part of a whole. We write a top number over a bottom number. The bottom number tells how many equal parts the whole is split into. The top number tells how many of those parts we mean.',
        hi: 'भिन्न किसी पूरी चीज़ का एक हिस्सा दिखाती है। इसे ऊपर के नंबर को नीचे के नंबर पर लिखकर बताते हैं। नीचे का नंबर बताता है कि पूरी चीज़ कितने बराबर हिस्सों में बँटी है, और ऊपर का नंबर बताता है कि हम कितने हिस्सों की बात कर रहे हैं।',
        hing: 'Fraction kisi puri cheez ka ek hissa dikhati hai. Isse top number ko bottom number ke upar likh kar batate hain. Bottom number batata hai ki cheez kitne barabar hisson mein bati hai, aur top number batata hai ki hum kitne hisson ki baat kar rahe hain.',
      },
      example: {
        en: 'A pizza is cut into 4 equal slices. You eat 3 slices. You ate 3/4 of the pizza — 3 parts out of 4.',
        hi: 'एक पिज़्ज़ा को 4 बराबर हिस्सों में काटा। तुमने 3 हिस्से खाए। तुमने पिज़्ज़ा का 3/4 खाया — 4 में से 3 हिस्से।',
        hing: 'Ek pizza ko 4 barabar slices mein kaata. Tumne 3 slice khaaye. Tumne pizza ka 3/4 khaaya — 4 mein se 3 parts.',
      },
      keyPoints: {
        en: ['Top number = numerator (parts you have)', 'Bottom number = denominator (total equal parts)', 'The parts must be equal', '3/4 means 3 out of 4 equal parts'],
        hi: ['ऊपर का नंबर = अंश (तुम्हारे हिस्से)', 'नीचे का नंबर = हर (कुल बराबर हिस्से)', 'हिस्से बराबर होने चाहिए', '3/4 यानी 4 में से 3 हिस्से'],
        hing: ['Top = numerator (jitne parts tumhare paas)', 'Bottom = denominator (total barabar parts)', 'Parts barabar hone chahiye', '3/4 matlab 4 mein se 3 parts'],
      },
    },
    'Equivalent fractions': {
      explanation: {
        en: 'Equivalent fractions look different but have the same value. If you multiply (or divide) the top and bottom by the same number, the value does not change. So 1/2, 2/4 and 4/8 are all the same amount.',
        hi: 'समतुल्य भिन्न देखने में अलग लगती हैं पर उनका मान एक जैसा होता है। अगर तुम ऊपर और नीचे दोनों को एक ही संख्या से गुणा (या भाग) करो, तो मान नहीं बदलता। इसलिए 1/2, 2/4 और 4/8 सब बराबर हैं।',
        hing: 'Equivalent fractions dekhne mein alag lagti hain par unki value same hoti hai. Agar tum top aur bottom dono ko same number se multiply (ya divide) karo, to value nahi badalti. Isliye 1/2, 2/4 aur 4/8 sab barabar hain.',
      },
      example: {
        en: 'Cut one chocolate bar into 2 pieces and take 1 → that is 1/2. Cut the same bar into 4 pieces and take 2 → that is 2/4. You have the same amount of chocolate.',
        hi: 'एक चॉकलेट को 2 टुकड़ों में काटो और 1 लो → वह 1/2 है। उसी चॉकलेट को 4 टुकड़ों में काटो और 2 लो → वह 2/4 है। चॉकलेट उतनी ही है।',
        hing: 'Ek chocolate ko 2 pieces mein kaato aur 1 lo → wo 1/2 hai. Usi bar ko 4 pieces mein kaato aur 2 lo → wo 2/4 hai. Chocolate utni hi hai.',
      },
      keyPoints: {
        en: ['Multiply top and bottom by the same number', '1/2 = 2/4 = 4/8', 'The amount stays the same', 'Dividing both is called simplifying'],
        hi: ['ऊपर और नीचे को एक ही संख्या से गुणा करो', '1/2 = 2/4 = 4/8', 'मात्रा वही रहती है', 'दोनों में भाग देना = सरल करना'],
        hing: ['Top aur bottom ko same number se multiply karo', '1/2 = 2/4 = 4/8', 'Amount same rehti hai', 'Dono ko divide karna = simplify karna'],
      },
    },
    'Comparing fractions': {
      explanation: {
        en: 'To compare fractions with the same bottom number, the one with the bigger top number is larger. If the bottom numbers are different, first make them the same, then compare the tops.',
        hi: 'जब भिन्नों का नीचे का नंबर एक जैसा हो, तो जिसका ऊपर का नंबर बड़ा है वही बड़ी है। अगर नीचे के नंबर अलग हों, तो पहले उन्हें बराबर बनाओ, फिर ऊपर की तुलना करो।',
        hing: 'Same bottom number wali fractions mein, jiska top number bada hai wahi badi hai. Agar bottom numbers alag hain, to pehle unhe barabar banao, phir top compare karo.',
      },
      example: {
        en: 'Compare 3/5 and 2/5. Same bottom (5), so compare tops: 3 is bigger than 2, so 3/5 is greater than 2/5.',
        hi: '3/5 और 2/5 की तुलना करो। नीचे एक जैसा (5) है, तो ऊपर देखो: 3 बड़ा है 2 से, इसलिए 3/5 बड़ी है 2/5 से।',
        hing: '3/5 aur 2/5 compare karo. Bottom same (5), to top dekho: 3 bada hai 2 se, isliye 3/5 badi hai 2/5 se.',
      },
      keyPoints: {
        en: ['Same bottom → bigger top wins', 'Different bottoms → make them equal first', 'More pieces of the same size = bigger', '1/2 is bigger than 1/4'],
        hi: ['एक जैसा नीचे → बड़ा ऊपर जीतता है', 'अलग नीचे → पहले बराबर बनाओ', 'एक ही नाप के ज़्यादा टुकड़े = बड़ा', '1/2 बड़ा है 1/4 से'],
        hing: ['Same bottom → bada top jeetta hai', 'Alag bottom → pehle barabar banao', 'Same size ke zyada pieces = bada', '1/2 bada hai 1/4 se'],
      },
    },
    'Adding & subtracting': {
      explanation: {
        en: 'When fractions have the same bottom number, add or subtract only the top numbers and keep the bottom the same. The bottom number does not change.',
        hi: 'जब भिन्नों का नीचे का नंबर एक जैसा हो, तो सिर्फ़ ऊपर के नंबर जोड़ो या घटाओ और नीचे वही रखो। नीचे का नंबर नहीं बदलता।',
        hing: 'Jab fractions ka bottom number same ho, to sirf top numbers ko add ya subtract karo aur bottom same rakho. Bottom number nahi badalta.',
      },
      example: {
        en: '1/4 + 2/4 = 3/4. Add the tops (1 + 2 = 3) and keep the bottom (4).',
        hi: '1/4 + 2/4 = 3/4। ऊपर जोड़ो (1 + 2 = 3) और नीचे वही (4) रखो।',
        hing: '1/4 + 2/4 = 3/4. Top add karo (1 + 2 = 3) aur bottom (4) same rakho.',
      },
      keyPoints: {
        en: ['Same bottom: add/subtract the tops only', 'Keep the bottom number the same', '1/4 + 1/4 = 2/4 = 1/2', '4/4 makes one whole'],
        hi: ['एक जैसा नीचे: सिर्फ़ ऊपर जोड़ो/घटाओ', 'नीचे का नंबर वही रखो', '1/4 + 1/4 = 2/4 = 1/2', '4/4 से एक पूरा बनता है'],
        hing: ['Same bottom: sirf top add/subtract karo', 'Bottom number same rakho', '1/4 + 1/4 = 2/4 = 1/2', '4/4 se ek whole banta hai'],
      },
    },
  };

  // lessonFor(topic, lang) → { source, explanation, example, keyPoints }
  // authored → real strings; generated → nulls (UI shows model "thinking" + placeholders).
  function lessonFor(topic, lang) {
    const k = langKey(lang);
    const L = LESSONS[topic];
    if (!L) return { source: 'generated', explanation: null, example: null, keyPoints: null };
    const pick = (o) => (o ? (o[k] || o.en) : null);
    return {
      source: 'authored',
      explanation: pick(L.explanation),
      example: pick(L.example),
      keyPoints: (L.keyPoints && (L.keyPoints[k] || L.keyPoints.en)) || null,
    };
  }

  window.LESSONS = LESSONS;
  window.lessonFor = lessonFor;
  window.langKey = langKey;
})();
