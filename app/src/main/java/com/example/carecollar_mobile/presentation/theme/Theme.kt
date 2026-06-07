package com.example.carecollar_mobile.presentation.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = Green700,
    onPrimary = OnGreen,
    primaryContainer = GreenContainer,
    secondary = Teal600,
    secondaryContainer = TealContainer,
    error = ErrorRed,
    surface = SurfaceLight,
)

private val DarkColors = darkColorScheme(
    primary = Green500,
    onPrimary = OnGreen,
    primaryContainer = Green700,
    secondary = Teal600,
    secondaryContainer = TealContainer,
    error = ErrorRed,
    surface = SurfaceDark,
)

@Composable
fun CareCollarTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }
    MaterialTheme(colorScheme = colorScheme, content = content)
}
