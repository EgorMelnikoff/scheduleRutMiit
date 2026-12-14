package com.egormelnikoff.schedulerutmiit.feature_schedule.data.repos

import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.NamedScheduleLocal
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.ScheduleLocal
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.remote.ScheduleRemote
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.NamedSchedule
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.model.NamedScheduleWithSchedules
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.NamedScheduleRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.ScheduleSource
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class NamedScheduleReposImpl @Inject constructor(
    private val namedScheduleLocal: NamedScheduleLocal,
    private val scheduleLocal: ScheduleLocal,
    private val scheduleRemote: ScheduleRemote
) : NamedScheduleRepos {
    private val source = MutableStateFlow<ScheduleSource>(ScheduleSource.Default)

    @OptIn(ExperimentalCoroutinesApi::class)
    override val currentNamedSchedule: Flow<NamedScheduleWithSchedules?> =
        source.flatMapLatest { source ->
            when (source) {
                is ScheduleSource.ById -> namedScheduleLocal.observeById(source.id)

                is ScheduleSource.Default -> namedScheduleLocal.observeDefault()

                is ScheduleSource.Temporary -> flowOf(source.schedule)
            }
        }

    override val isSaved: Boolean
        get() = source.value is ScheduleSource.Temporary


    override suspend fun get(
        namedScheduleId: Long,
        name: String,
        apiId: Int,
        type: ScheduleType,
    ): Pair<Boolean, NamedScheduleWithSchedules> {
        if (namedScheduleId != 0L) {
            return true to namedScheduleLocal.getById(namedScheduleId)
        } else if (apiId != 0) {
            namedScheduleLocal.getByApiId(apiId)?.let {
                return true to it
            }
        }

        return false to scheduleRemote.getSchedule(namedScheduleId, name, apiId, type)
    }

    override suspend fun getAndOpen(
        namedScheduleId: Long,
        name: String,
        apiId: Int,
        type: ScheduleType
    ) {
        if (namedScheduleId != 0L) {
            source.value = ScheduleSource.ById(namedScheduleId)
            return
        }
        val schedule = get(namedScheduleId, name, apiId, type)

        source.value = if (schedule.first) {
            ScheduleSource.ById(schedule.second.namedSchedule.id)
        } else {
            ScheduleSource.Temporary(schedule.second)
        }
    }

    override suspend fun getById(
        namedScheduleId: Long
    ) = namedScheduleLocal.getById(namedScheduleId)

    override suspend fun getDefault() = namedScheduleLocal.getDefault()

    override fun observeDefault() = namedScheduleLocal.observeDefault()

    override suspend fun openTemp(namedScheduleWithSchedules: NamedScheduleWithSchedules) {
        source.value = ScheduleSource.Temporary(namedScheduleWithSchedules)
    }

    override suspend fun openDefault() {
        source.value = ScheduleSource.Default
    }

    override suspend fun saveOpened() {
        currentNamedSchedule.first()?.let {
            val result = save(it)
            source.value = if (result.second) ScheduleSource.Default
            else ScheduleSource.ById(result.first)
        }
    }

    override suspend fun save(namedScheduleWithSchedules: NamedScheduleWithSchedules): Pair<Long, Boolean> {
        val namedScheduleId = namedScheduleLocal.save(
            namedScheduleWithSchedules.namedSchedule
        )
        scheduleLocal.saveAll(
            namedScheduleId, namedScheduleWithSchedules.schedulesWithEvents
        )

        if (namedScheduleLocal.getCount() == 1) {
            namedScheduleLocal.setDefault(namedScheduleId)
            return namedScheduleId to true
        }

        return namedScheduleId to false
    }

    override suspend fun delete(
        namedScheduleId: Long,
    ) {
        namedScheduleLocal.deleteById(namedScheduleId)
    }

    override fun observeAll() = namedScheduleLocal.observeAll()

    override suspend fun getAll(): List<NamedSchedule> {
        return namedScheduleLocal.getAll()
    }

    override suspend fun setDefault(namedScheduleId: Long) {
        namedScheduleLocal.setDefault(namedScheduleId)
    }

    override suspend fun updateName(
        namedScheduleId: Long,
        newName: String
    ) {
        namedScheduleLocal.updateName(
            namedScheduleId = namedScheduleId,
            newName = newName
        )
    }

    override suspend fun updateLastTimeUpdate(namedScheduleId: Long) {
        namedScheduleLocal.updateLastTimeUpdate(namedScheduleId)
    }
}