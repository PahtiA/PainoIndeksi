package com.example.painoindeksi


import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {

    var height by mutableStateOf("")
    var weight by mutableStateOf("")

    val bmi: Double
        get() {
            val h = height.toDoubleOrNull()
            val w = weight.toDoubleOrNull()
            return if (h != null && w != null && h > 0) {
                w / (h * h)
            } else {
                0.0
            }
        }
}
