package com.egormelnikoff.schedulerutmiit.tasks.ui.detail

import java.time.LocalDate
import java.time.LocalTime

internal sealed interface TaskDetailAction {
    data object OnBackClicked : TaskDetailAction
    data class OnTextChanged(
        val text: String
    ) : TaskDetailAction

    data class OnTagChanged(
        val tag: Int
    ) : TaskDetailAction

    data class OnTimeChanged(
        val time: LocalTime
    ) : TaskDetailAction


    data class OnDatesChanged(
        val startDate: LocalDate,
        val endDate: LocalDate
    ) : TaskDetailAction

    data class OnDateClicked(
        val show: Boolean
    ) : TaskDetailAction

    data class OnTimeClicked(
        val show: Boolean
    ) : TaskDetailAction

    data object OnSaveClicked : TaskDetailAction
}