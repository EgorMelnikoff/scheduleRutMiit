package com.egormelnikoff.schedulerutmiit.depts.ui.detail.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.CenterContent
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Custom
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.copy.CopyIconButton

@Composable
internal fun DeptContactCell(
    description: String,
    title: String,
    onCopy: () -> Unit
) {
    AppCell(
        contentPadding = PaddingValues(
            top = AppTheme.paddings.padding8,
            bottom = AppTheme.paddings.padding8,
            start = AppTheme.paddings.padding12,
            end = AppTheme.paddings.padding4
        ),
        center = {
            CenterContent(
                title = {
                    TextBlock(
                        text = description,
                        typography = AppTheme.typography.bodyMedium,
                        color = AppTheme.colors.onPrimaryContainer,
                    )

                },
                subtitle = {
                    TextBlock(
                        text = title,
                    )
                }
            )
        },
        end = {
            Custom {
                CopyIconButton(
                    onCopy = onCopy
                )
            }
        }
    )
}