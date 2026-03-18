package com.plaxy.mylifemyrules.presentation.screens.bmi

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class BMIViewModel : ViewModel() {

    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")
    var resultText by mutableStateOf("")

    fun calculateBMI() {
        val height = heightInput.toFloatOrNull()
        val weight = weightInput.toFloatOrNull()

        resultText = if (height != null && weight != null && height > 0f) {
            val bmi = weight / ((height / 100) * (height / 100))
            val category = when {
                bmi < 18.5 -> "Недостаточный вес"
                bmi < 25 -> "Норма"
                bmi < 30 -> "Избыточный вес"
                else -> "Ожирение"
            }
            "ИМТ: %.1f — %s".format(bmi, category)
        } else {
            "Введите корректные данные"
        }
    }
}
