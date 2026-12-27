package com.android.purebilibili.feature.download

import android.content.pm.ActivityInfo
import androidx.media3.common.Player
import com.android.purebilibili.core.store.FullscreenMode
import com.android.purebilibili.core.util.AppDisplayContext
import com.android.purebilibili.core.util.shouldUsePhonePlayerOrientation
import com.android.purebilibili.feature.video.screen.resolvePhoneFullscreenEnterOrientation

internal enum class OfflineRequestedOrientationMode {
    Unspecified,
    SensorLandscape,
    Portrait,
    KeepCurrent,
}

internal fun resolveOfflineRequestedOrientationMode(
    isFullscreen: Boolean,
    usesInWindowFullscreen: Boolean,
    isPhonePlayerOrientation: Boolean = true,
    fullscreenMode: FullscreenMode = FullscreenMode.AUTO,
    isVerticalVideo: Boolean = false,
    isInMultiWindowMode: Boolean = false,
    appOrientationPolicy: com.android.purebilibili.core.store.AppOrientationPolicy =
        com.android.purebilibili.core.store.AppOrientationPolicy.AUTO,
): OfflineRequestedOrientationMode = when {
    usesInWindowFullscreen -> OfflineRequestedOrientationMode.Unspecified
    appOrientationPolicy == com.android.purebilibili.core.store.AppOrientationPolicy.LOCK_LANDSCAPE -> when {
        isInMultiWindowMode -> OfflineRequestedOrientationMode.Unspecified
        isFullscreen && fullscreenMode == FullscreenMode.VERTICAL -> OfflineRequestedOrientationMode.Portrait
        else -> OfflineRequestedOrientationMode.SensorLandscape
    }
    appOrientationPolicy == com.android.purebilibili.core.store.AppOrientationPolicy.FOLLOW_SYSTEM -> when {
        isInMultiWindowMode || !isFullscreen -> OfflineRequestedOrientationMode.Unspecified
        else -> when (resolvePhoneFullscreenEnterOrientation(fullscreenMode, isVerticalVideo)) {
            ActivityInfo.SCREEN_ORIENTATION_PORTRAIT -> OfflineRequestedOrientationMode.Unspecified
            null -> OfflineRequestedOrientationMode.KeepCurrent
            else -> OfflineRequestedOrientationMode.SensorLandscape
        }
    }
    !isPhonePlayerOrientation -> when {
        isInMultiWindowMode || !isFullscreen -> OfflineRequestedOrientationMode.Unspecified
        else -> when (resolvePhoneFullscreenEnterOrientation(fullscreenMode, isVerticalVideo = false)) {
            ActivityInfo.SCREEN_ORIENTATION_PORTRAIT -> OfflineRequestedOrientationMode.Portrait
            null -> OfflineRequestedOrientationMode.KeepCurrent
            else -> OfflineRequestedOrientationMode.SensorLandscape
        }
    }
    !isFullscreen -> OfflineRequestedOrientationMode.Portrait
    else -> when (resolvePhoneFullscreenEnterOrientation(fullscreenMode, isVerticalVideo)) {
        ActivityInfo.SCREEN_ORIENTATION_PORTRAIT -> OfflineRequestedOrientationMode.Portrait
        null -> OfflineRequestedOrientationMode.KeepCurrent
        else -> OfflineRequestedOrientationMode.SensorLandscape
    }
}

internal fun resolveOfflineRequestedOrientationMode(
    isFullscreen: Boolean,
    displayContext: AppDisplayContext,
    fullscreenMode: FullscreenMode,
    isVerticalVideo: Boolean,
    isInMultiWindowMode: Boolean = displayContext.isInMultiWindowMode,
    appOrientationPolicy: com.android.purebilibili.core.store.AppOrientationPolicy =
        com.android.purebilibili.core.store.AppOrientationPolicy.AUTO,
): OfflineRequestedOrientationMode = resolveOfflineRequestedOrientationMode(
    isFullscreen = isFullscreen,
    usesInWindowFullscreen = displayContext.usesInWindowFullscreen,
    isPhonePlayerOrientation = shouldUsePhonePlayerOrientation(displayContext),
    fullscreenMode = fullscreenMode,
    isVerticalVideo = isVerticalVideo,
    isInMultiWindowMode = isInMultiWindowMode,
    appOrientationPolicy = appOrientationPolicy,
)

internal fun shouldResumePlaybackAfterOfflineSeek(
    playbackState: Int,
    wasPlayingBeforeSeek: Boolean,
    targetPositionMs: Long,
    durationMs: Long
): Boolean {
    if (targetPositionMs < 0L) return false
    val cappedDurationMs = durationMs.coerceAtLeast(0L)
    return wasPlayingBeforeSeek || (
        playbackState == Player.STATE_ENDED &&
            (cappedDurationMs <= 0L || targetPositionMs < cappedDurationMs)
        )
}

internal fun resolveOfflinePersistedPlaybackPosition(
    currentPositionMs: Long,
    durationMs: Long
): Long {
    val safeCurrent = currentPositionMs.coerceAtLeast(0L)
    val safeDuration = durationMs.coerceAtLeast(0L)
    if (safeDuration > 0L && safeCurrent >= safeDuration - 1_500L) {
        return 0L
    }
    return safeCurrent
}

internal fun shouldShowOfflineDanmakuControl(
    localSegmentCount: Int,
    isAudioOnly: Boolean
): Boolean = localSegmentCount > 0 && !isAudioOnly

internal fun shouldShowOfflineDanmakuLayer(
    localSegmentCount: Int,
    isAudioOnly: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    danmakuEnabled: Boolean
): Boolean {
    return danmakuEnabled && shouldShowOfflineDanmakuControl(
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
    danmakuEnabled: Boolean,
    inPip: Boolean = false,
    hideInPip: Boolean = false,
): Boolean {
    return danmakuEnabled && !(inPip && hideInPip) && shouldShowOfflineDanmakuControl(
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
        localSegmentCount = localSegmentCount,
        isAudioOnly = isAudioOnly
    )
}
