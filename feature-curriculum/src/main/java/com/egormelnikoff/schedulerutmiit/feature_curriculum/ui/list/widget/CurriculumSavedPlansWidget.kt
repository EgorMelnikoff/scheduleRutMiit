package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.containers.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.curriculum.R
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.common.PlanItemWidget
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListAction

@Composable
internal fun CurriculumSavedPlansWidget(
    savedPlans: List<Plan>,
    contentPadding: PaddingValues,
    onAction: (CurriculumListAction) -> Unit
) {
    ScaffoldLazyColumn(
        contentPadding = PaddingValues(
            bottom = contentPadding.calculateBottomPadding()
        ),
        horizontalSpacing = AppTheme.paddings.padding8,
        itemSpacing = AppTheme.paddings.padding12
    ) {
        item {
            Text(
                modifier = Modifier.padding(
                   horizontal = AppTheme.paddings.padding4,
                ),
                text = stringResource(R.string.currivulum_favorites),
                style = AppTheme.typography.titleSmall,
                color = AppTheme.colors.onSecondaryContainer
            )
        }
        items(
            items = savedPlans,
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