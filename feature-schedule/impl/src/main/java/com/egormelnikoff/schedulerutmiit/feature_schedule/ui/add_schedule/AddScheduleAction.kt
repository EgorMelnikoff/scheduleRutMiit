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

    data class OnUpdateStartDate(
        val startDate: LocalDate
    ) : AddScheduleAction

    data class OnUpdateEndDate(
        val endDate: LocalDate
    ) : AddScheduleAction

    data object OnBackClicked : AddScheduleAction

    data object OnSaveClicked : AddScheduleAction

    data object OnBackSheetDismiss : AddScheduleAction

    data object OnBackConfirm : AddScheduleAction

    data class OnShowDialogStartDate(val show: Boolean) : AddScheduleAction

    data class OnShowDialogEndDate(val show: Boolean) : AddScheduleAction
}
