package com.egormelnikoff.schedulerutmiit.depts.ui.detail.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.ErrorScreen
import com.egormelnikoff.schedulerutmiit.depts.R
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.DeptDetailAction
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.DeptDetailUiState

@Composable
internal fun DeptDetailScreenWidget(
    state: DeptDetailUiState,
    onAction: (DeptDetailAction) -> Unit
) {
    AppScaffold(
        header = {
            DeptDetailHeaderWidget(
                state = state,
                onAction = onAction
            )
        },
        footer = if (state.mode is DeptDetailUiState.Mode.Content && state.hasAboutInfo) {
            {
                DeptDetailFooterWidget(
                    onAction = onAction
                )
            }
        } else {
            null
        }
    ) { paddingValues ->
        when (state.mode) {
            DeptDetailUiState.Mode.Content -> {
                DeptDetailContentWidget(
                    paddingValues = paddingValues,
                    state = state,
                    onAction = onAction
                )
            }

            is DeptDetailUiState.Mode.Error -> {
                ErrorScreen(
                    paddingValues = paddingValues,
                    appError = state.mode.appError,
                    retryText = stringResource(R.string.depts_retry),
                    onRetry = {
                        onAction(DeptDetailAction.OnReloadClicked)
                    },
                )
            }

            DeptDetailUiState.Mode.Loading -> {
                DeptDetailShimmerWidget(
                    paddingValues = paddingValues
                )
            }
        }
    }

    state.aboutSheet?.let {
        DeptDetailAboutSheet(
            aboutSheet = it,
            onDismiss = {
                onAction(DeptDetailAction.OnSheetDismiss)
            }
        )
    }

    if (state.showContactsSheet && state.contacts != null) {
        DeptDetailContactsSheet(
            contacts = state.contacts,
            onAction = onAction
        )
    }
}