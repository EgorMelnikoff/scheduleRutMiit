package com.egormelnikoff.schedulerutmiit.depts.ui.list

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.Initialize
import com.egormelnikoff.schedulerutmiit.depts.ui.list.widget.DeptListScreenWidget

@Composable
fun DeptListScreen() {
    val viewModel = hiltViewModel<DeptListViewModel>()
    viewModel.Initialize()

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    DeptListScreenWidget(
        state = state,
        onAction = { action ->
            viewModel.onAction(action)
        }
    )
}