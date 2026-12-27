package com.egormelnikoff.schedulerutmiit.tasks.ui.list

import com.egormelnikoff.schedulerutmiit.core.ui.components.calendar.state.CalendarData
import com.egormelnikoff.schedulerutmiit.tasks.domain.model.Task
import com.egormelnikoff.schedulerutmiit.tasks.ui.list.model.TaskListVo
import javax.inject.Inject

internal class TaskListUiStateConverter @Inject constructor() {
    fun toUiState(state: TaskListState): TaskListUiState {
        return TaskListUiState(
            tasks = state.tasks.mapValues { it.value.mapToVo() },
            dateTime = state.dateTime,
            calendarData = state.getCalendarData()
        )
    }

    private fun List<Task>.mapToVo(): TaskListVo {
        val tasks = this.sortedBy { it.time }

        return TaskListVo(
            tasks = tasks,
            progress = if (tasks.isNotEmpty()) {
                val completed = tasks.count { it.isCompleted }
                completed.toFloat() / tasks.size
            } else {
                0f
            }
        )
    }

    private fun TaskListState.getCalendarData(): CalendarData {
        return  CalendarData(
            this.dateTime.toLocalDate().minusYears(5),
            this.dateTime.toLocalDate().plusYears(5)
        )
    }
}