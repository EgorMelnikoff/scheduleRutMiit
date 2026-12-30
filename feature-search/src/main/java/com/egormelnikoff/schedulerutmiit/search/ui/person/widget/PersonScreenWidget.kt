package com.egormelnikoff.schedulerutmiit.search.ui.person.widget

import androidx.compose.runtime.Composable
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.ErrorScreen
import com.egormelnikoff.schedulerutmiit.search.ui.person.PersonAction
import com.egormelnikoff.schedulerutmiit.search.ui.person.PersonUiState

@Composable
internal fun PersonScreenWidget(
    state: PersonUiState,
    onAction: (PersonAction) -> Unit
) {
    AppScaffold(
        footer = {
            if (state.mode is PersonUiState.Mode.Content && state.url.isNotEmpty() && state.isProf) {
                PersonFooterWidget(
                    onAction = onAction
                )
            }
        },
        header = {
            PersonHeaderWidget(
                state = state,
                onAction = onAction
            )
        }
    ) { paddingValues ->
        when (state.mode) {
            is PersonUiState.Mode.Error -> {
                ErrorScreen(
                    appError = state.mode.appError,
                )
            }

            is PersonUiState.Mode.Loading -> {
                PersonLoadingWidget(paddingValues)
            }

            is PersonUiState.Mode.Content -> {
                PersonScreenContentWidget(
                    paddingValues = paddingValues,
                    state = state,
                    onAction = onAction
                )
            }
        }
    }
}