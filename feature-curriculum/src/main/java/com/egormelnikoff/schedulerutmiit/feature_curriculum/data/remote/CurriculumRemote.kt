package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote

import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.mapper.toDomain
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Lecturer
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Semester
import javax.inject.Inject

internal class CurriculumRemote @Inject constructor(
    private val curriculumApi: CurriculumApi,
) {
    suspend fun fetchEduPlans(): List<Plan> =
        curriculumApi.getEduPlans().map { it.toDomain() }

    suspend fun fetchEduPlanSemesters(planId: Long): List<Semester> =
        curriculumApi.getEduPlanSemesters(planId).map { it.toDomain() }

    suspend fun fetchEduPlanLecturers(planId: Long): List<Lecturer> =
        curriculumApi.getEduPlanLecturers(planId).map { it.toDomain() }
}