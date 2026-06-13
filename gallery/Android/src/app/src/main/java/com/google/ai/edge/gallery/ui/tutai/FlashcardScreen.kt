package com.google.ai.edge.gallery.ui.tutai

import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.abs

private val FCAccent     = Color(0xFFD8693A)
private val FCAccentSoft = Color(0xFFF3D9C8)
private val FCInk        = Color(0xFF2B2824)
private val FCInk60      = Color(0x992B2824)
private val FCInk25      = Color(0x402B2824)
private val FCPaper      = Color(0xFFFBFAF6)
private val FCPaper2     = Color(0xFFF3F0E8)

// ── flashcard content bank ────────────────────────────────────────────────────

private data class Flashcard(val front: String, val back: String?, val topic: String)

private val FCARD_BANK: Map<String, List<Pair<String, String?>>> = mapOf(
    "What is a fraction?" to listOf(
        "What is a fraction?"                to "A number that shows a part of a whole.",
        "What is the top number called?"     to "Numerator — how many parts you have.",
        "What is the bottom number called?"  to "Denominator — the total equal parts.",
        "What does 3/4 mean?"                to "3 out of 4 equal parts.",
    ),
    "Equivalent fractions" to listOf(
        "Equivalent fractions are…"          to "Different fractions with the same value. 1/2 = 2/4.",
        "How do you make one?"               to "Multiply the top and bottom by the same number.",
        "Is 2/4 the same as 1/2?"            to "Yes — both are one half.",
    ),
    "Comparing fractions" to listOf(
        "Same bottom — which is bigger?"     to "The one with the bigger top number.",
        "Which is bigger: 3/5 or 2/5?"       to "3/5 is bigger.",
        "Different bottoms — what first?"    to "Make the denominators equal, then compare.",
    ),
    "Adding & subtracting" to listOf(
        "1/4 + 1/4 = ?"                      to "2/4, which is the same as 1/2.",
        "Rule for the same bottom?"          to "Add the tops, keep the bottom the same.",
        "One whole = how many quarters?"     to "4/4.",
    ),
    "Times tables" to listOf(
        "What is multiplication?"            to "Repeated addition: 4 × 3 = 4 + 4 + 4.",
        "Any number × 0 = ?"                 to "Zero. Anything times zero is nothing.",
        "Any number × 1 = ?"                 to "The number itself. Multiplying by 1 doesn't change it.",
    ),
    "Nouns" to listOf(
        "What is a noun?"                    to "A word that names a person, place, thing, or idea.",
        "What is a proper noun?"             to "A specific name — always starts with a capital letter. E.g. Ganga, India.",
        "Plural of 'child'?"                 to "Children. It's irregular — doesn't follow the normal -s rule.",
    ),
    "Sources of light" to listOf(
        "Name a natural source of light."    to "The Sun — it produces its own light.",
        "Does the Moon produce light?"       to "No. It only reflects sunlight.",
        "Name a man-made light source."      to "Candle, electric bulb, torch.",
    ),
)

private fun genCards(topic: String) = listOf(
    "$topic: the big idea"  to null as String?,
    "$topic: an example"    to null as String?,
    "$topic: quick recall"  to null as String?,
)

private fun cardsFor(topic: String): List<Flashcard> =
    (FCARD_BANK[topic] ?: genCards(topic)).map { (f, b) -> Flashcard(f, b, topic) }

private fun flashcardsFor(topics: List<String>): List<Flashcard> = topics.flatMap { cardsFor(it) }

// ── screen ────────────────────────────────────────────────────────────────────

@Composable
fun FlashcardScreen(
    subjectId: String,
    chapter: String,
    topics: List<String>,
    onBack: () -> Unit,
) {
    val fullDeck = remember(topics) { flashcardsFor(topics) }

    var i       by rememberSaveable { mutableIntStateOf(0) }
    var flipped by rememberSaveable { mutableStateOf(false) }
    var done    by rememberSaveable { mutableStateOf(false) }

    fun advance() {
        flipped = false
        if (i + 1 >= fullDeck.size) done = true else i++
    }

    fun goBack() {
        flipped = false
        if (i > 0) i--
    }

    if (done) {
        DoneScreen(
            total  = fullDeck.size,
            onGoAgain = { i = 0; flipped = false; done = false },
            onBack = onBack,
        )
        return
    }

    val card = fullDeck[i]

    Surface(modifier = Modifier.fillMaxSize(), color = FCPaper) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 16.dp),
        ) {
            // ── header ─────────────────────────────────────────────
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.padding(bottom = 8.dp),
            ) {
                Text("✕", fontSize = 20.sp, color = FCInk, modifier = Modifier.clickable { onBack() })
                Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    fullDeck.forEachIndexed { k, _ ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp))
                                .background(
                                    when {
                                        k < i  -> FCAccent
                                        k == i -> FCInk60
                                        else   -> FCInk25
                                    }
                                ),
                        )
                    }
                }
                Text("${i + 1}/${fullDeck.size}", fontSize = 13.sp, color = FCInk60)
            }

            Text(
                "${card.topic} · tap to flip",
                fontSize = 13.sp,
                color = FCInk60,
                modifier = Modifier.padding(bottom = 10.dp),
            )

            // ── flip card — tap front to reveal, tap back to advance ──
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .clickable {
                        if (!flipped) flipped = true else advance()
                    },
            ) {
                FlipCard(card = card, flipped = flipped)
            }

            Spacer(Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                if (i > 0) {
                    OutlinedButton(
                        onClick = { goBack() },
                        modifier = Modifier.height(52.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = FCInk),
                    ) {
                        Text("← Prev", fontSize = 15.sp)
                    }
                }

                Button(
                    onClick = { if (!flipped) flipped = true else advance() },
                    modifier = Modifier.weight(1f).height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (flipped) FCAccent else FCPaper2,
                    ),
                ) {
                    Text(
                        if (!flipped) "Tap to reveal" else if (i + 1 >= fullDeck.size) "Finish" else "Next →",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (flipped) Color.White else FCInk60,
                    )
                }
            }
        }
    }
}

// ── flip card faces ───────────────────────────────────────────────────────────

@Composable
private fun FlipCard(card: Flashcard, flipped: Boolean) {
    val rotation by animateFloatAsState(
        targetValue = if (flipped) 180f else 0f,
        animationSpec = tween(durationMillis = 420),
        label = "flipRotation",
    )

    Box(modifier = Modifier.fillMaxSize()) {
        // Front face — visible when rotation < 90
        if (rotation <= 90f) {
            CardFace(
                modifier = Modifier.graphicsLayer { rotationY = rotation },
                background = FCPaper2,
            ) {
                Text(
                    "QUESTION",
                    fontSize = 10.sp,
                    color = FCInk25,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = 1.sp,
                )
                Spacer(Modifier.height(14.dp))
                Text(
                    card.front,
                    fontSize = 23.sp,
                    color = FCInk,
                    textAlign = TextAlign.Center,
                    lineHeight = 30.sp,
                    fontWeight = FontWeight.Medium,
                )
                Spacer(Modifier.weight(1f))
                Text("tap to reveal ↻", fontSize = 12.sp, color = FCInk25)
            }
        }

        // Back face — visible when rotation >= 90
        if (rotation >= 90f) {
            CardFace(
                modifier = Modifier.graphicsLayer { rotationY = rotation - 180f },
                background = FCAccentSoft,
            ) {
                Text(
                    "ANSWER",
                    fontSize = 10.sp,
                    color = FCInk60,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = 1.sp,
                )
                Spacer(Modifier.height(14.dp))
                if (card.back != null) {
                    Text(
                        card.back,
                        fontSize = 21.sp,
                        color = FCInk,
                        textAlign = TextAlign.Center,
                        lineHeight = 28.sp,
                    )
                } else {
                    // placeholder for topics without authored back content
                    Box(modifier = Modifier.fillMaxWidth(0.8f).height(12.dp).clip(RoundedCornerShape(6.dp)).background(FCInk25))
                    Spacer(Modifier.height(8.dp))
                    Box(modifier = Modifier.fillMaxWidth(0.6f).height(12.dp).clip(RoundedCornerShape(6.dp)).background(FCInk25))
                }
                Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun CardFace(
    modifier: Modifier = Modifier,
    background: Color,
    content: @Composable (androidx.compose.foundation.layout.ColumnScope.() -> Unit),
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(16.dp))
            .background(background)
            .border(1.5.dp, FCInk25, RoundedCornerShape(16.dp))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = content,
    )
}

// ── done screen ───────────────────────────────────────────────────────────────

@Composable
private fun DoneScreen(
    total: Int,
    onGoAgain: () -> Unit,
    onBack: () -> Unit,
) {
    Surface(modifier = Modifier.fillMaxSize(), color = FCPaper) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 16.dp),
        ) {
            Row(modifier = Modifier.padding(bottom = 8.dp)) {
                Text("✕", fontSize = 20.sp, color = FCInk, modifier = Modifier.clickable { onBack() })
            }

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Text("✓", fontSize = 48.sp, color = FCAccent)
                Spacer(Modifier.height(16.dp))
                Text("All done!", fontSize = 24.sp, fontWeight = FontWeight.SemiBold, color = FCInk)
                Spacer(Modifier.height(8.dp))
                Text("$total cards reviewed", fontSize = 14.sp, color = FCInk60)
            }

            Button(
                onClick = onGoAgain,
                modifier = Modifier.fillMaxWidth().height(54.dp).padding(bottom = 8.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = FCAccent),
            ) {
                Text("Go again", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
            }

            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = FCInk),
            ) {
                Text("Done", fontSize = 15.sp)
            }
        }
    }
}

