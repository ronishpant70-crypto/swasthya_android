package com.example.swasthya.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import com.example.swasthya.ui.theme.Forest
import com.example.swasthya.ui.theme.Ink
import com.example.swasthya.ui.theme.Muted
import com.example.swasthya.ui.theme.White
import com.example.swasthya.viewmodel.UserViewModel

@Composable
internal fun AuthForm(user: UserViewModel, isRegistration: Boolean, onSwitch: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text(
            if (isRegistration) "Create your account" else "Welcome back",
            color = Ink,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
        )
        Text(
            if (isRegistration) "Start your Swasthya wellness space." else "Sign in to continue to your wellness space.",
            color = Muted,
        )
        if (isRegistration) {
            OutlinedTextField(value = user.name, onValueChange = user::updateName, label = { Text("Full name") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        }
        OutlinedTextField(
            value = user.email,
            onValueChange = user::updateEmail,
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        )
        PasswordField("Password", user.password, user::updatePassword)
        if (isRegistration) PasswordField("Confirm password", user.confirmPassword, user::updateConfirmPassword)
        user.message?.let { Text(it, color = Color(0xFFB3261E), style = MaterialTheme.typography.bodySmall) }
        Button(onClick = user::submit, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Forest)) {
            Text(if (isRegistration) "Create account" else "Sign in")
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
            Text(if (isRegistration) "Already registered?" else "New to Swasthya?", color = Muted)
            TextButton(onClick = onSwitch) { Text(if (isRegistration) "Sign in" else "Create account", color = Forest) }
        }
    }
}

@Composable
private fun PasswordField(label: String, value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
    )
}

@Composable
internal fun AuthCard(user: UserViewModel, isRegistration: Boolean, onSwitch: () -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = White), shape = RoundedCornerShape(24.dp)) {
        Column(Modifier.fillMaxWidth().padding(22.dp)) { AuthForm(user, isRegistration, onSwitch) }
    }
}
