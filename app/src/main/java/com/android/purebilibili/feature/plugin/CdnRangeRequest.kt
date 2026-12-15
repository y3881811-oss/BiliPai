package com.android.purebilibili.feature.plugin

import com.android.purebilibili.plugin.sdk.PlaybackCdnCandidate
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
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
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
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c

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
                    val firstByteMs = ((System.nanoTime() - startedAt) / 1_000_000).coerceAtLeast(1)
=======
                    var firstByteMs = 0L
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                    var firstByteMs = 0L
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
                    val bytes = response.use {
                        val encoding = it.header("Content-Encoding")
                        if (!isExactCdnRange(it.code, it.header("Content-Range"), range) ||
                            (encoding != null && !encoding.equals("identity", ignoreCase = true))
                        ) {
                            throw IOException("CDN invalid range: HTTP ${it.code}")
                        }
<<<<<<< HEAD
<<<<<<< HEAD
                        val input = it.body?.byteStream() ?: throw IOException("CDN empty body")
=======
                        val input = it.body.byteStream()
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                        val input = it.body.byteStream()
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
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
=======
                                if (offset == 0 && read > 0) {
                                    firstByteMs = ((System.nanoTime() - startedAt) / 1_000_000).coerceAtLeast(1)
                                }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                                if (offset == 0 && read > 0) {
                                    firstByteMs = ((System.nanoTime() - startedAt) / 1_000_000).coerceAtLeast(1)
                                }
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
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
