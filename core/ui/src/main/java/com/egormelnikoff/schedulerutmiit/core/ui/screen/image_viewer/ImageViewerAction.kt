package com.egormelnikoff.schedulerutmiit.core.ui.screen.image_viewer

internal sealed interface ImageViewerAction {
    data object OnCloseClicked : ImageViewerAction
}
