package com.egormelnikoff.schedulerutmiit.feature_schedule.data.remote

import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints
import com.egormelnikoff.schedulerutmiit.feature_schedule.data.remote.model.ScheduleEventDto
import retrofit2.http.GET
import retrofit2.http.Path

internal interface ScheduleApi {
    @GET(Endpoints.SCHEDULE_GROUP_V2)
    suspend fun getGroupSchedule(
        @Path("groupId") groupId: Int
    ): List<ScheduleEventDto>


    @GET(Endpoints.SCHEDULE_PERSON_V2)
    suspend fun getPersonSchedule(
        @Path("personId") personId: Int
    ): List<ScheduleEventDto>
}