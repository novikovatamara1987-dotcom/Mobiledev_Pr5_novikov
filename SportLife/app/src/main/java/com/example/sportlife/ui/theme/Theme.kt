package com.example.sportlife.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val SportNavy = Color(0xFF12323B)
private val SportLime = Color(0xFFDDF56B)
private val LightBackground = Color(0xFFF4F6F3)
private val DarkBackground = Color(0xFF101B1E)

private val LightColors = lightColorScheme(
    primary = SportNavy,
    onPrimary = Color.White,
    secondary = SportLime,
    onSecondary = SportNavy,
    background = LightBackground,
    onBackground = Color(0xFF182326),
    surface = Color.White,
    onSurface = Color(0xFF182326),
    primaryContainer = Color(0xFFD9E8E8),
    onPrimaryContainer = SportNavy,
    secondaryContainer = Color(0xFFECF7C4),
    onSecondaryContainer = SportNavy
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFB9D6D7),
    onPrimary = Color(0xFF12323B),
    secondary = SportLime,
    onSecondary = SportNavy,
    background = DarkBackground,
    onBackground = Color(0xFFE6EEEE),
    surface = Color(0xFF1B292D),
    onSurface = Color(0xFFE6EEEE),
    primaryContainer = Color(0xFF29464C),
    onPrimaryContainer = Color(0xFFE6EEEE),
    secondaryContainer = Color(0xFF3A4720),
    onSecondaryContainer = Color(0xFFF0F8D7)
)

@Composable
fun SportLifeTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (darkTheme) DarkColors else LightColors, content = content)
}
