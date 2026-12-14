package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.hidden_events

import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.uiStateDelegate
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.EventRepos
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

@HiltViewModel(
    assistedFactory = HiddenEventsViewModel.Factory::class
)
internal class HiddenEventsViewModel @AssistedInject constructor(
    private val eventRepos: EventRepos,
    private val appRouter: AppRouter,
    private val converter: HiddenEventsConverter,
    @Assisted
    private val timetableId: Long
) : BaseViewModel<HiddenEventsState, HiddenEventsAction>(HiddenEventsState()) {

    val uiState by uiStateDelegate(converter::toUiState)

    override fun onScreenInitialized() {
        super.onScreenInitialized()

        eventRepos.observeHiddenEvents(timetableId).onEach { events ->
            updateState {
                copy(items = events)
            }
        }
            .launchIn(viewModelScope)
    }

    override fun onAction(action: HiddenEventsAction) {
        when (action) {
            is HiddenEventsAction.OnBackClicked -> onBackClicked()
            is HiddenEventsAction.OnShowEvent -> onShowEvent(action.id)
        }
    }

    private fun onBackClicked() {
        appRouter.onBack()
    }

    private fun onShowEvent(eventId: Long) {
        viewModelScope.launch {
            eventRepos.updateIsHidden(
                eventId, false
            )
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(timetableId: Long): HiddenEventsViewModel
    }
}