package com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.widget

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.ui.components.text_field.AppTextField
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.curriculum.R
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListAction
import com.egormelnikoff.schedulerutmiit.feature_curriculum.ui.list.CurriculumListUiState

@Composable
internal fun SearchInputWidget(
    state: CurriculumListUiState,
    onAction: (CurriculumListAction) -> Unit
) {
    AppTextField(
        maxLines = 1,
        value = state.searchQuery,
        placeholderText = stringResource(R.string.curriculum_list_search_hint),
        leadingIcon = {
            Icon(
                imageVector = AppTheme.icons.search,
                contentDescription = null,
                tint = AppTheme.colors.onPrimaryContainer
            )
        },
        trailingIcon = {
            AnimatedVisibility(
                visible = state.searchQuery != "",
                enter = scaleIn(animationSpec = tween(300)),
                exit = fadeOut(animationSpec = tween(500))
            ) {
                IconButton(
                    onClick = {
                        onAction(CurriculumListAction.OnClearState)
                    }
                ) {
                    Icon(
                        imageVector = AppTheme.icons.clear,
                        contentDescription = null,
                        tint = AppTheme.colors.primary
                    )
                }
            }
        }
    ) { newValue ->
        onAction(CurriculumListAction.OnChangeQuery(newValue))
    }
}
