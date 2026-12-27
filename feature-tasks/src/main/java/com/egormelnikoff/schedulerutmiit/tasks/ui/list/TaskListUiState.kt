package com.egormelnikoff.schedulerutmiit.tasks.ui.list

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.core.ui.components.calendar.state.CalendarData
import com.egormelnikoff.schedulerutmiit.tasks.ui.list.model.TaskListVo
import java.time.LocalDate
import java.time.LocalDateTime

@Immutable
internal data class TaskListUiState(
    val tasks: Map<LocalDate, TaskListVo>,
    val dateTime: LocalDateTime,
    val calendarData: CalendarData
)