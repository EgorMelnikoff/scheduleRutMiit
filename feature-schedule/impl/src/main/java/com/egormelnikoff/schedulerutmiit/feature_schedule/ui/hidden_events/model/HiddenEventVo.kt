package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.model

import androidx.compose.runtime.Immutable

@Immutable
internal data class HiddenEventVo(
    val eventId: Long,
    val name: String,
    val description: String
)