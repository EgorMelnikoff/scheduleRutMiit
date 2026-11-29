package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.egormelnikoff.schedulerutmiit.core.ui.containers.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.common.PlanItemWidget
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListAction
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListUiState

@Composable
internal fun CurriculumListContentWidget(
    state: CurriculumListUiState,
    contentPadding: PaddingValues,
    onAction: (CurriculumListAction) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding12)
    ){
        CurriculumListYearsWidget(
            state = state,
            onAction = onAction
        )
        ScaffoldLazyColumn(
            contentPadding = PaddingValues(
                bottom = contentPadding.calculateBottomPadding()
            ),
            horizontalSpacing = AppTheme.paddings.padding8,
            itemSpacing = AppTheme.paddings.padding8
        ) {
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
}
