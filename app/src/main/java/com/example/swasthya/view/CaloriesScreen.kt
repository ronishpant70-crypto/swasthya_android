package com.example.swasthya.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.swasthya.ui.theme.*

@Composable
fun CaloriesScreen() {
    val context = androidx.compose.ui.platform.LocalContext.current
    val prefs = remember { context.getSharedPreferences("swasthya_calorie_log", 0) }
    val todayKey = remember { java.time.LocalDate.now().toString() }
    var goalText by remember { mutableStateOf(prefs.getInt("goal", 2000).toString()) }
    var mealName by remember { mutableStateOf("") }
    var caloriesText by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var meals by remember {
        val saved = prefs.getString("meals_$todayKey", "")?.takeIf { it.isNotBlank() }
        mutableStateOf<List<Pair<String, Int>>>(saved?.split("\n")?.mapNotNull { row ->
            val parts = row.split("|", limit = 2)
            if (parts.size == 2) parts[0] to (parts[1].toIntOrNull() ?: 0) else null
        } ?: emptyList())
    }
    val goal = goalText.toIntOrNull()?.coerceAtLeast(0) ?: 0
    val total = meals.sumOf { it.second }
    val remaining = goal - total

    fun saveMeals(updated: List<Pair<String, Int>>) {
        meals = updated
        prefs.edit().putString("meals_$todayKey", updated.joinToString("\n") { "${it.first}|${it.second}" }).apply()
    }

    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ScreenTitle("Calorie tracker", "Keep a simple log for today. Your entries stay on this device.")
        Card(colors = CardDefaults.cardColors(containerColor = ForestDark), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("TODAY’S INTAKE", color = Color(0xFFBEE8D7), style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                Text("$total kcal", color = White, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
                Text(if (remaining >= 0) "$remaining kcal remaining" else "${-remaining} kcal over your goal", color = Color(0xFFE1F1EA))
            }
        }
        Card(colors = CardDefaults.cardColors(containerColor = White), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Daily goal", color = Ink, fontWeight = FontWeight.SemiBold)
                NumberField("Calories", goalText, "kcal") {
                    goalText = it.filter(Char::isDigit).take(5)
                    goalText.toIntOrNull()?.let { value -> prefs.edit().putInt("goal", value).apply() }
                }
                Text("Food and calorie needs vary. Treat the goal as a general guide.", color = Muted, style = MaterialTheme.typography.bodySmall)
            }
        }
        Card(colors = CardDefaults.cardColors(containerColor = White), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Add food", color = Ink, fontWeight = FontWeight.SemiBold)
                OutlinedTextField(value = mealName, onValueChange = { mealName = it.take(60) }, label = { Text("Food or meal") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                NumberField("Calories", caloriesText, "kcal") { caloriesText = it.filter(Char::isDigit).take(5) }
                error?.let { Text(it, color = Color(0xFFB3261E), style = MaterialTheme.typography.bodySmall) }
                Button(
                    onClick = {
                        val kcal = caloriesText.toIntOrNull()
                        if (mealName.isBlank() || kcal == null || kcal !in 1..10000) {
                            error = "Add a food name and calories from 1 to 10,000."
                        } else {
                            saveMeals(meals + (mealName.trim() to kcal))
                            mealName = ""
                            caloriesText = ""
                            error = null
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Forest),
                ) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Add to today")
                }
            }
        }
        Text("Today’s food", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Ink)
        if (meals.isEmpty()) {
            Text("Your food log is empty. Add a meal to get started.", color = Muted)
        } else {
            meals.forEachIndexed { index, meal ->
                Card(colors = CardDefaults.cardColors(containerColor = White), shape = RoundedCornerShape(16.dp)) {
                    Row(Modifier.fillMaxWidth().padding(start = 16.dp, end = 8.dp, top = 8.dp, bottom = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(meal.first, color = Ink, fontWeight = FontWeight.Medium)
                            Text("${meal.second} kcal", color = Muted, style = MaterialTheme.typography.bodySmall)
                        }
                        TextButton(onClick = { saveMeals(meals.filterIndexed { i, _ -> i != index }) }) { Text("Remove", color = Forest) }
                    }
                }
            }
        }
        Text("Calorie counts are estimates and are not medical advice.", color = Muted, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(bottom = 12.dp))
    }
}
