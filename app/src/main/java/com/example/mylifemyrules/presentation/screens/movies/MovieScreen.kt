package com.example.mylifemyrules.presentation.screens.movies

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieScreen() {
    val viewModel: MovieViewModel = viewModel()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("🎬 Фильмы для просмотра") })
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
                label = { Text("Название фильма") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { viewModel.addMovie() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Добавить")
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (viewModel.movies.isEmpty()) {
                Text("Нет фильмов — добавь что-то интересное! 🍿")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(viewModel.movies, key = { it.id }) { movie ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier
                                    .padding(12.dp)
                                    .fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(movie.title)
                                    Text(
                                        if (movie.isWatched) "Просмотрено ✅" else "Не просмотрено ❌",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                Row {
                                    IconButton(onClick = { viewModel.toggleWatched(movie.id) }) {
                                        Icon(Icons.Default.Check, contentDescription = "Просмотрено")
                                    }
                                    IconButton(onClick = { viewModel.remove(movie.id) }) {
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
