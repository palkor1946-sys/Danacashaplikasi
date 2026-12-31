package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

@Immutable
data class DanaCashExtendedColors(
    val isDark: Boolean,
    val paidBg: Color,
    val paidInk: Color,
    val urgentBg: Color,
    val urgentInk: Color,
    val overdueBg: Color,
    val overdueInk: Color,
    val goldAccent: Color,
    val goldContainer: Color,
    val goldOnContainer: Color,
    val mandiriAccent: Color,
    val mandiriSurface: Color,
    val principalBar: Color,
    val feeBar: Color,
    val subtleDivider: Color,
)

private val LightExtendedColors = DanaCashExtendedColors(
    isDark = false,
    paidBg = PaidBgLight,
    paidInk = PaidInkLight,
    urgentBg = UrgentBgLight,
    urgentInk = UrgentInkLight,
    overdueBg = OverdueBgLight,
    overdueInk = OverdueInkLight,
    goldAccent = GoldAccent,
    goldContainer = GoldContainerLight,
    goldOnContainer = GoldOnContainerLight,
    mandiriAccent = MandiriNavy,
    mandiriSurface = MandiriNavySoft,
    principalBar = PrincipalBarColor,
    feeBar = FeeBarColor,
    subtleDivider = OutlineVariantLight,
)

private val DarkExtendedColors = DanaCashExtendedColors(
    isDark = true,
    paidBg = PaidBgDark,
    paidInk = PaidInkDark,
    urgentBg = UrgentBgDark,
    urgentInk = UrgentInkDark,
    overdueBg = OverdueBgDark,
    overdueInk = OverdueInkDark,
    goldAccent = GoldBright,
    goldContainer = GoldContainerDark,
    goldOnContainer = GoldOnContainerDark,
    mandiriAccent = Color(0xFF6AE0BC),
    mandiriSurface = MandiriNavyDarkBg,
    principalBar = PrincipalBarColorDark,
    feeBar = FeeBarColorDark,
    subtleDivider = OutlineVariantDark,
)

val LocalDanaCashColors = staticCompositionLocalOf { LightExtendedColors }

private val LightColorScheme = lightColorScheme(
    primary = VioletPrimary,
    onPrimary = Color.White,
    primaryContainer = VioletContainerLight,
    onPrimaryContainer = VioletOnContainerLight,
    secondary = GoldDeep,
    onSecondary = Color.White,
    secondaryContainer = GoldContainerLight,
    onSecondaryContainer = GoldOnContainerLight,
    tertiary = MandiriNavy,
    onTertiary = Color.White,
    tertiaryContainer = MandiriNavySoft,
    onTertiaryContainer = MandiriNavy,
    background = SurfaceLight,
    onBackground = InkPrimaryLight,
    surface = SurfaceCardLight,
    onSurface = InkPrimaryLight,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = InkSecondaryLight,
    outline = OutlineLight,
    outlineVariant = OutlineVariantLight,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFFAF9FD),
    surfaceContainer = SurfaceCardLight,
    surfaceContainerHigh = Color(0xFFF0EDF7),
    surfaceContainerHighest = SurfaceVariantLight,
)

private val DarkColorScheme = darkColorScheme(
    primary = VioletPrimaryDark,
    onPrimary = Color(0xFF281263),
    primaryContainer = VioletContainerDark,
    onPrimaryContainer = VioletOnContainerDark,
    secondary = GoldBright,
    onSecondary = GoldOnAccent,
    secondaryContainer = GoldContainerDark,
    onSecondaryContainer = GoldOnContainerDark,
    tertiary = Color(0xFF90C2FF),
    onTertiary = Color(0xFF002D5C),
    tertiaryContainer = MandiriNavyDarkBg,
    onTertiaryContainer = Color(0xFFD6E9FF),
    background = SurfaceDark,
    onBackground = InkPrimaryDark,
    surface = SurfaceCardDark,
    onSurface = InkPrimaryDark,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = InkSecondaryDark,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark,
    surfaceContainerLowest = Color(0xFF0E0B17),
    surfaceContainerLow = Color(0xFF171324),
    surfaceContainer = SurfaceCardDark,
    surfaceContainerHigh = Color(0xFF221C33),
    surfaceContainerHighest = SurfaceVariantDark,
)

val DanaCashShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun DanaCashTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extended = if (darkTheme) DarkExtendedColors else LightExtendedColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = !darkTheme
                controller.isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(LocalDanaCashColors provides extended) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = DanaCashShapes,
            content = content,
        )
    }
}

object DanaCashColors {
    val extended: DanaCashExtendedColors
        @Composable get() = LocalDanaCashColors.current
}
