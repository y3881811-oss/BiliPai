package com.android.purebilibili.core.lifecycle

import android.graphics.Canvas
import coil3.Image
import coil3.memory.MemoryCache
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BackgroundImageCacheBudgetTest {
    private val mib = 1024L * 1024

    @Test
    fun backgroundImmediatelyEvictsOverBudgetAndForegroundRestoresCapacity() {
        val cache = MemoryCache.Builder().maxSizeBytes(96 * mib).build()
        val budget = BackgroundImageCacheBudget(cache)
        fun writeImages() {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            repeat(8) { cache[MemoryCache.Key("cover-$it")] = MemoryCache.Value(SizedImage(20 * mib)) }
        }
        writeImages()
        assertTrue(cache.size > 32 * mib)
        budget.background()
        assertEquals(32 * mib, cache.maxSize)
        assertTrue(cache.size <= 32 * mib)
        writeImages()
        assertTrue(cache.size <= 32 * mib)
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
            repeat(12) { cache[MemoryCache.Key("cover-$it")] = MemoryCache.Value(SizedImage(4 * mib)) }
        }
        writeImages()
        assertTrue(cache.size > BACKGROUND_IMAGE_CACHE_MAX_BYTES)
        budget.background()
        assertEquals(BACKGROUND_IMAGE_CACHE_MAX_BYTES, cache.maxSize)
        assertTrue(cache.size <= BACKGROUND_IMAGE_CACHE_MAX_BYTES)
        writeImages()
        assertTrue(cache.size <= BACKGROUND_IMAGE_CACHE_MAX_BYTES)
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
        val retainedBytes = cache.size
        budget.foreground()
        assertEquals(96 * mib, cache.maxSize)
        assertEquals(retainedBytes, cache.size)
    }

    @Test
    fun backgroundNeverRaisesASmallDeviceCacheBudget() {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val cache = MemoryCache.Builder().maxSizeBytes(16 * mib).build()
        val budget = BackgroundImageCacheBudget(cache)
        budget.background()
        assertEquals(16 * mib, cache.maxSize)
        budget.foreground()
        assertEquals(16 * mib, cache.maxSize)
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
        val cache = MemoryCache.Builder().maxSizeBytes(8 * mib).build()
        val budget = BackgroundImageCacheBudget(cache)
        budget.background()
        assertEquals(8 * mib, cache.maxSize)
        budget.foreground()
        assertEquals(8 * mib, cache.maxSize)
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

    // 使用真实 MemoryCache 的写入与淘汰行为，不分配大位图。
    private class SizedImage(override val size: Long) : Image {
        override val width = 1
        override val height = 1
        override val shareable = true
        override fun draw(canvas: Canvas) = Unit
    }
}
