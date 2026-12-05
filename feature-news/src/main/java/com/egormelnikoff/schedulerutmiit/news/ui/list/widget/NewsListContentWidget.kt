package com.egormelnikoff.schedulerutmiit.news.ui.list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState
import androidx.compose.runtime.Composable
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyStaggeredGrid
import com.egormelnikoff.schedulerutmiit.news.domain.model.NewsShort
import com.egormelnikoff.schedulerutmiit.news.ui.list.NewsListAction

@Composable
internal fun NewsListContentWidget(
    paddingValues: PaddingValues,
    newsList: LazyPagingItems<NewsShort>,
    lazyListState: LazyStaggeredGridState,
    onAction: (NewsListAction) -> Unit
) {
    ScaffoldLazyStaggeredGrid(
        state = lazyListState,
        paddingValues = paddingValues
    ) {
        newsListItemsWidget(newsList, onAction)

        if (newsList.loadState.append is LoadState.Loading) {
            newsListLoadingItem()
        }
    }
}