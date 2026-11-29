package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail

import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.common.error.toAppError
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.network.handler.errorHandler
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiEvent
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.sendErrorEvent
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.sendInfoEvent
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.curriculum.R
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.repos.CurriculumRepos
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.use_case.LoadCurriculumDetailUseCase
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.cache.FetchScheduleCache
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.FetchScheduleEvent
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

@HiltViewModel(
    assistedFactory = CurriculumDetailViewModel.Factory::class
)
internal class CurriculumDetailViewModel @AssistedInject constructor(
    private val curriculumRepos: CurriculumRepos,
    private val fetchScheduleCache: FetchScheduleCache,
    private val loadCurriculumDetailUseCase: LoadCurriculumDetailUseCase,
    private val curriculumDetailUiStateConverter: CurriculumDetailUiStateConverter,
    private val appRouter: AppRouter,
    @Assisted
    private val curriculumId: Int
) : BaseViewModel<CurriculumDetailState, CurriculumDetailUiState, CurriculumDetailAction>(
    CurriculumDetailState(curriculumId = curriculumId)
) {
    private val _uiEventFlow = MutableSharedFlow<UiEvent>()
    val uiEvent = _uiEventFlow.asSharedFlow()

    override fun CurriculumDetailState.toUiState(): CurriculumDetailUiState =
        curriculumDetailUiStateConverter.toUiState(this)

    override fun onScreenInitialized() {
        loadPlan()
        observeSavedPlans()
        loadDetail()
    }

    override fun onAction(action: CurriculumDetailAction) {
        when (action) {
            CurriculumDetailAction.OnBackClicked -> appRouter.onBack()

            CurriculumDetailAction.OnSaveClick -> onSaveClick()

            is CurriculumDetailAction.OnSemesterClick -> updateState {
                toggle(action.semesterNumber)
            }

            CurriculumDetailAction.OnRetryClick -> loadDetail()
            is CurriculumDetailAction.OnLecturerClick -> onLecturerClick(action.id, action.name)

            is CurriculumDetailAction.OnDisciplineLecturersClick -> updateState {
                copy(disciplineSheet = action.disciplineName)
            }

            CurriculumDetailAction.OnDismissLecturersSheet -> updateState {
                copy(disciplineSheet = null)
            }
        }
    }

    private fun loadPlan() {
        launchToCoroutine(
            handler = errorHandler(
                tag = "loadPlan"
            )
        ) {
            val plan = curriculumRepos.fetchEduPlans()
                .firstOrNull { it.idEduPlan == curriculumId.toLong() }
            updateState { copy(plan = plan) }
        }
    }

    private fun observeSavedPlans() {
        viewModelScope.launch {
            curriculumRepos.observeSavedPlans().collect { plans ->
                updateState { copy(savedPlanIds = plans.map { it.idEduPlan }.toSet()) }
            }
        }
    }

    private fun onSaveClick() {
        val plan = screenState.plan ?: return
        val isSaved = plan.idEduPlan in screenState.savedPlanIds

        launchToCoroutine(
            handler = errorHandler(
                tag = "onSaveClick"
            )
        ) {
            if (isSaved) {
                curriculumRepos.deleteSavedPlanById(plan.idEduPlan)
            } else {
                curriculumRepos.savePlan(plan)
                _uiEventFlow.sendInfoEvent(
                    UiEvent.InfoMessage(
                        UiText.StringResource(R.string.curriculum_detail_plan_saved)
                    )
                )
            }
        }
    }

    private fun loadDetail() {
        updateState { copy(isLoading = true, error = null) }
        launchToCoroutine(
            handler = errorHandler(
                tag = "loadCurriculumDetail"
            ) { e ->
                val appError = e.toAppError()
                viewModelScope.launch {
                    _uiEventFlow.sendErrorEvent(appError)
                }
                updateState { copy(error = appError, isLoading = false) }
            }
        ) {
            val result = loadCurriculumDetailUseCase(curriculumId.toLong())
            updateState {
                copy(
                    semesters = result.first,
                    isLoading = false
                ).setLecturers(result.second)
            }
        }
    }

    private fun onLecturerClick(id: Long, name: String) {
        fetchScheduleCache.addFetchEvent(
            FetchScheduleEvent(
                apiId = id.toInt(),
                name = name,
                type = ScheduleType.PERSON
            )
        )
        appRouter.navigateTo(Route.Page.Schedule, true)
    }

    @AssistedFactory
    interface Factory {
        fun create(curriculumId: Int): CurriculumDetailViewModel
    }
}
