package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.review

import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.common.time_provider.TimeProvider
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.ScheduleRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.DeleteScheduleUseCase
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.SetDefaultScheduleUseCase
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.observer.ObserveSummaryUseCase
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.dayPeriod
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class ReviewViewModel @Inject constructor(
    private val observeSummaryUseCase: ObserveSummaryUseCase,
    private val timeProvider: TimeProvider,

    private val setDefaultScheduleUseCase: SetDefaultScheduleUseCase,
    private val deleteScheduleUseCase: DeleteScheduleUseCase,

    private val appRouter: AppRouter,
    private val scheduleRepos: ScheduleRepos
) : BaseViewModel<ReviewState, ReviewAction>(ReviewState()) {

    override fun onScreenInitialized() {
        super.onScreenInitialized()
        scheduleRepos.observeAll().onEach { schedules ->
            updateState {
                copy(schedules = schedules)
            }
        }
            .launchIn(viewModelScope)

        timeProvider.currentHour
            .onEach { dateTime ->
                updateState {
                    copy(
                        currentDate = dateTime.toLocalDate(),
                        dayPeriod = dateTime.dayPeriod()
                    )
                }
            }
            .launchIn(viewModelScope)

        observeSummaryUseCase()
            .onEach { summary ->
                updateState {
                    copy(summaryState = summary)
                }
            }
            .launchIn(viewModelScope)
    }

    override fun onAction(action: ReviewAction) {
        when (action) {
            ReviewAction.OnCreateScheduleClicked -> onCreateScheduleClicked()
            ReviewAction.OnFindScheduleClicked -> onFindScheduleClicked()
            ReviewAction.OnCurriculumClicked -> onCurriculumClicked()
            ReviewAction.OnTasksClicked -> onTasksClicked()
            ReviewAction.OnNewsCLicked -> onNewsCLicked()
            is ReviewAction.OnRenameScheduleClicked -> onRenameScheduleClicked(action.scheduleId)

            is ReviewAction.OnSetSchedule -> onSetSchedule(
                action.scheduleId,
                action.setDefault
            )

            is ReviewAction.OnDeleteSchedule -> onDeleteSchedule(
                action.id,
                action.isDefault
            )

            is ReviewAction.OnShowSchedules -> updateState {
                copy(showSchedules = action.show)
            }

            is ReviewAction.OnShowServices -> updateState {
                copy(showServices = action.show)
            }

            is ReviewAction.OnShowDeleteScheduleSheet -> updateState {
                if (action.schedule != null) {
                    copy(
                        scheduleDeleteSheet = action.schedule,
                        scheduleSheet = null
                    )
                } else {
                    copy(scheduleDeleteSheet = null)
                }
            }

            is ReviewAction.OnShowScheduleSheet -> updateState {
                if (action.schedule != null) {
                    copy(
                        scheduleSheet = action.schedule,
                        scheduleDeleteSheet = null
                    )
                } else {
                    copy(scheduleSheet = null)
                }
            }

            ReviewAction.OnSettingsClicked -> onSettingsClicked()
        }
    }

    private fun onSettingsClicked() {
        appRouter.navigateTo(Route.Dialog.Settings)
    }


    private fun onCreateScheduleClicked() {
        appRouter.navigateTo(Route.Dialog.AddSchedule)
    }

    private fun onFindScheduleClicked() {
        appRouter.navigateTo(Route.Dialog.Search)
    }

    private fun onCurriculumClicked() {
        appRouter.navigateTo(Route.Page.CurriculumList)
    }

    private fun onTasksClicked() {
        appRouter.navigateTo(Route.Dialog.TaskList)
    }

    private fun onNewsCLicked() {
        appRouter.navigateTo(Route.Page.News)
    }

    private fun onRenameScheduleClicked(scheduleId: Long) {
        appRouter.navigateTo(Route.Dialog.RenameSchedule(scheduleId))
    }

    private fun onSetSchedule(
        scheduleId: Long,
        setDefault: Boolean = false,
    ) {
        viewModelScope.launch {
            if (setDefault) {
                setDefaultScheduleUseCase(scheduleId)
                scheduleRepos.openDefault()
            } else {
                scheduleRepos.getAndOpen(scheduleId)
                appRouter.navigateTo(Route.Page.Schedule)
            }

            updateState {
                copy(
                    scheduleSheet = null
                )
            }

        }
    }

    private fun onDeleteSchedule(
        id: Long,
        isDefault: Boolean
    ) {
        viewModelScope.launch {
            scheduleRepos.openDefault()

            deleteScheduleUseCase(
                id, isDefault
            )
        }
    }
}