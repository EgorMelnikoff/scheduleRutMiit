package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.Event
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.EventExtraData
import java.time.LocalDate
import javax.inject.Inject

internal class UpdateEventTagUseCase @Inject constructor(
    private val core: UpdateEventExtraCore
) {
    suspend operator fun invoke(
        date: LocalDate?,
        scheduleId: Long,
        event: Event,
        tag: Int
    ): Map<Long, List<EventExtraData>> {
        return core(
            date = date,
            timetableId = scheduleId,
            event = event,

            shouldDelete = { data ->
                tag == 0 && data?.comment == ""
            },

            onUpdate = { e, d ->
                core.eventRepos.updateTag(e, d, tag)
            },

            onCreate = { e, d ->
                core.eventRepos.saveExtra(
                    EventExtraData(
                        scheduleId = e.timetableId,
                        eventId = e.id,
                        eventName = e.name,
                        date = d ?: e.startDatetime.toLocalDate(),
                        tag = tag
                    )
                )
            }
        )
    }
}