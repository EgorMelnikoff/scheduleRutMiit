package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu

internal sealed interface MenuAction {
    data object OnFindScheduleClicked : MenuAction
    data object OnCreateScheduleClicked : MenuAction
    data object OnSavedSchedulesClicked : MenuAction
    data object OnDeptListClicked : MenuAction
    data object OnNewsCLicked : MenuAction
    data object OnCurriculumClicked : MenuAction
    data object OnTasksClicked : MenuAction
    data object OnSettingsClicked : MenuAction
    data class OnRenameScheduleClicked(
        val scheduleId: Long
    ) : MenuAction
}