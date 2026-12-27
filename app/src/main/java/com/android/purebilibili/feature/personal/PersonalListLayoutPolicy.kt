package com.android.purebilibili.feature.personal

import com.android.purebilibili.core.store.HomeFeedCardWidthPreset
import com.android.purebilibili.core.util.WindowWidthSizeClass
import com.android.purebilibili.feature.home.components.cards.HORIZONTAL_VIDEO_CARD_COVER_ASPECT_RATIO
import com.android.purebilibili.feature.home.components.cards.HORIZONTAL_VIDEO_CARD_COVER_WIDTH_DP
import com.android.purebilibili.feature.home.resolveHomeFeedGridColumns
import kotlin.math.ceil

/** 手机保留入口原有列数；宽屏的视频网格跟随首页卡宽，避免默认单列撑满窗口。 */
internal fun resolvePersonalListDefaultColumns(
    contentWidthDp: Int,
    compactColumns: Int,
    cardWidthPreset: HomeFeedCardWidthPreset,
    widthSizeClass: WindowWidthSizeClass,
): Int = if (widthSizeClass == WindowWidthSizeClass.Compact) compactColumns else {
    resolveHomeFeedGridColumns(
        contentWidthDp = contentWidthDp,
        displayMode = 0,
        fixedColumnCount = 0,
        cardWidthPreset = cardWidthPreset,
        widthSizeClass = widthSizeClass,
    )
}

internal const val PERSONAL_LIST_MAX_ITEM_WIDTH_DP = 480f
internal const val PERSONAL_LIST_BASE_MIN_HEIGHT_DP = 90f
/** Shared horizontal cover ratio for history and Watch Later. */
internal const val PERSONAL_LIST_HORIZONTAL_COVER_ASPECT_RATIO =
    HORIZONTAL_VIDEO_CARD_COVER_ASPECT_RATIO
internal const val PERSONAL_LIST_HORIZONTAL_COVER_WIDTH_DP = HORIZONTAL_VIDEO_CARD_COVER_WIDTH_DP
internal const val PERSONAL_LIST_POSTER_ASPECT_RATIO = 3f / 4f

/**
 * Mirrors BiliPai' max-cross-axis-extent behavior: secondary personal lists
 * add another column once the available width exceeds the 480dp item target.
 */
internal fun resolvePersonalListColumnCount(
    availableWidthDp: Float,
    horizontalSpacingDp: Float = 12f,
): Int {
    if (availableWidthDp <= 0f) return 1
    val safeSpacing = horizontalSpacingDp.coerceAtLeast(0f)
    return ceil(
        (availableWidthDp + safeSpacing) /
            (PERSONAL_LIST_MAX_ITEM_WIDTH_DP + safeSpacing)
    ).toInt().coerceAtLeast(1)
}

internal fun resolvePersonalListItemWidthDp(
    availableWidthDp: Float,
    columnCount: Int,
    horizontalSpacingDp: Float = 12f,
): Float {
    val safeColumns = columnCount.coerceAtLeast(1)
    val totalSpacing = horizontalSpacingDp.coerceAtLeast(0f) * (safeColumns - 1)
    return ((availableWidthDp - totalSpacing) / safeColumns).coerceAtLeast(0f)
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal fun resolvePersonalMediaCardMinHeightDp(fontScale: Float): Float =
    com.android.purebilibili.feature.home.components.cards.resolveHorizontalVideoCardMinimumHeightDp(fontScale)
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
internal fun resolvePersonalMediaCardMinHeightDp(
    fontScale: Float,
    coverAspectRatio: Float = PERSONAL_LIST_HORIZONTAL_COVER_ASPECT_RATIO,
): Float =
    com.android.purebilibili.feature.home.components.cards.resolveHorizontalVideoCardMinimumHeightDp(
        fontScale = fontScale,
        coverAspectRatio = coverAspectRatio,
    )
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
