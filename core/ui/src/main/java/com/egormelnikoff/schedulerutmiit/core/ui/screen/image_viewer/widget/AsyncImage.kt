package com.egormelnikoff.schedulerutmiit.core.ui.screen.image_viewer.widget

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImagePainter
import coil.compose.rememberAsyncImagePainter
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun AsyncImage(
    imageUrl: String,
    imageTitle: String,
    modifier: Modifier = Modifier,
    imageSize: Dp = 24.dp,
    titleSize: TextUnit = 12.sp,
    shape: Shape = CircleShape,
    contentScale: ContentScale = ContentScale.Crop,
    loadingContent: (@Composable () -> Unit)? = null,
    errorContent: (@Composable () -> Unit)? = null,
) {
    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides 0.dp) {
        val painter = rememberAsyncImagePainter(imageUrl)
        val transition by animateFloatAsState(
            targetValue = if (painter.state is AsyncImagePainter.State.Success) 1f else 0f
        )

        val titlePlaceholder: @Composable () -> Unit = {
            Title(
                title = imageTitle.firstOrNull() ?: ' ',
                titleSize = titleSize,
                imageSize = imageSize,
                shape = shape
            )
        }

        Box(
            modifier = modifier.size(imageSize),
            contentAlignment = Alignment.Center
        ) {
            Image(
                modifier = Modifier
                    .matchParentSize()
                    .clip(shape)
                    .alpha(transition),
                contentScale = contentScale,
                painter = painter,
                contentDescription = null,
            )

            when (painter.state) {
                is AsyncImagePainter.State.Loading ->
                    loadingContent?.invoke() ?: titlePlaceholder()

                is AsyncImagePainter.State.Error ->
                    errorContent?.invoke() ?: titlePlaceholder()

                else -> {
                    if (painter.state !is AsyncImagePainter.State.Success) {
                        titlePlaceholder()
                    }
                }
            }
        }
    }
}

@Composable
private fun Title(
    title: Char,
    titleSize: TextUnit = 12.sp,
    imageSize: Dp = 32.dp,
    shape: Shape,
) {
    Box(
        modifier = Modifier
            .size(imageSize)
            .border(
                0.5.dp,
                AppTheme.colors.onPrimaryContainer,
                shape
            )
            .clip(shape)
            .background(AppTheme.colors.primaryContainer),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title.uppercase(),
            style = AppTheme.typography.titleMedium,
            color = AppTheme.colors.onPrimaryContainer,
            maxLines = 1,
            fontSize = titleSize
        )
    }
}