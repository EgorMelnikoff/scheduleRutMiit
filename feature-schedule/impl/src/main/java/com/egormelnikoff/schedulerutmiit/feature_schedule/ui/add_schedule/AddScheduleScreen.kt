package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.Initialize
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule.widget.AddScheduleScreenWidget
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.addScheduleStateMock
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.editScheduleStateMock

@Composable
fun AddScheduleScreen(
    screen: Route.Dialog.AddSchedule
) {
    val viewModel =
        hiltViewModel<AddScheduleViewModel, AddScheduleViewModel.Factory> { factory ->
            factory.create(screen.scheduleId)
        }

    viewModel.Initialize()

    val state by viewModel.state.collectAsStateWithLifecycle()

    BackHandler {
        viewModel.onAction(AddScheduleAction.OnBackClicked)
    }

    AddScheduleScreenWidget(
        state = state,
        onAction = { action ->
            viewModel.onAction(action)
        }
    )
}

@Preview(locale = "ru")
@Composable
internal fun AddScheduleScreenPreview() {
    PreviewLightTheme {
        AddScheduleScreenWidget(addScheduleStateMock) { }
    }
}

@Preview(locale = "ru")
@Composable
internal fun EditScheduleScreenPreview() {
    PreviewLightTheme {
        AddScheduleScreenWidget(editScheduleStateMock) { }
    }
}
