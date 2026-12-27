package com.android.purebilibili.feature.video.usecase

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.data.model.response.PlayUrlData
import com.android.purebilibili.data.model.response.PlayerInfoData
import com.android.purebilibili.data.model.response.ViewInfo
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
import com.android.purebilibili.R
import com.android.purebilibili.core.network.NetworkModule
import com.android.purebilibili.data.model.response.PlayUrlData
import com.android.purebilibili.data.model.response.PlayerInfoData
import com.android.purebilibili.data.model.response.ViewInfo
import com.android.purebilibili.data.repository.VideoRepository.InitialPlayback
import kotlinx.coroutines.Deferred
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
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

enum class PlaybackDataLoadStage {
    // 当前分 P 的播放数据已选定，不含观看进度等待；不是原始 HTTP 响应时刻。
    PLAY_URL_READY,
    HISTORY_REQUEST_STARTED,
    // 读取结束包含返回未知进度的失败结果，不等同于成功获得进度。
    HISTORY_REQUEST_FINISHED,
}

internal data class ConfirmedPlaybackData(
    val info: ViewInfo,
    val playData: PlayUrlData,
    val history: PlayerInfoData?,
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
    val selection: PlaybackSelectionResult,
    val qualitySupplement: Deferred<PlayUrlData?>?,
)

internal class NoPlayableStreamException : Exception(
    NetworkModule.appContext?.getString(R.string.w10b_play_url_empty) ?: "播放地址为空",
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

/** 详情已确认当前分 P；观看进度与该分 P 的取流并行，起播前仍等待进度确认。 */
internal suspend fun loadConfirmedPlaybackData(
    info: ViewInfo,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    loadPlayData: suspend () -> PlayUrlData?,
    loadHistory: suspend (ViewInfo) -> PlayerInfoData?,
    onStage: (PlaybackDataLoadStage) -> Unit = {},
    onPlaybackDataReady: suspend (Long, PlayUrlData) -> Unit = { _, _ -> },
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
    loadPlayData: suspend () -> InitialPlayback?,
    loadHistory: suspend (ViewInfo) -> PlayerInfoData?,
    selectPlayback: suspend (PlayUrlData) -> PlaybackSelectionResult?,
    onStage: (PlaybackDataLoadStage) -> Unit = {},
    onPlaybackSelectionReady: suspend (Long, PlaybackSelectionResult) -> Unit = { _, _ -> },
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
): Result<ConfirmedPlaybackData> = coroutineScope {
    val historyDeferred = async {
        onStage(PlaybackDataLoadStage.HISTORY_REQUEST_STARTED)
        loadHistory(info).also {
            onStage(PlaybackDataLoadStage.HISTORY_REQUEST_FINISHED)
        }
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val playData = loadPlayData()
    if (playData == null) {
        historyDeferred.cancel()
        Result.failure(Exception(com.android.purebilibili.core.network.NetworkModule.appContext?.getString(com.android.purebilibili.R.string.w10b_play_url_unavailable) ?: "无法获取播放地址"))
    } else {
        onStage(PlaybackDataLoadStage.PLAY_URL_READY)
        // 分 P 已由详情确认；媒体可暂停准备，正式起播仍等待独立观看记录账号的进度。
        onPlaybackDataReady(info.cid, playData)
        Result.success(ConfirmedPlaybackData(info, playData, historyDeferred.await()))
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
    val initial = loadPlayData()
    if (initial == null) {
        historyDeferred.cancel()
        Result.failure(Exception(NetworkModule.appContext?.getString(R.string.w10b_play_url_unavailable) ?: "无法获取播放地址"))
    } else {
        onStage(PlaybackDataLoadStage.PLAY_URL_READY)
        // 同一分 P 只选一次轨道。预缓冲可以立刻使用，正式播放仍等待观看历史账号的进度。
        val selection = selectPlayback(initial.data)
        if (selection == null) {
            historyDeferred.cancel()
            Result.failure(NoPlayableStreamException())
        } else {
            onPlaybackSelectionReady(info.cid, selection)
            Result.success(
                ConfirmedPlaybackData(info, initial.data, historyDeferred.await(), selection, initial.supplement)
            )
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
}
