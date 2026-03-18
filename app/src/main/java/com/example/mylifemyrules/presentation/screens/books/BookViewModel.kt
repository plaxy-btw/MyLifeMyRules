package com.example.mylifemyrules.presentation.screens.books

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.mylifemyrules.domain.model.Book

class BookViewModel : ViewModel() {
    var books by mutableStateOf(listOf<Book>())
    var newTitle by mutableStateOf("")

    fun addBook() {
        if (newTitle.isNotBlank()) {
            books = books + Book(title = newTitle.trim())
            newTitle = ""
        }
    }

    fun toggleRead(id: String) {
        books = books.map {
            if (it.id == id) it.copy(isRead = !it.isRead) else it
        }
    }

    fun remove(id: String) {
        books = books.filterNot { it.id == id }
    }
}
