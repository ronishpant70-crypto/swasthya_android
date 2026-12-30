package com.example.swasthya.model

data class MealModel(
    val name: String,
    val calories: Int,
)

data class CalorieModel(
    val dailyGoal: Int,
    val meals: List<MealModel>,
) {
    val totalCalories: Int get() = meals.sumOf(MealModel::calories)
    val remainingCalories: Int get() = dailyGoal - totalCalories
}
