package com.android.purebilibili.feature.video.ui.section

import android.content.Context
<<<<<<< HEAD
<<<<<<< HEAD
=======
import android.content.res.Configuration
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import android.content.res.Configuration
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import android.view.Surface
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.LaunchedEffect
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.runtime.LaunchedEffect
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.runtime.LaunchedEffect
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.runtime.LaunchedEffect
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.LaunchedEffect
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.LaunchedEffect
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import kotlinx.coroutines.delay
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import kotlinx.coroutines.delay
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import kotlinx.coroutines.delay
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import kotlinx.coroutines.delay
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import kotlinx.coroutines.delay
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import kotlinx.coroutines.delay
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.onSizeChanged
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.ui.platform.LocalConfiguration
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.platform.LocalConfiguration
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.unit.IntSize
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.media3.ui.PlayerView
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.ui.foldable.ReportActiveFoldableSurfaceView
import com.android.purebilibili.core.ui.transition.LocalVideoCardTransitionBackgroundState
import com.android.purebilibili.core.ui.transition.VideoCardTransitionBackgroundPhase
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.util.LocalAppWindowAdaptiveInfo
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.util.LocalAppWindowAdaptiveInfo
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.util.LocalAppWindowAdaptiveInfo
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.util.LocalAppWindowAdaptiveInfo
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.util.LocalAppWindowAdaptiveInfo
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.util.LocalAppWindowAdaptiveInfo
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.feature.anime4k.gl.Anime4KGLSurfaceView
import com.android.purebilibili.feature.video.ambient.AmbientPresentation
import com.android.purebilibili.feature.video.ambient.BindPlayerAmbient
import com.android.purebilibili.feature.video.ambient.PlayerAmbientGlow
import com.android.purebilibili.feature.video.player.MiniPlayerManager
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.feature.video.screen.LocalCompanionVideoFillsWindow
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.feature.video.screen.LocalCompanionVideoFillsWindow
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.feature.video.screen.LocalCompanionVideoFillsWindow
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.feature.video.screen.LocalCompanionVideoFillsWindow
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
import com.android.purebilibili.feature.video.screen.LocalLargeScreenInWindowFullscreenMotion
=======
import com.android.purebilibili.feature.video.screen.LocalCompanionVideoFillsWindow
import com.android.purebilibili.feature.video.screen.LocalLargeScreenInWindowFullscreenMotion
import com.android.purebilibili.feature.video.screen.LocalPortraitInWindowFullscreenMotion
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.feature.video.screen.LocalCompanionVideoFillsWindow
import com.android.purebilibili.feature.video.screen.LocalLargeScreenInWindowFullscreenMotion
import com.android.purebilibili.feature.video.screen.LocalPortraitInWindowFullscreenMotion
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.feature.video.state.VideoPlayerState
import com.android.purebilibili.feature.video.ui.components.VideoAspectRatio
import com.android.purebilibili.feature.video.ui.components.resolvePlayerHandoffContentScale
import com.android.purebilibili.feature.video.ui.components.resolvePlayerViewportAspectRatio
import com.android.purebilibili.feature.video.ui.components.resolveVideoViewportLayout
import com.android.purebilibili.feature.video.ui.components.shouldUseFillMaxPlayerViewport
import com.android.purebilibili.feature.video.ui.components.toAnime4KDisplayScaleMode
import com.android.purebilibili.feature.video.ui.overlay.InlineVideoStatusBarState
import com.android.purebilibili.feature.video.ui.overlay.LocalVideoMiniPlayerMotion
import com.android.purebilibili.feature.video.ui.overlay.LocalVideoWindowReturnCapture
import com.android.purebilibili.feature.video.viewmodel.VideoPlaybackUiState
import com.android.purebilibili.plugin.sdk.Anime4KConfig

@Stable
internal class VideoPlayerOutputStageParams(
    val context: Context,
    val playerState: VideoPlayerState,
    val uiState: VideoPlaybackUiState,
    val bvid: String,
    val currentPlaybackIdentity: String,
    val currentQualityId: Int,
    val requiresHdrSurface: Boolean,
    val useTextureSurface: Boolean,
    val effectiveSharedSurfaceVisible: Boolean,
    val sharedSurfaceVisible: Boolean,
    val isPlayerSurfaceReady: Boolean,
    val isFullscreen: Boolean,
    val isPortraitFullscreen: Boolean,
    val isInPipMode: Boolean,
    val isAudioOnly: Boolean,
    val hostLifecycleStarted: Boolean,
    val playerVisualWorkActive: Boolean,
    val hasCurrentOutputFrame: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val playing: Boolean,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val playing: Boolean,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val playing: Boolean,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val playing: Boolean,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val playing: Boolean,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val playing: Boolean,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val hasCurrentOutputFrameState: MutableState<Boolean>,
    val outputHandoffFrame: ImageBitmap?,
    val outputHandoffFrameState: MutableState<ImageBitmap?>,
    val shouldUseAnime4kPipeline: Boolean,
    val shouldBindDirectPlayerView: Boolean,
    val shouldBindInlinePlayerView: Boolean,
    val forceCoverDuringReturnAnimation: Boolean,
    val liveBackPreview: Boolean,
    val ambientFlipSettling: Boolean,
    val isFirstFrameRendered: Boolean,
    val hasStartedSmoothReveal: Boolean,
    val shouldCaptureStatusBarAmbientFrame: Boolean,
    val statusBarBackdrop: InlineVideoStatusBarState?,
    val ambientPresentation: AmbientPresentation?,
    val videoSizeState: Pair<Int, Int>,
    val effectiveFlippedHorizontal: Boolean,
    val effectiveFlippedVertical: Boolean,
    val currentAspectRatio: VideoAspectRatio,
    val playerContentModifier: Modifier,
    val pageGlassSupported: Boolean,
    val pageBackdropCapture: PlayerPageBackdropCapture,
    val playerSurfaceAlpha: State<Float>,
    val playerViewState: MutableState<PlayerView?>,
    val measuredPlayerViewportSize: MutableState<IntSize>,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val landscapeFullscreenViewport: MutableState<IntSize>?,
=======
    val viewportPlacement: PlayerViewportPlacement,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val viewportPlacement: PlayerViewportPlacement,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val viewportPlacement: PlayerViewportPlacement,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val viewportPlacement: PlayerViewportPlacement,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val viewportPlacement: PlayerViewportPlacement,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val viewportPlacement: PlayerViewportPlacement,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val keepVideoPlaybackAwakeState: State<Boolean>,
    val anime4kFrameVisible: Boolean,
    val keepCoverForManualStart: Boolean,
    val scaleProvider: () -> Float,
    val panXProvider: () -> Float,
    val panYProvider: () -> Float,
    val anime4kConfig: Anime4KConfig,
    val currentAnime4kSurfaceViewRef: () -> Anime4KGLSurfaceView?,
    val onAnime4kSurfaceViewRefChange: (Anime4KGLSurfaceView?) -> Unit,
    val onAnime4kInputSurfaceChanged: (Surface?) -> Unit,
    val onAnime4kFirstFrameRendered: () -> Unit,
    val onAnime4kPipelineFailed: () -> Unit,
    val onReleaseAnime4kSurfaceView: (Anime4KGLSurfaceView) -> Unit,
)

@androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)
@Composable
internal fun VideoPlayerOutputStage(
    params: VideoPlayerOutputStageParams,
) {
    val context = params.context
    val playerState = params.playerState
    val playerViewRef = params.playerViewState.value
    val fullscreenMotion = LocalLargeScreenInWindowFullscreenMotion.current
<<<<<<< HEAD
<<<<<<< HEAD
    SideEffect {
        fullscreenMotion?.surfaceTransformSupported =
            params.useTextureSurface && !params.shouldUseAnime4kPipeline
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val portraitFullscreenMotion = LocalPortraitInWindowFullscreenMotion.current
    SideEffect {
        val transformSupported = params.useTextureSurface && !params.shouldUseAnime4kPipeline
        fullscreenMotion?.surfaceTransformSupported = transformSupported
        portraitFullscreenMotion?.surfaceTransformSupported = transformSupported
        val videoSize = playerState.player.videoSize
        if (videoSize.width > 0 && videoSize.height > 0) {
            portraitFullscreenMotion?.videoAspect = videoSize.width.toFloat() / videoSize.height.toFloat()
        }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    // 诊断日志开关变化频率极低；在此局部收集，只影响本区域的重组。
    val playerDiagnosticLoggingEnabled by remember(context) {
        SettingsManager.getPlayerDiagnosticLoggingEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = true)
    val currentVideoInfo = (params.uiState as? VideoPlaybackUiState.Success)?.info
    val miniPlayerMotion = LocalVideoMiniPlayerMotion.current
    val returnFrameCapture = miniPlayerMotion ?: LocalVideoWindowReturnCapture.current
    val miniMotionCoordinates = remember { arrayOfNulls<LayoutCoordinates>(1) }
    val miniMotionSource = playerViewRef?.takeIf {
        params.playerVisualWorkActive && params.hasCurrentOutputFrame && !params.requiresHdrSurface &&
            !params.shouldUseAnime4kPipeline && !params.isInPipMode && !params.isAudioOnly
    }
    val miniHandoff = miniPlayerMotion?.handoff?.takeIf { it.ownsSource(playerViewRef) }
    val handingOffToMiniPlayer = miniHandoff != null && miniHandoff.preview == null
    val miniPlayerPreviewCoversVideo = miniHandoff?.preview != null

    DisposableEffect(
        returnFrameCapture,
        miniMotionSource,
        params.effectiveFlippedHorizontal,
        params.effectiveFlippedVertical,
    ) {
        if (miniMotionSource != null) {
            returnFrameCapture?.addSource(miniMotionSource) {
                if (params.scaleProvider() == 1f && params.panXProvider() == 0f && params.panYProvider() == 0f &&
                    !params.effectiveFlippedHorizontal && !params.effectiveFlippedVertical
                ) {
                    miniMotionCoordinates[0]
                } else null
            }
        }
        onDispose {
            if (miniMotionSource != null) returnFrameCapture?.removeSource(miniMotionSource)
        }
    }

    BindPlayerAmbient(
        player = playerState.player,
        playerView = playerViewRef,
        identity = params.currentPlaybackIdentity,
        quality = params.currentQualityId,
        width = params.videoSizeState.first,
        height = params.videoSizeState.second,
        foreground = params.hostLifecycleStarted,
        excluded = params.isInPipMode || params.isPortraitFullscreen || params.isAudioOnly ||
            MiniPlayerManager.getInstance(context).isMiniMode,
        hdr = params.requiresHdrSurface,
        anime4k = params.shouldUseAnime4kPipeline,
        transitioning = params.forceCoverDuringReturnAnimation || params.liveBackPreview ||
            params.ambientFlipSettling,
        firstFrameReady = params.isFirstFrameRendered && params.hasStartedSmoothReveal,
        statusBar = params.statusBarBackdrop != null && params.shouldCaptureStatusBarAmbientFrame &&
            params.playerVisualWorkActive && params.hasCurrentOutputFrame &&
            currentVideoInfo != null && currentVideoInfo.bvid == params.bvid &&
            currentVideoInfo.cid == params.statusBarBackdrop.targetCid,
        diagnosticLogging = playerDiagnosticLoggingEnabled,
        statusBarCollapseProgress = params.statusBarBackdrop?.collapseProgress,
        statusBarFrame = params.statusBarBackdrop?.ambientFrame,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    )

    // isPortraitFullscreen 不作为 key：退出竖屏全屏保留 PlayerView 实例，由上方
    // LaunchedEffect 在退出瞬间直接重绑 surface（rebindPlayerSurfaceIfNeeded）恢复画面。
    // HDR/色彩元数据与纹理翻转维度仍触发重建。
    key(params.effectiveFlippedHorizontal, params.effectiveFlippedVertical, params.useTextureSurface) {
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
        glassFrame = params.pageBackdropCapture.surfaceFrame,
        glassFeedbackVisible = params.pageBackdropCapture.feedbackVisible,
=======
        glassFrame = params.pageBackdropCapture.surfaceFrame,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
    )

    // 退出竖屏全屏保留 PlayerView，由 AndroidView.update 接回共享播放器。
    // HDR/杜比视界在平板同窗全屏或伴随分栏下必须使用 SurfaceView，切全屏时按宿主状态重建
    // PlayerView 以创建全新 fullscreen SurfaceControl，避免停留在旧分栏位置。
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        glassFrame = params.pageBackdropCapture.surfaceFrame,
    )

    // 退出竖屏全屏保留 PlayerView，由 AndroidView.update 接回共享播放器。
    // 同窗全屏（平板/伴随分栏或手机竖屏单视频全屏）下使用 SurfaceView 时，切全屏按宿主状态重建
    // PlayerView 以创建全新 SurfaceControl，避免停留在旧视口位置或退出裁切。
    val isPortraitWindow = LocalConfiguration.current.orientation == Configuration.ORIENTATION_PORTRAIT
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val isInWindowFullscreenHost = fullscreenMotion != null ||
        LocalAppWindowAdaptiveInfo.current.displayContext.usesInWindowFullscreen
    val surfaceViewFullscreenKey = resolveSurfaceViewFullscreenRebuildKey(
        useTextureSurface = params.useTextureSurface,
        isInWindowFullscreenHost = isInWindowFullscreenHost,
        companionFillsWindow = LocalCompanionVideoFillsWindow.current,
        isFullscreen = params.isFullscreen,
<<<<<<< HEAD
<<<<<<< HEAD
=======
        isPortraitWindow = isPortraitWindow,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        isPortraitWindow = isPortraitWindow,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )
    var lastSurfaceViewFullscreenKey by remember { mutableStateOf(surfaceViewFullscreenKey) }
    var awaitingSurfaceRebuildFirstFrame by remember { mutableStateOf(false) }
    LaunchedEffect(surfaceViewFullscreenKey) {
        if (lastSurfaceViewFullscreenKey != surfaceViewFullscreenKey) {
            lastSurfaceViewFullscreenKey = surfaceViewFullscreenKey
            awaitingSurfaceRebuildFirstFrame = true
            delay(350L)
            awaitingSurfaceRebuildFirstFrame = false
        }
    }
    LaunchedEffect(params.hasCurrentOutputFrame) {
        if (params.hasCurrentOutputFrame && awaitingSurfaceRebuildFirstFrame) {
            awaitingSurfaceRebuildFirstFrame = false
        }
    }
    key(
        params.effectiveFlippedHorizontal,
        params.effectiveFlippedVertical,
        params.useTextureSurface,
        surfaceViewFullscreenKey,
    ) {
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
        val viewportAspectRatio = resolvePlayerViewportAspectRatio(
            isFullscreen = params.isFullscreen,
            selectedAspectRatio = params.currentAspectRatio,
        )
        val playerVideoSize = playerState.player.videoSize
        var containerViewportSize by remember { mutableStateOf(IntSize.Zero) }
        // Avoid BoxWithConstraints (SubcomposeLayout) around AndroidView: moving VideoPlayerSection
        // via movableContentOf deactivates SubcomposeLayout with NoOpSlotReusePolicy, which triggers
        // AndroidView.onRelease (detaching player) + factory rebuild instead of onReset reuse.
        Box(
            modifier = params.playerContentModifier
                .clipToBounds()
                .onSizeChanged { containerViewportSize = it }
                .then(if (params.pageGlassSupported) params.pageBackdropCapture.videoModifier else Modifier)
                // Fade the entire video plane, including its black backing. Fading only
                // PlayerView leaves this backing opaque over the source-cover underlay.
                // Shared by glass, MD3 and Miuix; their viewport geometry stays unchanged.
                .graphicsLayer {
                    alpha = if (params.isPlayerSurfaceReady && params.effectiveSharedSurfaceVisible) {
                        params.playerSurfaceAlpha.value
                    } else 0f
                }
                .background(Color.Black),
            contentAlignment = Alignment.Center,
        ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            PlayerSurfaceGlassLayer(params.pageBackdropCapture)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            PlayerSurfaceGlassLayer(params.pageBackdropCapture)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            PlayerSurfaceGlassLayer(params.pageBackdropCapture)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            PlayerSurfaceGlassLayer(params.pageBackdropCapture)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            PlayerSurfaceGlassLayer(params.pageBackdropCapture)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            PlayerSurfaceGlassLayer(params.pageBackdropCapture)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            val viewportLayout = remember(
                containerViewportSize,
                viewportAspectRatio,
                playerVideoSize.width,
                playerVideoSize.height,
            ) {
                resolveVideoViewportLayout(
                    containerWidth = containerViewportSize.width,
                    containerHeight = containerViewportSize.height,
                    aspectRatio = viewportAspectRatio,
                    videoWidth = playerVideoSize.width,
                    videoHeight = playerVideoSize.height,
                )
            }
            if (params.isFullscreen && params.ambientPresentation != null) {
                PlayerAmbientGlow(
                    params.ambientPresentation,
                    fullscreen = true,
                    modifier = Modifier.matchParentSize(),
                )
            }
            val fillMaxViewport = shouldUseFillMaxPlayerViewport(viewportAspectRatio)
            val targetResizeMode = viewportAspectRatio.playerResizeMode
            val transitionBackgroundState = LocalVideoCardTransitionBackgroundState.current
            val isTransitionActiveState = remember(transitionBackgroundState) {
                derivedStateOf {
                    val phase = transitionBackgroundState.phaseProvider()
                    phase == VideoCardTransitionBackgroundPhase.OPENING ||
                        phase == VideoCardTransitionBackgroundPhase.RETURNING ||
                        transitionBackgroundState.isReturnGestureInProgressProvider() ||
                        transitionBackgroundState.isGestureRestoreInProgressProvider()
                }
            }

            VideoPlayerViewportSyncEffect(
                playerViewRef = playerViewRef,
                player = playerState.player,
                viewportWidth = if (containerViewportSize != IntSize.Zero) viewportLayout.width else 0,
                viewportHeight = if (containerViewportSize != IntSize.Zero) viewportLayout.height else 0,
                targetResizeMode = targetResizeMode,
                isFullscreen = params.isFullscreen,
                isPortraitFullscreen = params.isPortraitFullscreen,
                videoWidth = playerVideoSize.width,
                videoHeight = playerVideoSize.height,
                measuredPlayerViewportSize = params.measuredPlayerViewportSize,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                landscapeFullscreenViewport = params.landscapeFullscreenViewport,
=======
                viewportPlacement = params.viewportPlacement,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                viewportPlacement = params.viewportPlacement,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                viewportPlacement = params.viewportPlacement,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                viewportPlacement = params.viewportPlacement,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                viewportPlacement = params.viewportPlacement,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                viewportPlacement = params.viewportPlacement,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                isTransitionActive = isTransitionActiveState.value,
            )

            ReportActiveFoldableSurfaceView(
                active = params.isPlayerSurfaceReady && (!params.useTextureSurface || params.shouldUseAnime4kPipeline),
            )

            // Keep the viewport and cover mounted while the persisted surface choice loads.
            if (params.isPlayerSurfaceReady) VideoPlayerNativeOutput(
                playerState = playerState,
                playerViewState = params.playerViewState,
                hasCurrentOutputFrameState = params.hasCurrentOutputFrameState,
                outputHandoffFrameState = params.outputHandoffFrameState,
                measuredPlayerViewportSize = params.measuredPlayerViewportSize,
                useTextureSurface = params.useTextureSurface,
<<<<<<< HEAD
<<<<<<< HEAD
=======
                surfaceRebuildKey = surfaceViewFullscreenKey,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                surfaceRebuildKey = surfaceViewFullscreenKey,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                isFullscreen = params.isFullscreen,
                isPortraitFullscreen = params.isPortraitFullscreen,
                shouldBindDirectPlayerView = params.shouldBindDirectPlayerView,
                forceCoverDuringReturnAnimation = params.forceCoverDuringReturnAnimation,
                isTransitionActive = isTransitionActiveState,
                sharedSurfaceVisible = params.sharedSurfaceVisible,
                targetResizeMode = targetResizeMode,
                keepVideoPlaybackAwakeState = params.keepVideoPlaybackAwakeState,
                effectiveSharedSurfaceVisible = params.effectiveSharedSurfaceVisible,
                miniPlayerPreviewCoversVideo = miniPlayerPreviewCoversVideo,
                handingOffToMiniPlayer = handingOffToMiniPlayer,
                anime4kFrameVisible = params.anime4kFrameVisible,
                keepCoverForManualStart = params.keepCoverForManualStart,
                modifier = run {
                    val sizeModifier = if (fillMaxViewport) {
                        Modifier.fillMaxSize()
                    } else {
                        Modifier.playerOutputViewport(viewportAspectRatio, playerVideoSize)
                    }
                    sizeModifier
                        .onSizeChanged { params.measuredPlayerViewportSize.value = it }
                        .then(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            if (returnFrameCapture != null || params.landscapeFullscreenViewport != null) {
                                Modifier.onGloballyPositioned { coordinates ->
                                    if (returnFrameCapture != null) miniMotionCoordinates[0] = coordinates
                                    val size = coordinates.size
                                    if (size.width > 0 && size.height > 0) {
                                        params.landscapeFullscreenViewport?.value = size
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
                            if (returnFrameCapture != null || params.viewportPlacement.source == PlayerViewportSource.Placed) {
                                Modifier.onGloballyPositioned { coordinates ->
                                    if (returnFrameCapture != null) miniMotionCoordinates[0] = coordinates
                                    params.viewportPlacement.onPlaced(coordinates.size)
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
                            } else Modifier,
                        )
                        .graphicsLayer {
                            val s = params.scaleProvider()
                            scaleX = if (params.effectiveFlippedHorizontal) -s else s
                            scaleY = if (params.effectiveFlippedVertical) -s else s
                            translationX = params.panXProvider()
                            translationY = params.panYProvider()
                        }
                },
            )

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            params.outputHandoffFrame?.let { frame ->
=======
            (portraitExitPreview(params) ?: params.outputHandoffFrame)?.let { frame ->
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            (portraitExitPreview(params) ?: params.outputHandoffFrame)?.let { frame ->
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            (portraitExitPreview(params) ?: params.outputHandoffFrame)?.let { frame ->
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            (portraitExitPreview(params) ?: params.outputHandoffFrame)?.let { frame ->
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            val syncPortraitHandoff = LocalPortraitTransitionHandoff.current
            val syncPortraitHandoffFrame = if (!params.isPortraitFullscreen && !params.isInPipMode &&
                !params.isAudioOnly && !params.requiresHdrSurface && !params.shouldUseAnime4kPipeline
            ) {
                syncPortraitHandoff?.matchingFrame(playerState.player)
            } else {
                null
            }
            LaunchedEffect(syncPortraitHandoff, syncPortraitHandoffFrame, params.hasCurrentOutputFrame) {
                if (syncPortraitHandoff != null && syncPortraitHandoffFrame != null && params.hasCurrentOutputFrame) {
                    androidx.compose.runtime.withFrameNanos { }
                    androidx.compose.runtime.withFrameNanos { }
                    syncPortraitHandoff.clear()
                }
            }
            (syncPortraitHandoffFrame ?: portraitExitPreview(params) ?: params.outputHandoffFrame)?.let { frame ->
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                Image(
                    bitmap = frame,
                    contentDescription = null,
                    contentScale = resolvePlayerHandoffContentScale(viewportAspectRatio),
                    modifier = Modifier
                        .playerOutputViewport(viewportAspectRatio, playerVideoSize)
                        .graphicsLayer {
                            val s = params.scaleProvider()
                            scaleX = if (params.effectiveFlippedHorizontal) -s else s
                            scaleY = if (params.effectiveFlippedVertical) -s else s
                            translationX = params.panXProvider()
                            translationY = params.panYProvider()
                        },
                )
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
            // HDR/杜比视界同窗切全屏重建 SurfaceView 期间，用缓存封面短暂垫底至新 Surface 首帧落画，消除黑闪。
            if (awaitingSurfaceRebuildFirstFrame && !params.hasCurrentOutputFrame && params.outputHandoffFrame == null) {
                val rebuildCoverUrl = currentVideoInfo?.pic?.takeIf { it.isNotBlank() }
                if (rebuildCoverUrl != null) {
                    com.android.purebilibili.core.ui.components.PageAwareAsyncImage(
                        model = rebuildCoverUrl,
                        contentDescription = null,
                        contentScale = resolvePlayerHandoffContentScale(viewportAspectRatio),
                        modifier = Modifier.playerOutputViewport(viewportAspectRatio, playerVideoSize),
                    )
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

            if (params.isPlayerSurfaceReady && params.shouldUseAnime4kPipeline) {
                VideoPlayerAnime4kSurfaceHost(
                    playerState = playerState,
                    anime4kConfig = params.anime4kConfig,
                    videoSizeState = params.videoSizeState,
                    effectiveFlippedHorizontal = params.effectiveFlippedHorizontal,
                    effectiveFlippedVertical = params.effectiveFlippedVertical,
                    displayScaleMode = viewportAspectRatio.toAnime4KDisplayScaleMode(),
                    sharedSurfaceVisible = params.sharedSurfaceVisible,
                    viewportWidthPx = viewportLayout.width,
                    viewportHeightPx = viewportLayout.height,
                    scaleProvider = params.scaleProvider,
                    panXProvider = params.panXProvider,
                    panYProvider = params.panYProvider,
                    currentSurfaceViewRef = params.currentAnime4kSurfaceViewRef,
                    onSurfaceViewRefChange = params.onAnime4kSurfaceViewRefChange,
                    onInputSurfaceChanged = params.onAnime4kInputSurfaceChanged,
                    onFirstFrameRendered = params.onAnime4kFirstFrameRendered,
                    onPipelineFailed = params.onAnime4kPipelineFailed,
                    onReleaseSurfaceView = params.onReleaseAnime4kSurfaceView,
                )
            }
        }
    }
}
