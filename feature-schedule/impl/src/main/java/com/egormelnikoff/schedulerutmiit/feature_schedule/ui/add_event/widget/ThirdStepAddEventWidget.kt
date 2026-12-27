package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.AddEventAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.AddEventState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.addEventStateMock

@Composable
internal fun ThirdStepAddEventWidget(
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
                ListInputWidget(
                    title = stringResource(R.string.schedule_room),
                    elements = state.rooms,
                    onAddElement = {
                        onAction(AddEventAction.OnAddRoom)
                        focusManager.clearFocus()
                    },
                    maxCount = 1
                ) { index, room ->
                    RoomInputWidget(
                        room = room,
                        onValueChanged = { updatedRoom ->
                            onAction(AddEventAction.OnEditRoom(index, updatedRoom))
                        },
                        onRemove = {
                            onAction(AddEventAction.OnRemoveRoom(index))
                        }
                    )
                }
                ListInputWidget(
                    title = stringResource(R.string.schedule_lecturers),
                    elements = state.lecturers,
                    onAddElement = {
                        onAction(AddEventAction.OnAddLecturer)
                        focusManager.clearFocus()
                    },
                    maxCount = 3
                ) { index, lecturer ->
                    LecturerInputWidget(
                        lecturer = lecturer,
                        onValueChanged = { updatedLecturer ->
                            onAction(
                                AddEventAction.OnEditLecturer(
                                    index,
                                    updatedLecturer
                                )
                            )
                        },
                        onRemove = {
                            onAction(AddEventAction.OnRemoveLecturer(index))
                        }
                    )
                }
                ListInputWidget(
                    title = stringResource(R.string.schedule_groups),
                    elements = state.groups,
                    onAddElement = {
                        onAction(AddEventAction.OnAddGroup)
                        focusManager.clearFocus()
                    },
                    maxCount = 7
                ) { index, group ->
                    GroupInputWidget(
                        group = group,
                        onValueChanged = { updatedGroup ->
                            onAction(
                                AddEventAction.OnEditGroup(
                                    index, updatedGroup
                                )
                            )
                        },
                        onRemove = {
                            onAction(AddEventAction.OnRemoveGroup(index))
                        }
                    )
                }
            }
        }
    }
}

@Preview(locale = "ru", showSystemUi = false, showBackground = true)
@Composable
fun ThirdStepAddEventWidgetPreview() {
    PreviewLightTheme {
        ThirdStepAddEventWidget(LocalFocusManager.current, addEventStateMock) { }
    }
}