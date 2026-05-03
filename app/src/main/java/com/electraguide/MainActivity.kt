package com.electraguide

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.electraguide.navigation.ElectraNavGraph
import com.electraguide.navigation.Screen
import com.electraguide.navigation.bottomNavRoutes
import com.electraguide.ui.components.ElectraBottomNavBar
import com.electraguide.ui.theme.ElectraGuideTheme
import com.electraguide.ui.theme.LocalDarkTheme

// ─────────────────────────────────────────────
//  MainActivity.kt
//
//  The SINGLE activity in the app.
//  In Jetpack Compose, we use ONE activity and
//  Compose Navigation handles all screen changes.
//
//  Responsibilities:
//  1. Enable edge-to-edge display (no system bars)
//  2. Provide the dark mode state to all screens
//  3. Set up NavController (navigation manager)
//  4. Set up Scaffold with BottomNavBar
//  5. Launch the NavGraph (all routes defined there)
// ─────────────────────────────────────────────

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Makes the app go full-screen (behind status/nav bars)
        enableEdgeToEdge()

        // setContent = replaces the old XML setContentView
        setContent {

            // ── Dark Mode State ───────────────
            // mutableStateOf = Compose's reactive variable
            // When darkTheme changes, entire UI recomposes
            val darkThemeState = remember { mutableStateOf(false) }

            // Provide dark theme state to entire app
            // Any screen can read it with: LocalDarkTheme.current
            CompositionLocalProvider(LocalDarkTheme provides darkThemeState) {

                ElectraGuideTheme(darkTheme = darkThemeState.value) {

                    // ── Navigation Controller ─────────────────
                    // Manages the navigation stack (back button etc.)
                    val navController = rememberNavController()

                    // Observe current route to decide if BottomNav should show
                    val currentRoute by navController
                        .currentBackStackEntryAsState()

                    val currentDest = currentRoute?.destination?.route

                    // ── Main App Layout ───────────────────────
                    // Scaffold = Material Design layout skeleton
                    // provides slots: topBar, bottomBar, content
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        bottomBar = {
                            // Show bottom nav ONLY on the 4 main tabs
                            // Hide it on Splash and detail screens
                            AnimatedVisibility(
                                visible = currentDest in bottomNavRoutes,
                                enter   = fadeIn(),
                                exit    = fadeOut()
                            ) {
                                ElectraBottomNavBar(navController = navController)
                            }
                        }
                    ) { innerPadding ->
                        // innerPadding = space that Scaffold reserves for bars
                        Box(modifier = Modifier.padding(innerPadding)) {
                            // Launch the entire navigation graph
                            ElectraNavGraph(
                                navController = navController,
                                isDarkTheme   = darkThemeState.value,
                                onToggleDark  = {
                                    // Toggle dark mode
                                    darkThemeState.value = !darkThemeState.value
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
