package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableType
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule.AddScheduleState
import java.time.LocalDate

internal val addScheduleStateMock = AddScheduleState(
    name = "Тестовое расписание"
)

internal val editScheduleStateMock = AddScheduleState(
    scheduleId = 1,
    originalName = "УВП-411",
    name = "УВП-411",
    originalStartDate = LocalDate.of(2026, 2, 9),
    startDate = LocalDate.of(2026, 2, 9),
    originalEndDate = LocalDate.of(2026, 6, 30),
    endDate = LocalDate.of(2026, 6, 30),
    timetableType = TimetableType.PERIODIC
)
