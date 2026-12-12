package com.egormelnikoff.schedulerutmiit.search.ui.person

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiEventProcessor
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.Initialize
import com.egormelnikoff.schedulerutmiit.search.ui.person.widget.PersonScreenWidget


@Composable
fun PersonScreen(
    screen: Route.Dialog.Person
) {
    val viewModel = hiltViewModel<PersonViewModel, PersonViewModel.Factory> { factory ->
        factory.create(screen.personId)
    }

    viewModel.Initialize()

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val snackBarHostState = remember { SnackbarHostState() }

    UiEventProcessor(
        viewModel.uiEvent,
        snackBarHostState
    )

    PersonScreenWidget(
        state = state,
        snackbarHostState = snackBarHostState,
        onAction = { action ->
            viewModel.onAction(action)
        }
    )
}