package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppBottomSheet
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppColumnIslands
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.screen.image_viewer.widget.AsyncImage
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.CurriculumDetailAction
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.model.LecturersSheetVo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun CurriculumLecturersSheetWidget(
    sheet: LecturersSheetVo,
    onAction: (CurriculumDetailAction) -> Unit
) {
    AppBottomSheet(
        onDismiss = {
            onAction(CurriculumDetailAction.OnDismissLecturersSheet)
        },
        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding16)
    ) {
        Text(
            modifier = Modifier.padding(
                horizontal = AppTheme.paddings.padding16
            ),
            text = sheet.subjectName,
            style = AppTheme.typography.titleLarge,
            color = AppTheme.colors.onBackground
        )

        AppColumnIslands(
            modifier = Modifier
                .padding(horizontal = AppTheme.paddings.padding16)
                .verticalScroll(rememberScrollState()),
            items = sheet.lecturers.map { lecturer ->
                {
                    AppCell(
                        contentPadding = PaddingValues(
                            AppTheme.paddings.padding8
                        ),
                        start = {
                            val painter = rememberAsyncImagePainter(lecturer.photoUrl)

                            AsyncImage(
                                painter = painter,
                                imageTitle = lecturer.fio,
                                imageSize = 36.dp,
                            )
                        },
                        center = {
                            TextBlock(
                                text = lecturer.fio,
                                maxLines = 2
                            )
                        },
                        onClick = {
                            onAction(
                                CurriculumDetailAction.OnLecturerClick(
                                    id = lecturer.id,
                                    name = lecturer.fio
                                )
                            )
                        }
                    )
                }
            }
        )
    }
}
