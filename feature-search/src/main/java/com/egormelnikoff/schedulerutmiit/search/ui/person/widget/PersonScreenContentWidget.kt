package com.egormelnikoff.schedulerutmiit.search.ui.person.widget

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.CenterContent
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.screen.image_viewer.widget.AsyncImage
import com.egormelnikoff.schedulerutmiit.search.R
import com.egormelnikoff.schedulerutmiit.search.ui.person.PersonAction
import com.egormelnikoff.schedulerutmiit.search.ui.person.PersonUiState
import com.egormelnikoff.schedulerutmiit.search.ui.person.model.AboutVo
import com.egormelnikoff.schedulerutmiit.search.ui.person.model.PositionListVo
import com.egormelnikoff.schedulerutmiit.search.ui.person.model.PracticeVo
import com.egormelnikoff.schedulerutmiit.search.ui.person.model.ScientificVo

@Composable
internal fun PersonScreenContentWidget(
    paddingValues: PaddingValues,
    state: PersonUiState,
    onAction: (PersonAction) -> Unit,
) {
    ScaffoldLazyColumn(
        paddingValues = paddingValues
    ) {
        state.about?.let { aboutVo ->
            item {
                AboutPersonWidget(
                    aboutVo = aboutVo,
                    onPhotoClick = { photoUrl ->
                        onAction(PersonAction.OnPhotoClicked(photoUrl))
                    }
                )
            }
        }

        state.positionList?.let { positionList ->
            item {
                PositionsWidget(
                    positionList = positionList,
                    onAction = onAction
                )
            }
        }

        state.scientific?.let { scientific ->
            item {
                PersonScienceWidget(
                    scientific = scientific
                )
            }
        }

        state.practice?.let { practice ->
            item {
                PersonPracticeWidget(
                    practice = practice
                )
            }
        }

        if (!state.disciplines.isNullOrEmpty()) {
            item {
                PersonListDataWidget(
                    title = stringResource(R.string.search_disciplines),
                    items = state.disciplines
                )
            }
        }
    }
}


@Composable
internal fun PositionsWidget(
    positionList: PositionListVo,
    onAction: (PersonAction) -> Unit
) {
    AppColumnIslands(
        items = positionList.items.map { position ->
            {
                AppCell(
                    center = {
                        if (position.dept != null) {
                            CenterContent(
                                title = {
                                    TextBlock(
                                        text = position.dept,
                                        maxLines = 2,
                                        typography = AppTheme.typography.bodyMedium,
                                        color = AppTheme.colors.onPrimaryContainer,
                                    )
                                },
                                subtitle = {
                                    TextBlock(
                                        text = position.position,
                                        maxLines = 2,
                                    )
                                },
                            )
                        } else {
                            TextBlock(
                                text = position.position,
                                maxLines = 1,
                            )
                        }
                    }
                )
            }
        }
    )
}

@Composable
internal fun AboutPersonWidget(
    aboutVo: AboutVo,
    onPhotoClick: (String) -> Unit
) {
    AppIsland(
        backgroundColor = AppTheme.colors.surface,
        shape = AppTheme.shapes.large,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    AppTheme.paddings.padding12
                ),
            horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding12)
        ) {
            if (aboutVo.photoSizedUrl != null) {
                val painter = rememberAsyncImagePainter(aboutVo.photoSizedUrl)

                AsyncImage(
                    painter = painter,
                    imageTitle = aboutVo.fio,
                    titleSize = 48.sp,
                    imageSize = 102.dp,
                    shape = AppTheme.shapes.small,
                    modifier = Modifier.clickable {
                        onPhotoClick(aboutVo.photoUrl.orEmpty())
                    }
                )
            }

            Column {
                Text(
                    text = aboutVo.fio,
                    maxLines = 2,
                    style = AppTheme.typography.titleLarge,
                    color = AppTheme.colors.onBackground,
                )

                aboutVo.birthday?.let {
                    SpacerHeight(AppTheme.paddings.padding8)

                    AboutPersonItemWidget(
                        icon = AppTheme.icons.birthday,
                        description = aboutVo.birthday
                    )
                }
            }
        }
    }
}

@Composable
internal fun AboutPersonItemWidget(
    icon: ImageVector,
    description: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = AppTheme.colors.onPrimaryContainer
        )

        Text(
            text = description,
            maxLines = 1,
            style = AppTheme.typography.bodyMedium,
            color = AppTheme.colors.onPrimaryContainer,
        )
    }
}

@Composable
internal fun PersonPracticeWidget(
   practice: PracticeVo
) {
    AppColumnIslands(
        items = listOf(
            {
                AppCell(
                    contentPadding = PaddingValues(
                        horizontal = AppTheme.paddings.padding12,
                        vertical = AppTheme.paddings.padding8
                    ),
                    center = {
                        CenterContent(
                            title = {
                                TextBlock(
                                    text = stringResource(R.string.search_work_experience),
                                    maxLines = 1,
                                    typography = AppTheme.typography.bodyMedium,
                                    color = AppTheme.colors.onPrimaryContainer,
                                )
                            },
                            subtitle = {
                                TextBlock(
                                    text = practice.practice,
                                    maxLines = 1,
                                )
                            },
                        )
                    }
                )
            }, {
                AppCell(
                    contentPadding = PaddingValues(
                        horizontal = AppTheme.paddings.padding12,
                        vertical = AppTheme.paddings.padding8
                    ),
                    center = {
                        CenterContent(
                            title = {
                                TextBlock(
                                    text = stringResource(R.string.search_specialty_experience),
                                    maxLines = 1,
                                    typography = AppTheme.typography.bodyMedium,
                                    color = AppTheme.colors.onPrimaryContainer,
                                )
                            },
                            subtitle = {
                                TextBlock(
                                    text = practice.practicePps,
                                    maxLines = 1,
                                )
                            },
                        )
                    }
                )
            }
        )
    )
}

@Composable
internal fun PersonListDataWidget(
    title: String,
    items: List<String>
) {
    AppIsland(
        title = title,
    ) {
        AppColumnIslands(
            items = items.map { item ->
                {
                    AppCell(
                        center = {
                            TextBlock(
                                text = item,
                                maxLines = 2,
                            )
                        }
                    )
                }
            }
        )
    }
}


@Composable
internal fun PersonScienceWidget(
    scientific: ScientificVo
) {
    AppColumnIslands(
        items = listOf(
            {
                AppCell(
                    contentPadding = PaddingValues(
                        horizontal = AppTheme.paddings.padding12,
                        vertical = AppTheme.paddings.padding8
                    ),
                    center = {
                        CenterContent(
                            title = {
                                TextBlock(
                                    text = stringResource(R.string.search_academic_rank),
                                    maxLines = 1,
                                    typography = AppTheme.typography.bodyMedium,
                                    color = AppTheme.colors.onPrimaryContainer,
                                )
                            },
                            subtitle = {
                                TextBlock(
                                    text = scientific.rank,
                                    maxLines = 1,
                                )
                            },
                        )
                    }
                )
            }, {
                AppCell(
                    contentPadding = PaddingValues(
                        horizontal = AppTheme.paddings.padding12,
                        vertical = AppTheme.paddings.padding8
                    ),
                    center = {
                        CenterContent(
                            title = {
                                TextBlock(
                                    text = stringResource(R.string.search_academic_degree),
                                    maxLines = 1,
                                    typography = AppTheme.typography.bodyMedium,
                                    color = AppTheme.colors.onBackground,
                                )
                            },
                            subtitle = {
                                TextBlock(
                                    text = scientific.degree,
                                    maxLines = 1,
                                )
                            },
                        )
                    }
                )
            }
        )
    )
}