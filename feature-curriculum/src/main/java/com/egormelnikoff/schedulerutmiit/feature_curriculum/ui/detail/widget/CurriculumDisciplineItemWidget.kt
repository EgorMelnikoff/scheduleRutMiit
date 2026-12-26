package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.UriHandler
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.CenterContent
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.resolve
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.curriculum.R
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.CurriculumDetailAction
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.model.DisciplineVo

@Composable
internal fun CurriculumDisciplineItemWidget(
    uriHandler: UriHandler,
    discipline: DisciplineVo,
    modifier: Modifier = Modifier,
    onAction: (CurriculumDetailAction) -> Unit
) {
    AppColumnIslands(
        modifier = modifier,
        items = buildList {
            add {
                AppCell(
                    center = {
                        TextBlock(
                            text = discipline.name,
                            maxLines = 3,
                            typography = AppTheme.typography.titleLarge,
                        )
                    }
                )
            }

            discipline.kafedra?.let { cathedra ->
                add {
                    AppCell(
                        center = {
                            CenterContent(
                                title = {
                                    TextBlock(
                                        text = stringResource(R.string.curriculum_detail_cathedra),
                                        typography = AppTheme.typography.bodyMedium,
                                        color = AppTheme.colors.onPrimaryContainer,
                                    )
                                },
                                subtitle = {
                                    TextBlock(
                                        text = cathedra.text,
                                    )
                                }
                            )
                        },
                        end = {
                            Icon(
                                icon = AppTheme.icons.openInNew,
                                iconColor = AppTheme.colors.onPrimaryContainer
                            )
                        },
                        onClick = {
                            uriHandler.openUri(cathedra.url)
                        },
                        showChevron = false
                    )
                }
            }

            if (discipline.lecturersCount > 0) {
                add {
                    AppCell(
                        center = {
                            TextBlock(
                                text = pluralStringResource(
                                    R.plurals.curriculum_detail_lecturers_count,
                                    discipline.lecturersCount,
                                    discipline.lecturersCount
                                ),
                            )
                        },
                        onClick = {
                            onAction(
                                CurriculumDetailAction.OnDisciplineLecturersClick(discipline.name)
                            )
                        }
                    )
                }
            }

            discipline.itemGroups.forEach { itemGroup ->
                    add {
                        AppCell(
                            center = {
                                CenterContent(
                                    title = {
                                        TextBlock(
                                            text = itemGroup.name,
                                            typography = AppTheme.typography.bodyMedium,
                                            color = AppTheme.colors.onPrimaryContainer,
                                        )
                                    },
                                    subtitle = {
                                        TextBlock(
                                            text = itemGroup.displayText.resolve(),
                                            maxLines = 2
                                        )
                                    }
                                )
                            }
                        )
                    }

            }
        }
    )
}