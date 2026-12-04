package com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event

import android.content.Context
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import com.egormelnikoff.schedulerutmiit.core.common.error.AppError
import com.egormelnikoff.schedulerutmiit.core.common.error.getMessage

import com.egormelnikoff.schedulerutmiit.core.ui.components.snackbar_host.AppSnackbarVisuals
import com.egormelnikoff.schedulerutmiit.core.ui.components.snackbar_host.SnackBarType
import kotlinx.coroutines.flow.MutableSharedFlow

sealed interface UiEvent {
    data class ErrorMessage(
        val appError: AppError,
    ) : UiEvent

    data class InfoMessage(
        val message: UiText,
    ) : UiEvent

    data class SuccessMessage(
        val message: UiText,
    ) : UiEvent

    data class WarningMessage(
        val message: UiText,
    ) : UiEvent
}

suspend fun UiEvent.handle(
    context: Context,
    snackBarHostState: SnackbarHostState
) {
    val message = this.toMessage(context)
    when (this) {
        is UiEvent.ErrorMessage -> {
            snackBarHostState.showSnackbar(
                AppSnackbarVisuals(
                    message = message,
                    type = SnackBarType.ERROR,
                    duration = SnackbarDuration.Long
                )
            )
        }

        is UiEvent.InfoMessage -> {
            snackBarHostState.showSnackbar(
                AppSnackbarVisuals(
                    message = message,
                    type = SnackBarType.INFO,
                    duration = SnackbarDuration.Short
                )
            )
        }

        is UiEvent.SuccessMessage -> {
            snackBarHostState.showSnackbar(
                AppSnackbarVisuals(
                    message = message,
                    type = SnackBarType.SUCCESS,
                    duration = SnackbarDuration.Short
                )
            )
        }
        is UiEvent.WarningMessage -> {
            snackBarHostState.showSnackbar(
                AppSnackbarVisuals(
                    message = message,
                    type = SnackBarType.WARNING,
                    duration = SnackbarDuration.Short
                )
            )
        }
    }
}

fun UiEvent.toMessage(context: Context): String {
    return when (this) {
        is UiEvent.ErrorMessage -> appError.getMessage(context)
        is UiEvent.InfoMessage -> message.asString(context)
        is UiEvent.SuccessMessage -> message.asString(context)
        is UiEvent.WarningMessage -> message.asString(context)
    }
}


suspend fun MutableSharedFlow<UiEvent>.sendErrorEvent(appError: AppError) {
    this.emit(
        UiEvent.ErrorMessage(appError)
    )
}
suspend fun MutableSharedFlow<UiEvent>.sendEvent(infoMessage: UiEvent) {
    this.emit(infoMessage)
}