package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule

@Composable
internal fun SchedulesWidget(
    schedules: List<Schedule>,
    onClickItem: (Schedule) -> Unit
) {
    AppColumnIslands(
        items = schedules.map { schedule ->
            {
                AppCell(
                    start = {
                        Icon(
                            icon = when (schedule.type) {
                                ScheduleType.GROUP -> AppTheme.icons.group

                                ScheduleType.PERSON -> AppTheme.icons.person

                                ScheduleType.ROOM -> AppTheme.icons.room

                                ScheduleType.MY -> AppTheme.icons.edit
                            },
                            iconSize = 16.dp,
                            iconColor = AppTheme.colors.onPrimaryContainer
                        )
                    },
                    center = {
                        TextBlock(
                            text = schedule.shortName,
                            maxLines = 1,
                        )
                    },
                    end = {
                        if (schedule.isDefault) {
                            Icon(
                                icon =  AppTheme.icons.check,
                                iconSize = 20.dp,
                                iconColor = AppTheme.colors.primary
                            )
                        }
                    },
                    onClick = {
                        onClickItem(schedule)
                    }
                )
            }
        }
    )
}