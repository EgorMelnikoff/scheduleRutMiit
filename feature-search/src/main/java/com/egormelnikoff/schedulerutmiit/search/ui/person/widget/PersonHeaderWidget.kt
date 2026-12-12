package com.egormelnikoff.schedulerutmiit.search.ui.person.widget

import androidx.compose.runtime.Composable
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.search.ui.person.PersonAction

@Composable
internal fun PersonHeaderWidget(
    onAction: (PersonAction) -> Unit
) {
    AppCenteredTopBar(
        titleText = "Преподаватель",
        rounded = true,
        navAction = {
            onAction(PersonAction.OnBack)
        }
    )
}