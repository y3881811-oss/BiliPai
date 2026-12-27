package com.android.purebilibili.core.ui.skeleton

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Shader
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Shader
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Shader
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Shader
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Shader
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Shader
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Shader
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
=======
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.purebilibili.core.store.SkeletonSettingsStore

@Composable
fun rememberSkeletonBreathingEnabled(): Boolean {
    val context = LocalContext.current.applicationContext
    return remember(context) { SkeletonSettingsStore.breathingEnabled(context) }
        .collectAsStateWithLifecycle(initialValue = false).value
}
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
import androidx.compose.ui.graphics.LinearGradientShader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.toArgb
import com.android.purebilibili.core.ui.LocalAppThemeConfig

private val SKELETON_GRADIENT_STOPS = floatArrayOf(0.1f, 0.3f, 0.5f, 0.7f)
private val SKELETON_GRADIENT_STOP_LIST = listOf(0.1f, 0.3f, 0.5f, 0.7f)

@Composable
fun rememberSkeletonBreathingEnabled(): Boolean =
    LocalAppThemeConfig.current.skeletonBreathingEnabled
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

/** NaN 表示静态占位；只有开关开启且页面可见、允许动态效果时才创建动画。 */
@Composable
fun rememberSkeletonSweepState(
    animated: Boolean = true,
    initialPosition: Float = -0.5f,
    durationMillis: Int = 1000,
): State<Float> {
    val enabled = rememberSkeletonBreathingEnabled()
    val active = com.android.purebilibili.core.ui.rememberVisualWorkActive()
    val reduceMotion = com.android.purebilibili.core.ui.motion.rememberSystemReduceMotion()
<<<<<<< HEAD
<<<<<<< HEAD
    if (!animated || !enabled || !active || reduceMotion) {
=======
    val highPriorityMotion = com.android.purebilibili.core.ui.HighPriorityMotionLock.isActive.collectAsState()
    if (!animated || !enabled || !active || reduceMotion || highPriorityMotion.value) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val highPriorityMotion = com.android.purebilibili.core.ui.HighPriorityMotionLock.isActive.collectAsStateWithLifecycle()
    if (!animated || !enabled || !active || reduceMotion || highPriorityMotion.value) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        return rememberUpdatedState(Float.NaN)
    }
    return rememberInfiniteTransition(label = "skeletonSweep").animateFloat(
        initialValue = initialPosition,
        targetValue = 1.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "skeletonSweepPosition",
    )
}

/**
 * 保留颜色 provider 的调用契约，同时携带绘制阶段才读取的扫光位置。
 * invoke 仅提供静态底色；骨架绘制器通过 skeletonBrush 获取渐变，普通固定色不启动动画。
 * MD3、Miuix 与玻璃路径共用绘制效果，各自的布局、材质背景和圆角保持原样。
 */
private class SkeletonFill(
    val base: Color,
    val highlight: Color,
    val position: () -> Float,
) : () -> Color {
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
    val gradientColors: List<Color> = listOf(base, highlight, highlight, base)
    val gradientColorInts: IntArray = intArrayOf(
        base.toArgb(),
        highlight.toArgb(),
        highlight.toArgb(),
        base.toArgb(),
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
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    override fun invoke(): Color = base
}

internal fun skeletonFill(
    base: Color,
    highlight: Color,
    position: () -> Float,
): () -> Color = SkeletonFill(base, highlight, position)

internal fun (() -> Color).skeletonBrush(size: Size): Brush {
    val fill = this as? SkeletonFill ?: return SolidColor(invoke())
    val position = fill.position()
    if (!position.isFinite() || size.width <= 0f) return SolidColor(fill.base)
    val offset = size.width * position
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    return Brush.linearGradient(
        0.1f to fill.base,
        0.3f to fill.highlight,
        0.5f to fill.highlight,
        0.7f to fill.base,
        start = Offset(offset, size.height * 0.35f),
        end = Offset(offset + size.width, size.height * 0.95f),
    )
}

internal fun Modifier.skeletonBackground(color: () -> Color): Modifier =
    drawBehind { drawRect(brush = color.skeletonBrush(size)) }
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
    val from = Offset(offset, size.height * 0.35f)
    val to = Offset(offset + size.width, size.height * 0.95f)
    return object : ShaderBrush() {
        override fun createShader(size: Size): Shader = LinearGradientShader(
            from = from,
            to = to,
            colors = fill.gradientColors,
            colorStops = SKELETON_GRADIENT_STOP_LIST,
        )
    }
}

internal fun Modifier.skeletonBackground(color: () -> Color): Modifier =
    skeletonBackground(color, shape = null)

// 在同一个绘制节点缓存轮廓与渐变，避免为每个占位块单独创建裁切图层。
internal fun Modifier.skeletonBackground(color: () -> Color, shape: Shape?): Modifier =
    drawWithCache {
        val outline = shape?.createOutline(size, layoutDirection, this)
        val fill = color as? SkeletonFill
        if (fill == null) {
            onDrawBehind {
                if (outline == null) drawRect(color = color()) else drawOutline(outline, color = color())
            }
        } else if (size.width <= 0f || size.height <= 0f) {
            onDrawBehind { }
        } else {
            val shader = LinearGradient(
                0f,
                size.height * 0.35f,
                size.width,
                size.height * 0.95f,
                fill.gradientColorInts,
                SKELETON_GRADIENT_STOPS,
                Shader.TileMode.CLAMP,
            )
            val matrix = Matrix()
            val brush = object : ShaderBrush() {
                override fun createShader(size: Size): Shader = shader
            }
            onDrawBehind {
                val position = fill.position()
                if (!position.isFinite()) {
                    if (outline == null) drawRect(color = fill.base) else drawOutline(outline, color = fill.base)
                } else {
                    matrix.setTranslate(size.width * position, 0f)
                    shader.setLocalMatrix(matrix)
                    if (outline == null) drawRect(brush = brush) else drawOutline(outline, brush = brush)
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
