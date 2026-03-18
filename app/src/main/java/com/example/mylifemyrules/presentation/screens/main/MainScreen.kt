package com.example.mylifemyrules.presentation.screens.main

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🏠 Главный экран") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            // Основные кнопки
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                Button(onClick = { navController.navigate("books") }, modifier = Modifier.fillMaxWidth()) {
                    Text("📚 Книги")
                }
                Button(onClick = { navController.navigate("movies") }, modifier = Modifier.fillMaxWidth()) {
                    Text("🎬 Фильмы")
                }
                Button(onClick = { navController.navigate("birthdays") }, modifier = Modifier.fillMaxWidth()) {
                    Text("🎂 Дни рождения")
                }
                Button(onClick = { navController.navigate("habits") }, modifier = Modifier.fillMaxWidth()) {
                    Text("📆 Привычки")
                }
                Button(onClick = { navController.navigate("reminder") }, modifier = Modifier.fillMaxWidth()) {
                    Text("⏰ Напоминания")
                }
                Button(onClick = { navController.navigate("bmi") }, modifier = Modifier.fillMaxWidth()) {
                    Text("📏 ИМТ-калькулятор")
                }
                Button(onClick = { navController.navigate("nutrition") }, modifier = Modifier.fillMaxWidth()) {
                    Text("🍎 Питание")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Настройки — внизу
            Button(
                onClick = { navController.navigate("settings") },
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text("⚙️ Настройки")
            }
        }
    }
}
