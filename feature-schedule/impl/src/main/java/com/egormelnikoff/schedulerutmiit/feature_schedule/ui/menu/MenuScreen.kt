package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.core.ui.view_model.Initialize
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.widget.MenuScreenWidget
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.menuUiStateMock

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    contentPadding: PaddingValues,
) {
    val viewModel = hiltViewModel<MenuViewModel>()
    viewModel.Initialize()
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    MenuScreenWidget(
        contentPadding = contentPadding,
        state = state,
        onAction = { action ->
            viewModel.onAction(action)
        }
    )
}

@Preview(locale = "ru")
@Composable
internal fun MenuScreenPreview(){
    PreviewLightTheme {
        MenuScreenWidget(
            contentPadding = PaddingValues(AppTheme.paddings.none),
            state = menuUiStateMock,
            onAction = {}
        )
    }
}
