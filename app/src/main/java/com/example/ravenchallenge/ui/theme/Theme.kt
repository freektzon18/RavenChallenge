package com.example.ravenchallenge.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = AccentColorDark,
    secondary = TextColorDark,
    tertiary = subTextColor,
    background = BackgroundDark,
    onBackground = CardBackgroundDark,
    surface = TagBgColorDark,
    onSurface = BorderColorDark

)

private val LightColorScheme = lightColorScheme(
    primary = AccentColorLight,
    secondary = TextColorLight,
    tertiary = subTextColor,
    background = BackgroundLight,
    onBackground = Color.White,
    surface =TagBgColorLight,
    onSurface = BorderColorLight
)

@Composable
fun RavenChallengeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}