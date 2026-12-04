package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.rename_schedule.widget

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.egormelnikoff.schedulerutmiit.core.ui.components.buttom.AppButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.top_bar.AppCenteredTopBar
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.AppScaffold
import com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold.ScaffoldLazyColumn
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.theme.PreviewLightTheme
import com.egormelnikoff.schedulerutmiit.core.ui.widget.LoadingScreen
import com.egormelnikoff.schedulerutmiit.feature_schedule.R
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.rename_schedule.RenameScheduleAction
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.rename_schedule.RenameScheduleState
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.renameScheduleStateMock

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun RenameScheduleScreenWidget(
    renameScheduleState: RenameScheduleState,
    onAction: (RenameScheduleAction) -> Unit
) {
    when (renameScheduleState) {
        is RenameScheduleState.Loading -> LoadingScreen()

        is RenameScheduleState.Loaded -> {
            AppScaffold(
                header = {
                    AppCenteredTopBar(
                        titleText = stringResource(R.string.schedule_renaming),
                        rounded = true,
                        navAction = {
                            onAction(RenameScheduleAction.OnBackClicked)
                        }
                    )
                },
                footer = {
                    AppButton(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = AppTheme.paddings.padding16),
                        buttonTitle = stringResource(R.string.schedule_save),
                        enabled = renameScheduleState.renameEnabled,
                        onClick = {
                            onAction(RenameScheduleAction.OnSaveClicked)
                        }
                    )
                }
            ) { paddingValues ->
                ScaffoldLazyColumn(
                    paddingValues = paddingValues
                ) {
                    item {
                        RenameScheduleInputWidget(
                            renameScheduleState = renameScheduleState,
                            onAction = onAction
                        )
                    }
                }
            }
        }
    }
}

@Preview(locale = "ru")
@Composable
fun RenameScheduleScreenWidgetPreview() {
    PreviewLightTheme {
        RenameScheduleScreenWidget(renameScheduleStateMock) { }
    }
}