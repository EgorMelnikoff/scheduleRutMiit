package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events

import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.model.HiddenEventVo

internal object HiddenEventsMock {
    val mock = HiddenEventsUiState(
        items = listOf(
            HiddenEventVo(
                eventId = 0,
                name = "Математика",
                description = "Лекция (Пятница, 13:45 - 15:05)"
            )
        )
    )
}