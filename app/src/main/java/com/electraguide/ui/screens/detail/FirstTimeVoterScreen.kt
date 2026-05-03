package com.electraguide.ui.screens.detail

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import com.electraguide.data.GuideData
import com.electraguide.navigation.Screen
import com.electraguide.ui.components.InfoCard
import com.electraguide.ui.components.StepCard
import com.electraguide.ui.theme.*

// ─────────────────────────────────────────────
//  FirstTimeVoterScreen.kt
//
//  Complete guide for someone voting for the
//  very first time. Shows:
//  → Registration steps
//  → Key tips
//  → CTA to eligibility checker
// ─────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FirstTimeVoterScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("First-Time Voter Guide 🧑‍🎓", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = MaterialTheme.colorScheme.primary,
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
                            listOf(Color(0xFF1565C0), Color(0xFF1E88E5))
                        )
                    )
                    .padding(20.dp)
            ) {
                Column {
                    Text(
                        text       = "Welcome, First-Time Voter! 🎉",
                        fontSize   = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color      = Color.White
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text  = "Voting for the first time is a big deal! Follow these steps to register and cast your first vote.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.9f),
                        lineHeight = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Column(modifier = Modifier.padding(horizontal = 16.dp)) {

                // ── Key Eligibility Info ──────
                Text(
                    text       = "Before You Start ✅",
                    style      = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.dp))

                InfoCard(
                    title = "Basic Requirements",
                    body  = "You must be:\n• An Indian Citizen\n• 18 years or older\n• Resident of the constituency\n• Not declared of unsound mind",
                    emoji = "📋",
                    accentColor = ElectraSuccess
                )

                Spacer(modifier = Modifier.height(24.dp))

                // ── Step-by-Step Registration ─
                Text(
                    text       = "Step-by-Step Registration 📝",
                    style      = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.dp))

                GuideData.firstTimeVoterSteps.forEachIndexed { index, step ->
                    StepCard(
                        stepNumber  = step.stepNumber,
                        title       = step.title,
                        description = step.description,
                        emoji       = step.icon,
                        accentColor = when (index % 3) {
                            0    -> MaterialTheme.colorScheme.primary
                            1    -> ElectraAccent
                            else -> ElectraSuccess
                        }
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }

                Spacer(modifier = Modifier.height(8.dp))

                // ── Pro Tips ──────────────────
                Text(
                    text       = "Pro Tips 💡",
                    style      = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.dp))

                listOf(
                    Triple("Apply Early", "Register at least 30 days before the election cutoff date.", "⏰"),
                    Triple("Double-Check Name", "Verify your name spelling on the voters' list carefully.", "🔍"),
                    Triple("Save Your Reference No.", "Keep the application reference number to track status.", "🔐"),
                ).forEach { (title, body, emoji) ->
                    InfoCard(
                        title = title,
                        body  = body,
                        emoji = emoji,
                        accentColor = ElectraWarning
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Spacer(modifier = Modifier.height(16.dp))

                // ── CTA: Check Eligibility ────
                Card(
                    onClick   = { navController.navigate(Screen.Eligibility.route) },
                    modifier  = Modifier.fillMaxWidth(),
                    shape     = RoundedCornerShape(14.dp),
                    colors    = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Row(
                        modifier          = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("✅", fontSize = 28.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text       = "Check Your Eligibility",
                                style      = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text  = "Use our quick eligibility checker tool →",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
