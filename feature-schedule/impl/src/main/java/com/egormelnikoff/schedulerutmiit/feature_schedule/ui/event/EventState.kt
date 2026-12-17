package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.event

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.EventExtraData
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Timetable
import java.time.LocalDate

internal data class EventState(
    val mode: Mode = Mode.Loading,
    val event: Event? = null,
    val date: LocalDate? = null,
    val timetable: Timetable? = null,
    val eventExtraData: EventExtraData? = null,

    val showDeleteDialog: Boolean = false,
    val showHideDialog: Boolean = false,
    val showActionsDialog: Boolean = false
) {
    fun initState(
        event: Event,
        timetable: Timetable,
        date: LocalDate?
    )= copy(
        event = event,
        timetable = timetable,
        mode = Mode.Content,
        date = date
    )

    fun setExtra(
        eventExtraData: EventExtraData?
    ) = copy(
        eventExtraData = eventExtraData
    )

    fun showDeleteDialog(showDeleteDialog: Boolean) = if (showDeleteDialog) {
        copy(
            showDeleteDialog = true,
            showHideDialog = false,
            showActionsDialog = false
        )
    } else {
        copy(showDeleteDialog = false)
    }

    fun showHideDialog(showHideDialog: Boolean) = if (showHideDialog) {
        copy(
            showHideDialog = true,
            showDeleteDialog = false,
            showActionsDialog = false
        )
    } else {
        copy(showHideDialog = false)
    }

    fun showActionsDialog(showActionsDialog: Boolean) = if (showActionsDialog) {
        copy(
            showActionsDialog = true,
            showDeleteDialog = false,
            showHideDialog = false
        )
    } else {
        copy(showActionsDialog = false)
    }

    sealed interface Mode {
        data object Loading : Mode
        data object Content : Mode
    }
}