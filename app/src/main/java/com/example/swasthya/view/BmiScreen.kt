package com.example.swasthya.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.swasthya.ui.theme.*

@Composable
fun BmiScreen() {
    var height by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var bmi by remember { mutableStateOf<Double?>(null) }
    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ScreenTitle("BMI calculator", "An adult screening estimate based on height and weight.")
        Card(colors = CardDefaults.cardColors(containerColor = White), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                NumberField("Height", height, "cm") { height = it }
                NumberField("Weight", weight, "kg") { weight = it }
                error?.let { Text(it, color = Color(0xFFB3261E), style = MaterialTheme.typography.bodySmall) }
                Button(
                    onClick = {
                        val h = height.toDoubleOrNull()
                        val w = weight.toDoubleOrNull()
                        if (h == null || w == null || h !in 80.0..250.0 || w !in 20.0..350.0) {
                            error = "Enter a height from 80–250 cm and weight from 20–350 kg."
                            bmi = null
                        } else {
                            bmi = w / ((h / 100.0) * (h / 100.0))
                            error = null
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Forest),
                ) { Text("Calculate BMI") }
            }
        }
        bmi?.let { result ->
            val category = when {
                result < 18.5 -> "Below healthy range"
                result < 25.0 -> "Healthy range"
                result < 30.0 -> "Above healthy range"
                else -> "High BMI range"
            }
            val h = (height.toDoubleOrNull() ?: 0.0) / 100.0
            val minWeight = 18.5 * h * h
            val maxWeight = 24.9 * h * h
            Card(colors = CardDefaults.cardColors(containerColor = Mint), shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("YOUR RESULT", color = Forest, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                    Text(String.format("%.1f", result), color = Ink, style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
                    Text(category, color = ForestDark, fontWeight = FontWeight.SemiBold)
                    Text("Healthy weight range at your height: ${String.format("%.1f", minWeight)}–${String.format("%.1f", maxWeight)} kg", color = Ink)
                    Text("BMI is a screening measure and does not assess body composition. For adults only.", color = Muted, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
        Text("BMI = weight (kg) ÷ height (m)²", color = Muted, style = MaterialTheme.typography.bodySmall)
    }
}
