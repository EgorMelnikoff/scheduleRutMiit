package com.egormelnikoff.schedulerutmiit.news.ui.detail.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import com.egormelnikoff.schedulerutmiit.core.network.parser.model.HtmlBlock
import com.egormelnikoff.schedulerutmiit.core.network.parser.model.TextType
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.news.domain.model.News

internal fun LazyListScope.newsDetailTextWidget(
    news: News
) {
    items(news.content) { block ->
        when (block) {
            is HtmlBlock.Text -> {
                Text(
                    modifier = Modifier.padding(
                        horizontal = AppTheme.paddings.padding16
                    ),
                    text = block.content,
                    style = when (block.type) {
                        TextType.HEADING -> AppTheme.typography.titleMedium
                        else -> AppTheme.typography.bodyLarge
                    },
                    color = AppTheme.colors.onBackground
                )
            }

            is HtmlBlock.TableRow -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            vertical = AppTheme.paddings.padding4,
                            horizontal = AppTheme.paddings.padding16
                        ),
                    verticalArrangement = Arrangement.spacedBy(
                        AppTheme.paddings.padding4
                    )
                ) {
                    block.cells.forEach { cell ->
                        Text(
                            text = cell,
                            style = AppTheme.typography.bodyLarge,
                            color = AppTheme.colors.onBackground,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            is HtmlBlock.Image -> {}
        }
    }
}