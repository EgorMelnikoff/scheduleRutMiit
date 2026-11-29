package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local

import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.mapper.toDomain
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.mapper.toEntity
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan
import kotlinx.coroutines.flow.map
import javax.inject.Inject

internal class SavedPlanDataSource @Inject constructor(
    private val savedPlanDao: SavedPlanDao
) {
    suspend fun insert(plan: Plan) = savedPlanDao.insert(plan.toEntity())

    suspend fun deleteById(planId: Long) = savedPlanDao.deleteById(planId)

    fun observeAll() =
        savedPlanDao.observeAll().map { entities ->
            entities.map { it.toDomain() }
        }
}
