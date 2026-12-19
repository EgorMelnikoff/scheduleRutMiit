package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.review.widget

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppGridIslands
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppRowIslands
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.review.ReviewAction

internal fun LazyListScope.reviewActionsWidget(
    onChangeTopBarVisibility: (Float) -> Unit,
    onAction: (ReviewAction) -> Unit
) {
    item {
        Box(
            modifier = Modifier
                .padding(
                    vertical = AppTheme.paddings.padding8,
                    horizontal = AppTheme.paddings.padding16
                )
                .onGloballyPositioned { coordinates ->
                    val y = coordinates.positionInWindow().y

                    onChangeTopBarVisibility(y)
                }
        ) {
            AppGridIslands(
                title = stringResource(R.string.schedule_title_list),
                items = listOf(
                    listOf(
                        {
                            AppCell(
                                contentPadding = PaddingValues(
                                    AppTheme.paddings.padding16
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
                                        text = stringResource(R.string.schedule_find_short),
                                        typography = AppTheme.typography.titleSmall,
                                    )
                                },
                                showChevron = false,
                                onClick = {
                                    onAction(ReviewAction.OnFindScheduleClicked)
                                }
                            )
                        },
                        {
                            AppCell(
                                contentPadding = PaddingValues(
                                    AppTheme.paddings.padding16
                                ),
                                start = {
                                    Icon(
                                        icon = AppTheme.icons.add,
                                        iconSize = 20.dp,
                                        iconColor = AppTheme.colors.onSurface
                                    )
                                },
                                center = {
                                    TextBlock(
                                        text = stringResource(R.string.schedule_create),
                                        typography = AppTheme.typography.titleSmall,
                                    )
                                },
                                showChevron = false,
                                onClick = {
                                    onAction(ReviewAction.OnCreateScheduleClicked)
                                }
                            )
                        }
                    ),
                    listOf {
                        AppCell(
                            contentPadding = PaddingValues(
                                AppTheme.paddings.padding16
                            ),
                            start = {
                                Icon(
                                    icon = AppTheme.icons.list,
                                    iconSize = 20.dp,
                                    iconColor = AppTheme.colors.onSurface
                                )
                            },
                            center = {
                                TextBlock(
                                    text = stringResource(R.string.schedule_saved),
                                    typography = AppTheme.typography.titleSmall,
                                )
                            },
                            showChevron = false,
                            onClick = {
                                onAction(ReviewAction.OnSavedSchedulesClicked)
                            }
                        )
                    }
                )
            )
            AppRowIslands(
                items = listOf(
                    {

                    }, {

                    }
                ),
            )
        }
    }
}