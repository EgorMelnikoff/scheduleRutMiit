package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list

import com.egormelnikoff.schedulerutmiit.core.common.consts.DateTimeFormatters.dayMonthNameFormatter
import com.egormelnikoff.schedulerutmiit.core.common.consts.DateTimeFormatters.dayMonthYearFormatter
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithTimetables
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableWithEvents
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.model.ScheduleItemVo
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.model.TimetableItemVo
import java.util.Locale
import javax.inject.Inject

internal class ScheduleListConverter @Inject constructor() {
    fun toUiState(state: ScheduleListState): ScheduleListUiState {
        return ScheduleListUiState(
            schedules = state.items.map {
                it.toVo(
                    defaultScheduleId = state.defaultScheduleId,
                    selectedScheduleId = state.selectedScheduleId
                )
            },
            isMoreSheetVisible = state.isMoreSheetVisible,
            isImportSheetVisible = state.isImportSheetVisible,
            scheduleSheetId = state.scheduleSheetId,
            deleteScheduleId = state.deleteScheduleId,
            isButtonEnabled = state.isButtonEnabled
        )
    }

    private fun ScheduleWithTimetables.toVo(
        defaultScheduleId: Long?,
        selectedScheduleId: Long?
    ): ScheduleItemVo {
        return ScheduleItemVo(
            id = this.schedule.id,
            name = this.schedule.shortName,
            description = if (this.schedule.type != ScheduleType.MY) {
                UiText.Multi(
                    listOf(
                        UiText.Resource(
                            R.string.schedule_current_on
                        ),
                        UiText.Simple(" "),
                        UiText.Simple(
                            "${schedule.lastTimeUpdate.format(dayMonthNameFormatter.withLocale(Locale.getDefault()))}"
                        )
                    )
                )
            } else {
                null
            },
            type = when(this.schedule.type) {
                ScheduleType.GROUP -> UiText.Resource(R.string.schedule_group)
                ScheduleType.PERSON -> UiText.Resource(R.string.schedule_lecturer)
                ScheduleType.MY -> UiText.Resource(R.string.schedule_custom)
                else -> null
            },
            isDefault =  this.schedule.id == defaultScheduleId,
            isSelected = this.schedule.id == selectedScheduleId,
            timetables = this.timetablesWithEvents.map { it.toVo() }
        )
    }

    private fun TimetableWithEvents.toVo(): TimetableItemVo {
        return TimetableItemVo(
            id = this.timetable.id,
            name = this.timetable.timetableType.typeName,
            description = "${this.timetable.startDate.format(dayMonthYearFormatter)}" +
                    " - ${this.timetable.endDate.format(dayMonthYearFormatter)}",
            isDefault = this.timetable.isDefault
        )
    }
}