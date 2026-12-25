package com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    titleText: String? = null,
    titleStyle: TextStyle = AppTheme.typography.titleLarge,
    subtitleText: String? = null,
    rounded: Boolean = false,
    backgroundColor: Color =  AppTheme.colors.background,
    navAction: (() -> Unit)? = null,
    onTitleClick: (() -> Unit)? = null,
    bottomLevel: @Composable (() -> Unit)? = null,
    end: @Composable (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .background(
                color = backgroundColor,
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
        TopAppBar(
            title = {
                Column(
                    modifier = Modifier.clickable(
                        enabled = onTitleClick != null,
                        indication = null,
                        interactionSource = null,
                    ) {
                        onTitleClick?.invoke()
                    },
                    verticalArrangement = spacedBy(AppTheme.paddings.padding4),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding4)
                    ) {
                        titleText?.let {
                            Text(
                                text = titleText,
                                style = titleStyle,
                                overflow = TextOverflow.Ellipsis,
                                maxLines = 1
                            )
                        }

                        if (onTitleClick != null) {
                            Icon(
                                modifier = Modifier.size(20.dp),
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
            Column(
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