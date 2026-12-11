package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppAssistChip
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppChipStyle
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.common.model.EventVo
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.EventAction

internal fun LazyListScope.eventGroupsWidget(
    event: EventVo,
    onAction: (EventAction) -> Unit
) {
    if (!event.groups.isNullOrEmpty()) {
        val groups = event.groups

        item {
            AppColumnIslands(
                title = stringResource(R.string.schedule_groups),
                titleColor = AppTheme.colors.primary,
                withBackground = false,
                items = listOf {
                    FlowRow(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding4),
                        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding4)
                    ) {
                        groups.forEach { group ->
                            AppAssistChip (
                                title = group.name,
                                style = AppChipStyle.SURFACE_ACTION,
                                enabled = !event.isCustomEvent,
                                onClick = {
                                    onAction(
                                        EventAction.OnGroupClicked(group)
                                    )
                                }
                            )
                        }
                    }
                }
            )
        }
    }
}