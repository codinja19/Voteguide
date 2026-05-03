package com.electraguide.ui.screens.detail

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.electraguide.ui.theme.*

// ─────────────────────────────────────────────
//  EligibilityScreen.kt
//
//  Interactive eligibility checker.
//  User enters:
//  → Age
//  → Citizenship status
//  → Residency status
//  → Mental health declaration
//  App shows whether they are eligible to vote.
// ─────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EligibilityScreen(navController: NavController) {

    // ── Form State Variables ──────────────────
    var age          by remember { mutableStateOf("") }
    var isCitizen    by remember { mutableStateOf<Boolean?>(null) }
    var isResident   by remember { mutableStateOf<Boolean?>(null) }
    var isSoundMind  by remember { mutableStateOf<Boolean?>(null) }
    var resultShown  by remember { mutableStateOf(false) }

    // Derived eligibility
    val ageNum       = age.toIntOrNull() ?: 0
    val isEligible   = ageNum >= 18 && isCitizen == true && isResident == true && isSoundMind == true

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Check Eligibility ✅", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor     = Color(0xFF2E7D32),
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

            // ── Info Banner ───────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(listOf(Color(0xFF2E7D32), Color(0xFF43A047)))
                    )
                    .padding(20.dp)
            ) {
                Text(
                    text  = "Fill in the details below to instantly check if you can vote in Indian elections.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.9f),
                    lineHeight = 22.sp
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Column(modifier = Modifier.padding(horizontal = 16.dp)) {

                // ── Question 1: Age ───────────
                EligibilityQuestion(
                    number   = "1",
                    question = "How old are you?"
                ) {
                    OutlinedTextField(
                        value         = age,
                        onValueChange = {
                            if (it.length <= 3) age = it.filter { c -> c.isDigit() }
                            resultShown = false
                        },
                        label         = { Text("Enter your age") },
                        modifier      = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine    = true,
                        leadingIcon   = { Text("🎂", Modifier.padding(start = 12.dp)) },
                        supportingText = {
                            if (age.isNotEmpty()) {
                                val a = age.toIntOrNull() ?: 0
                                Text(
                                    text  = if (a >= 18) "✅ You meet the age requirement" else "❌ Must be 18 or older",
                                    color = if (a >= 18) ElectraSuccess else ElectraError
                                )
                            }
                        }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // ── Question 2: Citizen? ──────
                EligibilityQuestion(
                    number   = "2",
                    question = "Are you an Indian Citizen?"
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        EligibilityChoiceBtn("🇮🇳 Yes", isCitizen == true) {
                            isCitizen = true; resultShown = false
                        }
                        EligibilityChoiceBtn("❌ No", isCitizen == false, isNegative = true) {
                            isCitizen = false; resultShown = false
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // ── Question 3: Resident? ─────
                EligibilityQuestion(
                    number   = "3",
                    question = "Are you ordinarily resident in a constituency?"
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        EligibilityChoiceBtn("✅ Yes", isResident == true) {
                            isResident = true; resultShown = false
                        }
                        EligibilityChoiceBtn("❌ No", isResident == false, isNegative = true) {
                            isResident = false; resultShown = false
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // ── Question 4: Sound Mind? ───
                EligibilityQuestion(
                    number   = "4",
                    question = "Have you NOT been declared of unsound mind by a court?"
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        EligibilityChoiceBtn("✅ Correct", isSoundMind == true) {
                            isSoundMind = true; resultShown = false
                        }
                        EligibilityChoiceBtn("❌ Incorrect", isSoundMind == false, isNegative = true) {
                            isSoundMind = false; resultShown = false
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // ── Check Button ──────────────
                val allAnswered = age.isNotEmpty() && isCitizen != null &&
                        isResident != null && isSoundMind != null

                Button(
                    onClick  = { resultShown = true },
                    enabled  = allAnswered,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape    = RoundedCornerShape(14.dp),
                    colors   = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2E7D32)
                    )
                ) {
                    Text(
                        text       = "Check My Eligibility ✅",
                        style      = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color      = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // ── Result ────────────────────
                if (resultShown) {
                    EligibilityResult(
                        isEligible  = isEligible,
                        ageNum      = ageNum,
                        isCitizen   = isCitizen ?: false,
                        isResident  = isResident ?: false,
                        isSoundMind = isSoundMind ?: false,
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // ── Legal Note ────────────────
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape    = RoundedCornerShape(12.dp),
                    colors   = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Text(
                        text  = "⚖️ Note: This is an educational checker. For official verification, visit electoralsearch.eci.gov.in or call 1950.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                        modifier = Modifier.padding(14.dp),
                        lineHeight = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

// ── Question Card Wrapper ─────────────────────
@Composable
private fun EligibilityQuestion(
    number  : String,
    question: String,
    content : @Composable () -> Unit
) {
    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .background(
                            color = MaterialTheme.colorScheme.primary,
                            shape = androidx.compose.foundation.shape.CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text       = number,
                        color      = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize   = 13.sp
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text       = question,
                    style      = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color      = MaterialTheme.colorScheme.onSurface
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            content()
        }
    }
}

// ── Yes/No Choice Button ──────────────────────
@Composable
private fun EligibilityChoiceBtn(
    label      : String,
    isSelected : Boolean,
    isNegative : Boolean = false,
    onClick    : () -> Unit
) {
    val selectedColor = if (isNegative) ElectraError else ElectraSuccess
    OutlinedButton(
        onClick  = onClick,
        shape    = RoundedCornerShape(10.dp),
        border   = BorderStroke(
            width = if (isSelected) 2.dp else 1.dp,
            color = if (isSelected) selectedColor else MaterialTheme.colorScheme.outline
        ),
        colors   = ButtonDefaults.outlinedButtonColors(
            containerColor = if (isSelected) selectedColor.copy(alpha = 0.1f) else Color.Transparent
        )
    ) {
        Text(
            text       = label,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

// ── Eligibility Result Display ────────────────
@Composable
private fun EligibilityResult(
    isEligible  : Boolean,
    ageNum      : Int,
    isCitizen   : Boolean,
    isResident  : Boolean,
    isSoundMind : Boolean,
) {
    val color = if (isEligible) ElectraSuccess else ElectraError

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape    = RoundedCornerShape(16.dp),
        colors   = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.08f)),
        border   = BorderStroke(2.dp, color.copy(alpha = 0.6f))
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text       = if (isEligible) "🎉 Congratulations! You are eligible to vote!" else "❌ You don't meet all criteria yet.",
                style      = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.ExtraBold,
                color      = color,
                lineHeight = 22.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Criteria list
            CriteriaRow("Age 18+",                  ageNum >= 18)
            CriteriaRow("Indian Citizen",            isCitizen)
            CriteriaRow("Constituency Resident",     isResident)
            CriteriaRow("Sound Mind Declaration",    isSoundMind)

            if (isEligible) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text  = "✅ Register now at voters.eci.gov.in → Fill Form 6 to get your Voter ID!",
                    style = MaterialTheme.typography.bodySmall,
                    color = ElectraSuccess,
                    lineHeight = 18.sp
                )
            }
        }
    }
}

@Composable
private fun CriteriaRow(label: String, isPassed: Boolean) {
    Row(
        modifier          = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text  = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
        )
        Text(
            text  = if (isPassed) "✅ Pass" else "❌ Fail",
            style = MaterialTheme.typography.bodyMedium,
            color = if (isPassed) ElectraSuccess else ElectraError,
            fontWeight = FontWeight.SemiBold
        )
    }
}
