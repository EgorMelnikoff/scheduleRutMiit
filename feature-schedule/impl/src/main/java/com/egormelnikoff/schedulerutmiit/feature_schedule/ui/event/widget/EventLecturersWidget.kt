package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints.personImageUrl
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AsyncImage
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.common.model.EventVo
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.EventAction

internal fun LazyListScope.eventLecturersWidget(
    event: EventVo,
    onAction: (EventAction) -> Unit
) {
    if (!event.lecturers.isNullOrEmpty()) {
        val lecturers = event.lecturers
        item {
            AppColumnIslands(
                title = stringResource(R.string.schedule_lecturers),
                titleColor = AppTheme.colors.primary,
                items = lecturers.map { lecturer ->
                    {
                        AppCell(
                            contentPadding = PaddingValues(
                                horizontal = AppTheme.paddings.padding12,
                                vertical = AppTheme.paddings.padding8
                            ),
                            start = {
                                AsyncImage(
                                    imageUrl = personImageUrl(personId = lecturer.id),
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