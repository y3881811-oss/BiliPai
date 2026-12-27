package com.android.purebilibili.feature.video.viewmodel

internal enum class VideoLoadStage {
    DETAILS_READY,
    PLAY_URL_READY,
    HISTORY_REQUEST_STARTED,
    HISTORY_REQUEST_FINISHED,
    PLAYBACK_DATA_READY,
    PLAYER_PREBUFFER_REQUESTED,
    ENTRY_PREPARATION_RELEASED,
    PLAYER_PREPARE_REQUESTED,
    FIRST_FRAME,
    RELATED_REQUEST_STARTED,
    RELATED_RESULT
}

internal class VideoLoadTimeline(private val nowMs: () -> Long) {
    private var requestToken = -1L
    private var startedAtMs = 0L
    private val stages = mutableSetOf<VideoLoadStage>()

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun start(token: Long) {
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
    private var entryClickNs: Long? = null

    @Synchronized
    fun start(token: Long, clickNs: Long? = null) {
        entryClickNs = clickNs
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
        requestToken = token
        startedAtMs = nowMs()
        stages.clear()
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
    @Synchronized
    fun clickFor(token: Long): Long? = entryClickNs.takeIf { token == requestToken }

    @Synchronized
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
    fun mark(stage: VideoLoadStage, token: Long): Long? {
        if (token != requestToken) return null
        if (stage == VideoLoadStage.FIRST_FRAME && VideoLoadStage.PLAYER_PREPARE_REQUESTED !in stages) {
            return null
        }
        if (!stages.add(stage)) return null
        return (nowMs() - startedAtMs).coerceAtLeast(0L)
    }
}
