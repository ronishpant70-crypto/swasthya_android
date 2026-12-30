package com.example.swasthya.repository

import com.example.swasthya.model.BmiModel

interface BmiRepo {
    fun calculate(heightCm: Double, weightKg: Double): BmiModel?
}
