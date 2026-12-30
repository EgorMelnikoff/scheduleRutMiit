package com.egormelnikoff.schedulerutmiit.search.ui.person_list.widget

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonSize
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonStyle
import com.egormelnikoff.schedulerutmiit.core.ui.components.text_field.AppTextField
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.search.ui.person_list.PersonListAction
import com.egormelnikoff.schedulerutmiit.search.ui.person_list.PersonListUiState

@Composable
internal fun PersonListHeaderWidget(
    hasContent: Boolean,
    state: PersonListUiState,
    onAction: (PersonListAction) -> Unit
) {
    AppCenteredTopBar(
        titleText = "Сотрудники",
        subtitleText = state.deptName,
        rounded = hasContent,
        navAction = {
            onAction(PersonListAction.OnBackClicked)
        },
        end = if (hasContent) {
            {
                AppIconButton(
                    icon = AppTheme.icons.filter,
                    onClick = {
                        onAction(PersonListAction.OnFilterClicked)
                    }
                )
            }
        } else {
            null
        },
        bottomLevel = if (hasContent) {
            {
                AppTextField(
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 1,
                    value = state.query,
                    placeholderText = "ФИО сотрудника",
                    leadingIcon = {
                        Icon(
                            imageVector = AppTheme.icons.search,
                            contentDescription = null,
                            tint = AppTheme.colors.onPrimaryContainer
                        )
                    },
                    trailingIcon = {
                        AnimatedVisibility(
                            visible = state.query.isNotEmpty(),
                            enter = scaleIn(animationSpec = tween(300)),
                            exit = fadeOut(animationSpec = tween(500))
                        ) {
                            AppIconButton(
                                icon = AppTheme.icons.clear,
                                size = AppIconButtonSize.SMALL,
                                style = AppIconButtonStyle.ACTION_PRIMARY
                            ) {
                                onAction(PersonListAction.OnQueryChanged(""))
                            }
                        }
                    },
                    keyboardOptions = KeyboardOptions(
                        autoCorrectEnabled = false,
                        imeAction = ImeAction.Search
                    )
                ) { newValue ->
                    onAction(PersonListAction.OnQueryChanged(query = newValue))
                }
            }

        } else {
            null
        }
    )
}