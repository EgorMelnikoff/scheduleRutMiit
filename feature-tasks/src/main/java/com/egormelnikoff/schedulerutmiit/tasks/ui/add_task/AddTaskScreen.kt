package com.egormelnikoff.schedulerutmiit.tasks.ui.add_task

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
import com.egormelnikoff.schedulerutmiit.core.ui.components.buttom.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.calendar.bottom_sheet.BottomSheetDateRangePicker
import com.egormelnikoff.schedulerutmiit.core.ui.components.calendar.state.CalendarData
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
import com.egormelnikoff.schedulerutmiit.tasks.R
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskScreen() {
    val addTaskViewModel = hiltViewModel<AddTaskViewModel>()
    val addTaskForm = addTaskViewModel.addTaskForm.collectAsStateWithLifecycle().value

    val calendarData = remember {
        val today = LocalDate.now()

        CalendarData(
            startDate = today.minusYears(5),
            endDate = today.plusYears(5)
        )
    }
    var showDialogDate by remember { mutableStateOf(false) }
    var showDialogTime by remember { mutableStateOf(false) }

    val focusManager = LocalFocusManager.current

    AppScaffold(
        header = {
            AppCenteredTopBar(
                titleText = stringResource(R.string.tasks_create_task),
                rounded = true,
                navAction = {
                    addTaskViewModel.onBack()
                }
            )
        },
        footer = {
            AppButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = AppTheme.paddings.padding16
                    ),
                buttonTitle = stringResource(R.string.tasks_create),
                enabled = addTaskForm.isButtonEnabled,
                onClick = {
                    addTaskViewModel.addTask()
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
                    value = addTaskForm.text,
                    style = AppTextFieldStyle.FLOOR_1,
                    placeholderText = stringResource(R.string.tasks_class_name),
                    keyboardOptions = KeyboardOptions(
                        autoCorrectEnabled = false, imeAction = ImeAction.Done
                    )
                ) { newValue ->
                    addTaskViewModel.onTextChanged(newValue)
                }
            }

            item {
                AppColumnIslands(
                    items = listOf(
                        {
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
                                        text = when {
                                            addTaskForm.startDate != null && addTaskForm.startDate == addTaskForm.endDate -> "${
                                                addTaskForm.startDate.format(
                                                    DateTimeFormatters.dayMonthYearFormatter
                                                )
                                            }"

                                            addTaskForm.startDate != null && addTaskForm.endDate != null -> "${
                                                addTaskForm.startDate.format(
                                                    DateTimeFormatters.dayMonthYearFormatter
                                                )
                                            }" +
                                                    " - ${
                                                        addTaskForm.endDate.format(
                                                            DateTimeFormatters.dayMonthYearFormatter
                                                        )
                                                    }"

                                            else -> stringResource(R.string.tasks_dates)
                                        },

                                        typography = AppTheme.typography.titleSmall,
                                    )
                                },
                                onClick = {
                                    focusManager.clearFocus()
                                    showDialogDate = true
                                }
                            )
                        }, {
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
                                        text = addTaskForm.time?.format(DateTimeFormatters.hourMinuteFormatter)
                                            ?: stringResource(R.string.tasks_time),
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
                )

            }

            item {
                AppColumnIslands(
                    title = stringResource(R.string.tasks_tag),
                    titleColor = AppTheme.colors.primary,
                    withBackground = false,
                    items = listOf {
                        ColorSelectorWidget(
                            currentSelected = addTaskForm.tag,
                            onColorSelect = { newTag ->
                                addTaskViewModel.onTagChanged(newTag)
                            }
                        )
                    }
                )
            }
        }
    }

    if (showDialogDate) {
        BottomSheetDateRangePicker(
            selectableStartDate = calendarData.startDate,
            selectableEndDate = calendarData.endDate,

            selectedStartDate = addTaskForm.startDate,
            selectedEndDate = addTaskForm.endDate,

            onShowDialog = {
                showDialogDate = it
            },
            onDateSelect = { start, end ->
                addTaskViewModel.onDatesChanged(start, end)
            }
        )
    }
    if (showDialogTime) {
        AppTimePicker(
            selectedTime = addTaskForm.time,
            onTimeSelect = { newValue ->
                addTaskViewModel.onTimeChanged(newValue)
            },
            onShowDialog = { newValue -> showDialogTime = newValue },
        )
    }

}
