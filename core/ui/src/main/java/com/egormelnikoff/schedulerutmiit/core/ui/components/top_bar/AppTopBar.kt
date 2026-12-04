package com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    scrollBehavior: TopAppBarScrollBehavior? = null,
    containerColor: Color = AppTheme.colors.background,
    contentColor: Color = AppTheme.colors.onBackground,
    title: @Composable () -> Unit,
    end: @Composable (RowScope.() -> Unit)? = null
) {
    Surface(
        shape = RoundedCornerShape(
            bottomStart = AppTheme.radius.radius16,
            bottomEnd = AppTheme.radius.radius16
        ),
        color = Color.Unspecified,
        contentColor = Color.Unspecified
    ) {
        TopAppBar(
            title = title,
            actions = {
                end?.invoke(this)
            },
            colors = TopAppBarDefaults.topAppBarColors().copy(
                containerColor = if (scrollBehavior != null) Color.Transparent else containerColor,
                scrolledContainerColor = containerColor,
                titleContentColor = contentColor,
                navigationIconContentColor = contentColor,
                actionIconContentColor = contentColor
            ),
            scrollBehavior = scrollBehavior
        )
    }
}

@Composable
fun AppTopBarTitle(
    titleText: String? = null,
    subtitleText: String? = null,
    showTitleChevron: Boolean = false,
    onClick: (() -> Unit)? = null,
) {
    titleText?.let {
        Column(
            modifier = Modifier.clickable(
                enabled = onClick != null,
                indication = null,
                interactionSource = null,
            ) {
                onClick?.invoke()
            },
            verticalArrangement = spacedBy(AppTheme.paddings.padding4)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding4)
            ) {
                Text(
                    text = titleText,
                    style = AppTheme.typography.titleLarge,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1
                )
                if (onClick != null && showTitleChevron) {
                    Icon(
                        modifier = Modifier.size(24.dp),
                        imageVector = AppTheme.icons.right,
                        contentDescription = null
                    )
                }
            }
            subtitleText?.let {
                Text(
                    text = subtitleText,
                    style = AppTheme.typography.bodyMedium,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1
                )
            }
        }
    }
}