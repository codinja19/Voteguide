package com.electraguide.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.electraguide.navigation.Screen

// ─────────────────────────────────────────────
//  BottomNavBar.kt
//
//  Bottom navigation with 4 tabs:
//  Home | Guide | Chat | Profile
//
//  Selected tab gets filled icon + accent color
//  Unselected tab gets outline icon + grey color
// ─────────────────────────────────────────────

// Data class for each tab definition
data class NavTab(
    val label        : String,
    val route        : String,
    val selectedIcon : androidx.compose.ui.graphics.vector.ImageVector,
    val unselectedIcon: androidx.compose.ui.graphics.vector.ImageVector,
)

// Define the 4 tabs
private val navTabs = listOf(
    NavTab("Home",    Screen.Home.route,    Icons.Filled.Home,           Icons.Outlined.Home),
    NavTab("Guide",   Screen.Guide.route,   Icons.Filled.MenuBook,       Icons.Outlined.MenuBook),
    NavTab("Chat",    Screen.Chat.route,    Icons.Filled.Chat,           Icons.Outlined.Chat),
    NavTab("Profile", Screen.Profile.route, Icons.Filled.AccountCircle,  Icons.Outlined.AccountCircle),
)

// These are the routes where bottom nav should be SHOWN
val bottomNavRoutes = listOf(
    Screen.Home.route,
    Screen.Guide.route,
    Screen.Chat.route,
    Screen.Profile.route,
)

@Composable
fun ElectraBottomNavBar(navController: NavController) {

    // Observe current route to highlight the right tab
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(
        modifier         = Modifier.fillMaxWidth(),
        tonalElevation   = 8.dp,
        containerColor   = MaterialTheme.colorScheme.surface,
    ) {
        navTabs.forEach { tab ->
            val isSelected = currentRoute == tab.route

            // Animate icon/label color
            val iconColor by animateColorAsState(
                targetValue = if (isSelected)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                animationSpec = spring(stiffness = Spring.StiffnessMedium),
                label = "navIconColor"
            )

            NavigationBarItem(
                selected = isSelected,
                onClick  = {
                    if (currentRoute != tab.route) {
                        navController.navigate(tab.route) {
                            // Pop to start destination to avoid deep backstack
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true   // Avoid duplicate screens
                            restoreState    = true   // Restore scroll positions etc
                        }
                    }
                },
                icon = {
                    Icon(
                        imageVector        = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                        contentDescription = tab.label,
                        tint               = iconColor
                    )
                },
                label = {
                    Text(
                        text  = tab.label,
                        color = iconColor,
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    }
}
