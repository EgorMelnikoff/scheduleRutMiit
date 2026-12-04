package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.widget

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.common.error.getMessage
import com.egormelnikoff.schedulerutmiit.core.ui.components.buttom.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.snackbar_host.AppSnackbarHost
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.EmptyScreen
import com.egormelnikoff.schedulerutmiit.core.ui.widget.ErrorScreen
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

                        IconButton(
                            onClick = {
                                onAction(CurriculumDetailAction.OnSaveClick)
                            }
                        ) {
                            Icon(
                                modifier = Modifier.size(24.dp),
                                imageVector = if (isSaved) {
                                    AppTheme.icons.starFill
                                } else {
                                    AppTheme.icons.star
                                },
                                contentDescription = null,
                                tint = if (isSaved) {
                                    AppTheme.semanticColors.warning
                                } else {
                                    AppTheme.colors.onPrimaryContainer
                                },
                            )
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
                    subtitle = state.error.getMessage(LocalContext.current),
                    paddingValues = paddingValues,
                    button = {
                        AppButton(
                            modifier = Modifier.fillMaxWidth(),
                            buttonTitle = stringResource(R.string.curriculum_detail_retry)
                        ) {
                            onAction(CurriculumDetailAction.OnRetryClick)
                        }
                    }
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
