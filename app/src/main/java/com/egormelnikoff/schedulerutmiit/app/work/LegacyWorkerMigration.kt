package com.egormelnikoff.schedulerutmiit.app.work

import android.content.Context
import androidx.work.WorkManager
import com.egormelnikoff.schedulerutmiit.core.settings.data.work.LatestReleaseWorkScheduler
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.work.ScheduleWorkScheduler
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import androidx.core.content.edit

@Singleton
class LegacyWorkerMigration @Inject constructor(
    @ApplicationContext context: Context,
    private val workManager: WorkManager
) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun runIfNeeded() {
        if (prefs.getBoolean(KEY_COMPLETED, false)) return
        workManager.cancelUniqueWork(ScheduleWorkScheduler.UPDATING_SCHEDULE_PERIODICALLY)
        workManager.cancelUniqueWork(LatestReleaseWorkScheduler.FETCH_LATEST_RELEASE_PERIODICALLY)
        prefs.edit {
            putBoolean(KEY_COMPLETED, true)
        }
    }

    private companion object {
        const val PREFS_NAME = "worker_migration"
        const val KEY_COMPLETED = "legacy_workers_migrated"
    }
}
