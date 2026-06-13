package com.google.ai.edge.gallery.ui.tutai

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val TQAccent     = Color(0xFFD8693A)
private val TQAccentSoft = Color(0xFFF3D9C8)
private val TQInk        = Color(0xFF2B2824)
private val TQInk60      = Color(0x992B2824)
private val TQInk25      = Color(0x402B2824)
private val TQPaper      = Color(0xFFFBFAF6)
private val TQPaper2     = Color(0xFFF3F0E8)
private val TQWrong      = Color(0xFFF4E3DC)

private val LETTERS = listOf("A", "B", "C", "D")

/**
 * Standalone MCQ runner launched from Practice Questions (Exam Prep).
 * No LEARN phase — shows the predefined question bank directly.
 * Matches the design's TopicQ screen.
 */
@Composable
fun TopicQScreen(
    subjectId: String,
    chapter: String,
    topic: String,
    onBack: () -> Unit,
    onNextTopic: (() -> Unit)?,   // null if this is the last topic; nav graph pre-bakes the next topic
    onDone: () -> Unit = {},
) {
    val questions = remember(topic) { questionsFor(topic) }

    var qIndex   by rememberSaveable { mutableIntStateOf(0) }
    var selected by rememberSaveable { mutableStateOf<Int?>(null) }
    var checked  by rememberSaveable { mutableStateOf(false) }
    var score    by rememberSaveable { mutableIntStateOf(0) }
    var done     by rememberSaveable { mutableStateOf(false) }

    if (done) {
        DoneScreen(
            topic       = topic,
            score       = score,
            total       = questions.size,
            onBack      = onBack,
            onNextTopic = onNextTopic,   // pre-baked lambda or null
        )
        return
    }

    val item    = questions[qIndex]
    val isRight = checked && selected == item.correct

    fun advance() {
        if (qIndex + 1 >= questions.size) {
            done = true
            onDone()
        } else {
            qIndex++; selected = null; checked = false
        }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = TQPaper) {
        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp)) {

            // ── header: close + progress bars + counter ───────────
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.padding(bottom = 6.dp),
            ) {
                Text("✕", fontSize = 20.sp, color = TQInk, modifier = Modifier.clickable { onBack() })
                Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    questions.forEachIndexed { i, _ ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    when {
                                        i < qIndex  -> TQAccent
                                        i == qIndex -> TQInk60
                                        else        -> TQInk25
                                    }
                                ),
                        )
                    }
                }
                Text("${qIndex + 1}/${questions.size}", fontSize = 13.sp, color = TQInk60)
            }

            Text(topic, fontSize = 13.sp, color = TQInk60, modifier = Modifier.padding(bottom = 12.dp))

            // ── question card ─────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(TQPaper2)
                    .border(1.5.dp, TQInk25, RoundedCornerShape(14.dp))
                    .padding(16.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(item.question, fontSize = 17.sp, color = TQInk, textAlign = TextAlign.Center, lineHeight = 24.sp)
            }

            Spacer(Modifier.height(14.dp))

            // ── options ───────────────────────────────────────────
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item.options.forEachIndexed { idx, opt ->
                    val isCorrect  = checked && idx == item.correct
                    val isWrong    = checked && selected == idx && idx != item.correct
                    val isSelected = selected == idx

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                when {
                                    isCorrect  -> TQAccentSoft
                                    isWrong    -> TQWrong
                                    isSelected -> TQAccentSoft
                                    else       -> TQPaper
                                }
                            )
                            .border(
                                1.5.dp,
                                when {
                                    isCorrect || isWrong || isSelected -> TQAccent
                                    else -> TQInk25
                                },
                                RoundedCornerShape(12.dp),
                            )
                            .clickable(enabled = !checked) { selected = idx }
                            .padding(horizontal = 13.dp, vertical = 13.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(26.dp)
                                .clip(CircleShape)
                                .border(2.dp, if (isSelected || isCorrect) TQAccent else TQInk25, CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(LETTERS[idx], fontSize = 12.sp, color = TQInk, fontWeight = FontWeight.Medium)
                        }
                        Text(opt, fontSize = 15.sp, color = TQInk, modifier = Modifier.weight(1f), lineHeight = 20.sp)
                        if (isCorrect) Text("✓", fontSize = 16.sp, color = TQAccent, fontWeight = FontWeight.Bold)
                        if (isWrong)   Text("✕", fontSize = 16.sp, color = TQInk60)
                    }
                }
            }

            // ── feedback box ──────────────────────────────────────
            if (checked) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(TQPaper2)
                        .border(1.5.dp, TQInk25, RoundedCornerShape(12.dp))
                        .padding(12.dp),
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(if (isRight) "✓" else "ℹ", fontSize = 15.sp, color = TQAccent)
                        Text(item.explanation, fontSize = 13.sp, color = TQInk, lineHeight = 19.sp, modifier = Modifier.weight(1f))
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // ── action button ─────────────────────────────────────
            if (!checked) {
                Button(
                    onClick = {
                        if (selected != null) {
                            checked = true
                            if (selected == item.correct) score++
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = TQAccent),
                    enabled = selected != null,
                ) {
                    Text("Check answer", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                }
            } else {
                Button(
                    onClick = { advance() },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = TQAccent),
                ) {
                    Text(
                        if (qIndex + 1 >= questions.size) "Finish topic" else "Next →",
                        fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color.White,
                    )
                }
            }
        }
    }
}

// ── DONE screen ───────────────────────────────────────────────

@Composable
private fun DoneScreen(
    topic: String,
    score: Int,
    total: Int,
    onBack: () -> Unit,
    onNextTopic: (() -> Unit)?,
) {
    val pct = if (total > 0) (score * 100) / total else 0

    Surface(modifier = Modifier.fillMaxSize(), color = TQPaper) {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp),
        ) {
            Row(modifier = Modifier.padding(bottom = 8.dp)) {
                Text("✕", fontSize = 20.sp, color = TQInk, modifier = Modifier.clickable { onBack() })
            }

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                TQRing(pct = pct, score = score, total = total, sizeDp = 110)
                Spacer(Modifier.height(18.dp))
                Text(topic, fontSize = 20.sp, fontWeight = FontWeight.SemiBold, color = TQInk, textAlign = TextAlign.Center, lineHeight = 26.sp)
                Spacer(Modifier.height(6.dp))
                Text("Topic marked as revised.", fontSize = 14.sp, color = TQInk60, textAlign = TextAlign.Center)
            }

            onNextTopic?.let { goNext ->
                Button(
                    onClick = goNext,
                    modifier = Modifier.fillMaxWidth().height(54.dp).padding(bottom = 8.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = TQAccent),
                ) {
                    Text("Next topic →", fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                }
            }

            Button(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TQPaper2),
            ) {
                Text("Back to chapter", fontSize = 15.sp, color = TQInk)
            }
        }
    }
}

// ── score ring ────────────────────────────────────────────────

@Composable
private fun TQRing(pct: Int, score: Int, total: Int, sizeDp: Int) {
    Box(
        modifier = Modifier
            .size(sizeDp.dp)
            .drawBehind {
                val stroke  = 8.dp.toPx()
                val inset   = stroke / 2f
                val arcSize = Size(this.size.width - stroke, this.size.height - stroke)
                val topLeft = Offset(inset, inset)
                drawArc(TQInk25, 0f, 360f, false, topLeft, arcSize, style = Stroke(stroke, cap = StrokeCap.Round))
                if (pct > 0) drawArc(TQAccent, -90f, 360f * pct / 100f, false, topLeft, arcSize, style = Stroke(stroke, cap = StrokeCap.Round))
            },
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("$score/$total", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = TQInk)
            Text("$pct%", fontSize = 13.sp, color = TQInk60)
        }
    }
}
