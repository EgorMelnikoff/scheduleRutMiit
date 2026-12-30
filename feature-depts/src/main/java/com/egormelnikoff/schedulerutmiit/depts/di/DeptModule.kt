package com.egormelnikoff.schedulerutmiit.depts.di

import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints
import com.egormelnikoff.schedulerutmiit.depts.data.remote.DeptApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object DeptModule {
    @Provides
    @Singleton
    fun provideDeptApi(retrofitBuilder: Retrofit.Builder): DeptApi =
        retrofitBuilder
            .baseUrl(Endpoints.BASE_RUT_MIIT_URL)
            .build()
            .create(DeptApi::class.java)
}
