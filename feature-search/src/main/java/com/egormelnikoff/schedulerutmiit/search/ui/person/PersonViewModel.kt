package com.egormelnikoff.schedulerutmiit.search.ui.person

import com.egormelnikoff.schedulerutmiit.core.common.error.toAppError
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.network.handler.errorHandler
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.uiStateDelegate
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.cache.FetchScheduleCache
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.FetchSchedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.search.domain.repos.SearchRepos
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel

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

    val uiState by uiStateDelegate(converter::toUiState)

    override fun onAction(action: PersonAction) {
        when (action) {
            is PersonAction.OnBack -> onBackClicked()
            is PersonAction.OnP2R -> onP2R()
            is PersonAction.OnScheduleClicked -> onScheduleClicked(personId)
            is PersonAction.OnUrlClicked -> onUrlClicked(action.url)
            is PersonAction.OnPhotoClicked -> onPhotoClicked(action.photoUrl)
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

    private fun onUrlClicked(url: String) {
        appRouter.launchUrl(url)
    }

    private fun onPhotoClicked(photoUrl: String) {
        appRouter.openImageViewer(listOf(photoUrl))
    }

    private fun onScheduleClicked(personId: Int) {
        fetchScheduleCache.addFetchEvent(
            FetchSchedule(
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