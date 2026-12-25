package com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event

import android.content.Context
import androidx.annotation.PluralsRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource

sealed interface UiText {
    data class Simple(
        val value: String
    ) : UiText

    data class Resource(
        @param:StringRes val resId: Int,
        val args: List<Any> = emptyList()
    ) : UiText

    data class Plural(
        @param:PluralsRes val resId: Int,
        val count: Int,
        val args: List<Any> = listOf(count)
    ) : UiText

    data class Multi(
        val parts: List<UiText>
    ) : UiText

    data object Empty : UiText
}

fun UiText.asString(context: Context): String {
    return when (this) {
        is UiText.Simple -> value
        is UiText.Resource -> context.getString(resId, *args.toTypedArray())
        is UiText.Plural -> context.resources.getQuantityString(resId, count, *args.toTypedArray())
        is UiText.Multi -> parts.joinToString(separator = "") { it.asString(context) }
        is UiText.Empty -> ""
    }
}

@Composable
fun UiText.resolve(): String {
    return when (this) {
        is UiText.Simple -> value
        is UiText.Resource -> stringResource(this.resId, *this.args.toTypedArray())
        is UiText.Plural -> pluralStringResource(this.resId, this.count, *this.args.toTypedArray())
        is UiText.Multi -> parts
            .map { it.resolve() }
            .joinToString(separator = "")
        is UiText.Empty -> ""
    }
}