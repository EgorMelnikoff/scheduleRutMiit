package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.repos

import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.EduPlansRamCache
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.local.SavedPlanDataSource
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.CurriculumRemote
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Lecturer
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Semester
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.repos.CurriculumRepos
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

internal class CurriculumReposImpl @Inject constructor(
    private val curriculumRemote: CurriculumRemote,
    private val eduPlansRamCache: EduPlansRamCache,
    private val savedPlanDataSource: SavedPlanDataSource
) : CurriculumRepos {
    override suspend fun fetchEduPlans(): List<Plan> =
        eduPlansRamCache.get() ?: curriculumRemote.fetchEduPlans().also {
            eduPlansRamCache.set(it)
        }

    override suspend fun fetchEduPlanSemesters(planId: Long): List<Semester> =
        curriculumRemote.fetchEduPlanSemesters(planId)

    override suspend fun fetchEduPlanLecturers(planId: Long): List<Lecturer> =
        curriculumRemote.fetchEduPlanLecturers(planId)

    override suspend fun savePlan(plan: Plan) {
        savedPlanDataSource.insert(plan)
    }

    override suspend fun deleteSavedPlanById(planId: Long) {
        savedPlanDataSource.deleteById(planId)
    }

    override fun observeSavedPlans(): Flow<List<Plan>> = savedPlanDataSource.observeAll()
}
