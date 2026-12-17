package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Timetable
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.common.model.EventVo

@Immutable
internal data class EventUiState(
    val mode: Mode,
    val event: EventVo?,
    val timetable: Timetable?,

    val dayText: UiText?,
    val timeText: String?,
    val shareText: UiText?,

    val showDeleteDialog: Boolean = false,
    val showHideDialog: Boolean = false,
    val showActionsDialog: Boolean = false
) {
    sealed interface Mode {
        data object Loading : Mode
        data object Content : Mode
    }
}
