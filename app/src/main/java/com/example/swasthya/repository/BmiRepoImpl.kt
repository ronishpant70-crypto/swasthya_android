package com.example.swasthya.repository

import com.example.swasthya.model.BmiModel

class BmiRepoImpl : BmiRepo {
    override fun calculate(heightCm: Double, weightKg: Double): BmiModel? {
        if (heightCm !in 80.0..250.0 || weightKg !in 20.0..350.0) return null
        val heightMeters = heightCm / 100.0
        val bmi = weightKg / (heightMeters * heightMeters)
        val category = when {
            bmi < 18.5 -> "Below healthy range"
            bmi < 25.0 -> "Healthy range"
            bmi < 30.0 -> "Above healthy range"
            else -> "High BMI range"
        }
        return BmiModel(
            value = bmi,
            category = category,
            healthyMinKg = 18.5 * heightMeters * heightMeters,
            healthyMaxKg = 24.9 * heightMeters * heightMeters,
        )
    }
}
