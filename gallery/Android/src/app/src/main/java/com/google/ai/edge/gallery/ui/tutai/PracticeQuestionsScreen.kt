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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val PQAccent     = Color(0xFFD8693A)
private val PQAccentSoft = Color(0xFFF3D9C8)
private val PQInk        = Color(0xFF2B2824)
private val PQInk60      = Color(0x992B2824)
private val PQInk25      = Color(0x402B2824)
private val PQPaper      = Color(0xFFFBFAF6)
private val PQPaper2     = Color(0xFFF3F0E8)

// Session-scoped mastery store: "chapter::topic" -> true when completed.
// Survives recomposition; resets when the process is killed (same model as the JS prototype).
object PracticeMastery {
    val done: MutableSet<String> = mutableSetOf()
    fun key(subjectId: String, chapter: String, topic: String) = "$subjectId::$chapter::$topic"
    fun mark(subjectId: String, chapter: String, topic: String) { done.add(key(subjectId, chapter, topic)) }
    fun isDone(subjectId: String, chapter: String, topic: String) = done.contains(key(subjectId, chapter, topic))
}

// question counts per topic (mirrors MCQ_BANK in StudySessionScreen)
private val TOPIC_Q_COUNT: Map<String, Int> = mapOf(
    "What is a fraction?"  to 3,
    "Equivalent fractions" to 3,
    "Nouns"                to 3,
    "Sources of light"     to 3,
    "Times tables"         to 3,
)
private fun qCountFor(topic: String) = TOPIC_Q_COUNT[topic] ?: 3

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PracticeQuestionsScreen(
    subjectId: String,
    cls: Int = 4,
    onBack: () -> Unit,
    onTopicClick: (subjectId: String, chapter: String, topic: String) -> Unit,
) {
    val subject  = SUBJECTS.find { it.id == subjectId } ?: SUBJECTS[0]
    val chapters = chaptersFor(subjectId, cls)

    var selectedChapter by rememberSaveable { mutableStateOf(chapters[0]) }

    // Recompute topics and mastery counts whenever chapter changes.
    // We read PracticeMastery here so that returning from a session (same process)
    // shows updated state on recomposition.
    val topics = topicsOf(selectedChapter)
    val doneCount    = topics.count { PracticeMastery.isDone(subjectId, selectedChapter, it) }
    val chapterTotal = topics.size
    val ringPct      = if (doneCount > 0) (doneCount * 100) / chapterTotal else 0

    Surface(modifier = Modifier.fillMaxSize(), color = PQPaper) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
        ) {
            // ── Top bar ───────────────────────────────────────────
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 12.dp),
            ) {
                IconButton(onClick = onBack, modifier = Modifier.size(36.dp)) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = PQInk)
                }
                Text("Practice Questions", fontSize = 16.sp, color = PQInk)
            }

            // ── Progress card ─────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(PQAccentSoft)
                    .border(1.5.dp, PQInk25, RoundedCornerShape(14.dp))
                    .padding(13.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(13.dp),
            ) {
                PQRing(pct = ringPct, done = doneCount, total = chapterTotal)
                Column(modifier = Modifier.weight(1f)) {
                    Text("Practise topic by topic", fontSize = 15.sp, color = PQInk, fontWeight = FontWeight.Medium)
                    Text(
                        if (doneCount > 0) "$doneCount of $chapterTotal topics done"
                        else "Pick a topic to start a focused set",
                        fontSize = 12.sp,
                        color = PQInk60,
                        modifier = Modifier.padding(top = 2.dp),
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Chapter chips ─────────────────────────────────────
            Text("Chapter", fontSize = 13.sp, color = PQInk60, modifier = Modifier.padding(bottom = 8.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement   = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 16.dp),
            ) {
                chapters.forEach { ch ->
                    val active = ch == selectedChapter
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(if (active) PQAccent else PQPaper2)
                            .border(1.5.dp, if (active) PQAccent else PQInk25, RoundedCornerShape(20.dp))
                            .clickable { selectedChapter = ch }
                            .padding(horizontal = 13.dp, vertical = 7.dp),
                    ) {
                        Text(ch, fontSize = 13.sp, color = if (active) Color.White else PQInk)
                    }
                }
            }

            // ── Topics list ───────────────────────────────────────
            Text("Topics in $selectedChapter", fontSize = 13.sp, color = PQInk60, modifier = Modifier.padding(bottom = 8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                topics.forEachIndexed { idx, topic ->
                    val isDone = PracticeMastery.isDone(subjectId, selectedChapter, topic)
                    val qCount = qCountFor(topic)

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(PQPaper)
                            .border(1.5.dp, PQInk25, RoundedCornerShape(12.dp))
                            .clickable { onTopicClick(subjectId, selectedChapter, topic) }
                            .padding(horizontal = 13.dp, vertical = 13.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        // done/number badge
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(if (isDone) PQAccent else Color.Transparent)
                                .border(2.dp, if (isDone) PQAccent else PQInk, CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                if (isDone) "✓" else "${idx + 1}",
                                fontSize = 12.sp,
                                color = if (isDone) Color.White else PQInk,
                                fontWeight = FontWeight.Medium,
                            )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(topic, fontSize = 15.sp, color = PQInk, lineHeight = 20.sp)
                            Text(
                                if (isDone) "Done · tap to redo" else "$qCount questions",
                                fontSize = 12.sp,
                                color = PQInk60,
                                modifier = Modifier.padding(top = 2.dp),
                            )
                        }

                        Text("›", fontSize = 18.sp, color = PQInk60)
                    }
                }
            }
        }
    }
}

// ── mini progress ring ────────────────────────────────────────

@Composable
private fun PQRing(pct: Int, done: Int, total: Int) {
    val accent = PQAccent
    val track  = PQInk25
    Box(
        modifier = Modifier
            .size(50.dp)
            .drawBehind {
                val stroke  = 5.dp.toPx()
                val inset   = stroke / 2f
                val arcSize = Size(this.size.width - stroke, this.size.height - stroke)
                val topLeft = Offset(inset, inset)
                drawArc(track,  0f,   360f,              false, topLeft, arcSize, style = Stroke(stroke, cap = StrokeCap.Round))
                if (pct > 0)
                    drawArc(accent, -90f, 360f * pct / 100f, false, topLeft, arcSize, style = Stroke(stroke, cap = StrokeCap.Round))
            },
        contentAlignment = Alignment.Center,
    ) {
        Text("$done/$total", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = PQInk)
    }
}
