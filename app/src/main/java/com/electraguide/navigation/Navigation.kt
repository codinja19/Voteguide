package com.electraguide.navigation

// ─────────────────────────────────────────────
//  Navigation Routes
//
//  Sealed class = type-safe route strings.
//  Each Screen object holds a "route" string
//  that the NavController uses to navigate.
// ─────────────────────────────────────────────

sealed class Screen(val route: String) {

    // ── Main Entry ───────────────────────────
    object Splash : Screen("splash")

    // ── Bottom Nav Tabs ──────────────────────
    object Home    : Screen("home")
    object Guide   : Screen("guide")
    object Chat    : Screen("chat")
    object Profile : Screen("profile")

    // ── Detail / Sub-screens ─────────────────
    object FirstTimeVoter : Screen("first_time_voter")
    object Eligibility    : Screen("eligibility")
    object VotingProcess  : Screen("voting_process")
    object Documents      : Screen("documents")
    object Timeline       : Screen("timeline")
}

// List of routes that should show the Bottom Navigation Bar
val bottomNavRoutes = listOf(
    Screen.Home.route,
    Screen.Guide.route,
    Screen.Chat.route,
    Screen.Profile.route
)

// ─────────────────────────────────────────────
//  Bottom Nav Item data class

//  Used by BottomNavBar to render tabs
// ─────────────────────────────────────────────
data class BottomNavItem(
    val label       : String,
    val route       : String,
    val selectedIcon: androidx.compose.ui.graphics.vector.ImageVector,
    val defaultIcon : androidx.compose.ui.graphics.vector.ImageVector,
)
