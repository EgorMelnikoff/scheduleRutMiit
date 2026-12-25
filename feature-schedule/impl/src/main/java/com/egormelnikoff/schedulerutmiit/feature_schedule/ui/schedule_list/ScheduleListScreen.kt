package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiEventProcessor
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.Initialize
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.widget.ScheduleListScreenWidget

@Composable
fun ScheduleListScreen(
    screen: Route.Dialog.ScheduleList
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val viewModel = hiltViewModel<ScheduleListViewModel, ScheduleListViewModel.Factory> { factory ->
        factory.create(screen.isFromSchedule)
    }
    viewModel.Initialize()

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    UiEventProcessor(
        viewModel.uiEvent,
        snackbarHostState
    )

    ScheduleListScreenWidget(
        state = state,
        snackbarHostState = snackbarHostState,
        onAction = { action ->
            viewModel.onAction(action)
        }
    )
}