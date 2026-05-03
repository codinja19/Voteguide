package com.electraguide.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.electraguide.navigation.Screen
import com.electraguide.ui.theme.*

// ─────────────────────────────────────────────
//  GuideScreen.kt
//
//  The "Guide" bottom tab screen.
//  A hub with 5 big clickable topic cards.
//  Each navigates to a detailed sub-screen.
// ─────────────────────────────────────────────

@Composable
fun GuideScreen(navController: NavController) {

    // Each guide section definition
    data class GuideCard(
        val title      : String,
        val subtitle   : String,
        val emoji      : String,
        val route      : String,
        val gradientA  : Color,
        val gradientB  : Color,
    )

    val guides = listOf(
        GuideCard(
            title    = "I'm a First-Time Voter",
            subtitle = "Complete guide for new voters",
            emoji    = "🧑‍🎓",
            route    = Screen.FirstTimeVoter.route,
            gradientA = Color(0xFF1565C0),
            gradientB = Color(0xFF1E88E5),
        ),
        GuideCard(
            title    = "Check Eligibility",
            subtitle = "Am I eligible to vote?",
            emoji    = "✅",
            route    = Screen.Eligibility.route,
            gradientA = Color(0xFF2E7D32),
            gradientB = Color(0xFF43A047),
        ),
        GuideCard(
            title    = "Voting Process",
            subtitle = "Step-by-step voting walkthrough",
            emoji    = "🗳️",
            route    = Screen.VotingProcess.route,
            gradientA = Color(0xFF6A1B9A),
            gradientB = Color(0xFF8E24AA),
        ),
        GuideCard(
            title    = "Required Documents",
            subtitle = "What to carry on Election Day",
            emoji    = "📄",
            route    = Screen.Documents.route,
            gradientA = Color(0xFFE65100),
            gradientB = Color(0xFFF57C00),
        ),
        GuideCard(
            title    = "Election Timeline",
            subtitle = "Phases from announcement to results",
            emoji    = "📅",
            route    = Screen.Timeline.route,
            gradientA = Color(0xFF00695C),
            gradientB = Color(0xFF00897B),
        ),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {

        // ── Header ────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.horizontalGradient(
                        listOf(MaterialTheme.colorScheme.primary, ElectraAccent)
                    )
                )
                .padding(horizontal = 20.dp, vertical = 24.dp)
        ) {
            Column {
                Text(
                    text       = "Election Guide 📚",
                    style      = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color      = Color.White
                )
                Text(
                    text  = "Choose a topic to learn more",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ── Guide Cards ───────────────────────
        Column(
            modifier              = Modifier.padding(horizontal = 16.dp),
            verticalArrangement   = Arrangement.spacedBy(14.dp)
        ) {
            guides.forEach { guide ->
                GuideTopic(
                    title     = guide.title,
                    subtitle  = guide.subtitle,
                    emoji     = guide.emoji,
                    gradientA = guide.gradientA,
                    gradientB = guide.gradientB,
                    onClick   = { navController.navigate(guide.route) }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ── Ask AI Banner ─────────────────────
        Card(
            onClick   = { navController.navigate(Screen.Chat.route) },
            modifier  = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth(),
            shape     = RoundedCornerShape(16.dp),
            colors    = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Row(
                modifier          = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "🤖", fontSize = 36.sp)
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text       = "Can't find your answer?",
                        style      = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text  = "Ask our AI chatbot anything about elections!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(80.dp))  // Bottom nav padding
    }
}

// ── Single Guide Topic Card ────────────────────
@Composable
private fun GuideTopic(
    title    : String,
    subtitle : String,
    emoji    : String,
    gradientA: Color,
    gradientB: Color,
    onClick  : () -> Unit,
) {
    Card(
        onClick   = onClick,
        modifier  = Modifier
            .fillMaxWidth()
            .height(90.dp),
        shape     = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(5.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.horizontalGradient(listOf(gradientA, gradientB))
                )
                .padding(horizontal = 20.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                modifier          = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Big emoji icon
                    Text(
                        text     = emoji,
                        fontSize = 38.sp
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    // Title + subtitle
                    Column {
                        Text(
                            text       = title,
                            style      = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color      = Color.White
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text  = subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                }
                // Right arrow
                Text(text = "›", fontSize = 32.sp, color = Color.White.copy(alpha = 0.7f))
            }
        }
    }
}
