package com.egormelnikoff.schedulerutmiit.search.ui.person_list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.screen.empty.EmptyScreen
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
    if (people != null && people.itemCount > 0) {
        ScaffoldLazyColumn(
            paddingValues = paddingValues
        ) {
            items(count = people.itemCount) { index ->
                val person = people[index]

                if (person != null) {
                    PersonItemWidget(
                        item = person,
                        onCLick = {
                            onAction(PersonListAction.OnPersonClicked(person.apiId))
                        }
                    )
                }
            }

            if (people.loadState.append is LoadState.Loading) {
                personListLoadingItem()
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