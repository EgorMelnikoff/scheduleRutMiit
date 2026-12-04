package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.widget

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppFilterChip
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.resolve
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.EventUiState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.eventUiStateMock

@Composable
internal fun EventNameWidget(
    modifier: Modifier = Modifier,
    eventState: EventUiState,
) {
    eventState.event?.let { event ->
        Column(modifier = modifier) {
            event.typeName?.let { typeName ->
                Text(
                    text = typeName,
                    style = AppTheme.typography.bodyMedium,
                    color = AppTheme.colors.onPrimaryContainer,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 2
                )
                SpacerHeight(AppTheme.paddings.padding8)
            }

            Text(
                text = event.name,
                style = AppTheme.typography.titleLarge,
                color = AppTheme.colors.onBackground,
                overflow = TextOverflow.Ellipsis,
                maxLines = 2
            )

            SpacerHeight(AppTheme.paddings.padding16)

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding4)
            ) {
                eventState.dayText?.let { dayText ->
                    AppFilterChip(
                        imageVector = AppTheme.icons.calendar,
                        title = dayText.resolve(),
                        hasBorder = true,
                    )
                }
                eventState.timeText?.let {
                    AppFilterChip(
                        imageVector = AppTheme.icons.time,
                        title = eventState.timeText,
                        hasBorder = true,
                    )
                }
            }
        }
    }
}


@Preview
@Composable
internal fun EventScreenPreview() {
    PreviewLightTheme {
        EventNameWidget(eventState = eventUiStateMock)
    }
}
