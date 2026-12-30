package com.example.swasthya.repository

import android.content.Context
import android.util.Base64
import com.example.swasthya.model.CalorieModel
import com.example.swasthya.model.MealModel
import java.time.LocalDate

class CalorieRepoImpl(context: Context) : CalorieRepo {
    private val prefs = context.getSharedPreferences("swasthya_calorie_log", Context.MODE_PRIVATE)
    private val dayKey = LocalDate.now().toString()

    override fun loadToday(): CalorieModel = CalorieModel(
        dailyGoal = prefs.getInt("goal", 2000),
        meals = readMeals(),
    )

    override fun saveGoal(goal: Int): CalorieModel {
        prefs.edit().putInt("goal", goal.coerceIn(0, 100_000)).apply()
        return loadToday()
    }

    override fun addMeal(meal: MealModel): CalorieModel {
        saveMeals(readMeals() + meal)
        return loadToday()
    }

    override fun removeMeal(index: Int): CalorieModel {
        val updated = readMeals().filterIndexed { itemIndex, _ -> itemIndex != index }
        saveMeals(updated)
        return loadToday()
    }

    private fun readMeals(): List<MealModel> = prefs.getString("meals_$dayKey", "")
        .orEmpty()
        .lineSequence()
        .mapNotNull { row ->
            val parts = row.split('|', limit = 2)
            if (parts.size != 2) return@mapNotNull null
            val calories = parts[1].toIntOrNull() ?: return@mapNotNull null
            val name = runCatching { String(Base64.decode(parts[0], Base64.NO_WRAP), Charsets.UTF_8) }.getOrNull()
                ?: return@mapNotNull null
            MealModel(name, calories)
        }
        .toList()

    private fun saveMeals(meals: List<MealModel>) {
        val encoded = meals.joinToString("\n") { meal ->
            "${Base64.encodeToString(meal.name.toByteArray(Charsets.UTF_8), Base64.NO_WRAP)}|${meal.calories}"
        }
        prefs.edit().putString("meals_$dayKey", encoded).apply()
    }
}
