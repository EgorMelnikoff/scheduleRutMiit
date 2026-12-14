package com.egormelnikoff.schedulerutmiit.feature_schedule.di

import android.content.Context
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.ScheduleDatabase
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.converters.ScheduleConverters
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.EventDao
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.EventExtraDao
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.ScheduleDao
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.local.dao.TimetableDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
internal object ScheduleDbModule {
    @Provides
    @Singleton
    fun provideScheduleDatabase(
        @ApplicationContext context: Context,
        scheduleConverters: ScheduleConverters
    ): ScheduleDatabase =
        ScheduleDatabase.getDatabase(context, scheduleConverters)

    @Provides
    @Singleton
    fun provideScheduleDao(database: ScheduleDatabase): ScheduleDao =
        database.scheduleDao()

    @Provides
    @Singleton
    fun provideTimetableDao(database: ScheduleDatabase): TimetableDao = database.timetableDao()

    @Provides
    @Singleton
    fun provideEventDao(database: ScheduleDatabase): EventDao = database.eventDao()

    @Provides
    @Singleton
    fun provideEventExtraDao(database: ScheduleDatabase): EventExtraDao = database.eventExtraDao()

    @Provides
    @Singleton
    fun provideConverters(json: Json): ScheduleConverters = ScheduleConverters(json)
}