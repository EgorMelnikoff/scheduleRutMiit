package com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.mapper

import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.EventEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.EventExtraDataEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.GroupEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.LecturerEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.ScheduleEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.ScheduleWithTimetablesRelation
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.RecurrenceEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.RoomEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.TimetableEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.entity.TimetableWithEventsRelation
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.EventExtraData
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Group
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Lecturer
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithTimetables
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Recurrence
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Room
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Timetable
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableWithEvents
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

internal fun ScheduleWithTimetablesRelation.toDomain() = ScheduleWithTimetables(
    scheduleEntity.toDomain(), scheduleWithEvents.map { it.toDomain() }
)

internal fun TimetableWithEventsRelation.toDomain() = TimetableWithEvents(
    timetableEntity.toDomain(),
    events.map { it.toDomain() },
    eventsExtraData.map { it.toDomain() }
)

internal fun ScheduleEntity.toDomain() = Schedule(
    id = id,
    fullName = fullName,
    shortName = shortName,
    apiId = apiId,
    type = type,
    isDefault = isDefault,
    lastTimeUpdate = lastTimeUpdate.toLocalDateTime()
)

internal fun Schedule.toEntity() = ScheduleEntity(
    id = id,
    fullName = fullName,
    shortName = shortName,
    apiId = apiId,
    type = type,
    isDefault = isDefault,
    lastTimeUpdate = lastTimeUpdate.toLong()
)

//Schedule
internal fun TimetableEntity.toDomain() = Timetable(
    id,
    scheduleId,
    timetableApiId,
    timetableType,
    downloadUrl,
    startDate,
    endDate,
    recurrence?.toDomain(),
    isDefault
)

internal fun Timetable.toEntity(
    newScheduleId: Long? = null
) = TimetableEntity(
    id,
    newScheduleId ?: scheduleId,
    timetableApiId,
    timetableType,
    downloadUrl,
    startDate,
    endDate,
    recurrence?.toEntity(),
    isDefault
)

//Event
internal fun EventEntity.toDomain() = Event(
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
    lecturers?.map { it.toDomain() },
    rooms?.map { it.toDomain() },
    groups?.map { it.toDomain() }
)

internal fun Event.toEntity(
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
internal fun EventExtraDataEntity.toDomain() = EventExtraData(
    id, eventId, timetableId, eventName, date, comment, tag
)

internal fun EventExtraData.toEntity(
    newTimetableId: Long? = null
) = EventExtraDataEntity(
    id, eventId, newTimetableId ?: scheduleId, eventName, date, comment, tag
)


//Group
internal fun GroupEntity.toDomain() = Group(id, name)
internal fun Group.toEntity() = GroupEntity(id, name)

//Lecturer
internal fun LecturerEntity.toDomain() = Lecturer(id, shortFio, fullFio, hint)
internal fun Lecturer.toEntity() = LecturerEntity(id, shortFio, fullFio, hint)

//Room
internal fun RoomEntity.toDomain() = Room(id, name, hint)
internal fun Room.toEntity() = RoomEntity(id, name, hint)

//Recurrence
internal fun RecurrenceEntity.toDomain() = Recurrence(interval, firstWeekNumber)
internal fun Recurrence.toEntity() = RecurrenceEntity(interval, firstWeekNumber)

internal fun Long.toLocalDateTime() = LocalDateTime.ofInstant(
    Instant.ofEpochMilli(this),
    ZoneId.systemDefault()
)

internal fun LocalDateTime.toLong(zoneId: ZoneId = ZoneId.systemDefault()) = atZone(zoneId)
    .toInstant()
    .toEpochMilli()
