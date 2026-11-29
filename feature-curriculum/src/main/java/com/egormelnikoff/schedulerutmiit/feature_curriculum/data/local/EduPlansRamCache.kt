package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local

import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class EduPlansRamCache @Inject constructor() {
    private val mutex = Mutex()
    private var plans: List<Plan>? = null

    suspend fun get(): List<Plan>? = mutex.withLock { plans }

    suspend fun set(plans: List<Plan>) = mutex.withLock {
        this.plans = plans
    }
}
