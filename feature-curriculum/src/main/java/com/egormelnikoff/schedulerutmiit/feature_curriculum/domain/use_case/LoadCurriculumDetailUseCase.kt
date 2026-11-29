package com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.use_case

import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Lecturer
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Semester
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.repos.CurriculumRepos
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import javax.inject.Inject

internal class LoadCurriculumDetailUseCase @Inject constructor(
    private val curriculumRepos: CurriculumRepos
) {
    suspend operator fun invoke(planId: Long): Pair<List<Semester>, List<Lecturer>> = coroutineScope {
        val semesters = async { curriculumRepos.fetchEduPlanSemesters(planId) }
        val lecturers = async { curriculumRepos.fetchEduPlanLecturers(planId) }

        semesters.await() to lecturers.await()
    }
}
