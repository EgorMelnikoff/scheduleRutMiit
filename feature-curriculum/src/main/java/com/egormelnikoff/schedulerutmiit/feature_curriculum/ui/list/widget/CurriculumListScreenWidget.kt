package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.widget

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.common.error.getMessage
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.informer.AppInformer
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.EmptyScreen
import com.egormelnikoff.schedulerutmiit.curriculum.R
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListAction
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun CurriculumListScreenWidget(
    state: CurriculumListUiState,
    contentPadding: PaddingValues,
    onAction: (CurriculumListAction) -> Unit
) {
    AppScaffold(
        contentPadding = contentPadding,
        header = {
            AppCenteredTopBar(
                titleText = stringResource(R.string.curriculum_list_title),
                rounded = true,
                bottomLevel = {

                    AppInformer(
                        icon = AppTheme.icons.info,
                        subtitle = "Будьте внимательны, поиск осуществляется по названию или коду специальности, а также названию профиля",
                    )

                    SpacerHeight(AppTheme.paddings.padding12)

                    SearchInputWidget(
                        state = state,
                        onAction = onAction
                    )

                }
            )
        }
    ) { paddingValues ->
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
                        paddingValues = paddingValues
                    )
                }

                animatedState.error != null -> {
                    EmptyScreen(
                        paddingValues = paddingValues,
                        subtitle = animatedState.error.getMessage(LocalContext.current)
                    )
                }

                animatedState.isEmptyQuery && animatedState.savedPlans.isEmpty() -> {
                    EmptyScreen(
                        imageVector = AppTheme.icons.search,
                        paddingValues = paddingValues,
                        subtitle = stringResource(R.string.curriculum_enter_your_query)
                    )
                }

                animatedState.isEmptyQuery -> {
                    CurriculumSavedPlansWidget(
                        savedPlans = animatedState.savedPlans,
                        padding = paddingValues,
                        onAction = onAction
                    )
                }

                animatedState.plansList.isEmpty() ->
                    EmptyScreen(
                        paddingValues = paddingValues,
                        subtitle = stringResource(R.string.curriculum_nothing_found)
                    )

                else -> {
                    CurriculumListContentWidget(
                        state = animatedState,
                        paddingValues = paddingValues,
                        onAction = onAction
                    )
                }
            }
        }
    }
}

