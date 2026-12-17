package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.ScheduleRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.WidgetDataUpdater
import javax.inject.Inject

internal class DeleteScheduleUseCase @Inject constructor(
    private val scheduleRepos: ScheduleRepos,
    private val widgetDataUpdater: WidgetDataUpdater
) {
    suspend operator fun invoke(
        scheduleId: Long,
        isDefault: Boolean
    ) {
        scheduleRepos.delete(scheduleId)
        val savedSchedules = scheduleRepos.getAll()
        if (savedSchedules.isEmpty()) {
            widgetDataUpdater.updateAll()
            return
        }

        if (isDefault) {
            scheduleRepos.setDefault(savedSchedules[0].id)
            widgetDataUpdater.updateAll()
        }
    }
}