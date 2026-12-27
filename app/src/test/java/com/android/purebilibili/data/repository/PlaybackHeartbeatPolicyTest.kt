package com.android.purebilibili.data.repository

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class PlaybackHeartbeatPolicyTest {

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun `heartbeat fields use official web form shape`() {
        val fields = buildPlaybackHeartbeatFields(
            bvid = "BV1test",
            aid = 123L,
            cid = 456L,
            epid = 0L,
            sid = 0L,
            mid = 789L,
            playedTimeSec = 30L,
            realPlayedTimeSec = 25L,
            startTsSec = 1_700_000_000L,
            csrf = "csrf-token"
        )

        assertEquals("123", fields["aid"])
        assertEquals("BV1test", fields["bvid"])
        assertEquals("456", fields["cid"])
        assertEquals("789", fields["mid"])
        assertEquals("30", fields["played_time"])
        assertEquals("25", fields["real_played_time"])
        assertEquals("25", fields["realtime"])
        assertEquals("1700000000", fields["start_ts"])
        assertEquals("3", fields["type"])
        assertEquals("2", fields["dt"])
        assertEquals("0", fields["outer"])
        assertEquals("0", fields["play_type"])
        assertEquals("csrf-token", fields["csrf"])
        assertFalse(fields.containsKey("csrf_token"))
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
    fun `heartbeat fields use official mobile form shape`() {
        val fields = buildPlaybackHeartbeatFields(
            aid = 123L,
            cid = 456L,
            mid = 789L,
            positionSec = 30L,
            actualPlayedSec = 25L,
            startTsSec = 1_700_000_000L,
            videoDurationSec = 300L,
            maxProgressSec = 35L,
            session = "session-1",
            csrf = "csrf-token",
            trackId = "all_0.router-pegasus-1-2.3.4",
        )

        assertEquals("123", fields["aid"])
        assertEquals("456", fields["cid"])
        assertEquals("789", fields["mid"])
        assertEquals("30", fields["last_play_progress_time"])
        assertEquals("35", fields["max_play_progress_time"])
        assertEquals("25", fields["played_time"])
        assertEquals("25", fields["actual_played_time"])
        assertEquals("25", fields["total_time"])
        assertEquals("0", fields["paused_time"])
        assertEquals("300", fields["video_duration"])
        assertEquals("1700000000", fields["start_ts"])
        assertEquals("session-1", fields["session"])
        assertEquals("3", fields["type"])
        assertEquals("0", fields["sub_type"])
        assertEquals("0", fields["sid"])
        assertEquals("0", fields["epid"])
        assertEquals("6", fields["from"])
        assertEquals("main.videodetail.0.0", fields["spmid"])
        assertEquals("2", fields["is_audio_play"])
        assertEquals("all_0.router-pegasus-1-2.3.4", fields["track_id"])
        assertEquals("csrf-token", fields["csrf"])
        assertFalse(fields.containsKey("real_played_time"))
        assertFalse(fields.containsKey("realtime"))
        assertFalse(fields.containsKey("bvid"))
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

    @Test
    fun `initial heartbeat resolves initial play type and omits unknown ids`() {
        val fields = buildPlaybackHeartbeatFields(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            bvid = "BV1test",
            aid = 0L,
            cid = 456L,
            epid = 0L,
            sid = 0L,
            mid = null,
            playedTimeSec = -1L,
            realPlayedTimeSec = -1L,
            startTsSec = -1L,
            csrf = ""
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
            aid = 0L,
            cid = 456L,
            mid = null,
            positionSec = -1L,
            actualPlayedSec = -1L,
            startTsSec = -1L,
            csrf = "",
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
        )

        assertFalse(fields.containsKey("aid"))
        assertFalse(fields.containsKey("mid"))
        assertFalse(fields.containsKey("csrf"))
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertEquals("0", fields["played_time"])
        assertEquals("0", fields["real_played_time"])
        assertEquals("0", fields["realtime"])
        assertEquals("0", fields["start_ts"])
        assertEquals("1", fields["play_type"])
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
        assertFalse(fields.containsKey("track_id"))
        assertEquals("0", fields["played_time"])
        assertEquals("0", fields["actual_played_time"])
        assertEquals("1", fields["play_type"])
        assertEquals("0", fields["start_ts"])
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

    @Test
    fun `bangumi heartbeat fields use pgc identifiers and video type`() {
        val fields = buildPlaybackHeartbeatFields(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            bvid = "BV1pgc",
            aid = 123L,
            cid = 456L,
            epid = 789L,
            sid = 987L,
            mid = 654L,
            playedTimeSec = 60L,
            realPlayedTimeSec = 60L,
            startTsSec = 1_700_000_000L,
            csrf = "csrf-token",
            videoType = 4,
            subType = 1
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
            aid = 123L,
            cid = 456L,
            mid = 654L,
            positionSec = 60L,
            actualPlayedSec = 60L,
            startTsSec = 1_700_000_000L,
            epid = 789L,
            sid = 987L,
            videoType = 4,
            subType = 1,
            isAudioPlay = true,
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
        )

        assertEquals("789", fields["epid"])
        assertEquals("987", fields["sid"])
        assertEquals("4", fields["type"])
        assertEquals("1", fields["sub_type"])
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        assertEquals("1", fields["is_audio_play"])
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        assertEquals("1", fields["is_audio_play"])
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        assertEquals("1", fields["is_audio_play"])
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        assertEquals("1", fields["is_audio_play"])
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        assertEquals("1", fields["is_audio_play"])
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        assertEquals("1", fields["is_audio_play"])
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
}
