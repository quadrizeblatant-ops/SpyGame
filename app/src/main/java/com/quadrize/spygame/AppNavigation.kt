package com.quadrize.spygame

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.quadrize.spygame.ui.GameSetupScreen
import com.quadrize.spygame.ui.HomeScreen
import com.quadrize.spygame.ui.RulesScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onOpenRules = { navController.navigate("rules") },
                onOpenSetup = {navController.navigate("setup")}
            )
        }

        composable("rules") {
            RulesScreen(onBack = { navController.popBackStack() })
        }

        composable("setup") {
            GameSetupScreen(onBack = { navController.popBackStack() })
        }
    }
}