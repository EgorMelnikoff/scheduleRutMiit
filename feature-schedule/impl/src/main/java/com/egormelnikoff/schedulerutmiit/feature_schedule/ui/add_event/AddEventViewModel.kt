package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event

import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.common.extension.toUtcDateTime
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.utils.extension.getTimeSlotName
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.EventRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.TimetableRepos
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
    private val timetableRepos: TimetableRepos,
    private val eventRepos: EventRepos,
    private val appRouter: AppRouter,
    @Assisted
    private val eventId: Long?,
    @Assisted
    private val timetableId: Long
) : BaseViewModel<AddEventState, AddEventAction>(AddEventState()) {

    override fun onScreenInitialized() {
        super.onScreenInitialized()

        viewModelScope.launch {
            val timetable = timetableRepos.getById(timetableId)

            updateState {
                setTimetable(timetable)
            }

            eventId?.let { eventRepos.getById(it) }?.let { event ->
                updateState {
                    setEvent(event)
                }
            }
        }
    }

    override fun onAction(action: AddEventAction) {
        when (action) {
            AddEventAction.OnAddGroup -> updateState {
                addGroup()
            }

            AddEventAction.OnAddLecturer -> updateState {
                addLecturer()
            }

            AddEventAction.OnAddRoom -> updateState {
                addRoom()
            }

            AddEventAction.OnBackClicked -> onBackClicked()
            is AddEventAction.OnDateChanged -> updateState {
                setDate(action.date)
            }

            is AddEventAction.OnEditGroup -> updateState {
                editGroup(action.index, action.group)
            }

            is AddEventAction.OnEditLecturer -> updateState {
                editLecturer(action.index, action.lecturer)
            }

            is AddEventAction.OnEditRoom -> updateState {
                editRoom(action.index, action.room)
            }

            is AddEventAction.OnStartTimeChanged -> updateState {
                setStartTime(action.time)
            }

            is AddEventAction.OnEndTimeChanged -> updateState {
                setEndTime(action.time)
            }

            is AddEventAction.OnIntervalChanged -> updateState {
                setInterval(action.interval)
            }

            is AddEventAction.OnPeriodChanged -> updateState {
                setPeriod(action.period)
            }

            is AddEventAction.OnNameChanged -> updateState {
                setName(action.name)
            }

            is AddEventAction.OnRemoveGroup -> updateState {
                removeGroup(action.index)
            }

            is AddEventAction.OnRemoveLecturer -> updateState {
                removeLecturer(action.index)
            }

            is AddEventAction.OnRemoveRoom -> updateState {
                removeRoom(action.index)
            }

            AddEventAction.OnSaveClicked -> onSaveClicked()
            is AddEventAction.OnTypeChanged -> updateState {
                setType(action.type)
            }

            is AddEventAction.OnShowDialogDate -> updateState {
                setDateDialog(action.show)
            }

            is AddEventAction.OnShowDialogEndTime -> updateState {
                setEndTimeDialog(action.show)
            }

            is AddEventAction.OnShowDialogStartTime -> updateState {
                setStartTimeDialog(action.show)
            }

            is AddEventAction.OnShowBackDialog -> updateState {
                setBackDialog(action.show)
            }
        }
    }

    private fun onBackClicked() {
        appRouter.onBack()
    }

    private fun onSaveClicked() {
        val state = screenState

        viewModelScope.launch {
            state.date?.let { date ->
                val startDateTime =
                    (state.startTime ?: LocalTime.of(0, 0)).toUtcDateTime(date)
                val endDateTime =
                    (state.endTime ?: LocalTime.of(0, 0)).toUtcDateTime(date)

                val event = Event(
                    id = eventId ?: 0,
                    timetableId = timetableId,
                    name = state.name.trim(),
                    typeName = state.type,

                    startDatetime = startDateTime,
                    endDatetime = endDateTime,
                    lecturers = state.lecturers,
                    rooms = state.rooms,
                    groups = state.groups,
                    isCustomEvent = true,
                    timeSlotName = getTimeSlotName(
                        startDateTime = startDateTime,
                        endDateTime = endDateTime
                    ),
                    interval = state.interval,
                    periodNumber = if (state.interval > 1) state.period else 1,
                    isHidden = false
                )

                if (state.isEdit) {
                    eventRepos.update(event)
                } else {
                    eventRepos.save(event)
                }
            }

            appRouter.onBack()
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(eventId: Long?, timetableId: Long): AddEventViewModel
    }
}
