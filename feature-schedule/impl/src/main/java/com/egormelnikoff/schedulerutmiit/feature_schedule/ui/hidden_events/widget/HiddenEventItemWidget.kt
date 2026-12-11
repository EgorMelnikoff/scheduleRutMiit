package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.widget

import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.CenterContent
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.IconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.HiddenEventsAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.model.HiddenEventVo

@Composable
internal fun HiddenEventItemWidget(
    hiddenEvent: HiddenEventVo,
    onAction: (HiddenEventsAction) -> Unit
) {
    AppIsland(
        backgroundColor = AppTheme.colors.surface
    ) {
        AppCell(
            showChevron = false,
            center = {
                CenterContent(
                    title = {
                        TextBlock(
                            text = hiddenEvent.name,
                            maxLines = 1,
                        )
                    },
                    subtitle = {
                        TextBlock(
                            text = hiddenEvent.description,
                            maxLines = 2,
                            typography = AppTheme.typography.bodyMedium,
                            color = AppTheme.colors.onPrimaryContainer,
                        )
                    },
                )
            },
            end = {
                IconButton(
                    icon = AppTheme.icons.visibility,
                    iconButtonColors = IconButtonDefaults.iconButtonColors().copy(
                        contentColor = AppTheme.colors.onPrimaryContainer
                    ),
                    iconSize = 24.dp
                ) {
                    onAction(HiddenEventsAction.OnShowEvent(hiddenEvent.eventId))
                }
            },
        )
    }
}