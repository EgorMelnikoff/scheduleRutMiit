package com.egormelnikoff.schedulerutmiit.tasks.ui.detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.Initialize
import com.egormelnikoff.schedulerutmiit.tasks.ui.detail.widget.TaskDetailScreenWidget

@Composable
fun TaskDetailScreen(
    screen: Route.Dialog.TaskDetail
) {
    val viewModel = hiltViewModel<TaskDetailViewModel, TaskDetailViewModel.Factory> { factory ->
        factory.create(screen.taskId, screen.date)
    }
    viewModel.Initialize()

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    TaskDetailScreenWidget(
        state = state,
        onAction = { action ->
            viewModel.onAction(action)
        }
    )
}
