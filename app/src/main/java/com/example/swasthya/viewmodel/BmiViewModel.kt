package com.example.swasthya.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.swasthya.repository.BmiRepo
import com.example.swasthya.repository.BmiRepoImpl

class BmiViewModel(private val repository: BmiRepo = BmiRepoImpl()) : ViewModel() {
    var heightText by mutableStateOf("")
        private set
    var weightText by mutableStateOf("")
        private set
    var error by mutableStateOf<String?>(null)
        private set
    var result by mutableStateOf<com.example.swasthya.model.BmiModel?>(null)
        private set

    fun updateHeight(value: String) { heightText = value }
    fun updateWeight(value: String) { weightText = value }

    fun calculate() {
        val height = heightText.toDoubleOrNull()
        val weight = weightText.toDoubleOrNull()
        if (height == null || weight == null) {
            result = null
            error = "Enter your height and weight."
            return
        }
        result = repository.calculate(height, weight)
        error = if (result == null) "Enter a height from 80–250 cm and weight from 20–350 kg." else null
    }
}
