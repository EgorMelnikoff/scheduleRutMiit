package com.egormelnikoff.schedulerutmiit.depts.data.repos

import com.egormelnikoff.schedulerutmiit.depts.data.local.DeptRamCache
import com.egormelnikoff.schedulerutmiit.depts.data.remote.DeptRemote
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptDetail
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptExpandedItem
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptShort
import com.egormelnikoff.schedulerutmiit.depts.domain.repos.DeptRepos
import javax.inject.Inject

internal class DeptReposImpl @Inject constructor(
    private val deptRemote: DeptRemote,
    private val deptRamCache: DeptRamCache
) : DeptRepos {
    override suspend fun getDeptList(needDataFromApi: Boolean): List<DeptShort> {
        val cachedDeptList = deptRamCache.getDeptList()

        if (cachedDeptList.isNotEmpty() && !needDataFromApi) {
            return cachedDeptList
        }

        return deptRemote.getDeptList().also { groups ->
            deptRamCache.saveDeptList(groups)
        }
    }

    override suspend fun getDeptDetail(deptId: Int): DeptDetail {
        return deptRemote.getDeptDetail(deptId)
    }

    override suspend fun getDeptExpanded(deptId: Int): List<DeptExpandedItem> {
        return deptRemote.getDeptDetailExpanded(deptId)
    }
}