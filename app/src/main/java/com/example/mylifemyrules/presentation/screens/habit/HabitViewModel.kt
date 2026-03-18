package com.example.mylifemyrules.presentation.screens.habit

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.mylifemyrules.domain.model.Habit

class HabitViewModel : ViewModel() {
    var habits by mutableStateOf(
        listOf(
            Habit(name = "Чтение"),
            Habit(name = "Зарядка"),
            Habit(name = "Медитация")
        )
    )

    var newHabitName by mutableStateOf("")

    fun addHabit() {
        if (newHabitName.isNotBlank()) {
            habits = habits + Habit(name = newHabitName.trim())
            newHabitName = ""
        }
    }

    fun toggleHabit(id: String) {
        habits = habits.map {
            if (it.id == id) it.copy(isDone = !it.isDone) else it
        }
    }

    fun deleteHabit(id: String) {
        habits = habits.filterNot { it.id == id }
    }

    val progress: Float
        get() = if (habits.isEmpty()) 0f
        else habits.count { it.isDone } / habits.size.toFloat()

    val progressText: String
        get() = "${habits.count { it.isDone }} из ${habits.size} выполнено"
}
