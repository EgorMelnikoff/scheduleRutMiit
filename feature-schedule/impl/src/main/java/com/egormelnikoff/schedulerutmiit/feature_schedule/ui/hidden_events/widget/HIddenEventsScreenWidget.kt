package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.widget

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.HiddenEventsAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.HiddenEventsMock
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.HiddenEventsUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun HiddenEventsScreenWidget(
    state: HiddenEventsUiState,
    onAction: (HiddenEventsAction) -> Unit
) {
    AppScaffold(
        header = {
            AppCenteredTopBar(
                titleText = stringResource(R.string.schedule_hidden_events),
                rounded = true,
                navAction = {
                    onAction(HiddenEventsAction.OnBackClicked)
                }
            )
        }
    ) { paddingValues ->
        ScaffoldLazyColumn(
            paddingValues = paddingValues
        ) {
            if (state.items.isNotEmpty()) {
                hiddenEventsContentWidget(state.items, onAction)
            } else {
                hiddenEventsEmptyWidget(paddingValues)
            }
        }
    }
}

@Preview(locale = "ru")
@Composable
internal fun HiddenEventsScreenWidgetPreview() {
    PreviewLightTheme {
        HiddenEventsScreenWidget(HiddenEventsMock.mock) { }
    }
}

@Preview(locale = "ru")
@Composable
fun HiddenEventsScreenEmptyWidgetPreview() {
    PreviewLightTheme {
        HiddenEventsScreenWidget(HiddenEventsMock.mock) { }
    }
}