package com.egormelnikoff.schedulerutmiit.tasks.ui.list

import java.time.LocalDate

internal sealed interface TaskListAction {
    data class OnUpdateIsCompleted(
        val id: Long,
        val date: LocalDate,
        val isCompleted: Boolean
    ) : TaskListAction

    data class OnDeleteById(
        val id: Long
    ) : TaskListAction

    data class OnDeleteByDateAndId(
        val id: Long,
        val date: LocalDate
    ) : TaskListAction

    data object OnAddClicked : TaskListAction

    data class OnTaskClicked(
        val taskId: Long,
        val date: LocalDate
    ) : TaskListAction
}