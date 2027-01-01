package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.widget

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonSize
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonStyle
import com.egormelnikoff.schedulerutmiit.core.ui.components.text_field.AppTextField
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.selector.ColorSelectorWidget
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.common.model.EventVo
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.EventAction

internal fun LazyListScope.eventExtraWidget(
    event: EventVo,
    onAction: (EventAction) -> Unit
) {
    item {
        AppIsland(
            backgroundColor = AppTheme.colors.surface,
            shape = AppTheme.shapes.large
        ) {
            Column(
                modifier = Modifier.padding(
                    AppTheme.paddings.padding16
                ),
                verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding12)
            ) {
                AppColumnIslands(
                    title = stringResource(R.string.schedule_comment),
                    titleColor = AppTheme.colors.primary,
                    withBackground = false,
                    items = listOf {
                        AppTextField(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(100.dp),
                            value = event.comment,
                            keyboardOptions = KeyboardOptions(
                                autoCorrectEnabled = false,
                                imeAction = ImeAction.Default
                            ),
                            maxSymbols = 100,
                            placeholderText = stringResource(R.string.schedule_enter_comment),
                            trailingIcon = {
                                AnimatedVisibility(
                                    visible = event.comment.isNotEmpty(),
                                    enter = scaleIn(animationSpec = tween(300)),
                                    exit = fadeOut(animationSpec = tween(500))
                                ) {
                                    AppIconButton(
                                        icon = AppTheme.icons.clear,
                                        size = AppIconButtonSize.SMALL,
                                        style = AppIconButtonStyle.ACTION_PRIMARY,
                                        onClick = {
                                            onAction(EventAction.OnCommentChanged(""))
                                        }
                                    )
                                }
                            }
                        ) { comment ->
                            onAction(EventAction.OnCommentChanged(comment))
                        }
                    }
                )

                AppColumnIslands(
                    title = stringResource(R.string.schedule_tag),
                    titleColor = AppTheme.colors.primary,
                    withBackground = false,
                    items = listOf {
                        ColorSelectorWidget(
                            currentSelected = event.tag,
                            onColorSelect = { tag ->
                                onAction(EventAction.OnTagChanged(tag))
                            }
                        )
                    }
                )
            }
        }
    }
}