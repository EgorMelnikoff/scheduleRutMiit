package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event

import com.egormelnikoff.schedulerutmiit.core.common.extension.toLocalTimeWithTimeZone
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.utils.validator.isValidEvent
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.DefaultEventParams
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Group
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Lecturer
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Room
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Timetable
import java.time.LocalDate
import java.time.LocalTime

internal data class AddEventState(
    val timetable: Timetable? = null,
    val isEdit: Boolean = false,

    val name: String = "",
    val type: String? = DefaultEventParams.types.first(),

    val date: LocalDate? = null,
    val startTime: LocalTime? = null,
    val endTime: LocalTime? = null,

    val interval: Int = -1,
    val period: Int = 1,

    val rooms: List<Room> = emptyList(),
    val lecturers: List<Lecturer> = emptyList(),
    val groups: List<Group> = emptyList(),

    val showDialogDate: Boolean = false,
    val showDialogStartTime: Boolean = false,
    val showDialogEndTime: Boolean = false,
    val showBackDialog: Boolean = false
) {
    val isValid: Boolean
        get() = isValidEvent(name, date, startTime, endTime, rooms, lecturers, groups)

    val isNotEmpty: Boolean
        get() = name.isNotBlank() || date != null || startTime != null || endTime != null ||
                rooms.isNotEmpty() || lecturers.isNotEmpty() || groups.isNotEmpty()

    fun setTimetable(timetable: Timetable) = copy(
        timetable = timetable
    )

    fun setEvent(event: Event) = copy(
        isEdit = true,
        name = event.name,
        type = event.typeName,
        date = event.startDatetime.toLocalDate(),
        startTime = event.startDatetime.toLocalTimeWithTimeZone(),
        endTime = event.endDatetime.toLocalTimeWithTimeZone(),
        interval = event.interval ?: -1,
        period = event.periodNumber ?: -1,
        rooms = event.rooms ?: emptyList(),
        lecturers = event.lecturers ?: emptyList(),
        groups = event.groups ?: emptyList()
    )

    fun addGroup() = copy(
        groups = groups + DefaultEventParams.defaultGroup
    )

    fun addLecturer() = copy(
        lecturers = lecturers + DefaultEventParams.defaultLecturer
    )

    fun addRoom() = copy(
        rooms = rooms + DefaultEventParams.defaultRoom
    )

    fun removeGroup(index: Int) = copy(
        groups = groups.filterIndexed { i, _ -> i != index }
    )

    fun editGroup(index: Int, group: Group) = copy(
        groups = groups.toMutableList().apply {
            this[index] = group
        }
    )

    fun removeLecturer(index: Int) = copy(
        lecturers = lecturers.filterIndexed { i, _ -> i != index }
    )

    fun editLecturer(index: Int, lecturer: Lecturer) = copy(
        lecturers = lecturers.toMutableList().apply {
            this[index] = lecturer
        }
    )

    fun removeRoom(index: Int) = copy(
        rooms = rooms.filterIndexed { i, _ -> i != index }
    )

    fun editRoom(index: Int, room: Room) = copy(
        rooms = rooms.toMutableList().apply {
            this[index] = room
        }
    )

    fun setDate(date: LocalDate?) = copy(
        date = date
    )

    fun setStartTime(time: LocalTime?) = copy(
        startTime = time
    )

    fun setEndTime(time: LocalTime?) = copy(
        endTime = time
    )

    fun setInterval(interval: Int) = copy(
        interval = interval
    )

    fun setPeriod(period: Int) = copy(
        period = period
    )

    fun setName(name: String) = copy(
        name = name
    )

    fun setType(type: String?) = copy(
        type = type
    )

    fun setDateDialog(isVisible: Boolean) = if (isVisible) {
        copy(
            showDialogDate = true,
            showDialogStartTime = false,
            showDialogEndTime = false,
            showBackDialog = false
        )
    } else {
        copy(showDialogDate = false)
    }

    fun setStartTimeDialog(isVisible: Boolean) = if (isVisible) {
        copy(
            showDialogStartTime = true,
            showDialogDate = false,
            showDialogEndTime = false,
            showBackDialog = false
        )
    } else {
        copy(showDialogStartTime = false)
    }

    fun setEndTimeDialog(isVisible: Boolean) = if (isVisible) {
        copy(
            showDialogEndTime = true,
            showDialogDate = false,
            showDialogStartTime = false,
            showBackDialog = false
        )
    } else {
        copy(showDialogEndTime = false)
    }

    fun setBackDialog(isVisible: Boolean) = if (isVisible) {
        copy(
            showBackDialog = true,
            showDialogDate = false,
            showDialogStartTime = false,
            showDialogEndTime = false
        )
    } else {
        copy(showBackDialog = false)
    }
}
