package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case

import com.egormelnikoff.schedulerutmiit.core.settings.api.model.EventExtraPolicy
import com.egormelnikoff.schedulerutmiit.core.settings.api.repos.SettingsRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.EventExtraLocal
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.EventLocal
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.EventExtraData
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.EventRepos
import java.time.LocalDate
import javax.inject.Inject

internal class UpdateEventExtraCore @Inject constructor(
    private val settingsRepos: SettingsRepos,
    val eventRepos: EventRepos
) {
    suspend operator fun invoke(
        date: LocalDate?,
        scheduleId: Long,
        event: Event,
        shouldDelete: (EventExtraData?) -> Boolean,
        onUpdate: suspend (Event, LocalDate?) -> Unit,
        onCreate: suspend (Event, LocalDate?) -> Unit
    ): Map<Long, List<EventExtraData>> {

        val policy = settingsRepos.getEventExtraPolicy()

        val eventExtraData = eventRepos.getExtraByEventId(
            event.id,
            if (policy == EventExtraPolicy.BY_DATES) date else null
        )

        if (shouldDelete(eventExtraData)) {
            eventExtraAction(policy, event, date) { e, dt ->
                eventRepos.deleteExtra(e.id, dt)
            }
            return eventRepos.getExtraByScheduleId(scheduleId).groupBy { it.eventId }
        }

        if (eventExtraData != null) {
            eventExtraAction(policy, event, date, onUpdate)
        } else {
            eventExtraAction(policy, event, date, onCreate)
        }

        return eventRepos.getExtraByScheduleId(scheduleId).groupBy { it.eventId }
    }

    private suspend fun eventExtraAction(
        policy: EventExtraPolicy,
        event: Event,
        date: LocalDate?,
        action: suspend (Event, LocalDate?) -> Unit
    ) {
        when (policy) {
            EventExtraPolicy.DEFAULT -> action(event, null)
            EventExtraPolicy.BY_DATES -> action(event, date)
            EventExtraPolicy.SYNCHRONIZED -> {
                eventRepos.getByNameAndType(
                    event.name,
                    event.typeName,
                    event.scheduleId
                ).forEach { action(it, null) }
            }
        }
    }
}