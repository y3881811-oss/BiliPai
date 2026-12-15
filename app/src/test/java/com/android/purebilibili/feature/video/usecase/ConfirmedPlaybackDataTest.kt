package com.android.purebilibili.feature.video.usecase

import com.android.purebilibili.data.model.response.PlayUrlData
import com.android.purebilibili.data.model.response.PlayerInfoData
import com.android.purebilibili.data.model.response.ViewInfo
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class ConfirmedPlaybackDataTest {
    private val info = ViewInfo(bvid = "BV1confirmed", cid = 22L)

<<<<<<< HEAD
=======
    private fun selected(data: PlayUrlData) = PlaybackSelectionResult(
        videoUrl = "https://example.com/video.m4s",
        audioUrl = null,
        actualQuality = data.quality,
        isDashPlayback = true,
        cachedDashVideos = emptyList(),
        cachedDashAudios = emptyList(),
        switchableQualityIds = listOf(data.quality),
        qualityIds = listOf(data.quality),
        qualityLabels = listOf("HD"),
    )

>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
    @Test
    fun historyOverlapsPlaybackAndPreservesConfirmedPageAndZeroProgress() = runTest {
        val playData = PlayUrlData(quality = 80)
        val history = PlayerInfoData(lastPlayCid = info.cid, lastPlayTime = 0L)
        val stages = mutableListOf<Pair<PlaybackDataLoadStage, Long>>()
<<<<<<< HEAD
=======
        var selections = 0
        var prepared: PlaybackSelectionResult? = null
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
        var preparedAt: Long? = null
        val result = loadConfirmedPlaybackData(
            info = info,
            loadPlayData = { delay(100); playData },
            loadHistory = { confirmed ->
                assertSame(info, confirmed)
                delay(300)
                history
            },
            onStage = { stages += it to testScheduler.currentTime },
<<<<<<< HEAD
            onPlaybackDataReady = { confirmedCid, readyData ->
                assertEquals(info.cid, confirmedCid)
                assertSame(playData, readyData)
=======
            selectPlayback = { data ->
                assertSame(playData, data)
                selections++
                delay(50)
                selected(data)
            },
            onPlaybackSelectionReady = { confirmedCid, selection ->
                assertEquals(info.cid, confirmedCid)
                prepared = selection
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
                preparedAt = testScheduler.currentTime
            },
        ).getOrThrow()

<<<<<<< HEAD
        // 串行读取需要 400ms；这里验证调度依赖，不代表实际网络性能。
        assertEquals(300L, testScheduler.currentTime)
        assertEquals(100L, preparedAt)
=======
        // 取流和选轨都可与历史读取重叠，预缓冲与正式播放必须拿到同一份结果。
        assertEquals(300L, testScheduler.currentTime)
        assertEquals(150L, preparedAt)
        assertEquals(1, selections)
        assertSame(prepared, result.selection)
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
        assertSame(playData, result.playData)
        assertSame(history, result.history)
        assertEquals(0L, result.history?.resumePositionMs(info.cid))
        assertEquals(
            listOf(
                PlaybackDataLoadStage.HISTORY_REQUEST_STARTED to 0L,
                PlaybackDataLoadStage.PLAY_URL_READY to 100L,
                PlaybackDataLoadStage.HISTORY_REQUEST_FINISHED to 300L,
            ),
            stages,
        )
    }

    @Test
    fun unavailableHistoryKeepsPlayableDataAndUnknownProgress() = runTest {
        val playData = PlayUrlData(quality = 64)
        val result = loadConfirmedPlaybackData(
            info = info,
            loadPlayData = { delay(100); playData },
            loadHistory = { null },
<<<<<<< HEAD
=======
            selectPlayback = { selected(it) },
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
        ).getOrThrow()

        assertSame(playData, result.playData)
        assertNull(result.history)
    }

    @Test
    fun missingPlayUrlCancelsUnfinishedHistory() = runTest {
        val historyStarted = CompletableDeferred<Unit>()
        var historyCancelled = false
        var preparationStarted = false
        val result = loadConfirmedPlaybackData(
            info = info,
            loadPlayData = { historyStarted.await(); null },
            loadHistory = {
                try {
                    historyStarted.complete(Unit)
                    awaitCancellation()
                } finally {
                    historyCancelled = true
                }
            },
<<<<<<< HEAD
            onPlaybackDataReady = { _, _ -> preparationStarted = true },
=======
            selectPlayback = { error("No stream data to select") },
            onPlaybackSelectionReady = { _, _ -> preparationStarted = true },
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
        )

        assertTrue(result.isFailure)
        assertTrue(historyCancelled)
        assertFalse(preparationStarted)
    }

    @Test
<<<<<<< HEAD
=======
    fun noPlayableTrackCancelsHistoryAndSkipsPreparation() = runTest {
        val started = CompletableDeferred<Unit>()
        var cancelled = false
        val result = loadConfirmedPlaybackData(
            info = info,
            loadPlayData = { started.await(); PlayUrlData() },
            loadHistory = {
                try {
                    started.complete(Unit)
                    awaitCancellation()
                } finally {
                    cancelled = true
                }
            },
            selectPlayback = { null },
            onPlaybackSelectionReady = { _, _ -> error("No playable track") },
        )
        assertTrue(result.exceptionOrNull() is NoPlayableStreamException)
        assertTrue(cancelled)
    }

    @Test
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
    fun cancellingVideoLoadCancelsBothRequests() = runTest {
        val playStarted = CompletableDeferred<Unit>()
        val historyStarted = CompletableDeferred<Unit>()
        var playCancelled = false
        var historyCancelled = false
        val load = async {
            loadConfirmedPlaybackData(
                info = info,
<<<<<<< HEAD
=======
                selectPlayback = { error("Cancelled load") },
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
                loadPlayData = {
                    try {
                        playStarted.complete(Unit)
                        awaitCancellation()
                    } finally {
                        playCancelled = true
                    }
                },
                loadHistory = {
                    try {
                        historyStarted.complete(Unit)
                        awaitCancellation()
                    } finally {
                        historyCancelled = true
                    }
                },
            )
        }
        playStarted.await()
        historyStarted.await()
        load.cancelAndJoin()

        assertTrue(playCancelled)
        assertTrue(historyCancelled)
        assertTrue(load.isCancelled)
    }
}
