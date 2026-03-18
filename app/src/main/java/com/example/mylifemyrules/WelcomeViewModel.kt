package com.example.mylifemyrules.presentation.screens.welcome

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class WelcomeViewModel : ViewModel() {
    var isLoading by mutableStateOf(true)
        private set

    init {
        viewModelScope.launch {
            delay(2000) // Имитируем загрузку
            isLoading = false
        }
    }
}
