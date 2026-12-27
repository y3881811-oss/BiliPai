package com.android.purebilibili.feature.video.player

import com.android.purebilibili.R
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PlaybackServicePolicyTest {

    @Test
    fun `notification media control should promote foreground before handling playback`() {
        assertTrue(
            shouldRefreshPlaybackServiceForeground(
                action = PlaybackService.ACTION_MEDIA_CONTROL,
                isForegroundStarted = true
            )
        )
    }

    @Test
    fun `foreground service should refresh promotion even when already started`() {
        assertTrue(
            shouldRefreshPlaybackServiceForeground(
                action = PlaybackService.ACTION_START_FOREGROUND,
                isForegroundStarted = true
            )
        )
    }

    @Test
    fun `stop command should not stop service when newer start exists`() {
        assertFalse(
            shouldStopPlaybackServiceForStartId(
                stopActionStartId = 4,
                latestHandledStartId = 5
            )
        )
    }

    @Test
    fun `fallback foreground notification required when primary notification is null`() {
        assertTrue(shouldStartForegroundWithFallback(primaryNotification = null))
    }

    @Test
    fun `fallback foreground notification not required when primary notification exists`() {
        val placeholder = Any()
        assertFalse(shouldStartForegroundWithFallback(primaryNotification = placeholder))
    }

    @Test
    fun `fallback notification icon should follow selected app icon`() {
        assertEquals(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            R.mipmap.ic_launcher_3d,
            resolvePlaybackServiceFallbackIconRes("icon_3d")
        )
        assertEquals(
            R.mipmap.ic_launcher_blue_snow_maid_monochrome,
            resolvePlaybackServiceFallbackIconRes("unknown")
        )
    }
<<<<<<< HEAD
=======
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            R.drawable.ic_notif_play_window,
            resolvePlaybackServiceFallbackIconRes("icon_3d")
        )
        assertEquals(
            R.drawable.ic_notif_blue_snow_maid,
            resolvePlaybackServiceFallbackIconRes("unknown")
        )
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    @Test
    fun `service loss restores only ongoing local playback with a pending request`() {
        fun restore(requested: Boolean = true, active: Boolean = true, remote: Boolean = false,
                    playing: Boolean = true, state: Int = androidx.media3.common.Player.STATE_READY) =
            shouldRestorePlaybackService(requested, active, remote, playing, state)

        assertTrue(restore())
        assertTrue(restore(state = androidx.media3.common.Player.STATE_BUFFERING))
        assertFalse(restore(requested = false))
        assertFalse(restore(active = false))
        assertFalse(restore(remote = true))
        assertFalse(restore(playing = false))
        assertFalse(restore(state = androidx.media3.common.Player.STATE_ENDED))
        assertFalse(restore(state = androidx.media3.common.Player.STATE_IDLE))
    }

    @Test
    fun `media3 self-intent does not kill an active or requested foreground playback service`() {
        assertEquals(
            PlaybackServiceSelfIntentAction.IGNORE_ALREADY_FOREGROUND,
            resolvePlaybackServiceSelfIntentAction(
                action = null,
                hasMedia3SelfIntentUid = true,
                isForegroundStarted = true,
                playbackServiceRequested = true,
            )
        )
        assertEquals(
            PlaybackServiceSelfIntentAction.PROMOTE_ACTIVE_PLAYBACK,
            resolvePlaybackServiceSelfIntentAction(
                action = null,
                hasMedia3SelfIntentUid = true,
                isForegroundStarted = false,
                playbackServiceRequested = true,
            )
        )
        assertEquals(
            PlaybackServiceSelfIntentAction.STOP_STALE_SELF_INTENT,
            resolvePlaybackServiceSelfIntentAction(
                action = null,
                hasMedia3SelfIntentUid = true,
                isForegroundStarted = false,
                playbackServiceRequested = false,
            )
        )
        assertEquals(
            PlaybackServiceSelfIntentAction.DELEGATE_TO_SUPER,
            resolvePlaybackServiceSelfIntentAction(
                action = android.content.Intent.ACTION_MEDIA_BUTTON,
                hasMedia3SelfIntentUid = false,
                isForegroundStarted = false,
                playbackServiceRequested = false,
            )
        )
    }

    @Test
    fun `rapid destroy restore guard caps repeated restarts inside the cooldown window`() {
        val first = resolvePlaybackServiceRestoreAttempt(
            nowMs = 1_000L,
            windowStartMs = 0L,
            attemptsInWindow = 0,
        )
        assertTrue(first.allowRestore)
        assertEquals(1, first.nextAttemptsInWindow)

        val second = resolvePlaybackServiceRestoreAttempt(
            nowMs = 1_030L,
            windowStartMs = first.nextWindowStartMs,
            attemptsInWindow = first.nextAttemptsInWindow,
        )
        assertTrue(second.allowRestore)
        assertEquals(2, second.nextAttemptsInWindow)

        val suppressed = resolvePlaybackServiceRestoreAttempt(
            nowMs = 1_060L,
            windowStartMs = second.nextWindowStartMs,
            attemptsInWindow = second.nextAttemptsInWindow,
        )
        assertFalse(suppressed.allowRestore)
        assertEquals(2, suppressed.nextAttemptsInWindow)

        val afterWindow = resolvePlaybackServiceRestoreAttempt(
            nowMs = 1_000L + PLAYBACK_SERVICE_RESTORE_WINDOW_MS,
            windowStartMs = suppressed.nextWindowStartMs,
            attemptsInWindow = suppressed.nextAttemptsInWindow,
        )
        assertTrue(afterWindow.allowRestore)
        assertEquals(1, afterWindow.nextAttemptsInWindow)
    }

    @Test
    fun `foreground service start debounce still applies after playbackServiceRequested resets`() {
        assertTrue(
            shouldThrottleForegroundServiceStart(
                playbackServiceRequested = false,
                isInBackground = false,
                serviceBound = false,
                forceIfNotBound = false,
                nowMs = 2_000L,
                lastForegroundStartAtMs = 1_500L,
                debounceMs = 1_500L,
            )
        )
        assertFalse(
            shouldThrottleForegroundServiceStart(
                playbackServiceRequested = false,
                isInBackground = false,
                serviceBound = false,
                forceIfNotBound = false,
                nowMs = 3_000L,
                lastForegroundStartAtMs = 1_500L,
                debounceMs = 1_500L,
            )
        )
        assertFalse(
            shouldThrottleForegroundServiceStart(
                playbackServiceRequested = false,
                isInBackground = false,
                serviceBound = false,
                forceIfNotBound = true,
                nowMs = 2_000L,
                lastForegroundStartAtMs = 1_500L,
                debounceMs = 1_500L,
            )
        )
        assertFalse(
            shouldThrottleForegroundServiceStart(
                playbackServiceRequested = false,
                isInBackground = false,
                serviceBound = false,
                forceIfNotBound = false,
                nowMs = 2_000L,
                lastForegroundStartAtMs = 0L,
                debounceMs = 1_500L,
            )
        )
    }

    @Test
    fun `destroy restore delay respects minimum settle window and remaining debounce`() {
        assertEquals(
            1_400L,
            resolvePlaybackServiceRestoreDelayMs(
                nowMs = 1_100L,
                lastForegroundStartAtMs = 1_000L,
                debounceMs = 1_500L,
            )
        )
        assertEquals(
            PLAYBACK_SERVICE_DESTROY_RESTORE_MIN_DELAY_MS,
            resolvePlaybackServiceRestoreDelayMs(
                nowMs = 5_000L,
                lastForegroundStartAtMs = 1_000L,
                debounceMs = 1_500L,
            )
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
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}
