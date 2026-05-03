package com.electraguide.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.electraguide.ui.theme.*
import kotlinx.coroutines.delay

// ─────────────────────────────────────────────
//  SplashScreen.kt
//
//  Shown for ~2.5 seconds on app launch.
//  Features:
//  → Gradient background (brand colors)
//  → Animated logo scaling in
//  → Fade-in app name + tagline
//  → Auto-navigates to Home screen
// ─────────────────────────────────────────────

@Composable
fun SplashScreen(onNavigateToHome: () -> Unit) {

    // ── Animation States ──────────────────────

    // Controls logo scale: starts small, grows to full size
    var logoVisible by remember { mutableStateOf(false) }
    // Controls text fade-in (runs after logo appears)
    var textVisible by remember { mutableStateOf(false) }

    // Logo scale animation: 0.5x → 1.0x
    val logoScale by animateFloatAsState(
        targetValue   = if (logoVisible) 1f else 0.4f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,  // bouncy effect
            stiffness    = Spring.StiffnessLow
        ),
        label = "logoScale"
    )

    // Logo alpha: invisible → visible
    val logoAlpha by animateFloatAsState(
        targetValue   = if (logoVisible) 1f else 0f,
        animationSpec = tween(600),
        label = "logoAlpha"
    )

    // Text alpha: fades in after logo
    val textAlpha by animateFloatAsState(
        targetValue   = if (textVisible) 1f else 0f,
        animationSpec = tween(800),
        label = "textAlpha"
    )

    // ── Side Effect: Run animation sequence ───
    LaunchedEffect(Unit) {
        delay(200)           // Brief pause before animation
        logoVisible = true   // Start logo animation
        delay(500)           // Wait for logo to appear
        textVisible = true   // Then fade in text
        delay(1800)          // Hold splash screen
        onNavigateToHome()   // Navigate to Home
    }

    // ── UI ────────────────────────────────────
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0D47A1),   // Deep blue top
                        Color(0xFF1565C0),   // Medium blue
                        Color(0xFF0097A7)    // Teal-cyan bottom
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // ── Logo (big emoji + circle background) ──
            Box(
                modifier = Modifier
                    .size(130.dp)
                    .scale(logoScale)
                    .alpha(logoAlpha)
                    .background(
                        color = Color.White.copy(alpha = 0.15f),
                        shape = androidx.compose.foundation.shape.CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text     = "🗳️",
                    fontSize = 64.sp
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // ── App Name ──────────────────────
            Column(
                modifier            = Modifier.alpha(textAlpha),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text       = "ElectraGuide",
                    fontSize   = 38.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color      = Color.White,
                    letterSpacing = (-0.5).sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text      = "Smart Election Assistant",
                    fontSize  = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color     = Color.White.copy(alpha = 0.85f),
                    letterSpacing = 1.sp
                )

                Spacer(modifier = Modifier.height(60.dp))

                // ── Loading dots ──────────────
                AnimatedLoadingDots()

                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text  = "Empowering every voter 🇮🇳",
                    style = androidx.compose.material3.MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.6f)
                )
            }
        }
    }
}

// ── Simple animated loading dots ──────────────
@Composable
fun AnimatedLoadingDots() {
    val infiniteTransition = rememberInfiniteTransition(label = "dots")

    // Each dot pulses with a phase offset
    val dot1Alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue  = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(500),
            repeatMode = RepeatMode.Reverse
        ),
        label = "d1"
    )
    val dot2Alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue  = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(500, delayMillis = 166),
            repeatMode = RepeatMode.Reverse
        ),
        label = "d2"
    )
    val dot3Alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue  = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(500, delayMillis = 333),
            repeatMode = RepeatMode.Reverse
        ),
        label = "d3"
    )

    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf(dot1Alpha, dot2Alpha, dot3Alpha).forEach { alpha ->
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .alpha(alpha)
                    .background(
                        color = Color.White,
                        shape = androidx.compose.foundation.shape.CircleShape
                    )
            )
        }
    }
}
