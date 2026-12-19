package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.widget

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.button_row.AppButtonRow
import com.egormelnikoff.schedulerutmiit.core.ui.components.button_row.AppButtonRowStyle
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.addEventStateMock

@Composable
internal fun RecurrenceWidget(
    maxInterval: Int,
    currentInterval: Int,
    currentPeriod: Int,
    onSelectInterval: (Int) -> Unit,
    onSelectPeriod: (Int) -> Unit
) {
    Column {
        AppIsland(
            backgroundColor = Color.Unspecified,
            title = stringResource(R.string.schedule_repetition),
        ) {
            AppButtonRow(
                style = AppButtonRowStyle.SECONDARY_CONTAINER,
                selectedElement = currentInterval,
                elements = (1..maxInterval).toList(),
                onClick = { element ->
                    onSelectInterval(element)
                },
                label = { element ->
                    Text(
                        text = if (element.second == 1) {
                            stringResource(R.string.schedule_every_week)
                        } else {
                            stringResource(R.string.schedule_once_week, element.second)
                        },
                        style = AppTheme.typography.bodyMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            )
        }
        SpacerHeight(AppTheme.paddings.padding12)
        AnimatedVisibility(
            visible = currentInterval > 1,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            Column {
                AppColumnIslands(
                    title = stringResource(R.string.schedule_week, ""),
                    withBackground = false,
                    items = listOf {
                        AppButtonRow(
                            selectedElement = currentPeriod,
                            elements = (1..maxInterval).toList(),
                            onClick = { element ->
                                onSelectPeriod(element)
                            },
                            label = { element ->
                                Text(
                                    text = element.second.toString(),
                                    style = AppTheme.typography.bodyMedium
                                )
                            }
                        )
                    }
                )
            }
        }
    }
}

@Preview(locale = "ru")
@Composable
fun RecurrenceWidgetPreview() {
    PreviewLightTheme {
        RecurrenceWidget(
            maxInterval = addEventStateMock.timetable.recurrence?.interval ?: 2,
            currentInterval = addEventStateMock.editForm.interval,
            currentPeriod = addEventStateMock.editForm.period,
            onSelectInterval = {},
            onSelectPeriod = {},
        )
    }
}

