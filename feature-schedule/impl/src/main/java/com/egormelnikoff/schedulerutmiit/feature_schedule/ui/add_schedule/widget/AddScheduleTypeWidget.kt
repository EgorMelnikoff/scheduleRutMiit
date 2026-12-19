package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule.widget

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.egormelnikoff.schedulerutmiit.core.ui.components.button_row.AppButtonRow
import com.egormelnikoff.schedulerutmiit.core.ui.components.button_row.AppButtonRowStyle
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableType
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule.AddScheduleAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule.AddScheduleState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.addNonPeriodicScheduleStateMock

@Composable
internal fun AddScheduleTypeWidget(
    addScheduleState: AddScheduleState,
    onAction: (AddScheduleAction) -> Unit
) {
    AppButtonRow(
        style = AppButtonRowStyle.SECONDARY_CONTAINER,
        selectedElement = addScheduleState.timetableType.isPeriodic(),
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

@Preview(locale = "ru", showBackground = true)
@Composable
internal fun AddScheduleTypeWidgetPreview() {
    PreviewLightTheme {
        AddScheduleTypeWidget(addNonPeriodicScheduleStateMock) { }
    }
}