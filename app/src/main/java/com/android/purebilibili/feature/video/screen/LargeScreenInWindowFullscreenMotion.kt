package com.android.purebilibili.feature.video.screen

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp

private const val IN_WINDOW_FULLSCREEN_CORNER_DP = 12f

internal val LocalLargeScreenInWindowFullscreenMotion =
    compositionLocalOf<LargeScreenInWindowFullscreenMotionState?> { null }

internal enum class LargeScreenFullscreenMorphDirection {
    None,
    Entering,
    Exiting,
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal data class LargeScreenFullscreenLayerFrame(
    val translationXPx: Float,
    val translationYPx: Float,
    val scale: Float,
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
internal enum class LargeScreenFullscreenLayerPhase {
    Identity,
    Start,
    Animated,
}

internal data class LargeScreenFullscreenLayerFrame(
    val translationXPx: Float,
    val translationYPx: Float,
    val scaleX: Float,
    val scaleY: Float,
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
    val cornerRadiusDp: Float,
    val clip: Boolean,
) {
    companion object {
        val Identity = LargeScreenFullscreenLayerFrame(
            translationXPx = 0f,
            translationYPx = 0f,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            scale = 1f,
=======
            scaleX = 1f,
            scaleY = 1f,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            scaleX = 1f,
            scaleY = 1f,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            scaleX = 1f,
            scaleY = 1f,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            scaleX = 1f,
            scaleY = 1f,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            scaleX = 1f,
            scaleY = 1f,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            scaleX = 1f,
            scaleY = 1f,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            cornerRadiusDp = 0f,
            clip = false,
        )
    }
}

/**
 * 计算大屏窗口内全屏进场（内联槽位 → 全窗）的纯图层几何帧。
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
 * 两轴保持等比缩放，避免视频画面拉伸，且不逐帧重测播放器或控制栏。
=======
 * 两轴按实际矩形宽高分别缩放，且不逐帧重测播放器或控制栏。
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
 * 两轴按实际矩形宽高分别缩放，且不逐帧重测播放器或控制栏。
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
 * 两轴按实际矩形宽高分别缩放，且不逐帧重测播放器或控制栏。
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
 * 两轴按实际矩形宽高分别缩放，且不逐帧重测播放器或控制栏。
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
 * 两轴按实际矩形宽高分别缩放，且不逐帧重测播放器或控制栏。
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
 * 两轴按实际矩形宽高分别缩放，且不逐帧重测播放器或控制栏。
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 */
internal fun resolveLargeScreenFullscreenEnterFrame(
    inlineBounds: Rect?,
    windowSize: Size,
    progress: Float,
    reducedMotion: Boolean,
): LargeScreenFullscreenLayerFrame {
    val p = progress.coerceIn(0f, 1f)
    if (reducedMotion || p >= 0.999f || inlineBounds == null ||
        inlineBounds.width <= 1f || inlineBounds.height <= 1f ||
        windowSize.width <= 1f || windowSize.height <= 1f
    ) {
        return LargeScreenFullscreenLayerFrame.Identity
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val startScale = (inlineBounds.width / windowSize.width).coerceIn(0.35f, 1f)
    val scale = startScale + (1f - startScale) * p
=======
    val startScaleX = inlineBounds.width / windowSize.width
    val startScaleY = inlineBounds.height / windowSize.height
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val startScaleX = inlineBounds.width / windowSize.width
    val startScaleY = inlineBounds.height / windowSize.height
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val startScaleX = inlineBounds.width / windowSize.width
    val startScaleY = inlineBounds.height / windowSize.height
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val startScaleX = inlineBounds.width / windowSize.width
    val startScaleY = inlineBounds.height / windowSize.height
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val startScaleX = inlineBounds.width / windowSize.width
    val startScaleY = inlineBounds.height / windowSize.height
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val startScaleX = inlineBounds.width / windowSize.width
    val startScaleY = inlineBounds.height / windowSize.height
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val targetCenterX = windowSize.width / 2f
    val targetCenterY = windowSize.height / 2f
    val currentCenterX = inlineBounds.center.x + (targetCenterX - inlineBounds.center.x) * p
    val currentCenterY = inlineBounds.center.y + (targetCenterY - inlineBounds.center.y) * p
    val cornerDp = IN_WINDOW_FULLSCREEN_CORNER_DP * (1f - p)
    return LargeScreenFullscreenLayerFrame(
        translationXPx = currentCenterX - targetCenterX,
        translationYPx = currentCenterY - targetCenterY,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        scale = scale,
=======
        scaleX = startScaleX + (1f - startScaleX) * p,
        scaleY = startScaleY + (1f - startScaleY) * p,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        scaleX = startScaleX + (1f - startScaleX) * p,
        scaleY = startScaleY + (1f - startScaleY) * p,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        scaleX = startScaleX + (1f - startScaleX) * p,
        scaleY = startScaleY + (1f - startScaleY) * p,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        scaleX = startScaleX + (1f - startScaleX) * p,
        scaleY = startScaleY + (1f - startScaleY) * p,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        scaleX = startScaleX + (1f - startScaleX) * p,
        scaleY = startScaleY + (1f - startScaleY) * p,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        scaleX = startScaleX + (1f - startScaleX) * p,
        scaleY = startScaleY + (1f - startScaleY) * p,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        cornerRadiusDp = cornerDp,
        clip = cornerDp > 0.1f,
    )
}

/**
 * 计算大屏窗口内全屏退场（全窗 → 内联槽位）的纯图层几何帧。
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
 * 播放器以内联槽位中心为原点，从全窗中心等比缩回目标槽位。
=======
 * 播放器以内联槽位中心为原点，从全窗矩形缩回目标槽位。
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
 * 播放器以内联槽位中心为原点，从全窗矩形缩回目标槽位。
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
 * 播放器以内联槽位中心为原点，从全窗矩形缩回目标槽位。
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
 * 播放器以内联槽位中心为原点，从全窗矩形缩回目标槽位。
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
 * 播放器以内联槽位中心为原点，从全窗矩形缩回目标槽位。
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
 * 播放器以内联槽位中心为原点，从全窗矩形缩回目标槽位。
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 */
internal fun resolveLargeScreenFullscreenExitFrame(
    inlineBounds: Rect?,
    windowSize: Size,
    progress: Float,
    reducedMotion: Boolean,
): LargeScreenFullscreenLayerFrame {
    val p = progress.coerceIn(0f, 1f)
    if (reducedMotion || p >= 0.999f || inlineBounds == null ||
        inlineBounds.width <= 1f || inlineBounds.height <= 1f ||
        windowSize.width <= 1f || windowSize.height <= 1f
    ) {
        return LargeScreenFullscreenLayerFrame.Identity
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val startScale = (windowSize.width / inlineBounds.width).coerceIn(1f, 2.8f)
    val scale = startScale + (1f - startScale) * p
=======
    val startScaleX = windowSize.width / inlineBounds.width
    val startScaleY = windowSize.height / inlineBounds.height
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val startScaleX = windowSize.width / inlineBounds.width
    val startScaleY = windowSize.height / inlineBounds.height
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val startScaleX = windowSize.width / inlineBounds.width
    val startScaleY = windowSize.height / inlineBounds.height
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val startScaleX = windowSize.width / inlineBounds.width
    val startScaleY = windowSize.height / inlineBounds.height
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val startScaleX = windowSize.width / inlineBounds.width
    val startScaleY = windowSize.height / inlineBounds.height
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val startScaleX = windowSize.width / inlineBounds.width
    val startScaleY = windowSize.height / inlineBounds.height
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val startCenterX = windowSize.width / 2f
    val startCenterY = windowSize.height / 2f
    val currentCenterX = startCenterX + (inlineBounds.center.x - startCenterX) * p
    val currentCenterY = startCenterY + (inlineBounds.center.y - startCenterY) * p
    return LargeScreenFullscreenLayerFrame(
        translationXPx = currentCenterX - inlineBounds.center.x,
        translationYPx = currentCenterY - inlineBounds.center.y,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        scale = scale,
=======
        scaleX = startScaleX + (1f - startScaleX) * p,
        scaleY = startScaleY + (1f - startScaleY) * p,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        scaleX = startScaleX + (1f - startScaleX) * p,
        scaleY = startScaleY + (1f - startScaleY) * p,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        scaleX = startScaleX + (1f - startScaleX) * p,
        scaleY = startScaleY + (1f - startScaleY) * p,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        scaleX = startScaleX + (1f - startScaleX) * p,
        scaleY = startScaleY + (1f - startScaleY) * p,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        scaleX = startScaleX + (1f - startScaleX) * p,
        scaleY = startScaleY + (1f - startScaleY) * p,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        scaleX = startScaleX + (1f - startScaleX) * p,
        scaleY = startScaleY + (1f - startScaleY) * p,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        cornerRadiusDp = 0f,
        clip = false,
    )
}

/** 退出窗口内全屏时，侧栏与简介在后半段淡入，避免播放器缩回中途被侧栏抢戏。 */
internal fun resolveLargeScreenFullscreenExitChromeAlpha(
    direction: LargeScreenFullscreenMorphDirection,
    progress: Float,
    reducedMotion: Boolean,
): Float {
    if (reducedMotion || direction != LargeScreenFullscreenMorphDirection.Exiting) return 1f
    val p = progress.coerceIn(0f, 1f)
    return ((p - 0.2f) / 0.8f).coerceIn(0f, 1f)
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
internal fun shouldEnableLargeScreenInWindowFullscreenHost(
    useLargeScreenLayout: Boolean,
    isOrientationDrivenFullscreen: Boolean,
    isTabletopPosture: Boolean,
    isInPipMode: Boolean,
    isPortraitFullscreen: Boolean = false,
    isHingeSplitPane: Boolean = false,
): Boolean = useLargeScreenLayout &&
    !isOrientationDrivenFullscreen &&
    !isTabletopPosture &&
    !isInPipMode &&
    !isPortraitFullscreen &&
    !isHingeSplitPane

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
internal fun shouldAnimateLargeScreenInWindowFullscreen(
    enabled: Boolean,
    previousFullscreen: Boolean?,
    isFullscreenMode: Boolean,
    reducedMotion: Boolean,
    surfaceTransformSupported: Boolean,
    inlineBounds: Rect?,
    rootSize: Size,
): Boolean = enabled &&
    previousFullscreen != null &&
    previousFullscreen != isFullscreenMode &&
    !reducedMotion &&
    surfaceTransformSupported &&
    inlineBounds != null &&
    inlineBounds.width > 1f &&
    inlineBounds.height > 1f &&
    rootSize.width > 1f &&
    rootSize.height > 1f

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
internal fun resolveLargeScreenFullscreenLayerPhase(
    transitionEnabled: Boolean,
    surfaceTransformSupported: Boolean,
    reducedMotion: Boolean,
    previousFullscreen: Boolean?,
    direction: LargeScreenFullscreenMorphDirection,
    targetFullscreen: Boolean,
): LargeScreenFullscreenLayerPhase {
    if (!transitionEnabled || !surfaceTransformSupported || reducedMotion) {
        return LargeScreenFullscreenLayerPhase.Identity
    }
    if (previousFullscreen != null && previousFullscreen != targetFullscreen) {
        return LargeScreenFullscreenLayerPhase.Start
    }
    val targetDirection = if (targetFullscreen) {
        LargeScreenFullscreenMorphDirection.Entering
    } else {
        LargeScreenFullscreenMorphDirection.Exiting
    }
    return if (direction == targetDirection) {
        LargeScreenFullscreenLayerPhase.Animated
    } else {
        LargeScreenFullscreenLayerPhase.Identity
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
@Stable
internal class LargeScreenInWindowFullscreenMotionState(
    val progress: Animatable<Float, *>,
    initialReducedMotion: Boolean,
) {
    var direction by mutableStateOf(LargeScreenFullscreenMorphDirection.None)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var frozenInlineBounds by mutableStateOf<Rect?>(null)
    var frozenWindowSize by mutableStateOf(Size.Zero)
    var reducedMotion by mutableStateOf(initialReducedMotion)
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
    var previousFullscreen by mutableStateOf<Boolean?>(null)
    var frozenInlineBounds by mutableStateOf<Rect?>(null)
    var frozenWindowSize by mutableStateOf(Size.Zero)
    var transitionEnabled by mutableStateOf(false)
    var reducedMotion by mutableStateOf(initialReducedMotion)
    private var transitionGeneration: Long = 0L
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
    // SurfaceView renders in an independent BLAST layer; Compose graphicsLayer scale/clip
    // can leave its SurfaceControl stuck at the inline pane bounds on Android 14/15.
    var surfaceTransformSupported by mutableStateOf(false)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun exitChromeAlpha(): Float = resolveLargeScreenFullscreenExitChromeAlpha(
        direction = direction,
        progress = progress.value,
        reducedMotion = reducedMotion,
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
    fun beginTransition(): Long = ++transitionGeneration

    fun finishTransition(generation: Long) {
        if (transitionGeneration == generation) {
            direction = LargeScreenFullscreenMorphDirection.None
        }
    }

    fun exitChromeAlpha(): Float {
        return when (resolveLargeScreenFullscreenLayerPhase(
            transitionEnabled = transitionEnabled,
            surfaceTransformSupported = surfaceTransformSupported,
            reducedMotion = reducedMotion,
            previousFullscreen = previousFullscreen,
            direction = direction,
            targetFullscreen = false,
        )) {
            LargeScreenFullscreenLayerPhase.Start -> 0f
            LargeScreenFullscreenLayerPhase.Animated -> resolveLargeScreenFullscreenExitChromeAlpha(
                direction = direction,
                progress = progress.value,
                reducedMotion = reducedMotion,
            )
            LargeScreenFullscreenLayerPhase.Identity -> 1f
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
internal fun rememberLargeScreenInWindowFullscreenMotionState(
    enabled: Boolean,
    isFullscreenMode: Boolean,
    reducedMotion: Boolean,
    geometry: LargeScreenVideoTransitionGeometry,
): LargeScreenInWindowFullscreenMotionState {
    val progress = remember { Animatable(1f) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var previousFullscreen by remember { mutableStateOf<Boolean?>(null) }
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
    val state = remember(progress) {
        LargeScreenInWindowFullscreenMotionState(
            progress = progress,
            initialReducedMotion = reducedMotion,
        )
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    state.reducedMotion = reducedMotion

    LaunchedEffect(enabled, isFullscreenMode, reducedMotion) {
        val previous = previousFullscreen
        previousFullscreen = isFullscreenMode
        val inlineBounds = geometry.playerBoundsInRoot
        val rootSize = geometry.rootSize
        if (!shouldAnimateLargeScreenInWindowFullscreen(
                enabled = enabled,
                previousFullscreen = previous,
                isFullscreenMode = isFullscreenMode,
                reducedMotion = reducedMotion,
                surfaceTransformSupported = state.surfaceTransformSupported,
                inlineBounds = inlineBounds,
                rootSize = rootSize,
            )
        ) {
            state.direction = LargeScreenFullscreenMorphDirection.None
            progress.snapTo(1f)
            return@LaunchedEffect
        }
        state.frozenInlineBounds = inlineBounds
        state.frozenWindowSize = rootSize
        state.direction = if (isFullscreenMode) {
            LargeScreenFullscreenMorphDirection.Entering
        } else {
            LargeScreenFullscreenMorphDirection.Exiting
        }
        progress.snapTo(0f)
        progress.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = 1f,
                stiffness = if (isFullscreenMode) 420f else 460f,
                visibilityThreshold = 0.001f,
            ),
        )
        state.direction = LargeScreenFullscreenMorphDirection.None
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
    state.transitionEnabled = enabled
    state.reducedMotion = reducedMotion

    LaunchedEffect(enabled, isFullscreenMode, reducedMotion) {
        val generation = state.beginTransition()
        try {
            val previous = state.previousFullscreen
            val inlineBounds = geometry.playerBoundsInRoot
            val rootSize = geometry.rootSize
            if (!shouldAnimateLargeScreenInWindowFullscreen(
                    enabled = enabled,
                    previousFullscreen = previous,
                    isFullscreenMode = isFullscreenMode,
                    reducedMotion = reducedMotion,
                    surfaceTransformSupported = state.surfaceTransformSupported,
                    inlineBounds = inlineBounds,
                    rootSize = rootSize,
                )
            ) {
                state.direction = LargeScreenFullscreenMorphDirection.None
                progress.snapTo(1f)
                state.previousFullscreen = isFullscreenMode
                return@LaunchedEffect
            }
            state.frozenInlineBounds = inlineBounds
            state.frozenWindowSize = rootSize
            progress.snapTo(0f)
            state.direction = if (isFullscreenMode) {
                LargeScreenFullscreenMorphDirection.Entering
            } else {
                LargeScreenFullscreenMorphDirection.Exiting
            }
            state.previousFullscreen = isFullscreenMode
            progress.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = 1f,
                    stiffness = if (isFullscreenMode) 420f else 460f,
                    visibilityThreshold = 0.001f,
                ),
            )
        } finally {
            state.finishTransition(generation)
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

    return state
}

internal fun Modifier.largeScreenFullscreenEnterLayer(
    state: LargeScreenInWindowFullscreenMotionState,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
): Modifier = graphicsLayer {
    if (!state.surfaceTransformSupported ||
        state.direction != LargeScreenFullscreenMorphDirection.Entering
    ) return@graphicsLayer
    val frame = resolveLargeScreenFullscreenEnterFrame(
        inlineBounds = state.frozenInlineBounds,
        windowSize = size,
        progress = state.progress.value,
        reducedMotion = state.reducedMotion,
    )
    transformOrigin = TransformOrigin.Center
    translationX = frame.translationXPx
    translationY = frame.translationYPx
    scaleX = frame.scale
    scaleY = frame.scale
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
    inlineBoundsProvider: () -> Rect?,
): Modifier = graphicsLayer {
    val frame = when (resolveLargeScreenFullscreenLayerPhase(
        transitionEnabled = state.transitionEnabled,
        surfaceTransformSupported = state.surfaceTransformSupported,
        reducedMotion = state.reducedMotion,
        previousFullscreen = state.previousFullscreen,
        direction = state.direction,
        targetFullscreen = true,
    )) {
        LargeScreenFullscreenLayerPhase.Start ->
            resolveLargeScreenFullscreenEnterFrame(
                inlineBounds = inlineBoundsProvider(),
                windowSize = size,
                progress = 0f,
                reducedMotion = false,
            )
        LargeScreenFullscreenLayerPhase.Animated ->
            resolveLargeScreenFullscreenEnterFrame(
                inlineBounds = state.frozenInlineBounds,
                windowSize = size,
                progress = state.progress.value,
                reducedMotion = false,
            )
        LargeScreenFullscreenLayerPhase.Identity -> LargeScreenFullscreenLayerFrame.Identity
    }
    transformOrigin = TransformOrigin.Center
    translationX = frame.translationXPx
    translationY = frame.translationYPx
    scaleX = frame.scaleX
    scaleY = frame.scaleY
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
    clip = frame.clip
    if (frame.clip) {
        shape = RoundedCornerShape(frame.cornerRadiusDp.dp)
    }
}

internal fun Modifier.largeScreenFullscreenExitLayer(
    state: LargeScreenInWindowFullscreenMotionState,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
): Modifier = graphicsLayer {
    if (!state.surfaceTransformSupported ||
        state.direction != LargeScreenFullscreenMorphDirection.Exiting
    ) return@graphicsLayer
    val frame = resolveLargeScreenFullscreenExitFrame(
        inlineBounds = state.frozenInlineBounds,
        windowSize = state.frozenWindowSize,
        progress = state.progress.value,
        reducedMotion = state.reducedMotion,
    )
    transformOrigin = TransformOrigin.Center
    translationX = frame.translationXPx
    translationY = frame.translationYPx
    scaleX = frame.scale
    scaleY = frame.scale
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
    inlineBoundsProvider: () -> Rect?,
    windowSizeProvider: () -> Size,
): Modifier = graphicsLayer {
    val frame = when (resolveLargeScreenFullscreenLayerPhase(
        transitionEnabled = state.transitionEnabled,
        surfaceTransformSupported = state.surfaceTransformSupported,
        reducedMotion = state.reducedMotion,
        previousFullscreen = state.previousFullscreen,
        direction = state.direction,
        targetFullscreen = false,
    )) {
        LargeScreenFullscreenLayerPhase.Start ->
            resolveLargeScreenFullscreenExitFrame(
                inlineBounds = inlineBoundsProvider(),
                windowSize = windowSizeProvider(),
                progress = 0f,
                reducedMotion = false,
            )
        LargeScreenFullscreenLayerPhase.Animated ->
            resolveLargeScreenFullscreenExitFrame(
                inlineBounds = state.frozenInlineBounds,
                windowSize = state.frozenWindowSize,
                progress = state.progress.value,
                reducedMotion = false,
            )
        LargeScreenFullscreenLayerPhase.Identity -> LargeScreenFullscreenLayerFrame.Identity
    }
    transformOrigin = TransformOrigin.Center
    translationX = frame.translationXPx
    translationY = frame.translationYPx
    scaleX = frame.scaleX
    scaleY = frame.scaleY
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
