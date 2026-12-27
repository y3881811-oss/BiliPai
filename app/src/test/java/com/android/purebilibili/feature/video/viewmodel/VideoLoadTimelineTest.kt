package com.android.purebilibili.feature.video.viewmodel

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class VideoLoadTimelineTest {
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
    fun switchingMediaDoesNotReuseThePreviousClickClock() {
        val timeline = VideoLoadTimeline { 100L }
        timeline.start(1L, clickNs = 42L)
        assertEquals(42L, timeline.clickFor(1L))
        timeline.start(2L)
        assertNull(timeline.clickFor(2L))
        assertNull(timeline.clickFor(1L))
        assertNull(timeline.mark(VideoLoadStage.DETAILS_READY, 1L))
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
    fun recommendationRequestAndResultStagesAreOnlyRecordedOnce() {
        var nowMs = 0L
        val timeline = VideoLoadTimeline { nowMs }
        timeline.start(1L)
        nowMs = 100L
        assertEquals(100L, timeline.mark(VideoLoadStage.RELATED_REQUEST_STARTED, 1L))
        assertNull(timeline.mark(VideoLoadStage.RELATED_REQUEST_STARTED, 1L))
        nowMs = 300L
        assertEquals(300L, timeline.mark(VideoLoadStage.RELATED_RESULT, 1L))
        assertNull(timeline.mark(VideoLoadStage.RELATED_RESULT, 1L))
        timeline.start(2L)
        assertEquals(0L, timeline.mark(VideoLoadStage.RELATED_REQUEST_STARTED, 2L))
    }

    @Test
    fun eachStageIsRecordedOncePerRequest() {
        var nowMs = 100L
        val timeline = VideoLoadTimeline { nowMs }
        timeline.start(1L)
        nowMs = 140L
        assertEquals(40L, timeline.mark(VideoLoadStage.DETAILS_READY, 1L))
        assertNull(timeline.mark(VideoLoadStage.DETAILS_READY, 1L))
        assertNull(timeline.mark(VideoLoadStage.RELATED_RESULT, 2L))
    }

    @Test
    fun oldPlayerFramesCannotBeRecordedBeforeNewPreparation() {
        var nowMs = 100L
        val timeline = VideoLoadTimeline { nowMs }
        timeline.start(1L)
        assertNull(timeline.mark(VideoLoadStage.FIRST_FRAME, 1L))
        nowMs = 200L
        assertEquals(100L, timeline.mark(VideoLoadStage.PLAYER_PREPARE_REQUESTED, 1L))
        nowMs = 300L
        assertEquals(200L, timeline.mark(VideoLoadStage.FIRST_FRAME, 1L))
    }

    @Test
    fun newRequestsResetStagesAndIgnoreStaleResults() {
        var nowMs = 100L
        val timeline = VideoLoadTimeline { nowMs }
        timeline.start(1L)
        timeline.mark(VideoLoadStage.DETAILS_READY, 1L)
        nowMs = 200L
        timeline.start(2L)
        assertNull(timeline.mark(VideoLoadStage.DETAILS_READY, 1L))
        nowMs = 240L
        assertEquals(40L, timeline.mark(VideoLoadStage.DETAILS_READY, 2L))
    }
}
