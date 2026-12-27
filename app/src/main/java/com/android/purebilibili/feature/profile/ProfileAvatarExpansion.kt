/** 下拉头像展开的手势、状态与收放动画。 */
package com.android.purebilibili.feature.profile

import androidx.compose.animation.core.animate
import androidx.compose.animation.core.spring
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.Velocity
import com.android.purebilibili.core.ui.LocalComponentMotionEnabled
import com.android.purebilibili.core.ui.LocalAppThemeConfig
import com.android.purebilibili.core.ui.motion.AppMotionEasing
import com.android.purebilibili.core.ui.motion.rememberSystemReduceMotion
import com.android.purebilibili.core.ui.motion.interactiveSnapSpring
import com.android.purebilibili.core.ui.motion.resolveElasticPullStep
import com.android.purebilibili.core.ui.motion.rubberBandSlopeAtOffset
import com.android.purebilibili.core.ui.motion.scrollCompactExpansionSpring
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.abs

internal const val PROFILE_AVATAR_PULL_THRESHOLD = 0.33f
private const val PROFILE_AVATAR_MAX_OVERPULL_FRACTION = 0.33f
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal val ProfileAvatarExpandEasing = AppMotionEasing.IosEaseInOut

=======
internal const val PROFILE_AVATAR_FULL_PREVIEW_OVERPULL_FRACTION = 0.55f
internal val ProfileAvatarExpandEasing = AppMotionEasing.IosEaseInOut

/** 头像已展开为顶部方图后继续下拉超过阈值，松手时展开为全图预览。 */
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
internal const val PROFILE_AVATAR_FULL_PREVIEW_OVERPULL_FRACTION = 0.55f
internal val ProfileAvatarExpandEasing = AppMotionEasing.IosEaseInOut

/** 头像已展开至顶部方图后（或单次连续下拉超过方图高度后）继续下拉超过阈值，松手时展开为全图预览。 */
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
internal fun shouldOpenProfileAvatarFullPreview(
    isPulledDown: Boolean,
    overPullPx: Float,
    rangePx: Float,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
): Boolean {
    if (!isPulledDown || rangePx <= 0f) return false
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
    offsetPx: Float = if (isPulledDown) rangePx else 0f,
): Boolean {
    if (rangePx <= 0f) return false
    val reachedFullHeader = isPulledDown || offsetPx >= rangePx - 0.5f
    if (!reachedFullHeader) return false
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
    val maxOverPull = rangePx * PROFILE_AVATAR_MAX_OVERPULL_FRACTION
    if (maxOverPull <= 0f) return false
    return overPullPx >= maxOverPull * PROFILE_AVATAR_FULL_PREVIEW_OVERPULL_FRACTION
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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
 * 松手时结合当前展开比例与手指速度决定落点：
 * 避免拖动中途强行抢走控制权，同时让轻甩展开/轻甩收起都顺手连贯。
 */
internal fun resolveProfileAvatarReleaseExpanded(
    currentlyExpanded: Boolean,
    fraction: Float,
    velocityYPxPerSecond: Float,
    density: Float,
): Boolean {
    val safeDensity = density.coerceAtLeast(1f)
    val flingThresholdPx = 520f * safeDensity
    return when {
        velocityYPxPerSecond >= flingThresholdPx -> true
        velocityYPxPerSecond <= -flingThresholdPx -> false
        currentlyExpanded -> fraction >= (1f - PROFILE_AVATAR_PULL_THRESHOLD)
        else -> fraction >= PROFILE_AVATAR_PULL_THRESHOLD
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
internal fun profileAvatarExpandDuration(from: Float, to: Float, velocity: Float, density: Float): Int {
    val durationFactor = abs(velocity).coerceIn(1100f * density, 2000f * density) / (1100f * density)
    return (abs(to - from) * 250f / durationFactor).toInt().coerceAtLeast(1)
}

internal enum class ProfileAvatarPhotoLoadStatus { Loading, Ready, Failed }

/** UI-only state scoped to the account and window mode. No retained scope. */
@Stable
internal class ProfileAvatarExpansionState {
    var offsetPx by mutableFloatStateOf(0f)
        private set
    var overPullPx by mutableFloatStateOf(0f)
        private set
    val visualOffsetPx: Float get() = (offsetPx + overPullPx).coerceAtLeast(0f)
    var viewportWidthPx by mutableIntStateOf(0)
    private var photoLoadResult by mutableStateOf<Pair<String, ProfileAvatarPhotoLoadStatus>?>(null)

    fun photoLoadStatus(url: String): ProfileAvatarPhotoLoadStatus =
        photoLoadResult?.takeIf { it.first == url }?.second ?: ProfileAvatarPhotoLoadStatus.Loading

    fun reportPhotoLoad(url: String, status: ProfileAvatarPhotoLoadStatus) {
        photoLoadResult = url to status
    }
    var entranceSourceSize by mutableStateOf<Dp?>(null)
        private set
    var isPulledDown by mutableStateOf(false)
        private set
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    var holdingForFullPreview by mutableStateOf(false)
        private set
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    var holdingForFullPreview by mutableStateOf(false)
        private set
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    var holdingForFullPreview by mutableStateOf(false)
        private set
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    var holdingForFullPreview by mutableStateOf(false)
        private set
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    var holdingForFullPreview by mutableStateOf(false)
        private set
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    var holdingForFullPreview by mutableStateOf(false)
        private set
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private var animation: Job? = null

    fun fraction(range: Float): Float = if (range > 0f) (offsetPx / range).coerceIn(0f, 1f) else 0f

    private fun stopAnimation() {
        val running = animation
        animation = null
        running?.cancel()
        entranceSourceSize = null
    }

    fun reset() {
        stopAnimation()
        offsetPx = 0f
        overPullPx = 0f
        isPulledDown = false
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
        holdingForFullPreview = false
    }

    /**
     * 松手触发全图预览时锁住当前拉伸位置，避免底层头图在同一帧反向回弹与全屏展开动画冲突。
     */
    fun holdForFullPreview(range: Float) {
        stopAnimation()
        isPulledDown = range > 0f
        offsetPx = range.coerceAtLeast(0f)
        holdingForFullPreview = true
    }

    /** 全图预览接管或关闭后静默归位过拉位移，让关闭全图时平滑落回方图位置。 */
    fun releaseFullPreviewHold() {
        if (!holdingForFullPreview) return
        holdingForFullPreview = false
        overPullPx = 0f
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

    fun updateExpandedRange(range: Float) {
        if (!isPulledDown || animation != null) return
        offsetPx = range
        overPullPx = 0f
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    /** 完全展开前，拖动距离按一半阻尼换算。 */
    fun dragBy(delta: Float, range: Float): Float {
        animation?.cancel()
        if (isPulledDown && (overPullPx > 0f || offsetPx >= range && delta > 0f)) {
            val previous = overPullPx
            val maxOverPull = range.coerceAtLeast(0f) * PROFILE_AVATAR_MAX_OVERPULL_FRACTION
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
    /** 完全展开前按阻尼跟手；单次下拉到达方图上限后可无缝继续进入橡皮筋过拉直至全图预览。 */
    fun dragBy(delta: Float, range: Float): Float {
        animation?.cancel()
        holdingForFullPreview = false
        val safeRange = range.coerceAtLeast(0f)
        if (safeRange <= 0f) return 0f
        val maxOverPull = safeRange * PROFILE_AVATAR_MAX_OVERPULL_FRACTION
        if (overPullPx > 0f || (offsetPx >= safeRange && delta > 0f)) {
            val previous = overPullPx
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
            val step = resolveElasticPullStep(previous, delta, maxOverPull)
            overPullPx = step.offsetPx
            if (overPullPx > 0f) return step.consumedDragPx
            // First consume the elastic stretch, then allow this drag to close the photo.
            val remainder = delta - step.consumedDragPx
            val oldOffset = offsetPx
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            offsetPx = (oldOffset + remainder).coerceIn(0f, range.coerceAtLeast(0f))
=======
            offsetPx = (oldOffset + remainder).coerceIn(0f, safeRange)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            offsetPx = (oldOffset + remainder).coerceIn(0f, safeRange)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            offsetPx = (oldOffset + remainder).coerceIn(0f, safeRange)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            offsetPx = (oldOffset + remainder).coerceIn(0f, safeRange)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            offsetPx = (oldOffset + remainder).coerceIn(0f, safeRange)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            offsetPx = (oldOffset + remainder).coerceIn(0f, safeRange)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            return step.consumedDragPx + (offsetPx - oldOffset)
        }
        overPullPx = 0f
        val damping = if (isPulledDown) 1f else 0.5f
        val previous = offsetPx
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        offsetPx = (previous + delta * damping).coerceIn(0f, range.coerceAtLeast(0f))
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
        val rawNext = previous + delta * damping
        if (rawNext > safeRange && delta > 0f) {
            val toRangeDrag = (safeRange - previous) / damping
            val overflowDrag = (delta - toRangeDrag).coerceAtLeast(0f)
            offsetPx = safeRange
            val step = resolveElasticPullStep(0f, overflowDrag, maxOverPull)
            overPullPx = step.offsetPx
            return toRangeDrag + step.consumedDragPx
        }
        offsetPx = rawNext.coerceIn(0f, safeRange)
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
        return (offsetPx - previous) / damping
    }

    suspend fun settle(
        expanded: Boolean,
        range: Float,
        velocity: Float,
        density: Float,
        motion: Boolean,
        entranceSourceSize: Dp? = null,
    ) {
        animation?.cancel()
        this.entranceSourceSize = entranceSourceSize
        isPulledDown = expanded && range > 0f
        val target = if (isPulledDown) range else 0f
        if (!motion || offsetPx == target && overPullPx == 0f) {
            offsetPx = target
            overPullPx = 0f
            this.entranceSourceSize = null
            return
        }
        val maxOverPull = range.coerceAtLeast(0f) * PROFILE_AVATAR_MAX_OVERPULL_FRACTION
        val maxVelocity = 2400f * density.coerceAtLeast(1f)
        val handoffVelocity = velocity.coerceIn(-maxVelocity, maxVelocity)
        val overPullVelocity = (
            handoffVelocity * rubberBandSlopeAtOffset(overPullPx, maxOverPull)
            ).coerceIn(-maxVelocity, maxVelocity)
        coroutineScope {
            val job = launch(start = CoroutineStart.UNDISPATCHED) {
                if (entranceSourceSize != null) {
                    animate(offsetPx, target, animationSpec = scrollCompactExpansionSpring()) { value, _ ->
                        offsetPx = value.coerceIn(0f, target)
                        // The photo already fills the width at 1. Extra travel stretches the header vertically.
                        overPullPx = (value - target).coerceAtLeast(0f)
                    }
                } else coroutineScope {
                    launch {
                        animate(
                            initialValue = offsetPx,
                            targetValue = target,
                            initialVelocity = handoffVelocity,
                            animationSpec = spring(
                                dampingRatio = 0.92f,
                                stiffness = 420f,
                                visibilityThreshold = 0.5f,
                            ),
                        ) { value, _ ->
                            offsetPx = value.coerceIn(0f, range.coerceAtLeast(0f))
                        }
                    }
                    launch {
                        animate(
                            initialValue = overPullPx,
                            targetValue = 0f,
                            initialVelocity = overPullVelocity,
                            animationSpec = interactiveSnapSpring(),
                        ) { value, _ ->
                            overPullPx = value.coerceAtLeast(0f)
                        }
                    }
                }
            }
            animation = job
            try {
                job.join()
            } finally {
                if (animation === job) {
                    animation = null
                    if (entranceSourceSize != null && !isActive) {
                        offsetPx = target
                        overPullPx = 0f
                    }
                    this@ProfileAvatarExpansionState.entranceSourceSize = null
                }
            }
        }
    }
}

@Composable
internal fun rememberProfileAvatarExpansionConnection(
    state: ProfileAvatarExpansionState,
    listState: LazyListState,
    enabled: Boolean,
    rangeProvider: () -> Float,
    photoUrl: String,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
): NestedScrollConnection {
    val scope = rememberCoroutineScope()
    val latestRange = rememberUpdatedState(rangeProvider)
    val latestPhotoUrl = rememberUpdatedState(photoUrl)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val latestOnExpandToFullPreview = rememberUpdatedState(onExpandToFullPreview)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    val latestOnExpandToFullPreview = rememberUpdatedState(onExpandToFullPreview)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val latestOnExpandToFullPreview = rememberUpdatedState(onExpandToFullPreview)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val latestOnExpandToFullPreview = rememberUpdatedState(onExpandToFullPreview)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val latestOnExpandToFullPreview = rememberUpdatedState(onExpandToFullPreview)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val latestOnExpandToFullPreview = rememberUpdatedState(onExpandToFullPreview)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val latestOnExpandToFullPreview = rememberUpdatedState(onExpandToFullPreview)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val density = LocalDensity.current.density
    val haptic = com.android.purebilibili.core.ui.rememberAppHapticFeedback(
        com.android.purebilibili.core.ui.AppHapticScene.NAVIGATION,
    )
    val motion = LocalComponentMotionEnabled.current && !rememberSystemReduceMotion() &&
        !com.android.purebilibili.core.ui.performance.isLowBlurBudgetForced()
    return remember(state, listState, enabled, density, motion, scope, haptic) {
        object : NestedScrollConnection {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            private var fullPreviewThresholdNotified = false

>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
            private fun settle(expanded: Boolean) {
                haptic.performHapticFeedback(
                    if (expanded) androidx.compose.ui.hapticfeedback.HapticFeedbackType.GestureThresholdActivate
                    else androidx.compose.ui.hapticfeedback.HapticFeedbackType.GestureEnd,
                )
                scope.launch(start = CoroutineStart.UNDISPATCHED) {
                    state.settle(expanded, latestRange.value(), 0f, density, motion)
                }
            }

            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                if (!enabled || source != NestedScrollSource.UserInput || available.y >= 0f || state.offsetPx <= 0f) return Offset.Zero
<<<<<<< HEAD
                val consumed = state.dragBy(available.y, latestRange.value())
                if (state.isPulledDown && state.fraction(latestRange.value()) < PROFILE_AVATAR_PULL_THRESHOLD) settle(false)
=======
                val range = latestRange.value()
                val consumed = state.dragBy(available.y, range)
                if (!shouldOpenProfileAvatarFullPreview(state.isPulledDown, state.overPullPx, range)) {
                    fullPreviewThresholdNotified = false
                }
                if (state.isPulledDown && state.fraction(range) < PROFILE_AVATAR_PULL_THRESHOLD) settle(false)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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
            private var expandThresholdNotified = false
            private var fullPreviewThresholdNotified = false

            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                if (!enabled || source != NestedScrollSource.UserInput || available.y >= 0f || state.visualOffsetPx <= 0f) {
                    return Offset.Zero
                }
                val range = latestRange.value()
                val consumed = state.dragBy(available.y, range)
                if (!shouldOpenProfileAvatarFullPreview(state.isPulledDown, state.overPullPx, range, state.offsetPx)) {
                    fullPreviewThresholdNotified = false
                }
                if (state.fraction(range) < PROFILE_AVATAR_PULL_THRESHOLD) {
                    expandThresholdNotified = false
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
                return Offset(0f, consumed)
            }

            override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
                if (!enabled || state.photoLoadStatus(latestPhotoUrl.value) != ProfileAvatarPhotoLoadStatus.Ready || source != NestedScrollSource.UserInput || available.y <= 0f ||
                    listState.firstVisibleItemIndex != 0 || listState.firstVisibleItemScrollOffset != 0 || latestRange.value() <= 0f
                ) return Offset.Zero
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                state.dragBy(available.y, latestRange.value())
                if (!state.isPulledDown && state.fraction(latestRange.value()) >= PROFILE_AVATAR_PULL_THRESHOLD) settle(true)
=======
                val range = latestRange.value()
                state.dragBy(available.y, range)
                if (!state.isPulledDown && state.fraction(range) >= PROFILE_AVATAR_PULL_THRESHOLD) {
                    settle(true)
                } else if (
                    latestOnExpandToFullPreview.value != null &&
                    shouldOpenProfileAvatarFullPreview(state.isPulledDown, state.overPullPx, range)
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
                val range = latestRange.value()
                state.dragBy(available.y, range)
                // 拖动全程保持 100% 跟手，不在中途启动弹簧抢夺控制权；仅在跨过阈值时给一次轻触感。
                if (!state.isPulledDown && state.fraction(range) >= PROFILE_AVATAR_PULL_THRESHOLD && !expandThresholdNotified) {
                    expandThresholdNotified = true
                    haptic.performHapticFeedback(
                        androidx.compose.ui.hapticfeedback.HapticFeedbackType.GestureThresholdActivate,
                    )
                }
                if (
                    latestOnExpandToFullPreview.value != null &&
                    shouldOpenProfileAvatarFullPreview(state.isPulledDown, state.overPullPx, range, state.offsetPx)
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
                ) {
                    if (!fullPreviewThresholdNotified) {
                        fullPreviewThresholdNotified = true
                        haptic.performHapticFeedback(
                            androidx.compose.ui.hapticfeedback.HapticFeedbackType.GestureThresholdActivate,
                        )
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
                return Offset(0f, available.y)
            }

            override suspend fun onPreFling(available: Velocity): Velocity {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                if (!enabled || state.offsetPx <= 0f) return Velocity.Zero
<<<<<<< HEAD
                state.settle(state.isPulledDown, latestRange.value(), available.y, density, motion)
=======
                val range = latestRange.value()
                val openFullPreview = latestOnExpandToFullPreview.value != null &&
                    shouldOpenProfileAvatarFullPreview(state.isPulledDown, state.overPullPx, range)
                fullPreviewThresholdNotified = false
                if (openFullPreview) {
                    latestOnExpandToFullPreview.value?.invoke()
                }
                state.settle(state.isPulledDown, range, available.y, density, motion)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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
                if (!enabled || state.visualOffsetPx <= 0f) return Velocity.Zero
                val range = latestRange.value()
                val openFullPreview = latestOnExpandToFullPreview.value != null &&
                    shouldOpenProfileAvatarFullPreview(state.isPulledDown, state.overPullPx, range, state.offsetPx)
                expandThresholdNotified = false
                fullPreviewThresholdNotified = false
                if (openFullPreview) {
                    // 保持拉伸态不动，让全图预览从当前视觉框无缝承接展开，不与底图回弹冲突。
                    state.holdForFullPreview(range)
                    latestOnExpandToFullPreview.value?.invoke()
                    return Velocity(0f, available.y)
                }
                val targetExpanded = resolveProfileAvatarReleaseExpanded(
                    currentlyExpanded = state.isPulledDown,
                    fraction = state.fraction(range),
                    velocityYPxPerSecond = available.y,
                    density = density,
                )
                state.settle(targetExpanded, range, available.y, density, motion)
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
                return Velocity(0f, available.y)
            }
        }
    }
}
