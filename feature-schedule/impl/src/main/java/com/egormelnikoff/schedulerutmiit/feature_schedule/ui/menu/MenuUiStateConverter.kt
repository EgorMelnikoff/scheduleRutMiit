package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu

import com.egormelnikoff.schedulerutmiit.core.common.consts.DateTimeFormatters.dayMonthYearFormatter
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Summary
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.model.ImageVo
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.DayPeriod
import java.time.LocalDate
import javax.inject.Inject

internal class MenuUiStateConverter @Inject constructor() {
    fun toUiState(state: MenuState): MenuUiState {
        return MenuUiState(
            titleText = state.summary?.let {
                UiText.Simple(it.scheduleName)
            },
            subtitleText = state.summary?.let {
                UiText.Simple(it.timetableName)
            },
            updatesAvailable = state.updatesAvailable,
            image = if (state.usedImage) {
                ImageVo(
                    dayPeriod = state.dayPeriod,
                    title = getTitleText(state.dayPeriod),
                    subtitle = getSubtitleText(
                        state.currentDate,
                        state.summary
                    )
                )
            } else {
                null
            }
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
        summary: Summary?
    ): UiText? {
        if (date == null || summary == null) {
            return null
        }

        return UiText.Multi(
            buildList {
                when (summary.date) {
                    date -> {
                        add(UiText.Resource(R.string.schedule_today))
                    }

                    date.plusDays(1) -> {
                        add(UiText.Resource(R.string.schedule_tomorrow))
                    }

                    else -> {
                        add(UiText.Simple(summary.date.format(dayMonthYearFormatter)))
                    }
                }

                add(UiText.Simple(" "))

                if (summary.events.isEmpty()) {
                    add(UiText.Resource(R.string.schedule_no_events))
                } else {
                    add(
                        UiText.Plural(
                            R.plurals.schedule_events,
                            summary.events.size,
                            listOf(summary.events.size)
                        )
                    )
                }
            }
        )
    }
}