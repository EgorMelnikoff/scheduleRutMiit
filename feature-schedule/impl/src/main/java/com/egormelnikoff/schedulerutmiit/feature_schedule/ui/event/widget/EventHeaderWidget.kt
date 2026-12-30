package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.widget

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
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
            AppIconButton(
                icon = AppTheme.icons.share,
                onClick = {
                    shareText?.let {
                        onAction(
                            EventAction.OnSendClicked(it)
                        )
                    }
                }
            )

            AppIconButton(
                icon = AppTheme.icons.moreVert,
                onClick = {
                    onAction(EventAction.OnShowMoreDialog(true))
                }
            )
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
