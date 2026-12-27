package com.android.purebilibili.feature.video.policy

import kotlin.math.abs

internal data class VideoDetailScrollUpdate(
    val nextOffsetPx: Float,
    val consumedDeltaPx: Float
)

/**
 * 上滑折叠播放器（preScroll）。
 *
 * [layoutAlreadyCollapsed]：简介阈值折叠 / 评论页紧凑播放器已把布局压扁时必须为 true。
 * 此时若仍消费 available.y，相关推荐列表会先「空滑」一整段折叠距离，
 * 体感像上滑不跟手、甚至突然被顶回去。
 */
internal fun reduceVideoDetailPreScroll(
    currentOffsetPx: Float,
    deltaPx: Float,
    minOffsetPx: Float,
    inlinePortraitScrollEnabled: Boolean,
    isPortraitFullscreen: Boolean,
    layoutAlreadyCollapsed: Boolean = false,
    minUpdateDeltaPx: Float = 0.75f,
): VideoDetailScrollUpdate? {
    if (!inlinePortraitScrollEnabled || isPortraitFullscreen) return null
    if (layoutAlreadyCollapsed) return null
    if (deltaPx >= 0f) return null
    return reduceVideoDetailScrollOffset(
        currentOffsetPx = currentOffsetPx,
        deltaPx = deltaPx,
        minOffsetPx = minOffsetPx,
        minUpdateDeltaPx = minUpdateDeltaPx
    )
}

/**
 * 下滑展开播放器（postScroll）。
 * 布局已由阈值/评论页折叠时同样不消费，把剩余滚动留给列表。
 */
internal fun reduceVideoDetailPostScroll(
    currentOffsetPx: Float,
    deltaPx: Float,
    minOffsetPx: Float,
    inlinePortraitScrollEnabled: Boolean,
    isPortraitFullscreen: Boolean,
    layoutAlreadyCollapsed: Boolean = false,
    minUpdateDeltaPx: Float = 0.75f
): VideoDetailScrollUpdate? {
    if (!inlinePortraitScrollEnabled || isPortraitFullscreen) return null
    if (layoutAlreadyCollapsed) return null
    if (deltaPx <= 0f) return null
    return reduceVideoDetailScrollOffset(
        currentOffsetPx = currentOffsetPx,
        deltaPx = deltaPx,
        minOffsetPx = minOffsetPx,
        minUpdateDeltaPx = minUpdateDeltaPx
    )
}

/** 阈值折叠或评论紧凑态下，手势折叠应让路给列表滚动。 */
internal fun shouldSkipGesturePlayerCollapseForLayout(
    compactForIntroScroll: Boolean,
    compactForCommentTab: Boolean,
    hidePausedPlayerForComments: Boolean = false,
    restoreRequested: Boolean = false,
): Boolean = compactForCommentTab && !hidePausedPlayerForComments && !restoreRequested

internal fun shouldTrackVideoDetailCollapseMotion(
    inlinePortraitScrollEnabled: Boolean,
    previousOffsetPx: Float,
    currentOffsetPx: Float,
    minMovementPx: Float = 0.75f,
): Boolean = inlinePortraitScrollEnabled &&
    previousOffsetPx.isFinite() &&
    currentOffsetPx.isFinite() &&
    abs(currentOffsetPx - previousOffsetPx) >= minMovementPx

internal fun resolveVideoDetailCollapseProgress(
    playerHeightOffsetPx: Float,
    collapseRangePx: Float,
    isPortraitFullscreen: Boolean
): Float {
    if (isPortraitFullscreen) return 0f
    if (collapseRangePx <= 0f) return 0f
    val effectiveOffset = playerHeightOffsetPx.coerceAtMost(0f)
    return (abs(effectiveOffset) / collapseRangePx).coerceIn(0f, 1f)
}

private fun reduceVideoDetailScrollOffset(
    currentOffsetPx: Float,
    deltaPx: Float,
    minOffsetPx: Float,
    maxOffsetPx: Float = 0f,
    minUpdateDeltaPx: Float
): VideoDetailScrollUpdate? {
    if (abs(deltaPx) < minUpdateDeltaPx) return null
    val nextOffset = (currentOffsetPx + deltaPx).coerceIn(minOffsetPx, maxOffsetPx)
    val consumedDelta = nextOffset - currentOffsetPx
    if (abs(consumedDelta) < minUpdateDeltaPx) return null
    return VideoDetailScrollUpdate(
        nextOffsetPx = nextOffset,
        consumedDeltaPx = consumedDelta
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

/** Only settle partial travel. A fling at either endpoint belongs to the list. */
internal fun playerCollapseSettleTarget(
    offsetPx: Float,
    rangePx: Float,
    velocityPxPerSecond: Float,
    flingThresholdPxPerSecond: Float,
): Float? {
    if (rangePx <= 0f || offsetPx >= 0f || offsetPx <= -rangePx) return null
    return when {
        velocityPxPerSecond <= -flingThresholdPxPerSecond -> -rangePx
        velocityPxPerSecond >= flingThresholdPxPerSecond -> 0f
        offsetPx <= -rangePx / 2f -> -rangePx
        else -> 0f
    }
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
