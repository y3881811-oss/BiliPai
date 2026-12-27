package com.android.purebilibili.data.repository

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import java.util.Locale

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import java.util.Locale

>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import java.util.Locale

>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import java.util.Locale

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import java.util.Locale

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import java.util.Locale

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
fun resolvePlaybackHeartbeatPlayType(
    playedTimeSec: Long,
    realPlayedTimeSec: Long
): Int {
    return if (playedTimeSec <= 0L && realPlayedTimeSec <= 0L) 1 else 0
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
fun buildPlaybackHeartbeatFields(
    bvid: String,
    aid: Long,
    cid: Long,
    epid: Long = 0L,
    sid: Long = 0L,
    mid: Long?,
    playedTimeSec: Long,
    realPlayedTimeSec: Long,
    startTsSec: Long,
    csrf: String,
    videoType: Int = 3,
    subType: Int? = null,
    /** 视频总时长（秒），官方字段 video_duration。 */
    videoDurationSec: Long = 0L,
    /** 本次播放进度（秒），官方字段 last_play_progress_time。 */
    lastProgressSec: Long = 0L,
    /** 本次播放的最大进度（秒），官方字段 max_play_progress_time。 */
    maxProgressSec: Long = 0L,
    /** 播放会话 ID，官方字段 session。 */
    session: String = "",
): Map<String, String> {
    val safePlayedTimeSec = playedTimeSec.coerceAtLeast(0L)
    val safeRealPlayedTimeSec = realPlayedTimeSec.coerceAtLeast(0L)
    return buildMap {
        aid.takeIf { it > 0L }?.let { put("aid", it.toString()) }
        bvid.takeIf { it.isNotBlank() }?.let { put("bvid", it) }
        cid.takeIf { it > 0L }?.let { put("cid", it.toString()) }
        epid.takeIf { it > 0L }?.let { put("epid", it.toString()) }
        sid.takeIf { it > 0L }?.let { put("sid", it.toString()) }
        mid?.takeIf { it > 0L }?.let { put("mid", it.toString()) }
        put("played_time", safePlayedTimeSec.toString())
        put("real_played_time", safeRealPlayedTimeSec.toString())
        // 官方心跳还带这几个进度/时长字段，缺了服务端只能算 VV，统计不到观看进度。
        if (videoDurationSec > 0L) put("video_duration", videoDurationSec.toString())
        if (lastProgressSec > 0L) put("last_play_progress_time", lastProgressSec.toString())
        if (maxProgressSec > 0L) put("max_play_progress_time", maxProgressSec.toString())
        put("total_time", safeRealPlayedTimeSec.toString())
        put("actual_played_time", safeRealPlayedTimeSec.toString())
        session.takeIf { it.isNotBlank() }?.let { put("session", it) }
        put("realtime", safeRealPlayedTimeSec.toString())
        put("start_ts", startTsSec.coerceAtLeast(0L).toString())
        put("type", videoType.toString())
        subType?.takeIf { it > 0 }?.let { put("sub_type", it.toString()) }
        put("dt", "2")
        put("outer", "0")
        put(
            "play_type",
            resolvePlaybackHeartbeatPlayType(
                playedTimeSec = safePlayedTimeSec,
                realPlayedTimeSec = safeRealPlayedTimeSec
            ).toString()
        )
        put("spmid", "333.788.0.0")
        put("from_spmid", "")
        put("refer_url", "")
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
/** 官方 /x/report/heartbeat/mobile 心跳表单。 */
fun buildPlaybackHeartbeatFields(
    aid: Long,
    cid: Long,
    mid: Long?,
    positionSec: Long,
    actualPlayedSec: Long,
    startTsSec: Long,
    epid: Long = 0L,
    sid: Long = 0L,
    videoType: Int = 3,
    subType: Int? = null,
    videoDurationSec: Long = 0L,
    maxProgressSec: Long = 0L,
    session: String = "",
    csrf: String = "",
    trackId: String = "",
    isAudioPlay: Boolean = false,
): Map<String, String> {
    val safePositionSec = positionSec.coerceAtLeast(0L)
    val safeActualPlayedSec = actualPlayedSec.coerceAtLeast(0L)
    val safeMaxProgressSec = maxOf(maxProgressSec, safePositionSec)
    return buildMap {
        put("start_ts", startTsSec.coerceAtLeast(0L).toString())
        session.takeIf { it.isNotBlank() }?.let { put("session", it) }
        mid?.takeIf { it > 0L }?.let { put("mid", it.toString()) }
        aid.takeIf { it > 0L }?.let { put("aid", it.toString()) }
        cid.takeIf { it > 0L }?.let { put("cid", it.toString()) }
        put("sid", sid.coerceAtLeast(0L).toString())
        put("epid", epid.coerceAtLeast(0L).toString())
        put("type", videoType.toString())
        put("sub_type", (subType ?: 0).coerceAtLeast(0).toString())
        put("video_duration", videoDurationSec.coerceAtLeast(0L).toString())
        put("total_time", safeActualPlayedSec.toString())
        put("paused_time", "0")
        put("played_time", safeActualPlayedSec.toString())
        put("actual_played_time", safeActualPlayedSec.toString())
        put("last_play_progress_time", safePositionSec.toString())
        put("max_play_progress_time", safeMaxProgressSec.toString())
        put(
            "play_type",
            resolvePlaybackHeartbeatPlayType(
                playedTimeSec = safePositionSec,
                realPlayedTimeSec = safeActualPlayedSec
            ).toString()
        )
        put("from", "6")
        put("spmid", "main.videodetail.0.0")
        put("cur_language", Locale.getDefault().toLanguageTag())
        put("is_audio_play", if (isAudioPlay) "1" else "2")
        trackId.takeIf { it.isNotBlank() }?.let { put("track_id", it) }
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
        csrf.takeIf { it.isNotBlank() }?.let { put("csrf", it) }
    }
}
