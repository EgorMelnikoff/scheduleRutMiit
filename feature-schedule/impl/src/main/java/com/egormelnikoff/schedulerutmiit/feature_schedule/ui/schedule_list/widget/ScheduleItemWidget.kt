package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.badge.AppBadge
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.CenterContent
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Custom
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.resolve
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.ScheduleListAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.ScheduleListMock
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.model.ScheduleItemVo

@Composable
internal fun ScheduleItemWidget(
    schedule: ScheduleItemVo,
    onAction: (ScheduleListAction) -> Unit
) {
    AppIsland(
        backgroundColor = AppTheme.colors.surface,
        shape = AppTheme.shapes.large,
        onClick = {
            onAction(ScheduleListAction.OnScheduleItemClicked(schedule.id))
        }
    ) {
        Column {
            AppCell(
                start = {
                    Custom {
                        RadioButton(
                            selected = schedule.isSelected,
                            onClick = {
                                onAction(ScheduleListAction.OnScheduleItemClicked(schedule.id))
                            }
                        )
                    }
                },
                center = {
                    CenterContent(
                        title = {
                            TextBlock(
                                text = schedule.name,
                            )
                        },
                        subtitle = schedule.description?.let { description ->
                            {
                                TextBlock(
                                    text = description.resolve(),
                                    typography = AppTheme.typography.bodyMedium,
                                    color = AppTheme.colors.onPrimaryContainer,
                                )
                            }
                        },
                    )
                },
                end = {
                    Custom {
                        IconButton(
                            onClick = {
                                onAction(ScheduleListAction.OnScheduleMoreClicked(schedule.id))
                            }
                        ) {
                            Icon(
                                modifier = Modifier.size(24.dp),
                                imageVector = AppTheme.icons.moreHoriz,
                                contentDescription = null,
                                tint = AppTheme.colors.onPrimaryContainer,
                            )
                        }
                    }
                },
                contentPadding = PaddingValues(
                    vertical = AppTheme.paddings.padding12,
                    horizontal = AppTheme.paddings.padding16
                )
            )
            Row(
                modifier = Modifier.padding(
                    start = AppTheme.paddings.padding16,
                    end = AppTheme.paddings.padding16,
                    bottom = AppTheme.paddings.padding12
                ),
                horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8)
            ) {
                if (schedule.isDefault) {
                    AppBadge(
                        icon = AppTheme.icons.starFill,
                        title = stringResource(R.string.schedule_default)
                    )
                }

                if (schedule.type != null) {
                    AppBadge(
                        title = schedule.type.resolve()
                    )
                }

            }

            SpacerHeight(AppTheme.paddings.padding4)
            Box(
                modifier = Modifier.padding(
                    horizontal = AppTheme.paddings.padding12
                )
            ) {
                if (schedule.timetables.isNotEmpty()) {
                    TimetablesWidget(
                        schedule = schedule,
                        onAction = onAction
                    )
                } else {
                    TimetablesEmptyWidget()
                }
            }
            SpacerHeight(AppTheme.paddings.padding12)
        }
    }
}

@Composable
private fun TimetablesWidget(
    schedule: ScheduleItemVo,
    onAction: (ScheduleListAction) -> Unit
) {
    AppColumnIslands(
        backgroundColor = AppTheme.colors.primaryContainer,
        items = schedule.timetables.map { timetable ->
            {
                AppCell(
                    contentPadding = PaddingValues(
                        horizontal = AppTheme.paddings.padding12,
                        vertical = AppTheme.paddings.padding8
                    ),
                    center = {
                        CenterContent(
                            title = {
                                TextBlock(
                                    text = timetable.name,
                                )
                            },
                            subtitle = timetable.description?.let { description ->
                                {
                                    TextBlock(
                                        text = description,
                                        typography = AppTheme.typography.bodyMedium,
                                        color = AppTheme.colors.onPrimaryContainer,
                                    )
                                }
                            },
                        )
                    },
                    onClick = {
                        onAction(
                            ScheduleListAction.OnTimetableClicked(
                                scheduleId = schedule.id,
                                timetableId = timetable.id
                            )
                        )
                    }
                )
            }
        }
    )
}

@Composable
private fun TimetablesEmptyWidget() {
    AppIsland(
        backgroundColor = AppTheme.colors.primaryContainer
    ) {
        AppCell(
            contentPadding = PaddingValues(
                horizontal = AppTheme.paddings.padding12,
                vertical = AppTheme.paddings.padding8
            ),
            center = {
                TextBlock(
                    text = stringResource(R.string.schedule_no_timetables),
                    typography = AppTheme.typography.bodyMedium,
                    color = AppTheme.colors.onPrimaryContainer,
                )
            },
        )
    }
}

@Preview
@Composable
internal fun ScheduleItemWidgetPreview() {
    PreviewLightTheme {
        ScheduleItemWidget(
            schedule = ScheduleListMock.item,
            onAction = {}
        )
    }
}