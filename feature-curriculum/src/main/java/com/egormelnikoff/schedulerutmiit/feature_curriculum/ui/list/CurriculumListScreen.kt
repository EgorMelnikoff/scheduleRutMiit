package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiEventProcessor
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.Initialize
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.widget.CurriculumListScreenWidget

@Composable
fun CurriculumListScreen(
    contentPadding: PaddingValues
) {
    val viewModel = hiltViewModel<CurriculumListViewModel>()
    viewModel.Initialize()
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val savedPlans by viewModel.savedPlans.collectAsStateWithLifecycle()

    val snackBarHostState = remember { SnackbarHostState() }

    UiEventProcessor(
        viewModel.uiEvent,
        snackBarHostState
    )

    CurriculumListScreenWidget(
        state = state,
        savedPlans = savedPlans,
        contentPadding = contentPadding,
        onAction = viewModel::onAction
    )
}
