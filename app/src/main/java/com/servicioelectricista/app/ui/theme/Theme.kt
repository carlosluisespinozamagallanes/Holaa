package com.servicioelectricista.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DarkColorScheme: ColorScheme = darkColorScheme(
    primary = ElectricistaYellow,
    onPrimary = OnPrimaryDark,
    primaryContainer = PrimaryContainerDark,
    onPrimaryContainer = OnPrimaryContainerDark,
    secondary = Color(0xFF94A3B8),
    onSecondary = ElectricistaDark,
    secondaryContainer = SurfaceVariantDark,
    onSecondaryContainer = Color(0xFFE2E8F0),
    tertiary = Success,
    onTertiary = ElectricistaDark,
    background = Color(0xFF0F172A),
    onBackground = Color(0xFFF1F5F9),
    surface = Color(0xFF111827),
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = Color(0xFFCBD5E1),
    outline = OutlineDark,
    error = Color(0xFFF87171),
    onError = ElectricistaDark
)

private val LightColorScheme: ColorScheme = lightColorScheme(
    primary = ElectricistaYellow,
    onPrimary = OnPrimaryDark,
    primaryContainer = PrimaryContainerLight,
    onPrimaryContainer = OnPrimaryContainerLight,
    secondary = Color(0xFF475569),
    onSecondary = Color.White,
    secondaryContainer = SurfaceVariantLight,
    onSecondaryContainer = ElectricistaDark,
    tertiary = Success,
    onTertiary = Color.White,
    background = ElectricistaSurface,
    onBackground = ElectricistaDark,
    surface = Color.White,
    onSurface = ElectricistaDark,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = Color(0xFF64748B),
    outline = OutlineLight,
    error = Error,
    onError = Color.White
)

private val ElectricistaShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp)
)

@Composable
fun ServicioElectricistaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = ElectricistaTypography,
        shapes = ElectricistaShapes,
        content = content
    )
}

@Composable
fun ElectricistaSurface(content: @Composable () -> Unit) {
    // colorScheme leído fuera de callbacks, aquí en la composición.
    val color = MaterialTheme.colorScheme.surface
    Surface(color = color) {
        content()
    }
}
