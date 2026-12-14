package com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export

import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.model.EventExtraDataImport
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.model.EventImport
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.model.ScheduleImport
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.model.TimetableImport
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class ImportSchedulePayload(
    @SerialName("namedSchedules")
    val schedules: List<ScheduleImport>,
    @SerialName("schedules")
    val timetables: List<TimetableImport>,
    val events: List<EventImport>,
    val eventsExtraData: List<EventExtraDataImport>
)