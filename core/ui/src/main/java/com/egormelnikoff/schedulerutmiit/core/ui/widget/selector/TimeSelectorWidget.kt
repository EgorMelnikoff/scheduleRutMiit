package com.egormelnikoff.schedulerutmiit.core.ui.widget.selector

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.common.consts.DateTimeFormatters.hourMinuteFormatter
import com.egormelnikoff.schedulerutmiit.core.ui.R
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppRowIslands
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import java.time.LocalTime

@Composable
fun TimeSelector(
    startTime: LocalTime?,
    endTime: LocalTime?,
    onShowDialogStartTime: (Boolean) -> Unit,
    onShowDialogEndTime: (Boolean) -> Unit,
    focusManager: FocusManager
) {
    AppRowIslands(
        title = stringResource(R.string.ui_time),
        backgroundColor = AppTheme.colors.primaryContainer,
        items = listOf(
            {
                AppCell(
                    showChevron = false,
                    contentPadding = PaddingValues(
                        horizontal = AppTheme.paddings.padding12,
                        vertical = AppTheme.paddings.padding16,
                    ),
                    start = {
                        Icon(
                            icon = AppTheme.icons.time,
                            iconSize = 20.dp,
                            iconColor = AppTheme.colors.onBackground
                        )
                    },
                    center = {
                        TextBlock(
                            text = startTime?.format(hourMinuteFormatter)
                                ?: stringResource(R.string.ui_start_time),
                            typography = AppTheme.typography.titleSmall,
                        )
                    },
                    onClick = {
                        onShowDialogStartTime(true)
                        focusManager.clearFocus()
                    }
                )
            }, {
                AppCell(
                    showChevron = false,
                    start = {
                        Icon(
                            icon = AppTheme.icons.time,
                            iconSize = 20.dp,
                            iconColor = AppTheme.colors.onBackground
                        )
                    },
                    contentPadding = PaddingValues(
                        horizontal = AppTheme.paddings.padding12,
                        vertical = AppTheme.paddings.padding16,
                    ),
                    center = {
                        TextBlock(
                            text = endTime?.format(hourMinuteFormatter)
                                ?: stringResource(R.string.ui_end_time),
                            typography = AppTheme.typography.titleSmall,
                        )
                    },
                    onClick = {
                        onShowDialogEndTime(true)
                        focusManager.clearFocus()
                    }
                )
            }
        )
    )
}