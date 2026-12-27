package com.egormelnikoff.schedulerutmiit.tasks.ui.detail

import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.uiStateDelegate
import com.egormelnikoff.schedulerutmiit.tasks.domain.model.CreateTask
import com.egormelnikoff.schedulerutmiit.tasks.domain.model.Task
import com.egormelnikoff.schedulerutmiit.tasks.domain.repos.TaskRepos
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.time.LocalDate

@HiltViewModel(
    assistedFactory = TaskDetailViewModel.Factory::class
)
internal class TaskDetailViewModel @AssistedInject constructor(
    private val taskRepos: TaskRepos,
    private val appRouter: AppRouter,
    private val converter: TaskDetailUiStateConverter,
    @Assisted
    private val taskId: Long?,
    @Assisted
    private val date: LocalDate?
) : BaseViewModel<TaskDetailState, TaskDetailAction>(TaskDetailState()) {

    val uiState by uiStateDelegate(converter::toUiState)

    override fun onScreenInitialized() {
        super.onScreenInitialized()

        val id = taskId ?: return
        val taskDate = date ?: return

        viewModelScope.launch {
            val task = taskRepos.getByIdAndDate(id, taskDate)

            updateState {
                setTask(task)
            }
        }
    }

    override fun onAction(action: TaskDetailAction) {
        when (action) {
            TaskDetailAction.OnBackClicked -> onBackClicked()
            TaskDetailAction.OnSaveClicked -> onSaveClicked()
            is TaskDetailAction.OnDatesChanged -> updateState {
                setDates(
                    startDate = action.startDate,
                    endDate = action.endDate
                )
            }
            is TaskDetailAction.OnTagChanged -> updateState {
                copy(
                    tag = action.tag
                )
            }
            is TaskDetailAction.OnTextChanged -> updateState {
                copy(
                    text = action.text
                )
            }
            is TaskDetailAction.OnTimeChanged -> updateState {
                copy(
                    time = action.time
                )
            }

            is TaskDetailAction.OnDateClicked -> updateState {
                copy(
                    showDateDialog = action.show
                )
            }
            is TaskDetailAction.OnTimeClicked -> updateState {
                copy(
                    showTimeDialog = action.show
                )
            }
        }
    }

    private fun onBackClicked() {
        appRouter.onBack()
    }

    private fun onSaveClicked() {
        val state = screenState
        if (!state.isButtonEnabled) return

        viewModelScope.launch {
            if (state.isEdit) {
                updateTask(state)
            } else {
                createTask(state)
            }

            appRouter.onBack()
        }
    }

    private suspend fun updateTask(state: TaskDetailState) {
        taskRepos.updateTask(
            Task(
                id = state.taskId ?: return,
                text = state.text,
                tag = state.tag,
                date = state.date ?: return,
                time = state.time ?: return,
                isCompleted = state.originalIsCompleted
            )
        )
    }

    private suspend fun createTask(state: TaskDetailState) {
        taskRepos.save(
            CreateTask(
                text = state.text,
                time = state.time ?: return,
                startDate = state.startDate ?: return,
                endDate = state.endDate ?: return,
                tag = state.tag
            )
        )
    }

    @AssistedFactory
    interface Factory {
        fun create(taskId: Long?, date: LocalDate?): TaskDetailViewModel
    }
}
