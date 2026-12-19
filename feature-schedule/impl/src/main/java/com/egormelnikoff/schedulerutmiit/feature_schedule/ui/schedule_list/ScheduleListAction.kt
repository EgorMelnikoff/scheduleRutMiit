package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list

import android.net.Uri

internal sealed interface ScheduleListAction {
    data object OnBackClicked : ScheduleListAction
    data object OnSearchClicked : ScheduleListAction
    data object OnAddClicked : ScheduleListAction

    data class OnScheduleItemClicked(
        val id: Long
    ) : ScheduleListAction

    data object OnMakeDefaultClicked : ScheduleListAction

    data class OnTimetableClicked(
        val scheduleId: Long,
        val timetableId: Long
    ) : ScheduleListAction

    data class OnScheduleMoreClicked(
        val scheduleId: Long
    ) : ScheduleListAction

    data object OnScheduleMoreDismiss: ScheduleListAction

    data class OnRenameClicked(
        val scheduleId: Long
    ) : ScheduleListAction

    data class OnDeleteClicked(
        val scheduleId: Long
    ) : ScheduleListAction

    data object OnDismissDeleteSheet : ScheduleListAction

    data object OnConfirmDeleteClicked : ScheduleListAction

    data object OnMoreClicked : ScheduleListAction

    data object OnMoreSheetDismiss : ScheduleListAction

    data object OnImportClicked : ScheduleListAction

    data object OnDismissImportSheet : ScheduleListAction

    data class OnImportData(
        val uri: Uri?
    ) : ScheduleListAction

    data class OnExportData(
        val uri: Uri
    ) : ScheduleListAction
}
