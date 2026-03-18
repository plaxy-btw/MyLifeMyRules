package com.example.mylifemyrules.presentation.navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.mylifemyrules.presentation.screens.main.MainScreen
import com.example.mylifemyrules.presentation.screens.nutrition.NutritionScreen
import com.example.mylifemyrules.presentation.screens.reminder.ReminderScreen
import com.example.mylifemyrules.presentation.screens.habit.HabitScreen
import com.plaxy.mylifemyrules.presentation.screens.bmi.BMIScreen
import com.plaxy.mylifemyrules.presentation.screens.welcome.WelcomeScreen
import com.example.mylifemyrules.presentation.screens.books.BookScreen
import com.example.mylifemyrules.presentation.screens.movies.MovieScreen
import com.example.mylifemyrules.presentation.screens.birthdays.BirthdayScreen
import com.example.mylifemyrules.presentation.screens.settings.SettingsScreen

@Composable
fun AppNavGraph(navController: NavHostController) {

    Log.d("NAVIGATION", "AppNavGraph initialized ✅")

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
            BMIScreen(navController = navController)

    }
        composable("nutrition") {
            NutritionScreen()
        }
        composable("reminder") {
            ReminderScreen(navController = navController)
        }
        composable("habits") {
            HabitScreen()
        }
        composable("books") {
            BookScreen()
        }
        composable("movies") {
            MovieScreen()
        }
        composable("birthdays") {
            BirthdayScreen()
        }
        composable("settings") {
            SettingsScreen(navController)
        }

    }
}
