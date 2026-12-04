package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldPaddingSide
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.curriculum.R
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.common.PlanItemWidget
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListAction

@Composable
internal fun CurriculumSavedPlansWidget(
    savedPlans: List<Plan>,
    padding: PaddingValues,
    onAction: (CurriculumListAction) -> Unit
) {
    ScaffoldLazyColumn(
        paddingValues = padding,
        enabledSides = ScaffoldPaddingSide.Vertical
    ) {
        item {
            Text(
                modifier = Modifier.padding(
                    top = AppTheme.paddings.padding4,
                    start = AppTheme.paddings.padding20,
                    end = AppTheme.paddings.padding20
                ),
                text = stringResource(R.string.currivulum_favorites),
                style = AppTheme.typography.titleSmall,
                color = AppTheme.colors.onPrimaryContainer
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