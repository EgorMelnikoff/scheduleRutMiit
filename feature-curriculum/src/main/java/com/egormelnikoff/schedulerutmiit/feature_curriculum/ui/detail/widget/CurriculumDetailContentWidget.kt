package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.CurriculumDetailAction
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.CurriculumDetailUiState

@Composable
internal fun CurriculumDetailContentWidget(
    state: CurriculumDetailUiState,
    paddingValues: PaddingValues,
    onAction: (CurriculumDetailAction) -> Unit
) {
    val uriHandler = LocalUriHandler.current

    ScaffoldLazyColumn(
        paddingValues = paddingValues,
    ) {
        state.semesters.forEach { semester ->
            stickyHeader(
                key = "semester_header_${semester.number}"
            ) {
                Box(
                    modifier = Modifier
                        .animateItem()
                        .background(
                            AppTheme.colors.background,
                            AppTheme.shapes.large.copy(
                                topEnd = CornerSize(0),
                                topStart = CornerSize(0)
                            )
                        )
                ) {
                    CurriculumSemesterHeaderWidget(
                        title = semester.name,
                        disciplinesCount = semester.disciplines.size,
                        expanded = semester.number in state.expandedSemesterNumbers,
                        onClick = {
                            onAction(CurriculumDetailAction.OnSemesterClick(semester.number))
                        }
                    )
                }
            }

            if (semester.number in state.expandedSemesterNumbers) {
                itemsIndexed(
                    items = semester.disciplines,
                    key = { index, discipline ->
                        "semester_${semester.number}_discipline_${index}_${discipline.name}"
                    }
                ) { _, discipline ->
                    CurriculumDisciplineItemWidget(
                        modifier = Modifier.animateItem(),
                        discipline = discipline,
                        uriHandler = uriHandler,
                        onAction = onAction
                    )
                }
            }
        }
    }
}

