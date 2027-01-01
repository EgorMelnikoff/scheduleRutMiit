package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints.personImageUrl
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppAssistChip
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppChipStyle
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.screen.image_viewer.widget.AsyncImage
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.common.model.EventVo
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.EventAction

internal fun LazyListScope.eventDataWidget(
    event: EventVo,
    onAction: (EventAction) -> Unit
) {
    if (event.isBaseWidgetVisible) {
        item {
            AppIsland(
                backgroundColor = AppTheme.colors.surface,
                shape = AppTheme.shapes.large
            ) {
                Column(
                    modifier = Modifier.padding(
                        AppTheme.paddings.padding16
                    ),
                    verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding12)
                ) {
                    if (!event.groups.isNullOrEmpty()) {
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
                                    event.groups.forEach { group ->
                                        AppAssistChip(
                                            title = group.name,
                                            style = AppChipStyle.ON_SURFACE,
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

                    if (!event.rooms.isNullOrEmpty()) {
                        AppColumnIslands(
                            backgroundColor = AppTheme.colors.primaryContainer,
                            title = stringResource(R.string.schedule_room),
                            titleColor = AppTheme.colors.primary,
                            items = event.rooms.map { room ->
                                {
                                    AppCell(
                                        contentPadding = PaddingValues(
                                            horizontal = AppTheme.paddings.padding12,
                                            vertical = AppTheme.paddings.padding16,
                                        ),
                                        center = {
                                            TextBlock(
                                                text = room.hint.ifBlank { room.name },
                                                maxLines = 2,
                                            )
                                        },
                                        onLongClick = {
                                            onAction(EventAction.OnRoomLongClicked(room))
                                        },
                                    )
                                }
                            }
                        )
                    }

                    if (!event.lecturers.isNullOrEmpty()) {
                        AppColumnIslands(
                            backgroundColor = AppTheme.colors.primaryContainer,
                            title = stringResource(R.string.schedule_lecturers),
                            titleColor = AppTheme.colors.primary,
                            items = event.lecturers.map { lecturer ->
                                {
                                    AppCell(
                                        contentPadding = PaddingValues(
                                            horizontal = AppTheme.paddings.padding12,
                                            vertical = AppTheme.paddings.padding8
                                        ),
                                        start = {
                                            val painter = rememberAsyncImagePainter(personImageUrl(personId = lecturer.id))

                                            AsyncImage(
                                                painter = painter,
                                                imageSize = 36.dp,
                                                imageTitle = lecturer.fullFio
                                            )
                                        },
                                        center = {
                                            TextBlock(
                                                text = lecturer.fullFio,
                                                maxLines = 2,
                                            )
                                        },
                                        onLongClick = {
                                            onAction(EventAction.OnLecturerLongClicked(lecturer))
                                        },
                                        onClick = if (!event.isCustomEvent) {
                                            {
                                                onAction(EventAction.OnLecturerClicked(lecturer))
                                            }
                                        } else null,
                                    )
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}