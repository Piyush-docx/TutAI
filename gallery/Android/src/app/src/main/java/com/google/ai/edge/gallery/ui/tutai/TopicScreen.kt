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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val TAccent     = Color(0xFFD8693A)
private val TAccentSoft = Color(0xFFF3D9C8)
private val TInk        = Color(0xFF2B2824)
private val TInk60      = Color(0x992B2824)
private val TInk25      = Color(0x402B2824)
private val TPaper      = Color(0xFFFBFAF6)
private val TPaper2     = Color(0xFFF3F0E8)

@Composable
fun TopicScreen(
    subjectId: String,
    chapter: String,
    topic: String,
    cls: Int,
    onBack: () -> Unit,
    onLearn: (subjectId: String, chapter: String, topic: String) -> Unit,
    onSimplify: (question: String) -> Unit,
    onKeyPoints: (subjectId: String, chapter: String, topic: String) -> Unit,
    onPractice: (subjectId: String, chapter: String, topic: String) -> Unit,
) {
    val subject = SUBJECTS.find { it.id == subjectId } ?: SUBJECTS[0]

    Surface(modifier = Modifier.fillMaxSize(), color = TPaper) {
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
                modifier = Modifier.padding(bottom = 10.dp),
            ) {
                IconButton(onClick = onBack, modifier = Modifier.size(36.dp)) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TInk)
                }
                Text("${subject.label} › $chapter", fontSize = 13.sp, color = TInk60)
            }

            Text(topic, fontSize = 22.sp, fontWeight = FontWeight.SemiBold, color = TInk, lineHeight = 28.sp)
            Spacer(modifier = Modifier.height(12.dp))

            // ── Illustration placeholder ──────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(TPaper2)
                    .border(1.5.dp, TInk25, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Text("[ illustration ]", fontSize = 13.sp, color = TInk60)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ── Learn this topic (primary CTA) ────────────────────
            Button(
                onClick = { onLearn(subjectId, chapter, topic) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TAccent),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(3.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text("◉", fontSize = 20.sp, color = Color.White)
                        Text("Learn this topic", fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                    }
                    Text(
                        "Read, then check yourself · Class $cls",
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.88f),
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // ── 3 quick action tiles ──────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                listOf(
                    Triple("◯", "Simplify")  { onSimplify("$topic in simple words") },
                    Triple("▤", "Key points") { onKeyPoints(subjectId, chapter, topic) },
                    Triple("◇", "Practice")   { onPractice(subjectId, chapter, topic) },
                ).forEach { (symbol, label, action) ->
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(TPaper)
                            .border(1.5.dp, TInk25, RoundedCornerShape(12.dp))
                            .clickable { action() }
                            .padding(vertical = 12.dp, horizontal = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(symbol, fontSize = 22.sp, color = TInk)
                        Text(label, fontSize = 12.sp, color = TInk, fontWeight = FontWeight.Medium)
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // ── You'll learn section ──────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(TPaper2)
                    .border(1.5.dp, TInk25, RoundedCornerShape(14.dp))
                    .padding(14.dp),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("You'll learn", fontSize = 14.sp, color = TInk, fontWeight = FontWeight.Medium)
                    listOf(0.95f, 1.00f, 0.80f, 0.60f).forEach { fraction ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(fraction)
                                .height(10.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(TInk25)
                        )
                    }
                }
            }
        }
    }
}
