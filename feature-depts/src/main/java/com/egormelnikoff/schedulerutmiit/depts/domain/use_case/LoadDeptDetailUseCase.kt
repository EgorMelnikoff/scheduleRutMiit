package com.egormelnikoff.schedulerutmiit.depts.domain.use_case

import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptDetail
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptExpandedItem
import com.egormelnikoff.schedulerutmiit.depts.domain.repos.DeptRepos
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import javax.inject.Inject

internal class LoadDeptDetailUseCase @Inject constructor(
    private val deptRepos: DeptRepos
) {
    suspend operator fun invoke(deptId: Int): Pair<DeptDetail, List<DeptExpandedItem>> =
        coroutineScope {
            val detail = async { deptRepos.getDeptDetail(deptId) }
            val expandedItems = async { deptRepos.getDeptExpanded(deptId) }

            Pair(
                detail.await(),
                expandedItems.await()
            )
        }
}
