package com.android.purebilibili.feature.video.screen

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.pager.PagerState
<<<<<<< HEAD
import com.android.purebilibili.core.ui.transition.VideoCardTransitionBackgroundPhase
import kotlinx.coroutines.CancellationException

/** Click-time UI position retained while a related-detail entry covers its parent. */
internal data class VideoDetailParentUiSnapshot(
=======
import androidx.compose.runtime.snapshotFlow
import com.android.purebilibili.core.ui.transition.VideoCardTransitionBackgroundPhase
import com.android.purebilibili.data.model.response.RelatedVideo
import com.android.purebilibili.feature.common.resolveIndexedVideoLazyKey
import com.android.purebilibili.feature.video.ui.components.RELATED_VIDEO_GRID_COLUMNS
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.collect

/** 详情页主线程持有。仅最近一次点击可提交，切换媒体或离开页面后不再操作旧播放器。 */
internal class RelatedVideoNavigationCommit {
    private var pending: Any? = null

    fun prepare(commit: () -> Unit): () -> Unit {
        val request = Any()
        pending = request
        return {
            if (pending === request) {
                pending = null
                commit()
            }
        }
    }

    fun invalidate() {
        pending = null
    }
}

internal data class RelatedRowAnchor(
    val bvid: String,
    val cid: Long,
    val row: Int,
    val listIndex: Int,
    val offsetPx: Int,
) {
    fun indexAfterReorder(videos: List<RelatedVideo>): Int? {
        var closest: Int? = null
        var distance = Int.MAX_VALUE
        for ((index, video) in videos.withIndex()) {
            if (video.bvid != bvid || video.cid != cid) continue
            val currentRow = index / RELATED_VIDEO_GRID_COLUMNS
            val delta = kotlin.math.abs(currentRow - row)
            if (delta < distance) {
                closest = listIndex - row + currentRow
                distance = delta
                if (delta == 0) break
            }
        }
        return closest
    }
}

private fun captureRelatedRow(
    state: LazyListState,
    videos: List<RelatedVideo>,
    targetBvid: String,
    targetCid: Long,
): RelatedRowAnchor? {
    if (targetBvid.isBlank()) return null
    for ((index, video) in videos.withIndex()) {
        if (video.bvid != targetBvid || (targetCid > 0L && video.cid != targetCid)) continue
        val row = index / RELATED_VIDEO_GRID_COLUMNS
        val first = videos[row * RELATED_VIDEO_GRID_COLUMNS]
        val key = resolveIndexedVideoLazyKey(
            namespace = "video_related_row", index = row, bvid = first.bvid, aid = first.aid, cid = first.cid,
        )
        val item = state.layoutInfo.visibleItemsInfo.firstOrNull { it.key == key } ?: continue
        return RelatedRowAnchor(video.bvid, video.cid, row, item.index, item.offset)
    }
    return null
}

/** Click-time UI position retained while a related-detail entry covers its parent. */
internal data class VideoDetailParentUiSnapshot(
    val pausedForCollapse: Boolean?,
    val anchor: RelatedRowAnchor?,
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
    val selectedTabIndex: Int,
    val introItemIndex: Int,
    val introItemOffsetPx: Int,
    val commentItemIndex: Int,
    val commentItemOffsetPx: Int,
)

internal fun captureVideoDetailParentUiSnapshot(
<<<<<<< HEAD
=======
    pausedForCollapse: Boolean?,
    targetBvid: String,
    targetCid: Long,
    videos: List<RelatedVideo>,
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
    selectedTabIndex: Int,
    introListState: LazyListState,
    commentListState: LazyListState,
): VideoDetailParentUiSnapshot = VideoDetailParentUiSnapshot(
<<<<<<< HEAD
=======
    pausedForCollapse = pausedForCollapse,
    anchor = captureRelatedRow(introListState, videos, targetBvid, targetCid),
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
    selectedTabIndex = selectedTabIndex.coerceAtLeast(0),
    introItemIndex = introListState.firstVisibleItemIndex,
    introItemOffsetPx = introListState.firstVisibleItemScrollOffset,
    commentItemIndex = commentListState.firstVisibleItemIndex,
    commentItemOffsetPx = commentListState.firstVisibleItemScrollOffset,
)

internal suspend fun restoreVideoDetailParentUiSnapshot(
    snapshot: VideoDetailParentUiSnapshot,
    introListState: LazyListState,
    commentListState: LazyListState,
    pagerState: PagerState,
<<<<<<< HEAD
=======
    videos: List<RelatedVideo>,
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
) {
    val targetPage = snapshot.selectedTabIndex.coerceIn(0, (pagerState.pageCount - 1).coerceAtLeast(0))
    if (pagerState.isScrollInProgress || pagerState.currentPage != targetPage ||
        pagerState.currentPageOffsetFraction != 0f
    ) {
        try {
            pagerState.scrollToPage(targetPage)
        } catch (e: CancellationException) {
            throw e
        } catch (_: IllegalArgumentException) {
            // 页面数量变化时保留当前页。
        }
    }
<<<<<<< HEAD
    restoreVideoDetailListPosition(
        listState = introListState,
        itemIndex = snapshot.introItemIndex,
        itemOffsetPx = snapshot.introItemOffsetPx,
    )
=======
    val anchor = snapshot.anchor
    val target = anchor?.indexAfterReorder(videos)
    if (anchor != null && target != null && target in 0 until introListState.layoutInfo.totalItemsCount) {
        // 懒列表坐标包含行首前的可见空间，负 scrollOffset 将点击行放回原屏幕位置。
        val visible = introListState.layoutInfo.visibleItemsInfo.firstOrNull { it.index == target }
        if (visible?.offset != anchor.offsetPx || introListState.isScrollInProgress) {
            introListState.scrollToItem(target, -anchor.offsetPx)
        }
    } else {
        restoreVideoDetailListPosition(
            listState = introListState,
            itemIndex = snapshot.introItemIndex,
            itemOffsetPx = snapshot.introItemOffsetPx,
        )
    }
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
    restoreVideoDetailListPosition(
        listState = commentListState,
        itemIndex = snapshot.commentItemIndex,
        itemOffsetPx = snapshot.commentItemOffsetPx,
    )
}

<<<<<<< HEAD
=======
/** 父页被覆盖后推荐仍可能刷新。只在目标行变化时调整，用户重新接手后不再干预。 */
internal suspend fun followCoveredRelatedRow(
    anchor: RelatedRowAnchor,
    listState: LazyListState,
    videos: () -> List<RelatedVideo>,
) {
    snapshotFlow { videos() }.collect { rows ->
        val index = anchor.indexAfterReorder(rows)
        if (index == null || index < 0) return@collect
        val visible = listState.layoutInfo.visibleItemsInfo.firstOrNull { it.index == index }
        if (visible?.offset != anchor.offsetPx && listState.layoutInfo.totalItemsCount > 0) {
            listState.requestScrollToItem(index, -anchor.offsetPx)
        }
    }
}

>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
private suspend fun restoreVideoDetailListPosition(
    listState: LazyListState,
    itemIndex: Int,
    itemOffsetPx: Int,
) {
    val totalItems = listState.layoutInfo.totalItemsCount
    if (totalItems <= 0) return
    val safeIndex = itemIndex.coerceIn(0, totalItems - 1)
    val safeOffset = if (safeIndex == itemIndex) itemOffsetPx.coerceAtLeast(0) else 0
    if (!listState.isScrollInProgress && listState.firstVisibleItemIndex == safeIndex &&
        listState.firstVisibleItemScrollOffset == safeOffset
    ) return
    try {
        listState.scrollToItem(
            index = safeIndex,
            scrollOffset = safeOffset,
        )
    } catch (e: CancellationException) {
        throw e
    } catch (_: IllegalArgumentException) {
        // 列表数据变化时保留当前位置。
    }
}

/** Nested back navigation restores the parent's HELD session rather than global IDLE. */
internal fun canReleaseRelatedVideoNavigation(
    phase: VideoCardTransitionBackgroundPhase,
    gestureInProgress: Boolean,
    gestureRestoreInProgress: Boolean,
<<<<<<< HEAD
): Boolean = !gestureInProgress && !gestureRestoreInProgress &&
=======
    navigationRunning: Boolean = false,
): Boolean = !navigationRunning && !gestureInProgress && !gestureRestoreInProgress &&
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
    (phase == VideoCardTransitionBackgroundPhase.IDLE ||
        phase == VideoCardTransitionBackgroundPhase.HELD)
