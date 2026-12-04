package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.CenterContent
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.Icon
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.RoundedBox
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.curriculum.R
import com.egormelnikoff.schedulerutmiit.feature_curriculum.domain.model.Plan

@Composable
internal fun PlanItemWidget(
    plan: Plan,
    onClick: () -> Unit
) {
    RoundedBox(
        modifier = Modifier.padding(
            horizontal = AppTheme.paddings.padding16
        ),
        onClick = onClick,
        backgroundColor = AppTheme.colors.surface
    ) {
        Column {
            AppCell(
                contentPadding = PaddingValues(
                    start = AppTheme.paddings.padding12,
                    end = AppTheme.paddings.padding12,
                    top = AppTheme.paddings.padding12,
                    bottom = AppTheme.paddings.none
                ),
                end = {
                    Icon(
                        icon = AppTheme.icons.right,
                        iconSize = 20.dp,
                        iconColor = AppTheme.colors.onBackground
                    )
                }
            ) {
                TextBlock(
                    text = plan.profileDisplay ?: "${plan.kodSpec} ${plan.nameSpec}",
                    typography = AppTheme.typography.titleLarge,
                    maxLines = 3
                )
            }
            plan.profileDisplay?.let {
                PlanCellWidget(
                    title = stringResource(R.string.curriculum_plan_specialty),
                    subtitle = "${plan.kodSpec} ${plan.nameSpec}",
                )
                HorizontalDivider(
                    modifier = Modifier.padding(
                        horizontal = AppTheme.paddings.padding12
                    ),
                    color = AppTheme.colors.outline
                )
            }
            plan.year?.let { year ->
                PlanCellWidget(
                    title = stringResource(R.string.curriculum_plan_enrollment_year),
                    subtitle = year.toString(),
                )
            }
        }
    }
}

@Composable
fun PlanCellWidget(
    title: String,
    subtitle: String
) {
    AppCell(
        contentPadding = PaddingValues(
            horizontal = AppTheme.paddings.padding12,
            vertical = AppTheme.paddings.padding10
        ),
        center = {
            CenterContent(
                title = {
                    TextBlock(
                        text = title,
                        typography = AppTheme.typography.bodyMedium,
                        color = AppTheme.colors.onBackground,
                    )
                },
                subtitle = {
                    TextBlock(
                        text = subtitle,
                        maxLines = 2,
                    )
                }
            )
        },
    )
}
