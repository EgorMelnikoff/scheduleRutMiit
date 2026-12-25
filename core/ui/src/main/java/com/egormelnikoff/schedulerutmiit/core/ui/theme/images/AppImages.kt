package com.egormelnikoff.schedulerutmiit.core.ui.theme.images

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import com.egormelnikoff.schedulerutmiit.core.ui.R

@Immutable
class AppImages internal constructor() {
    val commentAndTag: Painter
        @Composable get() = painterResource(R.drawable.comment_and_tag)

    val day: Painter
        @Composable get() = painterResource(R.drawable.day)

    val schedules: Painter
        @Composable get() = painterResource(R.drawable.schedules)

    val widget: Painter
        @Composable get() = painterResource(R.drawable.widget)

    val miitDay: Painter
        @Composable get() = painterResource(R.drawable.miit_day)

    val miitEvening: Painter
        @Composable get() = painterResource(R.drawable.miit_evening)

    val miitNight: Painter
        @Composable get() = painterResource(R.drawable.miit_night)
}

val LocalAppImages = staticCompositionLocalOf { AppImages() }
