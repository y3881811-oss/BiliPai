package com.android.purebilibili.data.repository

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class PlaybackHeartbeatPolicyTest {

    @Test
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
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
    }

    @Test
    fun `initial heartbeat resolves initial play type and omits unknown ids`() {
        val fields = buildPlaybackHeartbeatFields(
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
            aid = 0L,
            cid = 456L,
            mid = null,
            positionSec = -1L,
            actualPlayedSec = -1L,
            startTsSec = -1L,
            csrf = "",
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
        )

        assertFalse(fields.containsKey("aid"))
        assertFalse(fields.containsKey("mid"))
        assertFalse(fields.containsKey("csrf"))
<<<<<<< HEAD
        assertEquals("0", fields["played_time"])
        assertEquals("0", fields["real_played_time"])
        assertEquals("0", fields["realtime"])
        assertEquals("0", fields["start_ts"])
        assertEquals("1", fields["play_type"])
=======
        assertFalse(fields.containsKey("track_id"))
        assertEquals("0", fields["played_time"])
        assertEquals("0", fields["actual_played_time"])
        assertEquals("1", fields["play_type"])
        assertEquals("0", fields["start_ts"])
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
    }

    @Test
    fun `bangumi heartbeat fields use pgc identifiers and video type`() {
        val fields = buildPlaybackHeartbeatFields(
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
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
        )

        assertEquals("789", fields["epid"])
        assertEquals("987", fields["sid"])
        assertEquals("4", fields["type"])
        assertEquals("1", fields["sub_type"])
<<<<<<< HEAD
=======
        assertEquals("1", fields["is_audio_play"])
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
    }
}
