package com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold

enum class ScaffoldPaddingSide {
    Start, Top, End, Bottom;

    companion object {
        val All = setOf(Start, Top, End, Bottom)
        val Horizontal = setOf(Start, End)
        val Vertical = setOf(Top, Bottom)
    }
}
