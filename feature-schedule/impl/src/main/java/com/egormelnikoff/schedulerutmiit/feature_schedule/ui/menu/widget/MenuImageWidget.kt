package com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.widget

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.egormelnikoff.schedulerutmiit.core.ui.components.SpacerHeight
import com.egormelnikoff.schedulerutmiit.core.ui.components.ui_event.resolve
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.menu.model.ImageVo
import com.egormelnikoff.schedulerutmiit.feature_schedule.ui.utils.DayPeriod

internal fun LazyListScope.menuImageWidget(
    image: ImageVo
) {
    item {
        AppIsland(
            modifier = Modifier.fillMaxWidth(),
            backgroundColor = AppTheme.colors.surface,
            shape = AppTheme.shapes.large
        ) {
            Box {
                Image(
                    modifier = Modifier
                        .fillMaxSize()
                        .height(140.dp)
                        .clip(AppTheme.shapes.large),
                    painter = when (image.dayPeriod) {
                        DayPeriod.MORNING -> AppTheme.images.miitDay
                        DayPeriod.DAY -> AppTheme.images.miitDay
                        DayPeriod.EVENING -> AppTheme.images.miitEvening
                        DayPeriod.NIGHT -> AppTheme.images.miitNight
                    },
                    contentScale = ContentScale.Crop,
                    contentDescription = null,
                )

                Column(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(
                        AppTheme.paddings.padding12
                    ),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = image.title.resolve() + "!",
                        style = AppTheme.typography.titleMedium,
                        color = AppTheme.semanticColors.onSuccess
                    )

                    image.subtitle?.let { subtitle ->
                        SpacerHeight(AppTheme.paddings.padding4)
                        Text(
                            text = subtitle.resolve(),
                            style = AppTheme.typography.bodyMedium,
                            color = AppTheme.semanticColors.onSuccess,
                        )
                    }
                }

            }
        }

    }
}