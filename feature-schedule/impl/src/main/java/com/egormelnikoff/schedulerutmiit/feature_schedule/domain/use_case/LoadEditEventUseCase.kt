package com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case

import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.EventRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.TimetableRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.AddEventState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.add_event.EditForm
import javax.inject.Inject

internal class LoadEditEventUseCase @Inject constructor(
    private val timetableRepos: TimetableRepos,
    private val eventRepos: EventRepos,
) {
    suspend operator fun invoke(eventId: Long?, timetableId: Long) = AddEventState.Loaded(
        timetable = timetableRepos.getById(timetableId),
        editForm = EditForm(
            eventId?.let {
                eventRepos.getById(it)
            }
        )
    )
}