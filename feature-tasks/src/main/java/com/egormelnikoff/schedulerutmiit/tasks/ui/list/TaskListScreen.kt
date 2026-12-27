package com.egormelnikoff.schedulerutmiit.tasks.ui.list

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.Initialize
import com.egormelnikoff.schedulerutmiit.tasks.ui.list.widget.TaskListScreenWidget

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen() {
    val viewModel = hiltViewModel<TaskListViewModel>()
    viewModel.Initialize()
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    TaskListScreenWidget(
        state = state,
        onAction = { action ->
            viewModel.onAction(action)
        }
    )
}