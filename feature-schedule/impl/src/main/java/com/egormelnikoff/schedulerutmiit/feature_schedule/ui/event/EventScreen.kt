package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.Initialize
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.widget.EventScreenWidget
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.eventUiStateMock

@Composable
fun EventScreen(
    eventDetail: Route.Dialog.EventDetail
) {
    val viewModel =
        hiltViewModel<EventViewModel, EventViewModel.Factory> { factory ->
            factory.create(eventDetail.eventId, eventDetail.date)
        }
    viewModel.Initialize()

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    EventScreenWidget(
        state = state,
        onAction = { action ->
            viewModel.onAction(action)
        }
    )
}

@Preview(locale = "ru")
@Composable
internal fun EventScreenPreview() {
    PreviewLightTheme {
        EventScreenWidget(eventUiStateMock) { }
    }
}