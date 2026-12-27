package com.android.purebilibili.core.ui.components

<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.ui.geometry.Rect
import com.android.purebilibili.core.ui.liquidglass.primitives.setGlassRoundRect
import com.android.purebilibili.core.ui.liquidglass.primitives.GlassCapsuleShape
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.geometry.Rect
import com.android.purebilibili.core.ui.liquidglass.primitives.setGlassRoundRect
import com.android.purebilibili.core.ui.liquidglass.primitives.GlassCapsuleShape
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.addOutline
=======
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Path
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Path
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Path
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Path
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Path
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Path
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.isSpecified
import com.android.purebilibili.core.theme.AppUiStyle
import com.android.purebilibili.core.theme.LocalAppUiStyle
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.ContainerLevel
import com.android.purebilibili.core.ui.LocalAppThemeConfig
import com.android.purebilibili.feature.home.components.resolveFloatingDockCaptureInsets
import com.android.purebilibili.feature.home.components.resolveFloatingDockScrollEndBloomOverflowPx
import com.android.purebilibili.feature.home.components.FloatingBottomBarGeometryMode

/** 长玻璃 dock 左右收住滚动内容，上下保留指示器放大、拉伸的采样余量；首尾边界按需放行按压膨胀。 */
internal fun Modifier.clipLiquidDockScrollContent(
    leadingInsetPx: () -> Float,
    trailingInsetPx: () -> Float,
    translationYPx: () -> Float,
    verticalOverflowPx: Float,
    leadingBloomOverflowPx: () -> Float = { 0f },
    trailingBloomOverflowPx: () -> Float = { 0f },
): Modifier = drawWithCache {
    val path = Path()
    onDrawWithContent {
        val baseLeading = leadingInsetPx().coerceIn(0f, size.width)
        val baseTrailing = trailingInsetPx().coerceIn(0f, size.width - baseLeading)
        val leading = baseLeading - leadingBloomOverflowPx().coerceAtLeast(0f)
        val trailing = baseTrailing - trailingBloomOverflowPx().coerceAtLeast(0f)
        val top = translationYPx()
        val overflow = verticalOverflowPx.coerceAtLeast(0f)
        val width = size.width - leading - trailing
        if (width > 0f && size.height > 0f) {
            val left = if (layoutDirection == LayoutDirection.Ltr) leading else trailing
            val rightInset = if (layoutDirection == LayoutDirection.Ltr) trailing else leading
            val radius = minOf(width, size.height) / 2f
<<<<<<< HEAD
<<<<<<< HEAD
            path.rewind()
            path.addRoundRect(RoundRect(
                left = left,
                top = top - overflow,
                right = size.width - rightInset,
                bottom = top + size.height + overflow,
                cornerRadius = CornerRadius(radius),
            ))
=======
            path.setGlassRoundRect(Rect(left, top - overflow, size.width - rightInset, top + size.height + overflow), radius)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            path.setGlassRoundRect(Rect(left, top - overflow, size.width - rightInset, top + size.height + overflow), radius)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            clipPath(path) { this@onDrawWithContent.drawContent() }
        }
    }
}

/** 复用滚动轨道首尾按压膨胀余量，避免重复编写边界判断。 */
@Composable
internal fun Modifier.liquidDockScrollViewport(
    scrollState: ScrollState,
    verticalOverflow: Dp = Dp.Unspecified,
    horizontalBloomOverflow: Dp = Dp.Unspecified,
    allowNativeOverflow: Boolean = false,
): Modifier {
    val density = LocalDensity.current
    val horizontalBloomPx = if (horizontalBloomOverflow.isSpecified) {
        with(density) { horizontalBloomOverflow.toPx() }
    } else {
        0f
    }
    return liquidDockViewport(
        verticalOverflow = verticalOverflow,
        allowNativeOverflow = allowNativeOverflow,
        leadingBloomOverflowPx = if (horizontalBloomPx > 0f) ({
            resolveFloatingDockScrollEndBloomOverflowPx(
                distanceFromContentEdgePx = scrollState.value.toFloat(),
                maxBloomOverflowPx = horizontalBloomPx,
            )
        }) else null,
        trailingBloomOverflowPx = if (horizontalBloomPx > 0f) ({
            resolveFloatingDockScrollEndBloomOverflowPx(
                distanceFromContentEdgePx = (scrollState.maxValue - scrollState.value).toFloat(),
                maxBloomOverflowPx = horizontalBloomPx,
            )
        }) else null,
    )
}

/**
 * Keep the visible dock viewport rounded for every chrome mode.
 *
 * A long liquid rail is wider than the viewport that hosts it. Its shared renderer draws a
 * fixed capsule behind the moving content. Expand its drawing clip vertically for indicator
 * bloom while retaining the original scroll layout and pointer viewport. Horizontally the
 * clip stays on the shell silhouette except at content boundaries when [leadingBloomOverflowPx]
 * or [trailingBloomOverflowPx] permits resting-edge press bloom.
 */
@Composable
internal fun Modifier.liquidDockViewport(
    verticalOverflow: Dp = Dp.Unspecified,
    // 仅由需要弹性拖拽的入口显式启用；其他原生视口保留既有圆角边界。
    allowNativeOverflow: Boolean = false,
    leadingBloomOverflowPx: (() -> Float)? = null,
    trailingBloomOverflowPx: (() -> Float)? = null,
): Modifier {
    val uiStyle = LocalAppUiStyle.current
    val liquidGlassEnabled = LocalAppThemeConfig.current.liquidGlassEnabled
    val shape = if (liquidGlassEnabled) {
<<<<<<< HEAD
<<<<<<< HEAD
        CircleShape
=======
        GlassCapsuleShape
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        GlassCapsuleShape
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    } else if (uiStyle == AppUiStyle.MIUIX) {
        AppShapes.container(ContainerLevel.Card)
    } else {
        CircleShape
    }
    if ((!liquidGlassEnabled && !allowNativeOverflow) || (verticalOverflow.isSpecified && verticalOverflow <= 0.dp)) {
        return this.clip(shape)
    }
    val miuixCardCornerDp = AppShapes.containerCornerDp(ContainerLevel.Card)
    // Expand only the drawing clip, not the scroll layout or its pointer viewport.
    return this.drawWithCache {
        val overflowPx = if (verticalOverflow.isSpecified) {
            verticalOverflow.toPx()
        } else {
            val shellHeight = size.height.toDp()
            resolveFloatingDockCaptureInsets(
                shellHeightDp = shellHeight.value,
                requestedIndicatorHeightDp = shellHeight.value,
                indicatorWidthDp = size.width.toDp().value,
                geometryMode = FloatingBottomBarGeometryMode.Segmented,
            ).verticalDp.dp.toPx()
        }
        if (leadingBloomOverflowPx == null && trailingBloomOverflowPx == null) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            val outline = shape.createOutline(
                Size(size.width, size.height + overflowPx * 2f),
                layoutDirection,
                this,
            )
            val path = Path().apply {
                addOutline(outline)
                translate(Offset(0f, -overflowPx))
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
            val radius = if (shape == CircleShape) {
=======
            val radius = if (liquidGlassEnabled || shape == CircleShape) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            val radius = if (liquidGlassEnabled || shape == CircleShape) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                minOf(size.width, size.height) / 2f
            } else {
                miuixCardCornerDp.toPx()
            }
            val path = Path().apply {
<<<<<<< HEAD
<<<<<<< HEAD
                addRoundRect(
                    RoundRect(
                        left = 0f,
                        top = -overflowPx,
                        right = size.width,
                        bottom = size.height + overflowPx,
                        cornerRadius = CornerRadius(radius),
                    )
                )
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
                val bounds = Rect(0f, -overflowPx, size.width, size.height + overflowPx)
                if (liquidGlassEnabled) setGlassRoundRect(bounds, radius)
                else addRoundRect(RoundRect(bounds, CornerRadius(radius)))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                val bounds = Rect(0f, -overflowPx, size.width, size.height + overflowPx)
                if (liquidGlassEnabled) setGlassRoundRect(bounds, radius)
                else addRoundRect(RoundRect(bounds, CornerRadius(radius)))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            }
            onDrawWithContent {
                clipPath(path) { this@onDrawWithContent.drawContent() }
            }
        } else {
            val path = Path()
            onDrawWithContent {
                val leading = leadingBloomOverflowPx?.invoke()?.coerceAtLeast(0f) ?: 0f
                val trailing = trailingBloomOverflowPx?.invoke()?.coerceAtLeast(0f) ?: 0f
                val leftOverflow = if (layoutDirection == LayoutDirection.Ltr) leading else trailing
                val rightOverflow = if (layoutDirection == LayoutDirection.Ltr) trailing else leading
                val totalWidth = size.width + leftOverflow + rightOverflow
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                val totalHeight = size.height + overflowPx * 2f
                val radius = if (shape == CircleShape) {
                    minOf(totalWidth, totalHeight) / 2f
=======
                val radius = if (shape == CircleShape) {
                    // 按壳体自身高度而非膨胀后总高计算圆角，避免大圆弧向内斜切靠边指示器的高光边缘。
                    minOf(totalWidth, size.height) / 2f
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                val radius = if (shape == CircleShape) {
                    // 按壳体自身高度而非膨胀后总高计算圆角，避免大圆弧向内斜切靠边指示器的高光边缘。
                    minOf(totalWidth, size.height) / 2f
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                val radius = if (shape == CircleShape) {
                    // 按壳体自身高度而非膨胀后总高计算圆角，避免大圆弧向内斜切靠边指示器的高光边缘。
                    minOf(totalWidth, size.height) / 2f
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                val radius = if (shape == CircleShape) {
                    // 按壳体自身高度而非膨胀后总高计算圆角，避免大圆弧向内斜切靠边指示器的高光边缘。
                    minOf(totalWidth, size.height) / 2f
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
                } else {
                    miuixCardCornerDp.toPx()
                }
                path.rewind()
                path.addRoundRect(
                    RoundRect(
                        left = -leftOverflow,
                        top = -overflowPx,
                        right = size.width + rightOverflow,
                        bottom = size.height + overflowPx,
                        cornerRadius = CornerRadius(radius),
                    )
                )
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                val radius = if (liquidGlassEnabled || shape == CircleShape) {
                    // 按壳体自身高度而非膨胀后总高计算圆角，避免大圆弧向内斜切靠边指示器的高光边缘。
                    minOf(totalWidth, size.height) / 2f
                } else {
                    miuixCardCornerDp.toPx()
                }
                val bounds = Rect(-leftOverflow, -overflowPx, size.width + rightOverflow, size.height + overflowPx)
                if (liquidGlassEnabled) {
                    path.setGlassRoundRect(bounds, radius)
                } else {
                    path.rewind()
                    path.addRoundRect(RoundRect(bounds, CornerRadius(radius)))
                }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                clipPath(path) { this@onDrawWithContent.drawContent() }
            }
        }
    }
}
