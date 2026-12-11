package com.egormelnikoff.schedulerutmiit.core.ui.components.text_field

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.VisualTransformation
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

enum class AppTextFieldStyle {
    FLOOR_0, FLOOR_1
}

@Composable
fun AppTextField(
    modifier: Modifier = Modifier,
    value: String,
    maxSymbols: Int = 200,
    keyboardOptions: KeyboardOptions? = null,
    style: AppTextFieldStyle = AppTextFieldStyle.FLOOR_0,
    maxLines: Int? = null,
    action: (() -> Unit)? = null,
    placeholderText: String? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    visualTransformation: VisualTransformation? = null,
    onValueChanged: (String) -> Unit
) {
    val keyboardController = LocalSoftwareKeyboardController.current

    OutlinedTextField(
        value = value,
        maxLines = maxLines ?: Int.MAX_VALUE,
        modifier = modifier.fillMaxWidth(),
        colors = when (style) {
            AppTextFieldStyle.FLOOR_0 -> TextFieldDefaults.colors(
                focusedContainerColor = AppTheme.colors.primaryContainer,
                unfocusedContainerColor = AppTheme.colors.primaryContainer,

                focusedTextColor = AppTheme.colors.onBackground,
                unfocusedTextColor = AppTheme.colors.onSurface,

                focusedIndicatorColor = AppTheme.colors.primaryContainer,
                unfocusedIndicatorColor = AppTheme.colors.primaryContainer,

                focusedLeadingIconColor = AppTheme.colors.onSurface,
                unfocusedLeadingIconColor = AppTheme.colors.primary,

                disabledContainerColor = AppTheme.colors.primaryContainer,
                disabledIndicatorColor = AppTheme.colors.outline,
                disabledTextColor = AppTheme.colors.outline
            )

            AppTextFieldStyle.FLOOR_1 -> TextFieldDefaults.colors(
                focusedContainerColor = AppTheme.colors.surface,
                unfocusedContainerColor = AppTheme.colors.surface,

                focusedTextColor = AppTheme.colors.onBackground,
                unfocusedTextColor = AppTheme.colors.onSurface,

                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,

                focusedLeadingIconColor = AppTheme.colors.onSurface,
                unfocusedLeadingIconColor = AppTheme.colors.primary,
            )
        },
        textStyle = AppTheme.typography.bodyLarge,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        placeholder = placeholderText?.let {
            {
                Text(
                    text = it,
                    style = AppTheme.typography.titleSmall,
                    color = AppTheme.colors.onPrimaryContainer
                )
            }
        },
        visualTransformation = visualTransformation ?: VisualTransformation.None,
        onValueChange = { newQuery ->
            if (newQuery.length <= maxSymbols) {
                onValueChanged(newQuery)
            }
        },
        shape = AppTheme.shapes.medium,
        keyboardOptions = keyboardOptions ?: KeyboardOptions.Default,
        keyboardActions = KeyboardActions(
            onDone = {
                keyboardController?.hide()
            },
            onSearch = {
                action?.invoke()
                keyboardController?.hide()
            }
        )
    )
}