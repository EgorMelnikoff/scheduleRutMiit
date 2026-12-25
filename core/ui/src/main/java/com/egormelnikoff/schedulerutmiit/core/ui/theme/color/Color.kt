package com.egormelnikoff.schedulerutmiit.core.ui.theme.color

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.SpringSpec
import androidx.compose.ui.graphics.Color

val fakeWhite = Color(0xFFf2f2f2)
val fakeBlack = Color(0xFF0d0d0d)
val White = Color(0xFFFFFFFF)
val Black = Color(0xFF000000)

val Grey = Color(0xFF595959)
val LightGrey = Color(0xFFc4c4c4)

val Floor0Light = Color(0xFFededed)
val Floor1Light = Color(0xFFffffff)
val Floor2Light = Color(0xFFf0f0f0)
val Floor3Light = Color(0xFFdedede)

val Floor0Dark = Color(0xFF111111)
val Floor1Dark = Color(0xFF212121)
val Floor2Dark = Color(0xFF2e2e2e)
val Floor3Dark = Color(0xFF242424)

val Red = Color(0xFFcc584c)
val Orange = Color(0xFFe78450)
val Yellow = Color(0xFFd0a844)
val Green = Color(0xFF3e9682)
val LightBlue = Color(0xFF3c98c4)
val Blue = Color(0xFF4f74e0)
val Violet = Color(0xFF9848c2)
val Pink = Color(0xFFdc53c1)

val colors = mapOf(
    0 to LightGrey,
    4 to Green,
    2 to Orange,
    6 to Blue,
    1 to Red,
    7 to Violet,
    3 to Yellow,
    8 to Pink,
    5 to LightBlue
)

fun Int?.getColorByIndex(
    defaultColor: Color = Color.Unspecified
): Color {
    if (this == 0 || this == null) return defaultColor
    return colors[this] ?: Color.Unspecified
}

val animation: SpringSpec<Color> = SpringSpec(stiffness = Spring.StiffnessMedium)

val defaultTheme = Theme(
    animation = animation,
    light = createLightColorTheme(primaryColor = Blue),
    dark = createDarkColorTheme(primaryColor = Blue)
)

val themes = mapOf(
    0 to defaultTheme,
    1 to createColorTheme(Red),
    2 to createColorTheme(Orange),
    3 to createColorTheme(Yellow),
    4 to createColorTheme(Green),
    5 to createColorTheme(LightBlue),
    6 to createColorTheme(Blue),
    7 to createColorTheme(Violet),
    8 to createColorTheme(Pink)
)