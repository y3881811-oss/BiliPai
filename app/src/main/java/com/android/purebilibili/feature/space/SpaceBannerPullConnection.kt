package com.android.purebilibili.feature.space

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.spring
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.unit.Velocity
import com.android.purebilibili.core.ui.motion.resolveElasticPullStep
import com.android.purebilibili.core.ui.motion.rubberBandSlopeAtOffset
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.math.sqrt

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
internal const val SPACE_BANNER_FULL_PREVIEW_PULL_FRACTION = 0.62f
=======
internal const val SPACE_BANNER_PULL_RUBBER_COEFFICIENT = 0.78f
internal const val SPACE_BANNER_FULL_PREVIEW_PULL_FRACTION = 0.50f
private const val SPACE_BANNER_FULL_PREVIEW_HANDOFF_HOLD_MS = 220L
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
internal const val SPACE_BANNER_PULL_RUBBER_COEFFICIENT = 0.78f
internal const val SPACE_BANNER_FULL_PREVIEW_PULL_FRACTION = 0.50f
private const val SPACE_BANNER_FULL_PREVIEW_HANDOFF_HOLD_MS = 220L
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
internal const val SPACE_BANNER_PULL_RUBBER_COEFFICIENT = 0.78f
internal const val SPACE_BANNER_FULL_PREVIEW_PULL_FRACTION = 0.50f
private const val SPACE_BANNER_FULL_PREVIEW_HANDOFF_HOLD_MS = 220L
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
internal const val SPACE_BANNER_PULL_RUBBER_COEFFICIENT = 0.78f
internal const val SPACE_BANNER_FULL_PREVIEW_PULL_FRACTION = 0.50f
private const val SPACE_BANNER_FULL_PREVIEW_HANDOFF_HOLD_MS = 220L
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
internal const val SPACE_BANNER_PULL_RUBBER_COEFFICIENT = 0.78f
internal const val SPACE_BANNER_FULL_PREVIEW_PULL_FRACTION = 0.50f
private const val SPACE_BANNER_FULL_PREVIEW_HANDOFF_HOLD_MS = 220L
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
internal const val SPACE_BANNER_PULL_RUBBER_COEFFICIENT = 0.78f
internal const val SPACE_BANNER_FULL_PREVIEW_PULL_FRACTION = 0.50f
private const val SPACE_BANNER_FULL_PREVIEW_HANDOFF_HOLD_MS = 220L
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/** UP 主空间轮播头图下拉超过阈值后，松手直接展开为全图预览。 */
internal fun shouldExpandSpaceBannerToFullPreview(
    offsetPx: Float,
    maxPullPx: Float,
    thresholdFraction: Float = SPACE_BANNER_FULL_PREVIEW_PULL_FRACTION,
): Boolean {
    if (maxPullPx <= 0f || thresholdFraction <= 0f) return false
    return offsetPx >= maxPullPx * thresholdFraction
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
internal class SpaceBannerPullConnection(
    private val scope: CoroutineScope,
    private val maxPullPx: Float,
    private val density: Float,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    private val onThresholdReached: (() -> Unit)? = null,
    private val onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    private val onThresholdReached: (() -> Unit)? = null,
    private val onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    private val onThresholdReached: (() -> Unit)? = null,
    private val onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    private val onThresholdReached: (() -> Unit)? = null,
    private val onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    private val onThresholdReached: (() -> Unit)? = null,
    private val onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    private val onThresholdReached: (() -> Unit)? = null,
    private val onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    private val onThresholdReached: (() -> Unit)? = null,
    private val onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private val canPull: () -> Boolean,
) : NestedScrollConnection {
    var offsetPx by mutableFloatStateOf(0f)
        private set
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    private var settleJob: Job? = null
<<<<<<< HEAD
=======
    private var thresholdNotified = false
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
    var holdingForFullPreview: Boolean = false
        private set
    private var settleJob: Job? = null
    private var thresholdNotified = false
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

    override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
        if (source != NestedScrollSource.UserInput || available.y >= 0f || offsetPx <= 0f) {
            return Offset.Zero
        }
        settleJob?.cancel()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val step = resolveElasticPullStep(offsetPx, available.y, maxPullPx)
        offsetPx = step.offsetPx
<<<<<<< HEAD
=======
        if (!shouldExpandSpaceBannerToFullPreview(offsetPx, maxPullPx)) {
            thresholdNotified = false
        }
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
        holdingForFullPreview = false
        val step = resolveElasticPullStep(offsetPx, available.y, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
        offsetPx = step.offsetPx
        if (!shouldExpandSpaceBannerToFullPreview(offsetPx, maxPullPx)) {
            thresholdNotified = false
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
        return Offset(0f, step.consumedDragPx)
    }

    override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
        if (source != NestedScrollSource.UserInput || available.y <= 0f || !canPull()) {
            return Offset.Zero
        }
        settleJob?.cancel()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val step = resolveElasticPullStep(offsetPx, available.y, maxPullPx)
        offsetPx = step.offsetPx
<<<<<<< HEAD
=======
=======
        holdingForFullPreview = false
        val step = resolveElasticPullStep(offsetPx, available.y, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
        offsetPx = step.offsetPx
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        holdingForFullPreview = false
        val step = resolveElasticPullStep(offsetPx, available.y, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
        offsetPx = step.offsetPx
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        holdingForFullPreview = false
        val step = resolveElasticPullStep(offsetPx, available.y, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
        offsetPx = step.offsetPx
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        holdingForFullPreview = false
        val step = resolveElasticPullStep(offsetPx, available.y, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
        offsetPx = step.offsetPx
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        holdingForFullPreview = false
        val step = resolveElasticPullStep(offsetPx, available.y, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
        offsetPx = step.offsetPx
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        holdingForFullPreview = false
        val step = resolveElasticPullStep(offsetPx, available.y, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
        offsetPx = step.offsetPx
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        if (
            onExpandToFullPreview != null &&
            shouldExpandSpaceBannerToFullPreview(offsetPx, maxPullPx) &&
            !thresholdNotified
        ) {
            thresholdNotified = true
            onThresholdReached?.invoke()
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
        return Offset(0f, step.consumedDragPx)
    }

    override suspend fun onPreFling(available: Velocity): Velocity {
        if (offsetPx <= 0f) return Velocity.Zero
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        settle(available.y.coerceAtLeast(0f))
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
        val shouldExpand = onExpandToFullPreview != null &&
            shouldExpandSpaceBannerToFullPreview(offsetPx, maxPullPx)
        thresholdNotified = false
        if (shouldExpand) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            onExpandToFullPreview?.invoke()
            settle(0f)
        } else {
            settle(available.y.coerceAtLeast(0f))
        }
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
            // 保持当前拉伸位置直到全图预览接管屏幕，避免松手瞬间轮播图反向回弹与展开动画冲突。
            holdForFullPreview()
            onExpandToFullPreview?.invoke()
        } else {
            settle(available.y.coerceAtLeast(0f))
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
        // 已经拉伸时，只有向下的速度交给封面，向上甩动仍由列表处理。
        return Velocity(0f, available.y.coerceAtLeast(0f))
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
    private fun holdForFullPreview() {
        settleJob?.cancel()
        holdingForFullPreview = true
        settleJob = scope.launch {
            kotlinx.coroutines.delay(SPACE_BANNER_FULL_PREVIEW_HANDOFF_HOLD_MS)
            releaseFullPreviewHold()
        }
    }

    fun releaseFullPreviewHold() {
        if (!holdingForFullPreview) return
        holdingForFullPreview = false
        offsetPx = 0f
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
    override suspend fun onPostFling(consumed: Velocity, available: Velocity): Velocity {
        if (settleJob?.isActive == true || available.y < 420f * density || !canPull()) {
            return Velocity.Zero
        }
        settle(available.y)
        return Velocity(0f, available.y)
    }

    private fun settle(velocityY: Float) {
        settleJob?.cancel()
        val initialOffset = offsetPx
        // 到顶惯性按当前拉伸张力切线斜率折算初速度，避免快速甩动拉满整个封面行程。
        val maxVelocity = (maxPullPx - initialOffset) * sqrt(Spring.StiffnessMediumLow) * 0.55f
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val tangentSlope = rubberBandSlopeAtOffset(initialOffset, maxPullPx)
=======
        val tangentSlope = rubberBandSlopeAtOffset(initialOffset, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        val tangentSlope = rubberBandSlopeAtOffset(initialOffset, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        val tangentSlope = rubberBandSlopeAtOffset(initialOffset, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val tangentSlope = rubberBandSlopeAtOffset(initialOffset, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val tangentSlope = rubberBandSlopeAtOffset(initialOffset, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val tangentSlope = rubberBandSlopeAtOffset(initialOffset, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        settleJob = scope.launch {
            animate(
                initialValue = initialOffset,
                targetValue = 0f,
                initialVelocity = (velocityY * tangentSlope).coerceAtMost(maxVelocity),
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioNoBouncy,
                    stiffness = Spring.StiffnessMediumLow,
                    visibilityThreshold = 0.1f,
                ),
            ) { value, _ -> offsetPx = value.coerceIn(0f, maxPullPx) }
            offsetPx = 0f
        }
    }

    fun cancel() {
        settleJob?.cancel()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        thresholdNotified = false
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        thresholdNotified = false
        holdingForFullPreview = false
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        thresholdNotified = false
        holdingForFullPreview = false
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        thresholdNotified = false
        holdingForFullPreview = false
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        thresholdNotified = false
        holdingForFullPreview = false
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        thresholdNotified = false
        holdingForFullPreview = false
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        thresholdNotified = false
        holdingForFullPreview = false
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        offsetPx = 0f
    }
}
