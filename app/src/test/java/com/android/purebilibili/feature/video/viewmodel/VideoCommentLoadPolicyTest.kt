package com.android.purebilibili.feature.video.viewmodel

import com.android.purebilibili.data.model.response.ReplyItem
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.data.model.response.ReplyData
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.data.model.response.ReplyData
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.data.model.response.ReplyData
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.data.model.response.ReplyData
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.data.model.response.ReplyData
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.data.model.response.ReplyData
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class VideoCommentLoadPolicyTest {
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
    @Test
    fun delayedPageCannotRepopulateTrimmedCacheOrReplaceANewerPage() {
        val cache = VideoCommentCache()
        val old = cache.generation
        cache.clear()
        cache.put("a", snapshot(1L), old)
        assertNull(cache.get("a"))
        cache.put("a", snapshot(2L), cache.generation)
        cache.put("a", snapshot(1L), old)
        assertEquals(2L, cache.get("a")?.replies?.single()?.rpid)
    }

    @Test
    fun preparedPageKeepsPinnedOrderAndAppliesLateReactionsToRootAndPreview() {
        val pinned = ReplyItem(rpid = 10L, action = 1, replies = listOf(ReplyItem(rpid = 11L, action = 2)))
        val hot = ReplyItem(rpid = 20L, action = 1)
        val first = prepareVideoCommentPage(
            ReplyData(topReplies = listOf(pinned), hots = listOf(hot), replies = listOf(hot, pinned)),
            1, emptyList(),
        )
        assertEquals(listOf(10L, 20L), first.replies.map { it.rpid })
        assertEquals(setOf(10L), first.pinned?.toSet())
        val overrides = mapOf(10L to 0, 11L to 1)
        assertEquals(setOf(11L, 20L, 99L), first.reactions.resolve(setOf(99L), overrides, 1).toSet())
        assertTrue(first.reactions.resolve(setOf(11L), overrides, 2).isEmpty())
        val next = prepareVideoCommentPage(
            ReplyData(replies = listOf(hot, ReplyItem(rpid = 30L))), 2, first.replies,
        )
        assertEquals(listOf(10L, 20L, 30L), next.replies.map { it.rpid })
        assertNull(next.pinned)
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

    @Test
    fun `comment skeleton slot count fills the viewport within sane bounds`() {
        assertEquals(VIDEO_COMMENT_SKELETON_MIN_SLOTS, resolveVideoCommentSkeletonSlotCount(0))
        assertEquals(VIDEO_COMMENT_SKELETON_MIN_SLOTS, resolveVideoCommentSkeletonSlotCount(200))
        assertEquals(5, resolveVideoCommentSkeletonSlotCount(600))
        assertEquals(VIDEO_COMMENT_SKELETON_MAX_SLOTS, resolveVideoCommentSkeletonSlotCount(4_000))
    }

    @Test
    fun `comment page size is at least the legacy thirty so first screen needs fewer pages`() {
        // 骨架与真实内容的高度差、触底加载次数都随每页条数上升而下降，不再回退到 20。
        assertTrue(VIDEO_COMMENT_PAGE_SIZE >= 30)
    }

    @Test
    fun `comment cache key separates subject type sort mode and viewer`() {
        val base = videoCommentCacheKey(oid = 1L, type = 1, sortModeApiMode = 3, viewerMid = 10L)
        assertEquals(
            base,
            videoCommentCacheKey(oid = 1L, type = 1, sortModeApiMode = 3, viewerMid = 10L),
        )
        assertTrue(base != videoCommentCacheKey(oid = 2L, type = 1, sortModeApiMode = 3, viewerMid = 10L))
        assertTrue(base != videoCommentCacheKey(oid = 1L, type = 12, sortModeApiMode = 3, viewerMid = 10L))
        assertTrue(base != videoCommentCacheKey(oid = 1L, type = 1, sortModeApiMode = 2, viewerMid = 10L))
        // 点赞/点踩态随账号变化，所以观看者 mid 必须进 key，避免换账号读到上一个账号的态。
        assertTrue(base != videoCommentCacheKey(oid = 1L, type = 1, sortModeApiMode = 3, viewerMid = 11L))
    }

    @Test
    fun `comment cache serves the last page and evicts least recently used`() {
        val cache = VideoCommentCache(maxEntries = 2)
        cache.put("a", snapshot(rpid = 1L))
        cache.put("b", snapshot(rpid = 2L))

        // 读取 a 使其成为最近使用，随后写入 c 时最久未用的 b 应被淘汰。
        assertEquals(listOf(1L), cache.get("a")?.replies?.map { it.rpid })
        cache.put("c", snapshot(rpid = 3L))

        assertEquals(2, cache.size())
        assertNull(cache.get("b"))
        assertEquals(listOf(1L), cache.get("a")?.replies?.map { it.rpid })
        assertEquals(listOf(3L), cache.get("c")?.replies?.map { it.rpid })
    }

    @Test
    fun `comment cache ignores empty payloads and blank keys`() {
        val cache = VideoCommentCache()
        cache.put("a", snapshot(rpid = 1L))
        cache.put("b", snapshot(rpid = 2L).copy(replies = emptyList()))
        cache.put("", snapshot(rpid = 3L))

        assertEquals(listOf(1L), cache.get("a")?.replies?.map { it.rpid })
        // 空列表与空 key 都不进缓存，避免「重进秒出一个空骨架」。
        assertNull(cache.get("b"))
        assertNull(cache.get(""))
    }

    private fun snapshot(rpid: Long) = VideoCommentCacheSnapshot(
        replies = listOf(ReplyItem(rpid = rpid)),
        replyCount = 1,
        nextPage = 2,
        isEnd = false,
        grpcNextOffset = null,
        upMid = 0L,
        pinnedReplyIds = emptySet(),
        subject = CommentSubjectKey(oid = 1L),
        cachedAtMs = 0L,
    )
}
