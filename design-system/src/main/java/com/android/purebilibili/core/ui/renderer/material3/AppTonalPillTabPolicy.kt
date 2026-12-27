package com.android.purebilibili.core.ui.renderer.material3

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * PiliPlus 式 tonal 胶囊 Tab 行的几何策略。
 * 规格:secondaryContainer 胶囊、20dp 圆角、13sp 标签，
 * 可见背景与点击布局共用边界，无额外触控扩展。
 */
fun resolveTonalPillTabDefaultLabelFontSize(): TextUnit = 13.sp

fun resolveTonalPillTabCornerRadius(): Dp = 20.dp

fun resolveTonalPillTabItemHorizontalPadding(): Dp = 12.dp

fun resolveTonalPillTabDefaultHeight(): Dp = 40.dp
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

internal data class TonalPillTabLayout(
    val itemWidth: Dp,
    val contentWidth: Dp,
    val scrollable: Boolean,
)

internal fun resolveTonalPillTabLayout(
    optionCount: Int,
    maxWidth: Dp,
    containerHorizontalPadding: Dp,
    fixedItemWidth: Dp?,
    measuredItemWidths: List<Dp>,
    requestedScrollable: Boolean,
): TonalPillTabLayout {
    if (optionCount <= 0) return TonalPillTabLayout(0.dp, 0.dp, false)
    val horizontalPadding = minOf(containerHorizontalPadding, maxWidth / 2)
    val requiredItemWidth = measuredItemWidths.maxOrNull() ?: 0.dp
    val availableItemWidth = fixedItemWidth ?: if (maxWidth.value.isFinite()) {
        ((maxWidth - horizontalPadding * 2) / optionCount).coerceAtLeast(0.dp)
    } else {
        requiredItemWidth
    }
    val itemWidth = maxOf(availableItemWidth, requiredItemWidth)
    val contentWidth = itemWidth * optionCount + horizontalPadding * 2
    return TonalPillTabLayout(
        itemWidth = itemWidth,
        contentWidth = contentWidth,
        scrollable = requestedScrollable || contentWidth > maxWidth,
    )
}
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
