package com.example.waterwatch.presentation.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = WaterPrimary,
    onPrimary = Color.White,
    primaryContainer = WaterPrimaryContainer,
    onPrimaryContainer = WaterOnPrimaryContainer,
    secondary = WaterSecondary,
    onSecondary = Color.White,
    secondaryContainer = WaterSecondaryContainer,
    background = WaterBackgroundLight,
    onBackground = Color(0xFF0F172A),
    surface = WaterSurfaceLight,
    onSurface = Color(0xFF0F172A),
    surfaceVariant = WaterSurfaceVariant,
    onSurfaceVariant = Color(0xFF475569),
    outline = WaterOutline
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF66A3FF),
    onPrimary = Color(0xFF002966),
    primaryContainer = Color(0xFF0044B3),
    onPrimaryContainer = Color(0xFFE6F0FF),
    secondary = WaterSecondary,
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF004D61),
    background = WaterBackgroundDark,
    onBackground = Color(0xFFF8FAFC),
    surface = WaterSurfaceDark,
    onSurface = Color(0xFFF8FAFC),
    surfaceVariant = WaterSurfaceVariantDark,
    onSurfaceVariant = Color(0xFF94A3B8),
    outline = Color(0xFF475569)
)

@Composable
fun WATERWATCHTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val activity = view.context as? Activity ?: return@SideEffect
            WindowCompat.getInsetsController(activity.window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}
