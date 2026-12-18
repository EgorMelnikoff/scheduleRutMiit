package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case

import com.egormelnikoff.schedulerutmiit.core.settings.api.repos.SettingsRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.FetchSchedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.mapper.toLong
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Schedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.ScheduleWithTimetables
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.TimetableWithEvents
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.ScheduleRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.TimetableRepos
import java.time.LocalDate
import java.util.concurrent.TimeUnit
import javax.inject.Inject

internal class RefreshScheduleUseCase @Inject constructor(
    private val scheduleRepos: ScheduleRepos,
    private val timetableRepos: TimetableRepos,
    private val settingsRepos: SettingsRepos,
) {
    companion object {
        private val SCHEDULE_UPDATE_THRESHOLD_MS = TimeUnit.MINUTES.toMillis(5)
    }

    suspend operator fun invoke(
        scheduleId: Long? = null,
        updating: Boolean = false
    ) {
        val schedule = scheduleId?.let {
            scheduleRepos.getById(scheduleId).schedule
        }
            ?: scheduleRepos.getDefault()
            ?: scheduleRepos.getAll().firstOrNull()

        if (schedule != null && updating) {
            update(
                schedule = schedule,
                deletableOldTimetables = settingsRepos.getTimetablesDeletable()
            )
        }
    }

    suspend fun update(
        schedule: Schedule,
        deletableOldTimetables: Boolean,
        onStartUpdate: (() -> Unit)? = null
    ): Boolean {
        if (shouldUpdateSchedule(schedule)) {
            onStartUpdate?.invoke()
            return performScheduleUpdate(schedule, deletableOldTimetables)
        }
        return false
    }

    private fun shouldUpdateSchedule(schedule: Schedule): Boolean {
        val timeSinceLastUpdate = System.currentTimeMillis() - schedule.lastTimeUpdate.toLong()
        val isNotCustomSchedule = schedule.type != ScheduleType.MY
        return timeSinceLastUpdate > SCHEDULE_UPDATE_THRESHOLD_MS && isNotCustomSchedule
    }

    private suspend fun performScheduleUpdate(
        schedule: Schedule,
        deletableOldTimetables: Boolean
    ): Boolean {
        val updatedSchedule = scheduleRepos.get(
            scheduleId = schedule.id,
            fetchSchedule = FetchSchedule(
                name = schedule.shortName,
                apiId = schedule.apiId?.toInt() ?: 0,
                type = schedule.type
            )

        ).second

        val oldSchedule = scheduleRepos.getById(schedule.id)

        mergeAndUpdateTimetables(
            oldScheduleWithTimetables = oldSchedule,
            newScheduleWithTimetables = updatedSchedule,
        )

        if (deletableOldTimetables) {
            deleteOldSchedules(
                newScheduleWithTimetables = updatedSchedule,
                oldScheduleWithTimetables = oldSchedule
            )
        }

        scheduleRepos.updateLastTimeUpdate(
            scheduleId = oldSchedule.schedule.id
        )

        return true
    }

    private suspend fun mergeAndUpdateTimetables(
        oldScheduleWithTimetables: ScheduleWithTimetables,
        newScheduleWithTimetables: ScheduleWithTimetables
    ) {
        val oldTimetablesMap = oldScheduleWithTimetables.timetablesWithEvents
            .filter { timetable ->
                val isEmpty = timetable.events.isEmpty()
                if (isEmpty) timetableRepos.deleteById(timetable.timetable.id)
                !isEmpty
            }
            .associateBy { it.timetable.getKey() }


        newScheduleWithTimetables.timetablesWithEvents.forEach { updatedTimetable ->
            val oldTimetable = oldTimetablesMap[updatedTimetable.timetable.getKey()]

            if (oldTimetable != null) {
                val updatedEvents = mutableListOf<Event>()
                val customEvents = oldTimetable.events.filter { it.isCustomEvent }
                val defaultEvents = updatedTimetable.events.map { event ->
                    val oldEvent = oldTimetable.events.find { it.customEquals(event) }
                    event.copy(
                        id = oldEvent?.id ?: 0L,
                        isHidden = oldEvent?.isHidden ?: false
                    )
                }
                updatedEvents.addAll(defaultEvents)
                updatedEvents.addAll(customEvents)

                timetableRepos.updateEvents(
                    timetableId = oldTimetable.timetable.id,
                    timetableWithEvents = TimetableWithEvents(
                        timetable = updatedTimetable.timetable,
                        events = updatedEvents,
                        eventsExtraData = oldTimetable.eventsExtraData
                    )
                )
            } else {
                timetableRepos.save(
                    oldScheduleWithTimetables.schedule.id,
                    updatedTimetable
                )
            }
        }
    }

    private suspend fun deleteOldSchedules(
        newScheduleWithTimetables: ScheduleWithTimetables,
        oldScheduleWithTimetables: ScheduleWithTimetables
    ) {
        oldScheduleWithTimetables.timetablesWithEvents.forEach { oldTimetable ->
            val stillExists = newScheduleWithTimetables.timetablesWithEvents.any {
                it.timetable.getKey() == oldTimetable.timetable.getKey()
            }
            val isOutdated = LocalDate.now() > oldTimetable.timetable.endDate
            if (!stillExists && isOutdated) {
                timetableRepos.deleteById(
                    timetableId = oldTimetable.timetable.id
                )
            }
        }
    }
}