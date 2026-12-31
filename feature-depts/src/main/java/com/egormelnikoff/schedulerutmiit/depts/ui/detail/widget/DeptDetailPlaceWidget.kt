package com.egormelnikoff.schedulerutmiit.depts.ui.detail.widget

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppHeader
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.depts.R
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
                AppHeader(
                    modifier = Modifier.padding(
                        top = AppTheme.paddings.padding16,
                        start = AppTheme.paddings.padding12,
                        end = AppTheme.paddings.padding8,
                        bottom = AppTheme.paddings.padding4
                    ),
                    title = stringResource(R.string.depts_address)
                )

                places.forEachIndexed { index, place ->
                    AppCell(
                        contentPadding = PaddingValues(
                            top = AppTheme.paddings.padding8,
                            start = AppTheme.paddings.padding12,
                            end = AppTheme.paddings.padding12,
                            bottom = if (index != places.lastIndex) {
                                AppTheme.paddings.padding8
                            } else {
                                AppTheme.paddings.padding16
                            }
                        ),
                        start = {
                            Icon(
                                icon = AppTheme.icons.room,
                                iconSize = 20.dp,
                                iconColor = AppTheme.colors.onPrimaryContainer
                            )
                        },
                        center = {
                            TextBlock(
                                text = place,
                                typography = AppTheme.typography.titleMedium,
                                maxLines = Int.MAX_VALUE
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