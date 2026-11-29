package com.noclash.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.unit.sp

// NO CLASH design palette (proposed, per UI/UX spec v1.0).
// Background #10101B, Primary #8B5CF6, Gold #F5C451, Danger #EF4444, etc.
private val darkColors = darkColorScheme(
    background = 0xFF10101B.toColor(),
    surface = 0xFF1C1C30.toColor(),
    primary = 0xFF8B5CF6.toColor(),
    onPrimary = 0xFFFFFFFF.toColor(),
    primaryContainer = 0xFFA78BFA.toColor(),
    error = 0xFFEF4444.toColor(),
    onError = 0xFFFFFFFF.toColor(),
    surfaceContainerHighest = 0xFF30304A.toColor(),
)

private val lightColors = lightColorScheme(
    background = 0xFFFFFFFF.toColor(),
    surface = 0xFF1C1C30.toColor(),
    primary = 0xFF8B5CF6.toColor(),
    onPrimary = 0xFFFFFFFF.toColor(),
    primaryContainer = 0xFFA78BFA.toColor(),
    error = 0xFFEF4444.toColor(),
    onError = 0xFFFFFFFF.toColor(),
    surfaceContainerHighest = 0xFF30304A.toColor(),
)

@Composable
fun NoClashTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) darkColors else lightColors
    val context = LocalContext.current
    SideEffect {
        (context as? android.app.Activity)?.window?.statusBarColor = colorScheme.background.toArgb()
    }
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
