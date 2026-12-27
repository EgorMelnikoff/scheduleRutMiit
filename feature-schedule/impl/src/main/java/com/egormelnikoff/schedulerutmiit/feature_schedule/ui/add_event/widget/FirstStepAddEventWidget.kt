package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppChipStyle
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppFilterChip
import com.egormelnikoff.schedulerutmiit.core.ui.components.text_field.AppTextField
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.DefaultEventParams
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.AddEventAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.AddEventState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.addEventStateMock

@Composable
internal fun FirstStepAddEventWidget(
    focusManager: FocusManager,
    state: AddEventState,
    onAction: (AddEventAction) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
    ) {
        AppIsland(
            backgroundColor = AppTheme.colors.surface,
            shape = AppTheme.shapes.large
        ) {
            Column(
                modifier = Modifier.padding(
                    AppTheme.paddings.padding12
                ),
                verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding12)
            ) {
                AppTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = state.name,
                    placeholderText = stringResource(R.string.schedule_class_name),
                    keyboardOptions = KeyboardOptions(
                        autoCorrectEnabled = false,
                        imeAction = ImeAction.Done
                    )
                ) { name ->
                    onAction(AddEventAction.OnNameChanged(name))
                }

                AppIsland(
                    backgroundColor = Color.Unspecified,
                    shape = AppTheme.shapes.none,
                    title = stringResource(R.string.schedule_class_type),
                ) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8),
                        verticalArrangement = Arrangement.spacedBy(
                            8.dp,
                            Alignment.CenterVertically
                        )
                    ) {
                        DefaultEventParams.types.forEach { type ->
                            AppFilterChip(
                                title = type
                                    ?: stringResource(R.string.schedule_not_specified),
                                imageVector = null,
                                style = AppChipStyle.ON_SURFACE,
                                selected = type == state.type,
                                onClick = {
                                    onAction(AddEventAction.OnTypeChanged(type))
                                    focusManager.clearFocus()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}


@Preview(
    locale = "ru", showBackground = true
)
@Composable
fun FirstStepAddEventWidgetPreview() {
    PreviewLightTheme {
        FirstStepAddEventWidget(LocalFocusManager.current, addEventStateMock) { }
    }
}