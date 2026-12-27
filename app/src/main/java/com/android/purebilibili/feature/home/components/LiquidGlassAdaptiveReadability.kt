package com.android.purebilibili.feature.home.components

<<<<<<< HEAD
=======
import androidx.lifecycle.compose.collectAsStateWithLifecycle
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.graphics.Bitmap
import android.graphics.Rect
import android.os.Build
import android.os.Handler
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import android.os.Looper
=======
import android.os.HandlerThread
import android.os.Process
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import android.os.HandlerThread
import android.os.Process
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import android.os.HandlerThread
import android.os.Process
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import android.os.HandlerThread
import android.os.Process
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import android.os.HandlerThread
import android.os.Process
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import android.os.HandlerThread
import android.os.Process
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import android.os.SystemClock
import android.view.PixelCopy
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.collectAsState
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.layout.findRootCoordinates
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.withContext
import kotlinx.coroutines.NonCancellable
import kotlin.coroutines.suspendCoroutine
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
import androidx.compose.ui.geometry.Rect as ComposeRect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.boundsInWindow
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlin.coroutines.resume
import kotlin.math.pow
import kotlin.math.roundToInt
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
import androidx.compose.ui.layout.findRootCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.IntRect
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.android.purebilibili.core.ui.blur.LocalChromeBackdropRecordingAllowed
import com.android.purebilibili.core.ui.blur.LocalFoldableChromeBackdropPaused
import com.android.purebilibili.core.ui.liquidglass.policy.LocalGlassQualityTier
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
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

private const val ADAPTIVE_READABILITY_SAMPLE_WIDTH = 24
private const val ADAPTIVE_READABILITY_SAMPLE_HEIGHT = 8
private const val ADAPTIVE_READABILITY_LIGHT_TO_DARK_THRESHOLD = 0.58f
private const val ADAPTIVE_READABILITY_DARK_TO_LIGHT_THRESHOLD = 0.42f
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
private val adaptiveReadabilityPixelCopyHandler by lazy(LazyThreadSafetyMode.NONE) {
    Handler(Looper.getMainLooper())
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
private val adaptiveReadabilityPixelCopyThread by lazy(LazyThreadSafetyMode.SYNCHRONIZED) {
    HandlerThread("LiquidGlassReadability", Process.THREAD_PRIORITY_BACKGROUND).apply { start() }
}
private val adaptiveReadabilityPixelCopyHandler by lazy(LazyThreadSafetyMode.SYNCHRONIZED) {
    Handler(adaptiveReadabilityPixelCopyThread.looper)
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
private val adaptiveReadabilityPixelCopyMutex = Mutex()

internal enum class LiquidGlassAdaptiveForegroundTone {
    DARK,
    LIGHT,
}

internal fun resolveLiquidGlassAdaptiveForegroundTone(
    previous: LiquidGlassAdaptiveForegroundTone?,
    backgroundLuminance: Float,
): LiquidGlassAdaptiveForegroundTone {
    val luminance = backgroundLuminance.coerceIn(0f, 1f)
    return when (previous) {
        null -> if (luminance >= 0.5f) {
            LiquidGlassAdaptiveForegroundTone.DARK
        } else {
            LiquidGlassAdaptiveForegroundTone.LIGHT
        }
        LiquidGlassAdaptiveForegroundTone.DARK ->
            if (luminance < ADAPTIVE_READABILITY_DARK_TO_LIGHT_THRESHOLD) {
                LiquidGlassAdaptiveForegroundTone.LIGHT
            } else {
                previous
            }
        LiquidGlassAdaptiveForegroundTone.LIGHT ->
            if (luminance > ADAPTIVE_READABILITY_LIGHT_TO_DARK_THRESHOLD) {
                LiquidGlassAdaptiveForegroundTone.DARK
            } else {
                previous
            }
    }
}

@Stable
internal class LiquidGlassAdaptiveReadabilityState {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    internal var sampleBounds: Rect? by mutableStateOf(null)
=======
    internal var sampleBounds: IntRect? by mutableStateOf(null)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    internal var sampleBounds: IntRect? by mutableStateOf(null)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    internal var sampleBounds: IntRect? by mutableStateOf(null)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    internal var sampleBounds: IntRect? by mutableStateOf(null)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    internal var sampleBounds: IntRect? by mutableStateOf(null)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    internal var sampleBounds: IntRect? by mutableStateOf(null)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        private set

    internal var inViewport by mutableStateOf(false)

    internal var foregroundTone: LiquidGlassAdaptiveForegroundTone? by mutableStateOf(null)
        private set

    internal fun updateBounds(bounds: ComposeRect) {
        val left = bounds.left.roundToInt()
        val top = bounds.top.roundToInt()
        val right = bounds.right.roundToInt()
        val bottom = bounds.bottom.roundToInt()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        sampleBounds = if (right > left && bottom > top) {
            Rect(left, top, right, bottom)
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
        val previous = sampleBounds
        if (previous != null && previous.left == left && previous.top == top &&
            previous.right == right && previous.bottom == bottom
        ) return
        sampleBounds = if (right > left && bottom > top) {
            IntRect(left, top, right, bottom)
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
        } else {
            null
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    internal fun updateLuminance(luminance: Float) {
=======
    internal fun updateLuminance(region: IntRect, luminance: Float) {
        if (!inViewport || sampleBounds !== region) return
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    internal fun updateLuminance(region: IntRect, luminance: Float) {
        if (!inViewport || sampleBounds !== region) return
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    internal fun updateLuminance(region: IntRect, luminance: Float) {
        if (!inViewport || sampleBounds !== region) return
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    internal fun updateLuminance(region: IntRect, luminance: Float) {
        if (!inViewport || sampleBounds !== region) return
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    internal fun updateLuminance(region: IntRect, luminance: Float) {
        if (!inViewport || sampleBounds !== region) return
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    internal fun updateLuminance(region: IntRect, luminance: Float) {
        if (!inViewport || sampleBounds !== region) return
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        foregroundTone = resolveLiquidGlassAdaptiveForegroundTone(
            previous = foregroundTone,
            backgroundLuminance = luminance,
        )
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD

    internal fun reset() {
        sampleBounds = null
        foregroundTone = null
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
}

@Composable
internal fun rememberLiquidGlassAdaptiveReadabilityState(
    enabled: Boolean,
    samplingAllowed: Boolean = true,
): LiquidGlassAdaptiveReadabilityState {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val context = LocalContext.current
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    val activity = remember(context) { context.findLiquidGlassHostActivity() }
    val state = remember { LiquidGlassAdaptiveReadabilityState() }
    val visualActive = com.android.purebilibili.core.ui.rememberVisualWorkActive() && samplingAllowed
    androidx.compose.runtime.LaunchedEffect(enabled, activity, lifecycle, state, visualActive) {
        if (!enabled || activity == null || Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            state.reset()
            return@LaunchedEffect
        }
        lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            snapshotFlow {
                visualActive && state.inViewport && state.sampleBounds != null
            }.collectLatest { active ->
                if (!active) return@collectLatest
                val decorView = activity.window.decorView
                val draws = Channel<Unit>(Channel.CONFLATED)
                val stopObserving = observeLiquidGlassReadabilityDraws(decorView.viewTreeObserver) {
                    draws.trySend(Unit)
                }
                // 恢复可见时先更新当前背景；之后只响应窗口实际绘制。
                draws.trySend(Unit)
                val bitmap = Bitmap.createBitmap(
                    ADAPTIVE_READABILITY_SAMPLE_WIDTH,
                    ADAPTIVE_READABILITY_SAMPLE_HEIGHT,
                    Bitmap.Config.ARGB_8888,
                )
                val pixels = IntArray(bitmap.width * bitmap.height)
                try {
                    sampleLiquidGlassReadabilityOnDraw(draws, SystemClock::uptimeMillis) {
                        val sourceBounds = state.sampleBounds?.clampedTo(
                            width = decorView.width,
                            height = decorView.height,
                        )
                        if (sourceBounds != null) {
                            val luminance = adaptiveReadabilityPixelCopyMutex.withLock {
                                sampleWindowLuminance(activity, sourceBounds, bitmap, pixels)
                            }
                            // PixelCopy 不可取消；已隐藏的会话只回收结果，不再更新文字。
                            currentCoroutineContext().ensureActive()
                            luminance?.let(state::updateLuminance)
                        }
                    }
                } finally {
                    stopObserving()
                    draws.close()
                    bitmap.recycle()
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
    val state = remember(enabled) { LiquidGlassAdaptiveReadabilityState() }
    if (!enabled || Build.VERSION.SDK_INT < Build.VERSION_CODES.O || !samplingAllowed ||
        !LocalChromeBackdropRecordingAllowed.current || LocalFoldableChromeBackdropPaused.current ||
        !com.android.purebilibili.core.ui.rememberVisualWorkActive()
    ) return state
    val context = LocalContext.current
    val activity = remember(context) { context.findLiquidGlassHostActivity() } ?: return state
    val tier = LocalGlassQualityTier.current
    val feedScrolling = com.android.purebilibili.feature.home.LocalHomeFeedScrollInProgress.current
<<<<<<< HEAD
<<<<<<< HEAD
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    androidx.compose.runtime.LaunchedEffect(activity, lifecycle, state, tier, feedScrolling) {
        lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            snapshotFlow {
                tier.value.allowsRealtimeBackdrop && state.inViewport && state.sampleBounds != null
            }.collectLatest { active ->
                if (active) sampleVisibleChrome(activity, state) { feedScrolling.value }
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
    val motionLocked = com.android.purebilibili.core.ui.HighPriorityMotionLock.isActive.collectAsState()
=======
    val motionLocked = com.android.purebilibili.core.ui.HighPriorityMotionLock.isActive.collectAsStateWithLifecycle()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    androidx.compose.runtime.LaunchedEffect(activity, lifecycle, state, tier, feedScrolling, motionLocked) {
        lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            snapshotFlow {
                !motionLocked.value && tier.value.allowsRealtimeBackdrop && state.inViewport && state.sampleBounds != null
            }.collectLatest { active ->
                if (active) sampleVisibleChrome(activity, state) { feedScrolling.value }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            }
        }
    }
    return state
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
private suspend fun sampleVisibleChrome(
    activity: Activity,
    state: LiquidGlassAdaptiveReadabilityState,
    isScrolling: () -> Boolean,
) {
    val decorView = activity.window.decorView
    val bitmap = Bitmap.createBitmap(
        ADAPTIVE_READABILITY_SAMPLE_WIDTH,
        ADAPTIVE_READABILITY_SAMPLE_HEIGHT,
        Bitmap.Config.ARGB_8888,
    )
    val pixels = IntArray(bitmap.width * bitmap.height)
    val draws = Channel<Unit>(Channel.CONFLATED)
    // 采样等待期间只需一次唤醒。提交拷贝前重新放行，保留拷贝过程中出现的下一帧。
    var pending = true
    draws.trySend(Unit)
    val stopObserving = observeLiquidGlassReadabilityDraws(decorView.viewTreeObserver) {
        if (!pending) {
            pending = true
            draws.trySend(Unit)
        }
    }
    try {
        sampleLiquidGlassReadabilityOnDraw(draws, SystemClock::uptimeMillis) {
            if (isScrolling()) {
                androidx.compose.runtime.snapshotFlow { isScrolling() }.first { !it }
            }
            adaptiveReadabilityPixelCopyMutex.withLock {
                pending = false
                val region = state.sampleBounds ?: return@withLock
                val width = decorView.width
                val height = decorView.height
                val source = region.clampedTo(width, height) ?: return@withLock
                val luminance = sampleWindowLuminance(activity, source, bitmap, pixels)
                currentCoroutineContext().ensureActive()
                if (luminance != null && decorView.width == width && decorView.height == height) {
                    state.updateLuminance(region, luminance)
                }
            }
        }
    } finally {
        stopObserving()
        draws.close()
        bitmap.recycle()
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
internal fun Modifier.trackLiquidGlassAdaptiveReadability(
    state: LiquidGlassAdaptiveReadabilityState,
    enabled: Boolean,
): Modifier = if (enabled) {
    onGloballyPositioned { coordinates ->
        val bounds = coordinates.boundsInWindow()
        val viewport = coordinates.findRootCoordinates().boundsInWindow()
        state.inViewport = coordinates.isAttached && bounds.width > 0f && bounds.height > 0f && bounds.overlaps(viewport)
        state.updateBounds(bounds)
    }
} else {
    this
}

@Composable
internal fun rememberLiquidGlassAdaptiveContentColor(
    stableColor: Color,
    state: LiquidGlassAdaptiveReadabilityState,
    enabled: Boolean,
    contrastBackgroundColor: Color? = null,
): Color {
    val sampledColor = if (enabled) {
        when (state.foregroundTone) {
            LiquidGlassAdaptiveForegroundTone.DARK -> Color.Black.copy(alpha = 0.90f)
            LiquidGlassAdaptiveForegroundTone.LIGHT -> Color.White.copy(alpha = 0.96f)
            null -> stableColor
        }
    } else {
        stableColor
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val targetColor = resolveLiquidGlassContrastGuardedForeground(
        sampledColor = sampledColor,
        stableColor = stableColor,
        backgroundColor = contrastBackgroundColor,
    )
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
    val targetColor = remember(sampledColor, stableColor, contrastBackgroundColor) {
        resolveLiquidGlassContrastGuardedForeground(
            sampledColor = sampledColor,
            stableColor = stableColor,
            backgroundColor = contrastBackgroundColor,
        )
    }
    if (!com.android.purebilibili.core.ui.LocalComponentMotionEnabled.current ||
        com.android.purebilibili.core.ui.LocalSystemReduceMotion.current
    ) return targetColor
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
    val animatedColor by animateColorAsState(
        targetValue = targetColor,
        animationSpec = tween(durationMillis = 240),
        label = "liquidGlassAdaptiveContentColor",
    )
    return animatedColor
}

internal fun resolveLiquidGlassContrastGuardedForeground(
    sampledColor: Color,
    stableColor: Color,
    backgroundColor: Color?,
    minimumContrastRatio: Float = 3f,
): Color {
    val background = backgroundColor ?: return sampledColor
    if (liquidGlassContrastRatio(sampledColor, background) >= minimumContrastRatio) {
        return sampledColor
    }
    if (liquidGlassContrastRatio(stableColor, background) >= minimumContrastRatio) {
        return stableColor
    }
    return listOf(Color.Black, Color.White)
        .maxBy { candidate -> liquidGlassContrastRatio(candidate, background) }
}

private fun liquidGlassContrastRatio(foreground: Color, background: Color): Float {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val lighter = maxOf(foreground.luminance(), background.luminance())
    val darker = minOf(foreground.luminance(), background.luminance())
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
    val fg = foreground.luminance()
    val bg = background.luminance()
    val lighter = maxOf(fg, bg)
    val darker = minOf(fg, bg)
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
    return (lighter + 0.05f) / (darker + 0.05f)
}

private suspend fun sampleWindowLuminance(
    activity: Activity,
    sourceBounds: Rect,
    bitmap: Bitmap,
    pixels: IntArray,
): Float? = withContext(NonCancellable) {
    // 等 PixelCopy 回调后才结束会话，避免取消时回收仍在写入的缓冲。
    suspendCoroutine { continuation ->
        try {
            PixelCopy.request(
                activity.window,
                sourceBounds,
                bitmap,
                { result ->
                    val luminance = if (result == PixelCopy.SUCCESS) bitmap.averageRelativeLuminance(pixels) else null
                    continuation.resume(luminance)
                },
                adaptiveReadabilityPixelCopyHandler,
            )
        } catch (_: IllegalArgumentException) {
            continuation.resume(null)
        }
    }
}

private fun Bitmap.averageRelativeLuminance(pixels: IntArray): Float {
    getPixels(pixels, 0, width, 0, 0, width, height)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    if (pixels.isEmpty()) return 0.5f
    var total = 0.0
    pixels.forEach { pixel ->
        val red = ((pixel shr 16) and 0xFF) / 255.0
        val green = ((pixel shr 8) and 0xFF) / 255.0
        val blue = (pixel and 0xFF) / 255.0
        total += 0.2126 * red.toLinearChannel() +
            0.7152 * green.toLinearChannel() +
            0.0722 * blue.toLinearChannel()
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
    return averageLiquidGlassLuminance(pixels)
}

// PixelCopy 固定输出 8 位 sRGB，每个通道值只需线性化一次。
private object LinearSrgb {
    val channels = DoubleArray(256) { byte ->
        val value = byte / 255.0
        if (value <= 0.04045) value / 12.92 else ((value + 0.055) / 1.055).pow(2.4)
    }
}

internal fun averageLiquidGlassLuminance(pixels: IntArray): Float {
    if (pixels.isEmpty()) return 0.5f
    val linear = LinearSrgb.channels
    var total = 0.0
    for (pixel in pixels) {
        total += 0.2126 * linear[(pixel ushr 16) and 255] +
            0.7152 * linear[(pixel ushr 8) and 255] +
            0.0722 * linear[pixel and 255]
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
    return (total / pixels.size).toFloat().coerceIn(0f, 1f)
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
private fun Double.toLinearChannel(): Double =
    if (this <= 0.04045) this / 12.92 else ((this + 0.055) / 1.055).pow(2.4)

private fun Rect.clampedTo(width: Int, height: Int): Rect? {
=======
private fun IntRect.clampedTo(width: Int, height: Int): Rect? {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
private fun IntRect.clampedTo(width: Int, height: Int): Rect? {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
private fun IntRect.clampedTo(width: Int, height: Int): Rect? {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
private fun IntRect.clampedTo(width: Int, height: Int): Rect? {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
private fun IntRect.clampedTo(width: Int, height: Int): Rect? {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
private fun IntRect.clampedTo(width: Int, height: Int): Rect? {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    if (width <= 0 || height <= 0) return null
    val clamped = Rect(
        left.coerceIn(0, width),
        top.coerceIn(0, height),
        right.coerceIn(0, width),
        bottom.coerceIn(0, height),
    )
    return clamped.takeIf { it.width() > 0 && it.height() > 0 }
}

private tailrec fun Context.findLiquidGlassHostActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findLiquidGlassHostActivity()
    else -> null
}
