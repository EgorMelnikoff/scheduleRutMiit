package com.egormelnikoff.schedulerutmiit.core.navigation

import androidx.compose.runtime.snapshots.SnapshotStateList
import com.egormelnikoff.schedulerutmiit.core.navigation.model.Route

interface AppRouter {
    val pageBackStack: SnapshotStateList<Route.Page>
    val dialogBackStack: SnapshotStateList<Route.Dialog>

    fun navigateTo(route: Route, resetGraph: Boolean = false)

    fun launchUrl(url: String) = navigateTo(Route.Dialog.Web(url))

    fun openImageViewer(imageUrls: List<String>, initialPage: Int = 0) =
        navigateTo(Route.Dialog.ImageViewer(imageUrls, initialPage))

    fun onBack()
    fun lastPage(): Route.Page
}