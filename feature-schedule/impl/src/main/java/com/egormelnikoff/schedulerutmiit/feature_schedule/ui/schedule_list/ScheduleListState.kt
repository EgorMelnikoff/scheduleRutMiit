package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithTimetables

internal data class ScheduleListState(
    val items: List<ScheduleWithTimetables> = emptyList(),
    val defaultScheduleId: Long? = null,
    val selectedScheduleId: Long? = null,
    val isMoreSheetVisible: Boolean = false,
    val isImportSheetVisible: Boolean = false,
    val scheduleSheetId: Long? = null,
    val deleteScheduleId: Long? = null
) {
    val isButtonEnabled
        get() = selectedScheduleId != defaultScheduleId

    fun setItems(items: List<ScheduleWithTimetables>): ScheduleListState{
        val defaultScheduleId = items.firstOrNull { it.schedule.isDefault }?.schedule?.id

        val selectedScheduleId = selectedScheduleId
            ?.takeIf { id -> items.any { it.schedule.id == id } }
            ?: defaultScheduleId

        return copy(
            items = items,
            defaultScheduleId = defaultScheduleId,
            selectedScheduleId = selectedScheduleId
        )
    }

    fun selectSchedule(id: Long) = copy(
        selectedScheduleId = id
    )

    fun setMoreSheet(isVisible: Boolean) = copy(
        isMoreSheetVisible = isVisible
    )

    fun setImportSheet(isVisible: Boolean) = copy(
        isImportSheetVisible = isVisible
    )

    fun setScheduleSheet(id: Long?) = copy(
        scheduleSheetId = id
    )

    fun setDeleteSheet(id: Long?) = copy(
        deleteScheduleId = id
    )
}
