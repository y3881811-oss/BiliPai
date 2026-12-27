@file:androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)

package com.android.purebilibili.feature.video.state

import android.content.Context
import androidx.media3.common.C
import androidx.media3.common.AudioAttributes
import androidx.media3.datasource.DataSource
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import com.android.purebilibili.core.lifecycle.PendingResource
import com.android.purebilibili.core.player.HiResCompatibleRenderersFactory
import com.android.purebilibili.core.player.PlaybackHttpDataSourceFactory
import com.android.purebilibili.core.player.PlaybackMediaCache
import com.android.purebilibili.core.player.withDynamicScheduling
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.player.withVideoDecoderPreference
import com.android.purebilibili.core.player.VideoDecoderDiagnostics
=======
import com.android.purebilibili.core.player.withAppVideoDecoderDiagnostics
import com.android.purebilibili.core.player.withAppVideoDecoderPreference
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.player.withAppVideoDecoderDiagnostics
import com.android.purebilibili.core.player.withAppVideoDecoderPreference
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.store.DataSaverState
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.util.Logger
import com.android.purebilibili.feature.video.playback.policy.resolvePlaybackWakeMode
import com.android.purebilibili.feature.video.player.resolveHandleAudioFocusByPolicy
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withContext

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/** 构造与页面接管分开；播放器操作及事件仍绑定主线程 Looper。 */
internal fun createVideoDetailPlayer(context: Context): ExoPlayer {
=======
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
/** 统一应用媒体音频焦点、拔耳机自动暂停、快速 Seek 与唤醒锁策略，避免各播放器路径配置漂移。 */
internal fun ExoPlayer.Builder.applyAppPlaybackDefaults(
    context: Context,
    applyFastSeek: Boolean = true,
    wakeMode: Int = resolvePlaybackWakeMode(
        miniPlayerMode = SettingsManager.getMiniPlayerModeSync(context),
        stopPlaybackOnExit = SettingsManager.getStopPlaybackOnExitSync(context),
    ),
): ExoPlayer.Builder {
    val audioAttributes = AudioAttributes.Builder()
        .setUsage(C.USAGE_MEDIA)
        .setContentType(C.AUDIO_CONTENT_TYPE_MOVIE)
        .build()
    val audioFocusEnabled = SettingsManager.getAudioFocusEnabledSync(context)
    if (applyFastSeek) {
        val seekFastEnabled = com.android.purebilibili.core.store.PlayerSettingsCache.isSeekFastEnabled(context)
        setSeekParameters(
            if (seekFastEnabled) {
                androidx.media3.exoplayer.SeekParameters.CLOSEST_SYNC
            } else {
                androidx.media3.exoplayer.SeekParameters.DEFAULT
            }
        )
    }
    return setAudioAttributes(
        audioAttributes,
        resolveHandleAudioFocusByPolicy(audioFocusEnabled = audioFocusEnabled),
    )
        .setHandleAudioBecomingNoisy(true)
        .setWakeMode(wakeMode)
}

private data class BuiltVideoDetailPlayer(
    val player: ExoPlayer,
<<<<<<< HEAD
<<<<<<< HEAD
    val preferHardware: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val playbackSpeed: Float,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val playbackSpeed: Float,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val playbackSpeed: Float,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val playbackSpeed: Float,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val playbackSpeed: Float,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val playbackSpeed: Float,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
)

/** 构造与页面接管分开；播放器操作及事件仍绑定主线程 Looper。 */
internal fun createVideoDetailPlayer(context: Context): ExoPlayer {
    val built = buildVideoDetailPlayerRaw(context)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    built.player.setPlaybackSpeed(built.playbackSpeed)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    built.player.setPlaybackSpeed(built.playbackSpeed)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    built.player.setPlaybackSpeed(built.playbackSpeed)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    built.player.setPlaybackSpeed(built.playbackSpeed)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
    return VideoDecoderDiagnostics.attach(built.player, built.preferHardware, context)
}

private fun buildVideoDetailPlayerRaw(context: Context): BuiltVideoDetailPlayer {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    built.player.setPlaybackSpeed(built.playbackSpeed)
    return built.player.withAppVideoDecoderDiagnostics(context)
}

private fun buildVideoDetailPlayerRaw(context: Context): BuiltVideoDetailPlayer {
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val headers = mapOf(
        "Referer" to "https://www.bilibili.com",
        "User-Agent" to "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36"
    )
    val upstreamFactory = PlaybackHttpDataSourceFactory.create(
        headers = headers,
    )
    val dataSourceFactory: DataSource.Factory =
        PlaybackMediaCache.buildCachedDataSourceFactory(context, upstreamFactory)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val audioAttributes = AudioAttributes.Builder()
        .setUsage(C.USAGE_MEDIA)
        .setContentType(C.AUDIO_CONTENT_TYPE_MOVIE)
        .build()

    //  [性能优化] 使用 PlayerSettingsCache 直接从内存读取，避免 I/O
    val seekFastEnabled = com.android.purebilibili.core.store.PlayerSettingsCache.isSeekFastEnabled(context)
    val miniPlayerMode = SettingsManager.getMiniPlayerModeSync(context)
    val stopPlaybackOnExit = SettingsManager.getStopPlaybackOnExitSync(context)
    val audioFocusEnabled = SettingsManager.getAudioFocusEnabledSync(context)
=======
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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
    val bufferPolicy = resolvePlayerBufferPolicy(
        isOnWifi = DataSaverState.get(context).isOnWifi,
        resilient = SettingsManager.getResilientVideoBufferSync(context),
    )
    Logger.d(
        "VideoPlayerState",
        "🎬 BufferPolicy: min=${bufferPolicy.minBufferMs}, max=${bufferPolicy.maxBufferMs}, " +
            "start=${bufferPolicy.bufferForPlaybackMs}, rebuffer=${bufferPolicy.bufferForPlaybackAfterRebufferMs}, " +
            "firstQuarterMax=${bufferPolicy.earlyPlaybackMaxBufferMs}"
    )

<<<<<<< HEAD
    // 构造和诊断共用同一偏好快照，后台准备期间的设置变化不改写本实例的记录。
    val preferHardware = com.android.purebilibili.core.store.PlayerSettingsCache.isHwDecodeEnabled(context)
    val renderersFactory = com.android.purebilibili.core.player.createAppAudioRenderersFactory(context)
        .setExtensionRendererMode(androidx.media3.exoplayer.DefaultRenderersFactory.EXTENSION_RENDERER_MODE_ON)
        .withVideoDecoderPreference(preferHardware)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    return ExoPlayer.Builder(context)
=======
    val player = ExoPlayer.Builder(context)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    val playbackSpeed = SettingsManager.getPreferredPlaybackSpeedSync(context)
    val player = ExoPlayer.Builder(context)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val playbackSpeed = SettingsManager.getPreferredPlaybackSpeedSync(context)
    val player = ExoPlayer.Builder(context)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val playbackSpeed = SettingsManager.getPreferredPlaybackSpeedSync(context)
    val player = ExoPlayer.Builder(context)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val playbackSpeed = SettingsManager.getPreferredPlaybackSpeedSync(context)
    val player = ExoPlayer.Builder(context)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val renderersFactory = com.android.purebilibili.core.player.createAppAudioRenderersFactory(context)
        .setExtensionRendererMode(androidx.media3.exoplayer.DefaultRenderersFactory.EXTENSION_RENDERER_MODE_ON)
        .withAppVideoDecoderPreference(context)

    val playbackSpeed = SettingsManager.getPreferredPlaybackSpeedSync(context)
    val player = ExoPlayer.Builder(context)
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        .setLooper(android.os.Looper.getMainLooper())
        .setRenderersFactory(renderersFactory)
        .setMediaSourceFactory(DefaultMediaSourceFactory(dataSourceFactory))
        .withDynamicScheduling()
<<<<<<< HEAD
        // 前 1/4 使用当前缓冲偏好，之后按常规阈值预缓冲。
        .setLoadControl(
            createVideoLoadControl(bufferPolicy)
        )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        //  [性能优化] 快速 Seek：跳转到最近的关键帧而非精确位置
        .setSeekParameters(
            if (seekFastEnabled) {
                androidx.media3.exoplayer.SeekParameters.CLOSEST_SYNC
            } else {
                androidx.media3.exoplayer.SeekParameters.DEFAULT
            }
        )
        .setAudioAttributes(
            audioAttributes,
            resolveHandleAudioFocusByPolicy(audioFocusEnabled = audioFocusEnabled)
        )
        .setHandleAudioBecomingNoisy(true)
        .setWakeMode(
            resolvePlaybackWakeMode(
                miniPlayerMode = miniPlayerMode,
                stopPlaybackOnExit = stopPlaybackOnExit
            )
        )
        .build()
        .let { VideoDecoderDiagnostics.attach(it, preferHardware, context) }
=======
        .applyAppPlaybackDefaults(context)
        .build()
    return BuiltVideoDetailPlayer(player = player, preferHardware = preferHardware)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        .applyAppPlaybackDefaults(context)
        .build()
    return BuiltVideoDetailPlayer(player = player, preferHardware = preferHardware, playbackSpeed = playbackSpeed)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        .applyAppPlaybackDefaults(context)
        .build()
    return BuiltVideoDetailPlayer(player = player, preferHardware = preferHardware, playbackSpeed = playbackSpeed)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        .applyAppPlaybackDefaults(context)
        .build()
    return BuiltVideoDetailPlayer(player = player, preferHardware = preferHardware, playbackSpeed = playbackSpeed)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        .applyAppPlaybackDefaults(context)
        .build()
    return BuiltVideoDetailPlayer(player = player, preferHardware = preferHardware, playbackSpeed = playbackSpeed)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        .applyAppPlaybackDefaults(context)
        .build()
    return BuiltVideoDetailPlayer(player = player, playbackSpeed = playbackSpeed)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        // 统一复用 createVideoLoadControl(context)，确保低内存设备与弱网缓冲上限生效。
        .setLoadControl(
            createVideoLoadControl(context)
        )
        .applyAppPlaybackDefaults(context)
        .build()
    return BuiltVideoDetailPlayer(player = player, playbackSpeed = playbackSpeed)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}

/** 调用方持有未交接资源；取消创建也等待构造结束并在主线程释放。 */
internal suspend fun prepareVideoDetailPlayer(context: Context): PendingResource<ExoPlayer> {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var created: ExoPlayer? = null
=======
    val appContext = context.applicationContext
    var created: BuiltVideoDetailPlayer? = null
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    val appContext = context.applicationContext
    var created: BuiltVideoDetailPlayer? = null
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val appContext = context.applicationContext
    var created: BuiltVideoDetailPlayer? = null
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val appContext = context.applicationContext
    var created: BuiltVideoDetailPlayer? = null
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val appContext = context.applicationContext
    var created: BuiltVideoDetailPlayer? = null
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val appContext = context.applicationContext
    var created: BuiltVideoDetailPlayer? = null
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val appContext = context.applicationContext
    var created: BuiltVideoDetailPlayer? = null
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    var handedOff = false
    try {
        withContext(Dispatchers.Default) {
            created = com.android.purebilibili.core.ui.transition.VideoCardTransitionDiagnostics
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                .measureWork("player_construct") { createVideoDetailPlayer(context.applicationContext) }
        }
        val player = requireNotNull(created)
        val pending = PendingResource(player) { it.release() }
=======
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
                .measureWork("player_construct") { buildVideoDetailPlayerRaw(appContext) }
        }
        val built = requireNotNull(created)
        withContext(Dispatchers.Main.immediate) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            VideoDecoderDiagnostics.attach(built.player, built.preferHardware, appContext)
        }
        val pending = PendingResource(built.player) { it.release() }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
            built.player.setPlaybackSpeed(built.playbackSpeed)
            VideoDecoderDiagnostics.attach(built.player, built.preferHardware, appContext)
        }
        val pending = PendingResource(built.player) { it.release() }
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
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            built.player.setPlaybackSpeed(built.playbackSpeed)
            built.player.withAppVideoDecoderDiagnostics(appContext)
        }
        val pending = PendingResource(built.player) { it.release() }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        handedOff = true
        return pending
    } finally {
        if (!handedOff) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            withContext(NonCancellable + Dispatchers.Main.immediate) { created?.release() }
=======
            withContext(NonCancellable + Dispatchers.Main.immediate) { created?.player?.release() }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            withContext(NonCancellable + Dispatchers.Main.immediate) { created?.player?.release() }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            withContext(NonCancellable + Dispatchers.Main.immediate) { created?.player?.release() }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            withContext(NonCancellable + Dispatchers.Main.immediate) { created?.player?.release() }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            withContext(NonCancellable + Dispatchers.Main.immediate) { created?.player?.release() }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            withContext(NonCancellable + Dispatchers.Main.immediate) { created?.player?.release() }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            withContext(NonCancellable + Dispatchers.Main.immediate) { created?.player?.release() }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
    }
}
