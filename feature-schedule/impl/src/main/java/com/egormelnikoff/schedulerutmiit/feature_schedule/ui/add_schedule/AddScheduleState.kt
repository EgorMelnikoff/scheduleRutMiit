package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule

import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.utils.validator.isNotEmptySchedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.utils.validator.isValidSchedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithTimetables
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableType
import java.time.LocalDate

internal data class AddScheduleState(
    val scheduleId: Long? = null,
    val isDatesEditable: Boolean = true,

    val originalName: String = "",
    val name: String = "",

    val originalStartDate: LocalDate? = null,
    val startDate: LocalDate? = null,

    val originalEndDate: LocalDate? = null,
    val endDate: LocalDate? = null,

    val scheduleType: ScheduleType = ScheduleType.GROUP,
    val timetableType: TimetableType = TimetableType.NON_PERIODIC,

    val showDialogStartDate: Boolean = false,
    val showDialogEndDate: Boolean = false,
    val showBackDialog: Boolean = false
) {
    val isEdit: Boolean
        get() = scheduleId != null

    val isValidSchedule: Boolean
        get() = isValidSchedule(
            name = name,
            start = startDate,
            end = endDate
        )

    val isNotEmpty: Boolean
        get() = isNotEmptySchedule(
            name = name,
            start = startDate,
            end = endDate
        )

    val hasChanges: Boolean
        get() = name.trim() != originalName ||
                (isDatesEditable &&
                        (startDate != originalStartDate || endDate != originalEndDate))

    val saveEnabled: Boolean
        get() = if (isEdit) {
            name.isNotBlank() && hasChanges
        } else {
            isValidSchedule
        }

    fun setSchedule(scheduleWithTimetables: ScheduleWithTimetables): AddScheduleState {
        val timetable = scheduleWithTimetables.timetablesWithEvents
            .firstOrNull { it.timetable.isDefault }
            ?.timetable
            ?: scheduleWithTimetables.timetablesWithEvents.firstOrNull()?.timetable

        return copy(
            isDatesEditable = scheduleWithTimetables.schedule.type == ScheduleType.MY,
            originalName = scheduleWithTimetables.schedule.fullName,
            name = scheduleWithTimetables.schedule.fullName,
            originalStartDate = timetable?.startDate,
            startDate = timetable?.startDate,
            originalEndDate = timetable?.endDate,
            endDate = timetable?.endDate,
            scheduleType = scheduleWithTimetables.schedule.type,
            timetableType = timetable?.timetableType ?: TimetableType.NON_PERIODIC
        )
    }

    fun setName(name: String) = copy(
        name = name
    )

    fun setType(timetableType: TimetableType) = copy(
        timetableType = timetableType
    )

    fun setStartDate(startDate: LocalDate?) = copy(
        startDate = startDate
    )

    fun setEndDate(endDate: LocalDate?) = copy(
        endDate = endDate
    )

    fun setBackDialog(isVisible: Boolean) = if (isVisible) {
        copy(
            showBackDialog = true,
            showDialogStartDate = false,
            showDialogEndDate = false
        )
    } else {
        copy(showBackDialog = false)
    }

    fun setStartDateDialog(isVisible: Boolean) = if (isVisible) {
        copy(
            showDialogStartDate = true,
            showDialogEndDate = false,
            showBackDialog = false
        )
    } else {
        copy(showDialogStartDate = false)
    }

    fun setEndDateDialog(isVisible: Boolean) = if (isVisible) {
        copy(
            showDialogEndDate = true,
            showDialogStartDate = false,
            showBackDialog = false
        )
    } else {
        copy(showDialogEndDate = false)
    }
}
