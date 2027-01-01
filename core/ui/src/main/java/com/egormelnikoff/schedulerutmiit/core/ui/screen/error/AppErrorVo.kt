package com.egormelnikoff.schedulerutmiit.core.ui.screen.error

import com.egormelnikoff.schedulerutmiit.core.common.error.AppError
import com.egormelnikoff.schedulerutmiit.core.ui.R
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.UiText

sealed class AppErrorVo(
    open val title: UiText,
    open val subtitle: UiText?,
) {
    data class Warning(
        override val title: UiText,
        override val subtitle: UiText?
    ) : AppErrorVo(title, subtitle)

    data class Error(
        override val title: UiText,
        override val subtitle: UiText?
    ) : AppErrorVo(title, subtitle)

    data class Info(
        override val title: UiText,
        override val subtitle: UiText?
    ) : AppErrorVo(title, subtitle)
}

fun AppError.toVo(): AppErrorVo {
    return when (this) {
        AppError.EmptyBodyError -> AppErrorVo.Info(
            title = UiText.Resource(R.string.ui_error_no_data_title),
            subtitle = UiText.Resource(R.string.ui_error_no_data_subtitle),
        )

        is AppError.HttpError -> AppErrorVo.Error(
            title = UiText.Resource(R.string.ui_error_server_title),
            subtitle = UiText.Resource(
                resId = R.string.ui_error_server_subtitle,
                args = listOf(this.code)
            )
        )

        is AppError.IllegalArgumentError -> AppErrorVo.Error(
            title = UiText.Resource(R.string.ui_error_processing_title),
            subtitle = UiText.Resource(R.string.ui_error_processing_subtitle)
        )

        is AppError.SerializationError -> AppErrorVo.Error(
            title = UiText.Resource(R.string.ui_error_processing_title),
            subtitle = UiText.Resource(R.string.ui_error_processing_subtitle)
        )

        is AppError.NetworkError -> AppErrorVo.Warning(
            title = UiText.Resource(R.string.ui_error_no_internet_title),
            subtitle = UiText.Resource(R.string.ui_error_no_internet_subtitle)
        )

        is AppError.TimeoutError -> AppErrorVo.Warning(
            title = UiText.Resource(R.string.ui_error_timeout_title),
            subtitle = UiText.Resource(R.string.ui_error_timeout_subtitle)
        )

        is AppError.UnexpectedError -> AppErrorVo.Error(
            title = UiText.Resource(R.string.ui_error_unknown_title),
            subtitle = UiText.Simple("${this.exception.localizedMessage}")
        )
    }
}