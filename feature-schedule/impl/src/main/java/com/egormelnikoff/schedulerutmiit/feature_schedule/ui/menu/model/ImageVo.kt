package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.model

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.DayPeriod

@Immutable
internal data class ImageVo(
    val dayPeriod: DayPeriod = DayPeriod.DAY,
    val title: UiText = UiText.Empty,
    val subtitle: UiText? = null
)