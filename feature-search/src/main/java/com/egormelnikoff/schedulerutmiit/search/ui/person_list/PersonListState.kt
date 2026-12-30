package com.egormelnikoff.schedulerutmiit.search.ui.person_list

import androidx.paging.PagingData
import com.egormelnikoff.schedulerutmiit.search.domain.model.PeopleItem
import kotlinx.coroutines.flow.Flow

internal data class PersonListState(
    val deptId: Int = 0,
    val deptName: String? = null,
    val query: String = "",
    val profOnly: Boolean = false,
    val isFilterSheetVisible: Boolean = false,
    val people: Flow<PagingData<PeopleItem>>? = null,
) {
    fun initState(
        deptId: Int,
        deptName: String?
    ) = copy(
        deptId = deptId,
        deptName = deptName
    )

    fun setFilterSheet(show: Boolean) = copy(
        isFilterSheetVisible = show
    )

    fun setFilter(
        profOnly: Boolean
    ) = copy(
        profOnly = profOnly
    )

    fun toContent(
        deptId: Int,
        people: Flow<PagingData<PeopleItem>>
    ) = copy(
        deptId = deptId,
        people = people,
    )
}
