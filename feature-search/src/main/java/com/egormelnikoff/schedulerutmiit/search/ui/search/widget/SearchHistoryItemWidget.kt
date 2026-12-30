package com.egormelnikoff.schedulerutmiit.search.ui.search.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.IconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.search.domain.model.RefreshArgs
import com.egormelnikoff.schedulerutmiit.search.domain.model.SearchQuery
import com.egormelnikoff.schedulerutmiit.search.ui.search.SearchAction

@Composable
internal fun SearchHistoryItemWidget(
    searchQuery: SearchQuery,
    onAction: (SearchAction) -> Unit
) {
    AppIsland {
        AppCell(
            contentPadding = PaddingValues(
                start = AppTheme.paddings.padding8,
                end = AppTheme.paddings.padding2,
                top = AppTheme.paddings.padding4,
                bottom = AppTheme.paddings.padding4
            ),
            start = {
                Icon(
                    icon = AppTheme.icons.history,
                    iconSize = 16.dp,
                    iconColor = AppTheme.colors.onPrimaryContainer
                )
            },
            center = {
                TextBlock(
                    text = searchQuery.name,
                    typography = AppTheme.typography.titleMedium,
                    maxLines = 2,
                )
            },
            end = {
                IconButton(
                    icon = AppTheme.icons.clear,
                    iconSize = 20.dp,
                    iconButtonColors = IconButtonDefaults.iconButtonColors().copy(
                        contentColor = AppTheme.colors.onBackground
                    )
                ) {
                    onAction(
                        SearchAction.OnDeleteQuery(
                            queryId = searchQuery.id
                        )
                    )
                }
            },

            showChevron = false,
            onClick = {
                onAction(
                    SearchAction.OnNavigateSchedule(
                        RefreshArgs(
                            searchQuery.name,
                            searchQuery.apiId,
                            searchQuery.scheduleType
                        )
                    )
                )
            }
        )
    }
}