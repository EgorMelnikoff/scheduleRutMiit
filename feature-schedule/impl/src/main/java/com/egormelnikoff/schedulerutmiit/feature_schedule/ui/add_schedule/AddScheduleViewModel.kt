package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule

import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.utils.extension.getShortName
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.ScheduleRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.AddCustomScheduleUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch

@HiltViewModel(
    assistedFactory = AddScheduleViewModel.Factory::class
)
internal class AddScheduleViewModel @AssistedInject constructor(
    private val addCustomScheduleUseCase: AddCustomScheduleUseCase,
    private val scheduleRepos: ScheduleRepos,
    private val appRouter: AppRouter,
    @Assisted
    private val scheduleId: Long?
) : BaseViewModel<AddScheduleState, AddScheduleAction>(AddScheduleState(scheduleId = scheduleId)) {

    override fun onScreenInitialized() {
        super.onScreenInitialized()

        val id = scheduleId ?: return

        viewModelScope.launch {
            val schedule = scheduleRepos.getById(id)

            updateState {
                setSchedule(schedule)
            }
        }
    }

    override fun onAction(action: AddScheduleAction) {
        when (action) {
            is AddScheduleAction.OnBackClicked -> onBackClicked()
            is AddScheduleAction.OnSaveClicked -> onSaveClicked()
            is AddScheduleAction.OnUpdateName -> updateState {
                setName(action.name)
            }

            is AddScheduleAction.OnUpdateType -> updateState {
                setType(action.timetableType)
            }

            is AddScheduleAction.OnUpdateStartDate -> updateState {
                setStartDate(action.startDate)
            }

            is AddScheduleAction.OnUpdateEndDate -> updateState {
                setEndDate(action.endDate)
            }

            is AddScheduleAction.OnBackConfirm -> onBackConfirm()

            is AddScheduleAction.OnBackSheetDismiss -> updateState {
                setBackDialog(isVisible = false)
            }

            is AddScheduleAction.OnShowDialogStartDate -> updateState {
                setStartDateDialog(action.show)
            }

            is AddScheduleAction.OnShowDialogEndDate -> updateState {
                setEndDateDialog(action.show)
            }
        }
    }

    private fun onBackClicked() {
        val needConfirm = if (screenState.isEdit) {
            screenState.hasChanges
        } else {
            screenState.isNotEmpty
        }

        if (needConfirm) {
            updateState {
                setBackDialog(isVisible = true)
            }
        } else {
            onBackConfirm()
        }
    }

    private fun onBackConfirm() {
        appRouter.onBack()
    }

    private fun onSaveClicked() {
        val state = screenState
        if (!state.saveEnabled) return

        viewModelScope.launch {
            if (state.scheduleId != null) {
                updateSchedule(
                    scheduleId = state.scheduleId,
                    state = state
                )
            } else {
                addCustomSchedule(
                    state = state
                )
            }

            appRouter.onBack()
        }
    }

    private suspend fun updateSchedule(
        scheduleId: Long,
        state: AddScheduleState
    ) {
        if (state.name.trim() != state.originalName) {
            scheduleRepos.updateName(
                scheduleId = scheduleId,
                newName = state.name.trim(),
                newShortName = state.name.getShortName(state.scheduleType)
            )
        }

        if (state.isDatesEditable &&
            (state.startDate != state.originalStartDate || state.endDate != state.originalEndDate)
        ) {
            val startDate = state.startDate ?: return
            val endDate = state.endDate ?: return

            scheduleRepos.updateDates(
                scheduleId = scheduleId,
                startDate = startDate,
                endDate = endDate
            )
        }
    }

    private suspend fun addCustomSchedule(
        state: AddScheduleState
    ) {
        val startDate = state.startDate ?: return
        val endDate = state.endDate ?: return

        val result = addCustomScheduleUseCase(
            state.name.trim(),
            startDate,
            endDate,
            state.timetableType
        )

        if (result.second) {
            scheduleRepos.openDefault()
        } else {
            scheduleRepos.getAndOpen(result.first)
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(scheduleId: Long?): AddScheduleViewModel
    }
}
