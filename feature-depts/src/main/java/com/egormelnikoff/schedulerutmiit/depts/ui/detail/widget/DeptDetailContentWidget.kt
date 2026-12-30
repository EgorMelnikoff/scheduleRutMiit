package com.egormelnikoff.schedulerutmiit.depts.ui.detail.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.DeptDetailAction
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.DeptDetailUiState

@Composable
internal fun DeptDetailContentWidget(
    paddingValues: PaddingValues,
    state: DeptDetailUiState,
    onAction: (DeptDetailAction) -> Unit
) {
    ScaffoldLazyColumn(
        paddingValues = paddingValues
    ) {
        state.leader?.let { leader ->
            item {
                DeptDetailLeaderWidget(
                    leader = leader,
                    onAction = onAction
                )
            }
        }

        item {
            DeptDetailPeopleWidget(
                onAction = onAction
            )
        }

        if (state.places.isNotEmpty()) {
            item {
                DeptDetailPlaceWidget(
                    places = state.places,
                    onAction = onAction
                )
            }
        }

        state.contacts?.let { contacts ->
            item {
                DeptDetailContactsWidget(
                    contacts = contacts,
                    onAction = onAction
                )
            }
        }
    }
}