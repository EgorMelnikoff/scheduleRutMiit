package com.egormelnikoff.schedulerutmiit.search.ui.person_list

import androidx.paging.PagingData
import com.egormelnikoff.schedulerutmiit.search.domain.model.PeopleItem
import kotlinx.coroutines.flow.Flow

internal data class PersonListState(
    val deptId: Int = 0,
    val deptName: String? = null,
    val query: String = "",
    val people: Flow<PagingData<PeopleItem>>? = null,
) {
    fun initState(
        deptId: Int,
        deptName: String?
    ) = copy(
        deptId = deptId,
        deptName = deptName
    )

    fun toContent(
        deptId: Int,
        people: Flow<PagingData<PeopleItem>>
    ) = copy(
        deptId = deptId,
        people = people,
    )
}
