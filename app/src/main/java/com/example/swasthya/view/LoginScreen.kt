package com.example.swasthya.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.swasthya.ui.theme.Forest
import com.example.swasthya.ui.theme.Ink
import com.example.swasthya.ui.theme.Muted
import com.example.swasthya.viewmodel.UserViewModel

@Composable
fun LoginScreen(user: UserViewModel, openRegistration: () -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 24.dp, vertical = 36.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(Icons.Default.FavoriteBorder, contentDescription = null, tint = Forest)
        Text("swasthya", color = Ink, fontWeight = FontWeight.Bold)
        Text("Your everyday wellness", color = Muted)
        Spacer(Modifier.height(4.dp))
        AuthCard(user, isRegistration = false, onSwitch = openRegistration)
        Text("Your account is stored on this device for this demo.", color = Muted)
    }
}
