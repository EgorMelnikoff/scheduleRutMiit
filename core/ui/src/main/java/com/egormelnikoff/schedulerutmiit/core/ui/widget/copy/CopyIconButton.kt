package com.egormelnikoff.schedulerutmiit.core.ui.widget.copy

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.R
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

private const val COPY_RESET_DELAY_MS = 1_000L

class CopyState internal constructor() {
    var isCopied by mutableStateOf(false)
        private set

    fun markCopied() {
        isCopied = true
    }

    internal fun reset() {
        isCopied = false
    }
}

@Composable
fun rememberCopyState(): CopyState = remember { CopyState() }

@Composable
fun CopyState.CopyEffect() {
    LaunchedEffect(this.isCopied) {
        if (this@CopyEffect.isCopied) {
            delay(COPY_RESET_DELAY_MS.milliseconds)
            this@CopyEffect.reset()
        }
    }
}

@Composable
fun CopyIconButton(
    onCopy: () -> Unit,
    modifier: Modifier = Modifier,
    copyState: CopyState = rememberCopyState(),
) {
    copyState.CopyEffect()

    IconButton(
        onClick = {
            onCopy()
            copyState.markCopied()
        },
        colors = IconButtonDefaults.iconButtonColors().copy(
            containerColor = Color.Transparent,
            contentColor = AppTheme.colors.onPrimaryContainer
        ),
        modifier = modifier
    ) {
        Icon(
            modifier = Modifier.size(20.dp),
            imageVector = if (copyState.isCopied) {
                AppTheme.icons.check
            } else {
                AppTheme.icons.copy
            },
            contentDescription = stringResource(
                if (copyState.isCopied) {
                    R.string.ui_copied
                } else {
                    R.string.ui_copy
                }
            ),
        )
    }
}
