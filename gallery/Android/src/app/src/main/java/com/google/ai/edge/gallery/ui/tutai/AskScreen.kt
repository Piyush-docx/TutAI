package com.google.ai.edge.gallery.ui.tutai

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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

private val QAccent  = Color(0xFFD8693A)
private val QInk     = Color(0xFF2B2824)
private val QInk60   = Color(0x992B2824)
private val QInk25   = Color(0x402B2824)
private val QPaper   = Color(0xFFFBFAF6)
private val QPaper2  = Color(0xFFF3F0E8)

@Composable
fun AskScreen(
    onBack: () -> Unit,
    onAsk: (question: String) -> Unit,
) {
    var text by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize(), color = QPaper) {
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
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = QInk)
                }
                Text("Ask TutAI", fontSize = 16.sp, color = QInk)
            }

            Text(
                "What do you want to know?",
                fontSize = 23.sp,
                fontWeight = FontWeight.SemiBold,
                color = QInk,
                lineHeight = 28.sp,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                "Ask a question or type a problem — TutAI explains it and shows the steps.",
                fontSize = 14.sp,
                color = QInk60,
                lineHeight = 20.sp,
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ── Text input ────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(QPaper2)
                    .border(1.5.dp, QInk25, RoundedCornerShape(14.dp))
                    .padding(4.dp),
            ) {
                TextField(
                    value = text,
                    onValueChange = { text = it },
                    placeholder = {
                        Text(
                            "e.g. Why does ice float on water?\nor   Solve: 3/4 + 1/4 = ?",
                            fontSize = 15.sp,
                            color = QInk60,
                            lineHeight = 22.sp,
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedTextColor = QInk,
                        unfocusedTextColor = QInk,
                        cursorColor = QAccent,
                    ),
                    textStyle = androidx.compose.ui.text.TextStyle(fontSize = 15.sp, lineHeight = 22.sp),
                    maxLines = 6,
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ── No memory notice ──────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(QPaper2)
                    .padding(horizontal = 11.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(7.dp),
            ) {
                Text("↻", fontSize = 13.sp, color = QInk60)
                Text(
                    "Each answer is fresh — no chat memory between questions",
                    fontSize = 11.sp,
                    color = QInk60,
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ── Ask button ────────────────────────────────────────
            Button(
                onClick = { onAsk(text.trim().ifEmpty { "Ask me anything…" }) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = QAccent),
                enabled = text.isNotBlank(),
            ) {
                Text("Ask TutAI", fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
            }
        }
    }
}
