package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.model

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText

@Immutable
internal data class ScheduleItemVo(
    val id: Long,
    val name: String,
    val description: UiText?,
    val type: UiText?,
    val isDefault: Boolean,
    val isSelected: Boolean,
    val timetables: List<TimetableItemVo>
)