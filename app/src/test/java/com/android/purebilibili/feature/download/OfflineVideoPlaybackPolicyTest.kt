package com.android.purebilibili.feature.download

import androidx.media3.common.Player
import com.android.purebilibili.core.store.FullscreenMode
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class OfflineVideoPlaybackPolicyTest {

    @Test
    fun landscapeNaturalCover_entersAndExitsOfflineFullscreenWithoutRotation() {
        assertEquals(
            OfflineRequestedOrientationMode.Unspecified,
            resolveOfflineRequestedOrientationMode(
                isFullscreen = true,
                usesInWindowFullscreen = true,
            )
        )
        assertEquals(
            OfflineRequestedOrientationMode.Unspecified,
            resolveOfflineRequestedOrientationMode(
                isFullscreen = false,
                usesInWindowFullscreen = true,
            )
        )
    }

    @Test
    fun ordinaryPhone_keepsOfflineFullscreenRotation() {
        assertEquals(
            OfflineRequestedOrientationMode.SensorLandscape,
            resolveOfflineRequestedOrientationMode(
                isFullscreen = true,
                usesInWindowFullscreen = false,
            )
        )
        assertEquals(
            OfflineRequestedOrientationMode.Portrait,
            resolveOfflineRequestedOrientationMode(
                isFullscreen = false,
                usesInWindowFullscreen = false,
            )
        )
    }

    @Test
    fun offlinePhoneFullscreenHonorsOrientationPreference() {
        val cases = listOf(
            Triple(FullscreenMode.AUTO, true, OfflineRequestedOrientationMode.Portrait),
            Triple(FullscreenMode.NONE, false, OfflineRequestedOrientationMode.KeepCurrent),
            Triple(FullscreenMode.VERTICAL, false, OfflineRequestedOrientationMode.Portrait),
            Triple(FullscreenMode.HORIZONTAL, true, OfflineRequestedOrientationMode.SensorLandscape),
        )
        for ((mode, verticalVideo, orientation) in cases) {
            assertEquals(
                orientation,
                resolveOfflineRequestedOrientationMode(
                    isFullscreen = true,
                    usesInWindowFullscreen = false,
                    fullscreenMode = mode,
                    isVerticalVideo = verticalVideo,
                ),
            )
        }
    }

    @Test
    fun tabletOrUnfoldedInner_requestsLandscapeEnterAndUnspecifiedExitOutsideMultiWindow() {
        assertEquals(
            OfflineRequestedOrientationMode.SensorLandscape,
            resolveOfflineRequestedOrientationMode(
                isFullscreen = true,
                usesInWindowFullscreen = false,
                isPhonePlayerOrientation = false,
            )
        )
        assertEquals(
            OfflineRequestedOrientationMode.Unspecified,
            resolveOfflineRequestedOrientationMode(
                isFullscreen = false,
                usesInWindowFullscreen = false,
                isPhonePlayerOrientation = false,
            )
        )
        assertEquals(
            OfflineRequestedOrientationMode.Unspecified,
            resolveOfflineRequestedOrientationMode(
                isFullscreen = true,
                usesInWindowFullscreen = false,
                isPhonePlayerOrientation = false,
                isInMultiWindowMode = true,
            )
        )
    }

    @Test
    fun seekFromEndedState_restartsPlayback() {
        assertTrue(
            shouldResumePlaybackAfterOfflineSeek(
                playbackState = Player.STATE_ENDED,
                wasPlayingBeforeSeek = false,
                targetPositionMs = 15_000L,
                durationMs = 120_000L
            )
        )
    }

    @Test
    fun pausedSeek_keepsPausedWhenPlayerDidNotEnd() {
        assertFalse(
            shouldResumePlaybackAfterOfflineSeek(
                playbackState = Player.STATE_READY,
                wasPlayingBeforeSeek = false,
                targetPositionMs = 15_000L,
                durationMs = 120_000L
            )
        )
    }

    @Test
    fun offlineDanmakuControlRequiresLocalSegmentsAndVideoMode() {
        assertTrue(shouldShowOfflineDanmakuControl(localSegmentCount = 1, isAudioOnly = false))
        assertFalse(shouldShowOfflineDanmakuControl(localSegmentCount = 0, isAudioOnly = false))
        assertFalse(shouldShowOfflineDanmakuControl(localSegmentCount = 1, isAudioOnly = true))
    }

    @Test
    fun offlineDanmakuLayerFollowsUserToggle() {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        assertFalse(shouldShowOfflineDanmakuLayer(2, false, true, inPip = true, hideInPip = true))
        assertTrue(shouldShowOfflineDanmakuLayer(2, false, true, inPip = true, hideInPip = false))
        assertTrue(shouldShowOfflineDanmakuLayer(2, false, true, inPip = false, hideInPip = true))
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        assertFalse(shouldShowOfflineDanmakuLayer(2, false, true, inPip = true, hideInPip = true))
        assertTrue(shouldShowOfflineDanmakuLayer(2, false, true, inPip = true, hideInPip = false))
        assertTrue(shouldShowOfflineDanmakuLayer(2, false, true, inPip = false, hideInPip = true))
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        assertFalse(shouldShowOfflineDanmakuLayer(2, false, true, inPip = true, hideInPip = true))
        assertTrue(shouldShowOfflineDanmakuLayer(2, false, true, inPip = true, hideInPip = false))
        assertTrue(shouldShowOfflineDanmakuLayer(2, false, true, inPip = false, hideInPip = true))
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        assertFalse(shouldShowOfflineDanmakuLayer(2, false, true, inPip = true, hideInPip = true))
        assertTrue(shouldShowOfflineDanmakuLayer(2, false, true, inPip = true, hideInPip = false))
        assertTrue(shouldShowOfflineDanmakuLayer(2, false, true, inPip = false, hideInPip = true))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        assertFalse(shouldShowOfflineDanmakuLayer(2, false, true, inPip = true, hideInPip = true))
        assertTrue(shouldShowOfflineDanmakuLayer(2, false, true, inPip = true, hideInPip = false))
        assertTrue(shouldShowOfflineDanmakuLayer(2, false, true, inPip = false, hideInPip = true))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        assertFalse(shouldShowOfflineDanmakuLayer(2, false, true, inPip = true, hideInPip = true))
        assertTrue(shouldShowOfflineDanmakuLayer(2, false, true, inPip = true, hideInPip = false))
        assertTrue(shouldShowOfflineDanmakuLayer(2, false, true, inPip = false, hideInPip = true))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        assertFalse(shouldShowOfflineDanmakuLayer(2, false, true, inPip = true, hideInPip = true))
        assertTrue(shouldShowOfflineDanmakuLayer(2, false, true, inPip = true, hideInPip = false))
        assertTrue(shouldShowOfflineDanmakuLayer(2, false, true, inPip = false, hideInPip = true))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        assertTrue(
            shouldShowOfflineDanmakuLayer(
                localSegmentCount = 2,
                isAudioOnly = false,
                danmakuEnabled = true
            )
        )
        assertFalse(
            shouldShowOfflineDanmakuLayer(
                localSegmentCount = 2,
                isAudioOnly = false,
                danmakuEnabled = false
            )
        )
    }
}
