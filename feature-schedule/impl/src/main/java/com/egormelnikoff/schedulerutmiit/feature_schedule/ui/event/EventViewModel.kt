package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.common.helper.ClipboardHelper
import com.egormelnikoff.schedulerutmiit.core.common.helper.ShareHelper
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.network.handler.errorHandler
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.uiStateDelegate
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.cache.FetchScheduleCache
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.FetchScheduleEvent
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.ScheduleDataSource
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Group
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Lecturer
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Room
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.EventRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.UpdateEventCommentUseCase
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.UpdateEventTagUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.time.LocalDate
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel(
    assistedFactory = EventViewModel.Factory::class
)
internal class EventViewModel @AssistedInject constructor(
    private val eventRepos: EventRepos,
    private val scheduleDataSource: ScheduleDataSource,
    private val updateEventCommentUseCase: UpdateEventCommentUseCase,
    private val updateEventTagUseCase: UpdateEventTagUseCase,
    private val converter: EventConverter,

    private val appRouter: AppRouter,
    private val fetchScheduleCache: FetchScheduleCache,
    private val clipboardHelper: ClipboardHelper,
    private val shareHelper: ShareHelper,
    @Assisted
    private val eventId: Long,
    @Assisted
    private val date: LocalDate?
) : BaseViewModel<EventState, EventAction>(EventState()) {

    private var updateEventCommentJob: Job? = null

    val uiState by uiStateDelegate(converter::toUiState)

    override fun onScreenInitialized() {
        launchToCoroutine(
            handler = errorHandler(
                tag = "EventViewModel"
            )
        ) {
            val event = eventRepos.getById(eventId)
            val eventExtraData = eventRepos.getExtraByEventId(eventId, date)
            val schedule = scheduleDataSource.getById(event.scheduleId)

            updateState {
                toContent(
                    event = event,
                    schedule = schedule,
                    eventExtraData = eventExtraData,
                    date = date
                )
            }
        }
    }

    override fun onAction(action: EventAction) {
        when (action) {
            is EventAction.OnBackClicked -> onBackCLicked()
            is EventAction.OnGroupClicked -> onGroupClicked(action.group)
            is EventAction.OnLecturerClicked -> onLecturerClicked(action.lecturer)

            is EventAction.OnEditEventClicked -> onEditEventClicked(
                action.eventId,
                action.scheduleId
            )

            is EventAction.OnShowDeleteDialog -> updateState {
                showDeleteDialog(action.value)
            }

            is EventAction.OnShowHideDialog -> updateState {
                showHideDialog(action.value)
            }

            is EventAction.OnShowMoreDialog -> updateState {
                showActionsDialog(action.value)
            }

            is EventAction.OnCommentChanged -> onCommentChanged(action.comment)
            is EventAction.OnTagChanged -> onTagChanged(action.tag)

            is EventAction.OnHideEvent -> onHideEvent(action.eventId)
            is EventAction.OnDeleteEvent -> onDeleteEvent(action.eventId)

            is EventAction.OnGroupLongClicked -> onCopyText(action.group.name)
            is EventAction.OnLecturerLongClicked -> onCopyText(action.lecturer.fullFio)

            is EventAction.OnSendClicked -> onSendClicked(action.text)
            is EventAction.OnRoomClicked -> onRoomClicked(action.room)
            is EventAction.OnRoomLongClicked -> onCopyText(action.room.name)
        }
    }

    private fun onBackCLicked() {
        appRouter.onBack()
    }

    private fun onCommentChanged(comment: String) {
        updateState {
            copy(
                eventExtraData = eventExtraData?.copy(
                    comment = comment
                )
            )
        }
        saveComment(comment)
    }

    private fun onTagChanged(tag: Int) {
        updateState {
            copy(
                eventExtraData = eventExtraData?.copy(
                    tag = tag
                )
            )
        }
        saveTag(tag)
    }

    private fun onGroupClicked(group: Group) {
        launchToCoroutine(
            errorHandler(
                "onGroupClicked"
            ) { e ->
                Log.e("onGroupClicked", e.message, e)
            }
        ) {
            fetchScheduleCache.addFetchEvent(
                FetchScheduleEvent(
                    name = group.name,
                    apiId = group.id,
                    type = ScheduleType.GROUP
                )
            )
            appRouter.navigateTo(Route.Page.Schedule, true)
        }
    }

    private fun onLecturerClicked(lecturer: Lecturer) {
        launchToCoroutine(
            errorHandler(
                "onLecturerClicked"
            ) { e ->
                Log.e("onLecturerClicked", e.message, e)
            }
        ) {
            fetchScheduleCache.addFetchEvent(
                FetchScheduleEvent(
                    name = lecturer.shortFio,
                    apiId = lecturer.id,
                    type = ScheduleType.PERSON
                )
            )
            appRouter.navigateTo(Route.Page.Schedule, true)
        }
    }


    private fun onRoomClicked(room: Room) {
        launchToCoroutine(
            errorHandler(
                "onRoomClicked"
            ) { e ->
                Log.e("onRoomClicked", e.message, e)
            }
        ) {
            fetchScheduleCache.addFetchEvent(
                FetchScheduleEvent(
                    name = room.name,
                    apiId = room.id,
                    type = ScheduleType.ROOM
                )
            )
            appRouter.navigateTo(Route.Page.Schedule, true)
        }
    }

    private fun onHideEvent(eventId: Long) {
        viewModelScope.launch {
            eventRepos.updateIsHidden(eventId, true)
            appRouter.onBack()
        }
    }

    private fun onDeleteEvent(eventId: Long) {
        viewModelScope.launch {
            eventRepos.deleteById(eventId)
            appRouter.onBack()
        }
    }

    private fun onEditEventClicked(
        eventId: Long, scheduleId: Long
    ) {
        appRouter.navigateTo(
            Route.Dialog.EditEvent(
                eventId, scheduleId
            ),
            true
        )
    }

    private fun onCopyText(text: String) {
        clipboardHelper.copyText(text)
    }

    private fun onSendClicked(text: String) {
        shareHelper.shareText(text)
    }

    private fun saveComment(
        comment: String
    ) {
        val state = screenState
        if (state.event != null) {
            viewModelScope.launch {
                updateEventCommentJob?.cancelAndJoin()
                delay(300.milliseconds)

                updateEventCommentUseCase(
                    date = date,
                    scheduleId = state.event.scheduleId,
                    event = state.event,
                    comment = comment
                )
            }.also {
                updateEventCommentJob = it
            }
        }
    }

    private fun saveTag(
        tag: Int
    ) {
        updateState {
            copy(
                eventExtraData = eventExtraData?.copy(
                    tag = tag
                )
            )
        }
        val state = screenState

        if (state.event != null) {
            viewModelScope.launch {
                updateEventTagUseCase(
                    date,
                    state.event.scheduleId,
                    state.event,
                    tag
                )
            }
        }
    }


    @AssistedFactory
    interface Factory {
        fun create(eventId: Long, date: LocalDate?): EventViewModel
    }
}