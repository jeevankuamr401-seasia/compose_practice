package com.example.tweetsDemo.ui.theme

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp


object ShapeRadius {
    val extraSmall = 4.dp
    val small = 8.dp
    val medium = 12.dp
    val large = 16.dp
    val extraLarge = 24.dp
}

data class Dimensions(
    val small: Dp,
    val medium: Dp,
    val big: Dp,
    val huge: Dp,
    val paddingEightQuarters: Dp,
    val paddingQuarter: Dp,
    val paddingHalf: Dp,
    val paddingThreeQuarters: Dp,
    val paddingNormal: Dp,
    val paddingFiveQuarters: Dp,
    val paddingSixQuarters: Dp,
    val paddingDouble: Dp,
    val paddingTenQuarters: Dp,
    val paddingElevenQuarters: Dp,
    val paddingFourteenQuarters: Dp,
    val paddingQuadruple: Dp,
    val paddingTwentyQuarters: Dp,
    val paddingThirtyQuarters: Dp,

    val indicatorSize: Dp
)


val defaultDimensions = Dimensions(
    small = 1.dp,
    medium = 2.dp,
    big = 3.dp,
    huge = 4.dp,
    paddingEightQuarters = 1.dp,
    paddingQuarter = 2.dp,
    paddingHalf = 4.dp,
    paddingThreeQuarters = 6.dp,
    paddingNormal = 8.dp,
    paddingFiveQuarters = 10.dp,
    paddingSixQuarters = 12.dp,
    paddingDouble = 16.dp,
    paddingTenQuarters = 20.dp,
    paddingElevenQuarters = 22.dp,
    paddingFourteenQuarters = 28.dp,
    paddingTwentyQuarters = 40.dp,
    paddingQuadruple = 32.dp,
    paddingThirtyQuarters = 60.dp,
    indicatorSize = 15.dp
)
