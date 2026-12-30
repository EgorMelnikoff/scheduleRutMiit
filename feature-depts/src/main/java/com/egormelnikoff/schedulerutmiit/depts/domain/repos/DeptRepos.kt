package com.egormelnikoff.schedulerutmiit.depts.domain.repos

import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptDetail
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptExpandedItem
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptShort

internal interface DeptRepos {
    suspend fun getDeptList(needDataFromApi: Boolean = false): List<DeptShort>
    suspend fun getDeptDetail(deptId: Int): DeptDetail
    suspend fun getDeptExpanded(deptId: Int): List<DeptExpandedItem>
}