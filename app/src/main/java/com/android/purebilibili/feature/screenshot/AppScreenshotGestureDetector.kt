package com.android.purebilibili.feature.screenshot

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import android.os.SystemClock
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import android.os.SystemClock
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import android.os.SystemClock
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import android.os.SystemClock
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import android.os.SystemClock
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import android.os.SystemClock
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.Stable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp

@Stable
fun Modifier.appScreenshotGestureDetector(
    enabled: Boolean,
    mode: AppScreenshotGestureMode,
    blocked: Boolean,
    onCaptureRequested: () -> Unit
): Modifier = composed {
    val density = LocalDensity.current
    val hotZoneSizePx = with(density) { 96.dp.toPx() }
    val threeFingerDistancePx = with(density) { 96.dp.toPx() }

    pointerInput(enabled, mode, blocked, hotZoneSizePx, threeFingerDistancePx) {
        awaitPointerEventScope {
            var hasTriggeredInCurrentGesture = false
            var twoFingerStartedAtMillis: Long? = null
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            var threeFingerStartCentroid: Offset? = null

            while (true) {
                val event = awaitPointerEvent()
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
            var twoFingerHotZonePositions: List<AppScreenshotPointerPosition>? = null
            var threeFingerStartCentroid: Offset? = null

            while (true) {
                val pendingTwoFingerStart = twoFingerStartedAtMillis
                val event = if (
                    enabled &&
                    !blocked &&
                    !hasTriggeredInCurrentGesture &&
                    mode == AppScreenshotGestureMode.TOP_RIGHT_TWO_FINGER_LONG_PRESS &&
                    pendingTwoFingerStart != null &&
                    twoFingerHotZonePositions != null
                ) {
                    val elapsed = (SystemClock.uptimeMillis() - pendingTwoFingerStart).coerceAtLeast(0L)
                    val remaining = (TOP_RIGHT_LONG_PRESS_MILLIS - elapsed).coerceAtLeast(1L)
                    withTimeoutOrNull(remaining) { awaitPointerEvent() }
                } else {
                    awaitPointerEvent()
                }
                if (event == null) {
                    val positions = twoFingerHotZonePositions.orEmpty()
                    val startedAt = twoFingerStartedAtMillis
                    if (
                        startedAt != null &&
                        shouldTriggerTopRightTwoFingerLongPress(
                            enabled = enabled,
                            blocked = blocked,
                            pointerCount = positions.size,
                            pointerPositions = positions,
                            elapsedMillis = (SystemClock.uptimeMillis() - startedAt).coerceAtLeast(0L),
                            screenWidthPx = size.width.toFloat(),
                            hotZoneSizePx = hotZoneSizePx,
                        )
                    ) {
                        hasTriggeredInCurrentGesture = true
                        twoFingerStartedAtMillis = null
                        twoFingerHotZonePositions = null
                        onCaptureRequested()
                    }
                    continue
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
                val pressedChanges = event.changes.filter { it.pressed }
                if (pressedChanges.isEmpty()) {
                    hasTriggeredInCurrentGesture = false
                    twoFingerStartedAtMillis = null
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                    twoFingerHotZonePositions = null
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    twoFingerHotZonePositions = null
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    twoFingerHotZonePositions = null
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    twoFingerHotZonePositions = null
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    twoFingerHotZonePositions = null
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    twoFingerHotZonePositions = null
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    threeFingerStartCentroid = null
                    continue
                }
                if (!enabled || blocked || mode == AppScreenshotGestureMode.DISABLED || hasTriggeredInCurrentGesture) {
                    continue
                }

                when (mode) {
                    AppScreenshotGestureMode.TOP_RIGHT_TWO_FINGER_LONG_PRESS -> {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        val startedAt = twoFingerStartedAtMillis
                            ?: pressedChanges.minOf { it.uptimeMillis }.also { twoFingerStartedAtMillis = it }
                        val elapsedMillis = pressedChanges.maxOf { it.uptimeMillis } - startedAt
                        val shouldTrigger = shouldTriggerTopRightTwoFingerLongPress(
                            enabled = enabled,
                            blocked = blocked,
                            pointerCount = pressedChanges.size,
                            pointerPositions = pressedChanges.toAppScreenshotPointerPositions(),
                            elapsedMillis = elapsedMillis,
                            screenWidthPx = size.width.toFloat(),
                            hotZoneSizePx = hotZoneSizePx
                        )
                        if (shouldTrigger) {
                            hasTriggeredInCurrentGesture = true
                            onCaptureRequested()
                        }
                        if (pressedChanges.size != 2) {
                            twoFingerStartedAtMillis = null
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
                        if (pressedChanges.size != 2) {
                            twoFingerStartedAtMillis = null
                            twoFingerHotZonePositions = null
                            continue
                        }
                        val positions = pressedChanges.toAppScreenshotPointerPositions()
                        val inHotZone = shouldTriggerTopRightTwoFingerLongPress(
                            enabled = enabled,
                            blocked = blocked,
                            pointerCount = pressedChanges.size,
                            pointerPositions = positions,
                            elapsedMillis = TOP_RIGHT_LONG_PRESS_MILLIS,
                            screenWidthPx = size.width.toFloat(),
                            hotZoneSizePx = hotZoneSizePx,
                        )
                        if (!inHotZone) {
                            twoFingerStartedAtMillis = null
                            twoFingerHotZonePositions = null
                            continue
                        }
                        val nowMs = SystemClock.uptimeMillis()
                        val startedAt = twoFingerStartedAtMillis ?: nowMs.also { twoFingerStartedAtMillis = it }
                        twoFingerHotZonePositions = positions
                        val elapsedMillis = (nowMs - startedAt).coerceAtLeast(0L)
                        if (elapsedMillis >= TOP_RIGHT_LONG_PRESS_MILLIS) {
                            hasTriggeredInCurrentGesture = true
                            twoFingerStartedAtMillis = null
                            twoFingerHotZonePositions = null
                            onCaptureRequested()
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

                    AppScreenshotGestureMode.THREE_FINGER_SWIPE_DOWN -> {
                        val currentCentroid = pressedChanges.centroid()
                        val startCentroid = threeFingerStartCentroid ?: currentCentroid.also {
                            threeFingerStartCentroid = it
                        }
                        val drag = currentCentroid - startCentroid
                        val shouldTrigger = shouldTriggerThreeFingerSwipeDown(
                            enabled = enabled,
                            blocked = blocked,
                            mode = mode,
                            pointerCount = pressedChanges.size,
                            totalDragX = drag.x,
                            totalDragY = drag.y,
                            triggerDistancePx = threeFingerDistancePx,
                            maxHorizontalToVerticalRatio = 0.6f
                        )
                        if (shouldTrigger) {
                            hasTriggeredInCurrentGesture = true
                            onCaptureRequested()
                        }
                        if (pressedChanges.size != 3) {
                            threeFingerStartCentroid = null
                        }
                    }

                    AppScreenshotGestureMode.DISABLED -> Unit
                }
            }
        }
    }
}

private fun List<PointerInputChange>.toAppScreenshotPointerPositions(): List<AppScreenshotPointerPosition> {
    return map { change ->
        AppScreenshotPointerPosition(
            x = change.position.x,
            y = change.position.y
        )
    }
}

private fun List<PointerInputChange>.centroid(): Offset {
    if (isEmpty()) return Offset.Zero
    val x = sumOf { it.position.x.toDouble() }.toFloat() / size
    val y = sumOf { it.position.y.toDouble() }.toFloat() / size
    return Offset(x, y)
}
