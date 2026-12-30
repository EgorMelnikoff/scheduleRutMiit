package com.egormelnikoff.schedulerutmiit.depts.ui.list

import com.egormelnikoff.schedulerutmiit.core.ui.widget.error.toVo
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptShort
import com.egormelnikoff.schedulerutmiit.depts.ui.list.model.DeptGroupItemVo
import com.egormelnikoff.schedulerutmiit.depts.ui.list.model.DeptGroupVo
import com.egormelnikoff.schedulerutmiit.depts.ui.list.model.DeptParentGroupVo
import javax.inject.Inject

internal class DeptListUiStateConverter @Inject constructor() {
    fun toUiState(state: DeptListState): DeptListUiState {
        return DeptListUiState(
            mode = state.mode.toVo(),
            deptList = state.deptList.toVo(state.expandedRoots)
        )
    }

    private fun List<DeptShort>.toVo(
        expandedRoots: Set<String>
    ): List<DeptGroupVo> {
        val departmentsById = associateBy { it.id }

        return filter { it.groupName != null }
            .groupBy { it.groupName!! }
            .map { (groupName, departments) ->
                DeptGroupVo(
                    name = groupName,
                    isExpanded = groupName in expandedRoots,
                    items = departments
                        .groupBy { it.parentId }
                        .map { (parentId, children) ->
                            DeptParentGroupVo(
                                parent = if (children.first().group == 2 || children.first().group == 4) {
                                    departmentsById[parentId]?.toVo()
                                } else null,
                                items = children.map { it.toVo() }
                            )
                        }
                )
            }
    }

    private fun DeptShort.toVo() = DeptGroupItemVo(
        id = id,
        name = name,
        parentId = parentId,
        abbreviation = abbreviation
    )

    private fun DeptListState.Mode.toVo(): DeptListUiState.Mode {
        return when (this) {
            DeptListState.Mode.Content -> DeptListUiState.Mode.Content
            is DeptListState.Mode.Error -> DeptListUiState.Mode.Error(this.error.toVo())
            DeptListState.Mode.Loading -> DeptListUiState.Mode.Loading
        }
    }
}