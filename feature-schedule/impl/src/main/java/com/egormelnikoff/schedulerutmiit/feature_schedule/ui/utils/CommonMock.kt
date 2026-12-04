package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils

import com.egormelnikoff.schedulerutmiit.core.common.extension.emptyDateTime
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Group
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Lecturer
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.NamedSchedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Recurrence
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Room
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableType
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.common.model.EventVo
import java.time.LocalDate
import java.time.LocalDateTime

internal val lecturerMock = Lecturer(
    fullFio = "Иванов Иван Иванович",
    shortFio = "Иванов И. И.",
    hint = ""
)

internal val groupMock = Group(
    id = 0,
    name = "УВВ-311"
)

internal val roomMock = Room(
    name = "Аудитория 1333",
    hint = "ГУК-1, 1333"
)

internal val eventMock = EventVo(
    id = 0L,
    scheduleId = 0L,
    startDatetime = LocalDateTime.of(2026, 9, 1, 10, 5),
    endDatetime = LocalDateTime.of(2026, 9, 1, 11, 25),
    interval = 1,
    periodNumber = 1,
    name = "Математика",
    typeName = "Лекция",
    timeSlotName = "Пара 2",
    lecturers = listOf(
        lecturerMock
    ),
    groups = listOf(
        groupMock,
        groupMock
    ),
    rooms = listOf(
        roomMock
    ),
    isHiddenEvent = false,
    isCustomEvent = false,
    comment = "Комментарий",
    tag = 2,
    dialogDate = LocalDate.of(2026, 9, 1),
)

internal val namedScheduleMock = NamedSchedule(
    id = 0,
    fullName = "УВП-411",
    shortName = "УВП-411",
    apiId = null,
    type = ScheduleType.GROUP,
    isDefault = true,
    lastTimeUpdate = emptyDateTime()
)

internal val periodicScheduleMock = Schedule(
    namedScheduleId = 0,
    timetableId = "",
    timetableType = TimetableType.PERIODIC,
    downloadUrl = null,
    startDate = LocalDate.of(2026, 9, 1),
    endDate = LocalDate.of(2027, 1, 4),
    recurrence = Recurrence(
        interval = 2,
        firstWeekNumber = 1
    ),
    isDefault = false
)
