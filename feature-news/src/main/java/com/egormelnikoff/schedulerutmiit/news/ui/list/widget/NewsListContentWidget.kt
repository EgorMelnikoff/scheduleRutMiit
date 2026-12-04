package com.egormelnikoff.schedulerutmiit.news.ui.list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.runtime.Composable
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyStaggeredGrid
import com.egormelnikoff.schedulerutmiit.core.ui.theme.StatusBarProtection
import com.egormelnikoff.schedulerutmiit.news.domain.model.NewsShort
import com.egormelnikoff.schedulerutmiit.news.ui.list.NewsListAction

@Composable
internal fun NewsListContentWidget(
    paddingValues: PaddingValues,
    newsList: LazyPagingItems<NewsShort>,
    onAction: (NewsListAction) -> Unit
) {
    val newsListState = rememberLazyStaggeredGridState()

    ScaffoldLazyStaggeredGrid(
        state = newsListState,
        paddingValues = paddingValues
    ) {
        newsListItemsWidget(newsList, onAction)

        if (newsList.loadState.append is LoadState.Loading) {
            newsListLoadingItem()
        }
    }
}