package com.android.purebilibili.feature.video.screen

import com.android.purebilibili.core.ui.transition.VideoCardTransitionBackgroundPhase
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import kotlin.test.Test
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
import com.android.purebilibili.data.model.response.RelatedVideo
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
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
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class RelatedVideoNavigationReturnPolicyTest {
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
    fun uncommittedOrSupersededClickCannotPauseTheParent() {
        val gate = RelatedVideoNavigationCommit()
        val departures = mutableListOf<String>()
        val rejected = gate.prepare { departures += "offline" }
        assertTrue(departures.isEmpty())
        val accepted = gate.prepare { departures += "selected" }
        rejected()
        assertTrue(departures.isEmpty())
        accepted()
        accepted()
        assertEquals(listOf("selected"), departures)
    }

    @Test
    fun lateCommitDoesNotTouchTheNewMedia() {
        val gate = RelatedVideoNavigationCommit()
        var paused = false
        val commit = gate.prepare { paused = true }
        gate.invalidate()
        commit()
        assertFalse(paused)
    }

    @Test
    fun relatedReturnTracksTheSamePartAcrossReorderAndFallsBackIfRemoved() {
        val anchor = RelatedRowAnchor("BV2", 22L, row = 1, listIndex = 3, offsetPx = 140)
        val otherPart = RelatedVideo(bvid = "BV2", cid = 21L)
        val clicked = RelatedVideo(bvid = "BV2", cid = 22L)
        val other = RelatedVideo(bvid = "BV1")
        assertEquals(2, anchor.indexAfterReorder(listOf(clicked, otherPart, other)))
        assertEquals(4, anchor.indexAfterReorder(listOf(otherPart, other, clicked)))
        assertEquals(3, anchor.indexAfterReorder(listOf(other, clicked, clicked)))
        assertNull(anchor.indexAfterReorder(listOf(otherPart, other)))
    }

    @Test
    fun navigationPauseKeepsTheVisibleHeightDuringAnInterruptedExpansion() {
        val state = InlinePortraitPlayerCollapseState(initialOffsetPx = -240f)
        state.restore()
        state.visibleOffset = { -120f }
        state.holdForRelatedNavigation()
        state.reconcileLayout(true, 240f, 360f, 800f)
        assertEquals(-120f, state.offsetPx)
        assertFalse(state.restoreRequested)
        assertFalse(canReleaseRelatedVideoNavigation(
            VideoCardTransitionBackgroundPhase.HELD, false, false, navigationRunning = true,
        ))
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
    fun restoredParentHeldSessionAllowsAnotherRecommendation() {
        assertTrue(canReleaseRelatedVideoNavigation(VideoCardTransitionBackgroundPhase.HELD, false, false))
        assertTrue(canReleaseRelatedVideoNavigation(VideoCardTransitionBackgroundPhase.IDLE, false, false))
    }

    @Test
    fun openingReturningAndCancelledBackGestureKeepTheNavigationGuard() {
        assertFalse(canReleaseRelatedVideoNavigation(VideoCardTransitionBackgroundPhase.OPENING, false, false))
        assertFalse(canReleaseRelatedVideoNavigation(VideoCardTransitionBackgroundPhase.RETURNING, false, false))
        for (phase in VideoCardTransitionBackgroundPhase.entries) {
            assertFalse(canReleaseRelatedVideoNavigation(phase, true, false))
            assertFalse(canReleaseRelatedVideoNavigation(phase, false, true))
        }
    }
}
