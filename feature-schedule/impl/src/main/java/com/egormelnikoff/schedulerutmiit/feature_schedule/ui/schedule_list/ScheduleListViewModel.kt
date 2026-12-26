package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list

import android.net.Uri
import androidx.lifecycle.viewModelScope
import com.egormelnikoff.schedulerutmiit.core.common.error.toAppError
import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route
import com.egormelnikoff.schedulerutmiit.core.network.handler.errorHandler
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiEvent
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.sendErrorEvent
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.sendEvent
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.uiStateDelegate
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.ScheduleRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.TimetableRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.DeleteScheduleUseCase
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.SetDefaultScheduleUseCase
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.export.ExportDataUseCase
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.export.ImportDataUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

@HiltViewModel(
    assistedFactory = ScheduleListViewModel.Factory::class
)
internal class ScheduleListViewModel @AssistedInject constructor(
    private val converter: ScheduleListConverter,
    private val scheduleRepos: ScheduleRepos,
    private val timetableRepos: TimetableRepos,
    private val setDefaultScheduleUseCase: SetDefaultScheduleUseCase,
    private val deleteScheduleUseCase: DeleteScheduleUseCase,
    private val importDataUseCase: ImportDataUseCase,
    private val exportDataUseCase: ExportDataUseCase,
    private val appRouter: AppRouter,
    @Assisted
    private val isFromSchedule: Boolean
) : BaseViewModel<ScheduleListState, ScheduleListAction>(ScheduleListState()) {
    private val _uiEventFlow = MutableSharedFlow<UiEvent>()
    val uiEvent = _uiEventFlow.asSharedFlow()

    val uiState by uiStateDelegate(converter::toUiState)

    override fun onScreenInitialized() {
        super.onScreenInitialized()
        scheduleRepos.observeAlWithTimetables()
            .onEach { items ->
                updateState {
                    setItems(items)
                }
            }
            .launchIn(viewModelScope)
    }

    override fun onAction(action: ScheduleListAction) {
        when (action) {
            ScheduleListAction.OnBackClicked -> onBackClicked()
            ScheduleListAction.OnAddClicked -> onAddClicked()
            ScheduleListAction.OnSearchClicked -> onSearchClicked()
            is ScheduleListAction.OnScheduleItemClicked -> onScheduleItemClicked(action.id)
            ScheduleListAction.OnMakeDefaultClicked -> onMakeDefaultClicked()
            is ScheduleListAction.OnTimetableClicked -> onTimetableClicked(
                scheduleId = action.scheduleId,
                timetableId = action.timetableId
            )

            is ScheduleListAction.OnImportData -> onImportData(action.uri)
            is ScheduleListAction.OnExportData -> onExportData(action.uri)

            is ScheduleListAction.OnRenameClicked -> onRenameClicked(action.scheduleId)

            is ScheduleListAction.OnDeleteClicked -> updateState {
                setScheduleSheet(null)
                    .setDeleteSheet(action.scheduleId)
            }

            ScheduleListAction.OnDismissDeleteSheet -> updateState {
                setDeleteSheet(null)
            }

            ScheduleListAction.OnConfirmDeleteClicked -> onConfirmDeleteClicked()

            ScheduleListAction.OnImportClicked -> updateState {
                setMoreSheet(isVisible = false)
                    .setImportSheet(isVisible = true)
            }

            ScheduleListAction.OnDismissImportSheet -> updateState {
                setImportSheet(isVisible = false)
            }

            ScheduleListAction.OnMoreClicked -> updateState {
                setMoreSheet(isVisible = true)
            }

            ScheduleListAction.OnMoreSheetDismiss -> updateState {
                setMoreSheet(isVisible = false)
            }

            is ScheduleListAction.OnScheduleMoreClicked -> updateState {
                setScheduleSheet(action.scheduleId)
            }

            ScheduleListAction.OnScheduleMoreDismiss -> updateState {
                setScheduleSheet(null)
            }
        }
    }

    private fun onBackClicked() {
        appRouter.onBack()
    }

    private fun onAddClicked() {
        appRouter.navigateTo(Route.Dialog.AddSchedule)
    }

    private fun onSearchClicked() {
        appRouter.navigateTo(Route.Dialog.Search)
    }

    private fun onMakeDefaultClicked() {
        viewModelScope.launch {
            if (screenState.defaultScheduleId == screenState.selectedScheduleId) {
                _uiEventFlow.sendEvent(
                    UiEvent.WarningMessage(
                        UiText.Resource(R.string.schedule_already_selected)
                    )
                )
                return@launch
            }

            screenState.selectedScheduleId?.let { scheduleId ->
                setDefaultScheduleUseCase(scheduleId)
                scheduleRepos.openDefault()
                if (isFromSchedule) {
                    appRouter.onBack()
                } else {
                    appRouter.navigateTo(Route.Page.Schedule, resetGraph = true)
                }
            }
        }
    }

    private fun onTimetableClicked(
        scheduleId: Long,
        timetableId: Long
    ) {
        viewModelScope.launch {
            timetableRepos.setDefault(scheduleId, timetableId)
            scheduleRepos.getAndOpen(scheduleId)
            if (isFromSchedule) {
                appRouter.onBack()
            } else {
                appRouter.navigateTo(Route.Page.Schedule, resetGraph = true)
            }
        }
    }

    private fun onScheduleItemClicked(id: Long) {
        updateState {
            selectSchedule(id)
        }
    }

    private fun onRenameClicked(scheduleId: Long) {
        updateState {
            setScheduleSheet(null)
        }

        appRouter.navigateTo(
            Route.Dialog.RenameSchedule(
                scheduleId = scheduleId
            )
        )
    }

    private fun onConfirmDeleteClicked() {
        val scheduleId = screenState.deleteScheduleId ?: return
        val schedule = screenState.items.firstOrNull {
            it.schedule.id == scheduleId
        } ?: return

        updateState {
            setDeleteSheet(null)
            setScheduleSheet(null)
        }

        viewModelScope.launch {
            deleteScheduleUseCase(
                scheduleId = schedule.schedule.id,
                isDefault = schedule.schedule.isDefault
            )
        }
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

    @AssistedFactory
    interface Factory {
        fun create(isFromSchedule: Boolean): ScheduleListViewModel
    }
}
