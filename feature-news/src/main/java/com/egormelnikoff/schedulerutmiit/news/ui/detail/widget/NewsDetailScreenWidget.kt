package com.egormelnikoff.schedulerutmiit.news.ui.detail.widget

import androidx.compose.runtime.Composable
import com.egormelnikoff.schedulerutmiit.news.ui.detail.NewsDetailAction
import com.egormelnikoff.schedulerutmiit.news.ui.detail.NewsDetailState

@Composable
internal fun NewsDetailScreenWidget(
    newsDetailState: NewsDetailState,
    onAction: (NewsDetailAction) -> Unit
) {
    when (newsDetailState) {
        is NewsDetailState.Loading -> NewsDetailLoadingWidget()
        is NewsDetailState.Error -> NewsDetailErrorWidget(
            newsDetailState = newsDetailState,
            onAction = onAction
        )

        is NewsDetailState.Loaded -> NewsDetailContentWidget(
            news = newsDetailState.news,
            onAction = onAction
        )
    }
}