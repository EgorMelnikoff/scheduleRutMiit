package com.egormelnikoff.schedulerutmiit.search.ui.person.widget

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.egormelnikoff.schedulerutmiit.core.common.error.getMessage
import com.egormelnikoff.schedulerutmiit.core.ui.components.snackbar_host.AppSnackbarHost
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.widget.ErrorScreen
import com.egormelnikoff.schedulerutmiit.search.ui.person.PersonAction
import com.egormelnikoff.schedulerutmiit.search.ui.person.PersonUiState

@Composable
internal fun PersonScreenWidget(
    state: PersonUiState,
    snackbarHostState: SnackbarHostState,
    onAction: (PersonAction) -> Unit
) {
    AppScaffold(
        snackbar = {
            AppSnackbarHost(
                snackBarHostState = snackbarHostState
            )
        },
        footer = {
            if (state.mode is PersonUiState.Mode.Content && state.url.isNotEmpty()) {
                PersonFooterWidget(
                    profileUrl = state.url,
                    isProf = state.isProf,
                    onAction = onAction
                )
            }
        },
        header = {
            PersonHeaderWidget(
                onAction = onAction
            )
        }
    ) { paddingValues ->
        when (state.mode) {
            is PersonUiState.Mode.Error -> {
                ErrorScreen(
                    title = state.mode.appError.getMessage(LocalContext.current)
                )
            }

            is PersonUiState.Mode.Loading -> {
                PersonLoadingWidget(paddingValues)
            }

            is PersonUiState.Mode.Content -> {
                PersonScreenContentWidget(
                    paddingValues = paddingValues,
                    state = state
                )
            }
        }
    }
}