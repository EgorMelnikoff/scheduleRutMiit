package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_schedule

import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.ScheduleRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.AddCustomScheduleUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class AddScheduleViewModel @Inject constructor(
    private val addCustomScheduleUseCase: AddCustomScheduleUseCase,
    private val appRouter: AppRouter,
    private val scheduleRepos: ScheduleRepos
) : BaseViewModel<AddScheduleState, AddScheduleAction>(AddScheduleState()) {

    override fun onAction(action: AddScheduleAction) {
        when (action) {
            is AddScheduleAction.OnBackClicked -> onBackClicked()
            is AddScheduleAction.OnSaveClicked -> onSaveClicked()
            is AddScheduleAction.OnUpdateName -> updateState {
                copy(name = action.name)
            }

            is AddScheduleAction.OnUpdateType -> updateState {
                copy(
                    timetableType = action.timetableType
                )
            }

            is AddScheduleAction.OnUpdateDates -> updateState {
                copy(
                    startDate = action.startDate,
                    endDate = action.endDate
                )
            }

            is AddScheduleAction.OnBackConfirm -> onBackConfirm()

            is AddScheduleAction.OnBackSheetDismiss -> updateState {
                copy(showBackDialog = false)
            }

            is AddScheduleAction.OnShowDialogDate -> updateState {
                if (action.show) {
                    copy(
                        showDialogDate = true,
                        showBackDialog = false
                    )
                } else {
                    copy(showDialogDate = false)
                }
            }
        }
    }

    private fun onBackClicked() {
        if (screenState.isNotEmpty) {
            updateState {
                copy(
                    showBackDialog = true,
                    showDialogDate = false
                )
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

        if (!state.isValidSchedule || state.startDate == null || state.endDate == null) return

        viewModelScope.launch {
            val result = addCustomScheduleUseCase(
                state.name.trim(),
                state.startDate,
                state.endDate,
                state.timetableType
            )

            if (result.second) {
                scheduleRepos.openDefault()
            } else {
                scheduleRepos.getAndOpen(result.first)
            }

            appRouter.onBack()
        }
    }
}