package com.egormelnikoff.schedulerutmiit.search.ui.person.widget

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.search.R
import com.egormelnikoff.schedulerutmiit.search.ui.person.PersonAction

@Composable
internal fun PersonHeaderWidget(
    profileUrl: String,
    onAction: (PersonAction) -> Unit
) {
    val uriHandler = LocalUriHandler.current

    AppCenteredTopBar(
        titleText = stringResource(R.string.search_person),
        rounded = true,
        navAction = {
            onAction(PersonAction.OnBack)
        },
        end = {
            IconButton(
                onClick = {
                    uriHandler.openUri(profileUrl)
                }
            ) {
                Icon(
                    modifier = Modifier.size(20.dp),
                    imageVector = AppTheme.icons.openInNew,
                    contentDescription = null,
                    tint = AppTheme.colors.onBackground
                )
            }
        }
    )
}