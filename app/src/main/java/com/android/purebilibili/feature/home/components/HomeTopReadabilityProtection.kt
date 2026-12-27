package com.android.purebilibili.feature.home.components

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.blur.ProgressiveBlur

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/** 非玻璃渐进顶栏使用轻量连续遮罩，分类区域柔和加强，尾部平滑归零。 */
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
internal const val HOME_TOP_PROGRESSIVE_SCRIM_BASE_ALPHA = 0.52f
internal const val HOME_TOP_PROGRESSIVE_SCRIM_TOP_EDGE_ALPHA = 0.84f
internal const val HOME_TOP_PROGRESSIVE_SCRIM_TAB_PEAK_ALPHA = 0.64f

/**
 * 非玻璃渐进顶栏连续可读性遮罩：
 * - 顶部状态栏边缘柔和加强至 [HOME_TOP_PROGRESSIVE_SCRIM_TOP_EDGE_ALPHA]，防止封面穿透干扰时间与图标；
 * - 分类标签区域按 [tabVisibility] 柔和增强至 [HOME_TOP_PROGRESSIVE_SCRIM_TAB_PEAK_ALPHA]，保障未选中标签可读；
 * - 底部尾部按 S 曲线平滑归零，无生硬折线。
 */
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
internal fun homeTopReadabilityStops(
    contentBottom: Float,
    tabTop: Float,
    tabBottom: Float,
    fadeBottom: Float,
    transition: Float,
    baseAlpha: Float,
    tabVisibility: Float,
): List<Pair<Float, Float>> {
    val end = fadeBottom.coerceAtLeast(1f)
    val contentEnd = contentBottom.coerceIn(0f, end)
    val top = tabTop.coerceIn(0f, contentEnd)
    val bottom = tabBottom.coerceIn(top, contentEnd)
    val edge = transition.coerceAtLeast(1f)
    val base = baseAlpha.coerceIn(0f, 1f)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val peak = maxOf(base, 0.32f * tabVisibility.coerceIn(0f, 1f))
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
    val revealScale = (base / HOME_TOP_PROGRESSIVE_SCRIM_BASE_ALPHA).coerceIn(0f, 1f)
    val topEdgeAlpha = maxOf(base, HOME_TOP_PROGRESSIVE_SCRIM_TOP_EDGE_ALPHA * revealScale)
    val topEdgeFadeEnd = (contentEnd * 0.42f).coerceAtLeast(edge).coerceAtMost(contentEnd.coerceAtLeast(1f))
    val peak = maxOf(base, HOME_TOP_PROGRESSIVE_SCRIM_TAB_PEAK_ALPHA * revealScale * tabVisibility.coerceIn(0f, 1f))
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
    val hasTabs = bottom > top && tabVisibility > 0f
    val tabCenter = (top + bottom) / 2f
    val tabFadeStart = (top - edge).coerceAtLeast(0f)
    val tabFadeEnd = if (bottom >= contentEnd - 1f) end else (bottom + edge).coerceAtMost(end)
    fun smoothWeight(value: Float): Float {
        val t = value.coerceIn(0f, 1f)
        return t * t * (3f - 2f * t)
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // 增加曲线采样，避免线性渐变在分类上下沿形成明显折线和整条深色平台。
    val positions = (listOf(
        0f, tabFadeStart, top, tabCenter, bottom,
=======
    // 增加曲线采样，避免线性渐变在状态栏及分类上下沿形成明显折线和整条硬色带。
    val positions = (listOf(
        0f, topEdgeFadeEnd, tabFadeStart, top, tabCenter, bottom,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    // 增加曲线采样，避免线性渐变在状态栏及分类上下沿形成明显折线和整条硬色带。
    val positions = (listOf(
        0f, topEdgeFadeEnd, tabFadeStart, top, tabCenter, bottom,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    // 增加曲线采样，避免线性渐变在状态栏及分类上下沿形成明显折线和整条硬色带。
    val positions = (listOf(
        0f, topEdgeFadeEnd, tabFadeStart, top, tabCenter, bottom,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    // 增加曲线采样，避免线性渐变在状态栏及分类上下沿形成明显折线和整条硬色带。
    val positions = (listOf(
        0f, topEdgeFadeEnd, tabFadeStart, top, tabCenter, bottom,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    // 增加曲线采样，避免线性渐变在状态栏及分类上下沿形成明显折线和整条硬色带。
    val positions = (listOf(
        0f, topEdgeFadeEnd, tabFadeStart, top, tabCenter, bottom,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    // 增加曲线采样，避免线性渐变在状态栏及分类上下沿形成明显折线和整条硬色带。
    val positions = (listOf(
        0f, topEdgeFadeEnd, tabFadeStart, top, tabCenter, bottom,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        (bottom + edge).coerceAtMost(end), contentEnd,
        contentEnd + (end - contentEnd) * 0.5f, end,
    ) + (0..32).map { end * it / 32f }).distinct().sorted()
    return positions.map { y ->
        val baseWeight = if (y <= contentEnd) 1f else {
            smoothWeight((end - y) / (end - contentEnd).coerceAtLeast(1f))
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        val topEdgeWeight = if (y >= topEdgeFadeEnd) 0f else {
            smoothWeight((topEdgeFadeEnd - y) / topEdgeFadeEnd.coerceAtLeast(1f))
        }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        val topEdgeWeight = if (y >= topEdgeFadeEnd) 0f else {
            smoothWeight((topEdgeFadeEnd - y) / topEdgeFadeEnd.coerceAtLeast(1f))
        }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        val topEdgeWeight = if (y >= topEdgeFadeEnd) 0f else {
            smoothWeight((topEdgeFadeEnd - y) / topEdgeFadeEnd.coerceAtLeast(1f))
        }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val topEdgeWeight = if (y >= topEdgeFadeEnd) 0f else {
            smoothWeight((topEdgeFadeEnd - y) / topEdgeFadeEnd.coerceAtLeast(1f))
        }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val topEdgeWeight = if (y >= topEdgeFadeEnd) 0f else {
            smoothWeight((topEdgeFadeEnd - y) / topEdgeFadeEnd.coerceAtLeast(1f))
        }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val topEdgeWeight = if (y >= topEdgeFadeEnd) 0f else {
            smoothWeight((topEdgeFadeEnd - y) / topEdgeFadeEnd.coerceAtLeast(1f))
        }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val tabWeight = when {
            !hasTabs -> 0f
            y <= tabCenter -> smoothWeight((y - tabFadeStart) / (tabCenter - tabFadeStart).coerceAtLeast(1f))
            else -> smoothWeight((tabFadeEnd - y) / (tabFadeEnd - tabCenter).coerceAtLeast(1f))
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        y / end to (base + (peak - base) * tabWeight) * baseWeight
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
        val regionAlpha = maxOf(
            base + (topEdgeAlpha - base) * topEdgeWeight,
            base + (peak - base) * tabWeight,
        )
        y / end to (regionAlpha * baseWeight).coerceIn(0f, 1f)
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
    }
}

internal fun Modifier.homeTopReadabilityProtection(
    color: Color,
    contentBottom: Dp,
    tabTop: Dp,
    tabBottom: Dp,
    baseAlpha: Float,
    tabVisibility: Float,
): Modifier = drawWithCache {
    val stops = homeTopReadabilityStops(
        contentBottom = contentBottom.toPx(),
        tabTop = tabTop.toPx(),
        tabBottom = tabBottom.toPx(),
        fadeBottom = size.height,
        transition = 16.dp.toPx(),
        baseAlpha = baseAlpha,
        tabVisibility = tabVisibility,
    )
    val brush = Brush.verticalGradient(
        colorStops = stops.map { (position, alpha) -> position to color.copy(alpha = alpha) }.toTypedArray(),
        endY = size.height,
    )
    onDrawBehind { drawRect(brush) }
}

/** 仅供首页非玻璃连续顶栏使用，连续衰减并在控件底部之前归零。 */
internal fun homeTopReadabilityBlurGradient(
    gradient: ProgressiveBlur,
    contentBottomFraction: Float,
): ProgressiveBlur {
    // 分类文字由独立保护层保证对比度，不能把满强度模糊平台推到分类栏底部。
    // 保留较短的用户覆盖范围；绘制层额外的渐隐高度不应把模糊带进首排封面。
    val end = minOf(gradient.endFraction, contentBottomFraction).coerceIn(0.01f, 1f)
    val start = gradient.startFraction.coerceIn(0f, end - 0.01f)
    return gradient.copy(startFraction = start, endFraction = end)
}
