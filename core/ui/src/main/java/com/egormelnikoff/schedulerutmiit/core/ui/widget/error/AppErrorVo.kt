package com.egormelnikoff.schedulerutmiit.core.ui.widget.error

import com.egormelnikoff.schedulerutmiit.core.common.error.AppError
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
            title = UiText.Simple("Нет данных"),
            subtitle = UiText.Simple("Загрузка прошла успешно, но сервер не вернул никаких данных"),
        )

        is AppError.HttpError -> AppErrorVo.Error(
            title = UiText.Simple("Ошибка сервера"),
            subtitle = UiText.Simple("К сожалению, сервер вернул ошибку ${this.code}")
        )

        is AppError.IllegalArgumentError -> AppErrorVo.Error(
            title = UiText.Simple("Ошибка обработки"),
            subtitle = UiText.Simple("Упс... Кажется, это серьёзная ошибка. Пожалуйста, сообщите о ней разработчику")
        )

        is AppError.SerializationError -> AppErrorVo.Error(
            title = UiText.Simple("Ошибка обработки"),
            subtitle = UiText.Simple("Упс... Кажется, это серьёзная ошибка. Пожалуйста, сообщите о ней разработчику")
        )

        is AppError.NetworkError -> AppErrorVo.Warning(
            title = UiText.Simple("Нет интернета"),
            subtitle = UiText.Simple("К сожалению, при загрузке соединение оборвалось")
        )

        is AppError.TimeoutError -> AppErrorVo.Warning(
            title = UiText.Simple("Вышел таймаут"),
            subtitle = UiText.Simple("При загрузке ожидание ответа превысило время таймаута")
        )

        is AppError.UnexpectedError -> AppErrorVo.Error(
            title = UiText.Simple("Неизвестная ошибка"),
            subtitle = UiText.Simple("${this.exception.localizedMessage}")
        )
    }
}