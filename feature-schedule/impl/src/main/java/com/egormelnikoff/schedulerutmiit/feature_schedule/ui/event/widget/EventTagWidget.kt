package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.widget

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.ColorSelectorWidget
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.common.model.EventVo
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.EventAction

internal fun LazyListScope.eventTagWidget(
    event: EventVo,
    onAction: (EventAction) -> Unit
) {
    item {
        AppColumnIslands(
            title = stringResource(R.string.schedule_tag),
            titleColor = AppTheme.colors.primary,
            withBackground = false,
            items = listOf {
                ColorSelectorWidget(
                    currentSelected = event.tag,
                    onColorSelect = { tag ->
                        onAction(EventAction.OnTagChanged(tag))
                    }
                )
            }
        )
    }
}