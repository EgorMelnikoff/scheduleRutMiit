package com.egormelnikoff.schedulerutmiit.depts.di

import com.egormelnikoff.schedulerutmiit.depts.data.repos.DeptReposImpl
import com.egormelnikoff.schedulerutmiit.depts.domain.repos.DeptRepos
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class DeptBindModule {
    @Binds
    @Singleton
    abstract fun bindDeptRepos(deptReposImpl: DeptReposImpl): DeptRepos
}