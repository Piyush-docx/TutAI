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
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.ai.edge.gallery.data.UserProfile
import com.google.ai.edge.gallery.data.UserProfileStore

private val SAccent     = Color(0xFFD8693A)
private val SAccentSoft = Color(0xFFF3D9C8)
private val SInk        = Color(0xFF2B2824)
private val SInk60      = Color(0x992B2824)
private val SInk25      = Color(0x402B2824)
private val SPaper      = Color(0xFFFBFAF6)
private val SPaper2     = Color(0xFFF3F0E8)
private val SDanger     = Color(0xFFD0442A)

private val LANGS = listOf("English", "हिंदी", "Hinglish")

@Composable
fun SettingsScreen(
    profile: UserProfile,
    onBack: () -> Unit,
    onEditProfile: () -> Unit,
) {
    val context = LocalContext.current
    var currentLang by remember { mutableStateOf(profile.language) }
    var soundOn by remember { mutableStateOf(true) }
    var bigText by remember { mutableStateOf(false) }

    val saveLanguage = { lang: String ->
        currentLang = lang
        UserProfileStore.save(context, profile.copy(language = lang))
    }

    Surface(modifier = Modifier.fillMaxSize(), color = SPaper) {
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
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = SInk)
                }
                Text("Profile & Settings", fontSize = 16.sp, color = SInk)
            }

            // ── Profile card ──────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(SPaper2)
                    .border(1.5.dp, SInk25, RoundedCornerShape(14.dp))
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(SAccentSoft),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        profile.name.firstOrNull()?.uppercase() ?: "A",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = SInk,
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(profile.name, fontSize = 19.sp, color = SInk)
                    Text("Class ${profile.cls} · ${profile.language}", fontSize = 13.sp, color = SInk60)
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(SPaper)
                        .border(1.5.dp, SInk25, RoundedCornerShape(20.dp))
                        .clickable { onEditProfile() }
                        .padding(horizontal = 14.dp, vertical = 7.dp),
                ) {
                    Text("Edit", fontSize = 13.sp, color = SInk)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Language ──────────────────────────────────────────
            Text("Language", fontSize = 13.sp, color = SInk60, modifier = Modifier.padding(bottom = 8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                LANGS.forEach { lang ->
                    val selected = lang == currentLang
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(if (selected) SAccent else SPaper2)
                            .border(1.5.dp, if (selected) SAccent else SInk25, RoundedCornerShape(20.dp))
                            .clickable { saveLanguage(lang) }
                            .padding(horizontal = 14.dp, vertical = 7.dp),
                    ) {
                        Text(lang, fontSize = 13.sp, color = if (selected) Color.White else SInk)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Preferences ───────────────────────────────────────
            Text("Preferences", fontSize = 13.sp, color = SInk60, modifier = Modifier.padding(bottom = 4.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(SPaper2)
                    .border(1.5.dp, SInk25, RoundedCornerShape(14.dp)),
            ) {
                SwitchRow("Sound effects", soundOn) { soundOn = it }
                Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(SInk25))
                SwitchRow("Bigger text", bigText) { bigText = it }
                Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(SInk25))
                NavRow("Offline models", "Downloaded · 1.2 GB", danger = false)
                Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(SInk25))
                NavRow("Reset progress", "", danger = true)
            }

            Spacer(modifier = Modifier.height(14.dp))

            // ── Replay setup ──────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(SPaper2)
                    .border(1.5.dp, SInk25, RoundedCornerShape(12.dp))
                    .clickable { onEditProfile() }
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text("↻", fontSize = 16.sp, color = SInk)
                Text("Replay setup", fontSize = 14.sp, color = SInk)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "TutAI · offline learning · v0.1",
                fontSize = 11.sp,
                color = SInk60,
                modifier = Modifier.align(Alignment.CenterHorizontally),
            )
        }
    }
}

@Composable
private fun SwitchRow(label: String, on: Boolean, onToggle: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(label, fontSize = 15.sp, color = SInk)
        Switch(
            checked = on,
            onCheckedChange = onToggle,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = SAccent,
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = SInk25,
                uncheckedBorderColor = Color.Transparent,
            ),
        )
    }
}

@Composable
private fun NavRow(label: String, value: String, danger: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(horizontal = 14.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(label, fontSize = 15.sp, color = if (danger) SDanger else SInk)
        if (value.isNotEmpty()) Text(value, fontSize = 13.sp, color = SInk60)
    }
}
