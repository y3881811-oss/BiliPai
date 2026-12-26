package com.android.purebilibili.feature.live

import com.android.purebilibili.core.store.ContentFilterHistory
import com.android.purebilibili.core.store.ContentFilterReason
import com.android.purebilibili.core.store.ContentFilterSnapshot
import com.android.purebilibili.core.store.FilteredContentKind
import com.android.purebilibili.core.store.LiveBlockRules
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
<<<<<<< HEAD
<<<<<<< HEAD
import io.mockk.mockk
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
import org.junit.Test
import kotlin.test.assertEquals

class LiveContentFilterProjectionTest {
    private val target = LiveRoomItem(
        roomId = 1L, title = "游戏直播", cover = "cover1", uname = "宝贝小屋",
        face = "face1", online = 10, areaName = "游戏",
    )
    private val control = LiveRoomItem(
        roomId = 2L, title = "开箱", cover = "cover2", uname = "小明",
        face = "face2", online = 11, areaName = "生活",
    )

    @Test
    fun liveBlocksFollowTheContentFilterPluginSwitch() = runBlocking {
        val original = listOf(target, control)
        val raw = MutableStateFlow(
            LiveListUiState(contentItems = original, followItems = original),
        )
        val snapshots = MutableStateFlow(ContentFilterSnapshot())
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        try {
<<<<<<< HEAD
<<<<<<< HEAD
            val ui = raw.filteredLiveContent(
                context = applicationContextForTest(),
                scope = scope,
                snapshots = snapshots,
            )
=======
            val ui = raw.filteredLiveContent(scope, snapshots)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
            suspend fun waitFor(vararg ids: Long): LiveListUiState = withTimeout(5000L) {
                ui.first { state ->
                    state.contentItems.map { it.roomId } == ids.toList() &&
                        state.followItems.map { it.roomId } == ids.toList()
                }
            }

            waitFor(1L, 2L)
=======
            val ui = raw.filteredLiveContent(scope, snapshots)
            suspend fun waitForContent(ids: List<Long>): LiveListUiState = withTimeout(5000L) {
                ui.first { state -> state.contentItems.map { it.roomId } == ids }
            }

            waitForContent(listOf(1L, 2L))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
            snapshots.value = ContentFilterSnapshot(
                liveBlocks = LiveBlockRules(upNames = setOf("宝贝")),
            )
            // 插件未启用时，直播标题/主播名名单不生效。
<<<<<<< HEAD
            assertEquals(original, waitFor(1L, 2L).contentItems)
=======
            assertEquals(original, waitForContent(listOf(1L, 2L)).contentItems)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b

            snapshots.value = ContentFilterSnapshot(
                keywordFilteringEnabled = true,
                liveBlocks = LiveBlockRules(upNames = setOf("宝贝")),
            )
<<<<<<< HEAD
            waitFor(2L)
=======
            val filteredState = waitForContent(listOf(2L))
            // 关注列表整体豁免，不因主播名规则被清空。
            assertEquals(original, filteredState.followItems)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
            val hit = ContentFilterHistory.snapshot(FilteredContentKind.LIVE).first { it.id == target.roomId.toString() }
            assertEquals(ContentFilterReason.LIVE_UP_NAME, hit.reason)
            assertEquals("宝贝", hit.matchedRule)
        } finally {
            scope.cancel()
            ContentFilterHistory.clear(FilteredContentKind.LIVE)
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
    private fun applicationContextForTest(): android.content.Context = mockk()
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
    @Test
    fun liveAreaBlocksFilterMatchingRoomsAndRecordHistory() = runBlocking {
        val original = listOf(target, control)
        val raw = MutableStateFlow(
            LiveListUiState(contentItems = original, followItems = original),
        )
        val snapshots = MutableStateFlow(ContentFilterSnapshot())
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        try {
            val ui = raw.filteredLiveContent(scope, snapshots)
<<<<<<< HEAD
            suspend fun waitFor(vararg ids: Long): LiveListUiState = withTimeout(5000L) {
                ui.first { state ->
                    state.contentItems.map { it.roomId } == ids.toList() &&
                        state.followItems.map { it.roomId } == ids.toList()
                }
            }

            waitFor(1L, 2L)
            snapshots.value = ContentFilterSnapshot(
                liveBlocks = LiveBlockRules(areas = setOf("游戏")),
            )
            assertEquals(original, waitFor(1L, 2L).contentItems)
=======
            suspend fun waitForContent(ids: List<Long>): LiveListUiState = withTimeout(5000L) {
                ui.first { state -> state.contentItems.map { it.roomId } == ids }
            }

            waitForContent(listOf(1L, 2L))
            snapshots.value = ContentFilterSnapshot(
                liveBlocks = LiveBlockRules(areas = setOf("游戏")),
            )
            assertEquals(original, waitForContent(listOf(1L, 2L)).contentItems)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b

            snapshots.value = ContentFilterSnapshot(
                keywordFilteringEnabled = true,
                liveBlocks = LiveBlockRules(areas = setOf("游戏")),
            )
<<<<<<< HEAD
            waitFor(2L)
=======
            val areaFilteredState = waitForContent(listOf(2L))
            // 分区规则同样不作用于关注列表。
            assertEquals(original, areaFilteredState.followItems)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
            val hit = ContentFilterHistory.snapshot(FilteredContentKind.LIVE).first { it.id == target.roomId.toString() }
            assertEquals(ContentFilterReason.LIVE_AREA, hit.reason)
            assertEquals("游戏", hit.matchedRule)
        } finally {
            scope.cancel()
            ContentFilterHistory.clear(FilteredContentKind.LIVE)
        }
    }

<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    @Test
    fun followedLiveRoomsAreExemptFromLiveBlockRules() = runBlocking {
        val original = listOf(target, control)
        val raw = MutableStateFlow(
            LiveListUiState(contentItems = original, followItems = original),
        )
        val snapshots = MutableStateFlow(ContentFilterSnapshot())
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        try {
            val ui = raw.filteredLiveContent(scope, snapshots)
            val initial = withTimeout(5000L) {
                ui.first { state ->
                    state.contentItems.map { it.roomId } == listOf(1L, 2L) &&
                        state.followItems.map { it.roomId } == listOf(1L, 2L)
                }
            }
            snapshots.value = ContentFilterSnapshot(
                keywordFilteringEnabled = true,
                liveBlocks = LiveBlockRules(areas = setOf("游戏"), upNames = setOf("宝贝")),
            )
            val state = withTimeout(5000L) {
                ui.first { current ->
                    current.contentItems.map { it.roomId } == listOf(2L) &&
                        current.followItems.map { it.roomId } == listOf(1L, 2L)
                }
            }
            assertEquals(original, state.followItems)
        } finally {
            scope.cancel()
            ContentFilterHistory.clear(FilteredContentKind.LIVE)
        }
    }

    @Test
    fun liveAreaRuleCanBeIgnoredForAreaDetailPages() {
        val rules = ContentFilterSnapshot(
            keywordFilteringEnabled = true,
            liveBlocks = LiveBlockRules(areas = setOf("游戏")),
        )

        assertEquals(
            com.android.purebilibili.core.store.LiveBlockField.AREA to "游戏",
            rules.liveBlockMatch(target.title, target.uname, target.areaName),
        )
        assertEquals(
            null,
            rules.liveBlockMatch(target.title, target.uname, target.areaName, ignoreAreas = true),
        )
    }

    @Test
    fun recommendAutoBackfillRequestsMorePagesUntilTenVisibleRoomsOrCapReached() {
        val rules = ContentFilterSnapshot(
            keywordFilteringEnabled = true,
            liveBlocks = LiveBlockRules(areas = setOf("游戏")),
        )
        assertEquals(1, countVisibleLiveRecommendRooms(listOf(target, control), rules))
        assertEquals(2, countVisibleLiveRecommendRooms(listOf(target, control), null))

        assertEquals(
            true,
            shouldAutoBackfillLiveRecommend(
                isRecommendTab = true,
                visibleCount = 3,
                targetVisibleCount = LIVE_RECOMMEND_MIN_VISIBLE_ITEMS,
                hasMore = true,
                isLoading = false,
                isLoadingMore = false,
                hasError = false,
                autoBackfillPagesLoaded = 0,
            )
        )
        assertEquals(
            false,
            shouldAutoBackfillLiveRecommend(
                isRecommendTab = true,
                visibleCount = LIVE_RECOMMEND_MIN_VISIBLE_ITEMS,
                targetVisibleCount = LIVE_RECOMMEND_MIN_VISIBLE_ITEMS,
                hasMore = true,
                isLoading = false,
                isLoadingMore = false,
                hasError = false,
                autoBackfillPagesLoaded = 0,
            )
        )
        assertEquals(
            false,
            shouldAutoBackfillLiveRecommend(
                isRecommendTab = true,
                visibleCount = 3,
                targetVisibleCount = LIVE_RECOMMEND_MIN_VISIBLE_ITEMS,
                hasMore = true,
                isLoading = false,
                isLoadingMore = false,
                hasError = false,
                autoBackfillPagesLoaded = LIVE_RECOMMEND_MAX_AUTO_BACKFILL_PAGES,
            )
        )
        assertEquals(
            false,
            shouldAutoBackfillLiveRecommend(
                isRecommendTab = true,
                visibleCount = 3,
                targetVisibleCount = LIVE_RECOMMEND_MIN_VISIBLE_ITEMS,
                hasMore = true,
                isLoading = false,
                isLoadingMore = false,
                hasError = false,
                autoBackfillPagesLoaded = 1,
                lastAppendAddedRawRooms = false,
            )
        )
        assertEquals(
            false,
            shouldAutoBackfillLiveRecommend(
                isRecommendTab = false,
                visibleCount = 3,
                targetVisibleCount = LIVE_RECOMMEND_MIN_VISIBLE_ITEMS,
                hasMore = true,
                isLoading = false,
                isLoadingMore = false,
                hasError = false,
                autoBackfillPagesLoaded = 0,
            )
        )
    }

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
}
