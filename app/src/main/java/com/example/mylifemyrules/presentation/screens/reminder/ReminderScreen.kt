package com.example.mylifemyrules.presentation.screens.reminder

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.*

data class ReminderItem(
    val id: String = UUID.randomUUID().toString(),
    val text: String,
    val time: LocalTime,
    val isActive: Boolean = true
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReminderScreen(navController: NavController) {
    var reminders by remember { mutableStateOf(listOf<ReminderItem>()) }

    var showDialog by remember { mutableStateOf(false) }
    var newText by remember { mutableStateOf("") }
    var newTime by remember { mutableStateOf(LocalTime.of(8, 0)) }
    var showTimePicker by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🔔 Напоминания") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Text("+")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            if (reminders.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Нет напоминаний — нажми ➕, чтобы добавить")
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(reminders, key = { it.id }) { reminder ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier
                                    .padding(12.dp)
                                    .fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = reminder.time.format(DateTimeFormatter.ofPattern("HH:mm")),
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text(reminder.text)
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Switch(
                                        checked = reminder.isActive,
                                        onCheckedChange = {
                                            reminders = reminders.map {
                                                if (it.id == reminder.id)
                                                    it.copy(isActive = !it.isActive)
                                                else it
                                            }
                                        }
                                    )
                                    IconButton(onClick = {
                                        reminders = reminders.filterNot { it.id == reminder.id }
                                    }) {
                                        Icon(Icons.Default.Delete, contentDescription = "Удалить")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                confirmButton = {
                    TextButton(onClick = {
                        if (newText.isNotBlank()) {
                            reminders = reminders + ReminderItem(
                                text = newText.trim(),
                                time = newTime
                            )
                            newText = ""
                            showDialog = false
                        }
                    }) {
                        Text("Добавить")
                    }
                },
                dismissButton = {
                    TextButton(onClick = {
                        newText = ""
                        showDialog = false
                    }) {
                        Text("Отмена")
                    }
                },
                title = { Text("Новое напоминание") },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = newText,
                            onValueChange = { newText = it },
                            label = { Text("Текст") }
                        )
                        TextButton(onClick = { showTimePicker = true }) {
                            Text("⏰ Время: ${newTime.format(DateTimeFormatter.ofPattern("HH:mm"))}")
                        }
                    }
                }
            )
        }

        if (showTimePicker) {
            TimePickerDialog(
                initialHour = newTime.hour,
                initialMinute = newTime.minute,
                onTimeSelected = { hour, minute ->
                    newTime = LocalTime.of(hour, minute)
                    showTimePicker = false
                },
                onDismiss = { showTimePicker = false }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimePickerDialog(
    initialHour: Int,
    initialMinute: Int,
    onTimeSelected: (Int, Int) -> Unit,
    onDismiss: () -> Unit
) {
    val timeState = rememberTimePickerState(
        initialHour = initialHour,
        initialMinute = initialMinute,
        is24Hour = true
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = {
                onTimeSelected(timeState.hour, timeState.minute)
            }) {
                Text("Выбрать")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Отмена")
            }
        },
        title = { Text("Выбор времени") },
        text = {
            TimePicker(state = timeState)
        }
    )
}
