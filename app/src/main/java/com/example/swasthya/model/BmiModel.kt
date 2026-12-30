package com.example.swasthya.model

data class BmiModel(
    val value: Double,
    val category: String,
    val healthyMinKg: Double,
    val healthyMaxKg: Double,
)
