package com.electraguide.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.electraguide.ui.theme.*

// ─────────────────────────────────────────────
//  ProfileScreen.kt
//
//  The "Profile" bottom tab.
//  Features:
//  → Quick eligibility checker form
//  → Result card (eligible / not eligible)
//  → App info section
//  → Dark mode toggle
// ─────────────────────────────────────────────

@Composable
fun ProfileScreen(
    isDarkTheme: Boolean,
    onToggleDark: () -> Unit
) {
    // Form state variables
    var ageInput       by remember { mutableStateOf("") }
    var isCitizen      by remember { mutableStateOf<Boolean?>(null) }
    var isRegistered   by remember { mutableStateOf<Boolean?>(null) }
    var showResult     by remember { mutableStateOf(false) }

    // Derived eligibility result
    val age = ageInput.toIntOrNull() ?: 0
    val isEligible = age >= 18 && isCitizen == true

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
                .padding(20.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("👤", fontSize = 28.sp)
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text(
                            text       = "My Profile",
                            style      = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color      = Color.White
                        )
                        Text(
                            text  = "Check your voter eligibility",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Column(modifier = Modifier.padding(horizontal = 16.dp)) {

            // ── Eligibility Checker Form ──────
            Card(
                modifier  = Modifier.fillMaxWidth(),
                shape     = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(3.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text       = "✅ Eligibility Checker",
                        style      = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text  = "Answer these questions to check eligibility",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Question 1: Age
                    Text(
                        text       = "1. What is your age?",
                        style      = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value         = ageInput,
                        onValueChange = {
                            if (it.length <= 3) {
                                ageInput = it.filter { c -> c.isDigit() }
                            }
                            showResult = false
                        },
                        label         = { Text("Your Age") },
                        placeholder   = { Text("e.g. 20") },
                        modifier      = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine    = true,
                        leadingIcon   = {
                            Text("🎂", Modifier.padding(start = 12.dp))
                        }
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Question 2: Citizenship
                    Text(
                        text       = "2. Are you an Indian Citizen?",
                        style      = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        ChoiceButton(
                            label     = "🇮🇳 Yes",
                            isSelected = isCitizen == true,
                            onClick   = { isCitizen = true; showResult = false },
                            modifier  = Modifier.weight(1f)
                        )
                        ChoiceButton(
                            label     = "❌ No",
                            isSelected = isCitizen == false,
                            isNegative = true,
                            onClick   = { isCitizen = false; showResult = false },
                            modifier  = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Question 3: Registered?
                    Text(
                        text       = "3. Are you registered as a voter?",
                        style      = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        ChoiceButton(
                            label     = "✅ Yes",
                            isSelected = isRegistered == true,
                            onClick   = { isRegistered = true; showResult = false },
                            modifier  = Modifier.weight(1f)
                        )
                        ChoiceButton(
                            label     = "📝 No",
                            isSelected = isRegistered == false,
                            onClick   = { isRegistered = false; showResult = false },
                            modifier  = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Check button
                    Button(
                        onClick  = { showResult = true },
                        enabled  = ageInput.isNotEmpty() && isCitizen != null && isRegistered != null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape    = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text       = "Check My Eligibility →",
                            style      = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // ── Eligibility Result Card ───────
            if (showResult) {
                Spacer(modifier = Modifier.height(16.dp))
                EligibilityResultCard(
                    isEligible     = isEligible,
                    age            = age,
                    isCitizen      = isCitizen ?: false,
                    isRegistered   = isRegistered ?: false,
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ── Preferences Card ──────────────
            Card(
                modifier  = Modifier.fillMaxWidth(),
                shape     = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text       = "Preferences",
                        style      = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    // Dark mode toggle row
                    Row(
                        modifier          = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (isDarkTheme) "🌙" else "☀️",
                                fontSize = 20.sp
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text       = "Dark Mode",
                                    style      = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text  = if (isDarkTheme) "Currently enabled" else "Currently disabled",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                                )
                            }
                        }
                        Switch(
                            checked        = isDarkTheme,
                            onCheckedChange = { onToggleDark() }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── App Info Card ─────────────────
            Card(
                modifier  = Modifier.fillMaxWidth(),
                shape     = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text       = "About ElectraGuide",
                        style      = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    listOf(
                        Triple("🏛️", "Version", "1.0.0"),
                        Triple("🤖", "AI Model", "ElectraBot Mock v1"),
                        Triple("📊", "Data Source", "Election Commission of India"),
                        Triple("🏆", "Built for", "OpenEnv Hackathon 2025"),
                    ).forEach { (emoji, label, value) ->
                        Row(
                            modifier          = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(emoji)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text  = label,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                                )
                            }
                            Text(
                                text       = value,
                                style      = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color      = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(80.dp))
    }
}

// ── Choice Button (Yes/No style) ──────────────
@Composable
private fun ChoiceButton(
    label      : String,
    isSelected : Boolean,
    onClick    : () -> Unit,
    modifier   : Modifier = Modifier,
    isNegative : Boolean   = false
) {
    val bgColor = when {
        isSelected && isNegative -> ElectraError.copy(alpha = 0.15f)
        isSelected               -> ElectraSuccess.copy(alpha = 0.15f)
        else                     -> MaterialTheme.colorScheme.surfaceVariant
    }
    val borderColor = when {
        isSelected && isNegative -> ElectraError
        isSelected               -> ElectraSuccess
        else                     -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
    }

    OutlinedButton(
        onClick   = onClick,
        modifier  = modifier.height(44.dp),
        shape     = RoundedCornerShape(10.dp),
        border    = BorderStroke(
            width = if (isSelected) 2.dp else 1.dp,
            color = borderColor
        ),
        colors    = ButtonDefaults.outlinedButtonColors(containerColor = bgColor)
    ) {
        Text(
            text       = label,
            style      = MaterialTheme.typography.labelLarge,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            color      = MaterialTheme.colorScheme.onSurface
        )
    }
}

// ── Eligibility Result Card ───────────────────
@Composable
private fun EligibilityResultCard(
    isEligible  : Boolean,
    age         : Int,
    isCitizen   : Boolean,
    isRegistered: Boolean,
) {
    val bgColor   = if (isEligible) ElectraSuccess.copy(alpha = 0.1f) else ElectraError.copy(alpha = 0.1f)
    val textColor = if (isEligible) ElectraSuccess else ElectraError

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape    = RoundedCornerShape(16.dp),
        colors   = CardDefaults.cardColors(containerColor = bgColor),
        border   = BorderStroke(2.dp, textColor.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            // Result header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text     = if (isEligible) "✅" else "❌",
                    fontSize = 32.sp
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text       = if (isEligible) "You Are Eligible!" else "Not Eligible Yet",
                        style      = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color      = textColor
                    )
                    Text(
                        text  = if (isEligible)
                            "You can vote in Indian elections! 🎉"
                        else
                            "Here's what you need to do:",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = textColor.copy(alpha = 0.2f))
            Spacer(modifier = Modifier.height(14.dp))

            // Criteria breakdown
            ChecklistRow("Age is 18+", age >= 18)
            Spacer(modifier = Modifier.height(6.dp))
            ChecklistRow("Indian Citizen", isCitizen)
            Spacer(modifier = Modifier.height(6.dp))
            ChecklistRow("Registered as Voter", isRegistered)

            if (!isEligible) {
                Spacer(modifier = Modifier.height(14.dp))
                when {
                    age < 18        -> Text(
                        text  = "💡 You need to be 18+ to vote. Come back when you turn 18!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                    !isCitizen      -> Text(
                        text  = "💡 Only Indian citizens can vote in Indian elections.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                    !isRegistered   -> Text(
                        text  = "💡 Register at voters.eci.gov.in → Fill Form 6 to get your Voter ID!",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }
            }
        }
    }
}

// ── Checklist Row (✅ / ❌ + label) ───────────
@Composable
private fun ChecklistRow(label: String, isPassed: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(text = if (isPassed) "✅" else "❌", fontSize = 16.sp)
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text  = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = if (isPassed) 0.9f else 0.5f),
            fontWeight = if (isPassed) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}
