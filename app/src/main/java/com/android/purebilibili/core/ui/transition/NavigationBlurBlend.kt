package com.android.purebilibili.core.ui.transition

import android.os.Build
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import com.android.purebilibili.core.ui.adaptive.MotionTier

import kotlin.math.round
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
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.structuralEqualityPolicy
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.graphicsLayer
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.unit.IntSize
import com.android.purebilibili.core.ui.adaptive.MotionTier
import kotlin.math.round
import kotlin.math.roundToInt
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import com.android.purebilibili.core.ui.adaptive.MotionTier
import java.util.Collections
import java.util.WeakHashMap
import kotlin.math.round
import kotlin.math.roundToInt

internal class NavigationBlurBlendReleaseHandle(
    private val releaseAction: () -> Unit,
) {
    fun release() = releaseAction()
}

/** 主线程登记活跃的转场背景模糊层，供退后台与内存裁剪主动归还全屏离屏层。 */
internal object NavigationBlurBlendRegistry {
    private val handles = Collections.newSetFromMap(
        WeakHashMap<NavigationBlurBlendReleaseHandle, Boolean>(),
    )

    fun register(handle: NavigationBlurBlendReleaseHandle) {
        handles.add(handle)
    }

    fun unregister(handle: NavigationBlurBlendReleaseHandle) {
        handles.remove(handle)
    }

    fun releaseAll() {
        handles.toList().forEach { it.release() }
    }
}
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

private const val QUANTIZED_NAVIGATION_BLUR_MAX_DP_DARK = 18f
private const val QUANTIZED_NAVIGATION_BLUR_MAX_DP_LIGHT = 16f
private const val QUANTIZED_NAVIGATION_BLUR_QUANTUM_DP = 2f
private const val QUANTIZED_NAVIGATION_BLUR_MAX_PX = 72f

internal data class NavigationBlurBlendFrame(
    val radiusPx: Float,
    val alpha: Float,
    val contentScale: Float = 1f,
    val scrimAlpha: Float = 0f,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
    val pivotFraction: Offset = Offset(0.5f, 0.5f),
    val fineRadiusSteps: Boolean = false,
)

private fun navigationBlurSmoothstep(value: Float): Float {
    val u = value.coerceIn(0f, 1f)
    return u * u * (3f - 2f * u)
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
/**
 * 按屏幕密度换算最大半径，并在超过最小量化步长后以 alpha=1f 绘制真半径模糊，
 * 避免半透明模糊层透出下层清晰文字；仅在贴近 0 的尾段通过权重平滑收尾。
 */
internal fun resolveQuantizedNavigationBlurBlendFrame(
    progress: Float,
    density: Float,
    motionTier: MotionTier = MotionTier.Normal,
    isLightBackground: Boolean = false,
    sdkInt: Int = Build.VERSION.SDK_INT,
    contentScale: Float = 1f,
    scrimAlpha: Float = 0f,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    pivotFraction: Offset = Offset(0.5f, 0.5f),
    radiusScale: Float = 1f,
    fineRadiusSteps: Boolean = false,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    pivotFraction: Offset = Offset(0.5f, 0.5f),
    radiusScale: Float = 1f,
    fineRadiusSteps: Boolean = false,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    pivotFraction: Offset = Offset(0.5f, 0.5f),
    radiusScale: Float = 1f,
    fineRadiusSteps: Boolean = false,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    pivotFraction: Offset = Offset(0.5f, 0.5f),
    radiusScale: Float = 1f,
    fineRadiusSteps: Boolean = false,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    pivotFraction: Offset = Offset(0.5f, 0.5f),
    radiusScale: Float = 1f,
    fineRadiusSteps: Boolean = false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    pivotFraction: Offset = Offset(0.5f, 0.5f),
    radiusScale: Float = 1f,
    fineRadiusSteps: Boolean = false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
): NavigationBlurBlendFrame {
    val clampedProgress = if (progress.isFinite()) progress.coerceIn(0f, 1f) else 0f
    val safeDensity = if (density.isFinite()) density.coerceAtLeast(1f) else 1f
    val maxBlurRadiusDp = if (isLightBackground) {
        QUANTIZED_NAVIGATION_BLUR_MAX_DP_LIGHT
    } else {
        QUANTIZED_NAVIGATION_BLUR_MAX_DP_DARK
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val maxBlurRadiusPx = (maxBlurRadiusDp * safeDensity).coerceAtMost(QUANTIZED_NAVIGATION_BLUR_MAX_PX)
    val blurQuantumPx = (QUANTIZED_NAVIGATION_BLUR_QUANTUM_DP * safeDensity).coerceAtLeast(4f)
    val rawRadiusPx = maxBlurRadiusPx * clampedProgress
    val (radiusPx, blurAlpha) = when {
        rawRadiusPx <= 0.01f -> 0f to 0f
        rawRadiusPx < blurQuantumPx ->
            blurQuantumPx to (rawRadiusPx / blurQuantumPx).coerceIn(0f, 1f)
        else -> {
            val quantized = (round(rawRadiusPx / blurQuantumPx) * blurQuantumPx)
                .coerceIn(blurQuantumPx, maxBlurRadiusPx)
            quantized to 1f
        }
    }
    return resolveNavigationBlurBlendFrame(
        progress = blurAlpha,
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
    val maxBlurRadiusPx = (maxBlurRadiusDp * safeDensity * radiusScale)
        .coerceIn(4f, QUANTIZED_NAVIGATION_BLUR_MAX_PX)
    val blurQuantumPx = (QUANTIZED_NAVIGATION_BLUR_QUANTUM_DP * safeDensity).coerceIn(4f, maxBlurRadiusPx)
    val rawRadiusPx = maxBlurRadiusPx * clampedProgress
    // 将最大半径均分为整数档，避免自定义强度在满糊端点跳到另一档。
    val step = when {
        // 小于一个物理像素时才淡出模糊层。
        fineRadiusSteps -> 1f
        radiusScale == 1f -> blurQuantumPx
        else -> maxBlurRadiusPx / (maxBlurRadiusPx / blurQuantumPx).roundToInt().coerceAtLeast(1)
    }
    val radiusPx = if (rawRadiusPx <= 0.01f) 0f else if (fineRadiusSteps) {
        (round(rawRadiusPx * 2f) / 2f).coerceIn(step, maxBlurRadiusPx)
    } else {
        (round(rawRadiusPx / step) * step).coerceIn(step, maxBlurRadiusPx)
    }
    val blurAlpha = if (radiusPx == 0f) 0f else {
        val ratio = (rawRadiusPx / step).coerceIn(0f, 1f)
        if (ratio < 1f) navigationBlurSmoothstep(ratio) else 1f
    }
    return resolveNavigationBlurBlendFrame(
        progress = blurAlpha,
        fineRadiusSteps = fineRadiusSteps,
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
        motionTier = motionTier,
        isLightBackground = isLightBackground,
        sdkInt = sdkInt,
        maxBlurRadiusPx = radiusPx,
        contentScale = contentScale,
        scrimAlpha = scrimAlpha,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        pivotFraction = pivotFraction,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        pivotFraction = pivotFraction,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        pivotFraction = pivotFraction,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        pivotFraction = pivotFraction,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        pivotFraction = pivotFraction,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        pivotFraction = pivotFraction,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )
}

/** 半径在当次主题内保持固定；连续进度只改变模糊层的混合权重。 */
internal fun resolveNavigationBlurBlendFrame(
    progress: Float,
    motionTier: MotionTier = MotionTier.Normal,
    isLightBackground: Boolean = false,
    sdkInt: Int = Build.VERSION.SDK_INT,
    maxBlurRadiusPx: Float = resolvePredictiveBackMaxBlurRadiusPx(isLightBackground),
    contentScale: Float = 1f,
    scrimAlpha: Float = 0f,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
): NavigationBlurBlendFrame {
    val alpha = if (sdkInt >= Build.VERSION_CODES.S && motionTier != MotionTier.Reduced) {
        progress.coerceIn(0f, 1f)
    } else 0f
    return NavigationBlurBlendFrame(
        radiusPx = if (alpha > 0f) maxBlurRadiusPx.coerceAtLeast(0f) else 0f,
        alpha = alpha,
        contentScale = if (motionTier == MotionTier.Reduced) 1f else contentScale.coerceAtLeast(1f),
        scrimAlpha = scrimAlpha.coerceIn(0f, 1f),
    )
}

/** 实时页面只录制内层图层引用；不读回像素，不冻结内容，也不逐帧创建模糊效果。 */
internal fun Modifier.navigationBlurBlend(
    frameProvider: () -> NavigationBlurBlendFrame,
): Modifier {
    return drawWithCache {
        val source = obtainGraphicsLayer()
        val blurred = obtainGraphicsLayer()
        val effects = BlurRenderEffectCache()
        var effectRecorded = false
        onDrawWithContent {
            val frame = frameProvider()
            val useBlur = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
                frame.alpha > 0f && frame.radiusPx > 0.01f
            if (!useBlur) {
                if (effectRecorded) {
                    if (!blurred.isReleased) {
                        blurred.renderEffect = null
                        blurred.record(
                            density = this,
                            layoutDirection = layoutDirection,
                            size = androidx.compose.ui.unit.IntSize(1, 1),
                        ) {}
                    }
                    if (!source.isReleased) {
                        source.record(
                            density = this,
                            layoutDirection = layoutDirection,
                            size = androidx.compose.ui.unit.IntSize(1, 1),
                        ) {}
                    }
                    effects.clear()
                    effectRecorded = false
                }
                if (frame.contentScale > 1.0001f) {
                    clipRect {
                        scale(frame.contentScale, pivot = center) {
                            this@onDrawWithContent.drawContent()
                        }
                    }
                } else {
                    drawContent()
                }
            } else {
                source.record { this@onDrawWithContent.drawContent() }
                if (!effectRecorded) {
                    blurred.record { drawLayer(source) }
                    effectRecorded = true
                }
                blurred.renderEffect = effects.resolve(frame.radiusPx)
                blurred.alpha = frame.alpha
                if (frame.contentScale > 1.0001f) {
                    clipRect {
                        scale(frame.contentScale, pivot = center) {
                            if (frame.alpha < 1f) drawLayer(source)
                            drawLayer(blurred)
                        }
                    }
                } else {
                    if (frame.alpha < 1f) drawLayer(source)
                    drawLayer(blurred)
                }
            }
            if (frame.scrimAlpha > 0.001f) {
                drawRect(Color.Black.copy(alpha = frame.scrimAlpha))
            }
        }
    // 内层缓存正文绘制指令；外层动画重录的是它的引用，内容自身失效仍正常更新。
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
    pivotFraction: Offset = Offset(0.5f, 0.5f),
    fineRadiusSteps: Boolean = false,
): NavigationBlurBlendFrame {
    val alpha = if (sdkInt >= Build.VERSION_CODES.S && motionTier != MotionTier.Reduced && progress.isFinite()) {
        progress.coerceIn(0f, 1f)
    } else 0f
    val safePivot = if (motionTier == MotionTier.Reduced || !pivotFraction.x.isFinite() || !pivotFraction.y.isFinite()) {
        Offset(0.5f, 0.5f)
    } else {
        Offset(pivotFraction.x.coerceIn(0f, 1f), pivotFraction.y.coerceIn(0f, 1f))
    }
    return NavigationBlurBlendFrame(
        radiusPx = if (alpha > 0f && maxBlurRadiusPx.isFinite()) maxBlurRadiusPx.coerceAtLeast(0f) else 0f,
        alpha = alpha,
        contentScale = if (motionTier == MotionTier.Reduced || !contentScale.isFinite()) 1f else contentScale.coerceAtLeast(1f),
        scrimAlpha = if (scrimAlpha.isFinite()) scrimAlpha.coerceIn(0f, 1f) else 0f,
        pivotFraction = safePivot,
        fineRadiusSteps = fineRadiusSteps,
    )
}

/** 按实际纹理宽高补偿取整，奇数尺寸的右边和下边也要与原图对齐。 */
internal class NavigationBlurRaster(val viewport: Size, val scale: Float) {
    val size = resolveVideoCardBlurRasterSize(viewport, scale)
    val scaleX = size.width / viewport.width
    val scaleY = size.height / viewport.height
}

/** 预览时小半径也优先在半分辨率合成，最后两像素恢复全分辨率。 */
internal fun navigationBlurRasterScale(radiusPx: Float, viewport: Size, preview: Boolean): Float =
    if (preview && radiusPx > 2f && radiusPx <= 6f) 0.5f
    else resolveVideoCardBlurRasterScale(radiusPx, viewport)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/**
 * 锁定降采样倍率时，在 <= 3px 尾段把模糊层平滑淡出到清晰底图上，
 * 避免 0.5x/0.375x <-> 1.0x 分辨率切换造成文字双线性跳变发抖。
 */
internal fun resolveNavigationBlurDisplayAlpha(
    frameAlpha: Float,
    radiusPx: Float,
    fineRadiusSteps: Boolean,
    rasterScale: Float,
): Float {
    val base = if (frameAlpha.isFinite()) frameAlpha.coerceIn(0f, 1f) else 0f
    if (!fineRadiusSteps || rasterScale >= 0.999f || radiusPx >= 3f) return base
    if (radiusPx <= 0f) return 0f
    return minOf(base, navigationBlurSmoothstep(radiusPx / 3f))
}

<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/** 正常过渡在不透明覆盖期复用冻结源帧；自由拖拽预览期（fineRadiusSteps）全程复用首帧快照避免边缘折返重录首页。 */
internal fun shouldRecordNavigationBlurSourceFrame(
    hasSourceSnapshot: Boolean,
    hasFullAlphaSnapshot: Boolean,
    frameAlpha: Float,
    viewportChanged: Boolean,
    freezeOpaqueSource: Boolean,
    freezeDuringPreview: Boolean = false,
): Boolean {
    if (!freezeOpaqueSource) return true
    if (!hasSourceSnapshot || viewportChanged) return true
    if (freezeDuringPreview) return false
    if (!frameAlpha.isFinite() || frameAlpha < 0.999f) return true
    return !hasFullAlphaSnapshot
}

/** 清晰底图与降采样模糊层共用实时页面。模糊层完全覆盖后跳过清晰底图，避免文字重影。 */
internal fun Modifier.navigationBlurBlend(
    isSettledCoveredProvider: () -> Boolean = { false },
    freezeOpaqueSource: Boolean = false,
    frameProvider: () -> NavigationBlurBlendFrame,
): Modifier {
    return drawWithCache {
        // 页面可能始终只用缩放和遮罩。首次真正模糊时才向当前绘制缓存申请图层。
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val source by lazy(LazyThreadSafetyMode.NONE) { obtainGraphicsLayer() }
        val blurred by lazy(LazyThreadSafetyMode.NONE) { obtainGraphicsLayer() }
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        var sourceLayer: GraphicsLayer? = null
        var blurredLayer: GraphicsLayer? = null
        fun ensureSource(): GraphicsLayer =
            sourceLayer?.takeUnless { it.isReleased } ?: obtainGraphicsLayer().also { sourceLayer = it }
        fun ensureBlurred(): GraphicsLayer =
            blurredLayer?.takeUnless { it.isReleased } ?: obtainGraphicsLayer().also { blurredLayer = it }
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val effects by lazy(LazyThreadSafetyMode.NONE) { VideoCardTransitionBlurEffectCache() }
        // 手势坐标每次都在变。同一半径、遮罩与缩放下不重复触发背景录制。
        val visualFrame = derivedStateOf(structuralEqualityPolicy(), frameProvider)
        val hidden = derivedStateOf(structuralEqualityPolicy(), isSettledCoveredProvider)
        var hasEffects = false
        var raster: NavigationBlurRaster? = null
        var lastRadius = 0f
        var hasSourceSnapshot = false
        var hasFullAlphaSnapshot = false
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        onDrawWithContent {
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        fun releaseLayers(
            density: Density = Density(1f),
            layoutDirection: LayoutDirection = LayoutDirection.Ltr,
            clearEffects: Boolean = true,
        ) {
            blurredLayer?.let { layer ->
                if (!layer.isReleased) {
                    layer.renderEffect = null
                    if (layer.size.width > 1 || layer.size.height > 1) {
                        layer.record(density, layoutDirection, IntSize(1, 1)) {}
                    }
                }
            }
            sourceLayer?.let { layer ->
                if (!layer.isReleased && (layer.size.width > 1 || layer.size.height > 1)) {
                    layer.record(density, layoutDirection, IntSize(1, 1)) {}
                }
            }
            raster = null
            lastRadius = 0f
            hasSourceSnapshot = false
            hasFullAlphaSnapshot = false
            if (clearEffects && hasEffects) {
                effects.clear()
                hasEffects = false
            }
        }
        val releaseHandle = NavigationBlurBlendReleaseHandle { releaseLayers() }
        NavigationBlurBlendRegistry.register(releaseHandle)
        onDrawWithContent {
            // 保持 releaseHandle 与当前绘制缓存同寿，避免未失效前被 WeakHashMap 回收。
            @Suppress("UNUSED_VARIABLE")
            val retainedHandle = releaseHandle
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            val frame = visualFrame.value
            val settledCovered = hidden.value
            val useBlur = !settledCovered &&
                Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
                frame.alpha > 0f && frame.radiusPx.isFinite() && frame.radiusPx > 0.01f &&
                size.width > 0f && size.height > 0f
            if (!useBlur) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                if (raster != null) {
                    if (!blurred.isReleased) {
                        blurred.renderEffect = null
                        blurred.record(this, layoutDirection, IntSize(1, 1)) {}
                    }
                    if (!source.isReleased) source.record(this, layoutDirection, IntSize(1, 1)) {}
                    raster = null
                    lastRadius = 0f
                }
                hasSourceSnapshot = false
                hasFullAlphaSnapshot = false
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                if (raster != null || hasSourceSnapshot) {
                    releaseLayers(
                        density = this,
                        layoutDirection = layoutDirection,
                        clearEffects = false,
                    )
                }
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                // 清晰区不保留页面图层。仅在手势存续时保留有界的效果缓存，供折返复用。
                if (hasEffects && (!frame.fineRadiusSteps || settledCovered)) {
                    effects.clear()
                    hasEffects = false
                }
            } else {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                val source = ensureSource()
                val blurred = ensureBlurred()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                val source = ensureSource()
                val blurred = ensureBlurred()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                val source = ensureSource()
                val blurred = ensureBlurred()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                val viewportChanged = raster == null || raster?.viewport != size
                if (shouldRecordNavigationBlurSourceFrame(
                        hasSourceSnapshot = hasSourceSnapshot,
                        hasFullAlphaSnapshot = hasFullAlphaSnapshot,
                        frameAlpha = frame.alpha,
                        viewportChanged = viewportChanged,
                        freezeOpaqueSource = freezeOpaqueSource,
                        freezeDuringPreview = frame.fineRadiusSteps,
                    )
                ) {
                    source.record { this@onDrawWithContent.drawContent() }
                    hasSourceSnapshot = true
                    hasFullAlphaSnapshot = frame.alpha.isFinite() && frame.alpha >= 0.999f
                }
                val radiusPx = if (frame.fineRadiusSteps) frame.radiusPx else frame.radiusPx.roundToInt().coerceAtLeast(1).toFloat()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                val rasterScale = navigationBlurRasterScale(radiusPx, size, frame.fineRadiusSteps)
                if (raster == null || raster?.scale != rasterScale || raster?.viewport != size) {
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                val existingRaster = raster
                val rasterScale = if (frame.fineRadiusSteps && existingRaster != null && existingRaster.viewport == size) {
                    // 手势预览期间锁定首次采样的降采样倍率，避免跨 2/6/12/18px 阈值重录与双线性跳变引发发抖。
                    existingRaster.scale
                } else {
                    navigationBlurRasterScale(radiusPx, size, frame.fineRadiusSteps)
                }
                if (existingRaster == null || existingRaster.scale != rasterScale || existingRaster.viewport != size) {
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    val target = NavigationBlurRaster(size, rasterScale)
                    blurred.record(this, layoutDirection, target.size) {
                        scale(target.scaleX, target.scaleY, pivot = Offset.Zero) { drawLayer(source) }
                    }
                    blurred.pivotOffset = Offset.Zero
                    blurred.scaleX = 1f / target.scaleX
                    blurred.scaleY = 1f / target.scaleY
                    raster = target
                }
                val effectRadius = radiusPx * rasterScale
                if (lastRadius != effectRadius) {
                    blurred.renderEffect = effects.resolve(effectRadius)
                    hasEffects = true
                    lastRadius = effectRadius
                }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                blurred.alpha = frame.alpha
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                val effectiveAlpha = resolveNavigationBlurDisplayAlpha(
                    frameAlpha = frame.alpha,
                    radiusPx = radiusPx,
                    fineRadiusSteps = frame.fineRadiusSteps,
                    rasterScale = rasterScale,
                )
                blurred.alpha = effectiveAlpha
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            }
            val zoom = frame.contentScale > 1.0001f
            val canvas = drawContext.canvas
            if (zoom) {
                canvas.save()
                canvas.clipRect(0f, 0f, size.width, size.height)
                val zoomPivot = Offset(
                    size.width * frame.pivotFraction.x,
                    size.height * frame.pivotFraction.y,
                )
                drawContext.transform.scale(frame.contentScale, frame.contentScale, zoomPivot)
            }
            try {
                if (useBlur) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    if (frame.alpha < 1f) drawLayer(source)
                    drawLayer(blurred)
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    val source = sourceLayer
                    val blurred = blurredLayer
                    val drawSourceUnderBlur = blurred == null || blurred.isReleased || blurred.alpha < 1f
                    if (drawSourceUnderBlur && source != null && !source.isReleased) drawLayer(source)
                    if (blurred != null && !blurred.isReleased) drawLayer(blurred)
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                } else {
                    drawContent()
                }
            } finally {
                if (zoom) canvas.restore()
            }
            if (frame.scrimAlpha > 0.001f) drawRect(Color.Black.copy(alpha = frame.scrimAlpha))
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
    }.graphicsLayer()
}
