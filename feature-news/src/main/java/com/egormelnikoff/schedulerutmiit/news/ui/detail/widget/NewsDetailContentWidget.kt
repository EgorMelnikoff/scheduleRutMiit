package com.egormelnikoff.schedulerutmiit.news.ui.detail.widget

import androidx.compose.runtime.Composable
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.news.domain.model.News

@Composable
internal fun NewsDetailContentWidget(
    news: News
) {
    AppScaffold { paddingValues ->
        ScaffoldLazyColumn(
            disableHorizontalPadding = true,
            disableTopPadding = true,
            paddingValues = paddingValues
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