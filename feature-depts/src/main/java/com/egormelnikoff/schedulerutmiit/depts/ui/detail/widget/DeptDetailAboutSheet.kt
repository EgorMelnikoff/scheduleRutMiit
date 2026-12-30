package com.egormelnikoff.schedulerutmiit.depts.ui.detail.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import com.egormelnikoff.schedulerutmiit.core.network.parser.model.HtmlBlock
import com.egormelnikoff.schedulerutmiit.core.network.parser.model.TextType
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppBottomSheet
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppHeader
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.depts.R
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.model.AboutSheetVo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun DeptDetailAboutSheet(
    aboutSheet: AboutSheetVo,
    onDismiss: () -> Unit
) {
    AppBottomSheet(
        modifier = Modifier,
        showHandle = false,
        contentPadding = PaddingValues(
            horizontal = AppTheme.paddings.padding16
        ),
        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.none),
        onDismiss = onDismiss
    ) {
        AppHeader(
            title = stringResource(R.string.depts_more),
            onDismiss = onDismiss
        )

        SpacerHeight(AppTheme.paddings.padding20)

        Column(
            modifier = Modifier.verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding12)
        ) {
            aboutSheet.items.forEach { item ->
                when (item) {
                    is HtmlBlock.Text -> {
                        Text(
                            text = item.content,
                            style = when (item.type) {
                                TextType.HEADING -> AppTheme.typography.titleMedium
                                else -> AppTheme.typography.bodyLarge
                            },
                            color = AppTheme.colors.onBackground
                        )
                    }

                    is HtmlBlock.TableRow -> {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    vertical = AppTheme.paddings.padding4,
                                ),
                            verticalArrangement = Arrangement.spacedBy(
                                AppTheme.paddings.padding4
                            )
                        ) {
                            item.cells.forEach { cell ->
                                Text(
                                    text = cell,
                                    style = AppTheme.typography.bodyLarge,
                                    color = AppTheme.colors.onBackground,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }

                    is HtmlBlock.Image -> {}
                }
            }
        }
    }
}