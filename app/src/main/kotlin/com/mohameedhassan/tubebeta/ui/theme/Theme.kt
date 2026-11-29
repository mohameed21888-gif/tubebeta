package com.mohameedhassan.tubebeta.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = Ember,
    onPrimary = Char900,
    secondary = Ash,
    onSecondary = Char900,
    tertiary = Amber,
    onTertiary = Char900,
    background = Char900,
    onBackground = Ash,
    surface = Char800,
    onSurface = Ash,
    surfaceVariant = Char700,
    onSurfaceVariant = AshMuted,
    outline = AshMuted,
    error = Color(0xFFFF8A73),
    onError = Char900,
)

private val LightColors = lightColorScheme(
    primary = EmberDeep,
    onPrimary = Color.White,
    secondary = Ink,
    onSecondary = Paper,
    tertiary = AmberDeep,
    onTertiary = Color.White,
    background = Paper,
    onBackground = Ink,
    surface = PaperRaised,
    onSurface = Ink,
    surfaceVariant = PaperSunk,
    onSurfaceVariant = InkMuted,
    outline = InkMuted,
    error = Color(0xFFB3261E),
    onError = Color.White,
)

@Composable
fun TubeBetaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content,
    )
}
