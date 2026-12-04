package com.egormelnikoff.schedulerutmiit.news.ui.list

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.egormelnikoff.schedulerutmiit.core.ui.theme.StatusBarProtection
import com.egormelnikoff.schedulerutmiit.news.ui.list.widget.NewsListScreenWidget

@Composable
fun NewsScreen(
    contentPadding: PaddingValues,
) {
    val viewModel = hiltViewModel<NewsListViewModel>()
    val newsList = viewModel.newsListFlow.collectAsLazyPagingItems()

    NewsListScreenWidget(
        contentPadding = contentPadding,
        newsList = newsList,
        onAction = { action ->
            viewModel.onAction(action)
        }
    )

}