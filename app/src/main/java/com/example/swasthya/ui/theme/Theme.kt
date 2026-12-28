package com.example.swasthya.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = Forest,
    onPrimary = White,
    secondary = ForestDark,
    tertiary = Mint,
    background = Canvas,
    surface = White,
    onSurface = Ink,
)

private val DarkColors = darkColorScheme(
    primary = ColorTokens.Mint,
    secondary = ColorTokens.Forest,
    background = ColorTokens.Ink,
    surface = ColorTokens.ForestDark,
)

@Composable
fun SwasthyaTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = LightColors, typography = SwasthyaTypography, content = content)
}

private object ColorTokens {
    val Mint = androidx.compose.ui.graphics.Color(0xFFE5F5EF)
    val Forest = androidx.compose.ui.graphics.Color(0xFF087E68)
    val Ink = androidx.compose.ui.graphics.Color(0xFF17332D)
    val ForestDark = androidx.compose.ui.graphics.Color(0xFF075B4F)
}
