package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.Initialize
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events.widget.HiddenEventsScreenWidget

@Composable
fun HiddenEventsScreen(
    hiddenEventsList: Route.Dialog.HiddenEventsList
) {
    val viewModel = hiltViewModel<HiddenEventsViewModel, HiddenEventsViewModel.Factory> { factory ->
        factory.create(hiddenEventsList.timetableId)
    }
    viewModel.Initialize()

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    HiddenEventsScreenWidget(
        state = state,
        onAction = { action ->
            viewModel.onAction(action)
        }
    )
}

@Preview(locale = "ru")
@Composable
internal fun HiddenEventsScreenPreview() {
    PreviewLightTheme{
        HiddenEventsScreenWidget(HiddenEventsMock.mock) { }
    }
}