package com.egormelnikoff.schedulerutmiit.search.ui.search.widget

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonSize
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonStyle
import com.egormelnikoff.schedulerutmiit.core.ui.components.text_field.AppTextField
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.search.R
import com.egormelnikoff.schedulerutmiit.search.ui.search.SearchAction
import com.egormelnikoff.schedulerutmiit.search.ui.search.SearchUiState
import com.egormelnikoff.schedulerutmiit.search.utils.SearchType

@Composable
internal fun SearchHeaderWidget(
    state: SearchUiState,
    onAction: (SearchAction) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding12)
    ) {
        AppTextField(
            modifier = Modifier.fillMaxWidth(),
            maxLines = 1,
            value = state.query,
            placeholderText = "${stringResource(R.string.search_for_example)}, " +
                    when (state.searchType) {
                        SearchType.ALL ->
                            stringResource(R.string.search_example_group) +
                                    " ${stringResource(R.string.search_or)} " +
                                    stringResource(R.string.search_example_lecturer)

                        SearchType.GROUPS -> stringResource(R.string.search_example_group)

                        SearchType.PEOPLE -> stringResource(R.string.search_example_lecturer)
                    },
            leadingIcon = {
                Icon(
                    imageVector = AppTheme.icons.search,
                    contentDescription = null,
                    tint = AppTheme.colors.onPrimaryContainer
                )
            },
            trailingIcon = {
                AnimatedVisibility(
                    visible = state.mode !is SearchUiState.Mode.EmptyQuery || state.query.isNotEmpty(),
                    enter = scaleIn(animationSpec = tween(300)),
                    exit = fadeOut(animationSpec = tween(500))
                ) {
                    AppIconButton(
                        icon = AppTheme.icons.clear,
                        size = AppIconButtonSize.SMALL,
                        style = AppIconButtonStyle.ACTION_PRIMARY
                    ) {
                        onAction(SearchAction.OnClearParams)
                    }
                }
            },
            keyboardOptions = KeyboardOptions(
                autoCorrectEnabled = false,
                imeAction = ImeAction.Search
            )
        ) { newValue ->
            onAction(SearchAction.OnChangeParams(query = newValue))
        }

        SearchFilterRowWidget(
            selectedOption = state.searchType,
            onSelectOption = { searchType ->
                onAction(
                    SearchAction.OnChangeParams(
                        searchType = searchType
                    )
                )
            }
        )
    }
}