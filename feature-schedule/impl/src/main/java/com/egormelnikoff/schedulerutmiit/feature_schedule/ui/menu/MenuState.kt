package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Summary
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.DayPeriod
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.dayPeriod
import java.time.LocalDate
import java.time.LocalDateTime

internal data class MenuState(
    val currentDate: LocalDate? = null,
    val dayPeriod: DayPeriod = DayPeriod.DAY,
    val summary: Summary? = null,
    val usedImage: Boolean = false,
    val updatesAvailable: Boolean = false,
) {
    fun setDate(dateTime: LocalDateTime) = copy(
        currentDate = dateTime.toLocalDate(),
        dayPeriod = dateTime.dayPeriod()
    )
}