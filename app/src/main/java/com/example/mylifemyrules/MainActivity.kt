package com.example.mylifemyrules

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mylifemyrules.presentation.navigation.AppNavGraph
import com.example.mylifemyrules.presentation.screens.settings.SettingsViewModel
import com.example.mylifemyrules.ui.theme.MyLifeMyRulesTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: SettingsViewModel = viewModel()
            val settings by viewModel.settings.collectAsState()
            val navController = rememberNavController()

            MyLifeMyRulesTheme(darkTheme = settings.isDarkTheme) {
                AppNavGraph(navController = navController)
            }
        }
    }
}
