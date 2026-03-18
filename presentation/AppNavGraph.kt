package com.plaxy.mylifemyrules.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.plaxy.mylifemyrules.presentation.screens.welcome.WelcomeScreen
import com.plaxy.mylifemyrules.presentation.screens.main.MainScreen
import com.plaxy.mylifemyrules.presentation.screens.bmi.BMIScreen
import com.plaxy.mylifemyrules.presentation.screens.nutrition.NutritionScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {
        composable("welcome") {
            WelcomeScreen(navController = navController)
        }
        composable("main_screen") {
            MainScreen(navController = navController)
        }
        composable("bmi") {
            BMIScreen()
        }
        composable("nutrition") {
            NutritionScreen()
        }
    }
}
