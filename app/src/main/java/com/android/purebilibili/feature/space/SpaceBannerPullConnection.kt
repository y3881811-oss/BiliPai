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
=======
internal const val SPACE_BANNER_FULL_PREVIEW_PULL_FRACTION = 0.62f
=======
internal const val SPACE_BANNER_PULL_RUBBER_COEFFICIENT = 0.78f
internal const val SPACE_BANNER_FULL_PREVIEW_PULL_FRACTION = 0.50f
private const val SPACE_BANNER_FULL_PREVIEW_HANDOFF_HOLD_MS = 220L
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c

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
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
internal class SpaceBannerPullConnection(
    private val scope: CoroutineScope,
    private val maxPullPx: Float,
    private val density: Float,
<<<<<<< HEAD
<<<<<<< HEAD
=======
    private val onThresholdReached: (() -> Unit)? = null,
    private val onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    private val onThresholdReached: (() -> Unit)? = null,
    private val onExpandToFullPreview: (() -> Unit)? = null,
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
    private val canPull: () -> Boolean,
) : NestedScrollConnection {
    var offsetPx by mutableFloatStateOf(0f)
        private set
<<<<<<< HEAD
    private var settleJob: Job? = null
<<<<<<< HEAD
=======
    private var thresholdNotified = false
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    var holdingForFullPreview: Boolean = false
        private set
    private var settleJob: Job? = null
    private var thresholdNotified = false
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c

    override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
        if (source != NestedScrollSource.UserInput || available.y >= 0f || offsetPx <= 0f) {
            return Offset.Zero
        }
        settleJob?.cancel()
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
        holdingForFullPreview = false
        val step = resolveElasticPullStep(offsetPx, available.y, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
        offsetPx = step.offsetPx
        if (!shouldExpandSpaceBannerToFullPreview(offsetPx, maxPullPx)) {
            thresholdNotified = false
        }
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
        return Offset(0f, step.consumedDragPx)
    }

    override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
        if (source != NestedScrollSource.UserInput || available.y <= 0f || !canPull()) {
            return Offset.Zero
        }
        settleJob?.cancel()
<<<<<<< HEAD
        val step = resolveElasticPullStep(offsetPx, available.y, maxPullPx)
        offsetPx = step.offsetPx
<<<<<<< HEAD
=======
=======
        holdingForFullPreview = false
        val step = resolveElasticPullStep(offsetPx, available.y, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
        offsetPx = step.offsetPx
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
        if (
            onExpandToFullPreview != null &&
            shouldExpandSpaceBannerToFullPreview(offsetPx, maxPullPx) &&
            !thresholdNotified
        ) {
            thresholdNotified = true
            onThresholdReached?.invoke()
        }
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
        return Offset(0f, step.consumedDragPx)
    }

    override suspend fun onPreFling(available: Velocity): Velocity {
        if (offsetPx <= 0f) return Velocity.Zero
<<<<<<< HEAD
<<<<<<< HEAD
        settle(available.y.coerceAtLeast(0f))
=======
=======
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
        val shouldExpand = onExpandToFullPreview != null &&
            shouldExpandSpaceBannerToFullPreview(offsetPx, maxPullPx)
        thresholdNotified = false
        if (shouldExpand) {
<<<<<<< HEAD
            onExpandToFullPreview?.invoke()
            settle(0f)
        } else {
            settle(available.y.coerceAtLeast(0f))
        }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            // 保持当前拉伸位置直到全图预览接管屏幕，避免松手瞬间轮播图反向回弹与展开动画冲突。
            holdForFullPreview()
            onExpandToFullPreview?.invoke()
        } else {
            settle(available.y.coerceAtLeast(0f))
        }
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
        // 已经拉伸时，只有向下的速度交给封面，向上甩动仍由列表处理。
        return Velocity(0f, available.y.coerceAtLeast(0f))
    }

<<<<<<< HEAD
=======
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

>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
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
        val tangentSlope = rubberBandSlopeAtOffset(initialOffset, maxPullPx)
=======
        val tangentSlope = rubberBandSlopeAtOffset(initialOffset, maxPullPx, SPACE_BANNER_PULL_RUBBER_COEFFICIENT)
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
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
=======
        thresholdNotified = false
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        thresholdNotified = false
        holdingForFullPreview = false
>>>>>>> e68d06eea35d3516ba6ff829c836cee7baa7a50c
        offsetPx = 0f
    }
}
