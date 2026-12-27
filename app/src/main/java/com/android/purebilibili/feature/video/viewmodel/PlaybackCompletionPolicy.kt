package com.android.purebilibili.feature.video.viewmodel

import androidx.media3.common.Player
import com.android.purebilibili.core.store.PlaybackCompletionBehavior

internal enum class PlaybackEndAction {
    STOP,
    PLAY_NEXT_IN_PLAYLIST,
    PLAY_NEXT_IN_PLAYLIST_LOOP,
    REPEAT_CURRENT,
    AUTO_CONTINUE
}

internal fun shouldSuppressPlaybackCompletionForCommentInteraction(
    commentInteractionActive: Boolean
): Boolean = commentInteractionActive

internal fun shouldStopAfterCurrentPlayback(
    armedIdentity: Pair<String, Long>?,
    currentBvid: String,
    currentCid: Long,
): Boolean = armedIdentity != null && armedIdentity == (currentBvid to currentCid)

internal fun resolvePlaybackEndAction(
    behavior: PlaybackCompletionBehavior,
    autoPlayEnabled: Boolean,
    isExternalPlaylist: Boolean,
    externalPlaylistAutoContinueEnabled: Boolean,
    hasNextPage: Boolean,
    hasNextSeasonEpisode: Boolean
): PlaybackEndAction {
    return when (behavior) {
        PlaybackCompletionBehavior.STOP_AFTER_CURRENT -> PlaybackEndAction.STOP
        PlaybackCompletionBehavior.PLAY_IN_ORDER -> PlaybackEndAction.PLAY_NEXT_IN_PLAYLIST
        PlaybackCompletionBehavior.REPEAT_ONE -> PlaybackEndAction.REPEAT_CURRENT
        PlaybackCompletionBehavior.LOOP_PLAYLIST -> PlaybackEndAction.PLAY_NEXT_IN_PLAYLIST_LOOP
        PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC -> {
            // 分P与合集先受“分P和合集续播”控制；外部队列边界才读取外部列表开关。
            val shouldAutoContinue = when {
                hasNextPage -> autoPlayEnabled
                hasNextSeasonEpisode -> autoPlayEnabled
                isExternalPlaylist -> externalPlaylistAutoContinueEnabled
                else -> false
            }
            if (shouldAutoContinue) {
                PlaybackEndAction.AUTO_CONTINUE
            } else {
                PlaybackEndAction.STOP
            }
        }
    }
}


internal fun resolvePlaybackCompletionRepeatMode(
    behavior: PlaybackCompletionBehavior,
    isInAudioMode: Boolean = false,
): Int {
    if (isInAudioMode) return Player.REPEAT_MODE_OFF
    return when (behavior) {
        PlaybackCompletionBehavior.REPEAT_ONE -> Player.REPEAT_MODE_ONE
        PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC,
        PlaybackCompletionBehavior.STOP_AFTER_CURRENT,
        PlaybackCompletionBehavior.PLAY_IN_ORDER,
        PlaybackCompletionBehavior.LOOP_PLAYLIST -> Player.REPEAT_MODE_OFF
    }
}
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======

/** 身份在换集前取值，continued 来自播放动作的执行结果。 */
internal data class PlaybackEndResult<T>(val identity: T, val continued: Boolean)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======

/** 身份在换集前取值，continued 来自播放动作的执行结果。 */
internal data class PlaybackEndResult<T>(val identity: T, val continued: Boolean)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======

/** 身份在换集前取值，continued 来自播放动作的执行结果。 */
internal data class PlaybackEndResult<T>(val identity: T, val continued: Boolean)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======

/** 身份在换集前取值，continued 来自播放动作的执行结果。 */
internal data class PlaybackEndResult<T>(val identity: T, val continued: Boolean)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======

/** 身份在换集前取值，continued 来自播放动作的执行结果。 */
internal data class PlaybackEndResult<T>(val identity: T, val continued: Boolean)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======

/** 身份在换集前取值，continued 来自播放动作的执行结果。 */
internal data class PlaybackEndResult<T>(val identity: T, val continued: Boolean)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======

/** 身份在换集前取值，continued 来自播放动作的执行结果。 */
internal data class PlaybackEndResult<T>(val identity: T, val continued: Boolean)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
