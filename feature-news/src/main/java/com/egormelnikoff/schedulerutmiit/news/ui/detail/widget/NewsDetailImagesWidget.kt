package com.egormelnikoff.schedulerutmiit.news.ui.detail.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints
import com.egormelnikoff.schedulerutmiit.core.ui.screen.image_viewer.widget.AsyncImage
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.news.domain.model.News

internal fun LazyListScope.newsDetailImagesWidget(
    news: News,
    onImageClick: (Int) -> Unit
) {
    item {
        if (news.images.size > 1) {
            LazyRow(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8),
                contentPadding = PaddingValues(
                    top = AppTheme.paddings.padding12,
                    start = AppTheme.paddings.padding16,
                    end = AppTheme.paddings.padding16
                )
            ) {
                items(
                    items = news.images,
                    key = { it.url }
                ) { image ->
                    val painter = rememberAsyncImagePainter(Endpoints.imageUrlWithHost(image.url, width = 800))

                    AsyncImage(
                        painter = painter,
                        imageTitle = "",
                        modifier = Modifier
                            .height(200.dp)
                            .width(300.dp)
                            .clip(AppTheme.shapes.extraLarge)
                            .clickable {
                                onImageClick(news.images.indexOf(image))
                            }
                            .background(AppTheme.colors.secondaryContainer),
                        imageSize = Dp.Unspecified,
                        shape = AppTheme.shapes.extraLarge,
                        contentScale = ContentScale.Crop,
                        loadingContent = {},
                        errorContent = {}
                    )
                }
            }
        }

    }
}