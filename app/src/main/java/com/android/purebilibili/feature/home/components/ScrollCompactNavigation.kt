package com.android.purebilibili.feature.home.components

<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.liquidglass.primitives.setGlassRoundRect
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.liquidglass.primitives.setGlassRoundRect
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.layout
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.Constraints
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
import dev.chrisbanes.haze.HazeState
import top.yukonga.miuix.kmp.blur.Backdrop
import kotlin.math.roundToInt

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
internal const val SCROLL_COMPACT_VISIBILITY_THRESHOLD = 0.0005f

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
internal const val SCROLL_COMPACT_VISIBILITY_THRESHOLD = 0.0005f

>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
internal const val SCROLL_COMPACT_VISIBILITY_THRESHOLD = 0.0005f

>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
internal const val SCROLL_COMPACT_VISIBILITY_THRESHOLD = 0.0005f

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
internal const val SCROLL_COMPACT_VISIBILITY_THRESHOLD = 0.0005f

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
internal const val SCROLL_COMPACT_VISIBILITY_THRESHOLD = 0.0005f

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
internal fun resolveScrollCompactExtent(expanded: Int, button: Int, progress: Float): Int =
    (expanded + (button - expanded) * progress.coerceIn(-0.03f, 1.03f))
        .roundToInt().coerceAtLeast(1)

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
/**
 * 液态玻璃路径下，收缩/展开末尾过冲阶段提供体积守恒的轻微挤压回弹；
 * 静止在 0f 或 1f 以及非玻璃原生路径严格返回 (1f, 1f)。
 */
internal fun resolveScrollCompactSquashScale(progress: Float, glassEnabled: Boolean): Pair<Float, Float> {
    if (!glassEnabled) return 1f to 1f
    return when {
        progress > 1f -> {
            val overshoot = (progress - 1f).coerceIn(0f, 0.06f)
            (1f - overshoot * 0.85f) to (1f + overshoot * 0.75f)
        }
        progress < 0f -> {
            val overshoot = (-progress).coerceIn(0f, 0.05f)
            (1f + overshoot * 0.55f) to (1f - overshoot * 0.40f)
        }
        else -> 1f to 1f
    }
}

/** 收缩态圆球内图标的落槽缩放：随进度由 0.80 弹入至 1.0，玻璃过冲时微弹再回正。 */
internal fun resolveScrollCompactIconScale(progress: Float, glassEnabled: Boolean): Float {
    val clamped = ((progress - 0.25f) / 0.75f).coerceIn(0f, 1f)
    val base = 0.80f + 0.20f * clamped
    if (!glassEnabled || progress <= 1f) return base
    val overshoot = (progress - 1f).coerceIn(0f, 0.06f)
    return base + overshoot * 0.70f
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
/** Expanded glass must preserve the indicator's press/drag overflow beyond the resting shell. */
internal fun shouldClipScrollCompactNavigation(progress: Float): Boolean = progress > 0f

/** Keeps the full navigation measured while only the surface and visible region contract. */
@Composable
internal fun ScrollCompactNavigation(
    compact: Boolean,
    currentItem: BottomNavItem,
    currentLabel: String,
    iconStyle: SharedFloatingBottomBarIconStyle,
    expandedWidthPx: Int,
    expandedHeightPx: Int,
    buttonSizePx: Int,
    backdrop: Backdrop?,
    containerColor: Color,
    glassEnabled: Boolean,
    blurEnabled: Boolean,
    hazeState: HazeState?,
    liquidGlassTuning: LiquidGlassTuning,
    uiSkinDecoration: BottomBarUiSkinDecoration? = null,
    onExpand: () -> Unit,
    content: @Composable () -> Unit,
) {
    val reduceMotion = LocalSystemReduceMotion.current ||
        !com.android.purebilibili.core.ui.LocalComponentMotionEnabled.current
    val targetSpring = if (glassEnabled) {
        if (compact) {
            com.android.purebilibili.core.ui.motion.GlassMorphSprings.DockCollapseX
        } else {
            com.android.purebilibili.core.ui.motion.GlassMorphSprings.DockExpandX
        }
    } else if (compact) {
        com.android.purebilibili.core.ui.motion.GlassMorphSprings.Return
    } else {
        com.android.purebilibili.core.ui.motion.GlassMorphSprings.Expand
    }
    val progress = animateFloatAsState(
        targetValue = if (compact) 1f else 0f,
        animationSpec = if (reduceMotion) snap() else com.android.purebilibili.core.ui.components.scrollFeedbackSpring(
            com.android.purebilibili.core.ui.components.LocalScrollFeedbackPreset.current,
            damping = targetSpring.dampingRatio,
            stiffness = targetSpring.stiffness,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        ),
=======
            visibilityThreshold = SCROLL_COMPACT_VISIBILITY_THRESHOLD,
        ),
        visibilityThreshold = SCROLL_COMPACT_VISIBILITY_THRESHOLD,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            visibilityThreshold = SCROLL_COMPACT_VISIBILITY_THRESHOLD,
        ),
        visibilityThreshold = SCROLL_COMPACT_VISIBILITY_THRESHOLD,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            visibilityThreshold = SCROLL_COMPACT_VISIBILITY_THRESHOLD,
        ),
        visibilityThreshold = SCROLL_COMPACT_VISIBILITY_THRESHOLD,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            visibilityThreshold = SCROLL_COMPACT_VISIBILITY_THRESHOLD,
        ),
        visibilityThreshold = SCROLL_COMPACT_VISIBILITY_THRESHOLD,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            visibilityThreshold = SCROLL_COMPACT_VISIBILITY_THRESHOLD,
        ),
        visibilityThreshold = SCROLL_COMPACT_VISIBILITY_THRESHOLD,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            visibilityThreshold = SCROLL_COMPACT_VISIBILITY_THRESHOLD,
        ),
        visibilityThreshold = SCROLL_COMPACT_VISIBILITY_THRESHOLD,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        label = "scrollCompactNavigation",
    )
    val accent = com.android.purebilibili.core.ui.AppInteractionColors.nativeNavigation(
        com.android.purebilibili.core.ui.AppNavigationColorRole.BAR,
    )?.selectedContent ?: AppContentColors.selectionAccent(glassEnabled)
<<<<<<< HEAD
<<<<<<< HEAD
    val morphClipShape = androidx.compose.runtime.remember(progress, expandedWidthPx, expandedHeightPx, buttonSizePx) {
=======
    val morphClipShape = androidx.compose.runtime.remember(progress, expandedWidthPx, expandedHeightPx, buttonSizePx, glassEnabled) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val morphClipShape = androidx.compose.runtime.remember(progress, expandedWidthPx, expandedHeightPx, buttonSizePx, glassEnabled) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        object : androidx.compose.ui.graphics.Shape {
            override fun createOutline(
                size: androidx.compose.ui.geometry.Size,
                layoutDirection: androidx.compose.ui.unit.LayoutDirection,
                density: androidx.compose.ui.unit.Density,
            ): androidx.compose.ui.graphics.Outline {
                val amount = progress.value.coerceIn(0f, 1f)
                val width = resolveScrollCompactExtent(expandedWidthPx, buttonSizePx, amount).toFloat()
                val height = resolveScrollCompactExtent(expandedHeightPx, buttonSizePx, amount).toFloat()
                val top = (expandedHeightPx - height) / 2f
<<<<<<< HEAD
<<<<<<< HEAD
=======
                if (glassEnabled) return androidx.compose.ui.graphics.Outline.Generic(androidx.compose.ui.graphics.Path().apply {
                    setGlassRoundRect(Rect(0f, top, width, top + height), height / 2f)
                })
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                if (glassEnabled) return androidx.compose.ui.graphics.Outline.Generic(androidx.compose.ui.graphics.Path().apply {
                    setGlassRoundRect(Rect(0f, top, width, top + height), height / 2f)
                })
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                return androidx.compose.ui.graphics.Outline.Rounded(
                    RoundRect(Rect(0f, top, width, top + height), CornerRadius(height / 2f))
                )
            }
        }
    }
    Box(Modifier.fillMaxSize()) {
        Box(
            Modifier.fillMaxSize()
                .layout { measurable, constraints ->
                    val placeable = measurable.measure(constraints)
                    layout(placeable.width, placeable.height) {
                        // No hidden targets or focusable tabs remain behind the compact circle.
                        if (progress.value < 0.999f) placeable.placeRelative(0, 0)
                    }
                }
                .graphicsLayer {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    val amount = progress.value.coerceIn(0f, 1f)
                    alpha = 1f - amount
                    val shouldClip = shouldClipScrollCompactNavigation(progress.value)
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
                    val raw = progress.value
                    val amount = raw.coerceIn(0f, 1f)
                    // 展开态内容在前 58% 收窄过程自然退场并轻微向左聚拢微缩，避免被裁切框生硬腰斩。
                    alpha = 1f - (amount / 0.58f).coerceIn(0f, 1f)
                    if (amount > 0f) {
                        translationX = -amount * (buttonSizePx * 0.16f)
                        val contentScale = 1f - amount * 0.05f
                        scaleX = contentScale
                        scaleY = contentScale
                        transformOrigin = androidx.compose.ui.graphics.TransformOrigin(0f, 0.5f)
                    } else if (raw < 0f && glassEnabled) {
                        val (sx, sy) = resolveScrollCompactSquashScale(raw, glassEnabled = true)
                        scaleX = sx
                        scaleY = sy
                        transformOrigin = androidx.compose.ui.graphics.TransformOrigin(0f, 0.5f)
                    }
                    val shouldClip = shouldClipScrollCompactNavigation(raw)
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
                    if (shouldClip) {
                        shape = morphClipShape
                    }
                    // Morphing needs a mask; the fully expanded dock must allow the original
                    // indicator and shell to bloom outside their resting bounds.
                    clip = shouldClip
                }
                .then(if (compact) Modifier.clearAndSetSemantics {} else Modifier)
                .pointerInput(compact) {
                    if (compact) awaitPointerEventScope {
                        while (true) awaitPointerEvent(PointerEventPass.Initial).changes.forEach { it.consume() }
                    }
                },
        ) { content() }
        Box(
            Modifier
                .layout { measurable, _ ->
                    val amount = progress.value
                    if (amount <= 0f) return@layout layout(expandedWidthPx, expandedHeightPx) {}
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    val width = resolveScrollCompactExtent(expandedWidthPx, buttonSizePx, amount)
                    val height = resolveScrollCompactExtent(expandedHeightPx, buttonSizePx, amount)
=======
                    val clamped = amount.coerceIn(0f, 1f)
                    val width = resolveScrollCompactExtent(expandedWidthPx, buttonSizePx, clamped)
                    val height = resolveScrollCompactExtent(expandedHeightPx, buttonSizePx, clamped)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    val clamped = amount.coerceIn(0f, 1f)
                    val width = resolveScrollCompactExtent(expandedWidthPx, buttonSizePx, clamped)
                    val height = resolveScrollCompactExtent(expandedHeightPx, buttonSizePx, clamped)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    val clamped = amount.coerceIn(0f, 1f)
                    val width = resolveScrollCompactExtent(expandedWidthPx, buttonSizePx, clamped)
                    val height = resolveScrollCompactExtent(expandedHeightPx, buttonSizePx, clamped)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    val clamped = amount.coerceIn(0f, 1f)
                    val width = resolveScrollCompactExtent(expandedWidthPx, buttonSizePx, clamped)
                    val height = resolveScrollCompactExtent(expandedHeightPx, buttonSizePx, clamped)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    val clamped = amount.coerceIn(0f, 1f)
                    val width = resolveScrollCompactExtent(expandedWidthPx, buttonSizePx, clamped)
                    val height = resolveScrollCompactExtent(expandedHeightPx, buttonSizePx, clamped)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    val clamped = amount.coerceIn(0f, 1f)
                    val width = resolveScrollCompactExtent(expandedWidthPx, buttonSizePx, clamped)
                    val height = resolveScrollCompactExtent(expandedHeightPx, buttonSizePx, clamped)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    val placeable = measurable.measure(Constraints.fixed(width, height))
                    layout(expandedWidthPx, expandedHeightPx) {
                        placeable.placeRelative(0, (expandedHeightPx - height) / 2)
                    }
                }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                .graphicsLayer { alpha = progress.value.coerceIn(0f, 1f) }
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
                .graphicsLayer {
                    val raw = progress.value
                    alpha = raw.coerceIn(0f, 1f)
                    val (sx, sy) = resolveScrollCompactSquashScale(raw, glassEnabled = glassEnabled)
                    scaleX = sx
                    scaleY = sy
                    transformOrigin = androidx.compose.ui.graphics.TransformOrigin(0f, 0.5f)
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
                .biliPaiFloatingDockShell(
                    backdrop = backdrop,
                    containerColor = containerColor,
                    pressProgress = 0f,
                    shape = CircleShape,
                    enabled = glassEnabled,
                    blurEnabled = blurEnabled,
                    hazeState = hazeState,
                    liquidGlassTuning = liquidGlassTuning,
                )
                .then(if (compact) Modifier.clickable(role = Role.Button, onClick = onExpand)
                    else Modifier.clearAndSetSemantics {}),
            contentAlignment = Alignment.Center,
        ) {
            val compactSkinIconPath = uiSkinDecoration?.iconPathFor(currentItem, selected = true)
            val expandBarDesc = stringResource(R.string.home_expand_bottom_bar_desc, currentLabel)
            if (compactSkinIconPath != null) {
                BottomBarSkinIcon(
                    iconPath = compactSkinIconPath,
                    contentDescription = expandBarDesc,
                    selected = true,
                    size = resolveBottomBarCompactSkinHomeIconSize(),
                    modifier = Modifier.graphicsLayer {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        alpha = ((progress.value - 0.2f) / 0.8f).coerceIn(0f, 1f)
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
                        val raw = progress.value
                        alpha = ((raw - 0.30f) / 0.62f).coerceIn(0f, 1f)
                        val iconScale = resolveScrollCompactIconScale(raw, glassEnabled = glassEnabled)
                        scaleX = iconScale
                        scaleY = iconScale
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
                    },
                )
            } else {
                AppIcon(
                    imageVector = if (iconStyle == SharedFloatingBottomBarIconStyle.MIUIX) {
                        resolveHomeNavigationBarIcon(currentItem, true)
                    } else resolveMaterialBottomBarIcon(currentItem, true),
                    contentDescription = expandBarDesc,
                    tint = accent,
                    modifier = Modifier.graphicsLayer {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        alpha = ((progress.value - 0.2f) / 0.8f).coerceIn(0f, 1f)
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
                        val raw = progress.value
                        alpha = ((raw - 0.30f) / 0.62f).coerceIn(0f, 1f)
                        val iconScale = resolveScrollCompactIconScale(raw, glassEnabled = glassEnabled)
                        scaleX = iconScale
                        scaleY = iconScale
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
                    },
                )
            }
        }
    }
}
