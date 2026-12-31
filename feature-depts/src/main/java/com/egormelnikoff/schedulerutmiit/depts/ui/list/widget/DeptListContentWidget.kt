package com.egormelnikoff.schedulerutmiit.depts.ui.list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.depts.ui.list.DeptListAction
import com.egormelnikoff.schedulerutmiit.depts.ui.list.DeptListUiState

@Composable
internal fun DeptListContentWidget(
    paddingValues: PaddingValues,
    state: DeptListUiState,
    onAction: (DeptListAction) -> Unit
) {
    ScaffoldLazyColumn(
        paddingValues = paddingValues
    ) {
        items(
            items = state.deptList,
            key = { it.name }
        ) { deptGroup ->
            if (state.isFilterApplied) {
                DeptListFilteredGroupWidget(
                    deptGroup = deptGroup,
                    onAction = onAction
                )
            } else {
                DeptListItemWidget(
                    deptGroup = deptGroup,
                    onAction = onAction
                )
            }
        }
    }
}