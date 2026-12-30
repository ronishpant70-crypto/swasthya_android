package com.example.swasthya.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.platform.LocalContext
import com.example.swasthya.ui.theme.Forest
import com.example.swasthya.ui.theme.ForestDark
import com.example.swasthya.ui.theme.Ink
import com.example.swasthya.ui.theme.Muted
import com.example.swasthya.ui.theme.White
import com.example.swasthya.viewmodel.CalorieViewModel

@Composable
fun CaloriesScreen() {
    val context = LocalContext.current
    val calorieViewModel: CalorieViewModel = viewModel(factory = CalorieViewModel.factory(context.applicationContext))
    val day = calorieViewModel.day
    val remaining = day.remainingCalories

    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ScreenTitle("Calorie tracker", "Keep a simple log for today. Your entries stay on this device.")
        Card(colors = CardDefaults.cardColors(containerColor = ForestDark), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("TODAY’S INTAKE", color = Color(0xFFBEE8D7), style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                Text("${day.totalCalories} kcal", color = White, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
                Text(if (remaining >= 0) "$remaining kcal remaining" else "${-remaining} kcal over your goal", color = Color(0xFFE1F1EA))
            }
        }
        Card(colors = CardDefaults.cardColors(containerColor = White), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Daily goal", color = Ink, fontWeight = FontWeight.SemiBold)
                NumberField("Calories", calorieViewModel.goalText, "kcal", calorieViewModel::updateGoal)
                Text("Food and calorie needs vary. Treat the goal as a general guide.", color = Muted, style = MaterialTheme.typography.bodySmall)
            }
        }
        Card(colors = CardDefaults.cardColors(containerColor = White), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Add food", color = Ink, fontWeight = FontWeight.SemiBold)
                OutlinedTextField(
                    value = calorieViewModel.mealName,
                    onValueChange = calorieViewModel::updateMealName,
                    label = { Text("Food or meal") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                )
                NumberField("Calories", calorieViewModel.calorieText, "kcal", calorieViewModel::updateCalories)
                calorieViewModel.error?.let { Text(it, color = Color(0xFFB3261E), style = MaterialTheme.typography.bodySmall) }
                Button(onClick = calorieViewModel::addMeal, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Forest)) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Add to today")
                }
            }
        }
        Text("Today’s food", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Ink)
        if (day.meals.isEmpty()) {
            Text("Your food log is empty. Add a meal to get started.", color = Muted)
        } else {
            day.meals.forEachIndexed { index, meal ->
                Card(colors = CardDefaults.cardColors(containerColor = White), shape = RoundedCornerShape(16.dp)) {
                    Row(Modifier.fillMaxWidth().padding(start = 16.dp, end = 8.dp, top = 8.dp, bottom = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(meal.name, color = Ink, fontWeight = FontWeight.Medium)
                            Text("${meal.calories} kcal", color = Muted, style = MaterialTheme.typography.bodySmall)
                        }
                        TextButton(onClick = { calorieViewModel.removeMeal(index) }) { Text("Remove", color = Forest) }
                    }
                }
            }
        }
        Text("Calorie counts are estimates and are not medical advice.", color = Muted, style = MaterialTheme.typography.bodySmall)
    }
}
