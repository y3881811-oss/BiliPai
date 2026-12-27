package com.android.purebilibili.feature.video.ambient

import android.view.SurfaceHolder
import android.view.SurfaceView
import android.view.TextureView
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.ImageBitmap
import androidx.media3.common.Player
import androidx.media3.ui.PlayerView
import kotlinx.coroutines.delay
import com.android.purebilibili.core.store.SettingsManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.platform.LocalContext
import com.android.purebilibili.core.ui.LocalVideoDetailNavigationTransitionScope

internal val LocalAmbientPresentation = staticCompositionLocalOf<AmbientPresentation?> { null }
internal val LocalAmbientController = staticCompositionLocalOf<AmbientFrameController?> { null }

@androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)
@Composable
internal fun BindPlayerAmbient(
    player: Player,
    playerView: PlayerView?,
    identity: Any,
    quality: Int,
    width: Int,
    height: Int,
    foreground: Boolean,
    excluded: Boolean,
    hdr: Boolean,
    anime4k: Boolean,
    transitioning: Boolean,
    firstFrameReady: Boolean,
    statusBar: Boolean,
    diagnosticLogging: Boolean,
    statusBarCollapseProgress: State<Float>? = null,
    statusBarFrame: MutableState<ImageBitmap?>? = null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    glassFrame: MutableState<AmbientRenderFrame?>? = null,
    allowGlow: Boolean = true,
    glassFeedbackVisible: Boolean = false,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    glassFrame: MutableState<AmbientRenderFrame?>? = null,
    allowGlow: Boolean = true,
    glassFeedbackVisible: Boolean = false,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    glassFrame: MutableState<AmbientRenderFrame?>? = null,
    allowGlow: Boolean = true,
    glassFeedbackVisible: Boolean = false,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    glassFrame: MutableState<AmbientRenderFrame?>? = null,
    allowGlow: Boolean = true,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    glassFrame: MutableState<AmbientRenderFrame?>? = null,
    allowGlow: Boolean = true,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    glassFrame: MutableState<AmbientRenderFrame?>? = null,
    allowGlow: Boolean = true,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
) {
    val context = LocalContext.current
    val presentation = LocalAmbientPresentation.current ?: return
    val controller = LocalAmbientController.current ?: return
    val settings by SettingsManager.getVideoAmbientSettings(context).collectAsStateWithLifecycle(AmbientSettings())
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val environment = rememberAmbientEnvironment(settings.enabled || statusBar)
=======
    val environment = rememberAmbientEnvironment((allowGlow && settings.enabled) || statusBar || glassFrame != null)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val environment = rememberAmbientEnvironment((allowGlow && settings.enabled) || statusBar || glassFrame != null)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val environment = rememberAmbientEnvironment((allowGlow && settings.enabled) || statusBar || glassFrame != null)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val environment = rememberAmbientEnvironment((allowGlow && settings.enabled) || statusBar || glassFrame != null)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val environment = rememberAmbientEnvironment((allowGlow && settings.enabled) || statusBar || glassFrame != null)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val environment = rememberAmbientEnvironment((allowGlow && settings.enabled) || statusBar || glassFrame != null)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    // 分栏和独立播放器不属于 NavDisplay entry；此时由页面可见性控制采集。
    val navTransition = LocalVideoDetailNavigationTransitionScope.current
    val navigationSettled = {
        navTransition == null || (!navTransition.isRunning && kotlin.math.abs(navTransition.relativeDepth) <= 0.001f)
    }
    var refresh by remember(player) { mutableIntStateOf(0) }
    var playing by remember(player) { mutableStateOf(player.isPlaying) }
    var seekSettlesAt by remember(player) { mutableLongStateOf(0L) }
    var seekReady by remember(player) { mutableStateOf(true) }
    var surfaceGeneration by remember(playerView) { mutableIntStateOf(0) }
    val surface = playerView?.videoSurfaceView
    val bindingOwner = remember(presentation, controller, player, surface) { Any() }
    var surfaceAvailable by remember(surface) {
        mutableStateOf(when (surface) {
            is SurfaceView -> surface.holder.surface.isValid
            is TextureView -> surface.isAvailable
            else -> false
        })
    }
    DisposableEffect(player, surface) {
        presentation.requiredRefresh = refresh
        val listener = object : Player.Listener {
            override fun onRenderedFirstFrame() { surfaceAvailable = true; refresh++ }
            override fun onPositionDiscontinuity(oldPosition: Player.PositionInfo, newPosition: Player.PositionInfo, reason: Int) {
                seekReady = false
                seekSettlesAt = android.os.SystemClock.elapsedRealtime() + 200
                refresh++
                presentation.requiredRefresh = refresh
            }
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                playing = isPlaying
                // Capture the final displayed frame on pause as well as on resume.
                refresh++
                presentation.requiredRefresh = refresh
            }
            override fun onPlaybackStateChanged(playbackState: Int) { if (playbackState == Player.STATE_READY) refresh++ }
        }
        player.addListener(listener)
        val callback = object : SurfaceHolder.Callback {
            override fun surfaceCreated(holder: SurfaceHolder) { surfaceAvailable = true; surfaceGeneration++; refresh++ }
            override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) { surfaceGeneration++; refresh++ }
            override fun surfaceDestroyed(holder: SurfaceHolder) { surfaceAvailable = false; surfaceGeneration++ }
        }
        (surface as? SurfaceView)?.holder?.addCallback(callback)
        onDispose {
            player.removeListener(listener)
            (surface as? SurfaceView)?.holder?.removeCallback(callback)
        }
    }
    var textureIdentity by remember(surface) { mutableStateOf((surface as? TextureView)?.surfaceTexture) }
    // Observe existing draws; never install over Media3's SurfaceTextureListener and
    // never schedule a timer/draw just to rediscover the same texture.
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val glowAllowed = settings.enabled && !hdr && !anime4k && !environment.severe
=======
    val glowAllowed = allowGlow && settings.enabled && !hdr && !anime4k && !environment.severe
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val glowAllowed = allowGlow && settings.enabled && !hdr && !anime4k && !environment.severe
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val glowAllowed = allowGlow && settings.enabled && !hdr && !anime4k && !environment.severe
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val glowAllowed = allowGlow && settings.enabled && !hdr && !anime4k && !environment.severe
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val glowAllowed = allowGlow && settings.enabled && !hdr && !anime4k && !environment.severe
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val glowAllowed = allowGlow && settings.enabled && !hdr && !anime4k && !environment.severe
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val motionAllowed = com.android.purebilibili.core.ui.LocalComponentMotionEnabled.current &&
        !com.android.purebilibili.core.ui.LocalSystemReduceMotion.current
    val visualActive = com.android.purebilibili.core.ui.rememberVisualWorkActive()
    val statusBarExpanded = remember(statusBarCollapseProgress) {
        derivedStateOf { (statusBarCollapseProgress?.value ?: 0f) <= 0f }
    }
    val statusBarSampling = statusBar && statusBarExpanded.value
    val latestStatusBarSampling = rememberUpdatedState(statusBarSampling)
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
    val glassTarget = glassFrame?.takeIf {
        surface is SurfaceView && !hdr && !anime4k && !environment.severe &&
            foreground && visualActive && !excluded && !transitioning && firstFrameReady && surfaceAvailable
    }
    val latestGlassTarget = rememberUpdatedState(glassTarget)
    val saving = settings.powerSaving || environment.saving
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val interactionRate = if (glassTarget != null && playing && motionAllowed && !saving && !glowAllowed &&
        (glassFeedbackVisible || com.android.purebilibili.core.ui.components.LocalAppGlassMenuActive.current)
    ) {
        rememberGlassPlaybackRate(player, quality)
    } else null
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    // 切集、换输出面和关闭控件时立即撤回旧帧，不能把上一集的颜色带到新画面。
    DisposableEffect(glassTarget, identity, quality, surface, surfaceGeneration) {
        onDispose { glassTarget?.value = null }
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
    val surfaceObservationActive = visualActive && motionAllowed && foreground && !excluded &&
        (glowAllowed || statusBarSampling)
    DisposableEffect(surface, surfaceObservationActive) {
        val texture = (surface as? TextureView)?.takeIf { surfaceObservationActive }
        val observer = texture?.viewTreeObserver
        val listener = android.view.ViewTreeObserver.OnPreDrawListener {
            val currentTexture = texture?.surfaceTexture
            if (textureIdentity !== currentTexture) {
                textureIdentity = currentTexture
            }
            val currentAvailable = texture?.isAvailable == true
            if (surfaceAvailable != currentAvailable) {
                surfaceAvailable = currentAvailable
            }
            true
        }
        observer?.addOnPreDrawListener(listener)
        onDispose {
            val activeObserver = if (observer?.isAlive == true) observer else texture?.viewTreeObserver
            if (activeObserver?.isAlive == true) {
                activeObserver.removeOnPreDrawListener(listener)
            }
        }
    }
    LaunchedEffect(foreground, presentation, statusBarFrame) {
        if (!foreground) {
            presentation.clear()
            statusBarFrame?.value = null
        }
    }
    val recoveryReady = rememberUpdatedState {
        visualActive && foreground && !excluded && !transitioning && navigationSettled()
    }
    LaunchedEffect(player) {
        var wasReady = false
        var wasStatusBarSampling = false
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        snapshotFlow { recoveryReady.value() to latestStatusBarSampling.value }.collect { (ready, sampling) ->
            if (ready && !wasReady) {
                refresh++
                presentation.requiredRefresh = refresh
            } else if (ready && sampling && !wasStatusBarSampling) {
                // 恢复展开后，暂停中的视频也要按新尺寸取一帧。
                refresh++
            }
            wasReady = ready
            wasStatusBarSampling = sampling
        }
    }
    val active = surfaceAvailable && visualActive && foreground && !excluded && !transitioning &&
        firstFrameReady && (glowAllowed || statusBarSampling)
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
        var previousGlass: MutableState<AmbientRenderFrame?>? = null
        snapshotFlow { Triple(recoveryReady.value(), latestStatusBarSampling.value, latestGlassTarget.value) }
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        var previousGlass: MutableState<AmbientRenderFrame?>? = null
        snapshotFlow {
            Triple(recoveryReady.value(), latestStatusBarSampling.value, latestGlassTarget.value)
        }
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            .collect { (ready, sampling, glass) ->
                if (ready && !wasReady) {
                    refresh++
                    presentation.requiredRefresh = refresh
                } else if (ready && ((sampling && !wasStatusBarSampling) ||
                        (glass != null && glass !== previousGlass))
                ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    // 暂停时新出现的控件也需要一帧；既有氛围光保持可见。
=======
                    // 暂停时新出现的控件也需要一帧底图；既有氛围光保持可见。
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    // 暂停时新出现的控件也需要一帧底图；既有氛围光保持可见。
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    // 暂停时新出现的控件也需要一帧底图；既有氛围光保持可见。
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    refresh++
                }
                previousGlass = glass
                wasReady = ready
                wasStatusBarSampling = sampling
            }
    }
    val active = surfaceAvailable && visualActive && foreground && !excluded && !transitioning &&
        firstFrameReady && (glowAllowed || statusBarSampling || glassTarget != null)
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
    LaunchedEffect(seekSettlesAt) {
        seekReady = false
        delay((seekSettlesAt - android.os.SystemClock.elapsedRealtime()).coerceAtLeast(0L))
        seekReady = true
    }
    val latestPolicy = rememberUpdatedState {
        val moving = transitioning || !navigationSettled()
        AmbientRunPolicy(active && !moving && seekReady, glowAllowed, playing && motionAllowed,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            settings.powerSaving || environment.saving, refresh, diagnosticLogging)
    }
    val surfaceLocation = remember(surface) { IntArray(2) }
    SideEffect {
        presentation.claimBinding(bindingOwner)
        presentation.layoutEnabled = glowAllowed && !excluded
        presentation.visible = glowAllowed && active
        presentation.visibilityGate = { !transitioning && navigationSettled() }
        presentation.videoBoundsInWindow = {
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
            saving, refresh, diagnosticLogging,
            glass = latestGlassTarget.value != null,
            interactionRateHz = interactionRate,
=======
            saving, refresh, diagnosticLogging,
            glass = latestGlassTarget.value != null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            saving, refresh, diagnosticLogging,
            glass = latestGlassTarget.value != null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            saving, refresh, diagnosticLogging,
            glass = latestGlassTarget.value != null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
    }
    val surfaceLocation = remember(surface) { IntArray(2) }
    val readSurfaceBoundsInWindow = remember(surface, surfaceLocation) {
        {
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
            surface?.takeIf { it.isAttachedToWindow && it.width > 0 && it.height > 0 }?.let {
                it.getLocationInWindow(surfaceLocation)
                androidx.compose.ui.geometry.Rect(
                    surfaceLocation[0].toFloat(), surfaceLocation[1].toFloat(),
                    (surfaceLocation[0] + it.width).toFloat(), (surfaceLocation[1] + it.height).toFloat(),
                )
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
    }
    DisposableEffect(playerView, surface, presentation, readSurfaceBoundsInWindow) {
        val layoutListener = android.view.View.OnLayoutChangeListener { _, left, top, right, bottom, oldLeft, oldTop, oldRight, oldBottom ->
            if (left != oldLeft || top != oldTop || right != oldRight || bottom != oldBottom) {
                presentation.videoBoundsRevision++
                val target = latestGlassTarget.value
                val current = target?.value
                if (current != null) {
                    val updated = readSurfaceBoundsInWindow()
                    if (updated != null && updated != current.videoBoundsInWindow) {
                        target.value = current.copy(videoBoundsInWindow = updated)
                    }
                }
            }
        }
        surface?.addOnLayoutChangeListener(layoutListener)
        if (playerView != null && playerView !== surface) {
            playerView.addOnLayoutChangeListener(layoutListener)
        }
        onDispose {
            surface?.removeOnLayoutChangeListener(layoutListener)
            if (playerView != null && playerView !== surface) {
                playerView.removeOnLayoutChangeListener(layoutListener)
            }
        }
    }
    SideEffect {
        presentation.claimBinding(bindingOwner)
        presentation.layoutEnabled = glowAllowed && !excluded
        presentation.visible = glowAllowed && active
        presentation.visibilityGate = { !transitioning && navigationSettled() }
        presentation.videoBoundsInWindow = readSurfaceBoundsInWindow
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
        presentation.opacity = settings.opacity
        presentation.aspectRatio = width.coerceAtLeast(1).toFloat() / height.coerceAtLeast(1)
    }
    // Navigation progress is deliberately read inside the loop/draw provider, not high-frequency composition.
    LaunchedEffect(controller, surface, identity, quality, width, height, surfaceGeneration, textureIdentity, statusBarFrame) {
        controller.invalidate()
        // Visibility changes pause the loop through its policy, retaining the source and final
        // frame. Only a new surface/media session clears captured content.
        if (surface is SurfaceView || surface is TextureView) {
            controller.run(
                ViewAmbientFrameSource(surface),
                width,
                height,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                onFrame = statusBarFrame?.let { frame ->
                    { sample: ImageBitmap? ->
                        // 临时取帧失败时保留本集最后一张状态栏采样，避免来回切回封面。
                        if (sample != null && latestStatusBarSampling.value) frame.value = sample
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
                onFrame = { sample ->
                    // 氛围光、状态栏和玻璃只共用一次 PixelCopy。失败时保留本集状态栏底图。
                    if (sample != null && latestStatusBarSampling.value) statusBarFrame?.value = sample
                    latestGlassTarget.value?.value = presentation.current?.let { frame ->
                        val liveBounds = readSurfaceBoundsInWindow()
                        if (liveBounds != null && liveBounds != frame.videoBoundsInWindow) {
                            frame.copy(videoBoundsInWindow = liveBounds)
                        } else {
                            frame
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
                },
            ) { latestPolicy.value() }
        }
    }
    DisposableEffect(presentation, controller, bindingOwner) {
        onDispose {
            if (presentation.releaseBinding(bindingOwner)) controller.invalidate()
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

// 只在视频玻璃菜单或手势提示可见时观察帧率，避免接管播放器的逐帧回调。
@androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)
@Composable
private fun rememberGlassPlaybackRate(player: Player, quality: Int): Float {
    fun rate(): Float {
        val fps = (player as? androidx.media3.exoplayer.ExoPlayer)?.videoFormat?.frameRate ?: 0f
        return if (fps.isFinite() && fps > 0f) fps * player.playbackParameters.speed else 0f
    }
    var current by remember(player, quality) { mutableFloatStateOf(rate()) }
    DisposableEffect(player, quality) {
        val listener = object : Player.Listener {
            override fun onEvents(player: Player, events: Player.Events) {
                if (events.containsAny(Player.EVENT_PLAYBACK_PARAMETERS_CHANGED, Player.EVENT_TRACKS_CHANGED,
                        Player.EVENT_VIDEO_SIZE_CHANGED, Player.EVENT_RENDERED_FIRST_FRAME)) {
                    current = rate()
                }
            }
        }
        player.addListener(listener)
        onDispose { player.removeListener(listener) }
    }
    return current
}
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
