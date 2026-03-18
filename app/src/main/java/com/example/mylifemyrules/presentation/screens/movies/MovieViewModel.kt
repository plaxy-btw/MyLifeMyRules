package com.example.mylifemyrules.presentation.screens.movies

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.mylifemyrules.domain.model.Movie

class MovieViewModel : ViewModel() {
    var movies by mutableStateOf(listOf<Movie>())
    var newTitle by mutableStateOf("")

    fun addMovie() {
        if (newTitle.isNotBlank()) {
            movies = movies + Movie(title = newTitle.trim())
            newTitle = ""
        }
    }

    fun toggleWatched(id: String) {
        movies = movies.map {
            if (it.id == id) it.copy(isWatched = !it.isWatched) else it
        }
    }

    fun remove(id: String) {
        movies = movies.filterNot { it.id == id }
    }
}
