package com.egormelnikoff.schedulerutmiit.news.ui.list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyStaggeredGrid
import com.egormelnikoff.schedulerutmiit.news.R
import com.egormelnikoff.schedulerutmiit.news.domain.model.NewsShort
import com.egormelnikoff.schedulerutmiit.news.ui.list.NewsListAction
import com.egormelnikoff.schedulerutmiit.news.ui.list.widget.newsListItemsWidget
import com.egormelnikoff.schedulerutmiit.news.ui.list.widget.newsListLoadingItem

@Composable
internal fun NewsListScreenWidget(
    contentPadding: PaddingValues,
    newsList: LazyPagingItems<NewsShort>,
    onAction: (NewsListAction) -> Unit
) {
    AppScaffold(
        contentPadding = contentPadding,
        header = {
            AppCenteredTopBar(
                titleText = stringResource(R.string.news_title),
                rounded = true
            )
        }
    ) { paddingValues ->
        when (newsList.loadState.refresh) {
            is LoadState.Loading -> NewsListLoadingWidget(
                paddingValues = paddingValues
            )

            is LoadState.Error -> NewsListErrorWidget(newsList)

            is LoadState.NotLoading -> NewsListContentWidget(
                paddingValues = paddingValues,
                newsList = newsList,
                onAction = onAction
            )
        }
    }
}