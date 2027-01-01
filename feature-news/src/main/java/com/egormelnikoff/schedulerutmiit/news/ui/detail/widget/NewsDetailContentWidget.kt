package com.egormelnikoff.schedulerutmiit.news.ui.detail.widget

import androidx.compose.runtime.Composable
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldPaddingSide
import com.egormelnikoff.schedulerutmiit.news.domain.model.News
import com.egormelnikoff.schedulerutmiit.news.ui.detail.NewsDetailAction

@Composable
internal fun NewsDetailContentWidget(
    news: News,
    onAction: (NewsDetailAction) -> Unit
) {
    AppScaffold { paddingValues ->
        ScaffoldLazyColumn(
            paddingValues = paddingValues,
            enabledSides = setOf(ScaffoldPaddingSide.Bottom)
        ) {
            newsDetailImageWidget(
                topPadding = paddingValues.calculateTopPadding(),
                news = news,
                onImageClick = {
                    onAction(NewsDetailAction.OnImageClicked(0))
                }
            )
            newsDetailHeaderWidget(news)
            newsDetailTextWidget(news)
            newsDetailImagesWidget(
                news = news,
                onImageClick = { index ->
                    onAction(NewsDetailAction.OnImageClicked(index))
                }
            )
        }
    }
}