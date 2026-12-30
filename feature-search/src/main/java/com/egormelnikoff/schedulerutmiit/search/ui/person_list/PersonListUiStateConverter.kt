package com.egormelnikoff.schedulerutmiit.search.ui.person_list

import androidx.paging.PagingData
import androidx.paging.map
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.search.domain.model.PeopleItem
import com.egormelnikoff.schedulerutmiit.search.ui.common.model.SearchItemVo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

internal class PersonListUiStateConverter @Inject constructor() {

    private var cachedSource: Flow<PagingData<PeopleItem>>? = null
    private var cachedMapped: Flow<PagingData<SearchItemVo>>? = null

    fun toUiState(state: PersonListState): PersonListUiState {
        return PersonListUiState(
            deptId = state.deptId,
            deptName = state.deptName,
            query = state.query,
            profOnly = state.profOnly,
            isFilterSheetVisible = state.isFilterSheetVisible,
            people = state.people?.mapToVo(),
        )
    }

    private fun Flow<PagingData<PeopleItem>>.mapToVo(): Flow<PagingData<SearchItemVo>> {
        if (cachedSource === this) {
            return requireNotNull(cachedMapped)
        }

        val mapped = map { pagingData ->
            pagingData.map { it.toVo() }
        }

        cachedSource = this
        cachedMapped = mapped

        return mapped
    }

    private fun PeopleItem.toVo(): SearchItemVo {
        return SearchItemVo(
            apiId = id,
            name = name,
            picUrl = picUrl,
            position = position,
            type = ScheduleType.PERSON
        )
    }
}
