package com.android.purebilibili.feature.video.screen

import android.app.Activity
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import android.app.PictureInPictureParams
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import android.app.PictureInPictureParams
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import android.app.PictureInPictureParams
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import android.app.PictureInPictureParams
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import android.app.PictureInPictureParams
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import android.app.PictureInPictureParams
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import android.app.PictureInPictureParams
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import android.content.Context
import android.graphics.Rect
import android.os.Build
import android.view.View
import android.view.Window
import android.view.WindowManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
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
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
<<<<<<< HEAD
<<<<<<< HEAD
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
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.core.view.WindowInsetsControllerCompat
import androidx.media3.common.Player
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.positionInWindow
import androidx.core.view.WindowInsetsControllerCompat
import androidx.media3.common.Player
import androidx.media3.common.VideoSize
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
import com.android.purebilibili.core.util.resolveSafeAndroidPipRational
import com.android.purebilibili.feature.video.player.MiniPlayerManager
import com.android.purebilibili.feature.video.player.buildPipPlaybackRemoteActions
import com.android.purebilibili.feature.video.ui.section.shouldKeepVideoPlaybackAwake
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import kotlinx.coroutines.flow.collect
=======
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.util.resolveSafeAndroidPipRational
import com.android.purebilibili.core.util.trySetPictureInPictureParams
import com.android.purebilibili.feature.video.player.MiniPlayerManager
import com.android.purebilibili.feature.video.player.buildPipPlaybackRemoteActions
import com.android.purebilibili.feature.video.ui.section.shouldKeepVideoPlaybackAwake
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

internal fun buildVideoPictureInPictureParams(
    context: Context,
    player: Player?,
    bounds: Rect?,
    autoEnterEnabled: Boolean,
    seamlessResizeEnabled: Boolean,
): PictureInPictureParams {
    val videoWidth = player?.videoSize?.width ?: 0
    val videoHeight = player?.videoSize?.height ?: 0
    return PictureInPictureParams.Builder()
        .setAspectRatio(resolveSafeAndroidPipRational(videoWidth, videoHeight))
        .setActions(buildPipPlaybackRemoteActions(context, player))
        .apply {
            bounds?.takeUnless { it.isEmpty }?.let(::setSourceRectHint)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                setAutoEnterEnabled(autoEnterEnabled)
                setSeamlessResizeEnabled(seamlessResizeEnabled)
            }
        }
        .build()
}

@Composable
internal fun Modifier.trackVideoDetailPipSourceBounds(
    videoPlayerBounds: MutableState<Rect?>,
    freezeProvider: () -> Boolean,
): Modifier = onSettledVideoPlayerPositioned(
    freezeProvider = freezeProvider,
) { coordinates ->
    val position = coordinates.positionInWindow()
    val size = coordinates.size
    if (size.width <= 0 || size.height <= 0) return@onSettledVideoPlayerPositioned
    val nextBounds = Rect(
        position.x.toInt(),
        position.y.toInt(),
        position.x.toInt() + size.width,
        position.y.toInt() + size.height,
    )
    if (!hasMeaningfulVideoPlayerBoundsChange(videoPlayerBounds.value, nextBounds)) {
        return@onSettledVideoPlayerPositioned
    }
    videoPlayerBounds.value = nextBounds
}
<<<<<<< HEAD
<<<<<<< HEAD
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
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

@Composable
internal fun VideoDetailPipParamsEffect(
    context: Context,
    activity: Activity?,
    playerBoundsProvider: () -> Rect?,
    pipModeEnabled: Boolean,
    player: Player?,
) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var lastPipBounds by remember(player) { mutableStateOf<Rect?>(null) }
    var lastPipModeEnabled by remember(player) { mutableStateOf<Boolean?>(null) }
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
    val ownerToken = remember { Any() }
    var playbackSignalTick by remember(player) { mutableIntStateOf(0) }
    var lastPipBounds by remember(player) { mutableStateOf<Rect?>(null) }
    var lastPipModeEnabled by remember(player) { mutableStateOf<Boolean?>(null) }
    var lastAutoEnterEnabled by remember(player) { mutableStateOf<Boolean?>(null) }
    var lastVideoSize by remember(player) { mutableStateOf<Pair<Int, Int>?>(null) }
<<<<<<< HEAD
<<<<<<< HEAD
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
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    var lastPipUpdateElapsedMs by remember(player) { mutableLongStateOf(0L) }
    val latestPlayer by rememberUpdatedState(player)
    val latestPlayerBoundsProvider by rememberUpdatedState(playerBoundsProvider)
    val supportsPip = remember(activity) {
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.O &&
            activity?.packageManager?.hasSystemFeature(
                android.content.pm.PackageManager.FEATURE_PICTURE_IN_PICTURE
            ) == true
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // Android gesture navigation can enter PiP before onUserLeaveHint. Keep its
    // eligibility synchronized with the player, rather than a cached UI state.
    DisposableEffect(activity, player, pipModeEnabled) {
        var lastAutoEnterEnabled: Boolean? = null
        fun updateAutoEnter() {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && supportsPip && activity != null) {
                val enabled = pipModeEnabled && player?.isPlaying == true &&
                    MiniPlayerManager.getInstance(context).shouldEnterPip()
                if (lastAutoEnterEnabled == enabled) return
                lastAutoEnterEnabled = enabled
                activity.setPictureInPictureParams(
                    android.app.PictureInPictureParams.Builder()
                        .setAutoEnterEnabled(enabled)
                        .build()
                )
            }
        }
        val listener = object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) = updateAutoEnter()
            override fun onPlayWhenReadyChanged(playWhenReady: Boolean, reason: Int) = updateAutoEnter()
        }
        player?.addListener(listener)
        updateAutoEnter()
        onDispose {
            player?.removeListener(listener)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && supportsPip && activity != null) {
                activity.setPictureInPictureParams(
                    android.app.PictureInPictureParams.Builder()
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
    // 统一监听播放状态、视频尺寸与视口边界：Activity.setPictureInPictureParams 为整包替换，
    // 禁止用仅含 autoEnterEnabled 的空 Builder 局部写入导致 sourceRectHint/比例/远程控制按钮丢失。
    DisposableEffect(activity, player, pipModeEnabled) {
        val mini = MiniPlayerManager.getInstance(context)
        val listener = object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                playbackSignalTick++
            }
            override fun onPlayWhenReadyChanged(playWhenReady: Boolean, reason: Int) {
                playbackSignalTick++
            }
            override fun onVideoSizeChanged(videoSize: VideoSize) {
                playbackSignalTick++
            }
        }
        player?.addListener(listener)
        if (!pipModeEnabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && supportsPip && activity != null) {
            lastAutoEnterEnabled = false
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            activity.setPictureInPictureParams(
=======
            activity.trySetPictureInPictureParams(
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            activity.trySetPictureInPictureParams(
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            activity.trySetPictureInPictureParams(
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            activity.trySetPictureInPictureParams(
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                buildVideoPictureInPictureParams(
                    context = context,
                    player = player,
                    bounds = latestPlayerBoundsProvider(),
                    autoEnterEnabled = false,
                    seamlessResizeEnabled = false,
                )
            )
        }
        onDispose {
            player?.removeListener(listener)
            mini.clearActiveVideoSourceBounds(ownerToken)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && supportsPip && activity != null) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                activity.setPictureInPictureParams(
                    PictureInPictureParams.Builder()
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                activity.trySetPictureInPictureParams(
                    PictureInPictureParams.Builder()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                activity.trySetPictureInPictureParams(
                    PictureInPictureParams.Builder()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                activity.trySetPictureInPictureParams(
                    PictureInPictureParams.Builder()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                activity.trySetPictureInPictureParams(
                    PictureInPictureParams.Builder()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        .setAutoEnterEnabled(false)
                        .build()
                )
            }
        }
    }

    LaunchedEffect(activity, player, pipModeEnabled) {
        if (!pipModeEnabled || !supportsPip || activity == null) return@LaunchedEffect
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        // 布局回调只更新画中画来源区域，详情根组件无需订阅几何变化。
        snapshotFlow { latestPlayerBoundsProvider() }.collect { bounds ->
            val modeChanged = lastPipModeEnabled == null || lastPipModeEnabled != pipModeEnabled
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
        val mini = MiniPlayerManager.getInstance(context)
        // 布局回调只更新画中画来源区域，详情根组件无需订阅几何变化。
        snapshotFlow {
            playbackSignalTick to latestPlayerBoundsProvider()?.let(::Rect)
        }.collect { (_, bounds) ->
            mini.updateActiveVideoSourceBounds(ownerToken, bounds)
            val currentPlayer = latestPlayer
            val autoEnterEnabled = pipModeEnabled && currentPlayer?.isPlaying == true && mini.shouldEnterPip()
            val currentVideoSize = (currentPlayer?.videoSize?.width ?: 0) to (currentPlayer?.videoSize?.height ?: 0)
            val modeChanged = lastPipModeEnabled == null || lastPipModeEnabled != pipModeEnabled
            val playbackStateChanged = lastAutoEnterEnabled != autoEnterEnabled || lastVideoSize != currentVideoSize
            val initialBoundsAcquired = lastPipBounds == null && bounds != null && !bounds.isEmpty
<<<<<<< HEAD
<<<<<<< HEAD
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
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            val boundsChanged = hasMeaningfulVideoPlayerBoundsChange(lastPipBounds, bounds)
            val now = android.os.SystemClock.elapsedRealtime()
            if (!shouldApplyPipParamsUpdate(
                    pipModeEnabled = pipModeEnabled,
                    modeChanged = modeChanged,
                    boundsChanged = boundsChanged,
                    elapsedSinceLastUpdateMs = now - lastPipUpdateElapsedMs,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                    playbackStateChanged = playbackStateChanged,
                    initialBoundsAcquired = initialBoundsAcquired,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                    playbackStateChanged = playbackStateChanged,
                    initialBoundsAcquired = initialBoundsAcquired,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    playbackStateChanged = playbackStateChanged,
                    initialBoundsAcquired = initialBoundsAcquired,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    playbackStateChanged = playbackStateChanged,
                    initialBoundsAcquired = initialBoundsAcquired,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    playbackStateChanged = playbackStateChanged,
                    initialBoundsAcquired = initialBoundsAcquired,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    playbackStateChanged = playbackStateChanged,
                    initialBoundsAcquired = initialBoundsAcquired,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    playbackStateChanged = playbackStateChanged,
                    initialBoundsAcquired = initialBoundsAcquired,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                )
            ) return@collect

            lastPipBounds = bounds?.let(::Rect)
            lastPipModeEnabled = pipModeEnabled
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            lastPipUpdateElapsedMs = now
            val videoWidth = latestPlayer?.videoSize?.width ?: 0
            val videoHeight = latestPlayer?.videoSize?.height ?: 0
            val params = android.app.PictureInPictureParams.Builder()
                .setAspectRatio(resolveSafeAndroidPipRational(videoWidth, videoHeight))
                .setActions(buildPipPlaybackRemoteActions(context, latestPlayer))
                .apply {
                    bounds?.let(::setSourceRectHint)
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                        setAutoEnterEnabled(
                            pipModeEnabled && latestPlayer?.isPlaying == true &&
                                MiniPlayerManager.getInstance(context).shouldEnterPip()
                        )
                        setSeamlessResizeEnabled(pipModeEnabled)
                    }
                }
                .build()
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
            lastAutoEnterEnabled = autoEnterEnabled
            lastVideoSize = currentVideoSize
            lastPipUpdateElapsedMs = now
            val params = buildVideoPictureInPictureParams(
                context = context,
                player = currentPlayer,
                bounds = bounds,
                autoEnterEnabled = autoEnterEnabled,
                seamlessResizeEnabled = true,
            )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
            activity.setPictureInPictureParams(params)
=======
            activity.trySetPictureInPictureParams(params)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            activity.trySetPictureInPictureParams(params)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            activity.trySetPictureInPictureParams(params)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            activity.trySetPictureInPictureParams(params)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
    }
}

/** 播放及缓冲保留常亮，暂停、结束和空闲立即释放常亮资格。 */
@Composable
internal fun rememberVideoPlaybackKeepAwake(player: Player): Boolean {
    val shouldKeepAwake by produceState(
        initialValue = shouldKeepVideoPlaybackAwake(
            playWhenReady = player.playWhenReady,
            isPlaying = player.isPlaying,
            playbackState = player.playbackState,
        ),
        key1 = player,
    ) {
        fun update() {
            value = shouldKeepVideoPlaybackAwake(
                playWhenReady = player.playWhenReady,
                isPlaying = player.isPlaying,
                playbackState = player.playbackState,
            )
        }
        val listener = object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) = update()
            override fun onPlaybackStateChanged(playbackState: Int) = update()
            override fun onPlayWhenReadyChanged(playWhenReady: Boolean, reason: Int) = update()
        }
        player.addListener(listener)
        update()
        awaitDispose { player.removeListener(listener) }
    }
    return shouldKeepAwake
}

<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/**
 * 按 Window 维度以租约（引用计数）协调 FLAG_KEEP_SCREEN_ON。
 * 多个播放页面或覆盖层在转场重叠时各自持有独立 token：
 * 只要仍有任一活跃租约就不清标志，最后一个租约释放时立刻清标志，避免后退场误清先入场或残留常亮。
 */
internal class WindowKeepScreenOnCoordinator<W : Any>(
    private val addFlag: (W) -> Unit,
    private val clearFlag: (W) -> Unit,
) {
    private val activeLeases = java.util.WeakHashMap<W, MutableSet<Any>>()

    fun acquire(window: W, token: Any) {
        val leases = activeLeases.getOrPut(window) { LinkedHashSet() }
        val wasEmpty = leases.isEmpty()
        leases.add(token)
        if (wasEmpty) {
            addFlag(window)
        }
    }

    fun release(window: W, token: Any) {
        val leases = activeLeases[window] ?: return
        if (!leases.remove(token)) return
        if (leases.isEmpty()) {
            activeLeases.remove(window)
            clearFlag(window)
        }
    }

    fun hasActiveLeases(window: W): Boolean =
        activeLeases[window]?.isNotEmpty() == true

    fun clearIfIdle(window: W) {
        if (!hasActiveLeases(window)) {
            clearFlag(window)
        }
    }
}

internal val AppWindowKeepScreenOnCoordinator = WindowKeepScreenOnCoordinator<Window>(
    addFlag = { it.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON) },
    clearFlag = { it.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON) },
)

@Composable
internal fun WindowKeepScreenOnEffect(
    window: Window?,
    keepAwake: Boolean,
) {
    val leaseToken = remember { Any() }
    DisposableEffect(window, keepAwake) {
        if (window != null && keepAwake) {
            AppWindowKeepScreenOnCoordinator.acquire(window, leaseToken)
        }
        onDispose {
            if (window != null && keepAwake) {
                AppWindowKeepScreenOnCoordinator.release(window, leaseToken)
            }
        }
    }
}

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
@Composable
internal fun VideoDetailKeepScreenOnEffect(
    window: Window?,
    player: Player,
<<<<<<< HEAD
<<<<<<< HEAD
) {
    val shouldKeepAwake = rememberVideoPlaybackKeepAwake(player)
    DisposableEffect(window, shouldKeepAwake) {
        if (shouldKeepAwake) window?.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        else window?.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        onDispose {
            if (shouldKeepAwake) window?.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
    }
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    enabled: Boolean = true,
) {
    val shouldKeepAwake = enabled && rememberVideoPlaybackKeepAwake(player)
    WindowKeepScreenOnEffect(
        window = window,
        keepAwake = shouldKeepAwake,
    )
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}

@Composable
internal fun VideoDetailSystemBarsEffect(
    view: View,
    window: Window?,
    insetsController: WindowInsetsControllerCompat?,
    isScreenActive: Boolean,
    spec: VideoDetailSystemBarsApplySpec,
    reapplyGeneration: Int = 0,
    playerBackdropDarkIcons: State<Boolean>? = null,
) {
    // The generation re-commits the same policy after a cancelled return or a retained route
    // becomes topmost again.
    val darkIcons = playerBackdropDarkIcons?.value == true
    val effectiveSpec = remember(spec, reapplyGeneration, darkIcons) {
        if (darkIcons) spec.copy(lightStatusBars = true) else spec
    }
    SideEffect {
        if (view.isInEditMode || !isScreenActive || window == null || insetsController == null) return@SideEffect
        applyVideoDetailSystemBarsSpec(window, insetsController, effectiveSpec)
    }
}
