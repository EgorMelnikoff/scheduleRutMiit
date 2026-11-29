package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.widget

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.common.error.getMessage
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.EmptyScreen
import com.egormelnikoff.schedulerutmiit.curriculum.R
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListAction
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListUiState

@Composable
internal fun CurriculumListScreenWidget(
    state: CurriculumListUiState,
    savedPlans: List<Plan>,
    contentPadding: PaddingValues,
    onAction: (CurriculumListAction) -> Unit
) {
    Column(
        modifier = Modifier
            .padding(
                start = AppTheme.paddings.padding8,
                end = AppTheme.paddings.padding8,
                top = contentPadding.calculateTopPadding() + AppTheme.paddings.padding16
            ),
        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding12)
    ) {
        SearchInputWidget(
            state = state,
            onAction = onAction
        )

        AnimatedContent(
            modifier = Modifier.fillMaxSize(),
            targetState = state,
            transitionSpec = {
                fadeIn() togetherWith fadeOut()
            }
        ) { animatedState ->
            when {
                animatedState.isLoading -> {
                    CurriculumListLoadingWidget(
                        contentPadding = contentPadding
                    )
                }

                animatedState.error != null -> {
                    EmptyScreen(
                        subtitle = animatedState.error.getMessage(LocalContext.current)
                    )
                }

                animatedState.isEmptyQuery && savedPlans.isEmpty() -> {
                    EmptyScreen(
                        imageVector = AppTheme.icons.search,
                        subtitle = stringResource(R.string.curriculum_enter_your_query)
                    )
                }

                animatedState.isEmptyQuery -> {
                    CurriculumSavedPlansWidget(
                        savedPlans = savedPlans,
                        contentPadding = contentPadding,
                        onAction = onAction
                    )
                }

                animatedState.plansList.isEmpty() ->
                    EmptyScreen(
                        subtitle = stringResource(R.string.curriculum_nothing_found)
                    )

                else -> {
                    CurriculumListContentWidget(
                        state = animatedState,
                        contentPadding = contentPadding,
                        onAction = onAction
                    )
                }
            }
        }
    }
}

