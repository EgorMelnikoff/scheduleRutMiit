package com.egormelnikoff.schedulerutmiit.depts.ui.list.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.ErrorScreen
import com.egormelnikoff.schedulerutmiit.depts.R
import com.egormelnikoff.schedulerutmiit.depts.ui.list.DeptListAction
import com.egormelnikoff.schedulerutmiit.depts.ui.list.DeptListUiState

@Composable
internal fun DeptListScreenWidget(
    state: DeptListUiState,
    onAction: (DeptListAction) -> Unit
) {
    AppScaffold(
        header = {
            DeptListHeaderWidget(
                state = state,
                onAction = onAction
            )
        }
    ) { paddingValues ->
        when (state.mode) {
            DeptListUiState.Mode.Content -> {
                DeptListContentWidget(
                    paddingValues = paddingValues,
                    state = state,
                    onAction = onAction
                )
            }

            is DeptListUiState.Mode.Error -> {
                ErrorScreen(
                    appError = state.mode.error,
                    paddingValues = paddingValues,
                    retryText = stringResource(R.string.depts_retry),
                    onRetry = {
                        onAction(DeptListAction.OnRetryClicked)
                    }
                )
            }
            DeptListUiState.Mode.Loading -> {
                DeptListShimmerWidget(
                    paddingValues = paddingValues
                )
            }
        }

        state.filterSheet?.let { sheet ->
            DeptListFilterSheetWidget(
                sheet = sheet,
                onAction = onAction
            )
        }
    }
}
