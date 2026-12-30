package com.egormelnikoff.schedulerutmiit.depts.ui.detail.widget

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.CenterContent
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.DeptDetailAction

@Composable
internal fun DeptDetailPlaceWidget(
    places: List<String>,
    onAction: (DeptDetailAction) -> Unit
) {
    AppIsland(
        backgroundColor = AppTheme.colors.surface,
        shape = AppTheme.shapes.large,
        content = {
            Column {
                places.forEach { place ->
                    AppCell(
                        start = {
                            Icon(
                                icon = AppTheme.icons.room,
                                iconColor = AppTheme.colors.onPrimaryContainer
                            )
                        },
                        center = {
                            CenterContent(
                                title = {
                                    TextBlock(
                                        text = "Адрес",
                                        typography = AppTheme.typography.bodyMedium,
                                        color = AppTheme.colors.onPrimaryContainer,
                                    )

                                },
                                subtitle = {
                                    TextBlock(
                                        text = place,
                                        typography = AppTheme.typography.titleMedium,
                                        maxLines = Int.MAX_VALUE
                                    )
                                }
                            )
                        },
                        onClick = {
                            onAction(DeptDetailAction.OnAddressClicked(place))
                        }
                    )
                }
            }
        }
    )
}