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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val RvAccent     = Color(0xFFD8693A)
private val RvAccentSoft = Color(0xFFF3D9C8)
private val RvInk        = Color(0xFF2B2824)
private val RvInk60      = Color(0x992B2824)
private val RvInk25      = Color(0x402B2824)
private val RvPaper      = Color(0xFFFBFAF6)
private val RvPaper2     = Color(0xFFF3F0E8)

// Sample key-point skeletons — widths for 3 bullet bars
private val KEY_POINT_WIDTHS = listOf(0.90f, 0.78f, 0.84f)

// Sample "remember this" formulas per chapter
private val REMEMBER_THIS: Map<String, List<String>> = mapOf(
    "Fractions"      to listOf("1/2 = 2/4 = 0.5", "numerator / denominator"),
    "Multiplication" to listOf("a × b = b × a", "anything × 0 = 0"),
    "Light"          to listOf("angle of incidence = angle of reflection", "light travels in straight lines"),
    "Sound"          to listOf("sound needs a medium to travel", "higher frequency = higher pitch"),
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RevisionScreen(
    subjectId: String,
    chapter: String,
    topics: List<String>,
    onBack: () -> Unit,
    onTestYourself: (subjectId: String, chapter: String) -> Unit,
) {
    val subject    = SUBJECTS.find { it.id == subjectId } ?: SUBJECTS[0]
    val rememberLines = REMEMBER_THIS[chapter] ?: listOf("$chapter — key formula here", "Practice makes perfect")

    Surface(modifier = Modifier.fillMaxSize(), color = RvPaper) {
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
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = RvInk)
                }
                Text("Revise · ${subject.label}", fontSize = 13.sp, color = RvInk60)
            }

            Text(chapter, fontSize = 22.sp, fontWeight = FontWeight.SemiBold, color = RvInk)
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                if (topics.isNotEmpty()) "${topics.size} topic${if (topics.size > 1) "s" else ""} to revise"
                else "Quick summary before your test",
                fontSize = 13.sp,
                color = RvInk60,
            )

            // ── Topic chips ───────────────────────────────────────
            if (topics.isNotEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(7.dp),
                    verticalArrangement   = Arrangement.spacedBy(7.dp),
                ) {
                    topics.forEach { t ->
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(RvAccent)
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                        ) {
                            Text(t, fontSize = 12.sp, color = Color.White)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ── Key points card ───────────────────────────────────
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(RvPaper2)
                    .border(1.5.dp, RvInk25, RoundedCornerShape(14.dp))
                    .padding(13.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text("Key points", fontSize = 14.sp, color = RvInk, fontWeight = FontWeight.Medium)
                KEY_POINT_WIDTHS.forEachIndexed { i, w ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(9.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(18.dp)
                                .clip(CircleShape)
                                .background(RvAccent),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text("${i + 1}", fontSize = 11.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(w)
                                .height(8.dp)
                                .clip(RoundedCornerShape(5.dp))
                                .background(RvInk25)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // ── Remember this card ────────────────────────────────
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(RvAccentSoft)
                    .border(1.5.dp, RvInk25, RoundedCornerShape(14.dp))
                    .padding(13.dp),
                verticalArrangement = Arrangement.spacedBy(9.dp),
            ) {
                Text("Remember this", fontSize = 14.sp, color = RvInk, fontWeight = FontWeight.Medium)
                rememberLines.forEach { line ->
                    Text(
                        line,
                        fontSize = 14.sp,
                        color = RvInk,
                        fontFamily = FontFamily.Monospace,
                        letterSpacing = 0.5.sp,
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // ── In one line card ──────────────────────────────────
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(RvPaper2)
                    .border(1.5.dp, RvInk25, RoundedCornerShape(14.dp))
                    .padding(13.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text("In one line", fontSize = 14.sp, color = RvInk, fontWeight = FontWeight.Medium)
                Box(
                    modifier = Modifier
                        .fillMaxWidth(1f)
                        .height(10.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(RvInk25)
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.64f)
                        .height(10.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(RvInk25)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Test yourself CTA ─────────────────────────────────
            Button(
                onClick = { onTestYourself(subjectId, chapter) },
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = RvAccent),
            ) {
                Text(
                    "◇  Test yourself",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                )
            }
        }
    }
}
