package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.widget

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.egormelnikoff.schedulerutmiit.core.settings.api.model.AppSettings
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.MenuAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.MenuUiState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.menuUiStateMock

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun MenuScreenWidget(
    contentPadding: PaddingValues,
    appSettings: AppSettings?,
    state: MenuUiState,
    onAction: (MenuAction) -> Unit,
) {
    AppScaffold(
        contentPadding = contentPadding,
        header = {
            MenuTopBarWidget(
                state = state,
                onAction = onAction
            )
        }
    ) { paddingValues ->
        ScaffoldLazyColumn(
            paddingValues = paddingValues,
            itemSpacing = AppTheme.paddings.padding16,
        ) {
            if (appSettings?.usedImageInReview == true) {
                menuImageWidget(state.image)
            }

            menuFeaturesWidget(
                onAction = onAction
            )

            menuUniversityWidget(
                onAction = onAction
            )
        }
    }
}

@Preview(locale = "ru")
@Composable
internal fun MenuScreenWidgetWithImagePreview() {
    PreviewLightTheme {
        MenuScreenWidget(
            contentPadding = PaddingValues(AppTheme.paddings.none),
            state = menuUiStateMock,
            appSettings = null,
            onAction = {}
        )
    }
}

@Preview(locale = "ru")
@Composable
internal fun MenuScreenWidgetWithoutImagePreview() {
    PreviewLightTheme {
        MenuScreenWidget(
            contentPadding = PaddingValues(AppTheme.paddings.none),
            state = menuUiStateMock,
            appSettings = null,
            onAction = {}
        )
    }
}