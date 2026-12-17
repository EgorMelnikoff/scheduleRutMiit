package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.review

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule

internal sealed interface ReviewAction {
    data object OnFindScheduleClicked : ReviewAction
    data object OnCreateScheduleClicked : ReviewAction
    data object OnNewsCLicked : ReviewAction
    data object OnCurriculumClicked : ReviewAction
    data object OnTasksClicked : ReviewAction
    data object OnSettingsClicked : ReviewAction
    data class OnRenameScheduleClicked(
        val scheduleId: Long
    ) : ReviewAction

    data class OnShowSchedules(val show: Boolean) : ReviewAction
    data class OnShowServices(val show: Boolean) : ReviewAction

    data class OnSetSchedule(
        val scheduleId: Long,
        val setDefault: Boolean
    ) : ReviewAction

    data class OnDeleteSchedule(val id: Long, val isDefault: Boolean) : ReviewAction

    data class OnShowScheduleSheet(val schedule: Schedule?) : ReviewAction
    data class OnShowDeleteScheduleSheet(val schedule: Schedule?) : ReviewAction
}