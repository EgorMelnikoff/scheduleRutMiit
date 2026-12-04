package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.widget

import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.resolve
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.EventAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.EventUiState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.eventUiStateMock

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun EventHeaderWidget(
    state: EventUiState,
    onAction: (EventAction) -> Unit,
) {
    val shareText = state.shareText?.resolve()

    AppCenteredTopBar(
        navAction = {
            onAction(EventAction.OnBackClicked)
        },
        rounded = true,
        end = {
            IconButton(
                onClick = {
                    shareText?.let {
                        onAction(
                            EventAction.OnSendClicked(it)
                        )
                    }
                }
            ) {
                Icon(
                    modifier = Modifier.size(24.dp),
                    imageVector = AppTheme.icons.share,
                    contentDescription = null,
                    tint = AppTheme.colors.onBackground
                )
            }

            IconButton(
                onClick = {
                    onAction(EventAction.OnShowMoreDialog(true))
                }
            ) {
                Icon(
                    modifier = Modifier.size(24.dp),
                    imageVector = AppTheme.icons.moreVert,
                    contentDescription = null,
                    tint = AppTheme.colors.onBackground
                )
            }
        },
        bottomLevel = {
            EventNameWidget(eventState = state)
            SpacerHeight(AppTheme.paddings.padding4)
        }
    )
}

@Preview(locale = "ru")
@Composable
internal fun EventHeaderPreview() {
    PreviewLightTheme {
        EventHeaderWidget(eventUiStateMock) { }
    }
}
