package com.egormelnikoff.schedulerutmiit.depts.ui.list

import com.egormelnikoff.schedulerutmiit.core.ui.screen.error.toVo
import com.egormelnikoff.schedulerutmiit.depts.domain.model.DeptShort
import com.egormelnikoff.schedulerutmiit.depts.ui.list.model.DeptGroupItemVo
import com.egormelnikoff.schedulerutmiit.depts.ui.list.model.DeptGroupVo
import com.egormelnikoff.schedulerutmiit.depts.ui.list.model.DeptParentGroupVo
import javax.inject.Inject

internal class DeptListUiStateConverter @Inject constructor() {
    fun toUiState(state: DeptListState): DeptListUiState {
        val groupNames = state.deptList.mapNotNull { it.groupName }.distinct().sorted()

        return DeptListUiState(
            mode = state.mode.toVo(),
            deptList = state.deptList.toVo(
                expandedRoots = state.expandedRoots,
                selectedGroupName = state.selectedGroupName,
                expandedParents = state.expandedParents
            ),
            isFilterApplied = state.selectedGroupName != null,
            filterSheet = if (state.filterSheetVisible) {
                DeptListUiState.FilterSheet(
                    options = groupNames.map { groupName ->
                        DeptListUiState.FilterOption(
                            groupName = groupName,
                            isSelected = groupName == state.draftSelectedGroupName
                        )
                    }
                )
            } else {
                null
            }
        )
    }

    private fun List<DeptShort>.toVo(
        expandedRoots: Set<String>,
        selectedGroupName: String?,
        expandedParents: Set<Int>
    ): List<DeptGroupVo> {
        val departmentsById = associateBy { it.id }

        val grouped = filter { it.groupName != null }
            .groupBy { it.groupName!! }
            .let { groups ->
                selectedGroupName?.let { name ->
                    mapOf(name to (groups[name] ?: emptyList()))
                } ?: groups
            }

        return grouped.map { (groupName, departments) ->
            DeptGroupVo(
                name = groupName,
                isExpanded = selectedGroupName == null && groupName in expandedRoots,
                items = departments
                    .groupBy { it.parentId }
                    .map { (parentId, children) ->
                        val parent = if (children.first().group == 2) {
                            departmentsById[parentId]?.toVo()
                        } else {
                            null
                        }

                        DeptParentGroupVo(
                            parent = parent,
                            isExpanded = when {
                                selectedGroupName == null -> true
                                parent == null -> true
                                else -> parent.id in expandedParents
                            },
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
