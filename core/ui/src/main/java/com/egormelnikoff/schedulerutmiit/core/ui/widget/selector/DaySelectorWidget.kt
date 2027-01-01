package com.egormelnikoff.schedulerutmiit.core.ui.widget.selector

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import com.egormelnikoff.schedulerutmiit.core.common.extension.getFirstDayOfWeek
import com.egormelnikoff.schedulerutmiit.core.ui.R
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppChipStyle
import com.egormelnikoff.schedulerutmiit.core.ui.components.chip.AppFilterChip
import com.egormelnikoff.schedulerutmiit.core.ui.containers.island.AppIsland
import com.egormelnikoff.schedulerutmiit.core.ui.theme.AppTheme
import java.time.LocalDate
import java.time.format.TextStyle

@Composable
fun DaySelector(
    dateEvent: LocalDate?,
    onSelectDateEvent: (LocalDate) -> Unit,
    focusManager: FocusManager
) {
    val firstDayOfWeek = remember {
        LocalDate.now().getFirstDayOfWeek()
    }

    AppIsland(
        title = stringResource(R.string.ui_day_of_week),
        shape = AppTheme.shapes.none,
        backgroundColor = Color.Unspecified
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(AppTheme.paddings.padding2)
        ) {
            stringArrayResource(R.array.ui_days_of_week).forEachIndexed { index, _ ->
                val currentDate = firstDayOfWeek.plusDays(index.toLong())
                AppFilterChip(
                    title = currentDate.dayOfWeek.getDisplayName(
                        TextStyle.SHORT,
                        LocalLocale.current.platformLocale
                    ) ?: stringResource(R.string.ui_not_specified),
                    imageVector = null,
                    style = AppChipStyle.ON_SURFACE,
                    selected = currentDate.dayOfWeek == dateEvent?.dayOfWeek,
                    onClick = {
                        onSelectDateEvent(currentDate)
                        focusManager.clearFocus()
                    }
                )
            }
        }
    }
}