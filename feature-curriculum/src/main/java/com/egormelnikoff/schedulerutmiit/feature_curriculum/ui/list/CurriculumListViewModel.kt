package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list

import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.common.error.toAppError
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.network.handler.errorHandler
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiEvent
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.sendErrorEvent
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.uiStateDelegate
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.repos.CurriculumRepos
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.Duration.Companion.milliseconds

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
internal class CurriculumListViewModel @Inject constructor(
    private val curriculumRepos: CurriculumRepos,
    private val converter: CurriculumListUiStateConverter,
    private val appRouter: AppRouter
) : BaseViewModel<CurriculumListState, CurriculumListAction>(
    CurriculumListState()
) {
    private val _uiEventFlow = MutableSharedFlow<UiEvent>()
    val uiEvent = _uiEventFlow.asSharedFlow()

    val uiState by uiStateDelegate(converter::toUiState)

    override fun onScreenInitialized() {
        curriculumRepos.observeSavedPlans()
            .onEach { savedPlans ->
                updateState {
                    copy(
                        savedPlans = savedPlans
                    )
                }
            }
            .launchIn(viewModelScope)

        viewModelScope.launch {
            state
                .map { it.searchQuery }
                .debounce(300.milliseconds)
                .distinctUntilChanged()
                .mapLatest { query ->
                    if (query.isBlank()) {
                        setDefaultSearchState()
                        return@mapLatest null
                    }
                    updateState { copy(isLoading = true) }

                    try {
                        curriculumRepos.fetchEduPlans()
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        _uiEventFlow.sendErrorEvent(e.toAppError())
                        updateState { copy(error = e.toAppError(), isLoading = false) }
                        null
                    }
                }.collect { plans ->
                    plans?.let(::applySearchResult)
                }
        }
    }

    override fun onAction(action: CurriculumListAction) {
        when (action) {
            is CurriculumListAction.OnChangeQuery -> {
                updateState { copy(searchQuery = action.query) }
            }

            is CurriculumListAction.OnYearClick -> {
                updateState { copy(selectedYear = action.year) }
            }

            is CurriculumListAction.OnPlanClick -> {
                appRouter.navigateTo(
                    Route.Dialog.CurriculumDetail(
                        curriculumId = action.plan.idEduPlan.toInt()
                    )
                )
            }

            is CurriculumListAction.OnDeleteSavedPlan -> {
                launchToCoroutine(
                    handler = errorHandler(
                        tag = "deleteSavedPlan"
                    )
                ) {
                    curriculumRepos.deleteSavedPlanById(action.planId)
                }
            }

            CurriculumListAction.OnClearState -> {
                updateState { setDefaultState() }
            }
        }
    }

    private fun applySearchResult(allPlans: List<Plan>) {
        updateState {
            copy(
                allPlans = allPlans,
                isEmptyQuery = false,
                isLoading = false,
                error = null
            )
        }
    }

    private fun setDefaultSearchState() {
        updateState {
            copy(
                allPlans = listOf(),
                selectedYear = null,
                isEmptyQuery = true,
                isLoading = false,
                error = null
            )
        }
    }
}
