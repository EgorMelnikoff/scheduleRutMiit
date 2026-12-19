package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.review

import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.common.time_provider.TimeProvider
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.observer.ObserveSummaryUseCase
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.dayPeriod
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
internal class ReviewViewModel @Inject constructor(
    private val observeSummaryUseCase: ObserveSummaryUseCase,
    private val timeProvider: TimeProvider,
    private val appRouter: AppRouter,
) : BaseViewModel<ReviewState, ReviewAction>(ReviewState()) {

    override fun onScreenInitialized() {
        super.onScreenInitialized()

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
            ReviewAction.OnSavedSchedulesClicked -> onSavedSchedulesClicked()
            ReviewAction.OnFindScheduleClicked -> onFindScheduleClicked()
            ReviewAction.OnCurriculumClicked -> onCurriculumClicked()
            ReviewAction.OnTasksClicked -> onTasksClicked()
            ReviewAction.OnNewsCLicked -> onNewsCLicked()
            is ReviewAction.OnRenameScheduleClicked -> onRenameScheduleClicked(action.scheduleId)


            ReviewAction.OnSettingsClicked -> onSettingsClicked()
            is ReviewAction.OnShowServices -> updateState {
                copy(showServices = action.show)
            }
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

    private fun onSavedSchedulesClicked() {
        appRouter.navigateTo(Route.Dialog.ScheduleList)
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
}