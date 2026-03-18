package com.example.mylifemyrules.presentation.screens.nutrition

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.*
import java.util.*
import java.time.LocalDate

data class FoodEntry(
    val name: String,
    val calories: Int,
    val date: LocalDate = LocalDate.now(), // ⬅️ дата при добавлении
    val id: String = UUID.randomUUID().toString()
)

class NutritionViewModel : ViewModel() {

    var foodName by mutableStateOf("")
    var calorieInput by mutableStateOf("")
    var foodList by mutableStateOf(listOf<FoodEntry>())
    var selectedDate by mutableStateOf(LocalDate.now()) // ⬅️ выбранная дата

    val dailyGoal = 2000

    val foodForSelectedDate: List<FoodEntry>
        get() = foodList.filter { it.date == selectedDate }

    val dailyCalories: Int
        get() = foodForSelectedDate.sumOf { it.calories }

    val dailyProgress: Float
        get() = (dailyCalories / dailyGoal.toFloat()).coerceIn(0f, 1f)

    val exceededToday: Boolean
        get() = dailyCalories > dailyGoal

    fun addFood() {
        val name = foodName.trim()
        val calories = calorieInput.toIntOrNull()
        if (name.isNotEmpty() && calories != null && calories > 0) {
            foodList = foodList + FoodEntry(name, calories, selectedDate)
            foodName = ""
            calorieInput = ""
        }
    }

    fun removeFood(id: String) {
        foodList = foodList.filterNot { it.id == id }
    }

    fun goToPreviousDay() {
        selectedDate = selectedDate.minusDays(1)
    }

    fun goToNextDay() {
        selectedDate = selectedDate.plusDays(1)
    }
}
