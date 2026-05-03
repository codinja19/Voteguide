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
import com.electraguide.data.TimelineData
import com.electraguide.ui.theme.*

// ─────────────────────────────────────────────
//  TimelineScreen.kt
//
//  Vertical election timeline with 8 phases.
//  Features:
//  → Beautiful timeline with colored dots + lines
//  → Each phase expands to show full details
//  → Phase labels + duration badges
//  → Alternating accent colors per milestone
// ─────────────────────────────────────────────

// Define one color per timeline phase
private val timelineColors = listOf(
    Color(0xFF1565C0),  // Phase 1 – Announcement
    Color(0xFF6A1B9A),  // Phase 2 – Nominations
    Color(0xFF00838F),  // Phase 3 – Scrutiny
    Color(0xFFE65100),  // Phase 4 – Campaigning
    Color(0xFFB71C1C),  // Phase 5 – Polling Day
    Color(0xFF2E7D32),  // Phase 6 – Counting
    Color(0xFF558B2F),  // Phase 7 – Results
    Color(0xFF37474F),  // Phase 8 – Government Formation
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimelineScreen(navController: NavController) {

    // Track which card is expanded
    var expandedIndex by remember { mutableStateOf(-1) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Election Timeline 📅", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = Color(0xFF00695C),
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
                            listOf(Color(0xFF00695C), Color(0xFF00897B))
                        )
                    )
                    .padding(20.dp)
            ) {
                Column {
                    Text(
                        text       = "From Announcement to Oath",
                        fontSize   = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color      = Color.White
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text  = "Every Indian election follows these 8 key phases. Tap any phase to learn more.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.9f),
                        lineHeight = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // ── How Long Banner ───────────────
            Card(
                modifier  = Modifier
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .fillMaxWidth(),
                shape     = RoundedCornerShape(12.dp),
                colors    = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Row(
                    modifier          = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TimelineStat("60–90",   "Days total")
                    VerticalDividerBox()
                    TimelineStat("8",       "Phases")
                    VerticalDividerBox()
                    TimelineStat("Multi",   "Polling phases")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // ── Timeline List ─────────────────
            Column(
                modifier = Modifier.padding(
                    start = 16.dp,
                    end   = 16.dp,
                    bottom = 32.dp
                )
            ) {
                TimelineData.items.forEachIndexed { index, item ->
                    val color    = timelineColors.getOrElse(index) { ElectraBlue }
                    val isLast   = index == TimelineData.items.lastIndex
                    val isExpanded = expandedIndex == index

                    TimelineEntry(
                        phase      = item.phase,
                        title      = item.title,
                        details    = item.details,
                        duration   = item.duration,
                        emoji      = item.emoji,
                        color      = color,
                        isLast     = isLast,
                        isExpanded = isExpanded,
                        onToggle   = {
                            expandedIndex = if (isExpanded) -1 else index
                        }
                    )
                }
            }
        }
    }
}

// ── Single Timeline Entry ─────────────────────
@Composable
private fun TimelineEntry(
    phase     : String,
    title     : String,
    details   : String,
    duration  : String,
    emoji     : String,
    color     : Color,
    isLast    : Boolean,
    isExpanded: Boolean,
    onToggle  : () -> Unit,
) {
    Row(
        modifier          = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        // ── Left column: dot + line ──────────
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(52.dp)
        ) {
            // Outer ring circle
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(color.copy(alpha = 0.15f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                // Inner filled circle
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(color, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = emoji, fontSize = 16.sp)
                }
            }

            // Vertical connector line
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(3.dp)
                        .height(if (isExpanded) 20.dp else 32.dp)
                        .background(
                            brush = Brush.verticalGradient(
                                listOf(color.copy(alpha = 0.5f), color.copy(alpha = 0.05f))
                            )
                        )
                )
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        // ── Right column: content card ───────
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(bottom = if (isLast) 0.dp else 16.dp)
        ) {
            // Tappable card header
            Card(
                onClick   = onToggle,
                modifier  = Modifier.fillMaxWidth(),
                shape     = RoundedCornerShape(14.dp),
                colors    = CardDefaults.cardColors(
                    containerColor = if (isExpanded)
                        color.copy(alpha = 0.08f)
                    else
                        MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(if (isExpanded) 0.dp else 2.dp),
                border    = if (isExpanded)
                    BorderStroke(1.5.dp, color.copy(alpha = 0.4f))
                else null
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier          = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            // Phase badge
                            Box(
                                modifier = Modifier
                                    .background(color.copy(alpha = 0.15f), RoundedCornerShape(6.dp))
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text  = phase,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = color,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text       = title,
                                style      = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color      = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        // Expand/collapse arrow
                        Text(
                            text     = if (isExpanded) "▲" else "▼",
                            color    = color,
                            fontSize = 12.sp
                        )
                    }

                    // Duration badge
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("⏱️", fontSize = 12.sp)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text  = duration,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f)
                        )
                    }

                    // Expanded details
                    if (isExpanded) {
                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider(color = color.copy(alpha = 0.2f))
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text  = details,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75f),
                            lineHeight = 22.sp
                        )
                    }
                }
            }
        }
    }
}

// ── Helper composables ────────────────────────
@Composable
private fun TimelineStat(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text       = value,
            style      = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.ExtraBold,
            color      = MaterialTheme.colorScheme.primary
        )
        Text(
            text  = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f)
        )
    }
}

@Composable
private fun VerticalDividerBox() {
    Box(
        modifier = Modifier
            .height(36.dp)
            .width(1.dp)
            .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
    )
}
