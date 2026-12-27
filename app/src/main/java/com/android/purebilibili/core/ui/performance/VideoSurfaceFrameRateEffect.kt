@file:androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)

package com.android.purebilibili.core.ui.performance

import android.os.Build
import android.view.Surface
import android.view.SurfaceHolder
import android.view.SurfaceView
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.media3.common.Format
import androidx.media3.common.Player
import androidx.media3.exoplayer.DecoderReuseEvaluation
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.analytics.AnalyticsListener
import com.android.purebilibili.core.ui.adaptive.DeviceThermalBudgetState
import com.android.purebilibili.danmaku.engine.DanmakuFrameRateVote
import com.android.purebilibili.danmaku.engine.pinnedDisplayRefreshRateHz
import com.android.purebilibili.danmaku.engine.resolveDanmakuFrameRateVote
import com.android.purebilibili.danmaku.engine.shouldForceDanmakuRefreshSwitch
import com.android.purebilibili.danmaku.engine.stabilizeVideoFrameRateHz
import com.android.purebilibili.feature.video.danmaku.rememberDanmakuRefreshPreference
import com.android.purebilibili.feature.video.danmaku.rememberEffectiveUserDisplayModeId
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.feature.video.danmaku.rememberPlaybackDisplayMode
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.feature.video.danmaku.rememberPlaybackDisplayMode
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.feature.video.danmaku.rememberPlaybackDisplayMode
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.feature.video.danmaku.rememberPlaybackDisplayMode
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.feature.video.danmaku.rememberPlaybackDisplayMode
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.feature.video.danmaku.rememberPlaybackDisplayMode
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.feature.video.danmaku.resolveDanmakuTargetFrameRateHz

/**
 * 超分替换了播放器自己的输出面。播放中使用和弹幕相同的刷新率选择，
 * 包括热档和用户锁定的显示模式，不按片源帧率把面板收到 24/30Hz。
 */
@Composable
internal fun VideoSurfaceFrameRateEffect(
    player: ExoPlayer,
    surfaceView: SurfaceView?,
    active: Boolean,
) {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R || surfaceView == null || !active) return
    val host = surfaceView
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val refreshPreference = rememberDanmakuRefreshPreference()
    val effectiveUserLock = rememberEffectiveUserDisplayModeId()
    val thermalTier by DeviceThermalBudgetState.tierFlow.collectAsStateWithLifecycle()

    DisposableEffect(player, host, refreshPreference, effectiveUserLock, thermalTier) {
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
    val refreshPreference = rememberDanmakuRefreshPreference() ?: return
    val displayMode = rememberPlaybackDisplayMode(host)
    val sustainedJank = refreshPreference == com.android.purebilibili.danmaku.engine.DanmakuRefreshPreference.AUTO &&
        LocalRuntimeVisualGuard.current.value.downgraded
    val effectiveUserLock = rememberEffectiveUserDisplayModeId()
    val thermalTier by DeviceThermalBudgetState.tierFlow.collectAsStateWithLifecycle()

    DisposableEffect(player, host, refreshPreference, effectiveUserLock, thermalTier, displayMode, sustainedJank) {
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
        val holder = host.holder
        var appliedRate: Float? = null
        var appliedCompatibility = -1
        var stableVideoFps = 0f

        fun updateRate(reportedFps: Float = player.videoFormat?.frameRate ?: 0f) {
            if (!holder.surface.isValid) return
            stableVideoFps = stabilizeVideoFrameRateHz(stableVideoFps, reportedFps)
            val pinnedRefreshRateHz = host.pinnedDisplayRefreshRateHz(effectiveUserLock)
            val rate = resolveDanmakuTargetFrameRateHz(
                videoFrameRateHz = stableVideoFps,
                playbackSpeed = player.playbackParameters.speed,
                isPlaying = player.isPlaying,
                thermalTier = thermalTier,
                pinnedDisplayRefreshRateHz = pinnedRefreshRateHz,
                preference = refreshPreference,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                sustainedJank = sustainedJank,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                sustainedJank = sustainedJank,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                sustainedJank = sustainedJank,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                sustainedJank = sustainedJank,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                sustainedJank = sustainedJank,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                sustainedJank = sustainedJank,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            )
            val compatibility = processedSurfaceFrameRateCompatibility(
                rate = rate,
                pinnedRefreshRateHz = pinnedRefreshRateHz,
            )
            if (appliedRate == rate && appliedCompatibility == compatibility) return
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val changeStrategy = if (shouldForceDanmakuRefreshSwitch(rate)) {
                    Surface.CHANGE_FRAME_RATE_ALWAYS
                } else {
                    Surface.CHANGE_FRAME_RATE_ONLY_IF_SEAMLESS
                }
                holder.surface.setFrameRate(rate, compatibility, changeStrategy)
            } else {
                holder.surface.setFrameRate(rate, compatibility)
            }
            appliedRate = rate
            appliedCompatibility = compatibility
        }

        val surfaceCallback = object : SurfaceHolder.Callback {
            override fun surfaceCreated(holder: SurfaceHolder) {
                appliedRate = null
                appliedCompatibility = -1
                updateRate()
            }

            override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
                updateRate()
            }

            override fun surfaceDestroyed(holder: SurfaceHolder) {
                appliedRate = null
                appliedCompatibility = -1
            }
        }
        val listener = object : Player.Listener {
            override fun onEvents(player: Player, events: Player.Events) {
                updateRate()
            }
        }
        val analytics = object : AnalyticsListener {
            override fun onVideoInputFormatChanged(
                eventTime: AnalyticsListener.EventTime,
                format: Format,
                decoderReuseEvaluation: DecoderReuseEvaluation?,
            ) {
                updateRate(format.frameRate)
            }
        }
        holder.addCallback(surfaceCallback)
        player.addListener(listener)
        player.addAnalyticsListener(analytics)
        updateRate()
        onDispose {
            holder.removeCallback(surfaceCallback)
            player.removeListener(listener)
            player.removeAnalyticsListener(analytics)
            if (appliedRate != null && appliedRate != 0f && holder.surface.isValid) {
                holder.surface.setFrameRate(0f, Surface.FRAME_RATE_COMPATIBILITY_DEFAULT)
            }
        }
    }
}

private fun processedSurfaceFrameRateCompatibility(rate: Float, pinnedRefreshRateHz: Float): Int {
    return when (
        resolveDanmakuFrameRateVote(
            targetFrameRateHz = rate,
            pinnedDisplayRefreshRateHz = pinnedRefreshRateHz,
            atLeastSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.BAKLAVA,
        )
    ) {
        DanmakuFrameRateVote.DEFAULT -> Surface.FRAME_RATE_COMPATIBILITY_DEFAULT
        DanmakuFrameRateVote.EXACT -> Surface.FRAME_RATE_COMPATIBILITY_FIXED_SOURCE
        DanmakuFrameRateVote.AT_LEAST -> Surface.FRAME_RATE_COMPATIBILITY_AT_LEAST
    }
}
