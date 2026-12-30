package com.egormelnikoff.schedulerutmiit.search.ui.search.widget

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.snackbar_host.AppSnackbarHost
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.empty.EmptyScreen
import com.egormelnikoff.schedulerutmiit.search.R
import com.egormelnikoff.schedulerutmiit.search.ui.search.SearchAction
import com.egormelnikoff.schedulerutmiit.search.ui.search.SearchUiState

@Composable
internal fun SearchScreenContentWidget(
    state: SearchUiState,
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
            modifier = Modifier.fillMaxSize(),
            targetState = state,
            transitionSpec = {
                fadeIn() togetherWith fadeOut()
            }
        ) { searchState ->
            when (searchState.mode) {
                SearchUiState.Mode.Loading -> {
                    SearchLoadingWidget(
                        paddingValues = paddingValues
                    )
                }

                SearchUiState.Mode.EmptyQuery -> {
                    if (state.history.isEmpty()) {
                        EmptyScreen(
                            icon = AppTheme.icons.search,
                            paddingValues = paddingValues,
                            subtitle = stringResource(R.string.search_enter_your_query)
                        )
                    } else {
                        SearchHistoryWidget(
                            paddingValues = paddingValues,
                            history = state.history,
                            onAction = onAction
                        )
                    }
                }

                is SearchUiState.Mode.Content -> {
                    if (searchState.groups.isEmpty() && searchState.people.isEmpty()) {
                        EmptyScreen(
                            paddingValues = paddingValues,
                            subtitle = stringResource(R.string.search_nothing_found)
                        )
                    } else {
                        SearchContentWidget(
                            state = searchState,
                            paddingValues = paddingValues,
                            onAction = onAction
                        )
                    }
                }
            }
        }
    }
}