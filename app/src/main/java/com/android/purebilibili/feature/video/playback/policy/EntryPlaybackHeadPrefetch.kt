package com.android.purebilibili.feature.video.playback.policy

import android.annotation.SuppressLint
import android.content.Context
import android.net.Uri
import com.android.purebilibili.core.network.NetworkModule
import com.android.purebilibili.core.player.PlaybackMediaCache
import com.android.purebilibili.core.player.buildPlaybackCacheKey
import com.android.purebilibili.core.player.shouldUsePlaybackMediaCache
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

internal const val ENTRY_VIDEO_HEAD_PREFETCH_BYTES = 512L * 1024L
internal const val ENTRY_AUDIO_HEAD_PREFETCH_BYTES = 128L * 1024L

internal data class EntryPlaybackHeadTarget(
    val url: String,
    val cacheKey: String,
    val lengthBytes: Long,
)

/**
 * 进场转场等待起播许可期间，为尚未启动 provisional 预缓冲的 HTTP/HTTPS 音视频轨
 * 规划头部字节预取目标，与播放器实际使用的 CDN cacheKey 保持一致。
 */
internal fun resolveEntryPlaybackHeadPrefetchTargets(
    videoUrl: String,
    audioUrl: String?,
    cdnCacheKeysByUrl: Map<String, String>,
    hasProvisionalPlayer: Boolean,
    playbackStartAllowed: Boolean,
    isDataSaverActive: Boolean,
    isAudioOnlyMode: Boolean,
): List<EntryPlaybackHeadTarget> {
    if (hasProvisionalPlayer || playbackStartAllowed || isDataSaverActive) return emptyList()
    return buildList {
        val trimmedVideo = videoUrl.trim()
        if (!isAudioOnlyMode && trimmedVideo.isNotEmpty() && shouldUsePlaybackMediaCache(trimmedVideo)) {
            add(
                EntryPlaybackHeadTarget(
                    url = trimmedVideo,
                    cacheKey = cdnCacheKeysByUrl[trimmedVideo]?.takeIf { it.isNotBlank() }
                        ?: buildPlaybackCacheKey(rawUri = trimmedVideo, explicitKey = null),
                    lengthBytes = ENTRY_VIDEO_HEAD_PREFETCH_BYTES,
                )
            )
        }
        val trimmedAudio = audioUrl?.trim().orEmpty()
        if (trimmedAudio.isNotEmpty() && shouldUsePlaybackMediaCache(trimmedAudio)) {
            add(
                EntryPlaybackHeadTarget(
                    url = trimmedAudio,
                    cacheKey = cdnCacheKeysByUrl[trimmedAudio]?.takeIf { it.isNotBlank() }
                        ?: buildPlaybackCacheKey(rawUri = trimmedAudio, explicitKey = null),
                    lengthBytes = ENTRY_AUDIO_HEAD_PREFETCH_BYTES,
                )
            )
        }
    }
}

@SuppressLint("UnsafeOptInUsageError")
internal suspend fun prefetchEntryPlaybackHead(
    context: Context,
    targets: List<EntryPlaybackHeadTarget>,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    entryHead: Boolean,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    entryHead: Boolean,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    entryHead: Boolean,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    entryHead: Boolean,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    entryHead: Boolean,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    entryHead: Boolean,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    entryHead: Boolean,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
) {
    if (targets.isEmpty()) return
    val headers = mapOf(
        "Referer" to "https://www.bilibili.com",
        "User-Agent" to "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36",
    )
    coroutineScope {
        targets.map { target ->
            async(Dispatchers.IO) {
                val (upstreamFactory, cancelUpstream) = PlaybackMediaCache.buildCancelableOkHttpDataSourceFactory(
                    callFactory = NetworkModule.playbackOkHttpClient,
                    defaultRequestProperties = headers,
                )
                try {
                    PlaybackMediaCache.prefetchRange(
                        context = context.applicationContext,
                        upstreamFactory = upstreamFactory,
                        url = Uri.parse(target.url),
                        cacheKey = target.cacheKey,
                        position = 0L,
                        length = target.lengthBytes,
                        onCancelUpstream = cancelUpstream,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                        entryHead = entryHead,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                        entryHead = entryHead,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        entryHead = entryHead,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        entryHead = entryHead,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        entryHead = entryHead,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        entryHead = entryHead,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        entryHead = entryHead,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    )
                } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (_: Exception) {
                    // 进场预拉属于纯加速项，失败不阻塞正常起播。
                }
            }
        }.awaitAll()
    }
}
