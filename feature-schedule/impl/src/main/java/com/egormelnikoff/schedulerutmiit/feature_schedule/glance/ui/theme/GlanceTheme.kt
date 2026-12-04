package com.egormelnikoff.schedulerutmiit.feature_schedule.glance.ui.theme


import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.glance.GlanceTheme
import androidx.glance.material3.ColorProviders
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Black
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Blue
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Floor0Dark
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Floor0Light
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Floor1Dark
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Floor1Light
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Floor2Dark
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Floor2Light
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Grey
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.LightGrey
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.Red
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.White

private val LightColorScheme = lightColorScheme(
    primary = Blue,
    onPrimary = White,

    background = Floor0Light,
    onBackground = Black,

    surface = Floor1Light,
    secondaryContainer = Floor1Light,
    onPrimaryContainer = Grey,

    primaryContainer = Floor2Light,
    surfaceContainerLowest = Floor2Light,

    outline = LightGrey,
    error = Red
)

private val DarkColorScheme = darkColorScheme(
    primary = Blue,
    onPrimary = White,

    background = Floor0Dark,
    onBackground = White,

    surface = Floor1Dark,
    secondaryContainer = Floor1Dark,
    onPrimaryContainer = LightGrey,

    primaryContainer = Floor2Dark,
    surfaceContainerLowest = Floor2Dark,

    outline = LightGrey,
    error = Red
)

@Composable
fun ScheduleGlanceTheme(
    content: @Composable () -> Unit
) {
    GlanceTheme(
        colors = ColorProviders(
            dark = DarkColorScheme,
            light = LightColorScheme
        ),
        content = content
    )
}
