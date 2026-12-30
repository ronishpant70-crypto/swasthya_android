package com.example.swasthya.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.swasthya.ui.theme.Canvas
import com.example.swasthya.ui.theme.Forest
import com.example.swasthya.ui.theme.Ink
import com.example.swasthya.ui.theme.Mint
import com.example.swasthya.ui.theme.Muted
import com.example.swasthya.ui.theme.White
import com.example.swasthya.viewmodel.UserViewModel

private enum class Destination(val label: String, val icon: ImageVector) {
    Home("Home", Icons.Default.Dashboard),
    Bmi("BMI", Icons.Default.MonitorWeight),
    Calories("Calories", Icons.Default.LocalFireDepartment),
}

@Composable
fun DashboardScreen(user: UserViewModel) {
    if (!user.isAuthenticated) {
        if (user.isRegisterMode) RegistrationScreen(user, openLogin = user::toggleMode)
        else LoginScreen(user, openRegistration = user::toggleMode)
        return
    }
    var selected by remember { mutableStateOf(Destination.Home) }
    Scaffold(
        containerColor = Canvas,
        topBar = { DashboardHeader(onLogout = user::logout) },
        bottomBar = {
            NavigationBar(containerColor = White) {
                Destination.entries.forEach { destination ->
                    NavigationBarItem(
                        selected = selected == destination,
                        onClick = { selected = destination },
                        icon = { Icon(destination.icon, contentDescription = null) },
                        label = { Text(destination.label) },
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
private fun DashboardHeader(onLogout: () -> Unit) {
    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(38.dp).background(Mint, CircleShape), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.FavoriteBorder, contentDescription = null, tint = Forest)
                }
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
