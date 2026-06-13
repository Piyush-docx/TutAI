package com.google.ai.edge.gallery.ui.onboarding

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Accent = Color(0xFFD8693A)
private val AccentSoft = Color(0xFFF3D9C8)
private val Ink = Color(0xFF2B2824)
private val Ink60 = Color(0x992B2824)
private val Ink25 = Color(0x402B2824)
private val Paper = Color(0xFFFBFAF6)

private val LANGUAGES = listOf("English", "हिंदी", "Hinglish")
private val CLASSES = (1..8).toList()
private const val TOTAL_STEPS = 4

@Composable
fun OnboardingScreen(onFinish: (name: String, cls: Int, language: String) -> Unit) {
    var step by remember { mutableIntStateOf(0) }
    var name by remember { mutableStateOf("") }
    var selectedClass by remember { mutableIntStateOf(4) }
    var selectedLanguage by remember { mutableStateOf("English") }

    val finish = { onFinish(name.trim().ifEmpty { "Friend" }, selectedClass, selectedLanguage) }

    Surface(modifier = Modifier.fillMaxSize(), color = Paper) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 20.dp)
        ) {
            // Top bar: back | dots | skip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (step > 0) {
                    IconButton(onClick = { step-- }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Ink)
                    }
                } else {
                    Spacer(modifier = Modifier.size(48.dp))
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    repeat(TOTAL_STEPS) { i ->
                        val w by animateDpAsState(
                            targetValue = if (i == step) 20.dp else 8.dp,
                            animationSpec = tween(200),
                            label = "dot_$i"
                        )
                        Box(
                            modifier = Modifier
                                .width(w)
                                .height(8.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (i <= step) Accent else Ink25)
                        )
                    }
                }

                if (step < TOTAL_STEPS - 1) {
                    Text(
                        "Skip",
                        color = Ink60,
                        fontSize = 13.sp,
                        modifier = Modifier.clickable { finish() }.padding(8.dp)
                    )
                } else {
                    Spacer(modifier = Modifier.size(48.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            when (step) {
                0 -> IntroStep(onNext = { step++ })
                1 -> NameStep(name = name, onNameChange = { name = it }, onNext = { step++ })
                2 -> ClassStep(selected = selectedClass, onSelect = { selectedClass = it }, onNext = { step++ })
                3 -> LanguageStep(selected = selectedLanguage, onSelect = { selectedLanguage = it }, onFinish = finish)
            }
        }
    }
}

@Composable
private fun IntroStep(onNext: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(AccentSoft),
                contentAlignment = Alignment.Center,
            ) {
                Text("◉", fontSize = 42.sp, color = Ink)
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("TutAI", fontSize = 36.sp, fontWeight = FontWeight.Bold, color = Ink)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Your pocket teacher", fontSize = 16.sp, color = Ink60)

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .border(1.dp, Ink25, RoundedCornerShape(10.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text("⤓", fontSize = 16.sp, color = Ink60)
                Text("Works fully offline · no internet needed", fontSize = 13.sp, color = Ink60)
            }
        }

        PrimaryButton(label = "Get started", onClick = onNext)
    }
}

@Composable
private fun NameStep(name: String, onNameChange: (String) -> Unit, onNext: () -> Unit) {
    val keyboard = LocalSoftwareKeyboardController.current
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
        Column {
            Text("What's your name?", fontSize = 26.sp, fontWeight = FontWeight.SemiBold, color = Ink)
            Spacer(modifier = Modifier.height(4.dp))
            Text("So TutAI can greet you", fontSize = 14.sp, color = Ink60)
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = name,
                onValueChange = onNameChange,
                placeholder = { Text("Type your name", color = Ink60) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    imeAction = ImeAction.Next,
                ),
                keyboardActions = KeyboardActions(onNext = { keyboard?.hide(); onNext() }),
            )
        }

        PrimaryButton(label = "Next", onClick = { keyboard?.hide(); onNext() })
    }
}

@Composable
private fun ClassStep(selected: Int, onSelect: (Int) -> Unit, onNext: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
        Column {
            Text("Which class?", fontSize = 26.sp, fontWeight = FontWeight.SemiBold, color = Ink)
            Spacer(modifier = Modifier.height(4.dp))
            Text("TutAI teaches at your level", fontSize = 14.sp, color = Ink60)
            Spacer(modifier = Modifier.height(20.dp))

            val rows = CLASSES.chunked(4)
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                rows.forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        row.forEach { n ->
                            val isSelected = n == selected
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(60.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (isSelected) Accent else Paper)
                                    .border(1.5.dp, if (isSelected) Accent else Ink25, RoundedCornerShape(12.dp))
                                    .clickable { onSelect(n) },
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    "$n",
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = if (isSelected) Color.White else Ink,
                                )
                            }
                        }
                    }
                }
            }
        }

        PrimaryButton(label = "Next", onClick = onNext)
    }
}

@Composable
private fun LanguageStep(selected: String, onSelect: (String) -> Unit, onFinish: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
        Column {
            Text("Pick a language", fontSize = 26.sp, fontWeight = FontWeight.SemiBold, color = Ink)
            Spacer(modifier = Modifier.height(4.dp))
            Text("You can change this any time", fontSize = 14.sp, color = Ink60)
            Spacer(modifier = Modifier.height(20.dp))

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                LANGUAGES.forEach { lang ->
                    val isSelected = lang == selected
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isSelected) AccentSoft else Paper)
                            .border(1.5.dp, if (isSelected) Accent else Ink25, RoundedCornerShape(12.dp))
                            .clickable { onSelect(lang) }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(22.dp)
                                .clip(CircleShape)
                                .background(if (isSelected) Accent else Color.Transparent)
                                .border(2.dp, if (isSelected) Accent else Ink25, CircleShape)
                        )
                        Text(lang, fontSize = 18.sp, color = Ink)
                    }
                }
            }
        }

        PrimaryButton(label = "Let's go →", onClick = onFinish)
    }
}

@Composable
private fun PrimaryButton(label: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Accent),
    ) {
        Text(label, fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = Color.White, textAlign = TextAlign.Center)
    }
}
