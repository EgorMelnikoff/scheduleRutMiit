package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu

import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.common.time_provider.TimeProvider
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.settings.api.domain.CheckLatestReleaseUseCase
import com.egormelnikoff.schedulerutmiit.core.settings.api.repos.SettingsRepos
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.uiStateDelegate
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.observer.ObserveSummaryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class MenuViewModel @Inject constructor(
    private val observeSummaryUseCase: ObserveSummaryUseCase,
    private val checkLatestReleaseUseCase: CheckLatestReleaseUseCase,
    private val settingsRepos: SettingsRepos,
    private val timeProvider: TimeProvider,
    private val appRouter: AppRouter,
    private val converter: MenuUiStateConverter,
) : BaseViewModel<MenuState, MenuAction>(MenuState()) {

    val uiState by uiStateDelegate(converter::toUiState)

    override fun onScreenInitialized() {
        super.onScreenInitialized()

        timeProvider.currentHour
            .onEach { dateTime ->
                updateState {
                    setDate(dateTime)
                }
            }
            .launchIn(viewModelScope)

        observeSummaryUseCase()
            .onEach { summary ->
                updateState {
                    copy(summary = summary)
                }
            }
            .launchIn(viewModelScope)

        settingsRepos.observeUsedImageInMenu().onEach { used ->
            updateState {
                copy(
                    usedImage = used
                )
            }
        }.launchIn(viewModelScope)

        viewModelScope.launch {
            val updatesAvailable = checkLatestReleaseUseCase()

            updateState {
                copy(
                    updatesAvailable = updatesAvailable
                )
            }
        }
    }

    override fun onAction(action: MenuAction) {
        when (action) {
            MenuAction.OnCreateScheduleClicked -> onCreateScheduleClicked()
            MenuAction.OnSavedSchedulesClicked -> onSavedSchedulesClicked()
            MenuAction.OnFindScheduleClicked -> onFindScheduleClicked()
            MenuAction.OnCurriculumClicked -> onCurriculumClicked()
            MenuAction.OnTasksClicked -> onTasksClicked()
            MenuAction.OnNewsCLicked -> onNewsCLicked()
            is MenuAction.OnDeptListClicked -> onDeptListClicked()
            is MenuAction.OnRenameScheduleClicked -> onRenameScheduleClicked(action.scheduleId)


            MenuAction.OnSettingsClicked -> onSettingsClicked()
        }
    }

    private fun onSettingsClicked() {
        appRouter.navigateTo(Route.Dialog.Settings)
    }

    private fun onDeptListClicked() {
        appRouter.navigateTo(Route.Dialog.DeptList)
    }


    private fun onCreateScheduleClicked() {
        appRouter.navigateTo(Route.Dialog.AddSchedule())
    }

    private fun onFindScheduleClicked() {
        appRouter.navigateTo(Route.Dialog.Search)
    }

    private fun onSavedSchedulesClicked() {
        appRouter.navigateTo(Route.Dialog.ScheduleList(false))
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
        appRouter.navigateTo(Route.Dialog.AddSchedule(scheduleId))
    }
}