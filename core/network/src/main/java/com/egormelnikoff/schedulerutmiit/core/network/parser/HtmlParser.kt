package com.egormelnikoff.schedulerutmiit.core.network.parser

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints
import com.egormelnikoff.schedulerutmiit.core.network.parser.model.HtmlBlock
import com.egormelnikoff.schedulerutmiit.core.network.parser.model.TextType
import org.jsoup.Jsoup
import org.jsoup.nodes.Element
import org.jsoup.nodes.Node
import org.jsoup.nodes.TextNode

object HtmlParser {

    fun parse(html: String): List<HtmlBlock> {
        val document = Jsoup.parseBodyFragment(html)
        val elements = document.select("p, li, h1, h2, h3, h4, tr, img")

        return buildList {
            elements.forEach { element ->
                when (element.tagName()) {
                    "p" -> {
                        val content = element.toAnnotatedString()

                        if (content.isNotEmpty()) {
                            add(
                                HtmlBlock.Text(
                                    content = content,
                                    type = TextType.PARAGRAPH
                                )
                            )
                        }
                    }

                    "li" -> {
                        val content = buildAnnotatedString {
                            append("• ")
                            append(element.toAnnotatedString())
                        }

                        if (content.isNotEmpty()) {
                            add(
                                HtmlBlock.Text(
                                    content = content,
                                    type = TextType.LIST_ITEM
                                )
                            )
                        }
                    }

                    "h1", "h2", "h3", "h4" -> {
                        add(
                            HtmlBlock.Text(
                                content = element.toAnnotatedString(),
                                type = TextType.HEADING
                            )
                        )
                    }

                    "tr" -> {
                        val cells = element.select("th, td")
                            .map { it.toAnnotatedString() }
                            .filter { it.isNotEmpty() }

                        if (cells.isNotEmpty()) {
                            add(HtmlBlock.TableRow(cells))
                        }
                    }

                    "img" -> {
                        val url = element.absUrl("src")
                            .ifBlank { element.attr("src") }

                        if (url.isNotBlank()) {
                            add(
                                HtmlBlock.Image(
                                    url = Endpoints.imageUrlWithHost(url, width = 1080)
                                )
                            )
                        }
                    }
                }
            }
        }
    }

    private fun Element.toAnnotatedString(): AnnotatedString {
        return buildAnnotatedString {
            childNodes().forEach { node ->
                appendNode(node)
            }
        }
    }

    private fun AnnotatedString.Builder.appendNode(node: Node) {
        when (node) {
            is TextNode -> {
                append(node.text())
            }

            is Element -> {
                when (node.tagName()) {
                    "a" -> {
                        val url = node.absUrl("href")
                            .ifBlank { node.attr("href") }

                        pushLink(
                            LinkAnnotation.Url(
                                url = url,
                                styles = TextLinkStyles(
                                    style = SpanStyle(
                                        textDecoration = TextDecoration.Underline
                                    )
                                )
                            )
                        )

                        node.childNodes().forEach { appendNode(it) }
                        pop()
                    }

                    "b", "strong" -> {
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                            node.childNodes().forEach { appendNode(it) }
                        }
                    }

                    "i", "em" -> {
                        withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                            node.childNodes().forEach { appendNode(it) }
                        }
                    }

                    "u" -> {
                        withStyle(
                            SpanStyle(textDecoration = TextDecoration.Underline)
                        ) {
                            node.childNodes().forEach { appendNode(it) }
                        }
                    }

                    "br" -> append("\n")

                    else -> {
                        node.childNodes().forEach { appendNode(it) }
                    }
                }
            }
        }
    }
}