package com.egormelnikoff.schedulerutmiit.tasks.ui.detail.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.components.text_field.AppTextField
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.resolve
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.selector.ColorSelectorWidget
import com.egormelnikoff.schedulerutmiit.tasks.R
import com.egormelnikoff.schedulerutmiit.tasks.ui.detail.TaskDetailAction
import com.egormelnikoff.schedulerutmiit.tasks.ui.detail.TaskDetailUiState

@Composable
internal fun TaskDetailWidget(
    focusManager: FocusManager,
    state: TaskDetailUiState,
    onAction: (TaskDetailAction) -> Unit
) {
    AppIsland(
        backgroundColor = AppTheme.colors.surface,
        shape = AppTheme.shapes.large
    ) {
        Column(
            modifier = Modifier.padding(
                AppTheme.paddings.padding12
            ),
            verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding16)
        ) {
            AppTextField(
                modifier = Modifier.fillMaxWidth(),
                value = state.text,
                placeholderText = stringResource(R.string.tasks_class_name),
                keyboardOptions = KeyboardOptions(
                    autoCorrectEnabled = false, imeAction = ImeAction.Done
                )
            ) { newValue ->
                onAction(TaskDetailAction.OnTextChanged(newValue))
            }

            AppColumnIslands(
                backgroundColor = AppTheme.colors.primaryContainer,
                items = buildList {
                    state.datesText?.let { datesText ->
                        add {
                            AppCell(
                                start = {
                                    Icon(
                                        icon = AppTheme.icons.calendar,
                                        iconSize = 20.dp,
                                        iconColor = AppTheme.colors.onBackground
                                    )
                                },
                                center = {
                                    TextBlock(
                                        text = datesText.resolve(),
                                        typography = AppTheme.typography.titleSmall,
                                    )
                                },
                                onClick = {
                                    focusManager.clearFocus()
                                    onAction(TaskDetailAction.OnDateClicked(true))
                                }
                            )
                        }
                    }

                    add {
                        AppCell(
                            start = {
                                Icon(
                                    icon = AppTheme.icons.time,
                                    iconSize = 20.dp,
                                    iconColor = AppTheme.colors.onBackground
                                )
                            },
                            center = {
                                TextBlock(
                                    text = state.timeText.resolve(),
                                    typography = AppTheme.typography.titleSmall,
                                )
                            },
                            onClick = {
                                focusManager.clearFocus()
                                onAction(TaskDetailAction.OnTimeClicked(true))
                            }
                        )
                    }
                }
            )

            AppColumnIslands(
                title = stringResource(R.string.tasks_tag),
                titleColor = AppTheme.colors.primary,
                withBackground = false,
                items = listOf {
                    ColorSelectorWidget(
                        currentSelected = state.tag,
                        onColorSelect = { newTag ->
                            onAction(TaskDetailAction.OnTagChanged(newTag))
                        }
                    )
                }
            )
        }
    }
}
