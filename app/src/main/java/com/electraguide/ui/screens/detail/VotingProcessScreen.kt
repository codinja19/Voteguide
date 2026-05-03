package com.electraguide.ui.screens.detail

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.electraguide.data.GuideData
import com.electraguide.ui.components.InfoCard
import com.electraguide.ui.theme.*

// ─────────────────────────────────────────────
//  VotingProcessScreen.kt
//
//  Step-by-step walkthrough of the voting day.
//  Features:
//  → Visual timeline-style step list
//  → Connected step indicators (line between circles)
//  → EVM explainer card
//  → FAQ section
// ─────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VotingProcessScreen(navController: NavController) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Voting Process 🗳️", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = Color(0xFF6A1B9A),
                    titleContentColor  = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
        ) {

            // ── Intro Banner ──────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            listOf(Color(0xFF6A1B9A), Color(0xFF8E24AA))
                        )
                    )
                    .padding(20.dp)
            ) {
                Column {
                    Text(
                        text       = "How to Vote on Election Day",
                        fontSize   = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color      = Color.White
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text  = "Follow these 8 simple steps from arriving at your booth to casting your vote.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.9f),
                        lineHeight = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Column(modifier = Modifier.padding(horizontal = 16.dp)) {

                Text(
                    text       = "Step-by-Step Process 📋",
                    style      = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(14.dp))

                // ── Connected Step Timeline ───
                GuideData.votingProcessSteps.forEachIndexed { index, step ->
                    VotingStep(
                        stepNumber  = step.stepNumber,
                        title       = step.title,
                        description = step.description,
                        emoji       = step.icon,
                        isLast      = index == GuideData.votingProcessSteps.lastIndex,
                        accentColor = when (index % 4) {
                            0    -> Color(0xFF6A1B9A)
                            1    -> ElectraBlue
                            2    -> ElectraAccent
                            else -> ElectraSuccess
                        }
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // ── EVM Info Card ─────────────
                Text(
                    text       = "About the EVM 🖥️",
                    style      = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.dp))

                Card(
                    modifier  = Modifier.fillMaxWidth(),
                    shape     = RoundedCornerShape(14.dp),
                    colors    = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        listOf(
                            Triple("🖥️", "Ballot Unit", "Shows all candidate names, party symbols and a button to press."),
                            Triple("🎛️", "Control Unit", "Operated by the Presiding Officer. Enables one vote at a time."),
                            Triple("🖨️", "VVPAT Machine", "Prints a paper slip showing your vote, visible for 7 seconds for verification."),
                        ).forEach { (emoji, title, desc) ->
                            Row(
                                modifier = Modifier.padding(vertical = 6.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Text(emoji, fontSize = 20.sp)
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text       = title,
                                        style      = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text  = desc,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                                    )
                                }
                            }
                            if (emoji != "🖨️") {
                                HorizontalDivider(
                                    modifier = Modifier.padding(start = 30.dp),
                                    color    = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // ── FAQ ───────────────────────
                Text(
                    text       = "Quick FAQs ❓",
                    style      = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.dp))

                listOf(
                    Pair("Can I vote if my name is on the list but lost my Voter ID?",
                        "Yes! You can use any other approved photo ID like Aadhaar, Passport, PAN Card, or Driving Licence."),
                    Pair("What if my name is NOT on the voters' list?",
                        "Unfortunately you cannot vote that day. Register for the next election at voters.eci.gov.in."),
                    Pair("Can I vote by proxy (send someone else)?",
                        "No. You must vote in person. Exception: Service voters and some PwD voters have special provisions."),
                    Pair("Is there a time limit for voting?",
                        "Polling is usually from 7 AM to 6 PM. If you are in the queue before closing time, you are allowed to vote."),
                ).forEach { (q, a) ->
                    FAQCard(question = q, answer = a)
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

// ── Connected Voting Step ─────────────────────
//  Each step has a circle number, then a vertical
//  line connecting it to the next step.
@Composable
private fun VotingStep(
    stepNumber  : Int,
    title       : String,
    description : String,
    emoji       : String,
    isLast      : Boolean,
    accentColor : Color
) {
    Row(
        modifier          = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        // Left: circle + connecting line
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(48.dp)
        ) {
            // Step number circle
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(accentColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text       = emoji,
                    fontSize   = 18.sp
                )
            }
            // Connecting vertical line (hidden on last step)
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(3.dp)
                        .height(56.dp)
                        .background(
                            brush = Brush.verticalGradient(
                                listOf(accentColor.copy(alpha = 0.6f), accentColor.copy(alpha = 0.1f))
                            )
                        )
                )
            }
        }

        Spacer(modifier = Modifier.width(14.dp))

        // Right: title + description
        Card(
            modifier  = Modifier
                .weight(1f)
                .padding(bottom = if (isLast) 0.dp else 12.dp),
            shape     = RoundedCornerShape(12.dp),
            colors    = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text       = "Step $stepNumber",
                        style      = MaterialTheme.typography.labelSmall,
                        color      = accentColor,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text       = title,
                    style      = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color      = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text  = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    lineHeight = 18.sp
                )
            }
        }
    }
}

// ── FAQ Expandable Card ────────────────────────
@Composable
private fun FAQCard(question: String, answer: String) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        onClick   = { expanded = !expanded },
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(12.dp),
        colors    = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier          = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text       = "❓ $question",
                    style      = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier   = Modifier.weight(1f),
                    lineHeight = 20.sp
                )
                Text(
                    text     = if (expanded) "▲" else "▼",
                    color    = MaterialTheme.colorScheme.primary,
                    fontSize = 12.sp
                )
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(10.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text  = answer,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75f),
                    lineHeight = 18.sp
                )
            }
        }
    }
}
