package com.egormelnikoff.schedulerutmiit.core.ui.theme.color

import androidx.compose.animation.core.SpringSpec
import androidx.compose.ui.graphics.Color

data class Theme(
    val animation: SpringSpec<Color>,
    val light: ColorTheme,
    val dark: ColorTheme
)

data class ColorTheme(
    val primary: Color,
    val onPrimary: Color,
    val floor0: Color,
    val onFloor0: Color,
    val floor1: Color,
    val onFloor1: Color,
    val floor2: Color,
    val onFloor2: Color,
    val floor3: Color,
    val onFloor3: Color,
    val error: Color,
    val onError: Color,
    val warning: Color,
    val onWarning: Color,
    val success: Color,
    val onSuccess: Color,
    val outline: Color
)

internal fun createColorTheme(primaryColor: Color) = Theme(
    animation = animation,
    light = createLightColorTheme(primaryColor = primaryColor),
    dark = createDarkColorTheme(primaryColor = primaryColor)
)

fun createLightColorTheme(
    primaryColor: Color,
    floor0Color: Color = Floor0Light,
    floor1Color: Color = Floor1Light,
    floor2Color: Color = Floor2Light,
    floor3Color: Color = Floor3Light
) = ColorTheme(
    primary = primaryColor,
    onPrimary = White,
    floor0 = floor0Color,
    onFloor0 = fakeBlack,
    floor1 = floor1Color,
    onFloor1 = Grey,
    floor2 = floor2Color,
    onFloor2 = Grey,
    floor3 = floor3Color,
    onFloor3 = Grey,
    error = Red,
    onError = White,
    warning = Yellow,
    onWarning = Black,
    success = Green,
    onSuccess = White,
    outline = LightGrey.copy(alpha = 0.7f)
)

fun createDarkColorTheme(
    primaryColor: Color,
    floor0Color: Color = Floor0Dark,
    floor1Color: Color = Floor1Dark,
    floor2Color: Color = Floor2Dark
) = ColorTheme(
    primary = primaryColor,
    onPrimary = White,
    floor0 = floor0Color,
    onFloor0 = fakeWhite,
    floor1 = floor1Color,
    onFloor1 = LightGrey,
    floor2 = floor2Color,
    onFloor2 = LightGrey,
    floor3 = Floor3Dark,
    onFloor3 = LightGrey,
    error = Red,
    onError = White,
    warning = Yellow,
    onWarning = Black,
    success = Green,
    onSuccess = White,
    outline = LightGrey.copy(alpha = 0.5f)
)

fun createAmoledColorTheme(primaryColor: Color) = createDarkColorTheme(
    primaryColor = primaryColor,
    floor0Color = Black,
    floor1Color = Floor0Dark,
    floor2Color = fakeBlack
)
