package com.egormelnikoff.schedulerutmiit.search.ui.search.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.search.R
import com.egormelnikoff.schedulerutmiit.search.domain.model.RefreshArgs
import com.egormelnikoff.schedulerutmiit.search.ui.common.widget.PersonItemWidget
import com.egormelnikoff.schedulerutmiit.search.ui.search.SearchAction
import com.egormelnikoff.schedulerutmiit.search.ui.search.SearchUiState
import com.egormelnikoff.schedulerutmiit.search.utils.SearchType

@Composable
internal fun SearchContentWidget(
    state: SearchUiState,
    paddingValues: PaddingValues,
    onAction: (SearchAction) -> Unit
) {
    ScaffoldLazyColumn(
        paddingValues = paddingValues,
        itemSpacing = AppTheme.paddings.padding8,
    ) {
        if (state.groups.isNotEmpty() && (state.searchType == SearchType.ALL || state.searchType == SearchType.GROUPS)) {
            item {
                Text(
                    modifier = Modifier.padding(horizontal = AppTheme.paddings.padding8),
                    text = stringResource(R.string.search_groups),
                    style = AppTheme.typography.titleSmall,
                    color = AppTheme.colors.onPrimaryContainer
                )
            }
            items(
                items = state.groups,
                key = { it.apiId }
            ) { item ->
                AppIsland(
                    backgroundColor = AppTheme.colors.surface,
                    shape = AppTheme.shapes.large
                ) {
                    AppCell(
                        center = {
                            TextBlock(
                                text = item.name
                            )
                        },
                        onClick = {
                            onAction(
                                SearchAction.OnNavigateSchedule(
                                    RefreshArgs(
                                        item.name,
                                        item.apiId,
                                        item.type
                                    )
                                )
                            )
                        }
                    )
                }
            }
            item {
                SpacerHeight(AppTheme.paddings.padding2)
            }
        }
        if (state.people.isNotEmpty() && (state.searchType == SearchType.ALL || state.searchType == SearchType.PEOPLE)) {
            item {
                Text(
                    modifier = Modifier.padding(horizontal = AppTheme.paddings.padding8),
                    text = stringResource(R.string.search_people),
                    style = AppTheme.typography.titleSmall,
                    color = AppTheme.colors.onPrimaryContainer
                )
            }
            items(
                items = state.people,
                key = { it.apiId }
            ) { item ->
                PersonItemWidget(
                    item = item,
                    onCLick = {
                        onAction(
                            SearchAction.OnNavigateSchedule(
                                RefreshArgs(
                                    item.name,
                                    item.apiId,
                                    item.type
                                )
                            )
                        )
                    },
                    onBadgeClick = {
                        onAction(SearchAction.OnPersonInfoClicked(item.apiId))
                    }
                )
            }
        }
    }
}