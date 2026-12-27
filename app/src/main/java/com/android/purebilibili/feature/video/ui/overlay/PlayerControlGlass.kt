package com.android.purebilibili.feature.video.ui.overlay

<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.foundation.background
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.foundation.border
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.foundation.border
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.foundation.border
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.foundation.border
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.ui.liquidglass.primitives.GlassCapsuleShape
import com.android.purebilibili.core.ui.liquidglass.primitives.withGlassCorners
import androidx.compose.foundation.background
import androidx.compose.foundation.border
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.foundation.shape.RoundedCornerShape
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.ui.platform.LocalDensity
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.ui.platform.LocalDensity
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.ui.platform.LocalDensity
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.ui.platform.LocalDensity
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.ui.platform.LocalDensity
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.platform.LocalDensity
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.LocalAppThemeConfig
import com.android.purebilibili.core.ui.LocalComponentMotionEnabled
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
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
import com.android.purebilibili.core.ui.blur.rememberContinuousBackdrop
import com.android.purebilibili.core.ui.liquidglass.policy.LocalGlassQualityTier
import com.android.purebilibili.feature.home.components.liquid.lens
import com.android.purebilibili.feature.home.components.rememberMaterialBackdropBlur
import com.android.purebilibili.feature.video.ui.section.playerBackdropRecordingAllowed
import top.yukonga.miuix.kmp.blur.BackdropEffectScope
import top.yukonga.miuix.kmp.blur.drawBackdrop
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
import com.android.purebilibili.core.ui.components.LocalElasticPressEnabled
import com.android.purebilibili.core.ui.components.LocalAppTopBarIconDecorationEnabled
import com.android.purebilibili.core.ui.components.LocalAppIconButtonGlassSurfaceProvided
import com.android.purebilibili.core.ui.components.appElasticPress
import com.android.purebilibili.core.ui.components.rememberAppElasticPressState
import com.android.purebilibili.feature.home.components.biliPaiFloatingDockShell
import com.android.purebilibili.feature.home.components.LocalLiquidGlassRenderConfig
import com.android.purebilibili.feature.home.components.resolveBiliPaiBottomBarContainerColor
import top.yukonga.miuix.kmp.blur.Backdrop

private val LocalPlayerGlassGroupSurface = compositionLocalOf { false }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
private val LocalPlayerControlBackdrop = compositionLocalOf<Backdrop?> { null }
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
internal val LocalPlayerControlGlassEnabled = compositionLocalOf { false }
internal val LocalPlayerLevelGestureActive = compositionLocalOf { false }

/** The page owns capture; the controls only consume sibling content layers. */
internal val LocalPlayerPageBackdrop = compositionLocalOf<Backdrop?> { null }

@Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal fun currentPlayerControlBackdrop(): Backdrop? = LocalPlayerControlBackdrop.current

@Composable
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
internal fun PlayerControlsBackdropHost(
    enabled: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    val glass = enabled && LocalAppThemeConfig.current.liquidGlassEnabled
    val backdrop = LocalPlayerPageBackdrop.current
    Box(modifier = modifier) {
        CompositionLocalProvider(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            LocalPlayerControlBackdrop provides backdrop.takeIf { glass },
=======
            // 按钮只提供菜单锚点与交互，滑块和弹窗共享播放器底图。
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            // 按钮只提供菜单锚点与交互，滑块和弹窗共享播放器底图。
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            // 按钮只提供菜单锚点与交互，滑块和弹窗共享播放器底图。
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            // 按钮只提供菜单锚点与交互，滑块和弹窗共享播放器底图。
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            // 按钮只提供菜单锚点与交互，滑块和弹窗共享播放器底图。
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            // 按钮只提供菜单锚点与交互，滑块和弹窗共享播放器底图。
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            com.android.purebilibili.core.ui.components.LocalAppGlassMenuBackdrop provides backdrop.takeIf { glass },
            LocalPlayerControlGlassEnabled provides glass,
        ) { content() }
    }
}

internal const val PLAYER_GLASS_VISIBILITY_DURATION_MS = 300

/** The progress track retains pointer ownership; this thumb is visual only. */
@Composable
internal fun PlayerControlGlassThumb(size: Dp, dragging: Boolean, modifier: Modifier) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val scale = androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (dragging) 1.18f else 1f,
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
    if (size <= 0.dp) return
    val motion = LocalComponentMotionEnabled.current && !LocalSystemReduceMotion.current
    val scale = androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (dragging && motion) 1.18f else 1f,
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
        animationSpec = androidx.compose.animation.core.spring(dampingRatio = 0.8f, stiffness = 400f),
        label = "playerGlassSeekThumb",
    )
    Box(
        modifier = modifier
            .size(size)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            .biliPaiFloatingDockShell(
                backdrop = LocalPlayerControlBackdrop.current,
                shape = CircleShape,
                containerColor = Color.White.copy(alpha = 0.35f),
                pressProgress = if (dragging) 1f else 0f,
                lensIntensity = 0.3f,
                liquidGlassTuning = LocalLiquidGlassRenderConfig.current.tuning,
                darkTheme = true,
                interactionLayerBlock = {
                    scaleX = scale.value
                    scaleY = scale.value
                },
            ),
    )
}

/** 玻璃单图标采用等宽高槽位；文字胶囊与原生控件保留各自尺寸。 */
internal val PlayerGlassIconButtonSize = 34.dp

/** A single transformed subtree keeps the shell, labels and icons together. */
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
                scaleX = scale.value
                scaleY = scale.value
            }
            .playerThumbMaterial(size),
    )
}

// 滑块只消费播放器已就绪的底图，不额外请求视频帧或创建独立录制源。
@Composable
private fun Modifier.playerThumbMaterial(diameter: Dp): Modifier {
    val backdrop = LocalPlayerPageBackdrop.current
<<<<<<< HEAD
<<<<<<< HEAD
    if (backdrop == null || !playerBackdropRecordingAllowed()) return background(Color.White, CircleShape)
=======
    if (backdrop == null || !playerBackdropRecordingAllowed()) return background(Color.White, GlassCapsuleShape)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    if (backdrop == null || !playerBackdropRecordingAllowed()) return background(Color.White, GlassCapsuleShape)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    val tuning = LocalLiquidGlassRenderConfig.current.tuning
    val tier = LocalGlassQualityTier.current.value
    val density = LocalDensity.current
    val materialBlur = rememberMaterialBackdropBlur(tuning)
    val effects = remember(diameter, density, tier, tuning, materialBlur) {
        // 限制移动采样区的外扩；小滑块无需使用整块浮层的模糊与折射半径。
        val radius = with(density) { minOf(tuning.backdropBlurRadius.dp, diameter * 0.25f, 3.dp).toPx() }
        val depth = if (tier.allowsRefraction) tuning.contentDistortionScale * 0.3f else 0f
        val height = with(density) { minOf((tuning.refractionHeight * depth).dp, diameter * 0.4f).toPx() }
        val amount = with(density) { minOf((tuning.refractionAmount * depth).dp, diameter * 0.2f).toPx() }
        val block: BackdropEffectScope.() -> Unit = {
            if (radius > 0.5f) materialBlur(radius)
            if (height > 0f && amount > 0f) lens(height, amount, qualityTier = tier)
        }
        block
    }
    return drawBackdrop(
        backdrop = rememberContinuousBackdrop(backdrop),
<<<<<<< HEAD
<<<<<<< HEAD
        shape = { CircleShape },
        effects = effects,
        onDrawSurface = { drawRect(Color.White.copy(alpha = 0.46f)) },
    ).border(0.8.dp, Color.White.copy(alpha = 0.82f), CircleShape)
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        shape = { GlassCapsuleShape },
        effects = effects,
        onDrawSurface = { drawRect(Color.White.copy(alpha = 0.46f)) },
    ).border(0.8.dp, Color.White.copy(alpha = 0.82f), GlassCapsuleShape)
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}

/** 玻璃单图标采用等宽高槽位；文字胶囊与原生控件保留各自尺寸。 */
internal val PlayerGlassIconButtonSize = 34.dp

/** 常驻按钮保留尺寸、点击与回弹。只有临时提示显式提供底图时才绘制玻璃。 */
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
@Composable
internal fun PlayerControlGlassDock(
    enabled: Boolean,
    modifier: Modifier = Modifier,
<<<<<<< HEAD
<<<<<<< HEAD
    shape: Shape = RoundedCornerShape(50),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // Opt in per control: keep readability in the translucent material, not its content.
    minimumReadabilityScrimAlpha: Float = 0f,
    content: @Composable BoxScope.() -> Unit,
) {
    val glass = enabled && LocalAppThemeConfig.current.liquidGlassEnabled && !LocalPlayerGlassGroupSurface.current
    val tuning = LocalLiquidGlassRenderConfig.current.tuning
    val feedbackEnabled = enabled && LocalComponentMotionEnabled.current && LocalElasticPressEnabled.current
    val elastic = rememberAppElasticPressState(feedbackStrength = if (shape == CircleShape) 1f else 0.6f)
    val ownsDrag = remember { mutableStateOf(false) }
    val providedBackdrop = LocalPlayerControlBackdrop.current
    val shellSource = if (glass && providedBackdrop != null) {
        com.android.purebilibili.core.ui.blur.rememberChromeBackdropSource()
    } else null
    val shellTuning = if (
        glass && providedBackdrop != null &&
        minimumReadabilityScrimAlpha > tuning.contentReadabilityScrimAlpha
    ) {
        remember(tuning, minimumReadabilityScrimAlpha) {
            tuning.copy(contentReadabilityScrimAlpha = maxOf(tuning.contentReadabilityScrimAlpha, minimumReadabilityScrimAlpha))
        }
    } else tuning
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    shape: Shape = CircleShape,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    shape: Shape = CircleShape,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    feedbackBackdrop: Backdrop? = null,
    minimumReadabilityScrimAlpha: Float = 0f,
    content: @Composable BoxScope.() -> Unit,
) {
    val glassLayout = enabled && LocalAppThemeConfig.current.liquidGlassEnabled && !LocalPlayerGlassGroupSurface.current
<<<<<<< HEAD
<<<<<<< HEAD
    val glass = glassLayout && feedbackBackdrop != null
    val feedbackEnabled = enabled && LocalComponentMotionEnabled.current && LocalElasticPressEnabled.current
    val elastic = rememberAppElasticPressState(feedbackStrength = if (shape == CircleShape) 1f else 0.6f)
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val contour = shape.withGlassCorners(glassLayout)
    val glass = glassLayout && feedbackBackdrop != null
    val feedbackEnabled = enabled && LocalComponentMotionEnabled.current && LocalElasticPressEnabled.current
    val elastic = rememberAppElasticPressState(feedbackStrength = if (shape == CircleShape || shape == GlassCapsuleShape) 1f else 0.6f)
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val ownsDrag = remember { mutableStateOf(false) }
    val shellSource = if (glass) {
        com.android.purebilibili.core.ui.blur.rememberChromeBackdropSource()
    } else null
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
    Box(
        modifier = modifier
            .appElasticPress(
                enabled = enabled,
                state = elastic,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                transformInBackdrop = glass && providedBackdrop != null,
=======
                transformInBackdrop = glass,
                immediatePress = glassLayout,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                transformInBackdrop = glass,
                immediatePress = glassLayout,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                transformInBackdrop = glass,
                immediatePress = glassLayout,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                transformInBackdrop = glass,
                immediatePress = glassLayout,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
                highlightShape = shape,
=======
                transformInBackdrop = glass,
                immediatePress = glassLayout,
                highlightShape = contour,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                transformInBackdrop = glass,
                immediatePress = glassLayout,
                highlightShape = contour,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                // Observe the dock's own scroll gesture as well as its background drag.
                allowConsumedDrag = { feedbackEnabled || ownsDrag.value },
            )
            .then(if (enabled) Modifier.pointerInput(Unit) {
                // Controls claim drags inside their hit region; video gestures stay outside.
                // Descendant horizontal scrolling still gets first refusal in Main.
                detectDragGestures(
                    onDragStart = { ownsDrag.value = true },
                    onDragEnd = { ownsDrag.value = false },
                    onDragCancel = { ownsDrag.value = false },
                    onDrag = { change, _ -> change.consume() },
                )
            } else Modifier),
        // 内容层接收与原控件相同的最小尺寸，固定圆形按钮中的对齐与触控范围保持一致。
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        propagateMinConstraints = glass && providedBackdrop != null,
    ) {
        if (glass) {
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
        propagateMinConstraints = glassLayout,
    ) {
        if (glass) {
            val tuning = LocalLiquidGlassRenderConfig.current.tuning
            val shellTuning = remember(tuning, minimumReadabilityScrimAlpha) {
                tuning.copy(contentReadabilityScrimAlpha = maxOf(tuning.contentReadabilityScrimAlpha, minimumReadabilityScrimAlpha))
            }
            val containerColor = resolveBiliPaiBottomBarContainerColor(
                darkTheme = true,
                liquidGlassTuning = shellTuning,
            )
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
            // 外壳单独录制，正文与子控件只消费录制结果，避免背景源包含自身。
            Box(
                Modifier.matchParentSize()
                    .then(shellSource?.modifier ?: Modifier)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    .then(if (providedBackdrop == null) {
                        Modifier.background(Color.Black.copy(alpha = maxOf(0.32f, minimumReadabilityScrimAlpha)), shape)
                    } else Modifier.biliPaiFloatingDockShell(
                        backdrop = providedBackdrop,
                        shape = shape,
                        containerColor = resolveBiliPaiBottomBarContainerColor(darkTheme = true, liquidGlassTuning = shellTuning),
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
                    .biliPaiFloatingDockShell(
                        backdrop = feedbackBackdrop,
                        shape = shape,
                        containerColor = containerColor,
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
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    .biliPaiFloatingDockShell(
                        backdrop = feedbackBackdrop,
                        shape = contour,
                        containerColor = containerColor,
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        pressProgress = 0f,
                        lensIntensity = 1f,
                        liquidGlassTuning = shellTuning,
                        darkTheme = true,
                        interactionLayerBlock = elastic.layerBlock,
                        interactionState = elastic,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    )),
=======
                    ),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    ),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    ),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    ),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    ),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    ),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            )
        }
        val dockContent: @Composable BoxScope.() -> Unit = {
            CompositionLocalProvider(
                LocalElasticPressEnabled provides (!feedbackEnabled && LocalElasticPressEnabled.current),
                LocalAppTopBarIconDecorationEnabled provides false,
                // 播放器控件保留媒体表面的白色前景，不跟随外部页面明暗取色。
                LocalAppIconButtonGlassSurfaceProvided provides true,
                androidx.compose.material3.LocalContentColor provides Color.White,
                top.yukonga.miuix.kmp.theme.LocalContentColor provides Color.White,
            ) {
                com.android.purebilibili.core.ui.blur.AppGlassContainerContent(
                    enabled = glass && shellSource != null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    backdrop = shellSource?.takeIf { it.isReady }?.backdrop ?: providedBackdrop,
=======
                    backdrop = shellSource?.takeIf { it.isReady }?.backdrop ?: feedbackBackdrop,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    backdrop = shellSource?.takeIf { it.isReady }?.backdrop ?: feedbackBackdrop,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    backdrop = shellSource?.takeIf { it.isReady }?.backdrop ?: feedbackBackdrop,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    backdrop = shellSource?.takeIf { it.isReady }?.backdrop ?: feedbackBackdrop,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    backdrop = shellSource?.takeIf { it.isReady }?.backdrop ?: feedbackBackdrop,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    backdrop = shellSource?.takeIf { it.isReady }?.backdrop ?: feedbackBackdrop,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    ownsDeformation = feedbackEnabled,
                ) { content() }
            }
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (glass && providedBackdrop != null) {
=======
        if (glass) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        if (glass) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        if (glass) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        if (glass) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        if (glass) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (glass) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            Box(Modifier.graphicsLayer(elastic.layerBlock), content = dockContent)
        } else dockContent()
    }
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/** Shared transport capsule; the seek host retains pointer ownership inside its own slot. */
@Composable
internal fun Modifier.playerControlGlassProgressDock(): Modifier {
    val backdrop = LocalPlayerControlBackdrop.current
    if (!LocalPlayerControlGlassEnabled.current || backdrop == null) return this
    return playerControlGlassSurface(backdrop, shape = RoundedCornerShape(24.dp))
}

/** Shared Miuix material for player chrome and gesture feedback; capture stays caller-owned. */
@Composable
internal fun Modifier.playerControlGlassSurface(
    backdrop: Backdrop?,
    shape: Shape = RoundedCornerShape(50),
    darkTheme: Boolean = true,
    containerColor: Color? = null,
): Modifier {
    if (!LocalAppThemeConfig.current.liquidGlassEnabled || backdrop == null) return this
    val tuning = LocalLiquidGlassRenderConfig.current.tuning
    return biliPaiFloatingDockShell(
        backdrop = backdrop,
        shape = shape,
        containerColor = containerColor ?: resolveBiliPaiBottomBarContainerColor(
            darkTheme = darkTheme,
            liquidGlassTuning = tuning,
        ),
        pressProgress = 0f,
        lensIntensity = 1f,
        liquidGlassTuning = tuning,
        darkTheme = darkTheme,
    )
}

/** A separate circular shell for inline transport controls. */
@Composable
internal fun Modifier.playerControlGlassCircularButton(): Modifier {
    if (!LocalPlayerControlGlassEnabled.current) return this
    return playerControlGlassSurface(LocalPlayerControlBackdrop.current, shape = CircleShape)
}

/** 竖屏相邻操作共用玻璃外壳；关闭分组时不增加布局或改变子控件参数。 */
=======
/** 竖屏相邻操作共用按压反馈，保留各自的弹窗锚点。 */
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
/** 竖屏相邻操作共用按压反馈，保留各自的弹窗锚点。 */
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
/** 竖屏相邻操作共用按压反馈，保留各自的弹窗锚点。 */
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
/** 竖屏相邻操作共用按压反馈，保留各自的弹窗锚点。 */
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
/** 竖屏相邻操作共用按压反馈，保留各自的弹窗锚点。 */
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
/** 竖屏相邻操作共用按压反馈，保留各自的弹窗锚点。 */
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
@Composable
internal fun PlayerControlGlassGroup(
    enabled: Boolean,
    content: @Composable () -> Unit,
) {
    if (enabled && LocalAppThemeConfig.current.liquidGlassEnabled) {
<<<<<<< HEAD
<<<<<<< HEAD
        PlayerControlGlassDock(enabled = true, shape = RoundedCornerShape(50)) {
=======
        PlayerControlGlassDock(enabled = true, shape = GlassCapsuleShape) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        PlayerControlGlassDock(enabled = true, shape = GlassCapsuleShape) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            CompositionLocalProvider(LocalPlayerGlassGroupSurface provides true) { content() }
        }
    } else content()
}
