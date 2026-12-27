package com.android.purebilibili.data.repository

import org.junit.Assert.*
import org.junit.Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD

class FollowedLivePaginationPolicyTest {
    @Test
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
import com.android.purebilibili.data.model.response.LiveRoom
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.yield

class FollowedLivePaginationPolicyTest {
    @Test
    fun `stop once unique streaming rooms are collected even with many offline pages`() = runBlocking {
        val pages = mutableListOf<Int>()
        val result = collectFollowedLiveRooms({}) { page ->
            pages += page
            val ids = if (page == 1) 1L..9L else 9L..11L
            Result.success(LivePagedResult(ids.map { LiveRoom(roomid = it) }, true, page + 1, 11, 56))
        }.getOrThrow()
        assertEquals(listOf(1, 2), pages)
        assertEquals(11, result.items.size)
        assertFalse(result.hasMore)
    }

    @Test
    fun `batches are bounded and preserve server order`() = runBlocking {
        var active = 0
        var peak = 0
        val result = collectFollowedLiveRooms({}) { page ->
            active++
            peak = maxOf(active, peak)
            yield()
            active--
            val rooms = (1..9).map { LiveRoom(roomid = (page - 1) * 9L + it) }
            Result.success(LivePagedResult(rooms, true, page + 1, 45, 55))
        }.getOrThrow()
        assertEquals(3, peak)
        assertEquals((1L..45L).toList(), result.items.map { it.roomid })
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
    fun `ten returned rooms without metadata do not end pagination`() {
        assertTrue(hasMoreFollowedLivePages(1, 10, 0))
        assertTrue(hasMoreFollowedLivePages(2, 3, 0))
        assertFalse(hasMoreFollowedLivePages(3, 0, 0))
    }
    @Test
    fun `explicit last page and empty responses terminate`() {
        assertTrue(hasMoreFollowedLivePages(1, 10, 3))
        assertFalse(hasMoreFollowedLivePages(3, 10, 3))
        assertFalse(hasMoreFollowedLivePages(2, 0, 3))
    }
}
