package com.kerbos.app.ui

import android.app.Activity
import android.os.Build
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

// Charte Handle (commune aux applis 0x80070006) : neutres encre, accent violet Kerbos.
val Indigo = Color(0xFF7C4DFF) // accent Kerbos, thème clair
val IndigoDeep = Color(0xFF0B0E14) // encre
val Violet = Color(0xFFA78BFA) // accent Kerbos, thème sombre
val Coral = Color(0xFF8B5CF6) // accent Kerbos (boutons, icônes de réglages)
val Cream = Color(0xFFF4F6F9) // fond clair
val Teal = Color(0xFF0EA5B7) // teinte secondaire (cyan TelecomHand)
val Amber = Color(0xFFF5B23D) // favoris, teinte tertiaire (ambre Bastion)

/** Plus de dégradé dans la charte : aplat encre. */
val BrandGradient: Brush = SolidColor(IndigoDeep)

private val LightColors = lightColorScheme(
    primary = Indigo, onPrimary = Color.White,
    primaryContainer = Color(0xFFE9E1FF), onPrimaryContainer = Color(0xFF121620),
    secondary = Color(0xFF5B6478), onSecondary = Color.White,
    secondaryContainer = Color(0xFFE9ECF2), onSecondaryContainer = Color(0xFF121620),
    tertiary = Color(0xFF15803D), onTertiary = Color.White,
    tertiaryContainer = Color(0xFFDCFCE7), onTertiaryContainer = Color(0xFF052E16),
    background = Cream, onBackground = Color(0xFF121620),
    surface = Cream, onSurface = Color(0xFF121620),
    surfaceVariant = Color(0xFFE9ECF2), onSurfaceVariant = Color(0xFF5B6478),
    outline = Color(0xFF7D879B), outlineVariant = Color(0xFFD9DEE7),
    surfaceContainerLowest = Color.White, surfaceContainerLow = Color(0xFFFAFBFC),
    surfaceContainer = Color.White, surfaceContainerHigh = Color(0xFFEFF1F5),
    surfaceContainerHighest = Color(0xFFE9ECF2),
    error = Color(0xFFDC2626),
)

private val DarkColors = darkColorScheme(
    primary = Violet, onPrimary = Color(0xFF0B0E14),
    primaryContainer = Color(0xFF2E2754), onPrimaryContainer = Color(0xFFE6E9EF),
    secondary = Color(0xFFA0A8B8), onSecondary = Color(0xFF0B0E14),
    secondaryContainer = Color(0xFF1B2130), onSecondaryContainer = Color(0xFFE6E9EF),
    tertiary = Color(0xFF4ADE80), onTertiary = Color(0xFF0B0E14),
    tertiaryContainer = Color(0xFF14321F), onTertiaryContainer = Color(0xFFDCFCE7),
    background = Color(0xFF0B0E14), onBackground = Color(0xFFE6E9EF),
    surface = Color(0xFF0B0E14), onSurface = Color(0xFFE6E9EF),
    surfaceVariant = Color(0xFF1B2130), onSurfaceVariant = Color(0xFFA0A8B8),
    outline = Color(0xFF7D879B), outlineVariant = Color(0xFF2A3243),
    surfaceContainerLowest = Color(0xFF080A0F), surfaceContainerLow = Color(0xFF10141C),
    surfaceContainer = Color(0xFF121620), surfaceContainerHigh = Color(0xFF1B2130),
    surfaceContainerHighest = Color(0xFF232A3A),
    error = Color(0xFFF87171),
)

private val KerbosTypography = Typography().let { t ->
    t.copy(
        headlineLarge = t.headlineLarge.copy(fontWeight = FontWeight.Black),
        headlineMedium = t.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
        titleLarge = t.titleLarge.copy(fontWeight = FontWeight.Bold),
        titleMedium = t.titleMedium.copy(fontWeight = FontWeight.SemiBold),
    )
}

private val KerbosShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(26.dp),
)

@Composable
fun KerbosTheme(themePref: Int, amoled: Boolean = false, dynamic: Boolean = false, content: @Composable () -> Unit) {
    val dark = when (themePref) { 1 -> false; 2 -> true; else -> isSystemInDarkTheme() }
    val view = LocalView.current
    val ctx = LocalContext.current
    var scheme = when {
        dynamic && Build.VERSION.SDK_INT >= 31 -> if (dark) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
        dark -> DarkColors
        else -> LightColors
    }
    if (dark && amoled) scheme = scheme.copy(
        background = Color.Black, surface = Color.Black, surfaceContainerLowest = Color.Black,
        surfaceContainerLow = Color(0xFF0D0B14), surfaceContainer = Color(0xFF12101C),
        surfaceContainerHigh = Color(0xFF1A1727), surfaceContainerHighest = Color(0xFF221E33),
    )
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !dark
                isAppearanceLightNavigationBars = !dark
            }
        }
    }
    MaterialTheme(
        colorScheme = scheme,
        typography = KerbosTypography,
        shapes = KerbosShapes,
        content = content,
    )
}
