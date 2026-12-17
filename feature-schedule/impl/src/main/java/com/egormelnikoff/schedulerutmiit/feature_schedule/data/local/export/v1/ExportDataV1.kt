package com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.v1

import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.ImportSchedulePayload
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.VersionedExportData
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.model.EventExtraDataImport
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.model.ScheduleImport
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.model.TimetableImport
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.v1.data.EventV1
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class ExportDataV1(
    @SerialName("namedSchedules")
    val schedules: List<ScheduleImport>,
    @SerialName("schedules")
    val timetables: List<TimetableImport>,
    val events: List<EventV1>,
    val eventsExtraData: List<EventExtraDataImport>
) : VersionedExportData {
    override val version: Int = 1

    fun toImportPayload() = ImportSchedulePayload(
        schedules, timetables, events.map { it.toEvent() }, eventsExtraData
    )

}