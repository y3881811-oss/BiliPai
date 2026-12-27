@file:androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)

package com.android.purebilibili.feature.video.ui.section

import android.content.res.Configuration
import android.view.Surface
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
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
import android.view.SurfaceHolder
import android.view.SurfaceView
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.rememberUpdatedState
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.runtime.rememberUpdatedState
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.runtime.rememberUpdatedState
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.runtime.rememberUpdatedState
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.rememberUpdatedState
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.rememberUpdatedState
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.IntSize
import androidx.media3.common.Player
import androidx.media3.ui.PlayerView
import com.android.purebilibili.core.util.LocalAppWindowAdaptiveInfo
import com.android.purebilibili.core.util.Logger
import com.android.purebilibili.feature.video.danmaku.DanmakuManager
import com.android.purebilibili.feature.video.screen.LargeScreenFullscreenMorphDirection
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.feature.video.screen.LocalLargeScreenInWindowFullscreenMotion
import com.android.purebilibili.feature.video.state.VideoPlayerState
import com.android.purebilibili.feature.video.ui.components.cancelPlayerViewViewportRefresh
import com.android.purebilibili.feature.video.ui.components.schedulePlayerViewViewportRefresh
import com.android.purebilibili.feature.video.viewmodel.VideoPlaybackUiState
import kotlinx.coroutines.delay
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
import com.android.purebilibili.feature.video.screen.LocalCompanionVideoFillsWindow
import com.android.purebilibili.feature.video.screen.LocalLargeScreenInWindowFullscreenMotion
import com.android.purebilibili.feature.video.state.VideoPlayerState
import com.android.purebilibili.feature.video.ui.components.cancelPlayerViewViewportRefresh
import com.android.purebilibili.feature.video.ui.components.hasPausedSurfaceSize
import com.android.purebilibili.feature.video.ui.components.schedulePlayerViewViewportRefresh
import com.android.purebilibili.feature.video.viewmodel.VideoPlaybackUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeoutOrNull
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
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.isActive

// Success 状态可能先于 ExoPlayer.setMediaItem 可见；暂停态切合集时等待输出绑定就绪，
// 避免一次性检查 mediaItemCount=0 后永远错过 Surface 重绑。
private const val MEDIA_SWITCH_SURFACE_REBIND_ATTEMPTS = 40
private const val MEDIA_SWITCH_SURFACE_REBIND_INTERVAL_MS = 50L
private const val MEDIA_SWITCH_SURFACE_RETRY_ATTEMPTS = 2
private const val MEDIA_SWITCH_SURFACE_RETRY_INTERVAL_MS = 750L

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
@Composable
internal fun rememberLandscapeFullscreenViewport(
    enabled: Boolean,
): MutableState<IntSize>? {
    if (!enabled) return null
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    val displayContext = LocalAppWindowAdaptiveInfo.current.displayContext
    if (!shouldUsePlacedLandscapeFullscreenViewport(displayContext, isLandscape)) return null
    // A new fullscreen host must publish its own placement before recovery uses its size.
    return remember { mutableStateOf(IntSize.Zero) }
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
internal class PlayerViewportPlacement(val source: PlayerViewportSource) {
    var size by mutableStateOf(IntSize.Zero)
        private set

    fun onPlaced(measured: IntSize) {
        if (source == PlayerViewportSource.Placed && measured.width > 0 && measured.height > 0) {
            size = measured
        }
    }
}

@Composable
internal fun rememberPlayerViewportPlacement(
    isFullscreen: Boolean,
    isVerticalVideo: Boolean,
    enabled: Boolean,
): PlayerViewportPlacement {
    val companionFillsWindow = LocalCompanionVideoFillsWindow.current
    val source = if (enabled) {
        val orientation = LocalConfiguration.current.orientation
        val display = LocalAppWindowAdaptiveInfo.current.displayContext
        resolvePlayerViewportSource(
            isFullscreen = isFullscreen,
            companionFillsWindow = companionFillsWindow,
            usePlacedLandscapeViewport = shouldUsePlacedLandscapeFullscreenViewport(
                display, orientation == Configuration.ORIENTATION_LANDSCAPE,
            ),
<<<<<<< HEAD
<<<<<<< HEAD
            usePlacedPortraitViewport = isVerticalVideo &&
=======
            usePlacedPortraitViewport = (isVerticalVideo || isFullscreen) &&
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            usePlacedPortraitViewport = (isVerticalVideo || isFullscreen) &&
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                orientation == Configuration.ORIENTATION_PORTRAIT && !display.isInMultiWindowMode,
        )
    } else PlayerViewportSource.Native
    // 新布局单独接收放置结果，旧宿主的回调不能唤醒新宿主的输出恢复。
    return remember(isFullscreen, companionFillsWindow, source) { PlayerViewportPlacement(source) }
}

/**
 * 暂停后解码器没有下一帧可提交。固定已显示的缓冲区尺寸，让 SurfaceView 仅通过
 * 父层变换适配新视口。全屏切换不改变这个绑定，恢复播放或切换媒体时解除。
 */
@Composable
internal fun PausedVideoSurfaceSizeEffect(player: Player, view: PlayerView?, identity: String) {
    val surface = view?.videoSurfaceView as? SurfaceView ?: return
    DisposableEffect(player, surface, identity) {
        val holder = surface.holder
        val tag = com.android.purebilibili.R.id.video_player_paused_surface_size
        fun releaseSize() {
            if (!surface.hasPausedSurfaceSize()) return
            surface.setTag(tag, null)
            holder.setSizeFromLayout()
        }
        fun updateSize() {
            if (player.playWhenReady || player.playbackState != Player.STATE_READY) {
                releaseSize()
                return
            }
            if (surface.hasPausedSurfaceSize() || !holder.surface.isValid) return
            val frame = holder.surfaceFrame
            if (frame.width() <= 0 || frame.height() <= 0) return
            surface.setTag(tag, true)
            holder.setFixedSize(frame.width(), frame.height())
        }
        val listener = object : Player.Listener {
            override fun onPlayWhenReadyChanged(playWhenReady: Boolean, reason: Int) = updateSize()
            override fun onPlaybackStateChanged(playbackState: Int) = updateSize()
            override fun onRenderedFirstFrame() = updateSize()
        }
        val callback = object : SurfaceHolder.Callback {
            override fun surfaceCreated(holder: SurfaceHolder) = Unit
            override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) = updateSize()
            override fun surfaceDestroyed(holder: SurfaceHolder) = releaseSize()
        }
        player.addListener(listener)
        holder.addCallback(callback)
        updateSize()
        onDispose {
            holder.removeCallback(callback)
            player.removeListener(listener)
            releaseSize()
        }
    }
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

@Composable
internal fun VideoPlayerOutputRebindEffects(
    bvid: String,
    uiState: VideoPlaybackUiState,
    playerState: VideoPlayerState,
    playerViewState: State<PlayerView?>,
    videoOutputRouter: VideoOutputRouter,
    anime4kInputSurfaceState: State<Surface?>,
    shouldBindInlinePlayerView: Boolean,
    shouldUseAnime4kPipeline: Boolean,
    isFullscreen: Boolean,
    isInPipMode: Boolean,
    isPortraitFullscreen: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    landscapeFullscreenViewport: State<IntSize>?,
) {
    val playerViewRef by playerViewState
    val anime4kInputSurface by anime4kInputSurfaceState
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
    viewportPlacement: PlayerViewportPlacement,
) {
    val playerViewRef by playerViewState
    val anime4kInputSurface by anime4kInputSurfaceState
    // 同片竖屏返回与换片共用一次决策，避免再次替换刚接管的纹理。
    var returningFromPortrait by remember(playerState.player, bvid) { mutableStateOf(isPortraitFullscreen) }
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
    // 小窗或输出宿主变化时恢复绑定。横竖屏只修改视口，由现有 PlayerView 保持输出。
    LaunchedEffect(
        isInPipMode,
        playerViewRef,
        shouldBindInlinePlayerView
    ) {
        val player = playerState.player
        if (!shouldBindInlinePlayerView) {
            playerViewRef?.player = null
            return@LaunchedEffect
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        if (returningFromPortrait && !isInPipMode) return@LaunchedEffect
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        if (returningFromPortrait && !isInPipMode) return@LaunchedEffect
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        if (returningFromPortrait && !isInPipMode) return@LaunchedEffect
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        if (returningFromPortrait && !isInPipMode) return@LaunchedEffect
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        if (returningFromPortrait && !isInPipMode) return@LaunchedEffect
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (returningFromPortrait && !isInPipMode) return@LaunchedEffect
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        // 短后台跳过只作用于 ON_RESUME 恢复路径。
        val shouldRebindSurface = shouldRebindPlayerSurfaceOnForeground(
            hasPlayerView = playerViewRef != null,
            isInPipMode = isInPipMode,
            videoWidth = player.videoSize.width,
            videoHeight = player.videoSize.height,
            needsSurfaceRecovery = false
        )
        if (shouldRebindSurface) {
            playerViewRef?.let { playerView ->
                videoOutputRouter.rebindDirectSurfaceIfNeeded()
                Logger.d("VideoPlayerSection") {
                    "🎬 Foreground surface rebind applied to avoid audio-only resume"
                }
            }
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // 退出竖屏全屏：内联 PlayerView 保留实例、不经 key 重建，退出瞬间直接重绑
    // surface 恢复画面。注意不能用 router.rebindDirectSurfaceIfNeeded——router 的
    // shouldBindDirectPlayerView 由其它 effect 更新，与本 effect 无顺序保证，会 no-op
    // 导致黑屏；Anime4K 管线激活时仍走 router，避免与它的 surface 接管冲突。
    var wasPortraitFullscreenForSurfaceRebind by remember { mutableStateOf(false) }
    LaunchedEffect(
        isPortraitFullscreen,
        playerViewRef,
        shouldBindInlinePlayerView
    ) {
        val shouldRebind = shouldRebindInlineSurfaceAfterPortraitFullscreenExit(
            wasPortraitFullscreen = wasPortraitFullscreenForSurfaceRebind,
            isPortraitFullscreen = isPortraitFullscreen,
            shouldBindInlinePlayerView = shouldBindInlinePlayerView,
            hasPlayerView = playerViewRef != null,
        )
        wasPortraitFullscreenForSurfaceRebind = isPortraitFullscreen
        if (!shouldRebind) return@LaunchedEffect
        playerViewRef?.let { playerView ->
            if (shouldUseAnime4kPipeline) {
                videoOutputRouter.rebindDirectSurfaceIfNeeded()
            } else {
                rebindPlayerSurfaceIfNeeded(
                    playerView = playerView,
                    player = playerState.player,
                )
            }
            Logger.d("VideoPlayerSection") {
                "🎬 Portrait fullscreen exit: inline surface rebound without PlayerView rebuild"
            }
        }
    }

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
    // 内联与全屏宿主通过 movableContentOf 原地迁移同一 PlayerView：
    // 脱离旧宿主会清空 ExoPlayer 输出，重新挂载后 playerView.player 仍为同一引用导致 update 跳过。
    // 待新宿主完成当前帧布局、挂载与全屏缩放落定后再显式重绑 surface，避免退出/切换全屏后黑屏或停在旧尺寸。
    val fullscreenMotion = LocalLargeScreenInWindowFullscreenMotion.current
    var wasFullscreenForSurfaceRebind by remember { mutableStateOf(isFullscreen) }
    LaunchedEffect(
        isFullscreen,
        isPortraitFullscreen,
        isInPipMode,
        playerViewRef,
        shouldBindInlinePlayerView,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        landscapeFullscreenViewport,
=======
        viewportPlacement,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        viewportPlacement,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        viewportPlacement,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        viewportPlacement,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        viewportPlacement,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        viewportPlacement,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        fullscreenMotion,
    ) {
        val previousFullscreen = wasFullscreenForSurfaceRebind
        if (previousFullscreen == isFullscreen) return@LaunchedEffect
        val playerView = playerViewRef
        if (playerView == null) {
            if (!shouldBindInlinePlayerView || isPortraitFullscreen || isInPipMode) {
                wasFullscreenForSurfaceRebind = isFullscreen
            }
            return@LaunchedEffect
        }
        if (!shouldRebindInlineSurfaceAfterFullscreenToggle(
                wasFullscreen = previousFullscreen,
                isFullscreen = isFullscreen,
                isPortraitFullscreen = isPortraitFullscreen,
                isInPipMode = isInPipMode,
                shouldBindInlinePlayerView = shouldBindInlinePlayerView,
                hasPlayerView = true,
            )
        ) {
            wasFullscreenForSurfaceRebind = isFullscreen
            return@LaunchedEffect
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        landscapeFullscreenViewport?.let { placement ->
            snapshotFlow { placement.value }.first { it != IntSize.Zero }
=======
        if (viewportPlacement.source == PlayerViewportSource.AwaitingPane) return@LaunchedEffect
        if (viewportPlacement.source == PlayerViewportSource.Placed) {
            snapshotFlow { viewportPlacement.size }.first { it != IntSize.Zero }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        if (viewportPlacement.source == PlayerViewportSource.AwaitingPane) return@LaunchedEffect
        if (viewportPlacement.source == PlayerViewportSource.Placed) {
            snapshotFlow { viewportPlacement.size }.first { it != IntSize.Zero }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        if (viewportPlacement.source == PlayerViewportSource.AwaitingPane) return@LaunchedEffect
        if (viewportPlacement.source == PlayerViewportSource.Placed) {
            snapshotFlow { viewportPlacement.size }.first { it != IntSize.Zero }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        if (viewportPlacement.source == PlayerViewportSource.AwaitingPane) return@LaunchedEffect
        if (viewportPlacement.source == PlayerViewportSource.Placed) {
            snapshotFlow { viewportPlacement.size }.first { it != IntSize.Zero }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        if (viewportPlacement.source == PlayerViewportSource.AwaitingPane) return@LaunchedEffect
        if (viewportPlacement.source == PlayerViewportSource.Placed) {
            snapshotFlow { viewportPlacement.size }.first { it != IntSize.Zero }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (viewportPlacement.source == PlayerViewportSource.AwaitingPane) return@LaunchedEffect
        if (viewportPlacement.source == PlayerViewportSource.Placed) {
            snapshotFlow { viewportPlacement.size }.first { it != IntSize.Zero }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
        fullscreenMotion?.let { motion ->
            snapshotFlow { motion.direction }.first { it == LargeScreenFullscreenMorphDirection.None }
        }
        withFrameNanos { }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val activeView = playerViewState.value ?: return@LaunchedEffect
        val expectedViewport = landscapeFullscreenViewport?.value ?: IntSize.Zero
        wasFullscreenForSurfaceRebind = isFullscreen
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
        val activeView = playerViewState.value?.takeIf { it === playerView } ?: return@LaunchedEffect
        val expectedViewport = viewportPlacement.size
        wasFullscreenForSurfaceRebind = isFullscreen
        val pausedSurface = activeView.videoSurfaceView as? SurfaceView
        if (pausedSurface != null && pausedSurface.hasPausedSurfaceSize() &&
            pausedSurface.holder.surface.isValid && activeView.player === playerState.player
        ) {
            // 同一暂停输出无需先清空再挂载，视口同步仍由 VideoPlayerViewportSyncEffect 处理。
            playerState.player.setVideoSurfaceView(pausedSurface)
            return@LaunchedEffect
        }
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
        if (shouldUseAnime4kPipeline) {
            videoOutputRouter.rebindDirectSurfaceIfNeeded(expectedViewport)
        } else {
            rebindPlayerSurfaceIfNeeded(
                playerView = activeView,
                player = playerState.player,
                expectedViewport = expectedViewport,
            )
        }
        val player = playerState.player
        if (shouldKickPlaybackAfterSurfaceRecovery(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                playWhenReady = player.playWhenReady,
                isPlaying = player.isPlaying,
                playbackState = player.playbackState,
                hasPlaybackResumeIntent = player.playWhenReady,
            )
        ) {
            player.play()
        }
        Logger.d("VideoPlayerSection") {
            "🎬 Fullscreen transition surface rebind: $previousFullscreen -> $isFullscreen, " +
                "surface=${activeView.videoSurfaceView?.javaClass?.simpleName}, viewport=$expectedViewport"
        }
    }

    // 合集/页内换片：bvid 或 Success 媒体就绪后强制重绑 surface，避免只听声音、画面黑屏。
    val successPlaybackIdentity = (uiState as? VideoPlaybackUiState.Success)?.let { success ->
        "${success.info.bvid}_${success.info.cid}_${success.playUrl.hashCode()}"
    }
    LaunchedEffect(
        bvid,
        successPlaybackIdentity,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        isPortraitFullscreen,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        isPortraitFullscreen,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        isPortraitFullscreen,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        isPortraitFullscreen,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        isPortraitFullscreen,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        isPortraitFullscreen,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        playerState.player,
        videoOutputRouter,
        playerViewRef,
        shouldBindInlinePlayerView,
        isInPipMode
    ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
        if (isPortraitFullscreen) {
            returningFromPortrait = true
            return@LaunchedEffect
        }
        if (returningFromPortrait) {
            val info = (uiState as? VideoPlaybackUiState.Success)?.info
            returningFromPortrait = !isInPipMode && info != null && matchesPortraitExitMedia(
                info.bvid, info.cid, playerState.player.currentMediaItem?.mediaId,
            )
        }
        if (shouldRebindInlineSurfaceAfterPortraitFullscreenExit(
                wasPortraitFullscreen = returningFromPortrait,
                isPortraitFullscreen = isPortraitFullscreen,
                shouldBindInlinePlayerView = shouldBindInlinePlayerView,
                hasPlayerView = playerViewRef != null,
            )
        ) {
            // AndroidView.update 已将共享播放器交给详情。等本次布局提交，仅补上未完成的绑定。
            withFrameNanos { }
            val view = playerViewState.value?.takeIf { it === playerViewRef } ?: return@LaunchedEffect
            returningFromPortrait = false
            if (!shouldUseAnime4kPipeline && view.player !== playerState.player) {
                rebindPlayerSurfaceIfNeeded(view, playerState.player, expectedViewport = viewportPlacement.size)
            }
            return@LaunchedEffect
        }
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
        var waitAttempts = 0
        while (isActive) {
            val player = playerState.player
            when (
                resolveMediaSwitchSurfaceRebindAction(
                    hasSuccessPlaybackIdentity = !successPlaybackIdentity.isNullOrBlank(),
                    shouldBindInlinePlayerView = shouldBindInlinePlayerView,
                    isInPipMode = isInPipMode,
                    hasPlayerView = playerViewRef != null,
                    mediaItemCount = player.mediaItemCount
                )
            ) {
                MediaSwitchSurfaceRebindAction.SKIP -> return@LaunchedEffect
                MediaSwitchSurfaceRebindAction.WAIT_FOR_OUTPUT -> {
                    if (waitAttempts >= MEDIA_SWITCH_SURFACE_REBIND_ATTEMPTS) {
                        Logger.w(
                            "VideoPlayerSection",
                            "⚠️ Media switch surface rebind timed out: " +
                                "bvid=$bvid identity=$successPlaybackIdentity"
                        )
                        return@LaunchedEffect
                    }
                    waitAttempts += 1
                    delay(MEDIA_SWITCH_SURFACE_REBIND_INTERVAL_MS)
                }
                MediaSwitchSurfaceRebindAction.REBIND -> break
            }
        }
        val player = playerState.player
        videoOutputRouter.update(
            playerView = playerViewRef,
            inputSurface = anime4kInputSurface,
            shouldBindDirectPlayerView = shouldBindInlinePlayerView,
            shouldUseAnime4K = shouldUseAnime4kPipeline
        )
        videoOutputRouter.rebindDirectSurfaceIfNeeded()
        if (
            shouldKickPlaybackAfterSurfaceRecovery(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                playWhenReady = player.playWhenReady,
                isPlaying = player.isPlaying,
                playbackState = player.playbackState,
                hasPlaybackResumeIntent = player.playWhenReady
            )
        ) {
            player.play()
        }
        Logger.d("VideoPlayerSection") {
            "🎬 In-page media switch surface rebind: bvid=$bvid identity=$successPlaybackIdentity"
        }

        // Some ROMs accept the first rebind while the new decoder output is not ready yet.
        // Audio and Compose gestures then continue normally, but no frame reaches PlayerView.
        // Retry only while the same keyed media identity is READY and still has no first-frame
        // callback. A new identity cancels this effect before it can touch the next video.
        repeat(MEDIA_SWITCH_SURFACE_RETRY_ATTEMPTS) { retryIndex ->
            delay(MEDIA_SWITCH_SURFACE_RETRY_INTERVAL_MS)
            val currentPlayer = playerState.player
            val hasRenderedFirstFrame = playerState.hasRenderedFirstFrame.value
            if (
                !hasRenderedFirstFrame &&
                currentPlayer.playWhenReady &&
                currentPlayer.playbackState == Player.STATE_BUFFERING
            ) {
                return@repeat
            }
            if (!shouldRetryMediaSwitchSurfaceRebind(
                    hasRenderedFirstFrame = hasRenderedFirstFrame,
                    shouldBindInlinePlayerView = shouldBindInlinePlayerView,
                    isInPipMode = isInPipMode,
                    hasPlayerView = playerViewRef != null,
                    playWhenReady = currentPlayer.playWhenReady,
                    playbackState = currentPlayer.playbackState
                )
            ) {
                return@LaunchedEffect
            }
            videoOutputRouter.update(
                playerView = playerViewRef,
                inputSurface = anime4kInputSurface,
                shouldBindDirectPlayerView = shouldBindInlinePlayerView,
                shouldUseAnime4K = shouldUseAnime4kPipeline
            )
            videoOutputRouter.rebindDirectSurfaceIfNeeded()
            Logger.w(
                "VideoPlayerSection",
                "⚠️ Retrying media-switch surface rebind ${retryIndex + 1}/" +
                    "$MEDIA_SWITCH_SURFACE_RETRY_ATTEMPTS: identity=$successPlaybackIdentity"
            )
        }
    }
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
@Composable
internal fun VideoPlayerForegroundRecoveryEffects(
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
/** 只在直出首帧时记录。SurfaceView 的底层缓冲区重建后，同一个 View 也需要重新确认。 */
internal class RenderedVideoOutput {
    var identity: Any? = null

    fun needsRebind(attachedToPlayer: Boolean, hasFrame: Boolean, current: Any?): Boolean =
        !attachedToPlayer || !hasFrame || current == null || identity != current
}

@Composable
internal fun VideoPlayerForegroundRecoveryEffects(
    ownsDirectOutput: Boolean,
    renderedOutput: RenderedVideoOutput,
    hasOutputFrame: State<Boolean>,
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
    bvid: String,
    playerState: VideoPlayerState,
    playerViewState: State<PlayerView?>,
    videoOutputRouter: VideoOutputRouter,
    danmakuManager: DanmakuManager,
    shouldBindInlinePlayerView: Boolean,
    isInPipMode: Boolean,
    predictiveBackCancelRecoveryGeneration: Int,
    foregroundRecoveryGeneration: Int,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    playbackIdentity: String,
    directVideoActive: Boolean,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    playbackIdentity: String,
    directVideoActive: Boolean,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    playbackIdentity: String,
    directVideoActive: Boolean,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    playbackIdentity: String,
    directVideoActive: Boolean,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    playbackIdentity: String,
    directVideoActive: Boolean,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    playbackIdentity: String,
    directVideoActive: Boolean,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    foregroundRecoveryNeedsSurface: () -> Boolean,
    hasRenderedFirstFrameSinceForegroundRecovery: () -> Boolean,
    foregroundRecoveryStartedAtMs: () -> Long,
    foregroundRecoveryStartPositionMs: () -> Long,
) {
    val playerViewRef by playerViewState
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var handledBackCancelRecovery by remember(bvid, playerState) { mutableIntStateOf(0) }
    LaunchedEffect(
        predictiveBackCancelRecoveryGeneration,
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
    // 取消事件属于当时的输出。重建宿主或同页换片不重放旧事件。
    var handledBackCancelRecovery by remember(bvid, playerState, playbackIdentity) {
        mutableIntStateOf(predictiveBackCancelRecoveryGeneration)
    }
    LaunchedEffect(
        predictiveBackCancelRecoveryGeneration,
        ownsDirectOutput,
        directVideoActive,
        playbackIdentity,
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
        playerViewRef,
        shouldBindInlinePlayerView,
        isInPipMode
    ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (predictiveBackCancelRecoveryGeneration == handledBackCancelRecovery ||
            !shouldRecoverInlinePlayerAfterPredictiveBackCancel(
                recoveryGeneration = predictiveBackCancelRecoveryGeneration,
                hasPlayerView = playerViewRef != null,
                shouldBindInlinePlayerView = shouldBindInlinePlayerView,
                isInPipMode = isInPipMode
            )
        ) {
            return@LaunchedEffect
        }
        handledBackCancelRecovery = predictiveBackCancelRecoveryGeneration
        val player = playerState.player
        playerViewRef?.let { playerView ->
            videoOutputRouter.rebindDirectSurfaceIfNeeded()
        }
        if (shouldKickPlaybackAfterSurfaceRecovery(
<<<<<<< HEAD
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
                playWhenReady = player.playWhenReady,
                isPlaying = player.isPlaying,
                playbackState = player.playbackState,
                hasPlaybackResumeIntent = true
            )
        ) {
            player.play()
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
        if (predictiveBackCancelRecoveryGeneration == handledBackCancelRecovery) return@LaunchedEffect
        if (!shouldRecoverInlinePlayerAfterPredictiveBackCancel(
                recoveryGeneration = predictiveBackCancelRecoveryGeneration,
                hasPlayerView = playerViewRef != null,
                shouldBindInlinePlayerView = shouldBindInlinePlayerView,
                isInPipMode = isInPipMode,
            )
        ) {
            if (isInPipMode || !shouldBindInlinePlayerView) {
                handledBackCancelRecovery = predictiveBackCancelRecoveryGeneration
            }
            return@LaunchedEffect
        }
        // 直出等待当前页恢复活跃。增强管线和听视频只同步时间线，不把事件留给之后的直出。
        if (ownsDirectOutput && !directVideoActive) return@LaunchedEffect
        val view = playerViewRef ?: return@LaunchedEffect
        val player = playerState.player
        handledBackCancelRecovery = predictiveBackCancelRecoveryGeneration
        val rebind = ownsDirectOutput && renderedOutput.needsRebind(
            attachedToPlayer = view.isAttachedToWindow && view.player === player,
            hasFrame = hasOutputFrame.value,
            current = view.outputIdentity(),
        )
        if (rebind) {
            videoOutputRouter.rebindDirectSurfaceIfNeeded()
            if (shouldKickPlaybackAfterSurfaceRecovery(
                    suppressionReason = player.playbackSuppressionReason,
                    playWhenReady = player.playWhenReady,
                    isPlaying = player.isPlaying,
                    playbackState = player.playbackState,
                    hasPlaybackResumeIntent = true,
                )
            ) player.play()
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
        danmakuManager.recoverAfterForeground(
            positionMs = player.currentPosition.coerceAtLeast(0L),
            playWhenReady = player.playWhenReady,
            playbackState = player.playbackState,
            preserveTimeline = true
        )
        Logger.d("VideoPlayerSection") {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            "↩️ Predictive back cancel restored current video surface: " +
=======
            "↩️ Predictive back cancel: rebind=$rebind, " +
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            "↩️ Predictive back cancel: rebind=$rebind, " +
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            "↩️ Predictive back cancel: rebind=$rebind, " +
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            "↩️ Predictive back cancel: rebind=$rebind, " +
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            "↩️ Predictive back cancel: rebind=$rebind, " +
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            "↩️ Predictive back cancel: rebind=$rebind, " +
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                "generation=$predictiveBackCancelRecoveryGeneration, pos=${player.currentPosition}"
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
    var handledGeneration by remember { mutableIntStateOf(0) }
    val directActive by rememberUpdatedState(directVideoActive)
    val currentIdentity by rememberUpdatedState(playbackIdentity)
    val currentPlayer by rememberUpdatedState(playerState.player)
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
    LaunchedEffect(
        foregroundRecoveryGeneration,
        playerViewRef,
        shouldBindInlinePlayerView,
        isInPipMode
    ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (foregroundRecoveryGeneration <= 0) return@LaunchedEffect
=======
        if (foregroundRecoveryGeneration <= 0 || handledGeneration == foregroundRecoveryGeneration) return@LaunchedEffect
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        if (foregroundRecoveryGeneration <= 0 || handledGeneration == foregroundRecoveryGeneration) return@LaunchedEffect
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        if (foregroundRecoveryGeneration <= 0 || handledGeneration == foregroundRecoveryGeneration) return@LaunchedEffect
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        if (foregroundRecoveryGeneration <= 0 || handledGeneration == foregroundRecoveryGeneration) return@LaunchedEffect
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        if (foregroundRecoveryGeneration <= 0 || handledGeneration == foregroundRecoveryGeneration) return@LaunchedEffect
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (foregroundRecoveryGeneration <= 0 || handledGeneration == foregroundRecoveryGeneration) return@LaunchedEffect
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        if (!shouldStartForegroundSurfaceRecovery(
                hasPlayerView = playerViewRef != null,
                shouldBindInlinePlayerView = shouldBindInlinePlayerView,
                isInPipMode = isInPipMode,
                needsSurfaceRecovery = foregroundRecoveryNeedsSurface(),
                videoWidth = playerState.player.videoSize.width,
                videoHeight = playerState.player.videoSize.height
            )
        ) {
            return@LaunchedEffect
        }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        delay(FOREGROUND_SURFACE_RECOVERY_DELAY_MS)
        val player = playerState.player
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
        val player = playerState.player
        val pausedAtResume = !player.playWhenReady && directActive
        if (pausedAtResume) handledGeneration = foregroundRecoveryGeneration
        val media = player.currentMediaItem
        delay(FOREGROUND_SURFACE_RECOVERY_DELAY_MS)
        if (pausedAtResume) {
            val view = playerViewRef ?: return@LaunchedEffect
            if (!directActive || currentIdentity != playbackIdentity || currentPlayer !== player ||
                hasRenderedFirstFrameSinceForegroundRecovery() ||
                player.currentMediaItem != media
            ) return@LaunchedEffect
            recoverPausedVideoOutput(
                player = player,
                view = view,
                active = {
                    directActive && playerViewState.value === view &&
                        currentIdentity == playbackIdentity && currentPlayer === player
                },
                rebind = { videoOutputRouter.rebindDirectSurfaceIfNeeded() },
            )
            return@LaunchedEffect
        }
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
        playerViewRef?.let { playerView ->
            videoOutputRouter.rebindDirectSurfaceIfNeeded()
            Logger.d("VideoPlayerSection") {
                "🎬 Foreground recovery retry: surface=${playerView.videoSurfaceView?.javaClass?.simpleName}, " +
                    "pos=${player.currentPosition}, state=${player.playbackState}, playing=${player.isPlaying}"
            }
        }
        if (shouldKickPlaybackAfterSurfaceRecovery(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                playWhenReady = player.playWhenReady,
                isPlaying = player.isPlaying,
                playbackState = player.playbackState,
                hasPlaybackResumeIntent = true
            )
        ) {
            player.play()
            Logger.d("VideoPlayerSection") {
                "▶️ Foreground recovery kicked playback to rebuild render chain"
            }
        }
        danmakuManager.recoverAfterForeground(
            positionMs = player.currentPosition.coerceAtLeast(0L),
            playWhenReady = player.playWhenReady,
            playbackState = player.playbackState,
            preserveTimeline = !foregroundRecoveryNeedsSurface()
        )

        delay(FOREGROUND_SURFACE_RECOVERY_TIMEOUT_MS)
        if (!shouldLogForegroundSurfaceRecoveryTimeout(
                hasRenderedFirstFrameSinceRecovery = hasRenderedFirstFrameSinceForegroundRecovery(),
                playWhenReady = player.playWhenReady,
                playbackState = player.playbackState
            )
        ) {
            return@LaunchedEffect
        }

        val elapsedMs = (android.os.SystemClock.elapsedRealtime() - foregroundRecoveryStartedAtMs())
            .coerceAtLeast(0L)
        val advancedPositionMs = (player.currentPosition - foregroundRecoveryStartPositionMs())
            .coerceAtLeast(0L)
        Logger.w(
            "VideoPlayerSection",
            "⚠️ Foreground recovery still missing first frame after ${elapsedMs}ms: " +
                "state=${player.playbackState}, playing=${player.isPlaying}, playWhenReady=${player.playWhenReady}, " +
                "pos=${player.currentPosition}, advanced=${advancedPositionMs}, buffered=${player.bufferedPosition}, " +
                "surface=${playerViewRef?.videoSurfaceView?.javaClass?.simpleName}, viewAttached=${playerViewRef?.isAttachedToWindow}"
        )

        playerViewRef?.let { playerView ->
            videoOutputRouter.rebindDirectSurfaceIfNeeded()
        }
        if (shouldKickPlaybackAfterSurfaceRecovery(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                suppressionReason = player.playbackSuppressionReason,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                playWhenReady = player.playWhenReady,
                isPlaying = player.isPlaying,
                playbackState = player.playbackState,
                hasPlaybackResumeIntent = true
            )
        ) {
            player.play()
        }
    }
}

@Composable
internal fun VideoPlayerViewportSyncEffect(
    playerViewRef: PlayerView?,
    player: Player,
    viewportWidth: Int,
    viewportHeight: Int,
    targetResizeMode: Int,
    isFullscreen: Boolean,
    isPortraitFullscreen: Boolean,
    videoWidth: Int,
    videoHeight: Int,
    measuredPlayerViewportSize: State<IntSize>,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    landscapeFullscreenViewport: State<IntSize>?,
    isTransitionActive: Boolean,
) {
    DisposableEffect(playerViewRef) {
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
    viewportPlacement: PlayerViewportPlacement,
    isTransitionActive: Boolean,
) {
    DisposableEffect(playerViewRef, viewportPlacement) {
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
        val view = playerViewRef
        onDispose { view?.let(::cancelPlayerViewViewportRefresh) }
    }

    val fullscreenMotion = LocalLargeScreenInWindowFullscreenMotion.current
    val isLargeScreenFullscreenMorphActive = fullscreenMotion != null &&
        fullscreenMotion.direction != LargeScreenFullscreenMorphDirection.None
    val usesMeasuredFullscreenViewport =
        fullscreenMotion != null && isFullscreen && !isLargeScreenFullscreenMorphActive
    var wasLargeScreenFullscreenMorphActive by remember { mutableStateOf(false) }

    // 上滑全屏 / 比例切换 / 平板窗口内全屏缩放落定：容器尺寸与 resizeMode 可能不同步。
    // Media3 仅在 mode 变化时 remeasure；FILL 右下黑边多为旧 measure 或缩放层同步残留。
    LaunchedEffect(
        playerViewRef,
        player,
        viewportWidth,
        viewportHeight,
        targetResizeMode,
        isFullscreen,
        isPortraitFullscreen,
        videoWidth,
        videoHeight,
        measuredPlayerViewportSize,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        landscapeFullscreenViewport,
=======
        viewportPlacement,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        viewportPlacement,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        viewportPlacement,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        viewportPlacement,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        viewportPlacement,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        viewportPlacement,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        isTransitionActive,
        isLargeScreenFullscreenMorphActive,
        usesMeasuredFullscreenViewport,
    ) {
        val settledFromFullscreenMorph =
            wasLargeScreenFullscreenMorphActive && !isLargeScreenFullscreenMorphActive
        wasLargeScreenFullscreenMorphActive = isLargeScreenFullscreenMorphActive
        val playerView = playerViewRef ?: return@LaunchedEffect
        // Card morph / in-window fullscreen morph changes the visual bounds, not the playback viewport.
        // Recover once the gesture/animation settles, including cancelled back.
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (isTransitionActive || isLargeScreenFullscreenMorphActive) {
=======
        if (viewportPlacement.source == PlayerViewportSource.AwaitingPane ||
            isTransitionActive || isLargeScreenFullscreenMorphActive
        ) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        if (isPortraitFullscreen || viewportPlacement.source == PlayerViewportSource.AwaitingPane ||
            isTransitionActive || isLargeScreenFullscreenMorphActive
        ) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        if (isPortraitFullscreen || viewportPlacement.source == PlayerViewportSource.AwaitingPane ||
            isTransitionActive || isLargeScreenFullscreenMorphActive
        ) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        if (isPortraitFullscreen || viewportPlacement.source == PlayerViewportSource.AwaitingPane ||
            isTransitionActive || isLargeScreenFullscreenMorphActive
        ) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        if (isPortraitFullscreen || viewportPlacement.source == PlayerViewportSource.AwaitingPane ||
            isTransitionActive || isLargeScreenFullscreenMorphActive
        ) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (isPortraitFullscreen || viewportPlacement.source == PlayerViewportSource.AwaitingPane ||
            isTransitionActive || isLargeScreenFullscreenMorphActive
        ) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            cancelPlayerViewViewportRefresh(playerView)
            return@LaunchedEffect
        }
        var forceRefresh = settledFromFullscreenMorph
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        // 横屏大屏使用全屏宿主的实际放置尺寸；折叠外屏保留缩放落定后的视口。
        // 手机旋转仍按 AndroidView 的原生布局补测，避免写回旋转前的 Compose 尺寸。
        snapshotFlow { landscapeFullscreenViewport?.value ?: measuredPlayerViewportSize.value }.collect { measured ->
            val expectedViewport = when {
                landscapeFullscreenViewport != null -> {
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
        // 分栏与全屏按播放区域实际放置尺寸同步，保留比例、黑边和侧栏避让。
        val usePlacement = viewportPlacement.source == PlayerViewportSource.Placed
        snapshotFlow {
            if (usePlacement) viewportPlacement.size else measuredPlayerViewportSize.value
        }.collect { measured ->
            val expectedViewport = when {
                usePlacement -> {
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
                    if (measured == IntSize.Zero) return@collect
                    measured
                }
                usesMeasuredFullscreenViewport -> IntSize(viewportWidth, viewportHeight)
                else -> IntSize.Zero
            }
            schedulePlayerViewViewportRefresh(
                playerView = playerView,
                resizeMode = targetResizeMode,
                expectedWidth = expectedViewport.width,
                expectedHeight = expectedViewport.height,
                videoWidth = videoWidth,
                videoHeight = videoHeight,
                force = forceRefresh,
            )
            forceRefresh = false
        }
    }
}
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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

private class SurfaceOutputGenerationTracker : SurfaceHolder.Callback {
    var generation: Long = 0L
        private set

    override fun surfaceCreated(holder: SurfaceHolder) {
        generation += 1L
    }

    override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) = Unit

    override fun surfaceDestroyed(holder: SurfaceHolder) {
        generation += 1L
    }
}

private fun SurfaceView.outputSurfaceGeneration(): Long {
    val tagId = com.android.purebilibili.R.id.video_player_surface_output_generation
    val existing = getTag(tagId) as? SurfaceOutputGenerationTracker
    if (existing != null) return existing.generation
    val created = SurfaceOutputGenerationTracker()
    setTag(tagId, created)
    holder.addCallback(created)
    return created.generation
}

// SurfaceView 的 Java 对象可以复用，通过公开 SurfaceHolder.Callback 追踪底层 Surface 重建代次。
internal fun PlayerView.outputIdentity(): Any? = when (val view = videoSurfaceView) {
    is SurfaceView -> view.holder.surface.takeIf { it.isValid }?.let {
        System.identityHashCode(it) to view.outputSurfaceGeneration()
    }
    is android.view.TextureView -> view.surfaceTexture?.takeUnless { it.isReleased }?.let { System.identityHashCode(it) }
    else -> null
}

internal fun shouldRestorePausedVideo(
    directVideo: Boolean,
    playWhenReady: Boolean,
    stopped: Boolean,
    outputLost: Boolean,
): Boolean = directVideo && !playWhenReady && (stopped || outputLost)

internal fun shouldRecoverMissingPausedOutput(
    sameOutput: Boolean,
    hasFrame: Boolean,
    playing: Boolean,
    advanced: Boolean,
): Boolean = sameOutput && !hasFrame && playing && advanced

/** 主线程调用。只观察本次输出，暂停和缓冲不计入首帧超时。 */
internal suspend fun recoverPausedVideoOutput(
    player: Player,
    view: PlayerView,
    active: () -> Boolean,
    rebind: () -> Unit,
) {
    if (!active()) return
    val media = player.currentMediaItem
    var playing by mutableStateOf(player.isPlaying)
    var finished by mutableStateOf(false)
    val listener = object : Player.Listener {
        override fun onIsPlayingChanged(isPlaying: Boolean) { playing = isPlaying }
        override fun onRenderedFirstFrame() {
            if (view.player === player && view.isAttachedToWindow) finished = true
        }
        override fun onMediaItemTransition(item: androidx.media3.common.MediaItem?, reason: Int) {
            finished = true
        }
    }
    player.addListener(listener)
    try {
        rebind()
        while (!finished && active()) {
            snapshotFlow { playing || finished || !active() }.first { it }
            if (finished || !active()) return
            val start = player.currentPosition
            val interrupted = withTimeoutOrNull(FOREGROUND_SURFACE_RECOVERY_TIMEOUT_MS) {
                snapshotFlow { !playing || finished || !active() }.first { it }
            }
            if (interrupted == true) continue
            if (shouldRecoverMissingPausedOutput(
                    sameOutput = active() && view.player === player && view.isShown &&
                        player.currentMediaItem == media,
                    hasFrame = finished,
                    playing = player.isPlaying,
                    advanced = player.currentPosition > start,
                )
            ) rebind()
            return
        }
    } finally {
        player.removeListener(listener)
    }
}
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
