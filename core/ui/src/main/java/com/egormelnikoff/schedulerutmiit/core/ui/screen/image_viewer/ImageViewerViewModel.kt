package com.egormelnikoff.schedulerutmiit.core.ui.screen.image_viewer

import com.egormelnikoff.schedulerutmiit.core.navigation.AppRouter
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
internal class ImageViewerViewModel @Inject constructor(
    private val appRouter: AppRouter
) : BaseViewModel<Unit, ImageViewerAction>(Unit) {

    override fun onAction(action: ImageViewerAction) {
        when (action) {
            ImageViewerAction.OnCloseClicked -> appRouter.onBack()
        }
    }
}
