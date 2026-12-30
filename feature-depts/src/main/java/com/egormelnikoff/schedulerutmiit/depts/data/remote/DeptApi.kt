package com.egormelnikoff.schedulerutmiit.depts.data.remote

import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints
import com.egormelnikoff.schedulerutmiit.depts.data.remote.model.DeptDetailDto
import com.egormelnikoff.schedulerutmiit.depts.data.remote.model.DeptExpandedItemDto
import com.egormelnikoff.schedulerutmiit.depts.data.remote.model.DeptShortDto
import retrofit2.http.GET
import retrofit2.http.Path

internal interface DeptApi {
    @GET(Endpoints.DEPT_LIST_V2)
    suspend fun getDeptList(): List<DeptShortDto>

    @GET(Endpoints.DEPT_V2)
    suspend fun getDept(
        @Path("deptId")
        deptId: Int
    ): DeptShortDto

    @GET(Endpoints.DEPT_DETAIL_V2)
    suspend fun getDeptDetail(
        @Path("deptId")
        deptId: Int
    ): DeptDetailDto

    @GET(Endpoints.DEPT_EXPANDED_DETAIL_V2)
    suspend fun getDeptExpandedDetail(
        @Path("deptId")
        deptId: Int
    ): List<DeptExpandedItemDto>

}