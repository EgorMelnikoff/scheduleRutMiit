package com.egormelnikoff.schedulerutmiit.search.ui.person_list

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.Initialize
import com.egormelnikoff.schedulerutmiit.search.ui.person_list.widget.PersonListScreenWidget

@Composable
fun PersonListScreen(
    screen: Route.Dialog.PersonList
) {
    val viewModel = hiltViewModel<PersonListViewModel, PersonListViewModel.Factory> { factory ->
        factory.create(screen.deptId, screen.deptName)
    }

    viewModel.Initialize()

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    PersonListScreenWidget(
        state = state,
        onAction = { action ->
            viewModel.onAction(action)
        }
    )
}