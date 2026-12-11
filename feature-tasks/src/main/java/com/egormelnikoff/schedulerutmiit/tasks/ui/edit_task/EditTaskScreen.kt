package com.egormelnikoff.schedulerutmiit.tasks.ui.edit_task

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egormelnikoff.schedulerutmiit.core.common.consts.DateTimeFormatters
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.components.buttom.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.components.text_field.AppTextField
import com.egormelnikoff.schedulerutmiit.core.ui.components.text_field.AppTextFieldStyle
import com.egormelnikoff.schedulerutmiit.core.ui.components.time_picker.AppTimePicker
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.ColorSelectorWidget
import com.egormelnikoff.schedulerutmiit.core.ui.widget.LoadingScreen
import com.egormelnikoff.schedulerutmiit.tasks.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditTaskScreen(
    taskDetail: Route.Dialog.TaskDetail
) {
    val editTaskViewModel = hiltViewModel<EditTaskViewModel, EditTaskViewModel.Factory> { factory ->
        factory.create(taskDetail.taskId, taskDetail.date)
    }

    when (val editTaskState = editTaskViewModel.editTaskState.collectAsStateWithLifecycle().value) {
        is EditTaskState.Loading -> LoadingScreen()
        is EditTaskState.Loaded -> {
            var showDialogTime by remember { mutableStateOf(false) }

            val focusManager = LocalFocusManager.current

            AppScaffold(
                header = {
                    AppCenteredTopBar(
                        titleText = stringResource(R.string.tasks_task),
                        rounded = true,
                        navAction = {
                            editTaskViewModel.onBack()
                        }
                    )
                },
                footer = {
                    AppButton(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = AppTheme.paddings.padding16),
                        buttonTitle = stringResource(R.string.tasks_save),
                        enabled = editTaskState.isButtonEnabled,
                        onClick = {
                            editTaskViewModel.saveChanges()
                        }
                    )
                }
            ) { paddingValues ->
                ScaffoldLazyColumn(
                    paddingValues = paddingValues
                ) {
                    item {
                        AppTextField(
                            modifier = Modifier.fillMaxWidth(),
                            style = AppTextFieldStyle.FLOOR_1,
                            value = editTaskState.editTaskForm.text,
                            placeholderText = stringResource(R.string.tasks_class_name),
                            keyboardOptions = KeyboardOptions(
                                autoCorrectEnabled = false, imeAction = ImeAction.Done
                            )
                        ) { newValue ->
                            editTaskViewModel.updateText(newValue)
                        }
                    }

                    item {
                        AppColumnIslands(
                            items = listOf {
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
                                            text = editTaskState.editTaskForm.time.format(
                                                DateTimeFormatters.hourMinuteFormatter
                                            ),
                                            typography = AppTheme.typography.titleSmall,
                                        )
                                    },
                                    onClick = {
                                        focusManager.clearFocus()
                                        showDialogTime = true
                                    }
                                )
                            }
                        )
                    }

                    item {
                        AppColumnIslands(
                            title = stringResource(R.string.tasks_tag),
                            titleColor = AppTheme.colors.primary,
                            withBackground = false,
                            items = listOf {
                                ColorSelectorWidget(
                                    currentSelected = editTaskState.editTaskForm.tag,
                                    onColorSelect = { newTag ->
                                        editTaskViewModel.updateTag(newTag)
                                    }
                                )
                            }
                        )
                    }
                }
            }

            if (showDialogTime) {
                AppTimePicker(
                    selectedTime = editTaskState.editTaskForm.time,
                    onTimeSelect = { newValue ->
                        editTaskViewModel.updateTime(newValue)
                    },
                    onShowDialog = { newValue -> showDialogTime = newValue },
                )
            }
        }
    }
}
