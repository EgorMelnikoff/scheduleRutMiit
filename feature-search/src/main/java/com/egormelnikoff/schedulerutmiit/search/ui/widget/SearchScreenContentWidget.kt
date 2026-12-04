package com.egormelnikoff.schedulerutmiit.search.ui.widget

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.snackbar_host.AppSnackbarHost
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.EmptyScreen
import com.egormelnikoff.schedulerutmiit.search.R
import com.egormelnikoff.schedulerutmiit.search.domain.model.SearchQuery
import com.egormelnikoff.schedulerutmiit.search.ui.SearchAction
import com.egormelnikoff.schedulerutmiit.search.ui.SearchState

@Composable
internal fun SearchScreenContentWidget(
    state: SearchState,
    history: List<SearchQuery>,
    snackBarHostState: SnackbarHostState,
    onAction: (SearchAction) -> Unit
) {
    AppScaffold(
        header = {
            AppCenteredTopBar(
                navAction = {
                    onAction(SearchAction.OnBackClicked)
                },
                rounded = true,
                titleText = stringResource(R.string.search_title),
                bottomLevel = {
                    SearchHeaderWidget(
                        state = state,
                        onAction = onAction
                    )
                }
            )
        },
        snackbar = {
            AppSnackbarHost(
                snackBarHostState = snackBarHostState
            )
        }
    ) { paddingValues ->
        AnimatedContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = AppTheme.paddings.padding8),
            targetState = state,
            transitionSpec = {
                fadeIn() togetherWith fadeOut()
            }
        ) { searchState ->
            when {
                searchState.isLoading -> {
                    SearchLoadingWidget(
                        paddingValues = paddingValues
                    )
                }

                searchState.isEmptyQuery && history.isEmpty() -> {
                    EmptyScreen(
                        imageVector = AppTheme.icons.search,
                        paddingValues = paddingValues,
                        subtitle = stringResource(R.string.search_enter_your_query)
                    )
                }

                searchState.isEmptyQuery -> {
                    SearchHistoryWidget(
                        paddingValues = paddingValues,
                        history = history,
                        onAction = onAction
                    )
                }

                searchState.groups.isEmpty() && searchState.people.isEmpty() ->
                    EmptyScreen(
                        paddingValues = paddingValues,
                        subtitle = stringResource(R.string.search_nothing_found)
                    )

                else -> {
                    SearchContentWidget(
                        state = state,
                        paddingValues = paddingValues,
                        onAction = onAction
                    )
                }
            }
        }
    }
}