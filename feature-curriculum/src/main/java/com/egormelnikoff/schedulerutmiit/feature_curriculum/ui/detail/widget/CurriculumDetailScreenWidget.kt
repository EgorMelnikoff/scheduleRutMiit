package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.widget

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.snackbar_host.AppSnackbarHost
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.screen.empty.EmptyScreen
import com.egormelnikoff.schedulerutmiit.core.ui.screen.error.ErrorScreen
import com.egormelnikoff.schedulerutmiit.curriculum.R
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.CurriculumDetailAction
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.CurriculumDetailUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun CurriculumDetailScreenWidget(
    state: CurriculumDetailUiState,
    snackBarHostState: SnackbarHostState,
    onAction: (CurriculumDetailAction) -> Unit
) {
    AppScaffold(
        header = {
            AppCenteredTopBar(
                titleText = stringResource(R.string.curriculum_detail_title),
                subtitleText = state.curriculumId.toString(),
                rounded = true,
                navAction = {
                    onAction(CurriculumDetailAction.OnBackClicked)
                },
                end = {
                    state.plan?.let { plan ->
                        val isSaved = plan.idEduPlan in state.savedPlanIds


                        AppIconButton(
                            icon = if (isSaved) {
                                AppTheme.icons.starFill
                            } else {
                                AppTheme.icons.star
                            },
                        ) {
                            onAction(CurriculumDetailAction.OnSaveClick)
                        }
                    }
                }
            )
        },
        snackbar = {
            AppSnackbarHost(
                snackBarHostState = snackBarHostState
            )
        }
    ) { paddingValues ->
        when {
            state.isLoading -> {
                CurriculumDetailLoadingWidget(
                    paddingValues = paddingValues
                )
            }

            state.error != null -> {
                ErrorScreen(
                    appError = state.error,
                    retryText = stringResource(R.string.curriculum_detail_retry),
                    paddingValues = paddingValues,
                    onRetry = {
                        onAction(CurriculumDetailAction.OnRetryClick)
                    },
                )
            }

            state.semesters.isEmpty() -> {
                EmptyScreen(
                    paddingValues = paddingValues,
                    subtitle = stringResource(R.string.curriculum_nothing_found)
                )
            }

            else -> {
                CurriculumDetailContentWidget(
                    state = state,
                    paddingValues = paddingValues,
                    onAction = onAction
                )
            }
        }
    }

    state.disciplineSheet?.let { sheet ->
        CurriculumLecturersSheetWidget(
            sheet = sheet,
            onAction = onAction
        )
    }
}
