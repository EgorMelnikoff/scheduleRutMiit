package com.egormelnikoff.schedulerutmiit.depts.ui.detail.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.egormelnikoff.schedulerutmiit.core.network.endpoint.Endpoints.personImageUrl
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.AppCell
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.CenterContent
import com.egormelnikoff.schedulerutmiit.core.ui.components.cell.TextBlock
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.core.ui.screen.image_viewer.widget.AsyncImage
import com.egormelnikoff.schedulerutmiit.depts.R
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.DeptDetailAction
import com.egormelnikoff.schedulerutmiit.depts.ui.detail.model.LeaderVo

@Composable
internal fun DeptDetailLeaderWidget(
    leader: LeaderVo,
    onAction: (DeptDetailAction) -> Unit
) {
    val painter = rememberAsyncImagePainter(leader.picUrl)

    AppIsland(
        backgroundColor = AppTheme.colors.surface,
        shape = AppTheme.shapes.large,
        content = {
            AppCell(
                start = {
                    AsyncImage(
                        painter = painter,
                        imageTitle = leader.fio,
                        imageSize = 36.dp,
                    )
                },
                center = {
                    CenterContent(
                        title = {
                            TextBlock(
                                text = stringResource(R.string.depts_leader),
                                typography = AppTheme.typography.bodyMedium,
                                color = AppTheme.colors.onPrimaryContainer,
                            )

                        },
                        subtitle = {
                            TextBlock(
                                text = leader.fio,
                                maxLines = 2
                            )
                        }
                    )
                },
                onClick = {
                    onAction(DeptDetailAction.OnPersonClicked(leader.id))
                }
            )
        }
    )
}