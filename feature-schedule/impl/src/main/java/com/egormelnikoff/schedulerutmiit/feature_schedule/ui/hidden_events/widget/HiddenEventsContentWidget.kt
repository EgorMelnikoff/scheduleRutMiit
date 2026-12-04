package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.widget

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.HiddenEventsAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.model.HiddenEventVo

internal fun LazyListScope.hiddenEventsContentWidget(
    items: List<HiddenEventVo>,
    onAction: (HiddenEventsAction) -> Unit
) {
    items(items) { event ->
        HiddenEventItemWidget(
            event, onAction
        )
    }
}