package com.egormelnikoff.schedulerutmiit.core.ui.theme

import android.app.Activity
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.egormelnikoff.schedulerutmiit.core.settings.api.model.Theme
import com.egormelnikoff.schedulerutmiit.core.settings.api.model.ThemePreferences
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.ColorTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.LocalAppSemanticColors
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.SemanticColors
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.animation
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.createAmoledColorTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.defaultTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.themes
import com.egormelnikoff.schedulerutmiit.core.ui.theme.icons.AppIcons
import com.egormelnikoff.schedulerutmiit.core.ui.theme.icons.LocalAppIcons
import com.egormelnikoff.schedulerutmiit.core.ui.theme.images.AppImages
import com.egormelnikoff.schedulerutmiit.core.ui.theme.images.LocalAppImages
import com.egormelnikoff.schedulerutmiit.core.ui.theme.paddings.AppPaddings
import com.egormelnikoff.schedulerutmiit.core.ui.theme.paddings.LocalAppPaddings
import com.egormelnikoff.schedulerutmiit.core.ui.theme.radius.AppRadius
import com.egormelnikoff.schedulerutmiit.core.ui.theme.radius.LocalAppRadius
import com.egormelnikoff.schedulerutmiit.core.ui.theme.shapes.AppShapes
import com.egormelnikoff.schedulerutmiit.core.ui.theme.shapes.LocalAppShapes
import com.egormelnikoff.schedulerutmiit.core.ui.theme.typography.AppTypography
import com.egormelnikoff.schedulerutmiit.core.ui.theme.typography.LocalAppTypography

@Composable
fun ScheduleRutMiitTheme(
    themePreferences: ThemePreferences,
    content: @Composable () -> Unit
) {
    val isDarkTheme = themePreferences.theme.isDarkTheme()
    val colorTheme = themePreferences.resolveColorTheme(isDarkTheme)

    val view = LocalView.current
    val configuration = LocalConfiguration.current

    if (!view.isInEditMode) {
        DisposableEffect(isDarkTheme, configuration.orientation) {
            val window = (view.context as Activity).window
            val insetsController = WindowCompat.getInsetsController(window, view)

            window.isNavigationBarContrastEnforced = false

            insetsController.isAppearanceLightStatusBars = !isDarkTheme
            insetsController.isAppearanceLightNavigationBars = !isDarkTheme

            onDispose {}
        }
    }


    val paddings = AppPaddings()
    val radius = AppRadius()
    val shapes = AppShapes()
    val typography = AppTypography()

    CompositionLocalProvider(
        LocalAppPaddings provides paddings,
        LocalAppRadius provides radius,
        LocalAppShapes provides shapes,
        LocalAppTypography provides typography,
        LocalAppIcons provides AppIcons(),
        LocalAppImages provides AppImages(),
        LocalAppSemanticColors provides colorTheme.semanticColors()
    ) {
        MaterialTheme(
            colorScheme = colorTheme.toColorScheme(isDarkTheme),
            typography = Typography(
                headlineLarge = typography.headlineLarge,
                bodyLarge = typography.bodyLarge,
                bodyMedium = typography.bodyMedium,
                bodySmall = typography.bodySmall,
                titleLarge = typography.titleLarge,
                titleMedium = typography.bodyMedium,
                titleSmall = typography.titleSmall
            ),
            shapes = Shapes(
                extraSmall = shapes.extraSmall,
                small = shapes.small,
                medium = shapes.medium,
                large = shapes.large,
                extraLarge = shapes.extraLarge
            ),

            content = content
        )
    }
}

@Composable
fun PreviewLightTheme(
    content: @Composable () -> Unit
) {
    ScheduleRutMiitTheme(
        themePreferences = ThemePreferences(
            Theme.LIGHT,
            usedAmoled = false,
            decorColorIndex = 0
        )
    ) {
        content.invoke()
    }
}

@Composable
fun Theme.isDarkTheme() = when (this) {
    Theme.DARK -> true
    Theme.LIGHT -> false
    else -> isSystemInDarkTheme()
}

@Composable
fun ThemePreferences.getCurrentColorScheme(
    isDarkTheme: Boolean
): ColorScheme = resolveColorTheme(isDarkTheme).toColorScheme(isDarkTheme)

@Composable
internal fun ThemePreferences.resolveColorTheme(isDarkTheme: Boolean): ColorTheme {
    val currentColorTheme = themes[this.decorColorIndex] ?: defaultTheme

    val colorTheme = when {
        isDarkTheme && this.usedAmoled -> createAmoledColorTheme(currentColorTheme.dark.primary)
        isDarkTheme -> currentColorTheme.dark
        else -> currentColorTheme.light
    }

    return colorTheme.animateColors()
}

@Composable
private fun ColorTheme.animateColors(): ColorTheme {
    val primary by animateColorAsState(primary, animation)
    val onPrimary by animateColorAsState(onPrimary, animation)
    val floor0 by animateColorAsState(floor0, animation)
    val onFloor0 by animateColorAsState(onFloor0, animation)
    val floor1 by animateColorAsState(floor1, animation)
    val onFloor1 by animateColorAsState(onFloor1, animation)
    val floor2 by animateColorAsState(floor2, animation)
    val onFloor2 by animateColorAsState(onFloor2, animation)
    val floor3 by animateColorAsState(floor3, animation)
    val onFloor3 by animateColorAsState(onFloor3, animation)
    val error by animateColorAsState(error, animation)
    val onError by animateColorAsState(onError, animation)
    val warning by animateColorAsState(warning, animation)
    val onWarning by animateColorAsState(onWarning, animation)
    val success by animateColorAsState(success, animation)
    val onSuccess by animateColorAsState(onSuccess, animation)
    val outline by animateColorAsState(outline, animation)

    return copy(
        primary = primary,
        onPrimary = onPrimary,
        floor0 = floor0,
        onFloor0 = onFloor0,
        floor1 = floor1,
        onFloor1 = onFloor1,
        floor2 = floor2,
        onFloor2 = onFloor2,
        floor3 = floor3,
        onFloor3 = onFloor3,
        error = error,
        onError = onError,
        warning = warning,
        onWarning = onWarning,
        success = success,
        onSuccess = onSuccess,
        outline = outline
    )
}

private fun ColorTheme.semanticColors() = SemanticColors(
    error = error,
    onError = onError,
    warning = warning,
    onWarning = onWarning,
    success = success,
    onSuccess = onSuccess
)

private fun ColorTheme.toColorScheme(isDarkTheme: Boolean): ColorScheme {
    val baseColorScheme = if (isDarkTheme) darkColorScheme() else lightColorScheme()

    return baseColorScheme.copy(
        primary = primary,
        onPrimary = onPrimary,

        background = floor0,
        onBackground = onFloor0,

        surface = floor1,
        onSurface = onFloor1,

        primaryContainer = floor2,
        onPrimaryContainer = onFloor2,

        secondaryContainer = floor3,
        onSecondaryContainer = onFloor3,

        outline = outline,

        error = error,
        onError = onError
    )
}
