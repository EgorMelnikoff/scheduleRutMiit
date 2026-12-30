package com.egormelnikoff.schedulerutmiit.core.settings.ui.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.pm.PackageInfoCompat.getLongVersionCode
import com.egormelnikoff.schedulerutmiit.core.common.consts.AppConst.DEVELOPER
import com.egormelnikoff.schedulerutmiit.core.common.consts.AppConst.DEVELOPER_EMAIL
import com.egormelnikoff.schedulerutmiit.core.common.consts.Links
import com.egormelnikoff.schedulerutmiit.core.settings.R
import com.egormelnikoff.schedulerutmiit.core.settings.ui.SettingsAction
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.bottom_sheet.AppBottomSheet
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButton
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonSize
import com.egormelnikoff.schedulerutmiit.core.ui.components.button.AppIconButtonStyle
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.CenterContent
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppAssistChip
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppChipStyle
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoModalDialog(
    updatesAvailable: Boolean,
    onAction: (SettingsAction) -> Unit
) {
    val context = LocalContext.current
    val packageInfo = context.packageManager.getPackageInfo(LocalContext.current.packageName, 0)

    AppBottomSheet(
        modifier = Modifier.padding(
            horizontal = AppTheme.paddings.padding16,
        ),
        showHandle = false,
        verticalArrangement = Arrangement.spacedBy(AppTheme.paddings.none),
        onDismiss = {
            onAction(
                SettingsAction.OnSetActiveDialog(null)
            )
        }
    ) {
        Row(
            modifier = Modifier.height(IntrinsicSize.Min),
            horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding16)
        ) {
            Icon(
                modifier = Modifier
                    .clip(CircleShape)
                    .size(84.dp),
                imageVector = AppTheme.icons.logoApp,
                contentDescription = null,
                tint = Color.Unspecified
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(
                    AppTheme.paddings.padding8,
                    Alignment.CenterVertically
                )
            ) {
                Text(
                    text = stringResource(R.string.settings_app_name),
                    style = AppTheme.typography.titleLarge,
                    color = AppTheme.colors.onBackground,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1
                )

                Row(
                    modifier = Modifier.height(IntrinsicSize.Min),
                    horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding8),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .background(
                                color = AppTheme.colors.primary,
                                shape = AppTheme.shapes.small
                            )
                            .padding(
                                horizontal = AppTheme.paddings.padding8,
                                vertical = AppTheme.paddings.padding4
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${packageInfo.versionName} (${getLongVersionCode(packageInfo)})",
                            style = AppTheme.typography.titleMedium,
                            color = AppTheme.colors.onPrimary,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    if (updatesAvailable) {
                        Icon(
                            modifier = Modifier
                                .fillMaxHeight()
                                .aspectRatio(1f)
                                .background(
                                    color = AppTheme.colors.error,
                                    shape = AppTheme.shapes.small
                                )
                                .padding(AppTheme.paddings.padding4),
                            imageVector = AppTheme.icons.error,
                            contentDescription = null,
                            tint = AppTheme.colors.onPrimary
                        )
                    }
                }
            }

            AppIconButton(
                icon = AppTheme.icons.clear,
                style = AppIconButtonStyle.SECONDARY_CONTAINER,
                size = AppIconButtonSize.MEDIUM,
                onClick = {
                    onAction(
                        SettingsAction.OnSetActiveDialog(null)
                    )
                },
            )
        }

        SpacerHeight(AppTheme.paddings.padding24)

        AppIsland(
            title = stringResource(R.string.settings_download_latest_release),
            shape = null,
            backgroundColor = Color.Unspecified
        ) {
            LazyRow(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding4)
            ) {
                item {
                    AppAssistChip(
                        imageVector = AppTheme.icons.logoGithub,
                        style = AppChipStyle.TRANSPARENT,
                        hasBorder = true,
                        title = stringResource(R.string.settings_github),
                        onClick = {
                            onAction(
                                SettingsAction.OnUrlClicked(Links.GITHUB_APP_LATEST_RELEASE)
                            )
                        }
                    )
                }

                item {
                    AppAssistChip(
                        imageVector = AppTheme.icons.logoGooglePlay,
                        style = AppChipStyle.UNSPECIFIED,
                        isUnspecifiedIconColor = true,
                        hasBorder = true,
                        title = stringResource(R.string.settings_google_play),
                        onClick = {
                            onAction(
                                SettingsAction.OnUrlClicked(Links.GOOGLE_PLAY)
                            )
                        }
                    )
                }

                item {
                    AppAssistChip(
                        imageVector = AppTheme.icons.logoRustore,
                        style = AppChipStyle.UNSPECIFIED,
                        isUnspecifiedIconColor = true,
                        hasBorder = true,
                        title = stringResource(R.string.settings_rustore),
                        onClick = {
                            onAction(
                                SettingsAction.OnUrlClicked(Links.RU_STORE)
                            )
                        }
                    )
                }
            }
        }

        SpacerHeight(AppTheme.paddings.padding12)

        AppIsland(
            title = stringResource(R.string.settings_contacts),
            shape = null,
            backgroundColor = Color.Unspecified
        ) {
            LazyRow(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding4)
            ) {
                item {
                    AppAssistChip(
                        imageVector = AppTheme.icons.logoTelegram,
                        style = AppChipStyle.UNSPECIFIED,
                        isUnspecifiedIconColor = true,
                        hasBorder = true,
                        title = stringResource(R.string.settings_telegram),
                        onClick = {
                            onAction(
                                SettingsAction.OnUrlClicked(Links.TG_APP_CHANNEL_URL)
                            )
                        }
                    )
                }

                item {
                    val emailString = stringResource(R.string.settings_email_subject)
                    AppAssistChip(
                        imageVector = AppTheme.icons.email,
                        style = AppChipStyle.TRANSPARENT,
                        hasBorder = true,
                        title = stringResource(R.string.settings_email),
                        onClick = {
                            onAction(
                                SettingsAction.OnEmailClicked(
                                    email = DEVELOPER_EMAIL,
                                    subject = emailString
                                )
                            )
                        }
                    )
                }
            }
        }

        SpacerHeight(AppTheme.paddings.padding20)

        AppIsland(
            backgroundColor = AppTheme.colors.surface,
        ) {
            AppCell(
                center = {
                    CenterContent(
                        title = {
                            TextBlock(
                                text = DEVELOPER
                            )
                        },
                        subtitle = {
                            TextBlock(
                                text = stringResource(R.string.settings_developer),
                                typography = AppTheme.typography.bodyMedium,
                                color = AppTheme.colors.onPrimaryContainer,
                            )
                        }
                    )
                },
                onLongClick = {
                    onAction(
                        SettingsAction.OnCopyClicked(
                            text = Links.TG_AUTHOR_CHANNEL_URL
                        )
                    )
                },
                onClick = {
                    onAction(
                        SettingsAction.OnUrlClicked(Links.TG_AUTHOR_CHANNEL_URL)
                    )
                }
            )
        }

        SpacerHeight(AppTheme.paddings.padding12)

        AppIsland(
            backgroundColor = AppTheme.colors.surface
        ) {
            AppCell(
                center = {
                    TextBlock(
                        text = stringResource(R.string.settings_privacy_policy),
                    )
                },
                onLongClick = {
                    onAction(
                        SettingsAction.OnCopyClicked(Links.PRIVACY_POLICY)
                    )
                },
                onClick = {
                    onAction(
                        SettingsAction.OnUrlClicked(Links.PRIVACY_POLICY)
                    )
                }
            )
        }
    }
}