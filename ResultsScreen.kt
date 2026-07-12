package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val EditorialColorScheme =
  lightColorScheme(
    primary = ClayLavender,
    secondary = ClayPink,
    tertiary = ClayMint,
    background = BackgroundNight,
    surface = SurfaceNight,
    onPrimary = TextDark,
    onSecondary = TextDark,
    onTertiary = TextDark,
    onBackground = TextWhite,
    onSurface = TextWhite
  )

@Composable
fun StyleAITheme(
  darkTheme: Boolean = false, // Force Light theme for Editorial Aesthetic
  content: @Composable () -> Unit,
) {
  val colorScheme = EditorialColorScheme

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
