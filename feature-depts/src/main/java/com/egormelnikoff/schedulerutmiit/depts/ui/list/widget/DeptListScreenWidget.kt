package com.egormelnikoff.schedulerutmiit.depts.ui.list.widget

import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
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
            AppCenteredTopBar(
                navAction = {
                    onAction(DeptListAction.OnBackCLicked)
                },
                rounded = true,
                titleText = stringResource(R.string.depts_structure)
            )
        }
    ) { paddingValues ->
        when (state.mode) {
            DeptListUiState.Mode.Content -> {
                ScaffoldLazyColumn(
                    paddingValues = paddingValues
                ) {
                    items(state.deptList) { deptGroup ->
                        DeptListItemWidget(
                            deptGroup = deptGroup,
                            onAction = onAction
                        )
                    }
                }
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

    }
}