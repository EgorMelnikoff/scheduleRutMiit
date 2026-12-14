package com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.mapper

import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.EventEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.EventExtraDataEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.GroupEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.LecturerEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.ScheduleEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.RecurrenceEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.RoomEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.TimetableEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.model.EventExtraDataImport
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.model.EventImport
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.model.GroupImport
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.model.LecturerImport
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.model.ScheduleImport
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.model.RecurrenceImport
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.model.RoomImport
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.model.TimetableImport

internal fun ScheduleEntity.toImport() = ScheduleImport(
    id, fullName, shortName, apiId, type, isDefault, lastTimeUpdate
)

internal fun ScheduleImport.toEntity() = ScheduleEntity(
    id, fullName, shortName, apiId, type, isDefault, lastTimeUpdate
)

//Schedule
internal fun TimetableEntity.toImport() = TimetableImport(
    id,
    scheduleId,
    timetableApiId,
    timetableType,
    downloadUrl,
    startDate,
    endDate,
    recurrence?.toImport(),
    isDefault
)

internal fun TimetableImport.toEntity(
    newscheduleId: Long? = null
) = TimetableEntity(
    id,
    newscheduleId ?: scheduleId,
    timetableApiId,
    timetableType,
    downloadUrl,
    startDate,
    endDate,
    recurrence?.toEntity(),
    isDefault
)

//Event
internal fun EventEntity.toImport() = EventImport(
    id,
    timetableId,
    isHidden,
    isCustomEvent,
    startDatetime,
    endDatetime,
    interval,
    periodNumber,
    name,
    typeName,
    timeSlotName,
    lecturers?.map { it.toImport() },
    rooms?.map { it.toImport() },
    groups?.map { it.toImport() }
)

internal fun EventImport.toEntity(
    newTimetableId: Long? = null
) = EventEntity(
    id,
    newTimetableId ?: timetableId,
    isHidden,
    isCustomEvent,
    startDatetime,
    endDatetime,
    interval,
    periodNumber,
    name,
    typeName,
    timeSlotName,
    lecturers?.map { it.toEntity() },
    rooms?.map { it.toEntity() },
    groups?.map { it.toEntity() }
)

//EventExtra
internal fun EventExtraDataEntity.toImport() = EventExtraDataImport(
    id, eventId, timetableId, eventName, date, comment, tag
)

internal fun EventExtraDataImport.toEntity(
    newScheduleId: Long? = null
) = EventExtraDataEntity(
    id, eventId, newScheduleId ?: timetableId, eventName, date, comment, tag
)


//Group
internal fun GroupEntity.toImport() = GroupImport(id, name)
internal fun GroupImport.toEntity() = GroupEntity(id, name)

//Lecturer
internal fun LecturerEntity.toImport() = LecturerImport(id, shortFio, fullFio, hint)
internal fun LecturerImport.toEntity() = LecturerEntity(id, shortFio, fullFio, hint)

//Room
internal fun RoomEntity.toImport() = RoomImport(id, name, hint)
internal fun RoomImport.toEntity() = RoomEntity(id, name, hint)

//Recurrence
internal fun RecurrenceEntity.toImport() = RecurrenceImport(interval, firstWeekNumber)
internal fun RecurrenceImport.toEntity() = RecurrenceEntity(interval, firstWeekNumber)
