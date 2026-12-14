package com.egormelnikoff.schedulerutmiit.feature_schedule.data.work.worker

import android.content.Context
import android.util.Log
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.egormelnikoff.schedulerutmiit.core.settings.api.repos.SettingsRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.repos.ScheduleRepos
import com.egormelnikoff.schedulerutmiit.feature_schedule.domain.use_case.RefreshScheduleUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
internal class ScheduleWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val scheduleRepos: ScheduleRepos,
    private val refreshScheduleUseCase: RefreshScheduleUseCase,
    private val settingsRepos: SettingsRepos
) : CoroutineWorker(appContext, workerParams) {
    override suspend fun doWork(): Result {
        val schedules = scheduleRepos.getAll()
        Log.i("ScheduleWorker", "Schedules size: ${schedules.size}")
        if (schedules.isEmpty()) {
            return Result.success()
        }

        val results = mutableListOf<Boolean>()
        for (schedule in schedules) {
            if (results.size == 3) break
            val updateResult = refreshScheduleUseCase.update(
                schedule = schedule,
                onStartUpdate = {
                    Log.i("ScheduleWorker", "Update ${schedule.apiId}")
                },
                deletableOldTimetables = settingsRepos.getTimetablesDeletable()
            )
            results.add(updateResult)
        }

        return when {
            results.all { it } -> Result.success()
            else -> Result.retry()
        }
    }
}