package com.example.mylifemyrules.presentation.screens.nutrition

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NutritionScreen() {
    val viewModel: NutritionViewModel = viewModel()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Учёт питания") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 📅 Переключение дней
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { viewModel.goToPreviousDay() }) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Назад")
                }
                Text(viewModel.selectedDate.toString(), style = MaterialTheme.typography.titleMedium)
                IconButton(onClick = { viewModel.goToNextDay() }) {
                    Icon(Icons.Filled.ArrowForward, contentDescription = "Вперёд")
                }
            }

            // 📝 Поля ввода
            OutlinedTextField(
                value = viewModel.foodName,
                onValueChange = { viewModel.foodName = it },
                label = { Text("Продукт") },
                singleLine = true
            )

            OutlinedTextField(
                value = viewModel.calorieInput,
                onValueChange = { viewModel.calorieInput = it },
                label = { Text("Калории") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                )
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { viewModel.addFood() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Добавить")
                }

                OutlinedButton(
                    onClick = {
                        viewModel.foodName = ""
                        viewModel.calorieInput = ""
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Очистить")
                }
            }

            Divider()

            // 📊 Калории и прогресс
            Text(
                text = "Всего калорий: ${viewModel.dailyCalories}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            LinearProgressIndicator(
                progress = viewModel.dailyProgress,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp),
                color = if (viewModel.exceededToday) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
            )

            Text(
                text = if (viewModel.exceededToday)
                    "Превышено на ${viewModel.dailyCalories - viewModel.dailyGoal} ккал 🚨"
                else
                    "${(viewModel.dailyProgress * 100).toInt()}% от цели (${viewModel.dailyCalories}/${viewModel.dailyGoal} ккал)",
                color = if (viewModel.exceededToday) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            // 📋 Список еды
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(viewModel.foodForSelectedDate) { food ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .padding(12.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("${food.name} — ${food.calories} ккал")
                            IconButton(onClick = { viewModel.removeFood(food.id) }) {
                                Icon(Icons.Filled.Delete, contentDescription = "Удалить")
                            }
                        }
                    }
                }
            }
        }
    }
}
