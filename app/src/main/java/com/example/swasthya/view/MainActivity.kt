package com.example.swasthya.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.swasthya.ui.theme.Canvas
import com.example.swasthya.ui.theme.SwasthyaTheme
import com.example.swasthya.viewmodel.UserViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SwasthyaTheme {
                Surface(Modifier.fillMaxSize(), color = Canvas) {
                    val user: UserViewModel = viewModel(factory = UserViewModel.factory(applicationContext))
                    DashboardScreen(user)
                }
            }
        }
    }
}
