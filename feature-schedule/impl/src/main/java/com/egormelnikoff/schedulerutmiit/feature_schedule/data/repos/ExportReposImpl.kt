package com.egormelnikoff.schedulerutmiit.feature_schedule.data.repos

import androidx.room.withTransaction
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.ScheduleDatabase
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.EventDao
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.EventExtraDao
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.ScheduleDao
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.TimetableDao
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.ImportSchedulePayload
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.export.v2.ExportDataV2
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.mapper.toEntity
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.mapper.toImport
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.ExportRepos
import javax.inject.Inject

internal class ExportReposImpl @Inject constructor(
    private val db: ScheduleDatabase,
    private val scheduleDao: ScheduleDao,
    private val timetableDao: TimetableDao,
    private val eventDao: EventDao,
    private val eventExtraDao: EventExtraDao
) : ExportRepos {
    override suspend fun getExportData(): ExportDataV2 = db.withTransaction {
        return@withTransaction ExportDataV2(
            importSchedulePayload = ImportSchedulePayload(
                schedules = scheduleDao.getAll().map { it.toImport() },
                timetables = timetableDao.getAll().map { it.toImport() },
                events = eventDao.getAll().map { it.toImport() },
                eventsExtraData = eventExtraDao.getAll().map { it.toImport() }
            )
        )
    }

    override suspend fun importData(importSchedulePayload: ImportSchedulePayload) = db.withTransaction {
        eventExtraDao.deleteAll()
        eventDao.deleteAll()
        timetableDao.deleteAll()
        scheduleDao.deleteAll()

        scheduleDao.insertAll(importSchedulePayload.schedules.map { it.toEntity() })
        timetableDao.insertAll(importSchedulePayload.timetables.map { it.toEntity() })
        eventDao.insertAll(importSchedulePayload.events.map { it.toEntity() })
        eventExtraDao.insertAll(importSchedulePayload.eventsExtraData.map { it.toEntity() })
    }
}