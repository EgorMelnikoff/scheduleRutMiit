package com.egormelnikoff.schedulerutmiit.tasks.ui.detail

import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import java.time.LocalDate
import java.time.LocalTime

internal data class TaskDetailUiState(
    val titleText: UiText,
    val buttonText: UiText,
    val text: String,
    val tag: Int,
    val datesText: UiText?,
    val timeText: UiText,
    val startDate: LocalDate?,
    val endDate: LocalDate?,
    val time: LocalTime?,
    val isButtonEnabled: Boolean,
    val showDateDialog: Boolean,
    val showTimeDialog: Boolean
)
