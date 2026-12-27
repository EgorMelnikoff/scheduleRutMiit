package com.egormelnikoff.schedulerutmiit.tasks.ui.list

import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.common.time_provider.TimeProvider
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.uiStateDelegate
import com.egormelnikoff.schedulerutmiit.tasks.domain.repos.TaskRepos
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
internal class TaskListViewModel @Inject constructor(
    private val taskRepos: TaskRepos,
    private val appRouter: AppRouter,
    private val timeProvider: TimeProvider,
    private val converter: TaskListUiStateConverter
) : BaseViewModel<TaskListState, TaskListAction>(TaskListState()) {
    val uiState by uiStateDelegate(converter::toUiState)

    override fun onScreenInitialized() {
        super.onScreenInitialized()

        timeProvider.currentHour.onEach { dateTime ->
            updateState {
                copy(
                    dateTime = dateTime
                )
            }
        }.launchIn(viewModelScope)

        taskRepos.observeAll().onEach { tasks ->
            updateState {
                copy(
                    tasks = tasks
                )
            }
        }.launchIn(viewModelScope)
    }

    override fun onAction(action: TaskListAction) {
        when (action) {
            is TaskListAction.OnDeleteByDateAndId -> onDeleteByDateAndId(action.id, action.date)
            is TaskListAction.OnDeleteById -> onDeleteById(action.id)
            is TaskListAction.OnUpdateIsCompleted -> onUpdateIsCompleted(
                action.id,
                action.date,
                action.isCompleted
            )

            is TaskListAction.OnAddClicked -> onAddClicked()
            is TaskListAction.OnTaskClicked -> onTaskClicked(action.taskId, action.date)
        }
    }

    private fun onDeleteByDateAndId(
        id: Long,
        date: LocalDate,
    ) {
        viewModelScope.launch {
            taskRepos.deleteByDateAndId(id, date)
        }
    }

    private fun onDeleteById(
        id: Long,
    ) {
        viewModelScope.launch {
            taskRepos.deleteById(id)
        }
    }

    private fun onUpdateIsCompleted(
        id: Long,
        date: LocalDate,
        isCompleted: Boolean
    ) {
        viewModelScope.launch {
            taskRepos.updateIsCompleted(
                id = id,
                date = date,
                isCompleted = isCompleted
            )
        }
    }

    fun onTaskClicked(taskId: Long, date: LocalDate) {
        appRouter.navigateTo(Route.Dialog.TaskDetail(taskId, date))
    }

    fun onAddClicked() {
        appRouter.navigateTo(Route.Dialog.TaskDetail())
    }
}