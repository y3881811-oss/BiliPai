package com.android.purebilibili.feature.home

import android.graphics.Bitmap
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.platform.app.InstrumentationRegistry
import coil3.ImageLoader
import coil3.asImage
import coil3.decode.DataSource
import coil3.intercept.Interceptor
import coil3.memory.MemoryCache
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import coil3.request.CachePolicy
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import coil3.request.CachePolicy
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import coil3.request.CachePolicy
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import coil3.request.CachePolicy
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import coil3.request.CachePolicy
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import coil3.request.CachePolicy
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import coil3.request.ImageResult
import coil3.request.SuccessResult
import com.android.purebilibili.core.util.HomeCoverReturnPrefetchEntry
import com.android.purebilibili.core.util.prefetchHomeCoverImages
import com.android.purebilibili.data.model.response.VideoItem
import java.util.concurrent.ConcurrentLinkedQueue
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Rule
import org.junit.Test

class HomeCoverDecodeCacheTest {
    @get:Rule val rule = createComposeRule()
    private val context get() = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun returnPreheatReusesOversizedAndFullSizeSmallBitmapsAcceptedByTheFeed() = runTest {
=======
    fun returnPreheatSkipsReadyBitmapsAndLetsCoilValidateSmallerOriginals() = runTest {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    fun returnPreheatSkipsReadyBitmapsAndLetsCoilValidateSmallerOriginals() = runTest {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    fun returnPreheatSkipsReadyBitmapsAndLetsCoilValidateSmallerOriginals() = runTest {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    fun returnPreheatSkipsReadyBitmapsAndLetsCoilValidateSmallerOriginals() = runTest {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    fun returnPreheatSkipsReadyBitmapsAndLetsCoilValidateSmallerOriginals() = runTest {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    fun returnPreheatSkipsReadyBitmapsAndLetsCoilValidateSmallerOriginals() = runTest {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val images = listOf(
            Bitmap.createBitmap(800, 500, Bitmap.Config.ARGB_8888).asImage(),
            Bitmap.createBitmap(320, 200, Bitmap.Config.ARGB_8888).asImage(),
        )
        val results = ConcurrentLinkedQueue<ImageResult>()
        val loader = loader(results)
        try {
            val entries = images.mapIndexed { index, image ->
                val key = "return-cover-$index"
                requireNotNull(loader.memoryCache)[MemoryCache.Key(key)] = MemoryCache.Value(image)
                // No fetcher supports this URI: a miss must fail instead of using the network.
                HomeCoverReturnPrefetchEntry("BV_$index", "memory-only://$index", key, 640, 400)
            }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            prefetchHomeCoverImages(context, entries, loader)

            assertEquals(2, results.size)
            val byKey = results.map { it as SuccessResult }.associateBy { it.memoryCacheKey?.key }
            images.forEachIndexed { index, image ->
                val result = byKey.getValue("return-cover-$index")
                assertEquals(DataSource.MEMORY_CACHE, result.dataSource)
                assertSame(image, result.image)
            }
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
            prefetchHomeCoverImages(context, entries, loader, cacheOnly = true)

            val result = results.single() as SuccessResult
            assertEquals("return-cover-1", result.memoryCacheKey?.key)
            assertEquals(CachePolicy.DISABLED, result.request.networkCachePolicy)
            assertEquals(DataSource.MEMORY_CACHE, result.dataSource)
            assertSame(images[1], result.image)
            assertSame(images[0], loader.memoryCache?.get(MemoryCache.Key("return-cover-0"))?.image)
        } finally {
            loader.shutdown()
        }
    }

    @Test
    fun returnPreheatDoesNotReuseTheSameBaseKeyFromAnotherQualityBucket() = runTest {
        val results = ConcurrentLinkedQueue<ImageResult>()
        val loader = loader(results)
        try {
            val key = "quality-cover"
            val image = Bitmap.createBitmap(800, 500, Bitmap.Config.ARGB_8888).asImage()
            requireNotNull(loader.memoryCache)[MemoryCache.Key(key)] = MemoryCache.Value(image)
            val entry = HomeCoverReturnPrefetchEntry(
                "BV_quality", "https://i0.hdslb.com/bfs/archive/cover.jpg", key, 640, 400,
            )
            prefetchHomeCoverImages(context, listOf(entry), loader, cacheOnly = true)
            val request = results.single().request
            assertEquals(CachePolicy.DISABLED, request.networkCachePolicy)
            org.junit.Assert.assertTrue(request.memoryCacheKeyExtras.isNotEmpty())

            results.clear()
            requireNotNull(loader.memoryCache)[MemoryCache.Key(key, request.memoryCacheKeyExtras)] =
                MemoryCache.Value(image)
            prefetchHomeCoverImages(context, listOf(entry), loader, cacheOnly = true)
            assertEquals(0, results.size)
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
        } finally {
            loader.shutdown()
        }
    }

    @Test
    fun forwardPreloadReusesDecodedCoverAfterTheFeedStops() {
        val results = ConcurrentLinkedQueue<ImageResult>()
        val loader = loader(results)
        val video = VideoItem(bvid = "BV_preloaded", pic = "memory-only://cover")
        val spec = HomeCoverRequestSpec(640, 400)
        val source = resolveHomeCoverImageSource(video, false, spec)
        val image = Bitmap.createBitmap(800, 500, Bitmap.Config.ARGB_8888).asImage()
        requireNotNull(loader.memoryCache)[MemoryCache.Key(source.cacheKey)] = MemoryCache.Value(image)
        try {
            val visible = mutableStateOf<IntRange?>(0..0)
            // 近场预取在滚动中也照跑（T03 的核心行为），所以这里保持 scrolling = true。
            val scrolling = mutableStateOf(true)
            val videos = listOf(VideoItem(bvid = "BV_visible"), video)
            rule.setContent {
                HomeFeedCoverPreload(
                    videos = videos,
                    visibleVideoRange = visible,
                    isScrolling = scrolling,
                    gridState = rememberHomeFeedGridState(regularLayout = true),
                    columns = 1,
                    requestSpec = spec,
                    allowed = true,
                    isDataSaverActive = false,
                    isLowRamDevice = false,
                    isMeteredNetwork = false,
                    aheadCount = 1,
                    imageLoader = loader,
                )
            }
            rule.waitUntil(5_000) { results.isNotEmpty() }

            val result = results.single() as SuccessResult
            assertEquals(DataSource.MEMORY_CACHE, result.dataSource)
            assertSame(image, result.image)
        } finally {
            loader.shutdown()
        }
    }

    private fun loader(results: ConcurrentLinkedQueue<ImageResult>): ImageLoader =
        ImageLoader.Builder(context)
            .memoryCache { MemoryCache.Builder().maxSizeBytes(4L * 1024 * 1024).build() }
            .components {
                add(object : Interceptor {
                    override suspend fun intercept(chain: Interceptor.Chain): ImageResult =
                        chain.proceed().also { results.add(it) }
                })
            }
            .build()
}
