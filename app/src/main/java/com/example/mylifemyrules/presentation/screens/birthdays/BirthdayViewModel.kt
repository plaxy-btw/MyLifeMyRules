package com.example.mylifemyrules.presentation.screens.birthdays

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.mylifemyrules.domain.model.Birthday
import java.time.LocalDate

class BirthdayViewModel : ViewModel() {
    var birthdays by mutableStateOf(listOf<Birthday>())
    var newName by mutableStateOf("")
    var newDate by mutableStateOf(LocalDate.now())

    fun addBirthday() {
        if (newName.isNotBlank()) {
            birthdays = birthdays + Birthday(name = newName.trim(), date = newDate)
            newName = ""
            newDate = LocalDate.now()
        }
    }

    fun deleteBirthday(id: String) {
        birthdays = birthdays.filterNot { it.id == id }
    }

    val upcoming: List<Birthday>
        get() = birthdays.sortedBy { it.date.withYear(LocalDate.now().year) }
}
