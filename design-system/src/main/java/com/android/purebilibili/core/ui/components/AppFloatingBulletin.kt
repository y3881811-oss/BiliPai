package com.android.purebilibili.core.ui.components

import androidx.compose.ui.res.stringResource
import com.android.purebilibili.designsystem.R
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.foundation.gestures.detectTapGestures
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.foundation.gestures.detectTapGestures
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.foundation.gestures.detectTapGestures
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.foundation.gestures.detectTapGestures
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.foundation.gestures.detectTapGestures
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.foundation.gestures.detectTapGestures
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import com.android.purebilibili.core.ui.AppSemanticIconFamily
import com.android.purebilibili.core.ui.currentAppSemanticIconFamily
import com.android.purebilibili.core.ui.rememberAppPhosphorIconOrNull
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.basic.Close as NativeClose
=======
import com.android.purebilibili.core.ui.toCachedImageVector
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.symbol.Close1 as NativeClose
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.toCachedImageVector
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.symbol.Close1 as NativeClose
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.toCachedImageVector
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.symbol.Close1 as NativeClose
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.toCachedImageVector
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.symbol.Close1 as NativeClose
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.currentStateAsState
import com.android.purebilibili.core.theme.AppUiStyle
import com.android.purebilibili.core.theme.LocalAppUiStyle
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.AppSurfaceTokens
import com.android.purebilibili.core.ui.ContainerLevel
import com.android.purebilibili.core.ui.LocalAppThemeConfig
import com.android.purebilibili.core.ui.LocalComponentMotionEnabled
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
import androidx.compose.ui.unit.IntOffset
import com.android.purebilibili.core.ui.isAppInDarkTheme
import com.android.purebilibili.core.ui.motion.AppMotionTokens
import com.android.purebilibili.core.ui.renderer.glass.AppGlassTokens
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import top.yukonga.miuix.kmp.blur.Backdrop
import top.yukonga.miuix.kmp.blur.blur
import top.yukonga.miuix.kmp.blur.colorControls
import top.yukonga.miuix.kmp.blur.drawBackdrop
import kotlin.math.abs

enum class AppBulletinTone {
    Neutral,
    Success,
    Warning,
}

@Immutable
data class AppBulletinSpec(
    val id: Long,
    val message: String,
    val subtitle: String? = null,
    val tone: AppBulletinTone = AppBulletinTone.Neutral,
    val leadingIcon: ImageVector? = null,
    val actionLabel: String? = null,
    val onAction: (() -> Unit)? = null,
    val onDismiss: (() -> Unit)? = null,
    val durationMs: Long = 3_000L,
    val showUndoProgress: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val compact: Boolean = false,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val compact: Boolean = false,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val compact: Boolean = false,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val compact: Boolean = false,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val compact: Boolean = false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val compact: Boolean = false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
)

/**
 * 单一活跃槽位的轻量悬浮反馈调度器：
 * 新反馈直接顶替当前胶囊并重置倒计时，避免长队列堆叠或与页面局部提示重叠。
 */
@Stable
class AppBulletinController {
    var current by mutableStateOf<AppBulletinSpec?>(null)
        private set

    private var nextId = 1L

    fun show(
        message: String,
        subtitle: String? = null,
        tone: AppBulletinTone = AppBulletinTone.Neutral,
        leadingIcon: ImageVector? = null,
        actionLabel: String? = null,
        onAction: (() -> Unit)? = null,
        onDismiss: (() -> Unit)? = null,
        durationMs: Long = 3_000L,
        showUndoProgress: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        compact: Boolean = false,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        compact: Boolean = false,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        compact: Boolean = false,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        compact: Boolean = false,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        compact: Boolean = false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        compact: Boolean = false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    ): Long {
        val previous = current
        val id = nextId++
        current = AppBulletinSpec(
            id = id,
            message = message,
            subtitle = subtitle,
            tone = tone,
            leadingIcon = leadingIcon,
            actionLabel = actionLabel,
            onAction = onAction,
            onDismiss = onDismiss,
            durationMs = durationMs,
            showUndoProgress = showUndoProgress,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            compact = compact,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            compact = compact,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            compact = compact,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            compact = compact,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            compact = compact,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            compact = compact,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
        previous?.onDismiss?.invoke()
        return id
    }

    fun dismiss(id: Long? = null, invokeOnDismiss: Boolean = true) {
        val active = current ?: return
        if (id != null && active.id != id) return
        current = null
        if (invokeOnDismiss) {
            active.onDismiss?.invoke()
        }
    }

    fun performAction(id: Long) {
        val active = current ?: return
        if (active.id != id) return
        current = null
        active.onAction?.invoke()
    }
}

val LocalAppBulletinController = staticCompositionLocalOf<AppBulletinController?> { null }

@Composable
fun rememberAppBulletinController(): AppBulletinController = remember { AppBulletinController() }

fun AppBulletinController?.showOrToast(
    context: android.content.Context,
    message: String,
    tone: AppBulletinTone = AppBulletinTone.Neutral,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
    durationMs: Long = 3_000L,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    compact: Boolean = false,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    compact: Boolean = false,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    compact: Boolean = false,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    compact: Boolean = false,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    compact: Boolean = false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    compact: Boolean = false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
) {
    if (this != null) {
        show(
            message = message,
            tone = tone,
            actionLabel = actionLabel,
            onAction = onAction,
            durationMs = durationMs,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            compact = compact,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            compact = compact,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            compact = compact,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            compact = compact,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            compact = compact,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            compact = compact,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
    } else {
        com.android.purebilibili.core.ui.AppStatusPillBus.showOrToast(context, message)
    }
}

@Composable
fun AppFloatingBulletinHost(
    controller: AppBulletinController,
    modifier: Modifier = Modifier,
    bottomInset: Dp = 0.dp,
    backdrop: Backdrop? = null,
    allowRealtimeBlur: Boolean = true,
    onAcquireBackdrop: ((Any) -> Unit)? = null,
    onReleaseBackdrop: ((Any) -> Unit)? = null,
) {
    val active = controller.current
    val glassEnabled = LocalAppThemeConfig.current.liquidGlassEnabled && backdrop != null && allowRealtimeBlur
    val backdropToken = remember { Any() }

    DisposableEffect(active != null && glassEnabled, onAcquireBackdrop, onReleaseBackdrop) {
        if (active != null && glassEnabled && onAcquireBackdrop != null) {
            onAcquireBackdrop(backdropToken)
        }
        onDispose {
            onReleaseBackdrop?.invoke(backdropToken)
        }
    }

    LaunchedEffect(active?.id) {
        val spec = active ?: return@LaunchedEffect
        if (spec.durationMs > 0L) {
            delay(spec.durationMs)
            controller.dismiss(spec.id)
        }
    }

    val reduceMotion = LocalSystemReduceMotion.current || !LocalComponentMotionEnabled.current
    val standardFloatSpec = AppMotionTokens.standardSpec<Float>()
    val standardOffsetSpec = AppMotionTokens.standardSpec<IntOffset>()

    Box(
        modifier = modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.ime)
            .padding(start = 16.dp, end = 16.dp, bottom = bottomInset + 12.dp),
        contentAlignment = Alignment.BottomCenter,
    ) {
        AnimatedContent(
            targetState = active,
            contentKey = { it?.id },
            transitionSpec = {
                if (reduceMotion) {
                    EnterTransition.None togetherWith ExitTransition.None using SizeTransform(clip = false)
                } else {
                    (slideInVertically(animationSpec = AppMotionTokens.resolveSpatialSpec()) { it / 2 } +
                        fadeIn(animationSpec = standardFloatSpec) +
                        scaleIn(initialScale = 0.94f, animationSpec = AppMotionTokens.resolveSpatialSpec())) togetherWith
                        (slideOutVertically(animationSpec = standardOffsetSpec) { it / 2 } +
                            fadeOut(animationSpec = standardFloatSpec) +
                            scaleOut(targetScale = 0.96f, animationSpec = standardFloatSpec)) using
                        SizeTransform(clip = false)
                }
            },
            label = "AppFloatingBulletinTransition",
        ) { spec ->
            if (spec != null) {
                AppFloatingBulletinCard(
                    spec = spec,
                    backdrop = backdrop,
                    glassEnabled = glassEnabled,
                    reduceMotion = reduceMotion,
                    onAction = { controller.performAction(spec.id) },
                    onDismiss = { controller.dismiss(spec.id) },
                )
            }
        }
    }
}

@Composable
private fun AppFloatingBulletinCard(
    spec: AppBulletinSpec,
    backdrop: Backdrop?,
    glassEnabled: Boolean,
    reduceMotion: Boolean,
    onAction: () -> Unit,
    onDismiss: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    val dismissThresholdX = with(density) { 80.dp.toPx() }
    val dismissThresholdY = with(density) { 36.dp.toPx() }
    val dragX = remember(spec.id) { Animatable(0f) }
    val dragY = remember(spec.id) { Animatable(0f) }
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
    val compactModifier = if (spec.compact) {
        Modifier
            .widthIn(min = 0.dp, max = 220.dp)
            .pointerInput(spec.id) {
                detectTapGestures { onDismiss() }
            }
    } else {
        Modifier
            .widthIn(min = 180.dp, max = 460.dp)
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

    val lifecycleState by LocalLifecycleOwner.current.lifecycle.currentStateAsState()
    val progressActive = spec.showUndoProgress &&
        spec.durationMs > 0L &&
        !reduceMotion &&
        lifecycleState.isAtLeast(Lifecycle.State.RESUMED)
    val undoProgress = remember(spec.id) { Animatable(1f) }
    LaunchedEffect(spec.id, progressActive) {
        if (!progressActive) return@LaunchedEffect
        val remainingMs = (spec.durationMs * undoProgress.value).toInt().coerceAtLeast(1)
        undoProgress.animateTo(
            targetValue = 0f,
            animationSpec = tween(durationMillis = remainingMs, easing = LinearEasing),
        )
    }

    val isDark = isAppInDarkTheme()
    val uiStyle = LocalAppUiStyle.current
    val shape = if (glassEnabled) {
        AppGlassTokens.containerShape(ContainerLevel.Card)
    } else {
        AppShapes.container(ContainerLevel.Card)
    }
    val accentTint = when (spec.tone) {
        AppBulletinTone.Neutral -> AppContentColors.accent()
        AppBulletinTone.Success -> MaterialTheme.colorScheme.primary
        AppBulletinTone.Warning -> AppContentColors.error()
    }
    val glassSurfaceColor = if (isDark) {
        Color(0xFF1F2229).copy(alpha = 0.72f)
    } else {
        Color(0xFFFDFDFF).copy(alpha = 0.76f)
    }
    val containerModifier = Modifier
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        .widthIn(min = 180.dp, max = 460.dp)
=======
        .then(compactModifier)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        .then(compactModifier)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        .then(compactModifier)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        .then(compactModifier)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        .then(compactModifier)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        .then(compactModifier)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        .graphicsLayer {
            val offsetX = dragX.value
            val offsetY = dragY.value
            translationX = offsetX
            translationY = offsetY
            val progressX = (abs(offsetX) / dismissThresholdX).coerceIn(0f, 1f)
            val progressY = (offsetY.coerceAtLeast(0f) / dismissThresholdY).coerceIn(0f, 1f)
            alpha = 1f - 0.65f * maxOf(progressX, progressY)
        }
        .pointerInput(spec.id, dismissThresholdX, dismissThresholdY) {
            detectDragGestures(
                onDrag = { change, dragAmount ->
                    change.consume()
                    scope.launch {
                        dragX.snapTo(dragX.value + dragAmount.x)
                        val nextY = dragY.value + dragAmount.y
                        dragY.snapTo(if (nextY < 0f) nextY * 0.25f else nextY)
                    }
                },
                onDragEnd = {
                    val dismissed = abs(dragX.value) >= dismissThresholdX || dragY.value >= dismissThresholdY
                    if (dismissed) {
                        onDismiss()
                    } else {
                        scope.launch {
                            launch { dragX.animateTo(0f, AppMotionTokens.resolveSpatialSpec()) }
                            launch { dragY.animateTo(0f, AppMotionTokens.resolveSpatialSpec()) }
                        }
                    }
                },
                onDragCancel = {
                    scope.launch {
                        launch { dragX.animateTo(0f, AppMotionTokens.resolveSpatialSpec()) }
                        launch { dragY.animateTo(0f, AppMotionTokens.resolveSpatialSpec()) }
                    }
                },
            )
        }

    val body: @Composable () -> Unit = {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 14.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (spec.showUndoProgress) {
                Box(modifier = Modifier.size(26.dp), contentAlignment = Alignment.Center) {
                    Canvas(modifier = Modifier.size(26.dp)) {
                        val stroke = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
                        drawArc(
                            color = accentTint.copy(alpha = 0.2f),
                            startAngle = -90f,
                            sweepAngle = 360f,
                            useCenter = false,
                            style = stroke,
                        )
                        drawArc(
                            color = accentTint,
                            startAngle = -90f,
                            sweepAngle = 360f * undoProgress.value,
                            useCenter = false,
                            style = stroke,
                        )
                    }
                    if (spec.leadingIcon != null) {
                        AppIcon(
                            imageVector = spec.leadingIcon,
                            contentDescription = null,
                            tint = accentTint,
                            modifier = Modifier.size(15.dp),
                        )
                    }
                }
            } else if (spec.leadingIcon != null) {
                AppIcon(
                    imageVector = spec.leadingIcon,
                    contentDescription = null,
                    tint = accentTint,
                    modifier = Modifier.size(18.dp),
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                AppText(
                    text = spec.message,
                    tapToCopyEnabled = false,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (uiStyle == AppUiStyle.MIUIX) FontWeight.Medium else null,
                    color = AppContentColors.primaryText(),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                if (!spec.subtitle.isNullOrBlank()) {
                    AppText(
                        text = spec.subtitle,
                        tapToCopyEnabled = false,
                        style = MaterialTheme.typography.bodySmall,
                        color = AppContentColors.secondaryText(),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            if (!spec.actionLabel.isNullOrBlank() && spec.onAction != null) {
                AppTextButton(onClick = onAction) {
                    AppText(
                        text = spec.actionLabel,
                        tapToCopyEnabled = false,
                        fontWeight = FontWeight.SemiBold,
                        color = accentTint,
                    )
                }
            }

            AppIconButton(
                onClick = onDismiss,
                modifier = Modifier.size(30.dp),
            ) {
                val phosphorClose = rememberAppPhosphorIconOrNull("Close")
                AppIcon(
                    imageVector = phosphorClose ?: if (currentAppSemanticIconFamily() == AppSemanticIconFamily.MIUIX) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        MiuixIcons.Basic.NativeClose
=======
                        MiuixIcons.Symbol.NativeClose.toCachedImageVector()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        MiuixIcons.Symbol.NativeClose.toCachedImageVector()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        MiuixIcons.Symbol.NativeClose.toCachedImageVector()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        MiuixIcons.Symbol.NativeClose.toCachedImageVector()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    } else {
                        Icons.Outlined.Close
                    },
                    contentDescription = stringResource(R.string.ds_dismiss_bulletin),
                    tint = AppContentColors.secondaryText(),
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    if (glassEnabled && backdrop != null) {
=======
    val lowBlurBudgetForced = com.android.purebilibili.core.ui.blur.LocalAppLowBlurBudgetForced.current.value
    if (glassEnabled && backdrop != null && !lowBlurBudgetForced) {
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    val lowBlurBudgetForced = com.android.purebilibili.core.ui.blur.LocalAppLowBlurBudgetForced.current.value
    if (glassEnabled && backdrop != null && !lowBlurBudgetForced) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val lowBlurBudgetForced = com.android.purebilibili.core.ui.blur.LocalAppLowBlurBudgetForced.current.value
    if (glassEnabled && backdrop != null && !lowBlurBudgetForced) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val lowBlurBudgetForced = com.android.purebilibili.core.ui.blur.LocalAppLowBlurBudgetForced.current.value
    if (glassEnabled && backdrop != null && !lowBlurBudgetForced) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val lowBlurBudgetForced = com.android.purebilibili.core.ui.blur.LocalAppLowBlurBudgetForced.current.value
    if (glassEnabled && backdrop != null && !lowBlurBudgetForced) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val lowBlurBudgetForced = com.android.purebilibili.core.ui.blur.LocalAppLowBlurBudgetForced.current.value
    if (glassEnabled && backdrop != null && !lowBlurBudgetForced) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val lowBlurBudgetForced = com.android.purebilibili.core.ui.blur.LocalAppLowBlurBudgetForced.current.value
    if (glassEnabled && backdrop != null && !lowBlurBudgetForced) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val blurPx = with(density) { 12.dp.toPx() }
        Box(
            modifier = containerModifier
                .clip(shape)
                .drawBackdrop(
                    backdrop = backdrop,
                    shape = { shape },
                    effects = {
                        blur(blurPx)
                        colorControls(
                            brightness = 0f,
                            saturation = if (isDark) 1.5f else 1.7f,
                        )
                    },
                    onDrawSurface = { drawRect(glassSurfaceColor) },
                )
                .border(
                    width = AppGlassTokens.SpecularBorderWidth,
                    color = AppGlassTokens.cardRimColor(isDark),
                    shape = shape,
                ),
        ) {
            body()
        }
    } else {
        AppSurface(
            shape = shape,
            color = AppSurfaceTokens.surfaceContainerHigh(),
            tonalElevation = 4.dp,
            shadowElevation = 6.dp,
            modifier = containerModifier,
        ) {
            body()
        }
    }
}
