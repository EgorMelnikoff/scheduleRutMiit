package com.egormelnikoff.schedulerutmiit.search.ui.search

import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.search.domain.model.Group
import com.egormelnikoff.schedulerutmiit.search.domain.model.PeopleItem
import com.egormelnikoff.schedulerutmiit.search.ui.common.model.SearchItemVo
import javax.inject.Inject

internal class SearchScreenConverter @Inject constructor() {

    fun toUiState(state: SearchState): SearchUiState {
        return SearchUiState(
            query = state.query,
            searchType = state.searchType,
            history = state.history,
            groups = state.groups.map { it.toVo() },
            people = state.people.map { it.toVo() },
            mode = state.mode.toVo()
        )
    }

    private fun SearchState.Mode.toVo(): SearchUiState.Mode {
        return when (this) {
            SearchState.Mode.Content -> SearchUiState.Mode.Content
            SearchState.Mode.EmptyQuery -> SearchUiState.Mode.EmptyQuery
            SearchState.Mode.Loading -> SearchUiState.Mode.Loading
        }
    }

    private fun Group.toVo(): SearchItemVo {
        return SearchItemVo(
            apiId = id,
            name = name,
            type = ScheduleType.GROUP
        )
    }

    private fun PeopleItem.toVo(): SearchItemVo {
        return SearchItemVo(
            apiId = id,
            name = name,
            type = ScheduleType.PERSON,
            picUrl = picUrl,
            position = position
        )
    }
}
