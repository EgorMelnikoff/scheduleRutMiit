package com.egormelnikoff.schedulerutmiit.core.ui.screen.image_viewer

import android.app.Activity
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.isSpecified
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import me.saket.telephoto.zoomable.ZoomableContentLocation
import me.saket.telephoto.zoomable.rememberZoomableState
import me.saket.telephoto.zoomable.zoomable
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.R
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonSize
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonStyle
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.AppShimmerCard
import com.egormelnikoff.schedulerutmiit.core.ui.components.shimmer.ShimmerBox
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.screen.image_viewer.widget.AsyncImage
import com.egormelnikoff.schedulerutmiit.core.ui.theme.color.fakeBlack

@Composable
fun ImageViewerScreen(
    screen: Route.Dialog.ImageViewer
) {
    val viewModel = hiltViewModel<ImageViewerViewModel>()

    val imageUrls = screen.imageUrls
    val pagerState = rememberPagerState(
        initialPage = screen.initialPage.coerceIn(0, (imageUrls.size - 1).coerceAtLeast(0)),
        pageCount = { imageUrls.size }
    )

    ImageViewerStatusBar()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(fakeBlack)
    ) {
        HorizontalPager(
            state = pagerState,
            pageSpacing = AppTheme.paddings.padding8,
            modifier = Modifier.fillMaxSize(),
            beyondViewportPageCount = 1
        ) { page ->
            val painter = rememberAsyncImagePainter(imageUrls[page])
            val zoomableState = rememberZoomableState()

            LaunchedEffect(painter.intrinsicSize) {
                if (painter.intrinsicSize.isSpecified) {
                    zoomableState.setContentLocation(
                        ZoomableContentLocation.scaledInsideAndCenterAligned(painter.intrinsicSize)
                    )
                }
            }

            AsyncImage(
                painter = painter,
                imageTitle = "",
                modifier = Modifier
                    .fillMaxSize()
                    .zoomable(zoomableState),
                imageSize = Dp.Unspecified,
                shape = AppTheme.shapes.none,
                contentScale = ContentScale.Inside,
                loadingContent = { ImageViewerShimmer() },
                errorContent = { ImageViewerError() }
            )
        }

        ImageViewerTopBar(
            modifier = Modifier.align(Alignment.TopEnd),
            onCloseClick = {
                viewModel.onAction(ImageViewerAction.OnCloseClicked)
            }
        )

        if (imageUrls.size > 1) {
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .padding(bottom = AppTheme.paddings.padding16),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(imageUrls.size) { iteration ->
                    val isSelected = pagerState.currentPage == iteration

                    val size by animateDpAsState(
                        targetValue = if (isSelected) 12.dp else 8.dp,
                        label = "size"
                    )

                    val color by animateColorAsState(
                        targetValue = if (isSelected) Color.White
                        else Color.White.copy(alpha = 0.4f),
                        label = "color"
                    )

                    Box(
                        modifier = Modifier
                            .padding(AppTheme.paddings.padding2)
                            .clip(CircleShape)
                            .background(color)
                            .size(size)
                    )
                }
            }
        }
    }
}

@Composable
private fun ImageViewerTopBar(
    modifier: Modifier = Modifier,
    onCloseClick: () -> Unit
) {
    Row(
        modifier = modifier
            .statusBarsPadding()
            .padding(
                vertical = AppTheme.paddings.padding16,
                horizontal = AppTheme.paddings.padding16
            ),
        horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8)
    ) {
        AppIconButton(
            icon = AppTheme.icons.clear,
            style = AppIconButtonStyle.SECONDARY_CONTAINER,
            size = AppIconButtonSize.MEDIUM,
            onClick = onCloseClick
        )
    }
}

@Composable
private fun ImageViewerStatusBar() {
    val view = LocalView.current

    DisposableEffect(Unit) {
        val window = (view.context as? Activity)?.window
        val insetsController = window?.let { WindowCompat.getInsetsController(it, view) }

        val wasLightStatusBars = insetsController?.isAppearanceLightStatusBars
        val wasLightNavigationBars = insetsController?.isAppearanceLightNavigationBars

        insetsController?.isAppearanceLightStatusBars = false
        insetsController?.isAppearanceLightNavigationBars = false

        onDispose {
            wasLightStatusBars?.let { insetsController.isAppearanceLightStatusBars = it }
            wasLightNavigationBars?.let { insetsController.isAppearanceLightNavigationBars = it }
        }
    }
}

@Composable
private fun ImageViewerShimmer() {
    ShimmerBox(color = Color(0xFF333333)) { brush ->
        AppShimmerCard(
            brush = brush,
            modifier = Modifier.fillMaxSize(),
            shape = AppTheme.shapes.none
        )
    }
}

@Composable
private fun ImageViewerError() {
    Icon(
        modifier = Modifier.size(64.dp),
        imageVector = AppTheme.icons.error,
        contentDescription = stringResource(R.string.ui_image_viewer_error),
        tint = Color.White
    )
}
