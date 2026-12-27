package com.android.purebilibili.feature.home.components.cards

/**
 * Shared metrics for every side-by-side video row
 * (partition, related, space contributions, personal lists).
 *
 * Transparent video rows cap their cover width at 140dp. Narrow windows can shrink it,
 * and text can grow independently of the cover.
 */
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal const val HORIZONTAL_VIDEO_CARD_COVER_ASPECT_RATIO = 16f / 9f
internal const val HORIZONTAL_VIDEO_CARD_COVER_WIDTH_DP = 140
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
internal const val HORIZONTAL_VIDEO_CARD_COVER_ASPECT_RATIO =
    com.android.purebilibili.core.ui.DEFAULT_VIDEO_CARD_COVER_ASPECT_RATIO
internal const val HORIZONTAL_VIDEO_CARD_COVER_WIDTH_DP = 140
internal const val HORIZONTAL_PLAIN_COVER_MAX_HEIGHT_DP = 92f
internal const val HORIZONTAL_CARD_COVER_MAX_HEIGHT_DP = 138f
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
internal const val WIDE_LIST_COVER_MAX_WIDTH_DP = 220f
internal const val HORIZONTAL_VIDEO_CARD_COVER_INFO_GAP_DP = 10
internal const val HORIZONTAL_VIDEO_CARD_MIN_HEIGHT_DP = 90f
internal const val HORIZONTAL_VIDEO_CARD_INFO_PADDING_DP = 8
internal const val HORIZONTAL_VIDEO_CARD_INFO_SPACING_DP = 4
internal const val HORIZONTAL_VIDEO_CARD_VERTICAL_PADDING_DP = 5
internal const val HORIZONTAL_VIDEO_CARD_ACTION_INSET_DP = 4
internal const val HORIZONTAL_VIDEO_STAT_ROW_SPACING_DP = 8
internal const val HORIZONTAL_VIDEO_STAT_WRAP_SPACING_DP = 2
internal const val HORIZONTAL_VIDEO_STAT_ICON_SIZE_DP = 13
internal const val HORIZONTAL_VIDEO_STAT_ICON_TEXT_GAP_DP = 2

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/** 横卡封面在手机上按行宽分配，大屏上停止放大，为列表密度和信息区保留空间。 */
internal fun resolveHorizontalVideoCoverWidthDp(availableWidthDp: Float): Float {
    val fraction = 0.55f - 0.10f * ((availableWidthDp - 320f) / 160f).coerceIn(0f, 1f)
    return minOf(availableWidthDp * fraction, WIDE_LIST_COVER_MAX_WIDTH_DP)
}

/** 真实横卡与加载占位按同一可用行宽收缩，避免窄分栏加载完成后封面跳宽。 */
internal fun resolvePlainHorizontalVideoCoverWidthDp(availableWidthDp: Float): Float {
    val width = availableWidthDp.coerceAtLeast(0f)
    val fraction = 0.55f - 0.10f * ((width - 320f) / 160f).coerceIn(0f, 1f)
    return minOf(
        HORIZONTAL_VIDEO_CARD_COVER_WIDTH_DP.toFloat(),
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
/** 横卡封面在手机上按行宽分配，大屏上停止放大，同时按比例限制高度上限，避免 4:3 撑高列表行。 */
internal fun resolveHorizontalVideoCoverWidthDp(
    availableWidthDp: Float,
    coverAspectRatio: Float = HORIZONTAL_VIDEO_CARD_COVER_ASPECT_RATIO,
): Float {
    val safeRatio = coverAspectRatio.coerceAtLeast(1f)
    val fraction = 0.55f - 0.10f * ((availableWidthDp - 320f) / 160f).coerceIn(0f, 1f)
    return minOf(
        availableWidthDp * fraction,
        WIDE_LIST_COVER_MAX_WIDTH_DP,
        HORIZONTAL_CARD_COVER_MAX_HEIGHT_DP * safeRatio,
    )
}

/** 真实横卡与加载占位按同一可用行宽收缩，4:3 等较高比例按基准行高回算宽度，保持行高克制。 */
internal fun resolvePlainHorizontalVideoCoverWidthDp(
    availableWidthDp: Float,
    coverAspectRatio: Float = HORIZONTAL_VIDEO_CARD_COVER_ASPECT_RATIO,
): Float {
    val width = availableWidthDp.coerceAtLeast(0f)
    val safeRatio = coverAspectRatio.coerceAtLeast(1f)
    val fraction = 0.55f - 0.10f * ((width - 320f) / 160f).coerceIn(0f, 1f)
    return minOf(
        HORIZONTAL_VIDEO_CARD_COVER_WIDTH_DP.toFloat(),
        HORIZONTAL_PLAIN_COVER_MAX_HEIGHT_DP * safeRatio,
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
        width * fraction,
        (width - HORIZONTAL_VIDEO_CARD_COVER_INFO_GAP_DP).coerceAtLeast(0f),
    )
}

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
/** 解析横卡与叠排卡的封面比例：未显式指定时统一跟随全局视频卡片比例。 */
internal fun resolveHorizontalVideoCardAspectRatio(
    explicitAspectRatio: Float?,
    globalAspectRatio: Float,
    allowPortraitCover: Boolean = false,
): Float {
    val requested = explicitAspectRatio ?: globalAspectRatio
    return requested.takeIf {
        it.isFinite() && if (allowPortraitCover) it > 0f else it > 1f
    } ?: HORIZONTAL_VIDEO_CARD_COVER_ASPECT_RATIO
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
internal fun resolveHorizontalVideoCoverHeightDp(
    coverWidthDp: Float = HORIZONTAL_VIDEO_CARD_COVER_WIDTH_DP.toFloat(),
    coverAspectRatio: Float = HORIZONTAL_VIDEO_CARD_COVER_ASPECT_RATIO,
): Float {
    val safeRatio = coverAspectRatio.coerceAtLeast(1f)
    return coverWidthDp / safeRatio
}

internal fun resolveHorizontalVideoCardMinimumHeightDp(
    fontScale: Float,
    coverAspectRatio: Float = HORIZONTAL_VIDEO_CARD_COVER_ASPECT_RATIO,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
): Float = maxOf(
    resolveHorizontalVideoCoverHeightDp(coverAspectRatio = coverAspectRatio),
    HORIZONTAL_VIDEO_CARD_MIN_HEIGHT_DP * fontScale.coerceAtLeast(1f),
)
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
): Float {
    val safeRatio = coverAspectRatio.coerceAtLeast(1f)
    val effectiveCoverWidth = minOf(
        HORIZONTAL_VIDEO_CARD_COVER_WIDTH_DP.toFloat(),
        HORIZONTAL_PLAIN_COVER_MAX_HEIGHT_DP * safeRatio,
    )
    return maxOf(
        resolveHorizontalVideoCoverHeightDp(
            coverWidthDp = effectiveCoverWidth,
            coverAspectRatio = safeRatio,
        ),
        HORIZONTAL_VIDEO_CARD_MIN_HEIGHT_DP * fontScale.coerceAtLeast(1f),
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

@androidx.compose.runtime.Composable
internal fun horizontalVideoCardTypography() = com.android.purebilibili.core.ui.feedContentTypography(
    com.android.purebilibili.core.ui.FeedTitleHierarchy.Standard,
)
