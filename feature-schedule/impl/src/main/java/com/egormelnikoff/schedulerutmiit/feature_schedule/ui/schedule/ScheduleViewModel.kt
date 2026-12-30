package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule

import android.net.Uri
import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.common.domain.AppRepos
import com.egormelnikoff.schedulerutmiit.core.common.error.toAppError
import com.egormelnikoff.schedulerutmiit.core.common.time_provider.TimeProvider
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route.Dialog.EditEvent
import com.egormelnikoff.schedulerutmiit.core.network.handler.errorHandler
import com.egormelnikoff.schedulerutmiit.core.settings.api.model.ScheduleView
import com.egormelnikoff.schedulerutmiit.core.settings.api.repos.SettingsRepos
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiEvent
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.sendErrorEvent
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.sendEvent
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.uiStateDelegate
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.cache.FetchScheduleCache
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.FetchSchedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.EventRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.ScheduleRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.DeleteScheduleUseCase
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.RefreshScheduleUseCase
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.SetDefaultScheduleUseCase
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.SetDefaultTimetableUseCase
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.export.ExportDataUseCase
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.export.ImportDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
internal class ScheduleViewModel @Inject constructor(
    private val refreshScheduleUseCase: RefreshScheduleUseCase,

    private val deleteScheduleUseCase: DeleteScheduleUseCase,
    private val setDefaultScheduleUseCase: SetDefaultScheduleUseCase,
    private val setDefaultTimetableUseCase: SetDefaultTimetableUseCase,
    private val eventRepos: EventRepos,
    private val appRepos: AppRepos,
    private val scheduleRepos: ScheduleRepos,
    private val settingsRepos: SettingsRepos,
    private val fetchScheduleCache: FetchScheduleCache,
    private val importDataUseCase: ImportDataUseCase,
    private val exportDataUseCase: ExportDataUseCase,
    private val appRouter: AppRouter,
    private val timeProvider: TimeProvider,
    private val converter: ScheduleUiStateConverter
) : BaseViewModel<ScheduleState, ScheduleAction>(ScheduleState()) {

    private val _uiEventFlow = MutableSharedFlow<UiEvent>()
    val uiEvent = _uiEventFlow.asSharedFlow()

    val uiState by uiStateDelegate(converter::toUiState)

    private var fetchScheduleJob: Job? = null
    private var updateScheduleJob: Job? = null

    init {
        fetchScheduleCache.scheduleRequests
            .onEach { event ->
                handleFetchEvent(event)
            }
            .launchIn(viewModelScope)
    }

    override fun onScreenInitialized() {
        scheduleRepos.observeAll()
            .onEach { schedules ->
                updateState {
                    copy(schedules = schedules)
                }
            }
            .launchIn(viewModelScope)

        scheduleRepos.currentSchedule
            .onEach { current ->
                updateState {
                    copy(
                        scheduleWithTimetables = current,
                        isSaved = !scheduleRepos.isSaved,
                        mode = when {
                            current != null -> ScheduleState.Mode.Content
                            mode is ScheduleState.Mode.Error -> mode
                            else -> ScheduleState.Mode.Empty
                        }
                    )
                }
            }
            .launchIn(viewModelScope)

        settingsRepos.observeAppSettings()
            .onEach { appSettings ->
                updateState {
                    copy(
                        eventExtraPolicy = appSettings.eventExtraPolicy,
                        eventView = appSettings.eventView,
                        scheduleView = appSettings.scheduleView,
                        eventsCountView = appSettings.eventsCountView
                    )
                }
            }
            .launchIn(viewModelScope)

        timeProvider.currentHour
            .onEach { dateTime ->
                updateState {
                    copy(time = dateTime)
                }
            }
            .launchIn(viewModelScope)
    }

    override fun onAction(action: ScheduleAction) {
        when (action) {
            ScheduleAction.OnP2R -> onP2R()
            is ScheduleAction.OnViewClicked -> onViewClicked(action.view)

            ScheduleAction.OnTitleClicked -> onScheduleTitleClicked()

            is ScheduleAction.OnChangeSchedule -> onSetSchedule(action.id)

            ScheduleAction.OnMenuVertClicked -> updateState {
                copy(
                    scheduleSheet = true,
                    importSheet = false,
                    returnScheduleSheet = false
                )
            }

            ScheduleAction.OnDismissScheduleSheet -> updateState {
                copy(scheduleSheet = false)
            }

            is ScheduleAction.OnSetDefaultTimetable -> onSetDefaultTimetable(
                action.timetableId,
                action.timetableApiId
            )

            ScheduleAction.OnSaveScheduleClicked -> saveCurrentSchedule()

            ScheduleAction.OnDeleteSchedule -> deleteSchedule()

            ScheduleAction.OnImportClicked -> updateState {
                copy(
                    importSheet = true,
                    scheduleSheet = false,
                    returnScheduleSheet = false
                )
            }

            ScheduleAction.OnDismissImportSheet -> updateState {
                copy(importSheet = false)
            }

            is ScheduleAction.OnImportData -> onImportData(action.uri)
            is ScheduleAction.OnExportData -> onExportData(action.uri)

            ScheduleAction.OnReturnToDefaultClicked -> updateState {
                copy(
                    returnScheduleSheet = true,
                    scheduleSheet = false,
                    importSheet = false
                )
            }

            ScheduleAction.OnDismissReturnToDefault -> updateState {
                copy(returnScheduleSheet = false)
            }

            ScheduleAction.OnReturnToDefault -> {
                updateState {
                    copy(returnScheduleSheet = false)
                }
                refreshScheduleState(showLoading = false)
            }

            is ScheduleAction.OnEventClicked -> onEventClicked(action.id, action.date)
            is ScheduleAction.OnEditEventClicked -> appRouter.navigateTo(
                EditEvent(
                    eventId = action.eventId,
                    timetableId = action.timetableId
                )
            )

            is ScheduleAction.OnHideEvent -> onHideEvent(action.id)
            is ScheduleAction.OnDeleteEvent -> onDeleteEvent(action.id)

            ScheduleAction.OnCancelLoading -> cancelLoading()
            ScheduleAction.OnCancelRefresh -> cancelRefresh()

            is ScheduleAction.OnOpenDialog -> appRouter.navigateTo(action.dialog)
            ScheduleAction.OnSetDefaultCurrentSchedule -> onSetDefaultSchedule()
            is ScheduleAction.OnUrlClicked -> onUrlClicked(action.url)
        }
    }

    private fun onP2R() {
        val current = screenState.scheduleWithTimetables ?: return

        refreshScheduleState(
            scheduleId = current.schedule.id,
            updating = true,
            showLoading = false
        )
    }

    private fun onViewClicked(view: ScheduleView) {
        viewModelScope.launch {
            settingsRepos.setScheduleView(view.next())
        }
    }

    private fun onUrlClicked(url: String) {
        appRepos.launchUrl(url)
    }

    private fun onEventClicked(eventId: Long, date: LocalDate?) {
        appRouter.navigateTo(
            Route.Dialog.EventDetail(
                eventId = eventId,
                date = date
            )
        )
    }

    private fun onImportData(uri: Uri?) {
        launchToCoroutine(
            handler = errorHandler(
                tag = "Import"
            ) { throwable ->
                viewModelScope.launch {
                    _uiEventFlow.sendErrorEvent(throwable.toAppError())
                }
            }
        ) {
            if (uri == null) {
                _uiEventFlow.sendEvent(
                    UiEvent.WarningMessage(
                        UiText.Resource(R.string.schedule_no_data)
                    )
                )
                return@launchToCoroutine
            }

            importDataUseCase(uri)
            _uiEventFlow.sendEvent(
                UiEvent.SuccessMessage(
                    UiText.Resource(R.string.schedule_success)
                )
            )
        }
    }

    private fun onExportData(uri: Uri) {
        launchToCoroutine(
            handler = errorHandler(
                tag = "Export"
            ) { throwable ->
                viewModelScope.launch {
                    _uiEventFlow.sendErrorEvent(throwable.toAppError())
                }
            }
        ) {
            exportDataUseCase(uri)
            _uiEventFlow.sendEvent(
                UiEvent.InfoMessage(
                    UiText.Resource(R.string.schedule_success)
                )
            )
        }
    }

    private fun cancelLoading() {
        viewModelScope.launch {
            fetchScheduleJob?.cancelAndJoin()
            updateScheduleJob?.cancelAndJoin()
            updateState {
                copy(mode = dataMode())
            }
        }
    }

    private fun cancelRefresh() {
        viewModelScope.launch {
            updateScheduleJob?.cancelAndJoin()
            updateState {
                copy(
                    isRefreshing = false,
                    mode = dataMode()
                )
            }
        }
    }

    private fun refreshScheduleState(
        scheduleId: Long? = null,
        updating: Boolean = false,
        showLoading: Boolean = true
    ) {
        val previousJob = updateScheduleJob

        val newUpdateScheduleJob = launchToCoroutine(
            handler = errorHandler(
                "refreshScheduleState"
            ) { throwable ->
                viewModelScope.launch {
                    _uiEventFlow.sendErrorEvent(throwable.toAppError())
                }
            }
        ) {
            previousJob?.cancelAndJoin()

            if (showLoading) {
                updateState {
                    copy(mode = ScheduleState.Mode.Loading)
                }
            }
            updateState {
                copy(isRefreshing = updating)
            }

            try {
                refreshScheduleUseCase(
                    scheduleId, updating
                )

                if (scheduleId != null) scheduleRepos.getAndOpen(scheduleId)
                else scheduleRepos.openDefault()
            } finally {
                updateState {
                    copy(
                        isRefreshing = false,
                        mode = if (showLoading) dataMode() else mode
                    )
                }
            }
        }
        updateScheduleJob = newUpdateScheduleJob
    }

    private fun handleFetchEvent(
        fetchSchedule: FetchSchedule
    ) {
        fetchScheduleCache.clear()

        val previousJob = fetchScheduleJob

        val fetchJob = launchToCoroutine(
            handler = errorHandler(
                "handleFetchEvent"
            ) { throwable ->
                updateState {
                    copy(
                        mode = ScheduleState.Mode.Error(throwable.toAppError())
                    )
                }
            },
        ) {
            previousJob?.cancelAndJoin()

            updateState {
                copy(mode = ScheduleState.Mode.Loading)
            }

            scheduleRepos.getAndOpen(
                fetchSchedule = fetchSchedule,
            )

            updateState {
                copy(mode = dataMode())
            }
        }

        fetchScheduleJob = fetchJob
    }

    private fun onSetDefaultSchedule() {
        viewModelScope.launch {
            screenState.scheduleWithTimetables?.schedule?.id?.let { scheduleId ->
                setDefaultScheduleUseCase(scheduleId)
            }
        }
    }

    private fun onScheduleTitleClicked() {
        appRouter.navigateTo(Route.Dialog.ScheduleList(true))
    }

    private fun onSetSchedule(
        scheduleId: Long,
    ) {
        viewModelScope.launch {
            scheduleRepos.getAndOpen(scheduleId)
        }
    }

    private fun saveCurrentSchedule() {
        viewModelScope.launch {
            scheduleRepos.saveOpened()
        }
    }

    private fun deleteSchedule() {
        val current = screenState.scheduleWithTimetables ?: return

        updateState {
            copy(
                scheduleSheet = false
            )
        }

        viewModelScope.launch {
            scheduleRepos.openDefault()

            deleteScheduleUseCase(
                current.schedule.id,
                current.schedule.isDefault
            )
        }
    }

    private fun onSetDefaultTimetable(
        timetableId: Long,
        timetableApiId: String
    ) {
        val current = screenState.scheduleWithTimetables ?: return

        viewModelScope.launch {
            setDefaultTimetableUseCase(
                currentScheduleWithTimetables = current,
                timetableId = timetableId,
                isSaved = screenState.isSaved,
                timetableApiId = timetableApiId
            )?.let { result ->
                scheduleRepos.openTemp(result)
            }
        }
    }

    private fun onDeleteEvent(eventId: Long) {
        viewModelScope.launch {
            eventRepos.deleteById(eventId)
        }
    }

    private fun onHideEvent(eventId: Long) {
        viewModelScope.launch {
            eventRepos.updateIsHidden(eventId, true)
        }
    }
}
