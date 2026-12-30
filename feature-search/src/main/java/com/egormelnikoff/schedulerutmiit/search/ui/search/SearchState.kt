package com.egormelnikoff.schedulerutmiit.search.ui.search

import com.egormelnikoff.schedulerutmiit.search.domain.model.Group
import com.egormelnikoff.schedulerutmiit.search.domain.model.PeopleItem
import com.egormelnikoff.schedulerutmiit.search.domain.model.SearchQuery
import com.egormelnikoff.schedulerutmiit.search.utils.SearchType

internal data class SearchState(
    val query: String = "",
    val searchType: SearchType = SearchType.ALL,
    val history: List<SearchQuery> = listOf(),
    val groups: List<Group> = emptyList(),
    val people: List<PeopleItem> = emptyList(),
    val mode: Mode = Mode.EmptyQuery
) {
    fun toLoading() = copy(
        mode = Mode.Loading
    )

    fun toEmptyQuery() = copy(
        mode = Mode.EmptyQuery
    )

    fun toContent(
        groups: List<Group>,
        people: List<PeopleItem>
    ) = copy(
        mode = Mode.Content,
        groups = groups,
        people = people
    )

    sealed interface Mode {
        data object Loading : Mode
        data object EmptyQuery : Mode
        data object Content : Mode
    }
}
