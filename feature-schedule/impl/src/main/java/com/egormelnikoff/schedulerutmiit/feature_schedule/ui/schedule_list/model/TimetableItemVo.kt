package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.model

import androidx.compose.runtime.Immutable

@Immutable
internal data class TimetableItemVo(
    val id: Long,
    val name: String,
    val description: String?,
    val isDefault: Boolean
)