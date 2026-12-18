package com.egormelnikoff.schedulerutmiit.core.network.parser.model

import androidx.compose.ui.text.AnnotatedString

sealed interface HtmlBlock {

    data class Text(
        val content: AnnotatedString,
        val type: TextType
    ) : HtmlBlock

    data class TableRow(
        val cells: List<AnnotatedString>
    ) : HtmlBlock

    data class Image(
        val url: String
    ) : HtmlBlock
}

enum class TextType {
    PARAGRAPH,
    LIST_ITEM,
    HEADING
}