package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiEventProcessor
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.Initialize
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.widget.CurriculumDetailScreenWidget

@Composable
fun CurriculumDetailScreen(
    curriculumDetail: Route.Dialog.CurriculumDetail
) {
    val viewModel =
        hiltViewModel<CurriculumDetailViewModel, CurriculumDetailViewModel.Factory> { factory ->
            factory.create(curriculumDetail.curriculumId)
        }
    viewModel.Initialize()

    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackBarHostState = remember { SnackbarHostState() }

    UiEventProcessor(
        viewModel.uiEvent,
        snackBarHostState
    )

    CurriculumDetailScreenWidget(
        state = state,
        snackBarHostState = snackBarHostState,
        onAction = viewModel::onAction
    )
}
