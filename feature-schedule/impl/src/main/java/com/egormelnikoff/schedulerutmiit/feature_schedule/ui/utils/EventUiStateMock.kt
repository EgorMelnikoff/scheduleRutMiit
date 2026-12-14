package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils

import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.EventUiState

internal val eventUiStateMock = EventUiState(
    mode = EventUiState.Mode.Content,
    event = eventMock,
    timetable = periodicTimetableMock,
    dayText = UiText.Simple("Вторник"),
    timeText = "10:05 - 11:25",
    shareText = UiText.Simple("Пара: Математика\nТип занятия: Лекция\nВремя: 10:05 - 11:25 (Пара 2)")
)
