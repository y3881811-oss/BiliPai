package com.android.purebilibili.feature.home

import androidx.compose.runtime.*
import com.android.purebilibili.feature.home.policy.*
import kotlinx.coroutines.yield

@Composable
internal fun HomeFeedReturnEffects(
    state: HomeReturnState,
    pagerCoordinator: HomePagerCoordinator,
    headerScrollState: HomeHeaderScrollState,
    isTopLevelActive: Boolean,
    useRegularHomeGrid: Boolean,
    currentCategory: HomeCategory,
    popularSubCategory: PopularSubCategory,
    gridStates: Map<HomeCategory, HomeFeedGridState>,
    popularGridStates: Map<PopularSubCategory, HomeFeedGridState>,
) {
    // 详情/空间等覆盖首页期间 Pager 可能受导航过渡影响；返回后必须先由业务状态重新对齐。
    // 同时冻结 feed 滚动锚点：二级页返回后 contentPadding（底栏）与列表重测可能把视口“顶”下去一段。
    LaunchedEffect(isTopLevelActive, useRegularHomeGrid) {
        if (!isTopLevelActive) {
            val gridState = if (currentCategory == HomeCategory.POPULAR) {
                popularGridStates[popularSubCategory]
            } else {
                gridStates[currentCategory]
            }
            // Video clicks freeze the anchor synchronously before navigation starts. Do not replace
            // that clean snapshot with coordinates sampled after shared-bounds has begun remeasuring.
            if (gridState != null) {
                state.freezeAnchorIfMissing(captureHomeFeedScrollAnchor(
                    category = currentCategory,
                    popularSubCategory = popularSubCategory,
                    firstVisibleItemIndex = gridState.firstVisibleItemIndex,
                    firstVisibleItemScrollOffset = gridState.firstVisibleItemScrollOffset,
                    headerOffsetPx = headerScrollState.offsetPx,
                    regularGrid = gridState.regularLayout,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                    firstVisibleVideoKey = gridState.firstVisibleVideoKey(),
                    viewportWidthPx = gridState.viewportWidthPx,
                    columns = gridState.activeColumns,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    firstVisibleVideoKey = gridState.firstVisibleVideoKey(),
                    viewportWidthPx = gridState.viewportWidthPx,
                    columns = gridState.activeColumns,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    firstVisibleVideoKey = gridState.firstVisibleVideoKey(),
                    viewportWidthPx = gridState.viewportWidthPx,
                    columns = gridState.activeColumns,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    firstVisibleVideoKey = gridState.firstVisibleVideoKey(),
                    viewportWidthPx = gridState.viewportWidthPx,
                    columns = gridState.activeColumns,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    firstVisibleVideoKey = gridState.firstVisibleVideoKey(),
                    viewportWidthPx = gridState.viewportWidthPx,
                    columns = gridState.activeColumns,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    firstVisibleVideoKey = gridState.firstVisibleVideoKey(),
                    viewportWidthPx = gridState.viewportWidthPx,
                    columns = gridState.activeColumns,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                ))
            }
            pagerCoordinator.hasSynced = false
            pagerCoordinator.lastDrivenCategory = null
            pagerCoordinator.lastDrivenEntry = null
        }
    }

    LaunchedEffect(isTopLevelActive, pagerCoordinator.hasSynced, state.pendingAnchor, useRegularHomeGrid) {
        val anchor = state.pendingAnchor
        if (
            !shouldRestoreHomeFeedScrollAnchor(
                isTopLevelActive = isTopLevelActive,
                hasSyncedPagerWithState = pagerCoordinator.hasSynced,
                anchor = anchor
            )
        ) {
            return@LaunchedEffect
        }
        val restoreAnchor = requireNotNull(anchor)
        // 等 Pager snap / 底栏 padding 落定后再校正，避免用过渡中的中间布局写回错误 offset。
        yield()
        if (state.pendingAnchor !== restoreAnchor) return@LaunchedEffect
        val gridState = if (restoreAnchor.category == HomeCategory.POPULAR) {
            popularGridStates[restoreAnchor.popularSubCategory]
        } else {
            gridStates[restoreAnchor.category]
        } ?: run {
            state.consumeAnchor(restoreAnchor)
            return@LaunchedEffect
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
        val target = restoreAnchor.resolveReturnTarget(
            currentVideoIndex = restoreAnchor.firstVisibleVideoKey?.let(gridState::indexOfVideo),
            currentRegularGrid = gridState.regularLayout,
            currentViewportWidthPx = gridState.viewportWidthPx,
            currentColumns = gridState.activeColumns,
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
        val restorePlan = resolveHomeFeedScrollRestorePlan(
            currentIndex = gridState.firstVisibleItemIndex,
            currentOffset = gridState.firstVisibleItemScrollOffset,
            currentHeaderOffsetPx = headerScrollState.offsetPx,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            anchor = restoreAnchor,
            currentRegularGrid = gridState.regularLayout,
        )
        if (restorePlan.restoreGrid) {
            gridState.scrollToItem(
                restoreAnchor.firstVisibleItemIndex,
                restoreAnchor.firstVisibleItemScrollOffset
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
            anchor = target ?: restoreAnchor,
            currentRegularGrid = gridState.regularLayout,
        )
        if (gridState.isScrollInProgress) {
            state.consumeAnchor(restoreAnchor)
            return@LaunchedEffect
        }
        if (restorePlan.restoreGrid && target != null &&
            target.firstVisibleItemIndex < gridState.totalItemsCount
        ) {
            gridState.scrollToItem(target.firstVisibleItemIndex, target.firstVisibleItemScrollOffset)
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
        if (state.pendingAnchor !== restoreAnchor) return@LaunchedEffect
        if (restorePlan.restoreHeader) {
            headerScrollState.setOffsetImmediately(restoreAnchor.headerOffsetPx)
        }
        state.consumeAnchor(restoreAnchor)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        com.android.purebilibili.core.performance.PerformanceCapture.recordDataEvent("home", "viewport_restored")
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        com.android.purebilibili.core.performance.PerformanceCapture.recordDataEvent("home", "viewport_restored")
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        com.android.purebilibili.core.performance.PerformanceCapture.recordDataEvent("home", "viewport_restored")
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        com.android.purebilibili.core.performance.PerformanceCapture.recordDataEvent("home", "viewport_restored")
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        com.android.purebilibili.core.performance.PerformanceCapture.recordDataEvent("home", "viewport_restored")
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        com.android.purebilibili.core.performance.PerformanceCapture.recordDataEvent("home", "viewport_restored")
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
}
