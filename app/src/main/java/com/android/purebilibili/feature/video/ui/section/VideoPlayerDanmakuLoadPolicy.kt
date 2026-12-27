package com.android.purebilibili.feature.video.ui.section

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
internal const val DANMAKU_DURATION_READY_WAIT_MAX_MS = 600L
internal const val DANMAKU_DURATION_READY_WAIT_INTERVAL_MS = 100L

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
internal const val DANMAKU_DURATION_READY_WAIT_MAX_MS = 600L
internal const val DANMAKU_DURATION_READY_WAIT_INTERVAL_MS = 100L

>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
internal const val DANMAKU_DURATION_READY_WAIT_MAX_MS = 600L
internal const val DANMAKU_DURATION_READY_WAIT_INTERVAL_MS = 100L

>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
internal const val DANMAKU_DURATION_READY_WAIT_MAX_MS = 600L
internal const val DANMAKU_DURATION_READY_WAIT_INTERVAL_MS = 100L

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
internal const val DANMAKU_DURATION_READY_WAIT_MAX_MS = 600L
internal const val DANMAKU_DURATION_READY_WAIT_INTERVAL_MS = 100L

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
internal const val DANMAKU_DURATION_READY_WAIT_MAX_MS = 600L
internal const val DANMAKU_DURATION_READY_WAIT_INTERVAL_MS = 100L

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
data class VideoPlayerDanmakuLoadPolicy(
    val shouldEnable: Boolean,
    val shouldLoadImmediately: Boolean,
    val durationHintMs: Long
) {
    val shouldLoad: Boolean get() = shouldLoadImmediately
}

fun resolveVideoPlayerDanmakuLoadPolicy(
    cid: Long,
    danmakuEnabled: Boolean,
    durationHintMs: Long = 0L
): VideoPlayerDanmakuLoadPolicy {
    val canLoad = cid > 0 && danmakuEnabled
    return VideoPlayerDanmakuLoadPolicy(
        shouldEnable = canLoad,
        shouldLoadImmediately = canLoad,
        durationHintMs = durationHintMs.coerceAtLeast(0L)
    )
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
internal fun resolveDanmakuDurationHintMs(
    playerDurationMs: Long,
    metadataDurationMs: Long,
): Long = playerDurationMs.takeIf { it > 0L }
    ?: metadataDurationMs.coerceAtLeast(0L)

internal fun shouldWaitForDanmakuDuration(
    cid: Long,
    danmakuEnabled: Boolean,
    hasCachedData: Boolean,
    durationHintMs: Long,
): Boolean = cid > 0L && danmakuEnabled && !hasCachedData && durationHintMs <= 0L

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
enum class VideoPlayerDanmakuEngineSyncAction {
    Enable,
    KeepCurrent,
    DisableAndClear
}

fun resolveVideoPlayerDanmakuEngineSyncAction(
    danmakuEnabled: Boolean,
    cid: Long
): VideoPlayerDanmakuEngineSyncAction {
    return when {
        !danmakuEnabled -> VideoPlayerDanmakuEngineSyncAction.DisableAndClear
        cid > 0L -> VideoPlayerDanmakuEngineSyncAction.Enable
        // Loading/transition UI can temporarily omit cid; it is not a user toggle.
        else -> VideoPlayerDanmakuEngineSyncAction.KeepCurrent
    }
}

/** Player/view ownership survives temporary lifecycle and return-preview changes. */
internal fun shouldKeepVideoPlayerDanmakuHost(
    danmakuHostActive: Boolean,
    isPortraitFullscreen: Boolean,
): Boolean = danmakuHostActive && !isPortraitFullscreen

/**
 * Navigation keeps the outgoing detail entry composed during its transition. Both entries share
 * the singleton DanmakuManager, so only the foreground detail host may bind/load the engine.
 */
fun shouldRunVideoPlayerDanmakuHostEffects(
    danmakuHostActive: Boolean,
    hostLifecycleStarted: Boolean,
    isPortraitFullscreen: Boolean = false,
): Boolean = danmakuHostActive && hostLifecycleStarted && !isPortraitFullscreen
