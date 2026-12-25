package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.model.ScheduleItemVo

@Immutable
internal data class ScheduleListUiState(
    val schedules: List<ScheduleItemVo> = emptyList(),
    val isMoreSheetVisible: Boolean = false,
    val isImportSheetVisible: Boolean = false,
    val scheduleSheetId: Long? = null,
    val deleteScheduleId: Long? = null,
    val isButtonEnabled: Boolean = false
)
