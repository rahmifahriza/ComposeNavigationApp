package com.example.composenavigationapp

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screens.HOME
    ) {
        composable(Screens.HOME) {
            HomeScreen(
                onNavigateToProfile = {
                    navController.navigate(Screens.PROFILE)
                },
                onNavigateToSettings = {
                    navController.navigate(Screens.SETTINGS)
                }
            )
        }

        composable(Screens.PROFILE) {
            ProfileScreen(
                onNavigateBack = {
                    navController.navigateUp()
                },
                onNavigateToSettings = {
                    navController.navigate(Screens.SETTINGS)
                }
            )
        }

        composable(Screens.SETTINGS) {
            SettingsScreen(
                onNavigateBack = {
                    navController.navigateUp()
                }
            )
        }
    }
}