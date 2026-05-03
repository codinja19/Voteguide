package com.electraguide.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.electraguide.ui.screens.*
import com.electraguide.ui.screens.detail.*
import com.electraguide.viewmodel.ChatViewModel

// ─────────────────────────────────────────────
//  NavGraph.kt
//
//  This file wires ALL screens to their routes.
//  Think of it as the "routing table" of the app.
//
//  How it works:
//  → NavHost = the container that shows one screen at a time
//  → composable("route") = register a screen for a route
//  → navController.navigate("route") = navigate to a screen
//
//  Shared ChatViewModel:
//  → Passed down to ChatScreen so chat history survives
//    screen navigation (it lives in the NavGraph scope)
// ─────────────────────────────────────────────

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun ElectraNavGraph(
    navController: NavHostController,
    isDarkTheme  : Boolean,
    onToggleDark : () -> Unit,
    // Shared ViewModel: created once, reused across screens
    chatViewModel: ChatViewModel = viewModel()
) {
    NavHost(
        navController    = navController,
        startDestination = Screen.Splash.route,  // ← App starts here
        // Enter animation: new screen slides in from right
        enterTransition  = {
            slideInHorizontally(
                initialOffsetX = { fullWidth -> fullWidth },
                animationSpec  = tween(300)
            ) + fadeIn(animationSpec = tween(300))
        },
        // Exit animation: old screen slides out to left
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { fullWidth -> -fullWidth / 3 },
                animationSpec = tween(300)
            ) + fadeOut(animationSpec = tween(150))
        },
        // Pop (back) animations are reversed
        popEnterTransition = {
            slideInHorizontally(
                initialOffsetX = { fullWidth -> -fullWidth / 3 },
                animationSpec  = tween(300)
            ) + fadeIn(animationSpec = tween(300))
        },
        popExitTransition = {
            slideOutHorizontally(
                targetOffsetX = { fullWidth -> fullWidth },
                animationSpec = tween(300)
            ) + fadeOut(animationSpec = tween(150))
        }
    ) {

        // ── Splash Screen ─────────────────────
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToHome = {
                    // Navigate to Home and remove Splash from backstack
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        // ── Bottom Nav: Home ──────────────────
        composable(Screen.Home.route) {
            HomeScreen(
                navController = navController,
                isDarkTheme   = isDarkTheme,
                onToggleDark  = onToggleDark
            )
        }

        // ── Bottom Nav: Guide ─────────────────
        composable(Screen.Guide.route) {
            GuideScreen(navController = navController)
        }

        // ── Bottom Nav: Chat ──────────────────
        composable(Screen.Chat.route) {
            ChatScreen(chatViewModel = chatViewModel)
        }

        // ── Bottom Nav: Profile ───────────────
        composable(Screen.Profile.route) {
            ProfileScreen(
                isDarkTheme  = isDarkTheme,
                onToggleDark = onToggleDark
            )
        }

        // ── Detail: First-Time Voter ──────────
        composable(Screen.FirstTimeVoter.route) {
            FirstTimeVoterScreen(navController = navController)
        }

        // ── Detail: Eligibility ───────────────
        composable(Screen.Eligibility.route) {
            EligibilityScreen(navController = navController)
        }

        // ── Detail: Voting Process ────────────
        composable(Screen.VotingProcess.route) {
            VotingProcessScreen(navController = navController)
        }

        // ── Detail: Documents ─────────────────
        composable(Screen.Documents.route) {
            DocumentsScreen(navController = navController)
        }

        // ── Detail: Timeline ──────────────────
        composable(Screen.Timeline.route) {
            TimelineScreen(navController = navController)
        }
    }
}
