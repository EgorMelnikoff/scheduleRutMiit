package com.egormelnikoff.schedulerutmiit.core.ui.components.snackbar_host

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarVisuals

data class AppSnackbarVisuals(
    override val message: String,
    override val actionLabel: String? = null,
    override val withDismissAction: Boolean = true,
    override val duration: SnackbarDuration = SnackbarDuration.Short,
    val type: SnackBarType
) : SnackbarVisuals

enum class SnackBarType {
    SUCCESS, WARNING, ERROR, INFO
}
