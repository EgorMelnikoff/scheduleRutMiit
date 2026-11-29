package com.egormelnikoff.schedulerutmiit.feature_curriculum.di

import android.content.Context
import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.CurriculumDatabase
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.SavedPlanDao
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.converters.CurriculumConverters
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.CurriculumApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object CurriculumModule {
    @Provides
    @Singleton
    fun provideCurriculumApi(retrofitBuilder: Retrofit.Builder): CurriculumApi =
        retrofitBuilder
            .baseUrl(Endpoints.BASE_RUT_MIIT_URL)
            .build()
            .create(CurriculumApi::class.java)

    @Provides
    @Singleton
    fun provideSavedPlanDao(database: CurriculumDatabase): SavedPlanDao = database.savedPlanDao()

    @Provides
    @Singleton
    fun provideCurriculumDatabase(
        @ApplicationContext context: Context,
        converters: CurriculumConverters
    ): CurriculumDatabase =
        CurriculumDatabase.getDatabase(context, converters)

    @Provides
    @Singleton
    fun provideConverters(json: Json): CurriculumConverters = CurriculumConverters(json)
}
