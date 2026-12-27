package com.android.purebilibili.feature.video.ui.pager

import android.content.Context
import android.os.SystemClock
import android.view.ViewConfiguration
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculateCentroid
import androidx.compose.foundation.gestures.calculateCentroidSize
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateZoom
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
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
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.LayoutCoordinates
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.ui.unit.dp
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.ui.unit.dp
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.ui.unit.dp
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.ui.unit.dp
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.ui.unit.dp
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.unit.dp
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.media3.common.PlaybackParameters
import androidx.media3.exoplayer.ExoPlayer
import com.android.purebilibili.core.player.SeekTickHapticPolicy
import com.android.purebilibili.core.store.PlayerInteractionSettings
import com.android.purebilibili.core.util.HapticType
import com.android.purebilibili.feature.video.danmaku.DanmakuManager
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.feature.video.ui.gesture.detectPlayerTapGestures
import com.android.purebilibili.feature.video.ui.overlay.FullscreenDoubleTapAction
import com.android.purebilibili.feature.video.ui.overlay.resolveFullscreenDoubleTapAction
import com.android.purebilibili.feature.video.ui.section.isPlayerViewportZoomed
import com.android.purebilibili.feature.video.ui.section.resolveHorizontalSeekDeltaMs
import com.android.purebilibili.feature.video.ui.section.resolveLongPressPlaybackParameters
import com.android.purebilibili.feature.video.ui.section.resolvePlayerPinchPan
import com.android.purebilibili.feature.video.ui.section.resolveRelativeSeekTargetPosition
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
import com.android.purebilibili.feature.video.ui.gesture.detectEdgeSafeHorizontalDragGestures
import com.android.purebilibili.feature.video.ui.gesture.detectPlayerTapGestures
import com.android.purebilibili.feature.video.ui.overlay.FullscreenDoubleTapAction
import com.android.purebilibili.feature.video.ui.overlay.resolveFullscreenDoubleTapAction
import com.android.purebilibili.feature.video.ui.section.FULLSCREEN_PLAYER_BOTTOM_GESTURE_EXCLUSION_DP
import com.android.purebilibili.feature.video.ui.section.FULLSCREEN_PLAYER_EDGE_GESTURE_EXCLUSION_DP
import com.android.purebilibili.feature.video.ui.section.applyPlayerPinchRubberBandScale
import com.android.purebilibili.feature.video.ui.section.isPlayerViewportZoomed
import com.android.purebilibili.feature.video.ui.section.resolveFillZoomScale
import com.android.purebilibili.feature.video.ui.section.resolveHorizontalSeekDeltaMs
import com.android.purebilibili.feature.video.ui.section.resolveLongPressPlaybackParameters
import com.android.purebilibili.feature.video.ui.section.resolvePinchZoomReleaseScale
import com.android.purebilibili.feature.video.ui.section.resolvePlayerPinchPan
import com.android.purebilibili.feature.video.ui.section.resolveRelativeSeekTargetPosition
import com.android.purebilibili.feature.video.ui.section.shouldCommitGestureSeek
import com.android.purebilibili.feature.video.ui.section.shouldIgnoreVideoPlayerDragStart
import com.android.purebilibili.feature.video.ui.section.shouldIgnoreVideoPlayerHorizontalEdgeDragStart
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
import com.android.purebilibili.feature.video.usecase.seekPlayerFromUserAction
import com.android.purebilibili.feature.video.usecase.togglePlayerPlaybackFromUserAction
import kotlin.math.abs

internal data class PortraitPageGestureCallbacks(
    val getScale: () -> Float,
    val setScale: (Float) -> Unit,
    val getPanX: () -> Float,
    val setPanX: (Float) -> Unit,
    val getPanY: () -> Float,
    val setPanY: (Float) -> Unit,
    val isLongPressing: () -> Boolean,
    val onCancelLongPress: () -> Unit,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val onStartLongPress: (origin: PlaybackParameters, applied: PlaybackParameters) -> Unit,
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
    val onStartLongPress: (origin: PlaybackParameters, applied: PlaybackParameters, startOffset: Offset) -> Unit,
    val onLongPressDrag: (
        position: Offset,
        delta: Offset,
        containerWidthPx: Float,
        containerHeightPx: Float,
    ) -> Unit = { _, _, _, _ -> },
    val onZoomSnappedToFill: () -> Unit = {},
    val onCancelZoomSettle: () -> Unit = {},
    val onAnimateZoomRelease: ((targetScale: Float, targetPanX: Float, targetPanY: Float) -> Unit)? = null,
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
    val onToggleOverlay: (Boolean) -> Unit,
    val onExitCleanScreen: () -> Unit,
    val onSeekCommitted: (Long) -> Unit,
    val onSeekFeedback: (deltaSeconds: Int) -> Unit,
    val isSeekGestureActive: () -> Boolean,
    val setSeekGestureActive: (Boolean) -> Unit,
    val getSeekStartPosition: () -> Long,
    val setSeekStartPosition: (Long) -> Unit,
    val getSeekTargetPosition: () -> Long,
    val setSeekTargetPosition: (Long) -> Unit,
    val triggerSeekHaptic: (HapticType) -> Unit,
    val triggerLockHaptic: (HapticType) -> Unit,
)

/**
 * 竖屏单页手势集合：双指缩放与平移、单击/双击/长按倍速、以及横滑调进度。
 * 所有易变状态通过 [State] 读取，保持 pointerInput 协程稳定不因控栏显隐重建。
 */
internal fun Modifier.portraitPageGestures(
    context: Context,
    bvid: String,
    exoPlayer: ExoPlayer,
    danmakuManager: DanmakuManager,
    danmakuTapCoordinates: State<LayoutCoordinates?>,
    isCurrentPage: Boolean,
    playerGesturesEnabled: Boolean,
    seekGestureHapticPolicy: SeekTickHapticPolicy,
    overlayVisibleState: State<Boolean>,
    cleanScreenState: State<Boolean>,
    danmakuEnabledState: State<Boolean>,
    doubleTapSeekEnabledState: State<Boolean>,
    seekForwardSecondsState: State<Int>,
    seekBackwardSecondsState: State<Int>,
    longPressSpeedState: State<Float>,
    currentAudioQualityState: State<Int>,
    progressDurationState: State<Long>,
    playerInteractionSettingsState: State<PlayerInteractionSettings>,
    callbacks: PortraitPageGestureCallbacks,
): Modifier = this
    .pointerInput(isCurrentPage, bvid, playerGesturesEnabled) {
        if (!isCurrentPage || !playerGesturesEnabled) return@pointerInput
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD

        awaitEachGesture {
            awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
            var observedMultiTouch = false
            var multiTouchEnded = false
            var transformActive = false
            var pinchActive = false
            var totalZoom = 1f
            var totalPan = Offset.Zero
            val touchSlop = viewConfiguration.touchSlop

            while (true) {
                val event = awaitPointerEvent(PointerEventPass.Initial)
                val pressedCount = event.changes.count { it.pressed }
                if (pressedCount >= 2 || observedMultiTouch) event.changes.forEach { it.consume() }
                if (pressedCount == 0) break
                if (pressedCount < 2) {
                    multiTouchEnded = observedMultiTouch
                    continue
                }
                if (multiTouchEnded) continue

                if (!observedMultiTouch) {
                    observedMultiTouch = true
                    if (callbacks.isLongPressing()) callbacks.onCancelLongPress()
                    continue
                }

                val pan = event.calculatePan()
                val zoom = event.calculateZoom()
                totalPan += pan
                val wasPinching = pinchActive
                if (!pinchActive) {
                    totalZoom *= zoom
                    pinchActive = abs(1f - totalZoom) * event.calculateCentroidSize(useCurrent = false) >= touchSlop
                }
                val oldScale = callbacks.getScale()
                val panDelta = if (transformActive) pan else totalPan
                if (!transformActive) {
                    if (!pinchActive && !(isPlayerViewportZoomed(oldScale) && totalPan.getDistance() >= touchSlop)) continue
                    transformActive = true
                    callbacks.onToggleOverlay(false)
                }
                val zoomFactor = when {
                    wasPinching -> zoom
                    pinchActive -> totalZoom
                    else -> 1f
                }
                if (zoomFactor == 1f && panDelta == Offset.Zero) continue
                val updatedScale = (oldScale * zoomFactor).coerceIn(1f, 5f)
                val (nextX, nextY) = resolvePlayerPinchPan(
                    currentPan = Offset(callbacks.getPanX(), callbacks.getPanY()),
                    previousCentroid = event.calculateCentroid() - panDelta,
                    pan = panDelta,
                    oldScale = oldScale,
                    newScale = updatedScale,
                    viewportSize = size,
                )
                callbacks.setScale(updatedScale)
                callbacks.setPanX(nextX)
                callbacks.setPanY(nextY)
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
        try {
            awaitEachGesture {
                awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
                var observedMultiTouch = false
                var multiTouchEnded = false
                var blockedByThreeOrMorePointers = false
                var transformActive = false
                var pinchActive = false
                var totalZoom = 1f
                var totalPan = Offset.Zero
                val touchSlop = viewConfiguration.touchSlop

                while (true) {
                    val event = awaitPointerEvent(PointerEventPass.Initial)
                    val pressedCount = event.changes.count { it.pressed }
                    // 3 指及以上留给系统/应用内三指截屏等手势，不误触发双指缩放。
                    if (pressedCount >= 3 && !transformActive) {
                        blockedByThreeOrMorePointers = true
                        observedMultiTouch = false
                        continue
                    }
                    if (blockedByThreeOrMorePointers) {
                        if (pressedCount == 0) break
                        continue
                    }
                    if (pressedCount == 2 || observedMultiTouch) event.changes.forEach { it.consume() }
                    if (pressedCount == 0) break
                    if (pressedCount != 2) {
                        multiTouchEnded = observedMultiTouch
                        continue
                    }
                    if (multiTouchEnded) continue

                    if (!observedMultiTouch) {
                        observedMultiTouch = true
                        if (callbacks.isLongPressing()) callbacks.onCancelLongPress()
                        continue
                    }

                    val pan = event.calculatePan()
                    val zoom = event.calculateZoom()
                    totalPan += pan
                    val wasPinching = pinchActive
                    if (!pinchActive) {
                        totalZoom *= zoom
                        pinchActive = abs(1f - totalZoom) * event.calculateCentroidSize(useCurrent = false) >= touchSlop
                    }
                    val oldScale = callbacks.getScale()
                    val panDelta = if (transformActive) pan else totalPan
                    if (!transformActive) {
                        if (!pinchActive && !(isPlayerViewportZoomed(oldScale) && totalPan.getDistance() >= touchSlop)) continue
                        transformActive = true
                        callbacks.onCancelZoomSettle()
                        callbacks.onToggleOverlay(false)
                    }
                    val zoomFactor = when {
                        wasPinching -> zoom
                        pinchActive -> totalZoom
                        else -> 1f
                    }
                    if (zoomFactor == 1f && panDelta == Offset.Zero) continue
                    val updatedScale = applyPlayerPinchRubberBandScale(oldScale, zoomFactor)
                    val (nextX, nextY) = resolvePlayerPinchPan(
                        currentPan = Offset(callbacks.getPanX(), callbacks.getPanY()),
                        previousCentroid = event.calculateCentroid() - panDelta,
                        pan = panDelta,
                        oldScale = oldScale,
                        newScale = updatedScale,
                        viewportSize = size,
                    )
                    callbacks.setScale(updatedScale)
                    callbacks.setPanX(nextX)
                    callbacks.setPanY(nextY)
                }

                if (pinchActive) {
                    val videoSize = exoPlayer.videoSize
                    val fillScale = resolveFillZoomScale(
                        containerWidth = size.width,
                        containerHeight = size.height,
                        videoWidth = videoSize.width,
                        videoHeight = videoSize.height,
                    )
                    val releaseResult = resolvePinchZoomReleaseScale(
                        currentScale = callbacks.getScale(),
                        fillScale = fillScale,
                        snapEnabled = playerInteractionSettingsState.value.pinchZoomSnapAndBadgeEnabled,
                    )
                    val targetScale = releaseResult.scale.coerceIn(1f, 5f)
                    val (targetPanX, targetPanY) = if (releaseResult.resetPan) {
                        0f to 0f
                    } else {
                        resolvePortraitZoomedPan(
                            currentPanX = callbacks.getPanX(),
                            currentPanY = callbacks.getPanY(),
                            deltaX = 0f,
                            deltaY = 0f,
                            scale = targetScale,
                            containerWidth = size.width.toFloat(),
                            containerHeight = size.height.toFloat(),
                        )
                    }
                    val animateRelease = callbacks.onAnimateZoomRelease
                    if (animateRelease != null && (
                            abs(callbacks.getScale() - targetScale) > 0.001f ||
                                abs(callbacks.getPanX() - targetPanX) > 0.5f ||
                                abs(callbacks.getPanY() - targetPanY) > 0.5f
                        )
                    ) {
                        animateRelease(targetScale, targetPanX, targetPanY)
                    } else {
                        callbacks.setScale(targetScale)
                        callbacks.setPanX(targetPanX)
                        callbacks.setPanY(targetPanY)
                    }
                    if (releaseResult.snappedToFill) {
                        callbacks.onZoomSnappedToFill()
                    }
                }
            }
        } finally {
            val currentScale = callbacks.getScale()
            if (currentScale < 1f || currentScale > 5f) {
                val clampedScale = currentScale.coerceIn(1f, 5f)
                callbacks.setScale(clampedScale)
                if (clampedScale <= 1f) {
                    callbacks.setPanX(0f)
                    callbacks.setPanY(0f)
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
            }
        }
    }
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            }
        }
    }
    .pointerInput(bvid, exoPlayer, isCurrentPage, playerGesturesEnabled) {
        if (!isCurrentPage || !playerGesturesEnabled) return@pointerInput
        var totalDragDistanceX = 0f
        try {
            detectEdgeSafeHorizontalDragGestures(
                shouldIgnoreStart = { downOffset ->
                    if (callbacks.isLongPressing()) return@detectEdgeSafeHorizontalDragGestures true
                    val horizontalEdgePx = FULLSCREEN_PLAYER_EDGE_GESTURE_EXCLUSION_DP.dp.toPx()
                    val topEdgePx = FULLSCREEN_PLAYER_EDGE_GESTURE_EXCLUSION_DP.dp.toPx()
                    val bottomEdgePx = if (overlayVisibleState.value && !cleanScreenState.value) {
                        140.dp.toPx()
                    } else {
                        FULLSCREEN_PLAYER_BOTTOM_GESTURE_EXCLUSION_DP.dp.toPx()
                    }
                    shouldIgnoreVideoPlayerHorizontalEdgeDragStart(
                        offsetX = downOffset.x,
                        containerWidthPx = size.width.toFloat(),
                        isFullscreen = true,
                        edgeGestureExclusionPx = horizontalEdgePx,
                    ) || shouldIgnoreVideoPlayerDragStart(
                        offsetY = downOffset.y,
                        containerHeightPx = size.height.toFloat(),
                        topGestureExclusionPx = topEdgePx,
                        bottomGestureExclusionPx = bottomEdgePx,
                    )
                },
                onDragStart = {
                    callbacks.setSeekGestureActive(false)
                    totalDragDistanceX = 0f
                    if (callbacks.isLongPressing()) return@detectEdgeSafeHorizontalDragGestures
                    val duration = progressDurationState.value
                    if (
                        isCurrentPage &&
                        playerGesturesEnabled &&
                        duration > 0L &&
                        size.width > 0
                    ) {
                        val startPos = exoPlayer.currentPosition.coerceIn(0L, duration)
                        callbacks.setSeekStartPosition(startPos)
                        callbacks.setSeekTargetPosition(startPos)
                        callbacks.setSeekGestureActive(true)
                        if (seekGestureHapticPolicy.start(startPos, duration, SystemClock.uptimeMillis())) {
                            callbacks.triggerSeekHaptic(HapticType.LIGHT)
                        }
                    }
                },
                onDragEnd = {
                    try {
                        if (isCurrentPage && callbacks.isSeekGestureActive()) {
                            val targetPos = callbacks.getSeekTargetPosition()
                            if (shouldCommitGestureSeek(callbacks.getSeekStartPosition(), targetPos)) {
                                seekPlayerFromUserAction(exoPlayer, targetPos)
                                danmakuManager.seekTo(targetPos)
                                callbacks.onSeekCommitted(targetPos)
                            }
                        }
                    } finally {
                        callbacks.setSeekGestureActive(false)
                        totalDragDistanceX = 0f
                        seekGestureHapticPolicy.finish()
                    }
                },
                onDragCancel = {
                    callbacks.setSeekGestureActive(false)
                    totalDragDistanceX = 0f
                    seekGestureHapticPolicy.finish()
                },
                onHorizontalDrag = { _, dragAmount ->
                    if (callbacks.isLongPressing()) {
                        if (callbacks.isSeekGestureActive()) {
                            callbacks.setSeekGestureActive(false)
                            totalDragDistanceX = 0f
                            seekGestureHapticPolicy.finish()
                        }
                        return@detectEdgeSafeHorizontalDragGestures
                    }
                    val duration = progressDurationState.value
                    val interactionSettings = playerInteractionSettingsState.value
                    if (isCurrentPage && callbacks.isSeekGestureActive() && duration > 0L) {
                        totalDragDistanceX += dragAmount
                        val seekDelta = resolveHorizontalSeekDeltaMs(
                            totalDragDistanceX = totalDragDistanceX,
                            containerWidthPx = size.width.toFloat(),
                            gestureSensitivity = interactionSettings.gestureSensitivity,
                            durationMs = duration,
                            fixedSeekEnabled = interactionSettings.fullscreenSwipeSeekEnabled,
                            fixedSeekSeconds = interactionSettings.swipeSeekSeconds,
                        )
                        if (seekDelta != null) {
                            val targetPos = (callbacks.getSeekStartPosition() + seekDelta).coerceIn(0L, duration)
                            callbacks.setSeekTargetPosition(targetPos)
                        }
                        if (seekGestureHapticPolicy.update(callbacks.getSeekTargetPosition(), SystemClock.uptimeMillis())) {
                            callbacks.triggerSeekHaptic(HapticType.GESTURE_STEP)
                        }
                    }
                },
            )
        } finally {
            callbacks.setSeekGestureActive(false)
            seekGestureHapticPolicy.finish()
        }
    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    .pointerInput(isCurrentPage, playerGesturesEnabled, danmakuManager) {
        if (!isCurrentPage || !playerGesturesEnabled) return@pointerInput
        detectPlayerTapGestures(
            doubleTapSlopPx = ViewConfiguration.get(context).scaledDoubleTapSlop.toFloat(),
            captureSingleTap = { offset ->
                if (playerGesturesEnabled && isCurrentPage && danmakuEnabledState.value && !cleanScreenState.value &&
                    !isPlayerViewportZoomed(callbacks.getScale())
                ) danmakuManager.captureTap(danmakuTapCoordinates.value, offset) else null
            },
            onPressEnd = {
                if (callbacks.isLongPressing()) {
                    callbacks.onCancelLongPress()
                }
            },
            onTap = {
                if (!playerGesturesEnabled || !isCurrentPage) return@detectPlayerTapGestures
                if (cleanScreenState.value) {
                    callbacks.onExitCleanScreen()
                } else {
                    callbacks.onToggleOverlay(
                        resolvePortraitOverlayVisibilityAfterTap(overlayVisibleState.value)
                    )
                }
            },
            onDoubleTap = { offset ->
                if (!playerGesturesEnabled || !isCurrentPage) {
                    return@detectPlayerTapGestures
                }
                val screenWidth = size.width.toFloat()
                val relativeX = if (screenWidth > 0f) offset.x / screenWidth else 0.5f
                when (
                    resolveFullscreenDoubleTapAction(
                        relativeX = relativeX,
                        doubleTapSeekEnabled = doubleTapSeekEnabledState.value,
                        playWhenReady = exoPlayer.playWhenReady,
                        isPlaying = exoPlayer.isPlaying,
                        playbackState = exoPlayer.playbackState,
                    )
                ) {
                    FullscreenDoubleTapAction.SeekBackward -> {
                        callbacks.triggerSeekHaptic(HapticType.LIGHT)
                        val backwardSeconds = seekBackwardSecondsState.value
                        val newPos = resolveRelativeSeekTargetPosition(
                            currentPositionMs = exoPlayer.currentPosition,
                            deltaMs = -(backwardSeconds * 1000L),
                            durationMs = exoPlayer.duration,
                        )
                        seekPlayerFromUserAction(exoPlayer, newPos)
                        danmakuManager.seekTo(newPos)
                        callbacks.onSeekCommitted(newPos)
                        callbacks.onSeekFeedback(-backwardSeconds)
                    }
                    FullscreenDoubleTapAction.SeekForward -> {
                        callbacks.triggerSeekHaptic(HapticType.LIGHT)
                        val forwardSeconds = seekForwardSecondsState.value
                        val newPos = resolveRelativeSeekTargetPosition(
                            currentPositionMs = exoPlayer.currentPosition,
                            deltaMs = forwardSeconds * 1000L,
                            durationMs = exoPlayer.duration,
                        )
                        seekPlayerFromUserAction(exoPlayer, newPos)
                        danmakuManager.seekTo(newPos)
                        callbacks.onSeekCommitted(newPos)
                        callbacks.onSeekFeedback(forwardSeconds)
                    }
                    FullscreenDoubleTapAction.TogglePlayPause -> {
                        callbacks.triggerLockHaptic(HapticType.LIGHT)
                        togglePlayerPlaybackFromUserAction(exoPlayer)
                    }
                }
            },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            onLongPress = {
=======
            onLongPress = { offset ->
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            onLongPress = { offset ->
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            onLongPress = { offset ->
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            onLongPress = { offset ->
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            onLongPress = { offset ->
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            onLongPress = { offset ->
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                if (!playerGesturesEnabled || !isCurrentPage) return@detectPlayerTapGestures
                val origin = exoPlayer.playbackParameters
                val applied = resolveLongPressPlaybackParameters(
                    requestedSpeed = longPressSpeedState.value,
                    currentAudioQuality = currentAudioQualityState.value,
                )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                callbacks.onStartLongPress(origin, applied)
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
                callbacks.onStartLongPress(origin, applied, offset)
            },
            onLongPressDrag = { position, delta ->
                if (!playerGesturesEnabled || !isCurrentPage || !callbacks.isLongPressing()) {
                    return@detectPlayerTapGestures
                }
                if (delta.x != 0f || delta.y != 0f) {
                    callbacks.onLongPressDrag(
                        position,
                        delta,
                        size.width.toFloat(),
                        size.height.toFloat(),
                    )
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
            },
        )
    }
    .pointerInput(bvid, exoPlayer, isCurrentPage, playerGesturesEnabled) {
        if (!isCurrentPage || !playerGesturesEnabled) return@pointerInput
        var totalDragDistanceX = 0f
        try {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            detectHorizontalDragGestures(
                onDragStart = {
                    callbacks.setSeekGestureActive(false)
                    totalDragDistanceX = 0f
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
            detectEdgeSafeHorizontalDragGestures(
                shouldIgnoreStart = { downOffset ->
                    if (callbacks.isLongPressing()) return@detectEdgeSafeHorizontalDragGestures true
                    val horizontalEdgePx = FULLSCREEN_PLAYER_EDGE_GESTURE_EXCLUSION_DP.dp.toPx()
                    val topEdgePx = FULLSCREEN_PLAYER_EDGE_GESTURE_EXCLUSION_DP.dp.toPx()
                    val bottomEdgePx = if (overlayVisibleState.value && !cleanScreenState.value) {
                        140.dp.toPx()
                    } else {
                        FULLSCREEN_PLAYER_BOTTOM_GESTURE_EXCLUSION_DP.dp.toPx()
                    }
                    shouldIgnoreVideoPlayerHorizontalEdgeDragStart(
                        offsetX = downOffset.x,
                        containerWidthPx = size.width.toFloat(),
                        isFullscreen = true,
                        edgeGestureExclusionPx = horizontalEdgePx,
                    ) || shouldIgnoreVideoPlayerDragStart(
                        offsetY = downOffset.y,
                        containerHeightPx = size.height.toFloat(),
                        topGestureExclusionPx = topEdgePx,
                        bottomGestureExclusionPx = bottomEdgePx,
                    )
                },
                onDragStart = {
                    callbacks.setSeekGestureActive(false)
                    totalDragDistanceX = 0f
                    if (callbacks.isLongPressing()) return@detectEdgeSafeHorizontalDragGestures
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
                    val duration = progressDurationState.value
                    if (
                        isCurrentPage &&
                        playerGesturesEnabled &&
                        duration > 0L &&
                        size.width > 0
                    ) {
                        val startPos = exoPlayer.currentPosition.coerceIn(0L, duration)
                        callbacks.setSeekStartPosition(startPos)
                        callbacks.setSeekTargetPosition(startPos)
                        callbacks.setSeekGestureActive(true)
                        if (seekGestureHapticPolicy.start(startPos, duration, SystemClock.uptimeMillis())) {
                            callbacks.triggerSeekHaptic(HapticType.LIGHT)
                        }
                    }
                },
                onDragEnd = {
                    try {
                        if (isCurrentPage && callbacks.isSeekGestureActive()) {
                            val targetPos = callbacks.getSeekTargetPosition()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            seekPlayerFromUserAction(exoPlayer, targetPos)
                            danmakuManager.seekTo(targetPos)
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
                            if (shouldCommitGestureSeek(callbacks.getSeekStartPosition(), targetPos)) {
                                seekPlayerFromUserAction(exoPlayer, targetPos)
                                danmakuManager.seekTo(targetPos)
                            }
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
                        }
                    } finally {
                        callbacks.setSeekGestureActive(false)
                        totalDragDistanceX = 0f
                        seekGestureHapticPolicy.finish()
                    }
                },
                onDragCancel = {
                    callbacks.setSeekGestureActive(false)
                    totalDragDistanceX = 0f
                    seekGestureHapticPolicy.finish()
                },
                onHorizontalDrag = { _, dragAmount ->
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
                    if (callbacks.isLongPressing()) {
                        if (callbacks.isSeekGestureActive()) {
                            callbacks.setSeekGestureActive(false)
                            totalDragDistanceX = 0f
                            seekGestureHapticPolicy.finish()
                        }
                        return@detectEdgeSafeHorizontalDragGestures
                    }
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
                    val duration = progressDurationState.value
                    val interactionSettings = playerInteractionSettingsState.value
                    if (isCurrentPage && callbacks.isSeekGestureActive() && duration > 0L) {
                        totalDragDistanceX += dragAmount
                        val seekDelta = resolveHorizontalSeekDeltaMs(
                            totalDragDistanceX = totalDragDistanceX,
                            containerWidthPx = size.width.toFloat(),
                            gestureSensitivity = interactionSettings.gestureSensitivity,
                            durationMs = duration,
                            fixedSeekEnabled = interactionSettings.fullscreenSwipeSeekEnabled,
                            fixedSeekSeconds = interactionSettings.swipeSeekSeconds,
                        )
                        if (seekDelta != null) {
                            val targetPos = (callbacks.getSeekStartPosition() + seekDelta).coerceIn(0L, duration)
                            callbacks.setSeekTargetPosition(targetPos)
                        }
                        if (seekGestureHapticPolicy.update(callbacks.getSeekTargetPosition(), SystemClock.uptimeMillis())) {
                            callbacks.triggerSeekHaptic(HapticType.GESTURE_STEP)
                        }
                    }
                },
            )
        } finally {
            callbacks.setSeekGestureActive(false)
            seekGestureHapticPolicy.finish()
        }
    }
=======
            },
        )
    }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            },
        )
    }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
