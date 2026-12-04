package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldPaddingSide
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.common.PlanItemWidget
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListAction
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListUiState

@Composable
internal fun CurriculumListContentWidget(
    state: CurriculumListUiState,
    padding: PaddingValues,
    onAction: (CurriculumListAction) -> Unit
) {
    ScaffoldLazyColumn(
        paddingValues = padding,
        enabledSides = ScaffoldPaddingSide.Vertical,
        itemSpacing = AppTheme.paddings.padding8
    ) {
        stickyHeader {
            CurriculumListYearsWidget(
                state = state,
                onAction = onAction
            )
        }
        items(
            items = state.plansList,
            key = { plan -> plan.idEduPlan }
        ) { plan ->
            PlanItemWidget(
                plan = plan,
                onClick = {
                    onAction(CurriculumListAction.OnPlanClick(plan))
                }
            )
        }
    }
}
