package com.example.bmiviewmodel.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class BmiViewModel: ViewModel() {
    var weightInput by mutableStateOf("")
    var heightInput by mutableStateOf("")

    private val weight: Int
        get() {
            return weightInput.toIntOrNull()?: 0
        }
    private val height: Float
        get() {
            return (heightInput.toFloatOrNull()?.div(100)) ?: 0.0f
        }

    val bmi: String?
        get() {
            val countedBmi: Float = if (weight > 0 && height > 0) weight / (height * height) else 0.0f
            val formatter = DecimalFormat("0.00")

            return formatter.format(countedBmi)
        }

}