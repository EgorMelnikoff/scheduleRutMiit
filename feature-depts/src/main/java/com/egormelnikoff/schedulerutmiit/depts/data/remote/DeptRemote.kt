package com.egormelnikoff.schedulerutmiit.depts.data.remote

import com.egormelnikoff.schedulerutmiit.depts.data.remote.mapper.toDomain
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptDetail
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptExpandedItem
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptShort
import javax.inject.Inject

internal class DeptRemote @Inject constructor(
    private val deptApi: DeptApi
) {
    suspend fun getDeptShort(deptId: Int): DeptShort {
        val short = deptApi.getDept(deptId)

        return short.toDomain()
    }

    suspend fun getDeptList(): List<DeptShort> {
        val deptList = deptApi.getDeptList()

        return deptList.map {
            it.toDomain()
        }
    }

    suspend fun getDeptDetail(deptId: Int): DeptDetail {
        val deptDetail = deptApi.getDeptDetail(deptId)

        return deptDetail.toDomain()
    }

    suspend fun getDeptDetailExpanded(deptId: Int): List<DeptExpandedItem> {
        val deptDetailExpanded = deptApi.getDeptExpandedDetail(deptId)

        return deptDetailExpanded.map {
            it.toDomain()
        }
    }
}