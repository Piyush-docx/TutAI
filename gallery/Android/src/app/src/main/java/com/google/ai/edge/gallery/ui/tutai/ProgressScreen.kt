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

private val PrAccent     = Color(0xFFD8693A)
private val PrAccentSoft = Color(0xFFF3D9C8)
private val PrInk        = Color(0xFF2B2824)
private val PrInk60      = Color(0x992B2824)
private val PrInk25      = Color(0x402B2824)
private val PrPaper      = Color(0xFFFBFAF6)
private val PrPaper2     = Color(0xFFF3F0E8)

// mock progress per subject — will hook to real data when LLM session tracking lands
private val SUBJECT_PROGRESS = mapOf(
    "math" to 60, "eng" to 45, "hin" to 30,
    "evs" to 80, "sci" to 20, "sst" to 10,
)

private val DAYS = listOf("M", "T", "W", "T", "F", "S", "S")
private const val STREAK = 5  // days done this week

private data class Badge(val symbol: String, val label: String, val earned: Boolean)
private val BADGES = listOf(
    Badge("★", "First quiz",   earned = true),
    Badge("◆", "5-day streak", earned = true),
    Badge("◉", "10 topics",    earned = true),
    Badge("▲", "Math whiz",    earned = false),
    Badge("◇", "Speed star",   earned = false),
)

@Composable
fun ProgressScreen(
    onBack: () -> Unit,
    onReviseWeakSpot: (subjectId: String, chapter: String) -> Unit,
) {
    Surface(modifier = Modifier.fillMaxSize(), color = PrPaper) {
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
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = PrInk)
                }
                Text("Your progress", fontSize = 16.sp, color = PrInk)
            }

            // ── Streak card ───────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(PrAccentSoft)
                    .border(1.5.dp, PrInk25, RoundedCornerShape(14.dp))
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                // Blob icon (flame stand-in without emoji)
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(PrAccent),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("◉", fontSize = 22.sp, color = Color.White)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("$STREAK day streak", fontSize = 22.sp, fontWeight = FontWeight.SemiBold, color = PrInk, lineHeight = 26.sp)
                    Text("Keep it going — learn a bit today", fontSize = 12.sp, color = PrInk60, modifier = Modifier.padding(top = 2.dp))
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // ── 7-day dot row ─────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                DAYS.forEachIndexed { i, day ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(26.dp)
                                .clip(CircleShape)
                                .background(if (i < STREAK) PrAccent else Color.Transparent)
                                .border(2.dp, if (i < STREAK) PrAccent else PrInk25, CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            if (i < STREAK) Text("✓", fontSize = 11.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Text(day, fontSize = 10.sp, color = PrInk60)
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // ── Milestones ────────────────────────────────────────
            Text("Milestones", fontSize = 14.sp, color = PrInk, modifier = Modifier.padding(bottom = 10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                BADGES.forEach { badge ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(5.dp),
                        modifier = Modifier.weight(1f),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(if (badge.earned) PrAccentSoft else Color.Transparent)
                                .border(2.dp, if (badge.earned) PrInk else PrInk25, CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                badge.symbol,
                                fontSize = 18.sp,
                                color = if (badge.earned) PrInk else PrInk25,
                            )
                        }
                        Text(
                            badge.label,
                            fontSize = 9.sp,
                            color = if (badge.earned) PrInk else PrInk25,
                            lineHeight = 12.sp,
                            modifier = Modifier.width(48.dp),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // ── By subject ────────────────────────────────────────
            Text("By subject", fontSize = 14.sp, color = PrInk, modifier = Modifier.padding(bottom = 10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SUBJECTS.take(6).forEach { subject ->
                    val pct = SUBJECT_PROGRESS[subject.id] ?: 0
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(PrPaper2)
                            .border(1.5.dp, PrInk25, RoundedCornerShape(12.dp))
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(PrAccentSoft),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(subject.symbol, fontSize = 13.sp, color = PrInk)
                        }
                        Text(subject.label, fontSize = 14.sp, color = PrInk, modifier = Modifier.width(60.dp))
                        // Progress bar
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(PrInk25),
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(pct / 100f)
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(PrAccent),
                            )
                        }
                        Text("$pct%", fontSize = 12.sp, color = PrInk60, modifier = Modifier.width(32.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // ── Weak spot tile ────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(PrPaper)
                    .border(1.5.dp, PrAccent, RoundedCornerShape(14.dp))
                    .clickable { onReviseWeakSpot("math", "Time & Money") }
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text("!", fontSize = 20.sp, color = PrAccent, fontWeight = FontWeight.Bold)
                Column(modifier = Modifier.weight(1f)) {
                    Text("Weak spot: Time & Money", fontSize = 14.sp, color = PrInk)
                    Text("Revise to boost your score", fontSize = 12.sp, color = PrInk60)
                }
                Text("›", fontSize = 18.sp, color = PrInk60)
            }
        }
    }
}
