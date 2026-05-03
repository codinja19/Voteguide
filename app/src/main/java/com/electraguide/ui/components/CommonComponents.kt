package com.electraguide.ui.components

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.electraguide.ui.theme.*

// ─────────────────────────────────────────────
//  CommonComponents.kt
//  Reusable building blocks used across screens
// ─────────────────────────────────────────────


// ── Section Header ────────────────────────────
//  e.g. "Quick Actions" with optional "See All"
@Composable
fun SectionHeader(
    title    : String,
    modifier : Modifier = Modifier,
    subtitle : String   = "",
    actionText: String  = "",
    onAction : (() -> Unit)? = null
) {
    Row(
        modifier          = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text  = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold
            )
            if (subtitle.isNotEmpty()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text  = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }
        if (actionText.isNotEmpty() && onAction != null) {
            TextButton(onClick = onAction) {
                Text(actionText, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

// ── Action Card (clickable hero card) ─────────
//  Used on Home and Guide screens
@Composable
fun ActionCard(
    title     : String,
    subtitle  : String,
    emoji     : String,
    onClick   : () -> Unit,
    modifier  : Modifier = Modifier,
    gradientColors: List<Color> = listOf(GradientStart, GradientEnd),
    showArrow : Boolean = true
) {
    Card(
        onClick  = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(100.dp),
        shape    = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.horizontalGradient(colors = gradientColors)
                )
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            Row(
                verticalAlignment      = Alignment.CenterVertically,
                horizontalArrangement  = Arrangement.SpaceBetween,
                modifier               = Modifier.fillMaxSize()
            ) {
                // Left: emoji + text
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text  = emoji,
                        fontSize = 36.sp
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text(
                            text  = title,
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text  = subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                    }
                }
                // Right: arrow
                if (showArrow) {
                    Icon(
                        imageVector        = Icons.Filled.ArrowForwardIos,
                        contentDescription = "Go",
                        tint               = Color.White.copy(alpha = 0.8f),
                        modifier           = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

// ── Icon Menu Card ─────────────────────────────
//  Smaller tappable card with icon + label
@Composable
fun IconMenuCard(
    title    : String,
    emoji    : String,
    onClick  : () -> Unit,
    modifier : Modifier = Modifier,
    tint     : Color = MaterialTheme.colorScheme.primary
) {
    Card(
        onClick   = onClick,
        modifier  = modifier.size(width = 130.dp, height = 110.dp),
        shape     = RoundedCornerShape(16.dp),
        colors    = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier              = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment   = Alignment.CenterHorizontally,
            verticalArrangement   = Arrangement.Center
        ) {
            Text(text = emoji, fontSize = 32.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text      = title,
                style     = MaterialTheme.typography.labelLarge,
                color     = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold,
                maxLines  = 2
            )
        }
    }
}

// ── Info Card ─────────────────────────────────
//  Elevated card with left colored border accent
@Composable
fun InfoCard(
    title    : String,
    body     : String,
    emoji    : String,
    modifier : Modifier = Modifier,
    accentColor: Color = MaterialTheme.colorScheme.primary
) {
    Card(
        modifier  = modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(14.dp),
        colors    = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            // Colored left accent bar
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .background(accentColor)
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = emoji, fontSize = 20.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text       = title,
                        style      = MaterialTheme.typography.titleSmall,
                        color      = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text  = body,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75f),
                    lineHeight = 20.sp
                )
            }
        }
    }
}

// ── Step Card ─────────────────────────────────
//  Numbered step with title + description
@Composable
fun StepCard(
    stepNumber : Int,
    title      : String,
    description: String,
    emoji      : String,
    modifier   : Modifier = Modifier,
    accentColor: Color = MaterialTheme.colorScheme.primary
) {
    Card(
        modifier  = modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(14.dp),
        colors    = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Step number circle
            Box(
                modifier           = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(accentColor),
                contentAlignment   = Alignment.Center
            ) {
                Text(
                    text       = stepNumber.toString(),
                    color      = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize   = 16.sp
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = emoji, fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text       = title,
                        style      = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color      = MaterialTheme.colorScheme.onSurface
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text  = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    lineHeight = 20.sp
                )
            }
        }
    }
}

// ── Stat Card ─────────────────────────────────
//  Shows a big stat value (e.g., "96 Cr+" voters)
@Composable
fun StatCard(
    value    : String,
    label    : String,
    emoji    : String,
    modifier : Modifier = Modifier
) {
    Card(
        modifier  = modifier,
        shape     = RoundedCornerShape(14.dp),
        colors    = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier              = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalAlignment   = Alignment.CenterHorizontally
        ) {
            Text(text = emoji, fontSize = 24.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text       = value,
                style      = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold,
                color      = MaterialTheme.colorScheme.primary
            )
            Text(
                text  = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f),
                maxLines = 2
            )
        }
    }
}

// ── Back Top Bar ──────────────────────────────
//  Simple top bar with back button + title
@Composable
fun DetailTopBar(
    title    : String,
    onBack   : () -> Unit,
    modifier : Modifier = Modifier
) {
    Surface(
        modifier  = modifier.fillMaxWidth(),
        color     = MaterialTheme.colorScheme.primary,
        shadowElevation = 4.dp
    ) {
        Row(
            modifier          = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector        = Icons.Filled.ArrowForwardIos, // will be replaced
                    contentDescription = "Back",
                    tint               = Color.White
                )
            }
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text  = title,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// ── Divider with label ─────────────────────────
@Composable
fun LabeledDivider(label: String, modifier: Modifier = Modifier) {
    Row(
        modifier          = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        HorizontalDivider(modifier = Modifier.weight(1f))
        Text(
            text     = "  $label  ",
            style    = MaterialTheme.typography.labelSmall,
            color    = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
        )
        HorizontalDivider(modifier = Modifier.weight(1f))
    }
}
