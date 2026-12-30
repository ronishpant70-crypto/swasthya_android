package com.example.swasthya.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.swasthya.ui.theme.*
import com.example.swasthya.viewmodel.BmiViewModel

@Composable
fun BmiScreen() {
    val bmiViewModel: BmiViewModel = viewModel()
    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ScreenTitle("BMI calculator", "An adult screening estimate based on height and weight.")
        Card(colors = CardDefaults.cardColors(containerColor = White), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                NumberField("Height", bmiViewModel.heightText, "cm", bmiViewModel::updateHeight)
                NumberField("Weight", bmiViewModel.weightText, "kg", bmiViewModel::updateWeight)
                bmiViewModel.error?.let { Text(it, color = Color(0xFFB3261E), style = MaterialTheme.typography.bodySmall) }
                Button(
                    onClick = bmiViewModel::calculate,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Forest),
                ) { Text("Calculate BMI") }
            }
        }
        bmiViewModel.result?.let { result ->
            Card(colors = CardDefaults.cardColors(containerColor = Mint), shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("YOUR RESULT", color = Forest, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                    Text(String.format("%.1f", result.value), color = Ink, style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
                    Text(result.category, color = ForestDark, fontWeight = FontWeight.SemiBold)
                    Text("Healthy weight range at your height: ${String.format("%.1f", result.healthyMinKg)}–${String.format("%.1f", result.healthyMaxKg)} kg", color = Ink)
                    Text("BMI is a screening measure and does not assess body composition. For adults only.", color = Muted, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
        Text("BMI = weight (kg) ÷ height (m)²", color = Muted, style = MaterialTheme.typography.bodySmall)
    }
}
