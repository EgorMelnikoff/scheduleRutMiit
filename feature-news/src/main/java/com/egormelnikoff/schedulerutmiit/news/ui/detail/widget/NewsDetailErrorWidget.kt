package com.egormelnikoff.schedulerutmiit.news.ui.detail.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.ErrorScreen
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.toVo
import com.egormelnikoff.schedulerutmiit.news.R
import com.egormelnikoff.schedulerutmiit.news.ui.detail.NewsDetailAction
import com.egormelnikoff.schedulerutmiit.news.ui.detail.NewsDetailState

@Composable
internal fun NewsDetailErrorWidget(
    newsDetailState: NewsDetailState.Error,
    onAction: (NewsDetailAction) -> Unit
) {
    ErrorScreen(
        appError = newsDetailState.appError.toVo(),
        retryText = stringResource(R.string.news_retry),
        onRetry = {
            onAction(NewsDetailAction.OnRetryClicked)
        },
    )
}