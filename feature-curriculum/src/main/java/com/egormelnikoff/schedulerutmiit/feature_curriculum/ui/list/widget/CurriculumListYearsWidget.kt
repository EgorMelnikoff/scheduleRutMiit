package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.widget

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppFilterChip
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.curriculum.R
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListAction
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListUiState

@Composable
internal fun CurriculumListYearsWidget(
    state: CurriculumListUiState,
    onAction: (CurriculumListAction) -> Unit
) {
    AnimatedVisibility(
        enter = fadeIn(),
        exit = fadeOut(),
        visible = state.years.isNotEmpty()
    ) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = AppTheme.paddings.padding8),
            horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8)
        ) {
            item {
                AppFilterChip(
                    title = stringResource(R.string.curriculum_list_all_years),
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
                    selected = state.selectedYear == year
                ) {
                    onAction(CurriculumListAction.OnYearClick(year))
                }
            }
        }
    }
}
