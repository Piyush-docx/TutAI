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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val EAccent     = Color(0xFFD8693A)
private val EAccentSoft = Color(0xFFF3D9C8)
private val EInk        = Color(0xFF2B2824)
private val EInk60      = Color(0x992B2824)
private val EInk25      = Color(0x402B2824)
private val EPaper      = Color(0xFFFBFAF6)
private val EPaper2     = Color(0xFFF3F0E8)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExamScreen(
    subjectId: String,
    cls: Int = 4,
    onBack: () -> Unit,
    onMockTest: (subjectId: String) -> Unit,
    onPracticeQuestions: (subjectId: String) -> Unit,
    onWeakChapter: (subjectId: String, chapter: String) -> Unit,
) {
    val subject  = SUBJECTS.find { it.id == subjectId } ?: SUBJECTS[0]
    val chapters = chaptersFor(subjectId, cls)
    val weakChapters = listOf(
        chapters.getOrElse(1) { chapters[0] },
        chapters.getOrElse(3) { chapters.last() },
    )

    Surface(modifier = Modifier.fillMaxSize(), color = EPaper) {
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
                modifier = Modifier.padding(bottom = 14.dp),
            ) {
                IconButton(onClick = onBack, modifier = Modifier.size(36.dp)) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = EInk)
                }
                Text(subject.label, fontSize = 13.sp, color = EInk60)
            }

            Text("Exam Prep", fontSize = 23.sp, fontWeight = FontWeight.SemiBold, color = EInk)
            Spacer(modifier = Modifier.height(12.dp))

            // ── Mock Test tile ────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(EAccentSoft)
                    .border(1.5.dp, EInk25, RoundedCornerShape(14.dp))
                    .clickable { onMockTest(subjectId) }
                    .padding(horizontal = 16.dp, vertical = 15.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(13.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(EPaper),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("◇", fontSize = 22.sp, color = EInk)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("Mock Test", fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = EInk, lineHeight = 20.sp)
                    Text("Full exam sim · sealed · timer optional", fontSize = 12.sp, color = EInk60)
                }
                Text("›", fontSize = 20.sp, color = EInk60)
            }

            Spacer(modifier = Modifier.height(10.dp))

            // ── Practice Questions tile ───────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(EPaper)
                    .border(1.5.dp, EInk25, RoundedCornerShape(14.dp))
                    .clickable { onPracticeQuestions(subjectId) }
                    .padding(horizontal = 16.dp, vertical = 15.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(13.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(EAccentSoft),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("▤", fontSize = 22.sp, color = EInk)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("Practice Questions", fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = EInk, lineHeight = 20.sp)
                    Text("Topic-wise · with answers", fontSize = 12.sp, color = EInk60)
                }
                Text("›", fontSize = 20.sp, color = EInk60)
            }

            Spacer(modifier = Modifier.height(14.dp))

            // ── Weak chapters ─────────────────────────────────────
            Text("Weak chapters to focus", fontSize = 13.sp, color = EInk60, modifier = Modifier.padding(bottom = 8.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement   = Arrangement.spacedBy(8.dp),
            ) {
                weakChapters.forEach { ch ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(EPaper2)
                            .border(1.5.dp, EInk25, RoundedCornerShape(20.dp))
                            .clickable { onWeakChapter(subjectId, ch) }
                            .padding(horizontal = 14.dp, vertical = 8.dp),
                    ) {
                        Text(ch, fontSize = 13.sp, color = EInk)
                    }
                }
            }
        }
    }
}

