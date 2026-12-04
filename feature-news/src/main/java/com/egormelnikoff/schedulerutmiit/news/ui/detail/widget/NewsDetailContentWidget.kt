package com.egormelnikoff.schedulerutmiit.news.ui.detail.widget

import androidx.compose.runtime.Composable
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldPaddingSide
import com.egormelnikoff.schedulerutmiit.news.domain.model.News

@Composable
internal fun NewsDetailContentWidget(
    news: News
) {
    AppScaffold { paddingValues ->
        ScaffoldLazyColumn(
            paddingValues = paddingValues,
            enabledSides = setOf(ScaffoldPaddingSide.Bottom)
        ) {
            newsDetailImageWidget(
                topPadding = paddingValues.calculateTopPadding(),
                news = news
            )
            newsDetailHeaderWidget(news)
            newsDetailTextWidget(news)
            newsDetailImagesWidget(news)
        }
    }
}