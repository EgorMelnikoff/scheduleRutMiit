package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.widget

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.settings.api.model.EventsCountView
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppBottomSheet
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppBottomSheetButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.SheetHeaderWidget
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.CenterContent
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.schedule_list.ScheduleListAction

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ScheduleListMoreSheetWidget(
    onExportClick: () -> Unit,
    onAction: (ScheduleListAction) -> Unit
) {
    AppBottomSheet(
        showHandle = false,
        contentPadding = PaddingValues(
            bottom = AppTheme.paddings.padding12,
        ),
        onDismiss = {
            onAction(ScheduleListAction.OnMoreSheetDismiss)
        }
    ) {
        Box(
            modifier = Modifier.padding(
                horizontal = AppTheme.paddings.padding12
            )
        ) {
            SheetHeaderWidget(
                title = null,
                onDismiss = {
                    onAction(ScheduleListAction.OnMoreSheetDismiss)
                }
            )
        }
        AppCell(
            modifier = Modifier.fillMaxWidth(),
            start = {
                Icon(
                    icon = AppTheme.icons.resourceImport,
                    iconColor = AppTheme.colors.onPrimaryContainer,
                )
            },
            center = {
                CenterContent(
                    title = {
                        TextBlock(
                            text =  stringResource(R.string.schedule_import),
                        )
                    },
                    subtitle = {
                        TextBlock(
                            text = "Восстановить из файла",
                            typography = AppTheme.typography.bodyMedium,
                            color = AppTheme.colors.onPrimaryContainer,
                        )
                    }
                )
            },
            onClick = {
                onAction(ScheduleListAction.OnImportClicked)
            }
        )

        AppCell(
            modifier = Modifier.fillMaxWidth(),
            start = {
                Icon(
                    icon = AppTheme.icons.export,
                    iconColor = AppTheme.colors.onPrimaryContainer,
                )
            },
            center = {
                CenterContent(
                    title = {
                        TextBlock(
                            text =  stringResource(R.string.schedule_export),
                        )
                    },
                    subtitle = {
                        TextBlock(
                            text = "Записать копию в файл",
                            typography = AppTheme.typography.bodyMedium,
                            color = AppTheme.colors.onPrimaryContainer,
                        )
                    }
                )
            },
            onClick = {
                onExportClick()
            }
        )
    }
}