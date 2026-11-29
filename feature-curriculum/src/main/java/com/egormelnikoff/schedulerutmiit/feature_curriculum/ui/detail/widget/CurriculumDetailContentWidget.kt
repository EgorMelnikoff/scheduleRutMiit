package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.common.error.getMessage
import com.egormelnikoff.schedulerutmiit.core.ui.components.buttom.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.containers.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.EmptyScreen
import com.egormelnikoff.schedulerutmiit.core.ui.widget.ErrorScreen
import com.egormelnikoff.schedulerutmiit.curriculum.R
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.CurriculumDetailAction
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.CurriculumDetailUiState

@Composable
internal fun CurriculumDetailContentWidget(
    state: CurriculumDetailUiState,
    contentPadding: PaddingValues,
    onAction: (CurriculumDetailAction) -> Unit
) {
    when {
        state.isLoading -> {
            CurriculumDetailLoadingWidget(
                contentPadding = contentPadding
            )
        }

        state.error != null -> {
            ErrorScreen(
                subtitle = state.error.getMessage(LocalContext.current),
                paddingTop = contentPadding.calculateTopPadding(),
                paddingBottom = contentPadding.calculateBottomPadding(),
                button = {
                    AppButton(
                        buttonTitle = stringResource(R.string.curriculum_detail_retry)
                    ) {
                        onAction(CurriculumDetailAction.OnRetryClick)
                    }
                }
            )
        }

        state.semesters.isEmpty() -> {
            EmptyScreen(
                paddingTop = contentPadding.calculateTopPadding(),
                paddingBottom = contentPadding.calculateBottomPadding(),
                subtitle = stringResource(R.string.curriculum_nothing_found)
            )
        }

        else -> {
            val uriHandler = LocalUriHandler.current

            ScaffoldLazyColumn(
                modifier = Modifier.padding(
                    top = contentPadding.calculateTopPadding()
                ),
                contentPadding = PaddingValues(
                    bottom = contentPadding.calculateBottomPadding()
                ),
            ) {
                state.semesters.forEach { semester ->
                    stickyHeader(
                        key = "semester_header_${semester.number}"
                    ) {
                        Box(
                            modifier = Modifier
                                .animateItem()
                                .background(
                                    AppTheme.colors.background
                                )
                                .padding(
                                    bottom = AppTheme.paddings.padding8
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
                                discipline = discipline,
                                uriHandler = uriHandler,
                                modifier = Modifier.animateItem(),
                                onAction = onAction
                            )
                        }
                    }
                }
            }
        }
    }
}

