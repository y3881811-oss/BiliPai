// SPDX-License-Identifier: GPL-3.0-only
package com.android.purebilibili.navigation3.predictiveback

import androidx.compose.ui.unit.Density
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.ui.unit.LayoutDirection
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.ui.unit.LayoutDirection
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.ui.unit.LayoutDirection
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.ui.unit.LayoutDirection
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.ui.unit.LayoutDirection
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.unit.LayoutDirection
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.nav.transition.NavGesture
import top.yukonga.miuix.kmp.nav.transition.NavMotion
import top.yukonga.miuix.kmp.nav.transition.NavRole
import top.yukonga.miuix.kmp.nav.transition.NavSettlePhase
import top.yukonga.miuix.kmp.nav.transition.NavSettleSpec
import top.yukonga.miuix.kmp.nav.transition.NavSwipeEdge
import top.yukonga.miuix.kmp.nav.transition.NavTransition
import top.yukonga.miuix.kmp.nav.transition.navDirectionalTransition
import top.yukonga.miuix.kmp.nav.transition.navGraphicsTransition
import kotlin.math.abs
import kotlin.math.min

internal const val AOSP_PREDICTIVE_COMMIT_DURATION_MILLIS = 220
private const val AOSP_PREDICTIVE_FADE_DURATION_MILLIS = 90f
private const val OPEN_FADE_START = 0.12f
private const val OPEN_FADE_SPAN = 0.71f
private const val CLOSE_FADE_START = 0.21f
private const val CLOSE_FADE_SPAN = 0.74f
private const val CLASSIC_FADE_DURATION = 83f
private const val OPEN_FADE_OFFSET = 50f
private const val CLOSE_FADE_OFFSET = 35f
private const val CROSS_ACTIVITY_MIN_SCALE = 0.9f

private val CrossActivityDrift = 96.dp
private val CrossActivityEdgeMargin = 8.dp

private val ClassicActivityMotion = NavMotion(
    programmatic = NavSettleSpec.Tween(durationMillis = 450, easing = FastOutExtraSlowIn),
)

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
internal fun resolveAospPredictiveHorizontalSign(
    swipeEdge: NavSwipeEdge?,
    isRtl: Boolean,
): Float = when (swipeEdge) {
    NavSwipeEdge.Left -> 1f
    NavSwipeEdge.Right -> -1f
    NavSwipeEdge.None,
    null -> if (isRtl) -1f else 1f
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
private val ClassicActivityOpen: NavTransition = navGraphicsTransition(
    motion = ClassicActivityMotion,
    scrim = { 0f },
) { scope ->
    val depth = scope.relativeDepth
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val driftPx = with(scope.density) { CrossActivityDrift.toPx() }
    if (depth <= 0f) {
        val progress = topProgress(depth)
        translationX = (1f - progress) * driftPx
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
    val direction = if (scope.layoutDirection == LayoutDirection.Rtl) -1f else 1f
    val driftPx = with(scope.density) { CrossActivityDrift.toPx() }
    if (depth <= 0f) {
        val progress = topProgress(depth)
        translationX = direction * (1f - progress) * driftPx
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
        alpha = if (scope.role == NavRole.Incoming) {
            val settle = scope.settle
            if (settle != null) {
                ((settle.elapsedMillis - OPEN_FADE_OFFSET) / CLASSIC_FADE_DURATION)
                    .coerceIn(0f, 1f)
            } else {
                ((progress - OPEN_FADE_START) / OPEN_FADE_SPAN).coerceIn(0f, 1f)
            }
        } else {
            1f
        }
    } else {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        translationX = -coverProgress(depth) * driftPx
=======
        translationX = -direction * coverProgress(depth) * driftPx
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        translationX = -direction * coverProgress(depth) * driftPx
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        translationX = -direction * coverProgress(depth) * driftPx
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        translationX = -direction * coverProgress(depth) * driftPx
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        translationX = -direction * coverProgress(depth) * driftPx
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        translationX = -direction * coverProgress(depth) * driftPx
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
}

private val ClassicActivityClose: NavTransition = navGraphicsTransition(
    motion = ClassicActivityMotion,
    scrim = { 0f },
) { scope ->
    val depth = scope.relativeDepth
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val driftPx = with(scope.density) { CrossActivityDrift.toPx() }
    if (depth <= 0f) {
        val progress = topProgress(depth)
        translationX = (1f - progress) * driftPx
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
    val direction = if (scope.layoutDirection == LayoutDirection.Rtl) -1f else 1f
    val driftPx = with(scope.density) { CrossActivityDrift.toPx() }
    if (depth <= 0f) {
        val progress = topProgress(depth)
        translationX = direction * (1f - progress) * driftPx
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
        alpha = if (scope.role == NavRole.Outgoing) {
            val settle = scope.settle
            if (settle != null) {
                (1f - (settle.elapsedMillis - CLOSE_FADE_OFFSET) / CLASSIC_FADE_DURATION)
                    .coerceIn(0f, 1f)
            } else {
                ((progress - CLOSE_FADE_START) / CLOSE_FADE_SPAN).coerceIn(0f, 1f)
            }
        } else {
            1f
        }
    } else {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        translationX = -coverProgress(depth) * driftPx
=======
        translationX = -direction * coverProgress(depth) * driftPx
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        translationX = -direction * coverProgress(depth) * driftPx
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        translationX = -direction * coverProgress(depth) * driftPx
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        translationX = -direction * coverProgress(depth) * driftPx
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        translationX = -direction * coverProgress(depth) * driftPx
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        translationX = -direction * coverProgress(depth) * driftPx
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
}

private val CrossActivityPredictive: NavTransition = navGraphicsTransition(
    opaqueDepth = 1f,
    motion = NavMotion(
        commit = NavSettleSpec.Tween(
            durationMillis = AOSP_PREDICTIVE_COMMIT_DURATION_MILLIS,
            easing = FastOutExtraSlowIn,
        ),
        cancel = NavSettleSpec.Spring(stiffness = 1500f),
    ),
    scrim = { scope ->
        val settle = scope.settle
        val gesture = scope.gesture
        when {
            settle?.phase == NavSettlePhase.Commit ->
                (1f - settle.elapsedMillis / AOSP_PREDICTIVE_COMMIT_DURATION_MILLIS.toFloat())
                    .coerceIn(0f, 1f)

            gesture != null ->
                (scope.relativeDepth.coerceIn(0f, 1f) /
                    (1f - gesture.progress).coerceAtLeast(0.01f)).coerceIn(0f, 1f)

            else -> scope.relativeDepth.coerceIn(0f, 1f)
        }
    },
) { scope ->
    val depth = scope.relativeDepth
    val gesture = scope.gesture
    val settle = scope.settle
    val committing = settle?.phase == NavSettlePhase.Commit
    val widthPx = scope.layoutSize.width.toFloat()
    val heightPx = scope.layoutSize.height.toFloat()
    val driftPx = with(scope.density) { CrossActivityDrift.toPx() }
    val hugMax = (
        widthPx * (1f - CROSS_ACTIVITY_MIN_SCALE) / 2f -
            with(scope.density) { CrossActivityEdgeMargin.toPx() }
        ).coerceAtLeast(0f)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val hugs = gesture?.swipeEdge != NavSwipeEdge.Right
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
    val edgeSign = resolveAospPredictiveHorizontalSign(
        swipeEdge = gesture?.swipeEdge,
        isRtl = scope.layoutDirection == LayoutDirection.Rtl,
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
    if (depth <= 0f) {
        val progress = topProgress(depth)
        if (scope.role == NavRole.Outgoing && committing && gesture != null) {
            val releaseProgress = (1f - gesture.progress).coerceAtLeast(0.01f)
            val post = (1f - progress / releaseProgress).coerceIn(0f, 1f)
            val releaseEasedProgress = shapedTopProgress(releaseProgress, gesture)
            val committedScale =
                CROSS_ACTIVITY_MIN_SCALE + (1f - CROSS_ACTIVITY_MIN_SCALE) * releaseEasedProgress
            val grown = committedScale + (1f - committedScale) * post
            scaleX = snapScaleToPixelExtent(grown, widthPx)
            scaleY = scaleX
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            var tx = if (hugs) (1f - releaseEasedProgress) * hugMax else 0f
            tx += post * driftPx
=======
            var tx = edgeSign * (1f - releaseEasedProgress) * hugMax
            tx += edgeSign * post * driftPx
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            var tx = edgeSign * (1f - releaseEasedProgress) * hugMax
            tx += edgeSign * post * driftPx
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            var tx = edgeSign * (1f - releaseEasedProgress) * hugMax
            tx += edgeSign * post * driftPx
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            var tx = edgeSign * (1f - releaseEasedProgress) * hugMax
            tx += edgeSign * post * driftPx
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            var tx = edgeSign * (1f - releaseEasedProgress) * hugMax
            tx += edgeSign * post * driftPx
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            var tx = edgeSign * (1f - releaseEasedProgress) * hugMax
            tx += edgeSign * post * driftPx
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            alpha = (1f - settle.elapsedMillis / AOSP_PREDICTIVE_FADE_DURATION_MILLIS)
                .coerceAtLeast(0f)
            translationX = snapTranslationToPixelEdge(tx, scaleX, widthPx)
            translationY = snapTranslationToPixelEdge(
                translation = crossActivityYShift(
                    gesture = gesture,
                    height = heightPx,
                    scale = scaleX,
                    density = scope.density,
                ),
                scale = scaleY,
                extent = heightPx,
            )
        } else {
            val easedProgress = shapedTopProgress(progress, gesture)
            scaleX = snapScaleToPixelExtent(
                scale = (
                    CROSS_ACTIVITY_MIN_SCALE + (1f - CROSS_ACTIVITY_MIN_SCALE) * easedProgress
                    ),
                extent = widthPx,
            )
            scaleY = scaleX
            translationX = snapTranslationToPixelEdge(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                translation = if (hugs) (1f - easedProgress) * hugMax else 0f,
=======
                translation = edgeSign * (1f - easedProgress) * hugMax,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                translation = edgeSign * (1f - easedProgress) * hugMax,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                translation = edgeSign * (1f - easedProgress) * hugMax,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                translation = edgeSign * (1f - easedProgress) * hugMax,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                translation = edgeSign * (1f - easedProgress) * hugMax,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                translation = edgeSign * (1f - easedProgress) * hugMax,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                scale = scaleX,
                extent = widthPx,
            )
            alpha = when {
                scope.role == NavRole.Outgoing && gesture != null -> {
                    val releaseProgress = (1f - gesture.progress).coerceAtLeast(0.01f)
                    (1f - (1f - progress / releaseProgress).coerceIn(0f, 1f) * 3.5f)
                        .coerceAtLeast(0f)
                }

                gesture != null -> 1f
                else -> (progress / 0.2f).coerceIn(0f, 1f)
            }
            translationY = snapTranslationToPixelEdge(
                translation = crossActivityYShift(
                    gesture = gesture,
                    height = heightPx,
                    scale = scaleX,
                    density = scope.density,
                ),
                scale = scaleX,
                extent = heightPx,
            )
        }
    } else {
        val cover = coverProgress(depth)
        val post = if (gesture != null) {
            val releaseProgress = gesture.progress
            if (releaseProgress >= 1f) {
                1f
            } else {
                (((1f - cover) - releaseProgress) / (1f - releaseProgress)).coerceIn(0f, 1f)
            }
        } else {
            1f - cover
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val rawTranslationX = -(1f - post) * driftPx
=======
        val rawTranslationX = -edgeSign * (1f - post) * driftPx
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        val rawTranslationX = -edgeSign * (1f - post) * driftPx
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        val rawTranslationX = -edgeSign * (1f - post) * driftPx
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val rawTranslationX = -edgeSign * (1f - post) * driftPx
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val rawTranslationX = -edgeSign * (1f - post) * driftPx
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val rawTranslationX = -edgeSign * (1f - post) * driftPx
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        if (gesture != null) {
            val travel = if (committing) gesture.progress else (1f - cover)
            val eased = BackGestureEasing.transform(travel.coerceIn(0f, 1f))
            val liveScale =
                CROSS_ACTIVITY_MIN_SCALE + (1f - CROSS_ACTIVITY_MIN_SCALE) * (1f - eased)
            scaleX = snapScaleToPixelExtent(
                liveScale + (1f - liveScale) * post,
                widthPx,
            )
            scaleY = scaleX
        }
        translationX = snapTranslationToPixelEdge(rawTranslationX, scaleX, widthPx)
        translationY = snapTranslationToPixelEdge(
            translation = crossActivityYShift(
                gesture = gesture,
                height = heightPx,
                scale = scaleX,
                density = scope.density,
            ),
            scale = scaleX,
            extent = heightPx,
        )
    }
}

internal val AospNavTransition: NavTransition = navDirectionalTransition(
    push = ClassicActivityOpen,
    pop = ClassicActivityClose,
    predictivePop = CrossActivityPredictive,
)

private fun shapedTopProgress(progress: Float, gesture: NavGesture?): Float =
    if (gesture == null) progress else 1f - BackGestureEasing.transform((1f - progress).coerceIn(0f, 1f))

private fun crossActivityYShift(
    gesture: NavGesture?,
    height: Float,
    scale: Float,
    density: Density,
): Float {
    if (gesture == null || height <= 0f) return 0f
    val rawDelta = gesture.touchY - gesture.initialTouchY
    val half = height / 2f
    val ratio = min(half, abs(rawDelta)) / half
    val damped = 1f - (1f - ratio) * (1f - ratio)
    val marginPx = with(density) { CrossActivityEdgeMargin.toPx() }
    val maxShift = ((height - height * scale) / 2f - marginPx).coerceAtLeast(0f)
    return maxShift * damped * (if (rawDelta < 0f) -1f else 1f)
}
