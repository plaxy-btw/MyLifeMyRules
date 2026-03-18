package com.example.mylifemyrules.presentation.screens.habit

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HabitScreen() {
    val viewModel: HabitViewModel = viewModel()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("📆 Трекер привычек") },
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = viewModel.newHabitName,
                onValueChange = { viewModel.newHabitName = it },
                label = { Text("Новая привычка") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { viewModel.addHabit() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Добавить")
            }

            Spacer(modifier = Modifier.height(16.dp))

            //  Прогресс трекера
            Text(
                text = viewModel.progressText,
                style = MaterialTheme.typography.bodyLarge
            )

            LinearProgressIndicator(
                progress = viewModel.progress,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(12.dp)),
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 📋 Список привычек
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(viewModel.habits, key = { it.id }) { habit ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .padding(12.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = habit.name)
                            Row {
                                IconButton(onClick = { viewModel.toggleHabit(habit.id) }) {
                                    Icon(
                                        Icons.Default.Check,
                                        contentDescription = "Выполнено"
                                    )
                                }
                                IconButton(onClick = { viewModel.deleteHabit(habit.id) }) {
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = "Удалить"
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
