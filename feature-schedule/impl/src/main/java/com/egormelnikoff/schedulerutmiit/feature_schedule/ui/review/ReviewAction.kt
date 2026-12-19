package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.review

internal sealed interface ReviewAction {
    data object OnFindScheduleClicked : ReviewAction
    data object OnCreateScheduleClicked : ReviewAction
    data object OnSavedSchedulesClicked : ReviewAction
    data object OnNewsCLicked : ReviewAction
    data object OnCurriculumClicked : ReviewAction
    data object OnTasksClicked : ReviewAction
    data object OnSettingsClicked : ReviewAction
    data class OnRenameScheduleClicked(
        val scheduleId: Long
    ) : ReviewAction

    data class OnShowServices(val show: Boolean) : ReviewAction
}