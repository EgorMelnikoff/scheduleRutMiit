package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event

import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.common.extension.toUtcDateTime
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.EventLocal
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.utils.extension.getTimeSlotName
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.DefaultEventParams
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Group
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Lecturer
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Room
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.EventRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.LoadEditEventUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.time.LocalTime

@HiltViewModel(
    assistedFactory = AddEventViewModel.Factory::class
)
internal class AddEventViewModel @AssistedInject constructor(
    private val loadEditEventUseCase: LoadEditEventUseCase,
    private val eventRepos: EventRepos,
    private val appRouter: AppRouter,
    @Assisted
    private val eventId: Long?,
    @Assisted
    private val scheduleId: Long
) : BaseViewModel<AddEventState, AddEventAction>(AddEventState.Loading) {

    override fun onScreenInitialized() {
        super.onScreenInitialized()

        viewModelScope.launch {
            val initState = loadEditEventUseCase(eventId, scheduleId)
            updateState {
                initState
            }
        }
    }

    override fun onAction(action: AddEventAction) {
        when (action) {
            AddEventAction.OnAddGroup -> onAddGroup()
            AddEventAction.OnAddLecturer -> onAddLecturer()
            AddEventAction.OnAddRoom -> onAddRoom()
            AddEventAction.OnBackClicked -> onBackClicked()
            is AddEventAction.OnDateChanged -> updateForm {
                copy(date = action.date)
            }

            is AddEventAction.OnEditGroup -> onEditGroup(action.index, action.group)
            is AddEventAction.OnEditLecturer -> onEditLecturer(action.index, action.lecturer)
            is AddEventAction.OnEditRoom -> onEditRoom(action.index, action.room)
            is AddEventAction.OnStartTimeChanged -> updateForm {
                copy(startTime = action.time)
            }

            is AddEventAction.OnEndTimeChanged -> updateForm {
                copy(endTime = action.time)
            }

            is AddEventAction.OnIntervalChanged -> updateForm {
                copy(interval = action.interval)
            }

            is AddEventAction.OnPeriodChanged -> updateForm {
                copy(period = action.period)
            }

            is AddEventAction.OnNameChanged -> updateForm {
                copy(name = action.name)
            }

            is AddEventAction.OnRemoveGroup -> onRemoveGroup(action.index)
            is AddEventAction.OnRemoveLecturer -> onRemoveLecturer(action.index)
            is AddEventAction.OnRemoveRoom -> onRemoveRoom(action.index)
            AddEventAction.OnSaveClicked -> onSaveClicked()
            is AddEventAction.OnTypeChanged -> updateForm {
                copy(type = action.type)
            }

            is AddEventAction.OnShowDialogDate -> updateLoadedState {
                if (action.show) {
                    copy(
                        showDialogDate = true,
                        showDialogStartTime = false,
                        showDialogEndTime = false,
                        showBackDialog = false
                    )
                } else {
                    copy(showDialogDate = false)
                }
            }

            is AddEventAction.OnShowDialogEndTime -> updateLoadedState {
                if (action.show) {
                    copy(
                        showDialogEndTime = true,
                        showDialogDate = false,
                        showDialogStartTime = false,
                        showBackDialog = false
                    )
                } else {
                    copy(showDialogEndTime = false)
                }
            }

            is AddEventAction.OnShowDialogStartTime -> updateLoadedState {
                if (action.show) {
                    copy(
                        showDialogStartTime = true,
                        showDialogDate = false,
                        showDialogEndTime = false,
                        showBackDialog = false
                    )
                } else {
                    copy(showDialogStartTime = false)
                }
            }

            is AddEventAction.OnShowBackDialog -> updateLoadedState {
                if (action.show) {
                    copy(
                        showBackDialog = true,
                        showDialogDate = false,
                        showDialogStartTime = false,
                        showDialogEndTime = false
                    )
                } else {
                    copy(showBackDialog = false)
                }
            }
        }
    }

    private fun onBackClicked() {
        appRouter.onBack()
    }

    private fun onSaveClicked() {
        screenState.let {
            if (it is AddEventState.Loaded) {
                viewModelScope.launch {
                    it.editForm.date?.let { date ->
                        val startDateTime =
                            (it.editForm.startTime ?: LocalTime.of(0, 0)).toUtcDateTime(date)
                        val endDateTime =
                            (it.editForm.endTime ?: LocalTime.of(0, 0)).toUtcDateTime(date)

                        val event = Event(
                            id = eventId ?: 0,
                            scheduleId = scheduleId,
                            name = it.editForm.name.trim(),
                            typeName = it.editForm.type,

                            startDatetime = startDateTime,
                            endDatetime = endDateTime,
                            lecturers = it.editForm.lecturers,
                            rooms = it.editForm.rooms,
                            groups = it.editForm.groups,
                            isCustomEvent = true,
                            timeSlotName = getTimeSlotName(
                                startDateTime = startDateTime,
                                endDateTime = endDateTime
                            ),
                            interval = it.editForm.interval,
                            periodNumber = if (it.editForm.interval > 1) it.editForm.period else 1,
                            isHidden = false
                        )

                        if (it.editForm.isEdit) {
                            eventRepos.update(event)
                        } else {
                            eventRepos.save(event)
                        }
                    }
                }
            }
        }
    }

    private fun onAddRoom() {
        updateForm {
            copy(
                rooms = rooms + DefaultEventParams.defaultRoom
            )
        }
    }

    private fun onRemoveRoom(index: Int) {
        updateForm {
            copy(
                rooms = rooms.filterIndexed { i, _ ->
                    i != index
                }
            )
        }
    }

    private fun onEditRoom(index: Int, room: Room) {
        updateForm {
            copy(
                rooms = rooms.toMutableList().apply {
                    this[index] = room
                }
            )
        }
    }


    private fun onAddLecturer() {
        updateForm {
            copy(
                lecturers = lecturers + DefaultEventParams.defaultLecturer
            )
        }
    }

    private fun onRemoveLecturer(index: Int) {
        updateForm {
            copy(
                lecturers = lecturers.filterIndexed { i, _ ->
                    i != index
                }
            )
        }
    }

    private fun onEditLecturer(index: Int, lecturer: Lecturer) {
        updateForm {
            copy(
                lecturers = lecturers.toMutableList().apply {
                    this[index] = lecturer
                }
            )
        }
    }

    private fun onAddGroup() {
        updateForm {
            copy(
                groups = groups + DefaultEventParams.defaultGroup
            )
        }
    }

    private fun onRemoveGroup(index: Int) {
        updateForm {
            copy(
                groups = groups.filterIndexed { i, _ ->
                    i != index
                }
            )
        }
    }

    private fun onEditGroup(index: Int, group: Group) {
        updateForm {
            copy(
                groups = groups.toMutableList().apply {
                    this[index] = group
                }
            )
        }
    }

    private fun updateForm(update: EditForm.() -> EditForm) {
        updateLoadedState {
            copy(editForm = editForm.update())
        }
    }

    private fun updateLoadedState(update: AddEventState.Loaded.() -> AddEventState) {
        updateState {
            if (this is AddEventState.Loaded) this.update() else this
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(eventId: Long?, scheduleId: Long): AddEventViewModel
    }
}