package com.example.swasthya.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.swasthya.ui.theme.*

@Composable
fun HomeScreen(openBmi: () -> Unit, openCalories: () -> Unit) {
    Column(Modifier.padding(horizontal = 20.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        Text("A little better,\none day at a time.", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = Ink)
        Text("Simple tools to understand your health and build steady habits.", color = Muted)
        Card(colors = CardDefaults.cardColors(containerColor = ForestDark), shape = RoundedCornerShape(24.dp)) {
            Column(Modifier.fillMaxWidth().padding(22.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text("YOUR WELLNESS SPACE", color = Color(0xFFBEE8D7), style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
                Text("Small steps add up.", color = White, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text("Check your BMI or keep a simple daily calorie log.", color = Color(0xFFE1F1EA))
                Button(onClick = openBmi, colors = ButtonDefaults.buttonColors(containerColor = White, contentColor = ForestDark)) {
                    Text("Get started")
                }
            }
        }
        Text("Your tools", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Ink)
        FeatureCard("BMI calculator", "See your BMI category and healthy weight range.", Icons.Default.MonitorWeight, openBmi)
        FeatureCard("Calorie tracker", "Set a daily goal and add what you eat.", Icons.Default.LocalFireDepartment, openCalories)
        Text("Swasthya provides general estimates, not a medical diagnosis.", color = Muted, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(bottom = 12.dp))
    }
}

@Composable
private fun FeatureCard(title: String, description: String, icon: ImageVector, onClick: () -> Unit) {
    Card(
        modifier = Modifier.clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = White),
        shape = RoundedCornerShape(20.dp),
    ) {
        Row(Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(46.dp).background(Mint, RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = null, tint = Forest)
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, color = Ink, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(4.dp))
                Text(description, color = Muted, style = MaterialTheme.typography.bodySmall)
            }
            Text("›", color = Forest, style = MaterialTheme.typography.headlineSmall)
        }
    }
}
