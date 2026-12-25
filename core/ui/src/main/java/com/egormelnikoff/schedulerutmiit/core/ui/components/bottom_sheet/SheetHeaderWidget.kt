package com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.R
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun SheetHeaderWidget(
    title: String?,
    onDismiss: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxWidth()
    ) {
        title?.let {
            Text(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(
                        end = AppTheme.paddings.padding48
                    ),
                text = title,
                style = AppTheme.typography.titleLarge,
                color = AppTheme.colors.onBackground,
                maxLines = 2
            )
        }

        IconButton(
            modifier = Modifier
                .size(40.dp)
                .align(Alignment.CenterEnd),
            onClick = onDismiss,
            colors = IconButtonDefaults.iconButtonColors().copy(
                containerColor = AppTheme.colors.secondaryContainer,
                contentColor = AppTheme.colors.onSecondaryContainer
            ),
        ) {
            Icon(
                modifier = Modifier.size(20.dp),
                imageVector = AppTheme.icons.clear,
                contentDescription = stringResource(R.string.ui_close)
            )
        }
    }
}