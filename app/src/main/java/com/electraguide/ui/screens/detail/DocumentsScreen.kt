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
import com.electraguide.ui.theme.*

// ─────────────────────────────────────────────
//  DocumentsScreen.kt
//
//  What to carry on Election Day.
//  Features:
//  → Primary + secondary document categories
//  → Each document shown as a visual card
//  → Do's and Don'ts section
//  → Important reminder banner
// ─────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DocumentsScreen(navController: NavController) {

    // Primary photo ID documents (ANY ONE needed)
    val primaryDocs = listOf(
        Triple("🪪", "Voter ID Card (EPIC)",
            "Most preferred. Issued by the Election Commission of India."),
        Triple("🔑", "Aadhaar Card",
            "Widely accepted. Must have your photograph on it."),
        Triple("🛂", "Passport",
            "Valid Indian passport with photograph is accepted."),
        Triple("🚗", "Driving Licence",
            "Valid DL issued by the RTO with photograph."),
        Triple("💳", "PAN Card",
            "Income Tax PAN card with photograph."),
        Triple("🏛️", "Government Employee ID",
            "Official photo identity card issued by Central or State Government."),
        Triple("🏦", "Bank / Post Office Passbook",
            "Passbook with a photograph (some constituencies only)."),
        Triple("🎓", "Student ID (NVS/KVS)",
            "Photo ID cards of Navodaya/Kendriya Vidyalaya students."),
    )

    // Supporting documents (helpful to carry)
    val supportingDocs = listOf(
        Triple("📋", "Voter Slip",
            "Distributed before Election Day. Contains your booth number and voter serial number."),
        Triple("📱", "mVoter App",
            "Download the ECI's mVoter app – shows your booth address and voter details digitally."),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Required Documents 📄", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = Color(0xFFE65100),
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
                            listOf(Color(0xFFE65100), Color(0xFFF57C00))
                        )
                    )
                    .padding(20.dp)
            ) {
                Column {
                    Text(
                        text       = "What to Carry on Election Day",
                        fontSize   = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color      = Color.White
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text  = "You must carry at least ONE valid photo ID. Here's the complete accepted list.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.9f),
                        lineHeight = 18.sp
                    )
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {

                Spacer(modifier = Modifier.height(4.dp))

                // ── Must Carry Banner ─────────
                Card(
                    modifier  = Modifier.fillMaxWidth(),
                    shape     = RoundedCornerShape(12.dp),
                    colors    = CardDefaults.cardColors(
                        containerColor = ElectraSuccess.copy(alpha = 0.12f)
                    ),
                    border    = BorderStroke(1.5.dp, ElectraSuccess.copy(alpha = 0.5f))
                ) {
                    Row(
                        modifier          = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("✅", fontSize = 28.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text  = "Carry ANY ONE of the photo IDs listed below.\nYour Voter Slip alone is NOT sufficient.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ElectraSuccess,
                            fontWeight = FontWeight.SemiBold,
                            lineHeight = 20.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // ── Primary IDs ───────────────
                SectionLabel(
                    title    = "✅ Primary Photo ID",
                    subtitle = "Carry ANY ONE of these",
                    color    = ElectraSuccess
                )
                Spacer(modifier = Modifier.height(10.dp))

                primaryDocs.forEach { (emoji, title, desc) ->
                    DocumentCard(
                        emoji = emoji,
                        title = title,
                        description = desc,
                        accentColor = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Spacer(modifier = Modifier.height(20.dp))

                // ── Supporting Documents ──────
                SectionLabel(
                    title    = "📋 Also Helpful to Carry",
                    subtitle = "Not mandatory, but recommended",
                    color    = ElectraInfo
                )
                Spacer(modifier = Modifier.height(10.dp))

                supportingDocs.forEach { (emoji, title, desc) ->
                    DocumentCard(
                        emoji = emoji,
                        title = title,
                        description = desc,
                        accentColor = ElectraInfo
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Spacer(modifier = Modifier.height(20.dp))

                // ── NOT Accepted ──────────────
                SectionLabel(
                    title    = "❌ Documents NOT Accepted Alone",
                    subtitle = "These are invalid without photo",
                    color    = ElectraError
                )
                Spacer(modifier = Modifier.height(10.dp))

                listOf(
                    Pair("📄 Ration Card (without photo)", "Not accepted as photo ID proof"),
                    Pair("📝 Handwritten letters", "Not a valid identity document"),
                    Pair("📜 Affidavits only", "Cannot serve as standalone ID proof"),
                ).forEach { (item, note) ->
                    Card(
                        modifier  = Modifier.fillMaxWidth(),
                        shape     = RoundedCornerShape(10.dp),
                        colors    = CardDefaults.cardColors(
                            containerColor = ElectraError.copy(alpha = 0.06f)
                        ),
                        border    = BorderStroke(1.dp, ElectraError.copy(alpha = 0.25f))
                    ) {
                        Row(
                            modifier          = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text  = item,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text  = "❌",
                                fontSize = 18.sp
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                }

                Spacer(modifier = Modifier.height(20.dp))

                // ── Pro Tips ──────────────────
                Card(
                    modifier  = Modifier.fillMaxWidth(),
                    shape     = RoundedCornerShape(14.dp),
                    colors    = CardDefaults.cardColors(
                        containerColor = ElectraWarning.copy(alpha = 0.10f)
                    ),
                    border    = BorderStroke(1.5.dp, ElectraWarning.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text       = "💡 Pro Tips",
                            style      = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color      = ElectraWarning
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        listOf(
                            "Keep digital copies of all documents in Google Drive for backup.",
                            "Download the e-EPIC (digital Voter ID) from voterportal.eci.gov.in.",
                            "Install the mVoter2024 app to find booth location and slip digitally.",
                            "Laminate your Voter ID card for long-term protection.",
                        ).forEachIndexed { i, tip ->
                            Row(verticalAlignment = Alignment.Top) {
                                Text(
                                    text  = "${i + 1}.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = ElectraWarning,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text  = tip,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75f),
                                    lineHeight = 18.sp
                                )
                            }
                            if (i < 3) Spacer(modifier = Modifier.height(6.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

// ── Section Label ─────────────────────────────
@Composable
private fun SectionLabel(title: String, subtitle: String, color: Color) {
    Column {
        Text(
            text       = title,
            style      = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color      = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text  = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = color
        )
    }
}

// ── Document Card ─────────────────────────────
@Composable
private fun DocumentCard(
    emoji      : String,
    title      : String,
    description: String,
    accentColor: Color
) {
    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        colors    = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            // Colored left accent bar
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .background(accentColor)
            )
            Row(
                modifier          = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Emoji in circle
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .background(
                            color = accentColor.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = emoji, fontSize = 22.sp)
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text       = title,
                        style      = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color      = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text  = description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f),
                        lineHeight = 17.sp
                    )
                }
            }
        }
    }
}
