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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import com.google.ai.edge.gallery.data.UserProfile

private val Accent     = Color(0xFFD8693A)
private val AccentSoft = Color(0xFFF3D9C8)
private val Ink        = Color(0xFF2B2824)
private val Ink60      = Color(0x992B2824)
private val Ink25      = Color(0x402B2824)
private val Paper      = Color(0xFFFBFAF6)
private val Paper2     = Color(0xFFF3F0E8)


@Composable
fun TutAIHomeScreen(
    profile: UserProfile,
    onAskQuestion: () -> Unit,
    onSubjectClick: (Subject) -> Unit,
    onDailyPractice: () -> Unit,
    onAvatarClick: () -> Unit,
    onProgressClick: () -> Unit = {},
) {
    Surface(modifier = Modifier.fillMaxSize(), color = Paper) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 20.dp),
        ) {
            // ── Top bar: avatar + greeting + streak ──────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Paper2)
                            .border(1.5.dp, Ink25, RoundedCornerShape(12.dp))
                            .clickable { onAvatarClick() },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            profile.name.firstOrNull()?.uppercase() ?: "A",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Ink,
                        )
                    }
                    Column {
                        Text("Hi, ${profile.name}!", fontSize = 20.sp, fontWeight = FontWeight.SemiBold, color = Ink)
                        Text("Class ${profile.cls}", fontSize = 12.sp, color = Ink60)
                    }
                }

                // Streak pill — taps to Progress screen
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(AccentSoft)
                        .border(1.5.dp, Ink25, RoundedCornerShape(10.dp))
                        .clickable { onProgressClick() }
                        .padding(horizontal = 12.dp, vertical = 7.dp),
                ) {
                    Text("🔥 5", fontSize = 14.sp, color = Ink)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Ask a question card ───────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(Paper)
                    .border(1.5.dp, Ink25, RoundedCornerShape(14.dp))
                    .clickable { onAskQuestion() }
                    .padding(13.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(AccentSoft),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("?", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Ink)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("Ask a question", fontSize = 15.sp, fontWeight = FontWeight.Medium, color = Ink)
                    Text(
                        "Questions or homework — explained, with steps",
                        fontSize = 12.sp,
                        color = Ink60,
                    )
                }
                Text("›", fontSize = 20.sp, color = Ink60)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Subject grid ──────────────────────────────────────
            Text("Pick a subject", fontSize = 14.sp, color = Ink, modifier = Modifier.padding(bottom = 10.dp))

            val rows = SUBJECTS.chunked(2)
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                rows.forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        row.forEach { subject ->
                            SubjectTile(
                                subject = subject,
                                modifier = Modifier.weight(1f),
                                onClick = { onSubjectClick(subject) },
                            )
                        }
                        if (row.size == 1) Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ── Daily Practice banner ─────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(AccentSoft)
                    .border(1.5.dp, Ink25, RoundedCornerShape(14.dp))
                    .clickable { onDailyPractice() }
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text("◇", fontSize = 24.sp, color = Ink)
                Column(modifier = Modifier.weight(1f)) {
                    Text("Daily Practice", fontSize = 15.sp, fontWeight = FontWeight.Medium, color = Ink)
                    Text("A few quick questions for today", fontSize = 12.sp, color = Ink60)
                }
                Text("›", fontSize = 20.sp, color = Ink60)
            }
        }
    }
}

@Composable
private fun SubjectTile(subject: Subject, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Paper)
            .border(1.5.dp, Ink25, RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(AccentSoft),
            contentAlignment = Alignment.Center,
        ) {
            Text(subject.symbol, fontSize = 16.sp, color = Ink)
        }
        Text(subject.label, fontSize = 15.sp, fontWeight = FontWeight.Medium, color = Ink)

        // Progress bar placeholder (0% for now — will hook to real data later)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(5.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(Ink25)
        ) {
            Box(
                modifier = Modifier
                    .width(0.dp) // will be dynamic later
                    .height(5.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(Accent)
            )
        }
    }
}
