package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.review.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppBottomSheet
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.common.ModalDialogScheduleHeader
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.review.ReviewAction

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ReviewScheduleSheet(
    schedule: Schedule,
    onAction: (ReviewAction) -> Unit,
) {
    AppBottomSheet(
        isDarkTheme = true,
        showHandle = false,
        contentPadding = PaddingValues(
            top = AppTheme.paddings.padding8,
            bottom = AppTheme.paddings.padding12
        ),
        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding16),
        onDismiss = {
            onAction(
                ReviewAction.OnShowScheduleSheet(null)
            )
        }
    ) {
        ModalDialogScheduleHeader(
            schedule = schedule,
            timetable = null,
            isSavedSchedule = true,

            onDeleteSchedule = {
                onAction(
                    ReviewAction.OnDeleteSchedule(
                        schedule.id,
                        schedule.isDefault
                    )
                )
            },
            onOpenRenameDialog = {
                onAction(
                    ReviewAction.OnRenameScheduleClicked(
                        scheduleId = schedule.id
                    )
                )
            },
            onDismiss = {
                onAction(
                    ReviewAction.OnShowScheduleSheet(null)
                )
            }
        )
        AppColumnIslands(
            modifier = Modifier.padding(horizontal = AppTheme.paddings.padding16),
            items = buildList {
                if (!schedule.isDefault) {
                    add {
                        AppCell(

                            start = {
                                Icon(
                                    icon = AppTheme.icons.check,
                                    iconSize = 20.dp,
                                    iconColor = AppTheme.colors.onBackground
                                )
                            },
                            center = {
                                TextBlock(
                                    text = stringResource(R.string.schedule_make_default),
                                )
                            },
                            showChevron = false,
                            onClick = {
                                onAction(
                                    ReviewAction.OnSetSchedule(
                                        scheduleId = schedule.id,
                                        setDefault = true
                                    )
                                )
                            }
                        )
                    }
                }

                add {
                    AppCell(
                        start = {
                            Icon(
                                icon = AppTheme.icons.openPanel,
                                iconSize = 20.dp,
                                iconColor = AppTheme.colors.onBackground,
                            )
                        },
                        center = {
                            TextBlock(
                                text = stringResource(R.string.schedule_open),
                            )
                        },
                        onClick = {
                            onAction(
                                ReviewAction.OnSetSchedule(
                                    scheduleId = schedule.id,
                                    setDefault = false
                                )
                            )
                        }
                    )
                }
            }
        )
    }
}