package com.android.purebilibili.feature.video.screen

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource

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
/** 原生浮动行与列表共用同一段顶部留白，不在播放器与列表之间额外消费一段拖动。 */
internal fun visibleCommentHeaderHeightPx(
    fullHeightPx: Int,
    firstItemIndex: Int,
    firstItemOffsetPx: Int,
): Int = if (firstItemIndex > 0) 0 else
    (fullHeightPx - firstItemOffsetPx.coerceAtLeast(0)).coerceAtLeast(0)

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
/** 顶部栏保留时，标题淡出由列表实际滚动驱动。 */
internal fun LazyListState.commentTitleScrollProgress(headerHeightPx: Float): Float {
    if (headerHeightPx <= 0f) return 0f
    if (firstVisibleItemIndex > 0) return 1f
    return (firstVisibleItemScrollOffset / headerHeightPx).coerceIn(0f, 1f)
}

/** 普通视频与番剧共用标题折叠手势；排序 dock 是否保留由宿主设置决定。 */
@Composable
internal fun rememberVideoCommentHeaderScrollConnection(
    listState: LazyListState,
    collapsePx: MutableFloatState,
    maxCollapsePx: () -> Float,
    enabled: Boolean,
    pagerScrolling: () -> Boolean = { false },
    collapseOnListScroll: Boolean = false,
): NestedScrollConnection {
    val listAtTop by remember(listState) {
        derivedStateOf {
            isVideoContentCommentListAtTop(listState.firstVisibleItemIndex, listState.firstVisibleItemScrollOffset)
        }
    }
    val latestMax by rememberUpdatedState(maxCollapsePx)
    val latestPagerScrolling by rememberUpdatedState(pagerScrolling)
    var wasAtTop by remember(listState) { mutableStateOf(listAtTop) }
    LaunchedEffect(listState, enabled, listAtTop, maxCollapsePx()) {
        collapsePx.floatValue = resolveVideoContentTabBarCollapsePxWhenListLeavesTop(
            collapsePx = collapsePx.floatValue,
            maxCollapsePx = latestMax(),
            listAtTop = listAtTop,
            enabled = enabled,
            returningToTop = listAtTop && !wasAtTop,
        )
        wasAtTop = listAtTop
    }
    return remember(listState, collapsePx, enabled, listAtTop, collapseOnListScroll) {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                if (enabled && collapseOnListScroll && available.y < 0f && listState.canScrollForward) {
                    return Offset.Zero
                }
                val update = reduceVideoContentTabBarCollapseOnPreScroll(
                    collapsePx.floatValue, latestMax(), available.y, listAtTop,
                    enabled && !latestPagerScrolling(),
                ) ?: return Offset.Zero
                collapsePx.floatValue = update.nextCollapsePx
                return Offset(0f, update.consumedY)
            }

            override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
                val update = reduceVideoContentTabBarCollapseOnPostScroll(
                    collapsePx.floatValue, latestMax(), available.y, listAtTop,
                    enabled && !latestPagerScrolling(),
                ) ?: return Offset.Zero
                collapsePx.floatValue = update.nextCollapsePx
                return Offset(0f, update.consumedY)
            }
        }
    }
}
