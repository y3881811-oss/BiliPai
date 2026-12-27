package com.android.purebilibili.feature.video.playback.loader

import com.android.purebilibili.feature.video.usecase.PlaybackDataLoadStage
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.feature.video.usecase.PlaybackSelectionResult
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.feature.video.usecase.PlaybackSelectionResult
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.feature.video.usecase.PlaybackSelectionResult
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.feature.video.usecase.PlaybackSelectionResult
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.feature.video.usecase.PlaybackSelectionResult
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.feature.video.usecase.PlaybackSelectionResult
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.feature.video.usecase.VideoLoadResult
import com.android.purebilibili.feature.video.usecase.VideoPlaybackUseCase
import com.android.purebilibili.data.model.response.ViewInfo

internal data class PlaybackLoadConfig(
    val defaultQuality: Int,
    val audioQualityPreference: Int,
    val videoCodecPreference: String,
    val videoSecondCodecPreference: String,
    val playWhenReady: Boolean,
    val isAv1Supported: Boolean,
    val isHdrSupported: Boolean,
    val isDolbyVisionSupported: Boolean,
    val onVideoInfo: (ViewInfo) -> Unit = {},
    val videoInfoLoader: (suspend () -> Result<ViewInfo>)? = null,
    val playbackSpeed: Float? = null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val onPlaybackDataReady: suspend (Long, com.android.purebilibili.data.model.response.PlayUrlData) -> Unit = { _, _ -> },
=======
    val onPlaybackSelectionReady: suspend (Long, PlaybackSelectionResult) -> Unit = { _, _ -> },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val onPlaybackSelectionReady: suspend (Long, PlaybackSelectionResult) -> Unit = { _, _ -> },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val onPlaybackSelectionReady: suspend (Long, PlaybackSelectionResult) -> Unit = { _, _ -> },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val onPlaybackSelectionReady: suspend (Long, PlaybackSelectionResult) -> Unit = { _, _ -> },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val onPlaybackSelectionReady: suspend (Long, PlaybackSelectionResult) -> Unit = { _, _ -> },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val onPlaybackSelectionReady: suspend (Long, PlaybackSelectionResult) -> Unit = { _, _ -> },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val onDataLoadStage: (PlaybackDataLoadStage) -> Unit = {},
)

internal class PlaybackLoader(
    private val loadVideo: suspend (PlaybackRequest, PlaybackLoadConfig) -> VideoLoadResult
) {

    suspend fun load(
        request: PlaybackRequest,
        cachedPositionMs: Long,
        config: PlaybackLoadConfig
    ): PlaybackLoadResult {
        val result = loadVideo(request, config)
        return PlaybackLoadResult.from(
            request = request,
            cachedPositionMs = cachedPositionMs,
            result = result
        )
    }

    companion object {
        fun from(useCase: VideoPlaybackUseCase): PlaybackLoader {
            return PlaybackLoader { request, config ->
                useCase.loadVideo(
                    bvid = request.bvid,
                    aid = request.aid,
                    cid = request.cid,
                    defaultQuality = config.defaultQuality,
                    audioQualityPreference = config.audioQualityPreference,
                    videoCodecPreference = config.videoCodecPreference,
                    videoSecondCodecPreference = config.videoSecondCodecPreference,
                    audioLang = request.audioLang,
                    playWhenReady = config.playWhenReady,
                    isAv1SupportedOverride = config.isAv1Supported,
                    isHdrSupportedOverride = config.isHdrSupported,
                    isDolbyVisionSupportedOverride = config.isDolbyVisionSupported,
                    onVideoInfo = config.onVideoInfo,
                    videoInfoLoader = config.videoInfoLoader,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    onPlaybackDataReady = config.onPlaybackDataReady,
=======
                    onPlaybackSelectionReady = config.onPlaybackSelectionReady,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    onPlaybackSelectionReady = config.onPlaybackSelectionReady,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    onPlaybackSelectionReady = config.onPlaybackSelectionReady,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    onPlaybackSelectionReady = config.onPlaybackSelectionReady,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    onPlaybackSelectionReady = config.onPlaybackSelectionReady,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    onPlaybackSelectionReady = config.onPlaybackSelectionReady,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    playbackSpeedOverride = config.playbackSpeed,
                    onDataLoadStage = config.onDataLoadStage
                )
            }
        }
    }
}
