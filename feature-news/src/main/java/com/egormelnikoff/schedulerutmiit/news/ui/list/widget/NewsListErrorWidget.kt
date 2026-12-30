package com.egormelnikoff.schedulerutmiit.news.ui.list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import com.egormelnikoff.schedulerutmiit.core.common.error.toAppError
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.ErrorScreen
import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.toVo
import com.egormelnikoff.schedulerutmiit.news.R
import com.egormelnikoff.schedulerutmiit.news.domain.model.NewsShort

@Composable
internal fun NewsListErrorWidget(
    newsList: LazyPagingItems<NewsShort>,
    paddingValues: PaddingValues,
) {
    val error = newsList.loadState.refresh as LoadState.Error
    val appError = error.error.toAppError()

    ErrorScreen(
        appError = appError.toVo(),
        paddingValues = paddingValues,
        retryText = stringResource(R.string.news_repeat),
        onRetry = {
            newsList.refresh()
        },
    )
}