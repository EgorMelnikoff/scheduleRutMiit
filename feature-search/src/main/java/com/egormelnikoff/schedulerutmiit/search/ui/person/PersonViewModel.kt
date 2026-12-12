package com.egormelnikoff.schedulerutmiit.search.ui.person

import com.egormelnikoff.schedulerutmiit.core.common.error.toAppError
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.network.handler.errorHandler
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiEvent
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.uiStateDelegate
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.cache.FetchScheduleCache
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.FetchScheduleEvent
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.search.domain.repos.SearchRepos
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

@HiltViewModel(
    assistedFactory = PersonViewModel.Factory::class
)
internal class PersonViewModel @AssistedInject constructor(
    private val converter: PersonScreenConverter,
    private val searchRepos: SearchRepos,
    private val fetchScheduleCache: FetchScheduleCache,
    private val appRouter: AppRouter,
    @Assisted
    private val personId: Int
) : BaseViewModel<PersonState, PersonAction>(PersonState()) {

    private val _uiEventFlow = MutableSharedFlow<UiEvent>()
    val uiEvent = _uiEventFlow.asSharedFlow()

    val uiState by uiStateDelegate(converter::toUiState)

    override fun onAction(action: PersonAction) {
        when (action) {
            is PersonAction.OnBack -> onBackClicked()
            is PersonAction.OnP2R -> onP2R()
            is PersonAction.OnScheduleClicked -> onScheduleClicked(personId)
            is PersonAction.OnLinkClicked -> {}
        }
    }

    override fun onScreenInitialized() {
        super.onScreenInitialized()

        getPersonById(personId)
    }

    private fun onBackClicked() {
        appRouter.onBack()
    }

    private fun onP2R() {
        getPersonById(personId)
    }

    private fun onScheduleClicked(personId: Int) {
        fetchScheduleCache.addFetchEvent(
            FetchScheduleEvent(
                apiId = personId,
                name = screenState.person?.fio.orEmpty(),
                type = ScheduleType.PERSON
            )
        )
        appRouter.navigateTo(Route.Page.Schedule, true)
    }

    private fun getPersonById(id: Int) {
        launchToCoroutine(
            handler = errorHandler(
                tag = "Person $id"
            ) { throwable ->
                updateState {
                    toError(throwable.toAppError())
                }
            }
        ) {
            updateState {
                toLoading()
            }

            val person = searchRepos.getPersonV2(id)

            updateState {
                toContent(
                    personId = id,
                    person = person
                )
            }
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(personId: Int): PersonViewModel
    }
}