package com.example.swasthya.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.swasthya.viewmodel.AuthViewModel
import com.example.swasthya.ui.theme.SwasthyaTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

import com.example.swasthya.ui.theme.Canvas
import com.example.swasthya.ui.theme.Forest
import com.example.swasthya.ui.theme.ForestDark
import com.example.swasthya.ui.theme.Ink
import com.example.swasthya.ui.theme.Mint
import com.example.swasthya.ui.theme.Muted
import com.example.swasthya.ui.theme.White

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SwasthyaTheme {
                Surface(Modifier.fillMaxSize(), color = Canvas) {
                    val authViewModel: AuthViewModel = viewModel(factory = AuthViewModel.factory(applicationContext))
                    SwasthyaApp(authViewModel)
                }
            }
        }
    }
}

private enum class Destination(val label: String, val icon: ImageVector) {
    Home("Home", Icons.Default.Dashboard),
    Bmi("BMI", Icons.Default.MonitorWeight),
    Calories("Calories", Icons.Default.LocalFireDepartment),
}

@Composable
private fun AuthScreen(auth: AuthViewModel) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 24.dp, vertical = 36.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(Modifier.size(66.dp).background(Mint, CircleShape), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.FavoriteBorder, contentDescription = null, tint = Forest, modifier = Modifier.size(32.dp))
        }
        Text("swasthya", color = Ink, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("Your everyday wellness", color = Muted)
        Spacer(Modifier.height(4.dp))
        Card(colors = CardDefaults.cardColors(containerColor = White), shape = RoundedCornerShape(24.dp)) {
            Column(Modifier.fillMaxWidth().padding(22.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text(if (auth.isRegisterMode) "Create your account" else "Welcome back", color = Ink, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text(if (auth.isRegisterMode) "Start your Swasthya wellness space." else "Sign in to continue to your wellness space.", color = Muted)
                if (auth.isRegisterMode) {
                    OutlinedTextField(value = auth.name, onValueChange = auth::updateName, label = { Text("Full name") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                }
                OutlinedTextField(
                    value = auth.email,
                    onValueChange = auth::updateEmail,
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                )
                OutlinedTextField(
                    value = auth.password,
                    onValueChange = auth::updatePassword,
                    label = { Text("Password") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                )
                if (auth.isRegisterMode) {
                    OutlinedTextField(
                        value = auth.confirmPassword,
                        onValueChange = auth::updateConfirmPassword,
                        label = { Text("Confirm password") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    )
                }
                auth.message?.let { Text(it, color = Color(0xFFB3261E), style = MaterialTheme.typography.bodySmall) }
                Button(onClick = auth::submit, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Forest)) {
                    Text(if (auth.isRegisterMode) "Create account" else "Sign in")
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                    Text(if (auth.isRegisterMode) "Already registered?" else "New to Swasthya?", color = Muted)
                    TextButton(onClick = auth::toggleMode) { Text(if (auth.isRegisterMode) "Sign in" else "Create account", color = Forest) }
                }
            }
        }
        Text("Your account is stored on this device for this demo.", color = Muted, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun SwasthyaApp(auth: AuthViewModel) {
    if (!auth.isAuthenticated) {
        AuthScreen(auth)
        return
    }
    var selected by remember { mutableStateOf(Destination.Home) }
    Scaffold(
        containerColor = Canvas,
        topBar = { AppHeader(onLogout = { auth.logout() }) },
        bottomBar = {
            NavigationBar(containerColor = White) {
                Destination.entries.forEach { destination ->
                    NavigationBarItem(
                        selected = selected == destination,
                        onClick = { selected = destination },
                        icon = { Icon(destination.icon, contentDescription = null) },
                        label = { Text(destination.label) },
                        colors = androidx.compose.material3.NavigationBarItemDefaults.colors(
                            selectedIconColor = Forest,
                            selectedTextColor = Forest,
                            indicatorColor = Mint,
                        ),
                    )
                }
            }
        },
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState())) {
            when (selected) {
                Destination.Home -> HomeScreen(
                    openBmi = { selected = Destination.Bmi },
                    openCalories = { selected = Destination.Calories },
                )
                Destination.Bmi -> BmiScreen()
                Destination.Calories -> CaloriesScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppHeader(onLogout: () -> Unit) {
    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(38.dp).background(Mint, CircleShape),
                    contentAlignment = Alignment.Center,
                ) { Icon(Icons.Default.FavoriteBorder, contentDescription = null, tint = Forest) }
                Spacer(Modifier.width(10.dp))
                Column {
                    Text("swasthya", fontWeight = FontWeight.Bold, color = Ink)
                    Text("your everyday wellness", color = Muted, style = MaterialTheme.typography.labelSmall)
                }
                Spacer(Modifier.weight(1f))
                TextButton(onClick = onLogout) { Text("Sign out", color = Forest) }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Canvas),
    )
}

@Composable
private fun HomeScreen(openBmi: () -> Unit, openCalories: () -> Unit) {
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

@Composable
private fun BmiScreen() {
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

@Composable
private fun CaloriesScreen() {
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

@Composable
private fun NumberField(label: String, value: String, suffix: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        suffix = { Text(suffix, color = Muted) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Decimal),
    )
}

@Composable
private fun ScreenTitle(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Text(title, color = Ink, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted)
    }
}
