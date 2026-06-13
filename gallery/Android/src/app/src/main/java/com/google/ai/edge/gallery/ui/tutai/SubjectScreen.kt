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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val SAccent     = Color(0xFFD8693A)
private val SAccentSoft = Color(0xFFF3D9C8)
private val SInk        = Color(0xFF2B2824)
private val SInk60      = Color(0x992B2824)
private val SInk25      = Color(0x402B2824)
private val SPaper      = Color(0xFFFBFAF6)


@Composable
fun SubjectScreen(
    subjectId: String,
    cls: Int,
    onBack: () -> Unit,
    onChapterClick: (subjectId: String, chapter: String) -> Unit,
    onStartLearning: (subjectId: String, chapter: String, topic: String) -> Unit,
    onRevise: (subjectId: String) -> Unit,
    onExam: (subjectId: String) -> Unit,
) {
    val subject = SUBJECTS.find { it.id == subjectId } ?: SUBJECTS[0]
    val chapters = chaptersFor(subjectId, cls)
    val firstChapter = chapters[0]
    val firstTopic = topicsOf(firstChapter)[0]

    Surface(modifier = Modifier.fillMaxSize(), color = SPaper) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
        ) {
            // ── Top bar: back + subject icon + name + progress ────
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                IconButton(onClick = onBack, modifier = Modifier.size(36.dp)) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = SInk)
                }
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(SAccentSoft),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(subject.symbol, fontSize = 18.sp, color = SInk)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(subject.label, fontSize = 20.sp, fontWeight = FontWeight.SemiBold, color = SInk)
                    Text("Class $cls", fontSize = 12.sp, color = SInk60)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Start learning card ───────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(SPaper)
                    .border(1.5.dp, SInk25, RoundedCornerShape(14.dp))
                    .clickable { onStartLearning(subjectId, firstChapter, firstTopic) }
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(SAccentSoft),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("◉", fontSize = 18.sp, color = SInk)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("Start learning", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = SInk)
                    Text(
                        "$firstChapter · $firstTopic",
                        fontSize = 12.sp,
                        color = SInk60,
                        maxLines = 1,
                    )
                }
                Text("›", fontSize = 20.sp, color = SInk60)
            }

            Spacer(modifier = Modifier.height(10.dp))

            // ── Revise row ────────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(SPaper)
                    .border(1.5.dp, SInk25, RoundedCornerShape(14.dp))
                    .clickable { onRevise(subjectId) }
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(11.dp),
            ) {
                Text("▤", fontSize = 20.sp, color = SInk)
                Text("Revise", fontSize = 15.sp, modifier = Modifier.weight(1f), color = SInk)
                Text("›", fontSize = 18.sp, color = SInk60)
            }

            Spacer(modifier = Modifier.height(10.dp))

            // ── Exam Prep banner ──────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(SAccentSoft)
                    .border(1.5.dp, SInk25, RoundedCornerShape(14.dp))
                    .clickable { onExam(subjectId) }
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(11.dp),
            ) {
                Text("★", fontSize = 22.sp, color = SInk)
                Column(modifier = Modifier.weight(1f)) {
                    Text("Exam Prep", fontSize = 15.sp, fontWeight = FontWeight.Medium, color = SInk)
                    Text("Practice questions · mock test · important Qs", fontSize = 12.sp, color = SInk60)
                }
                Text("›", fontSize = 18.sp, color = SInk60)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Chapters list ─────────────────────────────────────
            Text("Chapters", fontSize = 14.sp, color = SInk, modifier = Modifier.padding(bottom = 8.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                chapters.forEachIndexed { i, chapter ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(SPaper)
                            .border(1.5.dp, SInk25, RoundedCornerShape(12.dp))
                            .clickable { onChapterClick(subjectId, chapter) }
                            .padding(horizontal = 12.dp, vertical = 11.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(Color.Transparent)
                                .border(2.dp, SInk, CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                "${i + 1}",
                                fontSize = 11.sp,
                                color = SInk,
                                fontWeight = FontWeight.Medium,
                            )
                        }
                        Text(chapter, fontSize = 15.sp, modifier = Modifier.weight(1f), color = SInk)
                        Text("›", fontSize = 18.sp, color = SInk60)
                    }
                }
            }
        }
    }
}

