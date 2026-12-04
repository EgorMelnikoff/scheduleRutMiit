package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event

internal data class HiddenEventsState(
    val items: List<Event> = emptyList()
)