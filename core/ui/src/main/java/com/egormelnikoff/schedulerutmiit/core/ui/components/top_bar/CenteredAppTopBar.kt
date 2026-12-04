package com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppCenteredTopBar(
    titleText: String? = null,
    subtitleText: String? = null,
    rounded: Boolean = false,

    navAction: (() -> Unit)? = null,
    onTitleClick: (() -> Unit)? = null,
    bottomLevel: @Composable (() -> Unit)? = null,
    end: @Composable (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .background(
                color = AppTheme.colors.surface,
                shape = if (rounded) {
                    RoundedCornerShape(
                        bottomStart = AppTheme.radius.radius20,
                        bottomEnd = AppTheme.radius.radius20
                    )
                } else {
                    RoundedCornerShape(0)
                },
            )

    ) {
        CenterAlignedTopAppBar(
            title = {
                titleText?.let {
                    Column(
                        modifier = Modifier.clickable(
                            enabled = onTitleClick != null,
                            indication = null,
                            interactionSource = null,
                        ) {
                            onTitleClick?.invoke()
                        },
                        verticalArrangement = spacedBy(AppTheme.paddings.padding4),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = titleText,
                            style = AppTheme.typography.titleMedium,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1
                        )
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
            },
            navigationIcon = {
                navAction?.let {
                    IconButton(
                        onClick = it
                    ) {
                        Icon(
                            imageVector = AppTheme.icons.left,
                            contentDescription = null
                        )
                    }
                }
            },
            actions = {
                end?.invoke()
            },
            colors = TopAppBarDefaults.topAppBarColors().copy(
                containerColor = Color.Transparent,
                scrolledContainerColor = AppTheme.colors.background,
                titleContentColor = AppTheme.colors.onBackground,
                navigationIconContentColor = AppTheme.colors.onBackground,
                actionIconContentColor = AppTheme.colors.onBackground,
            ),
        )

        bottomLevel?.let {
            Column (
                modifier = Modifier.padding(
                    start = AppTheme.paddings.padding16,
                    end = AppTheme.paddings.padding16,
                    bottom = if (rounded) {
                        AppTheme.paddings.padding12
                    } else {
                        AppTheme.paddings.none
                    }
                )
            ) {
                bottomLevel.invoke()
            }
        }
    }
}