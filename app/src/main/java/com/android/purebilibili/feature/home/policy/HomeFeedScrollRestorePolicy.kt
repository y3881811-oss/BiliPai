package com.android.purebilibili.feature.home.policy

import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.feature.home.HomeCategory
import com.android.purebilibili.feature.home.PopularSubCategory

/**
 * Snapshot of the active home feed scroll so secondary routes (UP space, etc.)
 * can restore the exact viewport after return.
 */
internal data class HomeFeedScrollAnchor(
    val category: HomeCategory,
    val popularSubCategory: PopularSubCategory,
    val firstVisibleItemIndex: Int,
    val firstVisibleItemScrollOffset: Int,
    val headerOffsetPx: Float,
    val regularGrid: Boolean = true,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val firstVisibleVideoKey: String? = null,
    val viewportWidthPx: Int = 0,
    val columns: Int = 0,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val firstVisibleVideoKey: String? = null,
    val viewportWidthPx: Int = 0,
    val columns: Int = 0,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val firstVisibleVideoKey: String? = null,
    val viewportWidthPx: Int = 0,
    val columns: Int = 0,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val firstVisibleVideoKey: String? = null,
    val viewportWidthPx: Int = 0,
    val columns: Int = 0,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val firstVisibleVideoKey: String? = null,
    val viewportWidthPx: Int = 0,
    val columns: Int = 0,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val firstVisibleVideoKey: String? = null,
    val viewportWidthPx: Int = 0,
    val columns: Int = 0,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
)

internal val HomeFeedScrollAnchorSaver: Saver<HomeFeedScrollAnchor?, Any> = listSaver(
    save = { anchor ->
        if (anchor == null) {
            listOf(false)
        } else {
            listOf(
                true,
                anchor.category.name,
                anchor.popularSubCategory.name,
                anchor.firstVisibleItemIndex,
                anchor.firstVisibleItemScrollOffset,
                anchor.headerOffsetPx,
                anchor.regularGrid,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                anchor.firstVisibleVideoKey.orEmpty(),
                anchor.viewportWidthPx,
                anchor.columns,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                anchor.firstVisibleVideoKey.orEmpty(),
                anchor.viewportWidthPx,
                anchor.columns,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                anchor.firstVisibleVideoKey.orEmpty(),
                anchor.viewportWidthPx,
                anchor.columns,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                anchor.firstVisibleVideoKey.orEmpty(),
                anchor.viewportWidthPx,
                anchor.columns,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                anchor.firstVisibleVideoKey.orEmpty(),
                anchor.viewportWidthPx,
                anchor.columns,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                anchor.firstVisibleVideoKey.orEmpty(),
                anchor.viewportWidthPx,
                anchor.columns,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            )
        }
    },
    restore = { values ->
        if (values.isEmpty() || values[0] != true) {
            null
        } else {
            HomeFeedScrollAnchor(
                category = enumValueOf(values[1] as String),
                popularSubCategory = enumValueOf(values[2] as String),
                firstVisibleItemIndex = values[3] as Int,
                firstVisibleItemScrollOffset = values[4] as Int,
                headerOffsetPx = (values[5] as Number).toFloat(),
                // Saved anchors from the row-based feed belong to its former index space.
                regularGrid = values.getOrNull(6) as? Boolean ?: false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                firstVisibleVideoKey = (values.getOrNull(7) as? String)?.takeIf { it.isNotBlank() },
                viewportWidthPx = values.getOrNull(8) as? Int ?: 0,
                columns = values.getOrNull(9) as? Int ?: 0,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                firstVisibleVideoKey = (values.getOrNull(7) as? String)?.takeIf { it.isNotBlank() },
                viewportWidthPx = values.getOrNull(8) as? Int ?: 0,
                columns = values.getOrNull(9) as? Int ?: 0,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                firstVisibleVideoKey = (values.getOrNull(7) as? String)?.takeIf { it.isNotBlank() },
                viewportWidthPx = values.getOrNull(8) as? Int ?: 0,
                columns = values.getOrNull(9) as? Int ?: 0,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                firstVisibleVideoKey = (values.getOrNull(7) as? String)?.takeIf { it.isNotBlank() },
                viewportWidthPx = values.getOrNull(8) as? Int ?: 0,
                columns = values.getOrNull(9) as? Int ?: 0,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                firstVisibleVideoKey = (values.getOrNull(7) as? String)?.takeIf { it.isNotBlank() },
                viewportWidthPx = values.getOrNull(8) as? Int ?: 0,
                columns = values.getOrNull(9) as? Int ?: 0,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                firstVisibleVideoKey = (values.getOrNull(7) as? String)?.takeIf { it.isNotBlank() },
                viewportWidthPx = values.getOrNull(8) as? Int ?: 0,
                columns = values.getOrNull(9) as? Int ?: 0,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            )
        }
    }
)

internal fun captureHomeFeedScrollAnchor(
    category: HomeCategory,
    popularSubCategory: PopularSubCategory,
    firstVisibleItemIndex: Int,
    firstVisibleItemScrollOffset: Int,
    headerOffsetPx: Float,
    regularGrid: Boolean = true,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    firstVisibleVideoKey: String? = null,
    viewportWidthPx: Int = 0,
    columns: Int = 0,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    firstVisibleVideoKey: String? = null,
    viewportWidthPx: Int = 0,
    columns: Int = 0,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    firstVisibleVideoKey: String? = null,
    viewportWidthPx: Int = 0,
    columns: Int = 0,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    firstVisibleVideoKey: String? = null,
    viewportWidthPx: Int = 0,
    columns: Int = 0,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    firstVisibleVideoKey: String? = null,
    viewportWidthPx: Int = 0,
    columns: Int = 0,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    firstVisibleVideoKey: String? = null,
    viewportWidthPx: Int = 0,
    columns: Int = 0,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
): HomeFeedScrollAnchor {
    return HomeFeedScrollAnchor(
        category = category,
        popularSubCategory = popularSubCategory,
        firstVisibleItemIndex = firstVisibleItemIndex.coerceAtLeast(0),
        firstVisibleItemScrollOffset = firstVisibleItemScrollOffset.coerceAtLeast(0),
        headerOffsetPx = headerOffsetPx,
        regularGrid = regularGrid,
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
        firstVisibleVideoKey = firstVisibleVideoKey,
        viewportWidthPx = viewportWidthPx,
        columns = columns,
    )
}

/** 有身份的卡片消失后保留列表自己的邻项锚点，不能拿旧索引覆盖新内容。 */
internal fun HomeFeedScrollAnchor.resolveReturnTarget(
    currentVideoIndex: Int?,
    currentRegularGrid: Boolean,
    currentViewportWidthPx: Int,
    currentColumns: Int,
): HomeFeedScrollAnchor? {
    if (firstVisibleVideoKey == null) return this
    if (currentVideoIndex == null) return null
    val sameLayout = regularGrid == currentRegularGrid && (columns == 0 || columns == currentColumns) &&
        (viewportWidthPx == 0 || currentViewportWidthPx == viewportWidthPx)
    return copy(
        regularGrid = currentRegularGrid,
        firstVisibleItemIndex = currentVideoIndex,
        firstVisibleItemScrollOffset = if (sameLayout) firstVisibleItemScrollOffset else 0,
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
    )
}

internal fun shouldRestoreHomeFeedScrollAnchor(
    isTopLevelActive: Boolean,
    hasSyncedPagerWithState: Boolean,
    anchor: HomeFeedScrollAnchor?
): Boolean {
    return isTopLevelActive && hasSyncedPagerWithState && anchor != null
}

internal data class HomeFeedScrollRestorePlan(
    val restoreGrid: Boolean,
    val restoreHeader: Boolean,
)

/** 顶栏和列表分别校正，避免只有顶栏漂移时重置瀑布流的各列锚点。 */
internal fun resolveHomeFeedScrollRestorePlan(
    currentIndex: Int,
    currentOffset: Int,
    currentHeaderOffsetPx: Float,
    anchor: HomeFeedScrollAnchor,
    offsetTolerancePx: Int = 1,
    headerTolerancePx: Float = 0.5f,
    currentRegularGrid: Boolean = true,
): HomeFeedScrollRestorePlan {
    return HomeFeedScrollRestorePlan(
        restoreGrid = currentRegularGrid == anchor.regularGrid && (
            currentIndex != anchor.firstVisibleItemIndex ||
                kotlin.math.abs(currentOffset - anchor.firstVisibleItemScrollOffset) > offsetTolerancePx
            ),
        restoreHeader = kotlin.math.abs(currentHeaderOffsetPx - anchor.headerOffsetPx) > headerTolerancePx,
    )
}

/**
 * Home feed should keep a stable bottom inset while the bottom bar may auto-hide
 * or briefly remount after secondary navigation. Changing contentPadding on every
 * visibility toggle reflows LazyGrid and reads as an automatic scroll jump.
 */
internal fun shouldReserveHomeBottomBarListPadding(
    useSideNavigation: Boolean,
    bottomBarVisibilityMode: SettingsManager.BottomBarVisibilityMode
): Boolean {
    if (useSideNavigation) return false
    return when (bottomBarVisibilityMode) {
        SettingsManager.BottomBarVisibilityMode.ALWAYS_HIDDEN -> false
        SettingsManager.BottomBarVisibilityMode.ALWAYS_VISIBLE,
        SettingsManager.BottomBarVisibilityMode.SCROLL_HIDE -> true
    }
}
