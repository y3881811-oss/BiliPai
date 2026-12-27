package com.android.purebilibili.feature.video.screen

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class VideoDetailPresentationStateTest {

    @Test
    fun switchingVideoUpdatesTargetAndResetsSelectedTab() {
        val state = VideoDetailPresentationState.create(
            initialBvid = "BV1",
            initialCid = 11L,
            initialPortraitFullscreen = false,
            initialPipMode = false,
        )

        state.selectTab(1)
        state.switchVideo("BV2", 22L)

        assertEquals("BV2", state.currentBvidState.value)
        assertEquals(22L, state.currentCidState.longValue)
        assertEquals(0, state.selectedTabIndexState.intValue)
    }

    @Test
    fun syncingPlaybackIdentityKeepsSelectedTab() {
        val state = VideoDetailPresentationState.create(
            initialBvid = "BV1",
            initialCid = 11L,
            initialPortraitFullscreen = false,
            initialPipMode = false,
        )

        state.selectTab(1)
        state.syncPlaybackIdentity("BV1", 22L)

        assertEquals("BV1", state.currentBvidState.value)
        assertEquals(22L, state.currentCidState.longValue)
        assertEquals(1, state.selectedTabIndexState.intValue)
    }

    @Test
    fun automaticPageCommitsPreventReloadingThePreviouslySelectedPart() {
        val state = VideoDetailPresentationState.create(
            initialBvid = "BV1",
            initialCid = 11L,
            initialPortraitFullscreen = false,
            initialPipMode = false,
        )
        state.selectTab(1)
        // Manually select P2, then let playback advance through P3 and P4.
        state.syncPlaybackIdentity("BV1", 22L)
        for (nextCid in listOf(33L, 44L)) {
            // Without the automatic commit notification the guard reloads the old part.
            assertTrue(
                shouldSyncMainPlayerToInternalBvid(
                    isPortraitFullscreen = false,
                    routeBvid = "BV1",
                    currentBvid = state.currentBvidState.value,
                    currentBvidCid = state.currentCidState.longValue,
                    loadedBvid = "BV1",
                    loadedCid = nextCid,
                )
            )
            state.syncPlaybackIdentity("BV1", nextCid)

            assertFalse(
                shouldSyncMainPlayerToInternalBvid(
                    isPortraitFullscreen = false,
                    routeBvid = "BV1",
                    currentBvid = state.currentBvidState.value,
                    currentBvidCid = state.currentCidState.longValue,
                    loadedBvid = "BV1",
                    loadedCid = nextCid,
                )
            )
            assertEquals(nextCid, state.currentCidState.longValue)
            assertEquals(1, state.selectedTabIndexState.intValue)
        }
    }

    @Test
    fun namedSessionOperationsOwnTransientPresentationFlags() {
        val state = VideoDetailPresentationState.create(
            initialBvid = "BV1",
            initialCid = 0L,
            initialPortraitFullscreen = false,
            initialPipMode = false,
        )

        state.setPortraitFullscreen(true)
        state.syncPipMode(true)
        state.markNavigatingToVideo()
        state.markNavigatingToAudioMode()
        state.markNavigatingToMiniMode()

        assertTrue(state.portraitFullscreenState.value)
        assertTrue(state.pipModeState.value)
        assertTrue(state.navigatingToVideoState.value)
        assertTrue(state.navigatingToAudioModeState.value)
        assertTrue(state.navigatingToMiniModeState.value)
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
    @Test
    fun restoredCommentTabStartsPagerOnTheCommentPage() {
        assertEquals(1, resolveVideoContentInitialPage(selectedTabIndex = 1))
        assertEquals(0, resolveVideoContentInitialPage(selectedTabIndex = 0))
        assertEquals(1, resolveVideoContentInitialPage(selectedTabIndex = 9))
        assertEquals(0, resolveVideoContentInitialPage(selectedTabIndex = 1, pageCount = 0))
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
