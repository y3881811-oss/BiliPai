package com.android.purebilibili.core.ui.transition

import androidx.compose.animation.core.Animatable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.animation.core.KeyframesSpec
import androidx.compose.animation.core.keyframes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.animation.core.FloatSpringSpec
import androidx.compose.animation.core.KeyframesSpec
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.spring
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.withFrameNanos
=======
import androidx.compose.runtime.structuralEqualityPolicy
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.runtime.structuralEqualityPolicy
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.runtime.structuralEqualityPolicy
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.runtime.structuralEqualityPolicy
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.structuralEqualityPolicy
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.structuralEqualityPolicy
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.unit.dp
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.ui.LocalComponentMotionEnabled
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
import com.android.purebilibili.core.ui.LocalVideoDetailNavigationTransitionScope
import com.android.purebilibili.core.ui.motion.AppMotionEasing
import com.android.purebilibili.core.ui.rememberVisualWorkActive

internal enum class NavigationReturnLandingStyle(val edgeTravelDp: Float) {
    CONTROL(1.5f),
    VIDEO_CARD(3f),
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
import com.android.purebilibili.core.ui.rememberNavigationLandingAllowed
import com.android.purebilibili.core.ui.LocalVideoDetailNavigationTransitionScope
import com.android.purebilibili.core.ui.motion.AppMotionEasing
import com.android.purebilibili.core.ui.rememberVisualWorkActive
import kotlin.math.abs
import kotlin.math.atan
import kotlin.math.roundToLong
import kotlin.math.sqrt

internal enum class NavigationReturnLandingStyle(
    val edgeTravelDp: Float,
    val maxScaleCompression: Float,
    val poissonRatio: Float,
    val jellyDampingRatio: Float,
    val jellyStiffness: Float,
) {
    // iOS 风格软着陆：高阻尼单次微压 + 顺滑回正，避免夸张果冻多次震荡和撑破邻项缝隙。
    CONTROL(
        edgeTravelDp = 2.6f,
        maxScaleCompression = 0.042f,
        poissonRatio = 0.15f,
        jellyDampingRatio = 0.78f,
        jellyStiffness = 500f,
    ),
    SETTINGS_ROW(
        edgeTravelDp = 1.8f,
        maxScaleCompression = 0.022f,
        poissonRatio = 0.08f,
        jellyDampingRatio = 0.84f,
        jellyStiffness = 520f,
    ),
    VIDEO_CARD(
        edgeTravelDp = 2.4f,
        maxScaleCompression = 0.032f,
        poissonRatio = 0.12f,
        jellyDampingRatio = 0.80f,
        jellyStiffness = 480f,
    ),
}

internal enum class NavigationLandingAxis {
    UNIFORM,
    VERTICAL,
    HORIZONTAL,
}

internal data class NavigationReturnLandingImpulse(
    val dominantAxis: NavigationLandingAxis = NavigationLandingAxis.UNIFORM,
    val releaseVelocity: Float = 0f,
    val triggerImmediately: Boolean = false,
    /** 仅当飞行层已在交接前预压卡片时置 true；确定性容器 1:1 贴合交接时置 false，从 0 带初速度平滑压入。 */
    val primeCompression: Boolean = true,
)

internal data class NavigationLandingScale(
    val scaleX: Float,
    val scaleY: Float,
)

/** 按容器相对于目标窗口的收缩比例确定主受力轴：收缩更剧烈的轴优先微压，正交轴做体积守恒外扩。 */
internal fun resolveNavigationLandingDominantAxis(
    sourceWidth: Float,
    sourceHeight: Float,
    hostWidth: Float,
    hostHeight: Float,
): NavigationLandingAxis {
    if (!sourceWidth.isFinite() || !sourceHeight.isFinite() ||
        !hostWidth.isFinite() || !hostHeight.isFinite() ||
        sourceWidth <= 1f || sourceHeight <= 1f || hostWidth <= 1f || hostHeight <= 1f
    ) return NavigationLandingAxis.UNIFORM
    val ratioX = sourceWidth / hostWidth
    val ratioY = sourceHeight / hostHeight
    return when {
        ratioY < ratioX * 0.85f -> NavigationLandingAxis.VERTICAL
        ratioX < ratioY * 0.85f -> NavigationLandingAxis.HORIZONTAL
        else -> NavigationLandingAxis.UNIFORM
    }
}

/** 释放速度越大，落槽果冻压入越干脆；程序返回/按键返回维持 1x 基线手感。 */
internal fun resolveNavigationLandingVelocityScale(releaseVelocity: Float): Float {
    if (!releaseVelocity.isFinite()) return 1f
    return (1f + abs(releaseVelocity) * 0.12f).coerceIn(0.85f, 1.38f)
}

internal fun resolveJellySpringPeakResponseSeconds(
    dampingRatio: Float,
    stiffness: Float,
): Float {
    val safeDamping = dampingRatio.coerceIn(0.25f, 0.95f)
    val safeStiffness = stiffness.coerceAtLeast(100f)
    val omega = sqrt(safeStiffness)
    val dampedOmega = omega * sqrt(1f - safeDamping * safeDamping)
    val decay = safeDamping * omega
    val peakTime = atan(dampedOmega / decay) / dampedOmega
    return FloatSpringSpec(
        dampingRatio = safeDamping,
        stiffness = safeStiffness,
    ).getValueFromNanos(
        playTimeNanos = (peakTime * 1_000f).roundToLong() * 1_000_000L,
        initialValue = 0f,
        targetValue = 0f,
        initialVelocity = 1f,
    ).coerceAtLeast(0.01f)
}

internal fun navigationReturnLandingSpringSpec(
    style: NavigationReturnLandingStyle = NavigationReturnLandingStyle.CONTROL,
): SpringSpec<Float> = spring(
    dampingRatio = style.jellyDampingRatio,
    stiffness = style.jellyStiffness,
    visibilityThreshold = 0.001f,
)

internal fun resolveNavigationReturnLandingInitialVelocity(
    style: NavigationReturnLandingStyle,
    releaseVelocity: Float = 0f,
): Float {
    val peakResponse = resolveJellySpringPeakResponseSeconds(
        dampingRatio = style.jellyDampingRatio,
        stiffness = style.jellyStiffness,
    )
    return resolveNavigationLandingVelocityScale(releaseVelocity) / peakResponse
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

/**
 * 视频卡片落位行程与引擎路径共用同一按布局解析的振幅
 * （[resolveVideoCardLandingEdgeTravelDp]），切「一镜到底接口」手感一致；
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
 * 非卡片来源（CONTROL）与未携带布局的调用保持固定行程。
=======
 * 非卡片来源（CONTROL / SETTINGS_ROW）与未携带布局的调用保持固定行程。
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
 * 非卡片来源（CONTROL / SETTINGS_ROW）与未携带布局的调用保持固定行程。
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
 * 非卡片来源（CONTROL / SETTINGS_ROW）与未携带布局的调用保持固定行程。
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
 * 非卡片来源（CONTROL / SETTINGS_ROW）与未携带布局的调用保持固定行程。
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
 * 非卡片来源（CONTROL / SETTINGS_ROW）与未携带布局的调用保持固定行程。
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
 * 非卡片来源（CONTROL / SETTINGS_ROW）与未携带布局的调用保持固定行程。
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 */
internal fun resolveNavigationReturnLandingEdgeTravelDp(
    style: NavigationReturnLandingStyle,
    longestEdgeDp: Float,
    sourceLayout: VideoCardSourceLayout?,
): Float {
    if (style != NavigationReturnLandingStyle.VIDEO_CARD) return style.edgeTravelDp
    val layout = sourceLayout ?: return style.edgeTravelDp
    return resolveVideoCardLandingEdgeTravelDp(longestEdgeDp, layout)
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
/** 仅当飞行层在交接前已预压视频卡时从预压态回正；确定性容器 1:1 贴合交接时从 0 带初速度压入，消除跳变。 */
internal fun shouldPrimeVideoCardLanding(
    style: NavigationReturnLandingStyle,
    sourceLayout: VideoCardSourceLayout?,
    triggerImmediately: Boolean,
    primeCompression: Boolean = true,
): Boolean = primeCompression && triggerImmediately &&
    style == NavigationReturnLandingStyle.VIDEO_CARD && sourceLayout != null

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
/** 只通知本次导航的实际来源。新的返回可以替换尚未播放的旧事件。 */
internal class NavigationReturnLanding {
    var event by mutableStateOf<Any?>(null)
        private set
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD

    fun request() {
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
    var impulse by mutableStateOf(NavigationReturnLandingImpulse())
        private set

    fun request(impulse: NavigationReturnLandingImpulse = NavigationReturnLandingImpulse()) {
        this.impulse = impulse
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
        event = Any()
    }

    fun clear() {
        event = null
    }

    fun complete(completed: Any) {
        if (event === completed) clear()
    }
}

internal fun LayoutCoordinates?.isVisibleReturnLanding(): Boolean {
    val visible = this?.takeIf { it.isAttached }?.boundsInWindow() ?: return false
    return visible.width > 1f && visible.height > 1f
}

internal fun resolveNavigationReturnLandingScale(
    longestEdgePx: Float,
    edgeTravelLimitPx: Float,
    pressure: Float,
): Float {
    if (longestEdgePx <= 0f) return 1f
    val compression = minOf(0.06f, 2f * edgeTravelLimitPx / longestEdgePx)
    return 1f - compression * pressure
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/** 一次收紧，一次微小释放。释放结束后直接归位，没有第二轮振荡。 */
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
/** 各向异性果冻微压：主收缩轴压缩，正交轴按泊松比轻微外扩；回弹阶段（pressure < 0）自然反向伸展。 */
internal fun resolveNavigationReturnLandingAnisotropicScale(
    widthPx: Float,
    heightPx: Float,
    edgeTravelLimitPx: Float,
    pressure: Float,
    style: NavigationReturnLandingStyle,
    dominantAxis: NavigationLandingAxis,
): NavigationLandingScale {
    if (widthPx <= 0f || heightPx <= 0f || !pressure.isFinite() || pressure == 0f) {
        return NavigationLandingScale(1f, 1f)
    }
    val mainExtentPx = when (dominantAxis) {
        NavigationLandingAxis.VERTICAL -> heightPx
        NavigationLandingAxis.HORIZONTAL -> widthPx
        NavigationLandingAxis.UNIFORM -> maxOf(widthPx, heightPx)
    }
    val mainCompression = minOf(style.maxScaleCompression, 2f * edgeTravelLimitPx / mainExtentPx) * pressure
    val crossExpansion = mainCompression * style.poissonRatio
    return when (dominantAxis) {
        NavigationLandingAxis.VERTICAL -> NavigationLandingScale(
            scaleX = (1f + crossExpansion).coerceIn(0.88f, 1.12f),
            scaleY = (1f - mainCompression).coerceIn(0.84f, 1.12f),
        )
        NavigationLandingAxis.HORIZONTAL -> NavigationLandingScale(
            scaleX = (1f - mainCompression).coerceIn(0.84f, 1.12f),
            scaleY = (1f + crossExpansion).coerceIn(0.88f, 1.12f),
        )
        NavigationLandingAxis.UNIFORM -> {
            val uniform = (1f - mainCompression).coerceIn(0.86f, 1.12f)
            NavigationLandingScale(scaleX = uniform, scaleY = uniform)
        }
    }
}

/** 保留旧关键帧曲线签名供兼容基准参考；运行时已切换为初速度驱动的欠阻尼果冻弹簧。 */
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
internal fun navigationReturnLandingPressureSpec(): KeyframesSpec<Float> = keyframes {
    durationMillis = 270
    0f at 0 using AppMotionEasing.M1Standard
    1f at 68 using AppMotionEasing.M1Standard
    -0.09f at 180 using AppMotionEasing.M1Standard
    0f at 270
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
internal enum class NavigationReturnLandingDecision {
    PLAY,
    DISCARD,
}

/**
 * 判定来源卡片的落位果冻动画状态：
 * - 提交返回交接瞬间（`triggerImmediately = true`），父页的 `relativeDepth` 尚在 `(0, 0.12]`
 *   仍处于 `NavRole.Covered`（`isTop == false`），必须允许直接播放，严禁误判为被遮挡而静默丢弃；
 * - 错过交接、失焦或被其他页面遮挡就丢弃，不能在恢复后重新播放。
 */
internal fun resolveNavigationReturnLandingDecision(
    motionEnabled: Boolean,
    triggerImmediately: Boolean,
    entryIsRunning: Boolean,
    entryIsTop: Boolean,
    entryIsRemoving: Boolean,
    entryRelativeDepth: Float,
    sharedBoundsReleased: Boolean,
): NavigationReturnLandingDecision {
    if (!motionEnabled || entryIsRemoving) return NavigationReturnLandingDecision.DISCARD
    val visibleAtHandoff = entryIsTop || (entryIsRunning && entryRelativeDepth in -0.05f..0.12f)
    val play = if (triggerImmediately) visibleAtHandoff else entryIsTop && !entryIsRunning && sharedBoundsReleased
    return if (play) NavigationReturnLandingDecision.PLAY else NavigationReturnLandingDecision.DISCARD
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
/** 只在落位时创建动画，变换整块绘制内容且不改点击区域、快照尺寸或来源坐标。 */
@Composable
internal fun Modifier.navigationReturnLanding(
    landing: NavigationReturnLanding?,
    sharedBoundsReleased: Boolean = true,
    style: NavigationReturnLandingStyle = NavigationReturnLandingStyle.CONTROL,
    sourceLayout: VideoCardSourceLayout? = null,
    isSourceVisible: () -> Boolean,
): Modifier {
    val state = landing ?: return this
    val event = state.event ?: return this
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val motionEnabled = LocalComponentMotionEnabled.current && !LocalSystemReduceMotion.current
    val entry = LocalVideoDetailNavigationTransitionScope.current
    val sceneSettled = entry?.isRunning != true && sharedBoundsReleased
    val sourceIsTop = entry?.isTop != false
    val ready = rememberVisualWorkActive() && sceneSettled && sourceIsTop
    val sourceVisible by rememberUpdatedState(isSourceVisible)
    val pressure = remember(state, event) { Animatable(0f) }
    LaunchedEffect(state, event, motionEnabled, sceneSettled, sourceIsTop, ready) {
        if (!motionEnabled || (sceneSettled && !sourceIsTop)) {
            state.complete(event)
        } else if (ready) {
            var completed = false
            try {
                // 先让返回后的原位内容以正常比例完成一帧，再接住落位冲量。
                withFrameNanos { }
                if (sourceVisible()) pressure.animateTo(0f, navigationReturnLandingPressureSpec())
                completed = true
            } finally {
                // 焦点/共享边界中断时保留事件；可见后继续，不能丢失未完成的落位反馈。
                if (completed) state.complete(event)
            }
        }
    }
    if (!motionEnabled || !ready) return this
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
    val impulse = state.impulse
    val motionEnabled = rememberNavigationLandingAllowed() &&
        (impulse.triggerImmediately || rememberVisualWorkActive())
    val entry = LocalVideoDetailNavigationTransitionScope.current
    val ready by remember(
        entry,
        motionEnabled,
        impulse.triggerImmediately,
        sharedBoundsReleased,
    ) {
        derivedStateOf(structuralEqualityPolicy()) {
            resolveNavigationReturnLandingDecision(
                motionEnabled = motionEnabled,
                triggerImmediately = impulse.triggerImmediately,
                entryIsRunning = entry?.isRunning == true,
                entryIsTop = entry?.isTop != false,
                entryIsRemoving = entry?.isRemoving == true,
                entryRelativeDepth = entry?.relativeDepth ?: 0f,
                sharedBoundsReleased = sharedBoundsReleased,
            ) == NavigationReturnLandingDecision.PLAY
        }
    }
    val sourceVisible by rememberUpdatedState(isSourceVisible)
    val shouldPrime = shouldPrimeVideoCardLanding(
        style = style,
        sourceLayout = sourceLayout,
        triggerImmediately = impulse.triggerImmediately,
        primeCompression = impulse.primeCompression,
    )
    val primedInitialPressure = if (shouldPrime) {
        resolveVideoCardLandingImpulseScale(impulse.releaseVelocity)
            .coerceIn(0.85f, VIDEO_CARD_LANDING_HANDOFF_MAX_SCALE)
    } else 0f
    val pressure = remember(state, event) { Animatable(primedInitialPressure) }
    LaunchedEffect(state, event, ready) {
        try {
            if (ready && sourceVisible()) {
                if (shouldPrime) {
                    pressure.snapTo(primedInitialPressure)
                    pressure.animateTo(
                        targetValue = 0f,
                        animationSpec = navigationReturnLandingSpringSpec(style),
                    )
                } else {
                    pressure.animateTo(
                        targetValue = 0f,
                        animationSpec = navigationReturnLandingSpringSpec(style),
                        initialVelocity = resolveNavigationReturnLandingInitialVelocity(
                            style = style,
                            releaseVelocity = impulse.releaseVelocity,
                        ),
                    )
                }
            }
        } finally {
            state.complete(event)
        }
    }
    if (!ready) return this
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
    return drawWithContent {
        val amount = pressure.value
        if (amount == 0f || !sourceVisible()) {
            drawContent()
        } else {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            // 行程按实际最长边解析：与引擎落位共用同一物理预算，宽卡不多压、瓦片不消失。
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
            val edgeTravelDp = resolveNavigationReturnLandingEdgeTravelDp(
                style = style,
                longestEdgeDp = size.maxDimension / density,
                sourceLayout = sourceLayout,
            )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            val scaleFactor = resolveNavigationReturnLandingScale(size.maxDimension, edgeTravelDp.dp.toPx(), amount)
            scale(scaleFactor, pivot = center) { this@drawWithContent.drawContent() }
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
            val landingScale = resolveNavigationReturnLandingAnisotropicScale(
                widthPx = size.width,
                heightPx = size.height,
                edgeTravelLimitPx = edgeTravelDp.dp.toPx(),
                pressure = amount,
                style = style,
                dominantAxis = impulse.dominantAxis,
            )
            scale(
                scaleX = landingScale.scaleX,
                scaleY = landingScale.scaleY,
                pivot = center,
            ) {
                this@drawWithContent.drawContent()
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
    }
}
