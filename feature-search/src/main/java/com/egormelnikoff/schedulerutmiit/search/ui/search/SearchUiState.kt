package com.egormelnikoff.schedulerutmiit.search.ui.search

import androidx.compose.runtime.Immutable
import com.egormelnikoff.schedulerutmiit.search.domain.model.SearchQuery
import com.egormelnikoff.schedulerutmiit.search.ui.common.model.SearchItemVo
import com.egormelnikoff.schedulerutmiit.search.utils.SearchType

@Immutable
internal data class SearchUiState(
    val query: String,
    val searchType: SearchType,
    val history: List<SearchQuery>,
    val groups: List<SearchItemVo>,
    val people: List<SearchItemVo>,
    val mode: Mode
) {
    sealed interface Mode {
        data object Loading : Mode
        data object EmptyQuery : Mode
        data object Content : Mode
    }
}
