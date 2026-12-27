package com.android.purebilibili.feature.live

import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow

internal const val LIVE_GRID_LOAD_MORE_KEY = "live_grid_load_more"

@Composable
internal fun LiveGridPagination(
    grid: LazyGridState,
    enabled: Boolean,
    nextPage: Int,
    onLoadMore: () -> Unit,
) {
    val loadMore by rememberUpdatedState(onLoadMore)
    LaunchedEffect(grid, nextPage, enabled) {
        if (!enabled) return@LaunchedEffect
        snapshotFlow {
            val layout = grid.layoutInfo
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            layout.visibleItemsInfo.any {
                it.key == LIVE_GRID_LOAD_MORE_KEY &&
                    it.offset.y < layout.viewportEndOffset &&
                    it.offset.y + it.size.height > layout.viewportStartOffset
            }
=======
            val last = layout.visibleItemsInfo.lastOrNull { it.offset.y < layout.viewportEndOffset }
            last != null && last.index >= layout.totalItemsCount - 4
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            val last = layout.visibleItemsInfo.lastOrNull { it.offset.y < layout.viewportEndOffset }
            last != null && last.index >= layout.totalItemsCount - 4
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            val last = layout.visibleItemsInfo.lastOrNull { it.offset.y < layout.viewportEndOffset }
            last != null && last.index >= layout.totalItemsCount - 4
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            val last = layout.visibleItemsInfo.lastOrNull { it.offset.y < layout.viewportEndOffset }
            last != null && last.index >= layout.totalItemsCount - 4
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            val last = layout.visibleItemsInfo.lastOrNull { it.offset.y < layout.viewportEndOffset }
            last != null && last.index >= layout.totalItemsCount - 4
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            val last = layout.visibleItemsInfo.lastOrNull { it.offset.y < layout.viewportEndOffset }
            last != null && last.index >= layout.totalItemsCount - 4
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }.collect { visible ->
            if (visible) loadMore()
        }
    }
}
