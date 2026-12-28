package com.servicioelectricista.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.readonly
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Regla: leer MaterialTheme.colorScheme fuera de callbacks (onClick, items).
private val DarkColorScheme = darkColorScheme(
    primary = ElectricistaYellow,
    secondary = Color(0xFF03A9F4),
    background = ElectricistaDark,
    surface = Color(0xFF111827)
)

private val LightColorScheme = lightColorScheme(
    primary = ElectricistaYellow,
    secondary = Color(0xFF03A9F4),
    background = ElectricistaSurface,
    surface = Color.White
)

@Composable
fun ServicioElectricistaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}

@Composable
fun ElectricistaSurface(content: @Composable () -> Unit) {
    // colorScheme leído fuera de callbacks, aquí en la composición.
    val color = MaterialTheme.colorScheme.surface
    androidx.compose.foundation.background.Background(color = color) {
        content()
    }
}
