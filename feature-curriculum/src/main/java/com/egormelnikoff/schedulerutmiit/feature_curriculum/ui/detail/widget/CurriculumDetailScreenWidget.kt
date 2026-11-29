package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.detail.widget

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.snackbar_host.AppSnackbarHost
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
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
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            AppTopBar(
                titleText = stringResource(R.string.curriculum_detail_title),
                subtitleText = state.curriculumId.toString(),
                navAction = {
                    onAction(CurriculumDetailAction.OnBackClicked)
                },
                actions = {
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
                                tint = AppTheme.colors.onBackground
                            )
                        }
                    }
                }
            )
        },
        snackbarHost = {
            AppSnackbarHost(
                snackBarHostState = snackBarHostState
            )
        }
    ) { contentPadding ->
        CurriculumDetailContentWidget(
            state = state,
            contentPadding = contentPadding,
            onAction = onAction
        )
    }

    state.disciplineSheet?.let { sheet ->
        CurriculumLecturersSheetWidget(
            sheet = sheet,
            onAction = onAction
        )
    }
}
