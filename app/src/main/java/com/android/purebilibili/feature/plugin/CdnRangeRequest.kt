package com.android.purebilibili.feature.plugin

import com.android.purebilibili.plugin.sdk.PlaybackCdnCandidate
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withTimeoutOrNull
=======
import kotlinx.coroutines.suspendCancellableCoroutine
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import kotlinx.coroutines.suspendCancellableCoroutine
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import kotlinx.coroutines.suspendCancellableCoroutine
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import kotlinx.coroutines.suspendCancellableCoroutine
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import kotlinx.coroutines.suspendCancellableCoroutine
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import kotlinx.coroutines.suspendCancellableCoroutine
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import kotlinx.coroutines.suspendCancellableCoroutine
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import java.io.IOException
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

internal data class CdnRangeSample(val bytes: ByteArray, val firstByteMs: Long, val elapsedMs: Long)

internal fun OkHttpClient.Builder.useCdnRangePolicy(): OkHttpClient.Builder =
    protocols(listOf(Protocol.HTTP_1_1))
        .cache(null)
        .followRedirects(false)
        .followSslRedirects(false)

internal suspend fun measurePlaybackCdnFallback(
    client: OkHttpClient,
    candidates: List<Pair<PlaybackCdnCandidate, String>>,
    range: CdnByteRange,
    timeoutMs: Long = resolveFallbackProbeTimeoutMs(CdnTransferRuntime.medianFirstByteMs()),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
): PlaybackCdnCandidate? = coroutineScope {
    candidates.map { (candidate, url) ->
        async {
            withTimeoutOrNull(timeoutMs) {
                try {
                    candidate to readExactCdnRange(client, url, range).elapsedMs
                } catch (_: IOException) {
                    null
                }
            }
        }
    }.awaitAll().filterNotNull().minByOrNull { it.second }?.first
}
=======
): PlaybackCdnCandidate? = firstVerifiedCdn(candidates, timeoutMs) { (_, url) ->
    readExactCdnRange(client, url, range)
}?.first
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
): PlaybackCdnCandidate? = firstVerifiedCdn(candidates, timeoutMs) { (_, url) ->
    readExactCdnRange(client, url, range)
}?.first
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
): PlaybackCdnCandidate? = firstVerifiedCdn(candidates, timeoutMs) { (_, url) ->
    readExactCdnRange(client, url, range)
}?.first
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
): PlaybackCdnCandidate? = firstVerifiedCdn(candidates, timeoutMs) { (_, url) ->
    readExactCdnRange(client, url, range)
}?.first
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
): PlaybackCdnCandidate? = firstVerifiedCdn(candidates, timeoutMs) { (_, url) ->
    readExactCdnRange(client, url, range)
}?.first
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
): PlaybackCdnCandidate? = firstVerifiedCdn(candidates, timeoutMs) { (_, url) ->
    readExactCdnRange(client, url, range)
}?.first
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
): PlaybackCdnCandidate? = firstVerifiedCdn(candidates, timeoutMs) { (_, url) ->
    readExactCdnRange(client, url, range)
}?.first
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/** Strict, bounded range read with immediate socket cancellation when its caller is canceled. */
internal suspend fun readExactCdnRange(
    client: OkHttpClient,
    url: String,
    range: CdnByteRange,
    onProgress: ((bytesRead: Int, elapsedMs: Long) -> Unit)? = null,
): CdnRangeSample {
    require(range.start >= 0 && range.endInclusive >= range.start && range.length in 1..CDN_WINDOW_BYTES)
    return suspendCancellableCoroutine { continuation ->
        val startedAt = System.nanoTime()
        val request = Request.Builder().url(url)
            .header("Range", "bytes=${range.start}-${range.endInclusive}")
            .header("Referer", "https://www.bilibili.com")
            .header("Accept-Encoding", "identity")
            .build()
        val call = client.newCall(request)
        continuation.invokeOnCancellation { call.cancel() }
        call.enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                if (continuation.isActive) continuation.resumeWithException(e)
            }

            override fun onResponse(call: Call, response: Response) {
                try {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    val firstByteMs = ((System.nanoTime() - startedAt) / 1_000_000).coerceAtLeast(1)
=======
                    var firstByteMs = 0L
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                    var firstByteMs = 0L
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    var firstByteMs = 0L
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    var firstByteMs = 0L
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    var firstByteMs = 0L
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    var firstByteMs = 0L
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    var firstByteMs = 0L
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    val bytes = response.use {
                        val encoding = it.header("Content-Encoding")
                        if (!isExactCdnRange(it.code, it.header("Content-Range"), range) ||
                            (encoding != null && !encoding.equals("identity", ignoreCase = true))
                        ) {
                            throw IOException("CDN invalid range: HTTP ${it.code}")
                        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        val input = it.body?.byteStream() ?: throw IOException("CDN empty body")
=======
                        val input = it.body.byteStream()
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                        val input = it.body.byteStream()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        val input = it.body.byteStream()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        val input = it.body.byteStream()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        val input = it.body.byteStream()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        val input = it.body.byteStream()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        val input = it.body.byteStream()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        input.use {
                            val data = ByteArray(range.length.toInt())
                            var offset = 0
                            var lastProgressAt = 0L
                            while (offset < data.size) {
                                if (call.isCanceled()) throw IOException("CDN request canceled")
                                val read = input.read(data, offset, data.size - offset)
                                if (read < 0) throw IOException("CDN truncated range")
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                                if (offset == 0 && read > 0) {
                                    firstByteMs = ((System.nanoTime() - startedAt) / 1_000_000).coerceAtLeast(1)
                                }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                                if (offset == 0 && read > 0) {
                                    firstByteMs = ((System.nanoTime() - startedAt) / 1_000_000).coerceAtLeast(1)
                                }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                                if (offset == 0 && read > 0) {
                                    firstByteMs = ((System.nanoTime() - startedAt) / 1_000_000).coerceAtLeast(1)
                                }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                                if (offset == 0 && read > 0) {
                                    firstByteMs = ((System.nanoTime() - startedAt) / 1_000_000).coerceAtLeast(1)
                                }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                                if (offset == 0 && read > 0) {
                                    firstByteMs = ((System.nanoTime() - startedAt) / 1_000_000).coerceAtLeast(1)
                                }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                                if (offset == 0 && read > 0) {
                                    firstByteMs = ((System.nanoTime() - startedAt) / 1_000_000).coerceAtLeast(1)
                                }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                                if (offset == 0 && read > 0) {
                                    firstByteMs = ((System.nanoTime() - startedAt) / 1_000_000).coerceAtLeast(1)
                                }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                offset += read
                                if (onProgress != null) {
                                    val elapsed = ((System.nanoTime() - startedAt) / 1_000_000).coerceAtLeast(1)
                                    if (elapsed - lastProgressAt >= 100 || offset == data.size) {
                                        onProgress(offset, elapsed)
                                        lastProgressAt = elapsed
                                    }
                                }
                            }
                            if (input.read() != -1) throw IOException("CDN oversized range")
                            data
                        }
                    }
                    val elapsedMs = ((System.nanoTime() - startedAt) / 1_000_000).coerceAtLeast(1)
                    if (continuation.isActive) continuation.resume(CdnRangeSample(bytes, firstByteMs, elapsedMs))
                } catch (error: Exception) {
                    if (continuation.isActive) continuation.resumeWithException(error)
                }
            }
        })
    }
}
