package com.egormelnikoff.schedulerutmiit.core.ui.widget.image_viewer

internal sealed interface ImageViewerAction {
    data object OnCloseClicked : ImageViewerAction
}
