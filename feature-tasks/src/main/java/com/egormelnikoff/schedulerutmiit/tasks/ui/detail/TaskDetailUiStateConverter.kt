package com.egormelnikoff.schedulerutmiit.tasks.ui.detail

import com.egormelnikoff.schedulerutmiit.core.common.consts.DateTimeFormatters
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.tasks.R
import javax.inject.Inject

internal class TaskDetailUiStateConverter @Inject constructor() {
    fun toUiState(state: TaskDetailState): TaskDetailUiState {
        return TaskDetailUiState(
            titleText = if (state.isEdit) {
                UiText.Resource(R.string.tasks_task)
            } else {
                UiText.Resource(R.string.tasks_create_task)
            },
            buttonText = if (state.isEdit) {
                UiText.Resource(R.string.tasks_save)
            } else {
                UiText.Resource(R.string.tasks_create)
            },
            text = state.text,
            tag = state.tag,
            datesText = if (state.isEdit) {
                null
            } else {
                getDatesText(state)
            },
            timeText = state.time?.let { time ->
                UiText.Simple(time.format(DateTimeFormatters.hourMinuteFormatter))
            } ?: UiText.Resource(R.string.tasks_time),
            startDate = state.startDate,
            endDate = state.endDate,
            time = state.time,
            isButtonEnabled = state.isButtonEnabled,
            showDateDialog = state.showDateDialog,
            showTimeDialog = state.showTimeDialog
        )
    }

    private fun getDatesText(state: TaskDetailState): UiText {
        val startDate = state.startDate
        val endDate = state.endDate

        return when {
            startDate != null && startDate == endDate -> {
                UiText.Simple(
                    startDate.format(DateTimeFormatters.dayMonthYearFormatter)
                )
            }

            startDate != null && endDate != null -> {
                UiText.Multi(
                    listOf(
                        UiText.Simple(startDate.format(DateTimeFormatters.dayMonthYearFormatter)),
                        UiText.Simple(" - "),
                        UiText.Simple(endDate.format(DateTimeFormatters.dayMonthYearFormatter))
                    )
                )
            }

            else -> {
                UiText.Resource(R.string.tasks_dates)
            }
        }
    }
}
