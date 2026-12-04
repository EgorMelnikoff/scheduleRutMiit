package com.egormelnikoff.schedulerutmiit.search.ui.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldPaddingSide
import com.egormelnikoff.schedulerutmiit.search.domain.model.SearchQuery
import com.egormelnikoff.schedulerutmiit.search.ui.SearchAction

@Composable
internal fun SearchHistoryWidget(
    paddingValues: PaddingValues,
    history: List<SearchQuery>,
    onAction: (SearchAction) -> Unit
) {
    ScaffoldLazyColumn(
        paddingValues = paddingValues,
        enabledSides = ScaffoldPaddingSide.Vertical
    ) {
        items(history) { searchQuery ->
            SearchHistoryItemWidget(
                searchQuery = searchQuery,
                onAction = onAction
            )
        }
    }
}