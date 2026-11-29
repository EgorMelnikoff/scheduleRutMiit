package com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.repos

import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Lecturer
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Semester
import kotlinx.coroutines.flow.Flow

internal interface CurriculumRepos {
    suspend fun fetchEduPlans(): List<Plan>

    suspend fun fetchEduPlanSemesters(planId: Long): List<Semester>

    suspend fun fetchEduPlanLecturers(planId: Long): List<Lecturer>

    suspend fun savePlan(plan: Plan)

    suspend fun deleteSavedPlanById(planId: Long)

    fun observeSavedPlans(): Flow<List<Plan>>
}
