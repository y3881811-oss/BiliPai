package com.android.purebilibili.feature.plugin

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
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
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.async
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runCurrent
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
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame
import kotlin.test.assertTrue
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import kotlin.test.fail
=======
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

class VideoTagFilterTest {
    private data class Video(val bvid: String, val title: String)

    @Test
    fun matchesActualTagsNotTheTitleAndPreservesSurvivorOrder() = runTest {
        val first = Video("hidden", "普通日常")
        val second = Video("visible", "广告标题但标签无关")
        val third = Video("also-visible", "普通视频")
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val filter = VideoTagFilter(loadTags = { id ->
            when (id) {
                "hidden" -> listOf("生活", "Sponsored Content")
                else -> listOf("摄影")
            }
        })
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
        val filter = VideoTagFilter(
            loadTags = { id ->
                when (id) {
                    "hidden" -> listOf("生活", "Sponsored Content")
                    else -> listOf("摄影")
                }
            },
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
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
        val blocked = mutableListOf<Pair<Video, String>>()
        val result = filter.filter(listOf(first, second, third), listOf("  sponsored  "), Video::bvid) { video, word ->
            blocked += video to word
        }
        assertEquals(listOf(second, third), result)
        assertEquals(listOf(first to "sponsored"), blocked)
    }

    @Test
    fun emptyRulesDoNotFetchAndChangingRulesUsesCachedTags() = runTest {
        var calls = 0
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val filter = VideoTagFilter(loadTags = { calls++; listOf("猫咪", "宠物") })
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
        val filter = VideoTagFilter(
            loadTags = { calls++; listOf("猫咪", "宠物") },
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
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
        val items = listOf(Video("cat", "今天"))
        assertSame(items, filter.filter(items, listOf(" "), Video::bvid))
        assertEquals(0, calls)
        assertEquals(emptyList(), filter.filter(items, listOf("猫"), Video::bvid))
        assertEquals(items, filter.filter(items, listOf("游戏"), Video::bvid))
        assertSame(items, filter.filter(items, emptyList(), Video::bvid))
        assertEquals(1, calls)
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun failedLookupKeepsVideoAndDoesNotCacheFailure() = runTest {
=======
    fun failedLookupKeepsVideoAndWaitsForPerVideoBackoff() = runTest {
        var clock = 0L
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    fun failedLookupKeepsVideoAndWaitsForPerVideoBackoff() = runTest {
        var clock = 0L
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    fun failedLookupKeepsVideoAndWaitsForPerVideoBackoff() = runTest {
        var clock = 0L
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    fun failedLookupKeepsVideoAndWaitsForPerVideoBackoff() = runTest {
        var clock = 0L
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    fun failedLookupKeepsVideoAndWaitsForPerVideoBackoff() = runTest {
        var clock = 0L
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    fun failedLookupKeepsVideoAndWaitsForPerVideoBackoff() = runTest {
        var clock = 0L
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        var calls = 0
        val failures = mutableListOf<String>()
        val filter = VideoTagFilter(
            loadTags = { if (++calls == 1) error("offline") else listOf("剧透") },
            onFailure = { id, _ -> failures += id },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        )
        val items = listOf(Video("movie", "无关标题"))
        assertEquals(items, filter.filter(items, listOf("剧透"), Video::bvid))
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
            nowMs = { clock },
            failureBaseCooldownMs = 100L,
            failureMaxCooldownMs = 100L,
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
        )
        val items = listOf(Video("movie", "无关标题"))
        assertEquals(items, filter.filter(items, listOf("剧透"), Video::bvid))
        clock = 99L
        assertEquals(items, filter.filter(items, listOf("剧透"), Video::bvid))
        assertEquals(1, calls)
        clock = 100L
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
        assertEquals(emptyList(), filter.filter(items, listOf("剧透"), Video::bvid))
        assertEquals(listOf("movie"), failures)
        assertEquals(2, calls)
    }

    @Test
    fun cachesSuccessfulEmptyTagsButNeverRequestsMissingIdentity() = runTest {
        val calls = mutableListOf<String>()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val filter = VideoTagFilter(loadTags = { calls += it; emptyList() })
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
        val filter = VideoTagFilter(
            loadTags = { calls += it; emptyList() },
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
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
        val items = listOf(Video("empty", "无标签"), Video("", "不是视频"))
        repeat(2) { assertEquals(items, filter.filter(items, listOf("游戏"), Video::bvid)) }
        assertEquals(listOf("empty"), calls)
    }

    @Test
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
    fun cachedFilterRemovesCompletedMatchesWithoutStartingNewLookups() = runTest {
        var calls = 0
        val updates = mutableListOf<String>()
        val filter = VideoTagFilter(
            loadTags = { id ->
                calls++
                if (id == "ready") listOf("屏蔽") else listOf("日常")
            },
            onCacheUpdated = { updates += it },
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
        )
        val ready = Video("ready", "标题")
        val unknown = Video("unknown", "标题")
        assertEquals(emptyList(), filter.filter(listOf(ready), listOf("屏蔽"), Video::bvid))
        assertEquals(1, calls)
        assertEquals(listOf("ready"), updates)
        assertEquals(
            listOf(unknown),
            filter.filterCached(listOf(ready, unknown), listOf("屏蔽"), Video::bvid),
        )
        assertEquals(1, calls)
    }

    @Test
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
    fun expiresTagsAndEvictsLeastRecentlyUsedVideo() = runTest {
        var clock = 0L
        val calls = mutableListOf<String>()
        val filter = VideoTagFilter(
            loadTags = { calls += it; listOf("旧标签") },
            nowMs = { clock },
            maxCacheEntries = 2,
            cacheTtlMs = 100,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
        suspend fun visit(id: String) {
            filter.filter(listOf(Video(id, id)), listOf("不匹配"), Video::bvid)
        }
        visit("a"); visit("b"); visit("a"); visit("c"); visit("b")
        assertEquals(listOf("a", "b", "c", "b"), calls)
        clock = 100
        visit("b")
        assertEquals(listOf("a", "b", "c", "b", "b"), calls)
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun cancellationPropagatesWithoutCachingAnEmptySuccess() = runTest {
        var cancelled = true
        val filter = VideoTagFilter(loadTags = {
            if (cancelled) throw CancellationException("left screen") else listOf("剧透")
        })
        val items = listOf(Video("movie", "片段"))
        try {
            filter.filter(items, listOf("剧透"), Video::bvid)
            fail("Cancellation must reach the feed owner")
        } catch (_: CancellationException) {
            cancelled = false
        }
        assertEquals(emptyList(), filter.filter(items, listOf("剧透"), Video::bvid))
    }

    @Test
    fun boundsConcurrentRequestsAndKeepsOrderWhenTheyFinishOutOfOrder() = runTest {
        var active = 0
        var peak = 0
        val filter = VideoTagFilter(loadTags = { id ->
            active++
            peak = maxOf(peak, active)
            try {
                delay(20L - id.toInt())
                if (id.toInt() % 2 == 0) listOf("屏蔽") else emptyList()
            } finally {
                active--
            }
        })
        val items = (1..12).map { Video(it.toString(), "标题") }
        assertEquals(items.filter { it.bvid.toInt() % 2 != 0 }, filter.filter(items, listOf("屏蔽"), Video::bvid))
        assertTrue(peak in 2..4)
        assertEquals(0, active)
    }

    @Test
    fun batchDeadlineKeepsUnresolvedVideosButStillHidesCompletedMatches() = runTest {
        val filter = VideoTagFilter(
            loadTags = { id ->
                if (id == "slow") delay(10_000L) else delay(10L)
                listOf("剧透")
            },
            batchTimeoutMs = 50L,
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
    fun concurrentLookupsForTheSameVideoShareOneRequest() = runTest {
        val gate = CompletableDeferred<Unit>()
        var calls = 0
        val filter = VideoTagFilter(
            loadTags = {
                calls++
                gate.await()
                listOf("剧透")
            },
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
        )
        val items = listOf(Video("same", "标题"))
        val first = async { filter.filter(items, listOf("剧透"), Video::bvid) }
        val second = async { filter.filter(items, listOf("剧透"), Video::bvid) }
        runCurrent()
        gate.complete(Unit)
        advanceUntilIdle()
        assertEquals(emptyList(), first.await())
        assertEquals(emptyList(), second.await())
        assertEquals(1, calls)
    }

    @Test
    fun callerCancellationDoesNotCancelAnotherWaitersLookup() = runTest {
        val gate = CompletableDeferred<Unit>()
        var calls = 0
        val filter = VideoTagFilter(
            loadTags = {
                calls++
                gate.await()
                listOf("剧透")
            },
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
        )
        val items = listOf(Video("movie", "标题"))
        val first = launch { filter.filter(items, listOf("剧透"), Video::bvid) }
        runCurrent()
        first.cancelAndJoin()
        val second = async { filter.filter(items, listOf("剧透"), Video::bvid) }
        gate.complete(Unit)
        advanceUntilIdle()
        assertEquals(emptyList(), second.await())
        assertEquals(1, calls)
    }

    @Test
    fun pacesRequestStartsAndBoundsConcurrentLookups() = runTest {
        val starts = mutableListOf<Long>()
        var active = 0
        var peak = 0
        val filter = VideoTagFilter(
            loadTags = {
                starts += testScheduler.currentTime
                active++
                peak = maxOf(peak, active)
                try {
                    delay(250L)
                    listOf("屏蔽")
                } finally {
                    active--
                }
            },
            nowMs = { testScheduler.currentTime },
            maxConcurrentRequests = 2,
            requestIntervalMs = 100L,
            requestScope = backgroundScope,
        )
        val items = (1..6).map { Video(it.toString(), "标题") }
        assertEquals(emptyList(), filter.filter(items, listOf("屏蔽"), Video::bvid))
        assertTrue(peak <= 2)
        assertTrue(starts.zipWithNext().all { (first, second) -> second - first >= 100L })
    }

    @Test
    fun rateLimitFailureOpensAGlobalCircuitUntilCooldownEnds() = runTest {
        var clock = 0L
        var calls = 0
        val filter = VideoTagFilter(
            loadTags = {
                calls++
                if (calls == 1) throw VideoTagLookupException(412, "precondition failed")
                listOf("屏蔽")
            },
            nowMs = { clock },
            failureBaseCooldownMs = 0L,
            failureMaxCooldownMs = 0L,
            rateLimitBaseCooldownMs = 1_000L,
            rateLimitMaxCooldownMs = 1_000L,
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
        )
        val first = listOf(Video("a", "标题"))
        val second = listOf(Video("b", "标题"))
        assertEquals(first, filter.filter(first, listOf("屏蔽"), Video::bvid))
        clock = 500L
        assertEquals(second, filter.filter(second, listOf("屏蔽"), Video::bvid))
        assertEquals(1, calls)
        clock = 1_000L
        assertEquals(emptyList(), filter.filter(second, listOf("屏蔽"), Video::bvid))
        assertEquals(2, calls)
    }

    @Test
    fun batchDeadlineKeepsUnresolvedVideosButBackgroundLookupPopulatesCache() = runTest {
        val gate = CompletableDeferred<Unit>()
        var calls = 0
        val filter = VideoTagFilter(
            loadTags = { id ->
                calls++
                if (id == "slow") gate.await()
                listOf("剧透")
            },
            batchTimeoutMs = 50L,
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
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
        val videos = listOf(Video("fast", "普通标题"), Video("slow", "另一条"))
        assertEquals(listOf(videos[1]), filter.filter(videos, listOf("剧透"), Video::bvid))
        assertEquals(50L, testScheduler.currentTime)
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
        gate.complete(Unit)
        advanceUntilIdle()
        assertEquals(emptyList(), filter.filter(videos, listOf("剧透"), Video::bvid))
        assertEquals(2, calls)
    }

    @Test
    fun cachedAndPrefetchReturnsImmediatelyThenRemovesResolvedMatches() = runTest {
        val gate = CompletableDeferred<Unit>()
        var calls = 0
        val updates = mutableListOf<String>()
        val filter = VideoTagFilter(
            loadTags = {
                calls++
                gate.await()
                listOf("屏蔽")
            },
            onCacheUpdated = { updates += it },
            requestScope = backgroundScope,
            requestIntervalMs = 0L,
        )
        val videos = listOf(Video("first", "标题"), Video("second", "标题"))

        assertEquals(
            videos,
            filter.filterCachedAndPrefetch(videos, listOf("屏蔽"), Video::bvid),
        )
        assertEquals(0L, testScheduler.currentTime)

        runCurrent()
        assertEquals(2, calls)
        gate.complete(Unit)
        advanceUntilIdle()

        assertEquals(emptyList(), filter.filterCached(videos, listOf("屏蔽"), Video::bvid))
        assertEquals(setOf("first", "second"), updates.toSet())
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
