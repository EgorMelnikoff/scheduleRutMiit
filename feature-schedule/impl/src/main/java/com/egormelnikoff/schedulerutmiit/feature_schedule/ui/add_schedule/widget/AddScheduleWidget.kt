package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule.widget

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.common.consts.DateTimeFormatters.dayMonthYearFormatter
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonSize
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonStyle
import com.egormelnikoff.schedulerutmiit.core.ui.components.button_row.AppButtonRow
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.components.text_field.AppTextField
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppGridIslands
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableType
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule.AddScheduleAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule.AddScheduleState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.addScheduleStateMock
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.editScheduleStateMock

@Composable
internal fun AddScheduleWidget(
    focusManager: FocusManager,
    state: AddScheduleState,
    onAction: (AddScheduleAction) -> Unit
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
            AppGridIslands(
                backgroundColor = AppTheme.colors.primaryContainer,
                items = buildList {
                    add(
                        listOf {
                            AppTextField(
                                modifier = Modifier.fillMaxWidth(),
                                value = state.name,
                                maxSymbols = 50,
                                placeholderText = stringResource(R.string.schedule_name),
                                keyboardOptions = KeyboardOptions(
                                    autoCorrectEnabled = false,
                                    imeAction = ImeAction.Done
                                ),
                                trailingIcon = {
                                    AnimatedVisibility(
                                        visible = state.name.isNotEmpty(),
                                        enter = scaleIn(animationSpec = tween(300)),
                                        exit = fadeOut(animationSpec = tween(500))
                                    ) {
                                        AppIconButton(
                                            icon = AppTheme.icons.clear,
                                            style = AppIconButtonStyle.ACTION_PRIMARY,
                                            size = AppIconButtonSize.SMALL,
                                            onClick = {
                                                onAction(AddScheduleAction.OnUpdateName(""))
                                            }
                                        )
                                    }
                                }
                            ) { name ->
                                onAction(AddScheduleAction.OnUpdateName(name))
                            }
                        }
                    )

                    if (state.isDatesEditable) {
                        add(
                            listOf(
                                {
                                    DateCell(
                                        text = state.startDate
                                            ?.format(dayMonthYearFormatter)
                                            ?: stringResource(R.string.schedule_start_date),
                                        focusManager = focusManager,
                                        onClick = if (state.isEdit) {
                                            null
                                        } else {
                                            {
                                                onAction(
                                                    AddScheduleAction.OnShowDialogStartDate(
                                                        true
                                                    )
                                                )
                                            }
                                        }
                                    )
                                },
                                {
                                    DateCell(
                                        text = state.endDate
                                            ?.format(dayMonthYearFormatter)
                                            ?: stringResource(R.string.schedule_end_date),
                                        focusManager = focusManager,
                                        onClick = {
                                            onAction(AddScheduleAction.OnShowDialogEndDate(true))
                                        }
                                    )
                                }
                            )
                        )
                    }
                }
            )

            if (!state.isEdit) {
                AppButtonRow(
                    selectedElement = state.timetableType.isPeriodic(),
                    elements = listOf(true, false),
                    onClick = { isPeriodic ->
                        onAction(
                            AddScheduleAction.OnUpdateType(
                                if (isPeriodic) TimetableType.PERIODIC
                                else TimetableType.NON_PERIODIC
                            )
                        )
                    }
                ) { value ->
                    Text(
                        text = if (value.second) TimetableType.PERIODIC.typeName
                        else TimetableType.NON_PERIODIC.typeName,
                        style = AppTheme.typography.titleSmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun DateCell(
    text: String,
    focusManager: FocusManager,
    onClick: (() -> Unit)?
) {
    AppCell(
        showChevron = false,
        contentPadding = PaddingValues(
            horizontal = AppTheme.paddings.padding12,
            vertical = AppTheme.paddings.padding16,
        ),
        start = {
            Icon(
                icon = AppTheme.icons.calendar,
                iconSize = 20.dp,
                iconColor = AppTheme.colors.onBackground
            )
        },
        center = {
            TextBlock(
                text = text,
                typography = AppTheme.typography.titleSmall,
            )
        },
        onClick = onClick?.let { click ->
            {
                focusManager.clearFocus()
                click()
            }
        }
    )
}

@Preview(locale = "ru", showBackground = true)
@Composable
internal fun AddScheduleWidgetPreview() {
    PreviewLightTheme {
        AddScheduleWidget(
            LocalFocusManager.current,
            addScheduleStateMock
        ) { }
    }
}

@Preview(locale = "ru", showBackground = true)
@Composable
internal fun EditScheduleWidgetPreview() {
    PreviewLightTheme {
        AddScheduleWidget(
            LocalFocusManager.current,
            editScheduleStateMock
        ) { }
    }
}
