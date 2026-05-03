package com.electraguide.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.electraguide.navigation.Screen
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.*

// ─────────────────────────────────────────────
//  HomeScreen.kt  — PRODUCTION REVAMP
//
//  Visual design:
//  • Deep navy header with animated glowing orbs
//    and a subtle dot-grid overlay
//  • Pulse ring on the "Start Guide" CTA button
//  • Ghost/outlined secondary CTA
//  • Stat cards with shimmer accent bars + dot badge
//  • Quick-action cards with press-scale spring,
//    diagonal highlight stripe, and frosted emoji box
//  • Auto-scrolling tips carousel with pill dot indicators
//  • AI Chat CTA with rotating gradient border animation
//
//  Animation inventory:
//  → Staggered section entrance (fade + slide up) on load
//  → infiniteTransition for all looping effects
//  → spring() for press interactions (feel snappy)
//  → tween() for opacity/color transitions
// ─────────────────────────────────────────────

// ── Screen-local color constants ──────────────
private val DeepNavy     = Color(0xFF080F1F)
private val NavyMid      = Color(0xFF0B1A36)
private val ElectricBlue = Color(0xFF2563EB)
private val BrightCyan   = Color(0xFF22D3EE)
private val GoldAccent   = Color(0xFFFBBF24)

// ── Data models ───────────────────────────────
private data class ActionItem(
    val title    : String,
    val subtitle : String,
    val emoji    : String,
    val route    : String,
    val gradStart: Color,
    val gradEnd  : Color,
)

private data class TipItem(
    val title: String,
    val body : String,
    val emoji: String,
    val color: Color,
)

// ─────────────────────────────────────────────
//  ROOT SCREEN COMPOSABLE
// ─────────────────────────────────────────────
@Composable
fun HomeScreen(
    navController: NavController,
    isDarkTheme  : Boolean,
    onToggleDark : () -> Unit
) {
    // Staggered entrance: each section appears 80ms after the last
    var s0 by remember { mutableStateOf(false) }
    var s1 by remember { mutableStateOf(false) }
    var s2 by remember { mutableStateOf(false) }
    var s3 by remember { mutableStateOf(false) }
    var s4 by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        s0 = true; delay(90)
        s1 = true; delay(90)
        s2 = true; delay(90)
        s3 = true; delay(90)
        s4 = true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        // 1 ─ Hero header (full-bleed navy panel)
        EnterSection(s0, 0) { HeroHeader(isDarkTheme, onToggleDark, navController) }

        Spacer(Modifier.height(22.dp))

        // 2 ─ Statistics 2×2 grid
        EnterSection(s1, 0) {
            Column(Modifier.padding(horizontal = 16.dp)) {
                SectionHeading("India's Democracy", "📊")
                Spacer(Modifier.height(14.dp))
                StatsGrid()
            }
        }

        Spacer(Modifier.height(24.dp))

        // 3 ─ Quick actions grid
        EnterSection(s2, 0) {
            Column(Modifier.padding(horizontal = 16.dp)) {
                SectionHeading("Quick Actions", "⚡")
                Spacer(Modifier.height(14.dp))
                ActionsGrid(navController)
            }
        }

        Spacer(Modifier.height(24.dp))

        // 4 ─ Tips carousel
        EnterSection(s3, 0) { TipsCarousel() }

        Spacer(Modifier.height(24.dp))

        // 5 ─ AI chat CTA
        EnterSection(s4, 0) {
            AIChatBanner(
                modifier = Modifier.padding(horizontal = 16.dp),
                onClick  = { navController.navigate(Screen.Chat.route) }
            )
        }

        Spacer(Modifier.height(86.dp))   // bottom nav clearance
    }
}

// ── Slide-up + fade entrance wrapper ──────────
@Composable
private fun EnterSection(visible: Boolean, delay: Int, content: @Composable () -> Unit) {
    AnimatedVisibility(
        visible = visible,
        enter   = fadeIn(tween(480, delay)) +
                  slideInVertically(tween(480, delay, EaseOutExpo)) { (it * 0.28f).toInt() }
    ) { content() }
}

// ─────────────────────────────────────────────
//  HERO HEADER
// ─────────────────────────────────────────────
@Composable
private fun HeroHeader(
    isDarkTheme  : Boolean,
    onToggleDark : () -> Unit,
    navController: NavController
) {
    val inf = rememberInfiniteTransition(label = "hero")

    // Floating orbs
    val orb1Y by inf.animateFloat(0f, 18f,
        infiniteRepeatable(tween(3400, easing = EaseInOutSine), RepeatMode.Reverse), "o1y")
    val orb2Y by inf.animateFloat(18f, 0f,
        infiniteRepeatable(tween(2700, easing = EaseInOutSine), RepeatMode.Reverse), "o2y")
    val orb1A by inf.animateFloat(0.30f, 0.60f,
        infiniteRepeatable(tween(3000), RepeatMode.Reverse), "o1a")

    // CTA pulse ring
    val pulseS by inf.animateFloat(1f, 1.20f,
        infiniteRepeatable(tween(1500, easing = EaseOutExpo), RepeatMode.Reverse), "ps")
    val pulseA by inf.animateFloat(0.55f, 0f,
        infiniteRepeatable(tween(1500), RepeatMode.Reverse), "pa")

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.linearGradient(
                    listOf(DeepNavy, NavyMid, Color(0xFF0D244F)),
                    Offset.Zero,
                    Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                )
            )
            .drawBehind {
                // Glow orb – top right
                drawCircle(
                    Brush.radialGradient(
                        listOf(ElectricBlue.copy(alpha = orb1A), Color.Transparent),
                        center = Offset(size.width * 0.88f, size.height * 0.14f + orb1Y * 2),
                        radius = size.width * 0.46f
                    ),
                    radius = size.width * 0.46f,
                    center = Offset(size.width * 0.88f, size.height * 0.14f + orb1Y * 2)
                )
                // Glow orb – bottom left
                drawCircle(
                    Brush.radialGradient(
                        listOf(BrightCyan.copy(alpha = 0.20f), Color.Transparent),
                        center = Offset(size.width * 0.08f, size.height * 0.88f + orb2Y),
                        radius = size.width * 0.30f
                    ),
                    radius = size.width * 0.30f,
                    center = Offset(size.width * 0.08f, size.height * 0.88f + orb2Y)
                )
                // Dot grid overlay
                val sp = 30.dp.toPx(); val r = 1.1.dp.toPx()
                var cx = sp
                while (cx < size.width) {
                    var cy = sp
                    while (cy < size.height) {
                        drawCircle(Color.White.copy(alpha = 0.045f), r, Offset(cx, cy)); cy += sp }
                    cx += sp }
            }
    ) {
        Column(Modifier.padding(horizontal = 20.dp, vertical = 22.dp)) {

            // ── Top bar ───────────────────────
            Row(
                Modifier.fillMaxWidth(),
                Arrangement.SpaceBetween, Alignment.CenterVertically
            ) {
                // Brand pill
                Row(
                    Modifier
                        .background(Color.White.copy(alpha = 0.09f), RoundedCornerShape(20.dp))
                        .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(20.dp))
                        .padding(horizontal = 13.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("🗳️", fontSize = 14.sp)
                    Spacer(Modifier.width(6.dp))
                    Text(
                        "ElectraGuide",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.White, fontWeight = FontWeight.Bold,
                        letterSpacing = 0.4.sp
                    )
                }
                // Theme toggle
                Box(
                    Modifier
                        .size(38.dp)
                        .background(Color.White.copy(alpha = 0.10f), CircleShape)
                        .border(1.dp, Color.White.copy(alpha = 0.13f), CircleShape)
                        .clickable { onToggleDark() },
                    Alignment.Center
                ) {
                    Icon(
                        if (isDarkTheme) Icons.Filled.WbSunny else Icons.Filled.NightlightRound,
                        null, Modifier.size(17.dp), Color.White.copy(alpha = 0.85f)
                    )
                }
            }

            Spacer(Modifier.height(30.dp))

            // ── Headline ──────────────────────
            Text(
                "Good day, Voter 🇮🇳",
                style = MaterialTheme.typography.bodySmall,
                color = BrightCyan.copy(alpha = 0.85f),
                letterSpacing = 0.6.sp, fontWeight = FontWeight.Medium
            )
            Spacer(Modifier.height(6.dp))
            Text(
                "Know Your\nElection Rights.",
                style      = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold,
                color      = Color.White,
                lineHeight = 42.sp,
                letterSpacing = (-0.8).sp
            )
            Spacer(Modifier.height(10.dp))
            Text(
                "Everything you need to vote confidently — in one app.",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.58f),
                lineHeight = 18.sp
            )

            Spacer(Modifier.height(28.dp))

            // ── CTA buttons ───────────────────
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically) {

                // Primary with pulse ring
                Box(contentAlignment = Alignment.Center) {
                    Box(
                        Modifier
                            .matchParentSize()
                            .scale(pulseS)
                            .clip(RoundedCornerShape(14.dp))
                            .background(ElectricBlue.copy(alpha = pulseA))
                    )
                    Button(
                        onClick = { navController.navigate(Screen.Guide.route) },
                        shape   = RoundedCornerShape(14.dp),
                        colors  = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
                        contentPadding = PaddingValues(horizontal = 22.dp, vertical = 14.dp),
                        elevation = ButtonDefaults.buttonElevation(10.dp)
                    ) {
                        Text("Start Guide", style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.ExtraBold, color = Color.White)
                        Spacer(Modifier.width(7.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, null, Modifier.size(15.dp), Color.White)
                    }
                }

                // Ghost secondary
                OutlinedButton(
                    onClick = { navController.navigate(Screen.Chat.route) },
                    shape   = RoundedCornerShape(14.dp),
                    border  = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.28f)),
                    colors  = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.White.copy(alpha = 0.07f)),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp)
                ) {
                    Text("🤖", fontSize = 14.sp)
                    Spacer(Modifier.width(6.dp))
                    Text("Ask AI", style = MaterialTheme.typography.labelLarge,
                        color = Color.White.copy(alpha = 0.88f))
                }
            }

            Spacer(Modifier.height(28.dp))

            // ── Stats ticker ──────────────────
            HorizontalDivider(color = Color.White.copy(alpha = 0.08f))
            Spacer(Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth(), Arrangement.SpaceAround) {
                listOf("🗳️" to "96 Cr+ Voters", "📍" to "10.5L Booths", "🏛️" to "543 Seats")
                    .forEach { (emoji, label) ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(emoji, fontSize = 12.sp)
                            Spacer(Modifier.width(4.dp))
                            Text(label, style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.55f), fontWeight = FontWeight.Medium)
                        }
                    }
            }
        }
    }
}

// ─────────────────────────────────────────────
//  STATS GRID  2×2
// ─────────────────────────────────────────────
@Composable
private fun StatsGrid() {
    val stats = listOf(
        Triple("96 Cr+", "Registered Voters", Color(0xFF2563EB)),
        Triple("10.5 L+","Polling Stations",  Color(0xFF0891B2)),
        Triple("543",    "Lok Sabha Seats",   Color(0xFF7C3AED)),
        Triple("18+",    "Min Voting Age",    Color(0xFF059669)),
    )
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        stats.chunked(2).forEach { row ->
            Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(12.dp)) {
                row.forEach { (v, l, c) ->
                    StatCard(value = v, label = l, accent = c, modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun StatCard(value: String, label: String, accent: Color, modifier: Modifier) {
    val inf = rememberInfiniteTransition(label = "shimmer")
    val shimX by inf.animateFloat(-160f, 360f,
        infiniteRepeatable(tween(2200, 500), RepeatMode.Restart), "shx")

    Card(
        modifier  = modifier.height(96.dp),
        shape     = RoundedCornerShape(16.dp),
        colors    = CardDefaults.cardColors(MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Box(Modifier.fillMaxSize()) {
            // Radial corner glow
            Box(
                Modifier.fillMaxSize().background(
                    Brush.radialGradient(
                        listOf(accent.copy(alpha = 0.09f), Color.Transparent),
                        Offset(Float.POSITIVE_INFINITY, 0f), 220f
                    )
                )
            )
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(start = 16.dp, top = 14.dp, end = 12.dp, bottom = 12.dp)
            ) {
                // Shimmer bar
                Box(
                    Modifier.width(28.dp).height(3.dp).clip(CircleShape).drawBehind {
                        drawRect(accent.copy(alpha = 0.25f))
                        drawRect(
                            Brush.linearGradient(
                                listOf(Color.Transparent, accent, Color.Transparent),
                                Offset(shimX, 0f), Offset(shimX + 70f, 0f)
                            )
                        )
                    }
                )
                Spacer(Modifier.height(9.dp))
                Text(value, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface, letterSpacing = (-0.5).sp)
                Spacer(Modifier.height(2.dp))
                Text(label, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.48f),
                    maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            // Accent dot
            Box(
                Modifier.align(Alignment.TopEnd).padding(11.dp)
                    .size(8.dp).background(accent, CircleShape)
            )
        }
    }
}

// ─────────────────────────────────────────────
//  QUICK ACTIONS GRID  2-column
// ─────────────────────────────────────────────
@Composable
private fun ActionsGrid(navController: NavController) {
    val actions = listOf(
        ActionItem("First-Time Voter","Complete registration guide",  "🧑‍🎓", Screen.FirstTimeVoter.route, Color(0xFF1D4ED8), Color(0xFF2563EB)),
        ActionItem("Check Eligibility","Am I eligible to vote?",     "✅",   Screen.Eligibility.route,    Color(0xFF065F46), Color(0xFF059669)),
        ActionItem("Voting Process",  "Step-by-step polling day",    "🗳️",   Screen.VotingProcess.route,  Color(0xFF5B21B6), Color(0xFF7C3AED)),
        ActionItem("Documents Needed","What to carry with you",      "📄",   Screen.Documents.route,      Color(0xFF9A3412), Color(0xFFDC2626)),
        ActionItem("Election Timeline","All 8 phases explained",     "📅",   Screen.Timeline.route,       Color(0xFF134E4A), Color(0xFF0D9488)),
        ActionItem("Ask ElectraBot",  "Chat with our AI assistant",  "🤖",   Screen.Chat.route,           Color(0xFF1E3A5F), Color(0xFF2563EB)),
    )
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        actions.chunked(2).forEach { row ->
            Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(12.dp)) {
                row.forEach { a ->
                    ActionCard(a, { navController.navigate(a.route) }, Modifier.weight(1f))
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun ActionCard(action: ActionItem, onClick: () -> Unit, modifier: Modifier) {
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val scale by animateFloatAsState(
        if (pressed) 0.94f else 1f,
        spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMediumLow), label = "scale"
    )
    val elevation by animateDpAsState(if (pressed) 1.dp else 6.dp, tween(150), "elev")

    Card(
        onClick           = onClick,
        modifier          = modifier.height(118.dp).scale(scale),
        shape             = RoundedCornerShape(18.dp),
        elevation         = CardDefaults.cardElevation(elevation),
        interactionSource = src
    ) {
        Box(
            Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        listOf(action.gradStart, action.gradEnd),
                        Offset.Zero, Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                    )
                )
                .drawBehind {
                    // Diagonal shine stripe
                    drawRect(
                        Brush.linearGradient(
                            listOf(Color.White.copy(alpha = 0.09f), Color.Transparent),
                            Offset.Zero, Offset(size.width * 0.55f, size.height * 0.55f)
                        )
                    )
                }
        ) {
            Column(
                Modifier.fillMaxSize().padding(14.dp),
                Arrangement.SpaceBetween
            ) {
                // Frosted emoji box
                Box(
                    Modifier
                        .size(38.dp)
                        .background(Color.White.copy(alpha = 0.15f), RoundedCornerShape(10.dp))
                        .border(1.dp, Color.White.copy(alpha = 0.18f), RoundedCornerShape(10.dp)),
                    Alignment.Center
                ) { Text(action.emoji, fontSize = 18.sp) }

                // Text row
                Column {
                    Text(
                        action.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White, maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(2.dp))
                    Row(
                        Modifier.fillMaxWidth(),
                        Arrangement.SpaceBetween, Alignment.Bottom
                    ) {
                        Text(
                            action.subtitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White.copy(alpha = 0.68f),
                            maxLines = 1, overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowForward, null,
                            Modifier.size(13.dp), Color.White.copy(alpha = 0.65f)
                        )
                    }
                }
            }
        }
    }
}

// ─────────────────────────────────────────────
//  TIPS AUTO-SCROLL CAROUSEL
// ─────────────────────────────────────────────
@Composable
private fun TipsCarousel() {
    val tips = listOf(
        TipItem("Indelible Ink",       "Ink applied on election day lasts 2+ weeks and is tamper-proof.", "🖊️", Color(0xFF0369A1)),
        TipItem("NOTA — Since 2013",   "Supreme Court introduced 'None of the Above' on EVMs.", "✅", Color(0xFF065F46)),
        TipItem("World's Largest Vote","India's 96+ crore voters make it the biggest democracy.", "🌍", Color(0xFF5B21B6)),
        TipItem("Silent Period",       "All campaigning stops 48 hours before polling begins.", "🤫", Color(0xFFB45309)),
        TipItem("Download e-EPIC",     "Get your digital Voter ID free at voterportal.eci.gov.in.", "📱", Color(0xFF134E4A)),
    )

    val listState      = rememberLazyListState()
    var current        by remember { mutableIntStateOf(0) }
    val scope          = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        while (true) {
            delay(3200)
            current = (current + 1) % tips.size
            scope.launch { listState.animateScrollToItem(current) }
        }
    }

    Column {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            Arrangement.SpaceBetween, Alignment.CenterVertically
        ) {
            SectionHeading("Did You Know?", "💡")

            // Pill indicators
            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                tips.forEachIndexed { i, _ ->
                    val w by animateDpAsState(if (i == current) 20.dp else 6.dp,
                        spring(Spring.DampingRatioMediumBouncy), "dw")
                    val a by animateFloatAsState(if (i == current) 1f else 0.28f, tween(280), label = "da")
                    Box(
                        Modifier.width(w).height(6.dp).clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = a))
                            .clickable {
                                current = i
                                scope.launch { listState.animateScrollToItem(i) }
                            }
                    )
                }
            }
        }

        Spacer(Modifier.height(14.dp))

        LazyRow(
            state             = listState,
            contentPadding    = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(tips) { tip -> TipCard(tip) }
        }
    }
}

@Composable
private fun TipCard(tip: TipItem) {
    Card(
        modifier  = Modifier.width(236.dp).height(128.dp),
        shape     = RoundedCornerShape(16.dp),
        colors    = CardDefaults.cardColors(MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Box(Modifier.fillMaxSize()) {
            // Faded watermark emoji
            Text(
                tip.emoji, fontSize = 60.sp,
                modifier = Modifier.align(Alignment.BottomEnd).padding(6.dp).alpha(0.07f)
            )
            // Left accent bar with gradient
            Box(
                Modifier.width(4.dp).fillMaxHeight()
                    .background(
                        Brush.verticalGradient(listOf(tip.color, tip.color.copy(alpha = 0.25f)))
                    )
            )
            Column(
                Modifier.fillMaxSize().padding(start = 14.dp, top = 13.dp, end = 13.dp, bottom = 13.dp)
            ) {
                // Chip label
                Box(
                    Modifier
                        .background(tip.color.copy(alpha = 0.12f), RoundedCornerShape(6.dp))
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        "${tip.emoji}  Fact",
                        style = MaterialTheme.typography.labelSmall,
                        color = tip.color, fontWeight = FontWeight.Bold
                    )
                }
                Spacer(Modifier.height(7.dp))
                Text(
                    tip.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1, overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    tip.body,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.58f),
                    maxLines = 2, overflow = TextOverflow.Ellipsis,
                    lineHeight = 17.sp
                )
            }
        }
    }
}

// ─────────────────────────────────────────────
//  AI CHAT CTA — rotating gradient border
// ─────────────────────────────────────────────
@Composable
private fun AIChatBanner(modifier: Modifier, onClick: () -> Unit) {
    val inf = rememberInfiniteTransition(label = "border")
    val angle by inf.animateFloat(0f, 360f,
        infiniteRepeatable(tween(2800, easing = LinearEasing)), "angle")

    Card(
        onClick   = onClick,
        modifier  = modifier.fillMaxWidth().drawBehind {
            val a  = angle * (PI / 180.0).toFloat()
            val cx = size.width / 2f; val cy = size.height / 2f
            val r  = sqrt(cx * cx + cy * cy)
            drawRoundRect(
                brush = Brush.linearGradient(
                    listOf(
                        ElectricBlue.copy(alpha = 0f),
                        BrightCyan.copy(alpha = 0.8f),
                        ElectricBlue,
                        GoldAccent.copy(alpha = 0.5f),
                        ElectricBlue.copy(alpha = 0f)
                    ),
                    Offset(cx - cos(a) * r, cy - sin(a) * r),
                    Offset(cx + cos(a) * r, cy + sin(a) * r)
                ),
                size         = size,
                cornerRadius = CornerRadius(16.dp.toPx()),
                style        = Stroke(2.dp.toPx())
            )
        },
        shape     = RoundedCornerShape(16.dp),
        colors    = CardDefaults.cardColors(MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            Modifier.fillMaxWidth().padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Bot avatar
            Box(
                Modifier
                    .size(48.dp)
                    .background(
                        Brush.radialGradient(
                            listOf(ElectricBlue.copy(alpha = 0.20f), Color.Transparent)
                        ), CircleShape
                    )
                    .border(1.5.dp, ElectricBlue.copy(alpha = 0.35f), CircleShape),
                Alignment.Center
            ) { Text("🤖", fontSize = 21.sp) }

            Spacer(Modifier.width(14.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    "Ask ElectraBot anything",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    "\"How do I register?\" · \"What is NOTA?\"",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.48f)
                )
            }

            Spacer(Modifier.width(8.dp))

            // Arrow pill
            Box(
                Modifier
                    .size(34.dp)
                    .background(ElectricBlue.copy(alpha = 0.13f), CircleShape)
                    .border(1.dp, ElectricBlue.copy(alpha = 0.25f), CircleShape),
                Alignment.Center
            ) {
                Icon(Icons.Filled.ChevronRight, null, Modifier.size(19.dp), ElectricBlue)
            }
        }
    }
}

// ─────────────────────────────────────────────
//  SHARED HELPERS
// ─────────────────────────────────────────────
@Composable
private fun SectionHeading(title: String, emoji: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        // Blue-to-cyan left accent pill
        Box(
            Modifier
                .width(3.dp).height(18.dp)
                .background(
                    Brush.verticalGradient(listOf(ElectricBlue, BrightCyan)),
                    RoundedCornerShape(2.dp)
                )
        )
        Spacer(Modifier.width(9.dp))
        Text(
            title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.width(6.dp))
        Text(emoji, fontSize = 15.sp)
    }
}

// ── Custom easing curves ──────────────────────
private val EaseInOutSine = CubicBezierEasing(0.37f, 0f, 0.63f, 1f)
private val EaseOutExpo   = CubicBezierEasing(0.16f, 1f, 0.30f, 1f)
