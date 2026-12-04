package com.egormelnikoff.schedulerutmiit.core.ui.containers.scaffold

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@Composable
fun AppScaffold(
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues? = null,
    snackbar: @Composable () -> Unit = { },
    header: @Composable (() -> Unit)? = null,
    footer: @Composable (() -> Unit)? = null,
    content: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .imePadding(),
        topBar = {
            header?.invoke()
        },
        containerColor = AppTheme.colors.background,
        bottomBar = {
            Box(
                modifier = Modifier
                    .background(
                        color = AppTheme.colors.surface,
                        shape = RoundedCornerShape(
                            topStart = AppTheme.radius.radius20,
                            topEnd = AppTheme.radius.radius20
                        ),
                    )
                    .navigationBarsPadding()
                    .imePadding()
                    .padding(
                        top = AppTheme.paddings.padding8,
                        bottom = AppTheme.paddings.padding8
                    )
            ) {
                footer?.invoke()
            }
        }
    ) { scaffoldPadding ->
        val padding8 = AppTheme.paddings.padding8
        val padding16 = AppTheme.paddings.padding16

        val paddingValues = remember(
            contentPadding,
            scaffoldPadding,
        ) {
            PaddingValues(
                top = if (header != null || contentPadding == null) {
                    scaffoldPadding.calculateTopPadding()
                } else {
                    contentPadding.calculateTopPadding() + padding8
                },
                bottom = if (footer != null || contentPadding == null) {
                    scaffoldPadding.calculateBottomPadding() + padding8
                } else {
                    contentPadding.calculateBottomPadding() + padding8
                },
                start = padding16,
                end = padding16
            )
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(AppTheme.colors.background)
        ) {
            content(paddingValues)

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        top = paddingValues.calculateTopPadding() + AppTheme.paddings.padding12
                    ),
                contentAlignment = Alignment.TopCenter
            ) {
                snackbar.invoke()
            }
        }
    }
}