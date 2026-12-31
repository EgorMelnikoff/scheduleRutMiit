package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.widget

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppChipStyle
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppFilterChip
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.curriculum.R
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListAction
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListUiState

@Composable
internal fun CurriculumListYearsWidget(
    state: CurriculumListUiState,
    onAction: (CurriculumListAction) -> Unit
) {
    val lazyListState = rememberLazyListState()

    AnimatedVisibility(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                AppTheme.colors.background,
                AppTheme.shapes.large.copy(
                    topEnd = CornerSize(0),
                    topStart = CornerSize(0)
                )
            ),
        enter = fadeIn(),
        exit = fadeOut(),
        visible = state.years.size > 1
    ) {
        AppIsland(
            modifier = Modifier.fillMaxWidth(),
            shape = AppTheme.shapes.large,
            backgroundColor = AppTheme.colors.surface
        ) {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8),
                state = lazyListState,
                contentPadding = PaddingValues(
                    AppTheme.paddings.padding12,
                )
            ) {
                item {
                    AppFilterChip(
                        title = stringResource(R.string.curriculum_list_all_years),
                        style = AppChipStyle.ON_SURFACE,
                        selected = state.selectedYear == null
                    ) {
                        onAction(CurriculumListAction.OnYearClick(null))
                    }
                }

                items(
                    items = state.years,
                    key = { year -> year }
                ) { year ->
                    AppFilterChip(
                        title = year.toString(),
                        style = AppChipStyle.ON_SURFACE,
                        selected = state.selectedYear == year
                    ) {
                        onAction(CurriculumListAction.OnYearClick(year))
                    }
                }
            }
        }
    }
}
