package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu

import com.egormelnikoff.schedulerutmiit.core.common.consts.DateTimeFormatters.dayMonthYearFormatter
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.model.ImageVo
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.DayPeriod
import java.time.LocalDate
import javax.inject.Inject

internal class MenuUiStateConverter @Inject constructor() {
    fun toUiState(state: MenuState): MenuUiState {
        return MenuUiState(
            titleText = state.summaryState?.let {
                UiText.Simple(it.scheduleName)
            },
            subtitleText = state.summaryState?.let {
                UiText.Simple(it.timetableName)
            },
            image = ImageVo(
                dayPeriod = state.dayPeriod,
                title = getTitleText(state.dayPeriod),
                subtitle = getSubtitleText(
                    state.currentDate,
                    state.summaryState
                )
            )
        )
    }


    private fun getTitleText(dayPeriod: DayPeriod): UiText {
        return when (dayPeriod) {
            DayPeriod.MORNING -> UiText.Resource(R.string.schedule_good_morning)
            DayPeriod.DAY -> UiText.Resource(R.string.schedule_good_afternoon)
            DayPeriod.EVENING -> UiText.Resource(R.string.schedule_good_evening)
            DayPeriod.NIGHT -> UiText.Resource(R.string.schedule_good_night)
        }
    }

    private fun getSubtitleText(
        date: LocalDate?,
        summaryState: SummaryState?
    ): UiText? {
        if (date == null || summaryState == null) {
            return null
        }

        return UiText.Multi(
            buildList {
                when (summaryState.date) {
                    date -> {
                        add(UiText.Resource(R.string.schedule_today))
                    }

                    date.plusDays(1) -> {
                        add(UiText.Resource(R.string.schedule_tomorrow))
                    }

                    else -> {
                        add(UiText.Simple(summaryState.date.format(dayMonthYearFormatter)))
                    }
                }

                add(UiText.Simple(" "))

                if (summaryState.events.isEmpty()) {
                    add(UiText.Resource(R.string.schedule_no_events))
                } else {
                    add(
                        UiText.Plural(
                            R.plurals.schedule_events,
                            summaryState.events.size,
                            listOf(summaryState.events.size)
                        )
                    )
                }
            }
        )
    }
}