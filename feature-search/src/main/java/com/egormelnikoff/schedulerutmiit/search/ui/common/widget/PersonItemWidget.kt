package com.egormelnikoff.schedulerutmiit.search.ui.common.widget

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.egormelnikoff.schedulerutmiit.core.ui.components.badge.AppBadge
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.screen.image_viewer.widget.AsyncImage
import com.egormelnikoff.schedulerutmiit.search.R
import com.egormelnikoff.schedulerutmiit.search.ui.common.model.SearchItemVo

@Composable
internal fun PersonItemWidget(
    item: SearchItemVo,
    onCLick: (() -> Unit)? = null,
    onBadgeClick: (() -> Unit)? = null
) {
    val painter = rememberAsyncImagePainter(item.picUrl)

    AppIsland(
        backgroundColor = AppTheme.colors.surface,
        shape = AppTheme.shapes.large
    ) {
        AppCell(
            start = {
                AsyncImage(
                    painter = painter,
                    imageTitle = item.name,
                    titleSize = 16.sp,
                    imageSize = 32.dp
                )
            },
            end = {
                if (onBadgeClick != null) {
                    AppBadge(
                        title = stringResource(R.string.search_more),
                        onClick = onBadgeClick
                    )
                }
            },
            center = {
                TextBlock(
                    text = item.name,
                    maxLines = 2,
                )
            },
            bottom = {
                Text(
                    modifier = Modifier.padding(
                        top = AppTheme.paddings.padding12
                    ),
                    text = item.position.orEmpty(),
                    style = AppTheme.typography.bodyMedium,
                    color = AppTheme.colors.onPrimaryContainer,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 2
                )
            },
            showChevron = false,
            onClick = onCLick
        )
    }
}