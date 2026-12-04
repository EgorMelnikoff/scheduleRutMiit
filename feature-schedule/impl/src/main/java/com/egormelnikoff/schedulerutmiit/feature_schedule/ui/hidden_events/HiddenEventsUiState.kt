package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.model.HiddenEventVo

@Immutable
internal data class HiddenEventsUiState(
    val items: List<HiddenEventVo>
)