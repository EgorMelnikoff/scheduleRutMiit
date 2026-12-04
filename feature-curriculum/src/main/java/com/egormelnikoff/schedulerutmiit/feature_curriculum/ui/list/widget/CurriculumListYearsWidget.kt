package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.widget

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppChipStyle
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
        modifier = Modifier
            .fillMaxWidth()
            .background(
                AppTheme.colors.background
            )
            .padding(
                bottom = AppTheme.paddings.padding8
            ),
        enter = fadeIn(),
        exit = fadeOut(),
        visible = state.years.size > 1
    ) {
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8),
            contentPadding = PaddingValues(
                horizontal = AppTheme.paddings.padding16
            )
        ) {
            item {
                AppFilterChip(
                    title = stringResource(R.string.curriculum_list_all_years),
                    style = AppChipStyle.FLOOR_1,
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
                    style = AppChipStyle.FLOOR_1,
                    selected = state.selectedYear == year
                ) {
                    onAction(CurriculumListAction.OnYearClick(year))
                }
            }
        }
    }
}
