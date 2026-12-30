package com.example.swasthya.viewmodel

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.swasthya.model.CalorieModel
import com.example.swasthya.model.MealModel
import com.example.swasthya.repository.CalorieRepo
import com.example.swasthya.repository.CalorieRepoImpl

class CalorieViewModel(private val repository: CalorieRepo) : ViewModel() {
    var day by mutableStateOf(repository.loadToday())
        private set
    var goalText by mutableStateOf(day.dailyGoal.toString())
        private set
    var mealName by mutableStateOf("")
        private set
    var calorieText by mutableStateOf("")
        private set
    var error by mutableStateOf<String?>(null)
        private set

    fun updateMealName(value: String) { mealName = value.take(60) }
    fun updateCalories(value: String) { calorieText = value.filter(Char::isDigit).take(6) }

    fun updateGoal(value: String) {
        val digits = value.filter(Char::isDigit).take(6)
        goalText = digits
        day = digits.toIntOrNull()?.let(repository::saveGoal) ?: day
    }

    fun addMeal() {
        val calories = calorieText.toIntOrNull()
        if (mealName.isBlank() || calories == null || calories !in 1..10000) {
            error = "Add a food name and calories from 1 to 10,000."
            return
        }
        day = repository.addMeal(MealModel(mealName.trim(), calories))
        mealName = ""
        calorieText = ""
        error = null
    }

    fun removeMeal(index: Int) { day = repository.removeMeal(index) }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                require(modelClass.isAssignableFrom(CalorieViewModel::class.java))
                return CalorieViewModel(CalorieRepoImpl(context.applicationContext)) as T
            }
        }
    }
}
