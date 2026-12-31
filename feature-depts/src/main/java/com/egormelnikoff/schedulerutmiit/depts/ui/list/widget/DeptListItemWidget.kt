package com.egormelnikoff.schedulerutmiit.depts.ui.list.widget

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.depts.ui.list.DeptListAction
import com.egormelnikoff.schedulerutmiit.depts.ui.list.model.DeptGroupVo

@Composable
internal fun DeptListItemWidget(
    deptGroup: DeptGroupVo,
    onAction: (DeptListAction) -> Unit
) {
    val rotationAngle by animateFloatAsState(
        targetValue = if (deptGroup.isExpanded) 180f else 0f,
    )

    AppIsland(
        backgroundColor = AppTheme.colors.surface
    ) {
        Column(
            modifier = Modifier.animateContentSize(),
        ) {
            AppCell(
                showChevron = false,
                onClick = {
                    onAction(DeptListAction.OnExpandClicked(deptGroup.name))
                },
                end = {
                    Icon(
                        modifier = Modifier.graphicsLayer(
                            rotationZ = rotationAngle
                        ),
                        icon = AppTheme.icons.down,
                        iconSize = 20.dp,
                        iconColor = AppTheme.colors.onSecondaryContainer
                    )
                },
                center = {
                    TextBlock(
                        text = deptGroup.name,
                        maxLines = 2,
                        typography = AppTheme.typography.titleMedium,
                        color = AppTheme.colors.onBackground,
                    )
                }
            )

            if (deptGroup.isExpanded) {
                deptGroup.items.forEach { (parent, _, items) ->
                    if (parent != null) {
                        AppCell(
                            center = {
                                TextBlock(
                                    text = parent.name,
                                    maxLines = 4,
                                    typography = AppTheme.typography.titleMedium
                                )
                            },
                            onClick = {
                                onAction(DeptListAction.OnDeptClicked(parent.id))
                            }
                        )
                    }

                    items.forEach { dept ->
                        AppCell(
                            contentPadding = PaddingValues(
                                start = if (parent != null) {
                                    AppTheme.paddings.padding24
                                } else {
                                    AppTheme.paddings.padding12
                                },
                                end = AppTheme.paddings.padding12,
                                top = AppTheme.paddings.padding10,
                                bottom = AppTheme.paddings.padding10
                            ),
                            center = {
                                TextBlock(
                                    text = dept.name,
                                    maxLines = 3,
                                    typography = AppTheme.typography.bodyLarge
                                )
                            },
                            onClick = {
                                onAction(DeptListAction.OnDeptClicked(dept.id))
                            }
                        )
                    }
                }
            }
        }
    }
}