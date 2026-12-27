package com.android.purebilibili.feature.plugin

import android.annotation.SuppressLint
import android.content.Context
import android.net.Uri
import com.android.purebilibili.core.player.PlaybackMediaCache
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient

internal data class CdnDashPrefetchRequest(
    val candidates: List<String>,
    val indexRange: CdnByteRange,
    val trackCacheKey: String,
    val bufferedDurationMs: Long,
    val frontierPositionMs: Long
)

internal data class CdnDashPrefetchResult(
    val plannedSegments: Int,
    val cachedSegments: Int,
    val selectedHosts: List<String>
)

/**
 * Stateless, caller-owned DASH prefetch operation. It is deliberately suspend-only so player
 * sessions control cancellation on seeks, low buffer, replacement, and teardown.
 */
internal class CdnDashSegmentPrefetcher(
    private val context: Context,
    private val client: OkHttpClient
) {
    // OkHttpDataSource 与 CacheWriter 属 media3 unstable API：预取链路在应用层封装后消费，opt-in 标记会级联污染全部调用方。
    @SuppressLint("UnsafeOptInUsageError")
    suspend fun prefetch(request: CdnDashPrefetchRequest): CdnDashPrefetchResult = withContext(Dispatchers.IO) {
        val targetCount = resolveCdnPrefetchSegmentCount(request.bufferedDurationMs)
        if (targetCount == 0 || request.candidates.isEmpty()) {
            return@withContext CdnDashPrefetchResult(0, 0, emptyList())
        }
        val index = loadIndex(request.candidates, request.indexRange) ?: return@withContext CdnDashPrefetchResult(0, 0, emptyList())
        val frontierUs = request.frontierPositionMs.coerceAtLeast(0L) * 1_000L
        val segments = index.segments
            .filter { it.startTimeUs >= frontierUs }
            .take(targetCount)
        val selectedHosts = mutableListOf<String>()
        segments.forEach { segment ->
            currentCoroutineContext().ensureActive()
            // Live transfer samples rank nodes; do not download probe bytes for every segment.
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            val winner = CdnTransferRuntime.rank(request.candidates).firstOrNull() ?: return@forEach
=======
            val winner = CdnTransferRuntime.rankForDispatch(request.candidates).firstOrNull() ?: return@forEach
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            val winner = CdnTransferRuntime.rankForDispatch(request.candidates).firstOrNull() ?: return@forEach
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            val winner = CdnTransferRuntime.rankForDispatch(request.candidates).firstOrNull() ?: return@forEach
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            val winner = CdnTransferRuntime.rankForDispatch(request.candidates).firstOrNull() ?: return@forEach
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            val winner = CdnTransferRuntime.rankForDispatch(request.candidates).firstOrNull() ?: return@forEach
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            val winner = CdnTransferRuntime.rankForDispatch(request.candidates).firstOrNull() ?: return@forEach
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            val winner = CdnTransferRuntime.rankForDispatch(request.candidates).firstOrNull() ?: return@forEach
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            val (upstreamFactory, cancelUpstream) = PlaybackMediaCache.buildCancelableOkHttpDataSourceFactory(
                callFactory = client,
                defaultRequestProperties = PLAYBACK_HEADERS,
            )
            try {
                PlaybackMediaCache.prefetchRange(
                    context = context,
                    upstreamFactory = upstreamFactory,
                    url = Uri.parse(winner),
                    cacheKey = request.trackCacheKey,
                    position = segment.range.start,
                    length = segment.range.length,
                    onCancelUpstream = cancelUpstream,
                )
                selectedHosts += hostFromCdnUrl(winner)
            } catch (error: CancellationException) {
                throw error
            } catch (_: Exception) {
                currentCoroutineContext().ensureActive()
            }
        }
        CdnDashPrefetchResult(
            plannedSegments = segments.size,
            cachedSegments = selectedHosts.size,
            selectedHosts = selectedHosts
        )
    }

    private suspend fun loadIndex(candidates: List<String>, range: CdnByteRange): CdnDashIndex? {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        candidates.forEach { url ->
=======
        CdnTransferRuntime.rankForDispatch(candidates).forEach { url ->
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        CdnTransferRuntime.rankForDispatch(candidates).forEach { url ->
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        CdnTransferRuntime.rankForDispatch(candidates).forEach { url ->
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        CdnTransferRuntime.rankForDispatch(candidates).forEach { url ->
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        CdnTransferRuntime.rankForDispatch(candidates).forEach { url ->
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        CdnTransferRuntime.rankForDispatch(candidates).forEach { url ->
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        CdnTransferRuntime.rankForDispatch(candidates).forEach { url ->
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            val bytes = readRange(url, range) ?: return@forEach
            parseCdnSidx(bytes, range.start)?.let { return it }
        }
        return null
    }

    private suspend fun readRange(url: String, range: CdnByteRange): ByteArray? {
        if (range.start < 0 || range.endInclusive < range.start || range.length !in 1..CDN_WINDOW_BYTES) return null
        return try {
            readExactCdnRange(client, url, range).bytes
        } catch (error: CancellationException) {
            throw error
        } catch (_: java.io.IOException) {
            null
        }
    }

    private companion object {
        val PLAYBACK_HEADERS = mapOf(
            "Referer" to "https://www.bilibili.com",
            "User-Agent" to "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36"
        )
    }
}
