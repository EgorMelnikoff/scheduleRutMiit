package com.egormelnikoff.schedulerutmiit.search.ui.person_list.widget

import androidx.compose.runtime.Composable
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.egormelnikoff.schedulerutmiit.core.common.error.toAppError
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.ErrorScreen
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.toVo
import com.egormelnikoff.schedulerutmiit.search.ui.person_list.PersonListAction
import com.egormelnikoff.schedulerutmiit.search.ui.person_list.PersonListUiState

@Composable
internal fun PersonListScreenWidget(
    state: PersonListUiState,
    onAction: (PersonListAction) -> Unit
) {
    val people = state.people?.collectAsLazyPagingItems()

    AppScaffold(
        header = {
            PersonListHeaderWidget(
                hasContent = people?.loadState?.refresh is LoadState.NotLoading,
                state = state,
                onAction = onAction
            )
        }
    ) { paddingValues ->
        when (people?.loadState?.refresh) {
            is LoadState.Loading -> {
                PersonListShimmerWidget(
                    paddingValues = paddingValues
                )
            }

            is LoadState.Error -> {
                val error = people.loadState.refresh as LoadState.Error
                val appError = error.error.toAppError()

                ErrorScreen(
                    appError = appError.toVo(),
                    paddingValues = paddingValues
                )
            }

            is LoadState.NotLoading -> {
                PersonListContentWidget(
                    paddingValues = paddingValues,
                    people = people,
                    onAction = onAction
                )
            }

            else -> {}
        }
    }

    if (state.isFilterSheetVisible) {
        PersonListSheetWidget(
            state = state,
            onAction = onAction
        )
    }
}