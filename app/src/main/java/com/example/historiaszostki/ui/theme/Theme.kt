package com.example.historiaszostki.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val HistoriaDarkColors = darkColorScheme(
    primary = Gold,
    onPrimary = NightBlue,
    secondary = MutedBlue,
    background = NightBlue,
    surface = CardBlue,
    onSurface = Cream,
    onBackground = Cream
)

@Composable
fun HistoriaSzostkiTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = HistoriaDarkColors,
        typography = Typography,
        content = content
    )
}
