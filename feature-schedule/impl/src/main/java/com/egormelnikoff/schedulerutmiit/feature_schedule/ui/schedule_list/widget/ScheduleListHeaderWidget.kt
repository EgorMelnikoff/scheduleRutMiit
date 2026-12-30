package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Custom
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.ScheduleListAction

@Composable
internal fun ScheduleListHeaderWidget(
    onAction: (ScheduleListAction) -> Unit
) {
    AppCenteredTopBar(
        titleText = stringResource(R.string.schedule_your_schedules),
        rounded = true,
        navAction = {
            onAction(ScheduleListAction.OnBackClicked)
        },
        end = {
            AppIconButton(
                icon = AppTheme.icons.moreVert,
                onClick = {
                    onAction(ScheduleListAction.OnMoreClicked)
                }
            )
        },
        bottomLevel = {
            AppIsland(
                backgroundColor = AppTheme.colors.primaryContainer
            ) {
                AppCell(
                    contentPadding = PaddingValues(
                        start = AppTheme.paddings.padding16,
                        end = AppTheme.paddings.padding4,
                        top = AppTheme.paddings.padding6,
                        bottom = AppTheme.paddings.padding6
                    ),
                    start = {
                        Icon(
                            icon = AppTheme.icons.search,
                            iconSize = 20.dp,
                            iconColor = AppTheme.colors.onSurface
                        )
                    },
                    center = {
                        TextBlock(
                            text = stringResource(R.string.schedule_find),
                            typography = AppTheme.typography.titleSmall,
                        )
                    },
                    end = {
                        Custom {
                            AppIconButton(
                                icon = AppTheme.icons.add,
                                onClick = {
                                    onAction(ScheduleListAction.OnAddClicked)
                                }
                            )
                        }
                    },
                    showChevron = false,
                    onClick = {
                        onAction(ScheduleListAction.OnSearchClicked)
                    }
                )
            }
        }
    )
}