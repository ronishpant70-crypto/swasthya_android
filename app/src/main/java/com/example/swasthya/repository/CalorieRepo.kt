package com.example.swasthya.repository

import com.example.swasthya.model.CalorieModel
import com.example.swasthya.model.MealModel

interface CalorieRepo {
    fun loadToday(): CalorieModel
    fun saveGoal(goal: Int): CalorieModel
    fun addMeal(meal: MealModel): CalorieModel
    fun removeMeal(index: Int): CalorieModel
}
