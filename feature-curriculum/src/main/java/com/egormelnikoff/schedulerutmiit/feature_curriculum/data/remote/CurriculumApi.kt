package com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote

import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model.LecturerDto
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model.PlanDto
import com.egormelnikoff.schedulerutmiit.feature_curriculum.data.remote.model.SemesterDto
import retrofit2.http.GET
import retrofit2.http.Path

internal interface CurriculumApi {
    @GET(Endpoints.PLANS_LIST_V2)
    suspend fun getEduPlans(): List<PlanDto>

    @GET(Endpoints.PLAN_SEMESTERS_V2)
    suspend fun getEduPlanSemesters(
        @Path("planId")
        planId: Long
    ): List<SemesterDto>

    @GET(Endpoints.PLAN_LECTURERS_V2)
    suspend fun getEduPlanLecturers(
        @Path("planId")
        planId: Long
    ): List<LecturerDto>
}
