package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppAlertBottomSheet
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.LoadingScreen
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.EventAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event.EventUiState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.eventUiStateMock

@Composable
internal fun EventScreenWidget(
    state: EventUiState,
    onAction: (EventAction) -> Unit,
) {
    when {
        state.mode is EventUiState.Mode.Loading
                || state.event == null
                || state.timetable == null -> {
            LoadingScreen()
        }

        state.mode is EventUiState.Mode.Content -> {
            AppScaffold(
                header = {
                    EventHeaderWidget(
                        state = state,
                        onAction = onAction
                    )
                }
            ) { paddingValues ->
                ScaffoldLazyColumn(
                    paddingValues = paddingValues,
                ) {
                    eventGroupsWidget(state.event, onAction)

                    eventRoomsWidget(state.event, onAction)

                    eventLecturersWidget(state.event, onAction)

                    eventCommentWidget(state.event, onAction)

                    eventTagWidget(state.event, onAction)
                }
            }

            if (state.showActionsDialog) {
                BottomSheetEventWidget(
                    eventState = state,
                    onEditEvent = if (state.event.isCustomEvent) {
                        {
                            onAction(
                                EventAction.OnEditEventClicked(
                                    eventId = state.event.id,
                                    timetableId = state.timetable.id
                                )
                            )
                        }
                    } else null,
                    onDeleteEvent = if (state.event.isCustomEvent) {
                        {
                            onAction(
                                EventAction.OnShowDeleteDialog(true)
                            )
                        }
                    } else null,
                    onHideEvent = if (!state.event.isHiddenEvent) {
                        {
                            onAction(EventAction.OnShowHideDialog(true))
                        }
                    } else null
                ) {
                    onAction(EventAction.OnShowMoreDialog(false))
                }
            }
            if (state.showDeleteDialog) {
                AppAlertBottomSheet(
                    dialogTitle = "${stringResource(R.string.schedule_delete_event)}?",
                    dialogText = stringResource(R.string.schedule_event_deleting_alert),
                    onDismissRequest = {
                        onAction(EventAction.OnShowDeleteDialog(false))
                    },
                    onConfirmation = {
                        onAction(
                            EventAction.OnDeleteEvent(
                                state.event.id
                            )
                        )
                    }
                )
            }
            if (state.showHideDialog) {
                AppAlertBottomSheet(
                    dialogTitle = "${stringResource(R.string.schedule_hide_event)}?",
                    dialogText = stringResource(R.string.schedule_event_visibility_alert),
                    onDismissRequest = {
                        onAction(EventAction.OnShowHideDialog(false))
                    },
                    onConfirmation = {
                        onAction(
                            EventAction.OnHideEvent(
                                state.event.id
                            )
                        )
                    }
                )
            }
        }
    }
}


@Preview(locale = "ru")
@Composable
internal fun EventScreenWidgetPreview() {
    PreviewLightTheme {
        EventScreenWidget(eventUiStateMock) { }
    }
}