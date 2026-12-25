package com.egormelnikoff.schedulerutmiit.search.ui.search.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.badge.AppBadge
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AsyncImage
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.api.model.ScheduleType
import com.egormelnikoff.schedulerutmiit.search.R
import com.egormelnikoff.schedulerutmiit.search.domain.model.RefreshArgs
import com.egormelnikoff.schedulerutmiit.search.ui.search.SearchAction
import com.egormelnikoff.schedulerutmiit.search.ui.search.SearchState
import com.egormelnikoff.schedulerutmiit.search.utils.SearchType

@Composable
internal fun SearchContentWidget(
    state: SearchState,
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
                key = { it.id }
            ) { group ->
                AppIsland(
                    backgroundColor = AppTheme.colors.surface,
                    shape = AppTheme.shapes.large
                ) {
                    AppCell(
                        contentPadding = PaddingValues(
                            horizontal = AppTheme.paddings.padding8,
                            vertical = AppTheme.paddings.padding12
                        ),
                        center = {
                            TextBlock(
                                text = group.name
                            )
                        },
                        onClick = {
                            onAction(
                                SearchAction.OnNavigateSchedule(
                                    RefreshArgs(
                                        group.name,
                                        group.id,
                                        ScheduleType.GROUP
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
                key = { it.id }
            ) { person ->
                AppIsland(
                    backgroundColor = AppTheme.colors.surface,
                    shape = AppTheme.shapes.large
                ) {
                    AppCell(
                        contentPadding = PaddingValues(
                            AppTheme.paddings.padding12
                        ),
                        start = {
                            AsyncImage(
                                imageUrl = person.picUrl.orEmpty(),
                                imageTitle = person.name,
                                titleSize = 16.sp,
                                imageSize = 32.dp
                            )
                        },
                        end = {
                            AppBadge(
                                title = stringResource(R.string.search_more),
                                onClick = {
                                    onAction(SearchAction.OnPersonInfoClicked(person.id))
                                }
                            )
                        },
                        center = {
                            TextBlock(
                                text = person.name,
                                maxLines = 2,
                            )
                        },
                        bottom = {
                            Text(
                                modifier = Modifier.padding(
                                    top = AppTheme.paddings.padding8
                                ),
                                text = person.position,
                                style = AppTheme.typography.bodyMedium,
                                color = AppTheme.colors.onPrimaryContainer,
                                overflow = TextOverflow.Ellipsis,
                                maxLines = 2
                            )
                        },
                        showChevron = false,
                        onClick = {
                            onAction(
                                SearchAction.OnNavigateSchedule(
                                    RefreshArgs(
                                        person.name,
                                        person.id,
                                        ScheduleType.PERSON
                                    )
                                )
                            )
                        }
                    )
                }
            }
        }
    }
}