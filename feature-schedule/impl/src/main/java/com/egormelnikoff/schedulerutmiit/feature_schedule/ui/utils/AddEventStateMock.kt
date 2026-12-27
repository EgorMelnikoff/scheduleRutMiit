package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Room
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.AddEventState

internal val addEventStateMock = AddEventState(
    timetable = periodicTimetableMock,
    rooms = listOf(
        Room(
            name = "Аудитория 1333",
            hint = ""
        )
    )
)
