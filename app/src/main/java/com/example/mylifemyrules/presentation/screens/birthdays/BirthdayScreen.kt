package com.example.mylifemyrules.presentation.screens.birthdays

import android.app.DatePickerDialog
import android.widget.DatePicker
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BirthdayScreen() {
    val viewModel: BirthdayViewModel = viewModel()
    val context = LocalContext.current

    var showDatePicker by remember { mutableStateOf(false) }

    if (showDatePicker) {
        val calendar = Calendar.getInstance()
        DatePickerDialog(
            context,
            { _: DatePicker, y, m, d ->
                viewModel.newDate = LocalDate.of(y, m + 1, d)
                showDatePicker = false
            },
            viewModel.newDate.year,
            viewModel.newDate.monthValue - 1,
            viewModel.newDate.dayOfMonth
        ).show()
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("🎂 Дни рождения") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = viewModel.newName,
                onValueChange = { viewModel.newName = it },
                label = { Text("Имя") },
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = viewModel.newDate.format(DateTimeFormatter.ofPattern("dd MMMM yyyy")),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showDatePicker = true }
                    .padding(16.dp),
                style = MaterialTheme.typography.bodyLarge
            )

            Button(
                onClick = { viewModel.addBirthday() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Добавить")
            }

            Divider()

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(viewModel.upcoming, key = { it.id }) { bday ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .padding(12.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(bday.name)
                                Text(
                                    bday.date.format(DateTimeFormatter.ofPattern("dd MMMM")),
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            IconButton(onClick = { viewModel.deleteBirthday(bday.id) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Удалить")
                            }
                        }
                    }
                }
            }
        }
    }
}
