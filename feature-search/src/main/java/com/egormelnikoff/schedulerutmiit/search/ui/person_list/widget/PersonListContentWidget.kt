package com.egormelnikoff.schedulerutmiit.search.ui.person_list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.paging.compose.LazyPagingItems
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.empty.EmptyScreen
import com.egormelnikoff.schedulerutmiit.search.R
import com.egormelnikoff.schedulerutmiit.search.ui.common.model.SearchItemVo
import com.egormelnikoff.schedulerutmiit.search.ui.common.widget.PersonItemWidget
import com.egormelnikoff.schedulerutmiit.search.ui.person_list.PersonListAction

@Composable
internal fun PersonListContentWidget(
    paddingValues: PaddingValues,
    people: LazyPagingItems<SearchItemVo>?,
    onAction: (PersonListAction) -> Unit
) {
    if (!people?.itemSnapshotList.isNullOrEmpty()) {
        ScaffoldLazyColumn(
            paddingValues = paddingValues
        ) {
            items(people.itemSnapshotList) { person ->
                if (person != null) {
                    PersonItemWidget(
                        item = person,
                        onBadgeClick = {
                            onAction(PersonListAction.OnPersonClicked(person.apiId))
                        }
                    )
                }
            }
        }
    } else {
        EmptyScreen(
            paddingValues = paddingValues,
            icon = AppTheme.icons.info,
            subtitle = stringResource(R.string.search_nothing_found)
        )
    }
}