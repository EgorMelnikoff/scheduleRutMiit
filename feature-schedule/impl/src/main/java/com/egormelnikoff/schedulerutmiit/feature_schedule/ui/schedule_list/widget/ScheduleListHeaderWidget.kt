package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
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
            IconButton(
                onClick = {
                    onAction(ScheduleListAction.OnMoreClicked)
                }
            ) {
                Icon(
                    modifier = Modifier.size(20.dp),
                    imageVector = AppTheme.icons.moreVert,
                    contentDescription = null,
                    tint = AppTheme.colors.onBackground
                )
            }
        },
        bottomLevel = {
            AppIsland(
                backgroundColor = AppTheme.colors.primaryContainer
            ) {
                AppCell(
                    contentPadding = PaddingValues(
                        start = AppTheme.paddings.padding16,
                        end = AppTheme.paddings.padding8,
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
                            IconButton(
                                onClick = {
                                    onAction(ScheduleListAction.OnAddClicked)
                                }
                            ) {
                                Icon(
                                    icon = AppTheme.icons.add,
                                    iconSize = 20.dp,
                                    iconColor = AppTheme.colors.onPrimaryContainer,
                                )
                            }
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