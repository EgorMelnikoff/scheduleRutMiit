package com.egormelnikoff.schedulerutmiit.core.common.di

import com.egormelnikoff.schedulerutmiit.core.common.data.AppReposImpl
import com.egormelnikoff.schedulerutmiit.core.common.domain.AppRepos
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class CommonBindModule {
    @Binds
    @Singleton
    abstract fun bindAppRepos(appReposImpl: AppReposImpl): AppRepos
}