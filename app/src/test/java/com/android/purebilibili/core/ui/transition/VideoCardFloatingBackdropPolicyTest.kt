package com.android.purebilibili.core.ui.transition

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class VideoCardFloatingBackdropPolicyTest {
    @Test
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
    fun audioOnlyGlassDoesNotRecordThePlainDockBeforeOrAfterPlayback() {
        fun needs(visible: Boolean, retained: Boolean, hosted: Boolean = true) = bottomDockNeedsBackdrop(
            dockGlass = false, dockBlur = false, audioGlass = true, hostsAudio = hosted,
            audioVisible = visible, retainingAudio = retained,
        )
        assertFalse(needs(false, false))
        assertTrue(needs(true, false))
        assertTrue(needs(false, true))
        assertFalse(needs(true, true, hosted = false))
        assertTrue(bottomDockNeedsBackdrop(true, false, false, false, false, false))
        assertTrue(bottomDockNeedsBackdrop(false, true, false, false, false, false))
    }

    @Test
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
    fun allMaterialsStopRecordingWhenNoChromeConsumesTheSource() {
        for (glass in listOf(false, true)) {
            for (exposure in VideoCardTransitionExposure.entries) {
                for (video in listOf(false, true)) {
                    assertFalse(record(glass = glass, video = video, exposure = exposure))
                }
            }
        }
    }

    @Test
    fun bottomBarRetainsRecordingDuringMotionExceptWhenFullyCovered() {
        assertTrue(record(bottomBar = true))
        for (exposure in VideoCardTransitionExposure.entries) {
            val records = record(video = true, exposure = exposure, bottomBar = true)
            if (exposure == VideoCardTransitionExposure.SettledHidden) {
                assertFalse(records)
            } else {
                assertTrue(records, "底栏在 $exposure 仍需要背景")
            }
        }
    }

    @Test
    fun independentPlaybackAndFloatingContentKeepTheirBackgroundWithoutTheBottomBar() {
        for (exposure in VideoCardTransitionExposure.entries) {
            assertTrue(record(video = true, exposure = exposure, audio = true))
            assertTrue(record(video = true, exposure = exposure, consumer = true))
        }
    }

    @Test
    fun nativeMaterialsRetainRecordingForVisibleChrome() {
        for (exposure in VideoCardTransitionExposure.entries) {
            assertTrue(record(glass = false, video = true, exposure = exposure, bottomBar = true))
            assertTrue(record(glass = false, video = true, exposure = exposure, audio = true))
            assertTrue(record(glass = false, video = true, exposure = exposure, consumer = true))
        }
    }

    private fun record(
        glass: Boolean = true,
        video: Boolean = false,
        exposure: VideoCardTransitionExposure = VideoCardTransitionExposure.Idle,
        bottomBar: Boolean = false,
        audio: Boolean = false,
        consumer: Boolean = false,
    ) = shouldRecordVideoCardFloatingBackdrop(
        liquidGlassEnabled = glass,
        isVideoDetailDestination = video,
        exposure = exposure,
        hasBottomBarConsumer = bottomBar,
        hasAudioBarConsumer = audio,
        hasFloatingConsumer = consumer,
    )
}
