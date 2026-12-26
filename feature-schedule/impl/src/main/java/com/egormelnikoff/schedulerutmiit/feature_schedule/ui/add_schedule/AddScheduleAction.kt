package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableType
import java.time.LocalDate

internal sealed interface AddScheduleAction {
    data class OnUpdateName(
        val name: String
    ) : AddScheduleAction

    data class OnUpdateType(
        val timetableType: TimetableType
    ) : AddScheduleAction

    data class OnUpdateDates(
        val startDate: LocalDate,
        val endDate: LocalDate
    ) : AddScheduleAction

    data object OnBackClicked : AddScheduleAction

    data object OnSaveClicked : AddScheduleAction

    data object OnBackSheetDismiss : AddScheduleAction

    data object OnBackConfirm : AddScheduleAction

    data class OnShowDialogDate(val show: Boolean) : AddScheduleAction
}