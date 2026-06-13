package com.google.ai.edge.gallery.ui.tutai

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import kotlinx.coroutines.delay

private val MTAccent     = Color(0xFFD8693A)
private val MTAccentSoft = Color(0xFFF3D9C8)
private val MTInk        = Color(0xFF2B2824)
private val MTInk60      = Color(0x992B2824)
private val MTInk25      = Color(0x402B2824)
private val MTPaper      = Color(0xFFFBFAF6)
private val MTPaper2     = Color(0xFFF3F0E8)
private val MTWrong      = Color(0xFFF4E3DC)

// ── shared question bank ──────────────────────────────────────

private data class MockQuestion(
    val chapter: String,
    val question: String,
    val options: List<String>,
    val correct: Int,
)

private val MOCK_BANK = listOf(
    MockQuestion("Fractions",        "1/2 + 1/2 = ?",                      listOf("1", "1/4", "2/4", "0"),          0),
    MockQuestion("Fractions",        "Which is bigger: 3/5 or 2/5?",        listOf("3/5", "2/5", "Equal", "0"),      0),
    MockQuestion("Fractions",        "2/4 is the same as…",                 listOf("1/2", "1/4", "3/4", "2/2"),      0),
    MockQuestion("Fractions",        "What is the numerator in 3/8?",       listOf("8", "3", "3/8", "11"),            1),
    MockQuestion("Multiplication",   "7 × 6 = ?",                           listOf("42", "36", "48", "40"),          0),
    MockQuestion("Multiplication",   "9 × 8 = ?",                           listOf("72", "64", "81", "70"),          0),
    MockQuestion("Multiplication",   "12 × 10 = ?",                         listOf("120", "112", "100", "144"),      0),
    MockQuestion("Multiplication",   "8 × 5 = ?",                           listOf("40", "45", "35", "48"),          0),
    MockQuestion("Shapes & Angles",  "A right angle is…",                   listOf("90°", "45°", "180°", "60°"),     0),
    MockQuestion("Shapes & Angles",  "A triangle has how many sides?",      listOf("3", "4", "5", "2"),              0),
    MockQuestion("Shapes & Angles",  "An angle less than 90° is…",          listOf("Acute", "Obtuse", "Right", "Straight"), 0),
    MockQuestion("Time & Money",     "How many minutes in an hour?",        listOf("60", "100", "30", "24"),         0),
    MockQuestion("Time & Money",     "₹50 + ₹25 = ?",                      listOf("₹75", "₹70", "₹85", "₹65"),     0),
    MockQuestion("Time & Money",     "Half past 3 is…",                     listOf("3:30", "3:15", "2:30", "3:45"), 0),
    MockQuestion("Patterns",         "2, 4, 6, __ ?",                       listOf("8", "7", "9", "10"),             0),
)

private val LETTERS = listOf("A", "B", "C", "D")

// ════════════════════════════════════════════════════════════
//  SETUP
// ════════════════════════════════════════════════════════════

@Composable
fun MockSetupScreen(
    subjectId: String,
    onBack: () -> Unit,
    onStartTest: (count: Int, timed: Boolean) -> Unit,
) {
    val subject = SUBJECTS.find { it.id == subjectId } ?: SUBJECTS[0]
    var count by rememberSaveable { mutableIntStateOf(15) }
    var timed by rememberSaveable { mutableStateOf(true) }
    val mins = count

    Surface(modifier = Modifier.fillMaxSize(), color = MTPaper) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 14.dp),
            ) {
                IconButton(onClick = onBack, modifier = Modifier.size(36.dp)) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = MTInk)
                }
                Text("Mock Test", fontSize = 16.sp, color = MTInk)
            }

            // ── info card ─────────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(MTAccentSoft)
                    .border(1.5.dp, MTInk25, RoundedCornerShape(14.dp))
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(MTPaper),
                    contentAlignment = Alignment.Center,
                ) { Text("◇", fontSize = 22.sp, color = MTInk) }
                Column(modifier = Modifier.weight(1f)) {
                    Text("Exam simulation", fontSize = 16.sp, color = MTInk, fontWeight = FontWeight.Medium)
                    Text("Whole syllabus · answers sealed till submit", fontSize = 12.sp, color = MTInk60)
                }
            }

            Spacer(Modifier.height(18.dp))

            // ── question count ─────────────────────────────────────
            Text("How many questions?", fontSize = 13.sp, color = MTInk60, modifier = Modifier.padding(bottom = 9.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                listOf(10, 15).forEach { n ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (count == n) MTAccent else MTPaper)
                            .border(1.5.dp, if (count == n) MTAccent else MTInk25, RoundedCornerShape(12.dp))
                            .clickable { count = n }
                            .padding(vertical = 15.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("$n Qs", fontSize = 16.sp, color = if (count == n) Color.White else MTInk, fontWeight = FontWeight.SemiBold)
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            // ── timer toggle ───────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(MTPaper)
                    .border(1.5.dp, MTInk25, RoundedCornerShape(12.dp))
                    .clickable { timed = !timed }
                    .padding(horizontal = 14.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text("◷", fontSize = 22.sp, color = MTInk)
                Column(modifier = Modifier.weight(1f)) {
                    Text("Timer", fontSize = 15.sp, color = MTInk, fontWeight = FontWeight.Medium)
                    Text(
                        if (timed) "$mins min · beat the clock" else "Off · take your time",
                        fontSize = 12.sp, color = MTInk60,
                    )
                }
                // toggle pill
                Box(
                    modifier = Modifier
                        .width(44.dp)
                        .height(24.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (timed) MTAccent else MTInk25)
                        .border(1.5.dp, MTInk25, RoundedCornerShape(20.dp)),
                    contentAlignment = if (timed) Alignment.CenterEnd else Alignment.CenterStart,
                ) {
                    Box(
                        modifier = Modifier
                            .padding(3.dp)
                            .size(18.dp)
                            .clip(CircleShape)
                            .background(Color.White),
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // ── hint ───────────────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(MTPaper2)
                    .border(1.5.dp, MTInk25, RoundedCornerShape(12.dp))
                    .padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Top,
            ) {
                Text("⚑", fontSize = 14.sp, color = MTInk60)
                Text(
                    "Jump around, flag questions, and submit when ready — just like the real paper.",
                    fontSize = 12.sp, color = MTInk60, lineHeight = 18.sp, modifier = Modifier.weight(1f),
                )
            }

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = { onStartTest(count, timed) },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MTAccent),
            ) {
                Text("Start mock test →", fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
            }
        }
    }
}

// ════════════════════════════════════════════════════════════
//  TEST RUNNER
// ════════════════════════════════════════════════════════════

@Composable
fun MockTestScreen(
    subjectId: String,
    questionCount: Int,
    timed: Boolean,
    onBack: () -> Unit,
    onSubmit: (score: Int, total: Int, timeUsedSecs: Int, chapterScores: String) -> Unit,
) {
    val qs = remember { MOCK_BANK.shuffled().take(questionCount.coerceAtMost(MOCK_BANK.size)) }
    val actual = qs.size

    var currentQ    by rememberSaveable { mutableIntStateOf(0) }
    var answers     by rememberSaveable { mutableStateOf(List<Int?>(actual) { null }) }
    var marked      by rememberSaveable { mutableStateOf(List(actual) { false }) }
    var showPalette by rememberSaveable { mutableStateOf(false) }
    var secsLeft    by rememberSaveable { mutableIntStateOf(actual * 60) }
    var submitted   by rememberSaveable { mutableStateOf(false) }

    fun buildChapterScores(): String {
        val map = mutableMapOf<String, Pair<Int, Int>>()
        qs.forEachIndexed { i, q ->
            val (c, t) = map.getOrDefault(q.chapter, 0 to 0)
            val correct = if (answers[i] == q.correct) c + 1 else c
            map[q.chapter] = correct to (t + 1)
        }
        return map.entries.joinToString("|") { (ch, v) -> "$ch:${v.first}:${v.second}" }
    }

    fun submit() {
        if (submitted) return
        submitted = true
        val score = qs.indices.count { answers[it] == qs[it].correct }
        val timeUsed = actual * 60 - secsLeft
        onSubmit(score, actual, timeUsed, buildChapterScores())
    }

    // countdown — calls submit() directly when time expires; no secondary LaunchedEffect needed
    LaunchedEffect(timed) {
        if (!timed) return@LaunchedEffect
        while (secsLeft > 0) { delay(1000); secsLeft-- }
        submit()
    }

    val item = qs[currentQ]
    val mmss = "${secsLeft / 60}:${(secsLeft % 60).toString().padStart(2, '0')}"
    val timerLow = secsLeft <= 30

    Surface(modifier = Modifier.fillMaxSize(), color = MTPaper) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp)) {

                // ── header ────────────────────────────────────────
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(bottom = 12.dp),
                ) {
                    Text("✕", fontSize = 20.sp, color = MTInk, modifier = Modifier.clickable { onBack() })
                    Text(
                        "Question ${currentQ + 1}",
                        fontSize = 14.sp, color = MTInk, modifier = Modifier.weight(1f),
                    )
                    Text("/ $actual", fontSize = 14.sp, color = MTInk60)
                    if (timed) {
                        Spacer(Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(if (timerLow) MTAccentSoft else Color.Transparent)
                                .border(1.5.dp, if (timerLow) MTAccent else MTInk25, RoundedCornerShape(20.dp))
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                        ) {
                            Text("◷ $mmss", fontSize = 13.sp, color = if (timerLow) MTAccent else MTInk)
                        }
                    }
                    Spacer(Modifier.width(4.dp))
                    Text(
                        "▦", fontSize = 20.sp, color = MTInk,
                        modifier = Modifier.clickable { showPalette = true },
                    )
                }

                // ── chapter label ─────────────────────────────────
                Text(
                    item.chapter.uppercase(),
                    fontSize = 10.sp, fontFamily = FontFamily.Monospace,
                    letterSpacing = 1.sp, color = MTInk60,
                    modifier = Modifier.padding(bottom = 8.dp),
                )

                // ── question card ─────────────────────────────────
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(MTPaper2)
                        .border(1.5.dp, MTInk25, RoundedCornerShape(14.dp))
                        .padding(16.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(item.question, fontSize = 18.sp, color = MTInk, textAlign = TextAlign.Center, lineHeight = 25.sp)
                }

                Spacer(Modifier.height(14.dp))

                // ── options ───────────────────────────────────────
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    item.options.forEachIndexed { idx, opt ->
                        val selected = answers[currentQ] == idx
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (selected) MTAccentSoft else MTPaper)
                                .border(1.5.dp, if (selected) MTAccent else MTInk25, RoundedCornerShape(12.dp))
                                .clickable {
                                    answers = answers.toMutableList().also { it[currentQ] = idx }
                                }
                                .padding(horizontal = 13.dp, vertical = 13.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(26.dp)
                                    .clip(CircleShape)
                                    .background(if (selected) MTAccent else Color.Transparent)
                                    .border(2.dp, if (selected) MTAccent else MTInk25, CircleShape),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    LETTERS[idx], fontSize = 12.sp,
                                    color = if (selected) Color.White else MTInk,
                                    fontWeight = FontWeight.Medium,
                                )
                            }
                            Text(opt, fontSize = 15.sp, color = MTInk, modifier = Modifier.weight(1f), lineHeight = 20.sp)
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))

                // ── nav row ───────────────────────────────────────
                Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                    // flag button
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (marked[currentQ]) MTAccentSoft else MTPaper)
                            .border(1.5.dp, if (marked[currentQ]) MTAccent else MTInk25, RoundedCornerShape(12.dp))
                            .clickable {
                                marked = marked.toMutableList().also { it[currentQ] = !it[currentQ] }
                            }
                            .padding(horizontal = 14.dp, vertical = 14.dp),
                    ) {
                        Text("⚑ ${if (marked[currentQ]) "Marked" else "Mark"}", fontSize = 13.sp, color = MTInk)
                    }

                    if (currentQ > 0) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MTPaper)
                                .border(1.5.dp, MTInk25, RoundedCornerShape(12.dp))
                                .clickable { currentQ-- }
                                .padding(vertical = 14.dp),
                            contentAlignment = Alignment.Center,
                        ) { Text("← Prev", fontSize = 14.sp, color = MTInk) }
                    }

                    if (currentQ + 1 < actual) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MTAccent)
                                .clickable { currentQ++ }
                                .padding(vertical = 14.dp),
                            contentAlignment = Alignment.Center,
                        ) { Text("Next →", fontSize = 14.sp, color = Color.White, fontWeight = FontWeight.SemiBold) }
                    } else {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MTAccent)
                                .clickable { showPalette = true }
                                .padding(vertical = 14.dp),
                            contentAlignment = Alignment.Center,
                        ) { Text("Review & submit", fontSize = 14.sp, color = Color.White, fontWeight = FontWeight.SemiBold) }
                    }
                }
            }

            // ── question palette overlay ───────────────────────────
            if (showPalette) {
                PaletteOverlay(
                    qs = qs,
                    answers = answers,
                    marked = marked,
                    currentQ = currentQ,
                    onDismiss = { showPalette = false },
                    onJump = { idx -> currentQ = idx; showPalette = false },
                    onSubmit = { showPalette = false; submit() },
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PaletteOverlay(
    qs: List<MockQuestion>,
    answers: List<Int?>,
    marked: List<Boolean>,
    currentQ: Int,
    onDismiss: () -> Unit,
    onJump: (Int) -> Unit,
    onSubmit: () -> Unit,
) {
    val answered = answers.count { it != null }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0x732B2824))
            .clickable { onDismiss() },
        contentAlignment = Alignment.BottomCenter,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .background(MTPaper)
                .clickable(onClick = {})
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Question palette", fontSize = 16.sp, color = MTInk, fontWeight = FontWeight.Medium)
                Text("✕", fontSize = 18.sp, color = MTInk, modifier = Modifier.clickable { onDismiss() })
            }

            // legend
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                listOf(
                    Triple(MTAccent, false, "answered"),
                    Triple(Color.Transparent, true, "marked"),
                    Triple(Color.Transparent, false, "blank"),
                ).forEach { (bg, isBorder, label) ->
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                        Box(
                            modifier = Modifier
                                .size(12.dp)
                                .clip(CircleShape)
                                .background(bg)
                                .border(if (isBorder) 2.dp else 0.dp, if (isBorder) MTAccent else Color.Transparent, CircleShape),
                        )
                        Text(label, fontSize = 11.sp, color = MTInk60)
                    }
                }
            }

            // grid
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(9.dp),
                verticalArrangement   = Arrangement.spacedBy(9.dp),
            ) {
                qs.indices.forEach { k ->
                    val isAnswered = answers[k] != null
                    val isMarked   = marked[k]
                    val isCurrent  = k == currentQ
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (isAnswered) MTAccent else Color.Transparent)
                            .border(
                                2.dp,
                                when {
                                    isCurrent  -> MTInk
                                    isMarked   -> MTAccent
                                    isAnswered -> MTAccent
                                    else       -> MTInk25
                                },
                                RoundedCornerShape(10.dp),
                            )
                            .clickable { onJump(k) },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            "${k + 1}", fontSize = 14.sp,
                            color = if (isAnswered) Color.White else MTInk,
                            fontWeight = FontWeight.Medium,
                        )
                    }
                }
            }

            Text(
                "$answered of ${qs.size} answered${if (answered < qs.size) " · ${qs.size - answered} blank" else ""}",
                fontSize = 13.sp, color = MTInk60, textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )

            Button(
                onClick = onSubmit,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MTAccent),
            ) {
                Text("Submit test", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
            }
        }
    }
}

// ════════════════════════════════════════════════════════════
//  REPORT
// ════════════════════════════════════════════════════════════

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MockReportScreen(
    subjectId: String,
    score: Int,
    total: Int,
    timeUsedSecs: Int,
    timed: Boolean,
    chapterScores: String,         // "Chapter:correct:total|..." encoded string
    onBack: () -> Unit,
    onTryAgain: () -> Unit,
    onReviseChapter: (chapter: String) -> Unit,
) {
    val pct = if (total > 0) (score * 100) / total else 0
    val tm  = "${timeUsedSecs / 60}m ${timeUsedSecs % 60}s"

    // parse chapter scores
    data class ChRow(val chapter: String, val correct: Int, val total: Int, val pct: Int)
    val rows = chapterScores.split("|").mapNotNull { seg ->
        val parts = seg.split(":")
        if (parts.size == 3) {
            val c = parts[1].toIntOrNull() ?: 0
            val t = parts[2].toIntOrNull() ?: 1
            ChRow(parts[0], c, t, (c * 100) / t.coerceAtLeast(1))
        } else null
    }
    val weakChapters = rows.filter { it.pct < 60 }.map { it.chapter }

    Surface(modifier = Modifier.fillMaxSize(), color = MTPaper) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
        ) {
            Row(
                modifier = Modifier.padding(bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text("✕", fontSize = 20.sp, color = MTInk, modifier = Modifier.clickable { onBack() })
                Spacer(Modifier.width(12.dp))
                Text("Report card", fontSize = 13.sp, color = MTInk60, modifier = Modifier.weight(1f))
            }

            // ── score card ────────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(MTAccentSoft)
                    .border(1.5.dp, MTInk25, RoundedCornerShape(14.dp))
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                MTRing(pct = pct, sizeDp = 84, label = "$pct%")
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("$score / $total", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = MTInk, lineHeight = 24.sp)
                    Text(if (pct >= 60) "Well done!" else "Keep practising", fontSize = 13.sp, color = MTInk60)
                    if (timed) Text("◷ Time used $tm", fontSize = 12.sp, color = MTInk60)
                }
            }

            Spacer(Modifier.height(16.dp))

            // ── by chapter ────────────────────────────────────────
            Text("By chapter", fontSize = 14.sp, color = MTInk, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                rows.forEach { r ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(r.chapter, fontSize = 13.sp, color = MTInk, lineHeight = 16.sp, modifier = Modifier.width(110.dp))
                        // progress bar
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(9.dp)
                                .clip(RoundedCornerShape(5.dp))
                                .background(MTInk25),
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(r.pct / 100f)
                                    .height(9.dp)
                                    .clip(RoundedCornerShape(5.dp))
                                    .background(MTAccent),
                            )
                        }
                        Text("${r.correct}/${r.total}", fontSize = 12.sp, color = MTInk60, modifier = Modifier.width(36.dp), textAlign = TextAlign.End)
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            // ── weak chapters ─────────────────────────────────────
            if (weakChapters.isNotEmpty()) {
                Text("Revisit these", fontSize = 14.sp, color = MTInk, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 10.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement   = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(bottom = 14.dp),
                ) {
                    weakChapters.forEach { ch ->
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(MTPaper2)
                                .border(1.5.dp, MTInk25, RoundedCornerShape(20.dp))
                                .clickable { onReviseChapter(ch) }
                                .padding(horizontal = 14.dp, vertical = 8.dp),
                        ) { Text("↻ $ch", fontSize = 13.sp, color = MTInk) }
                    }
                }
            }

            Spacer(Modifier.weight(1f))

            // ── actions ───────────────────────────────────────────
            Row(horizontalArrangement = Arrangement.spacedBy(9.dp), modifier = Modifier.padding(top = 12.dp)) {
                Button(
                    onClick = onTryAgain,
                    modifier = Modifier.weight(1f).height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MTPaper2),
                ) { Text("Try again", fontSize = 15.sp, color = MTInk) }
                Button(
                    onClick = onBack,
                    modifier = Modifier.weight(1f).height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MTAccent),
                ) { Text("Done", fontSize = 15.sp, color = Color.White, fontWeight = FontWeight.SemiBold) }
            }
        }
    }
}

// ── score ring ────────────────────────────────────────────────

@Composable
private fun MTRing(pct: Int, sizeDp: Int, label: String) {
    Box(
        modifier = Modifier
            .size(sizeDp.dp)
            .drawBehind {
                val stroke  = 6.dp.toPx()
                val inset   = stroke / 2f
                val arcSize = Size(this.size.width - stroke, this.size.height - stroke)
                val topLeft = Offset(inset, inset)
                drawArc(MTInk25, 0f, 360f, false, topLeft, arcSize, style = Stroke(stroke, cap = StrokeCap.Round))
                if (pct > 0) drawArc(MTAccent, -90f, 360f * pct / 100f, false, topLeft, arcSize, style = Stroke(stroke, cap = StrokeCap.Round))
            },
        contentAlignment = Alignment.Center,
    ) {
        Text(label, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = MTInk)
    }
}
