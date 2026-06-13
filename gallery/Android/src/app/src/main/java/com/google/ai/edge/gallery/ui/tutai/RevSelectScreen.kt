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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val RsAccent     = Color(0xFFD8693A)
private val RsAccentSoft = Color(0xFFF3D9C8)
private val RsInk        = Color(0xFF2B2824)
private val RsInk60      = Color(0x992B2824)
private val RsInk25      = Color(0x402B2824)
private val RsPaper      = Color(0xFFFBFAF6)
private val RsPaper2     = Color(0xFFF3F0E8)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RevSelectScreen(
    subjectId: String,
    cls: Int = 4,
    onBack: () -> Unit,
    onRevise: (subjectId: String, chapter: String, topics: List<String>) -> Unit,
) {
    val subject  = SUBJECTS.find { it.id == subjectId } ?: SUBJECTS[0]
    val chapters = chaptersFor(subjectId, cls)

    var selectedChapter by remember { mutableStateOf(chapters[0]) }
    var selectedTopics  by remember { mutableStateOf<Set<String>>(emptySet()) }

    val topics  = topicsOf(selectedChapter)
    val allOn   = selectedTopics.size == topics.size
    val count   = selectedTopics.size.takeIf { it > 0 } ?: topics.size

    val pickChapter = { ch: String ->
        selectedChapter = ch
        selectedTopics  = emptySet()
    }
    val toggleTopic = { t: String ->
        selectedTopics = if (selectedTopics.contains(t))
            selectedTopics - t else selectedTopics + t
    }
    val toggleAll = {
        selectedTopics = if (allOn) emptySet() else topics.toSet()
    }

    Surface(modifier = Modifier.fillMaxSize(), color = RsPaper) {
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
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = RsInk)
                }
                Text("What to revise", fontSize = 16.sp, color = RsInk)
            }

            // ── Chapter chips ─────────────────────────────────────
            Text("Choose a chapter", fontSize = 13.sp, color = RsInk60, modifier = Modifier.padding(bottom = 8.dp))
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
                            .background(if (active) RsAccent else RsPaper2)
                            .border(1.5.dp, if (active) RsAccent else RsInk25, RoundedCornerShape(20.dp))
                            .clickable { pickChapter(ch) }
                            .padding(horizontal = 13.dp, vertical = 7.dp),
                    ) {
                        Text(ch, fontSize = 13.sp, color = if (active) Color.White else RsInk)
                    }
                }
            }

            // ── Topic list header ─────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Pick topics", fontSize = 13.sp, color = RsInk60)
                Text(
                    if (allOn) "Clear all" else "Select all",
                    fontSize = 13.sp,
                    color = RsAccent,
                    modifier = Modifier.clickable { toggleAll() },
                )
            }

            // ── Topic checkboxes ──────────────────────────────────
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                topics.forEach { topic ->
                    val on = selectedTopics.contains(topic)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (on) RsAccentSoft else RsPaper)
                            .border(1.5.dp, if (on) RsAccent else RsInk25, RoundedCornerShape(12.dp))
                            .clickable { toggleTopic(topic) }
                            .padding(horizontal = 13.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(11.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(22.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (on) RsAccent else Color.Transparent)
                                .border(2.dp, if (on) RsAccent else RsInk, RoundedCornerShape(6.dp)),
                            contentAlignment = Alignment.Center,
                        ) {
                            if (on) Text("✓", fontSize = 13.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Text(topic, fontSize = 15.sp, color = RsInk, modifier = Modifier.weight(1f))
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── CTA ───────────────────────────────────────────────
            Button(
                onClick = {
                    val toRevise = selectedTopics.toList().ifEmpty { topics }
                    onRevise(subjectId, selectedChapter, toRevise)
                },
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = RsAccent),
            ) {
                Text(
                    "Flip through $count topic${if (count > 1) "s" else ""} →",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                )
            }
        }
    }
}
