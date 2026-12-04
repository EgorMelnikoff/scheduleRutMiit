package com.egormelnikoff.schedulerutmiit.core.ui.theme.color

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class SemanticColors(
    val error: Color,
    val onError: Color,
    val warning: Color,
    val onWarning: Color,
    val success: Color,
    val onSuccess: Color
)

val LocalAppSemanticColors = staticCompositionLocalOf {
    SemanticColors(
        error = Red,
        onError = White,
        warning = Yellow,
        onWarning = Black,
        success = Green,
        onSuccess = White
    )
}
