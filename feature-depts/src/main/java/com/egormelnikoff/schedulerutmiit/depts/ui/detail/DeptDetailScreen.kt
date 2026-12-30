package com.egormelnikoff.schedulerutmiit.depts.ui.detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.Initialize
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.widget.DeptDetailScreenWidget

@Composable
fun DeptDetailScreen(
    screen: Route.Dialog.DeptDetail
) {
    val viewModel = hiltViewModel<DeptDetailViewModel, DeptDetailViewModel.Factory> { factory ->
            factory.create(screen.deptId)
        }
    viewModel.Initialize()

    val state by viewModel.uiState.collectAsStateWithLifecycle()


    DeptDetailScreenWidget(
        state = state,
        onAction = { action ->
            viewModel.onAction(action)
        }
    )
}