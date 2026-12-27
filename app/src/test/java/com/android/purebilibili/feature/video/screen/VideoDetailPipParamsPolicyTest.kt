package com.android.purebilibili.feature.video.screen

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class VideoDetailPipParamsPolicyTest {

    @Test
    fun `never updates pip params when system pip mode is disabled`() {
        assertFalse(
            shouldApplyPipParamsUpdate(
                pipModeEnabled = false,
                modeChanged = true,
                boundsChanged = true,
                elapsedSinceLastUpdateMs = 10_000L
            )
        )
    }

    @Test
    fun `updates immediately when pip mode is enabled and mode changed`() {
        assertTrue(
            shouldApplyPipParamsUpdate(
                pipModeEnabled = true,
                modeChanged = true,
                boundsChanged = false,
                elapsedSinceLastUpdateMs = 0L
            )
        )
    }

    @Test
    fun `throttles frequent bounds updates in pip mode`() {
        assertFalse(
            shouldApplyPipParamsUpdate(
                pipModeEnabled = true,
                modeChanged = false,
                boundsChanged = true,
                elapsedSinceLastUpdateMs = 120L,
                minUpdateIntervalMs = 400L
            )
        )
        assertTrue(
            shouldApplyPipParamsUpdate(
                pipModeEnabled = true,
                modeChanged = false,
                boundsChanged = true,
                elapsedSinceLastUpdateMs = 550L,
                minUpdateIntervalMs = 400L
            )
        )
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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

    @Test
    fun `updates immediately on playback state or initial source bounds acquisition`() {
        assertTrue(
            shouldApplyPipParamsUpdate(
                pipModeEnabled = true,
                modeChanged = false,
                boundsChanged = false,
                elapsedSinceLastUpdateMs = 10L,
                playbackStateChanged = true,
            )
        )
        assertTrue(
            shouldApplyPipParamsUpdate(
                pipModeEnabled = true,
                modeChanged = false,
                boundsChanged = true,
                elapsedSinceLastUpdateMs = 10L,
                initialBoundsAcquired = true,
            )
        )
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
}
