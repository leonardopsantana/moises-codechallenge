package com.onepercentbetter.core.ui.resources

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme

@Suppress("MagicNumber")
object Colors {
    // Primitive Colors (Definitions)
    internal val OceanBlue = Color(0xFF006C84)
    internal val OceanBlueLight = Color(0xFF6ED0EA)

    internal val Sand = Color(0xFFEAD8B1)
    internal val DarkSand = Color(0xFF3E3624)

    internal val MidnightBlue = Color(0xFF0D1B21)
    internal val SoftWhite = Color(0xFFF7F9FA)
    internal val SlateGray = Color(0xFF526068)
    internal val LightSlate = Color(0xFFC0CCD4)

    // Light Theme
    val LightColors = lightColorScheme(
        primary = OceanBlue,
        onPrimary = Color.White,
        secondary = DarkSand,
        onSecondary = Color.White,
        background = SoftWhite,
        onBackground = MidnightBlue,
        surface = Color.White,
        onSurface = MidnightBlue,
        onSurfaceVariant = SlateGray,
    )

    // Dark Theme
    val DarkColors = darkColorScheme(
        primary = OceanBlueLight,
        onPrimary = MidnightBlue,
        secondary = Sand,
        onSecondary = MidnightBlue,
        background = MidnightBlue,
        onBackground = SoftWhite,
        surface = Color(0xFF16242B), // Slightly lighter than background
        onSurface = SoftWhite,
        onSurfaceVariant = LightSlate,
    )
}
