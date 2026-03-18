package com.example.mylifemyrules.presentation.screens.books

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookScreen() {
    val viewModel: BookViewModel = viewModel()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("📚 Книги для чтения") }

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
                value = viewModel.newTitle,
                onValueChange = { viewModel.newTitle = it },
                label = { Text("Название книги") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { viewModel.addBook() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Добавить")
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (viewModel.books.isEmpty()) {
                Text("Нет книг — добавь первую! 📖")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(viewModel.books, key = { it.id }) { book ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier
                                    .padding(12.dp)
                                    .fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(book.title)
                                    Text(
                                        if (book.isRead) "Прочитано ✅" else "Не прочитано ❌",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                Row {
                                    IconButton(onClick = { viewModel.toggleRead(book.id) }) {
                                        Icon(Icons.Default.Check, contentDescription = "Прочитано")
                                    }
                                    IconButton(onClick = { viewModel.remove(book.id) }) {
                                        Icon(Icons.Default.Delete, contentDescription = "Удалить")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
