package com.android.purebilibili.feature.video.state

import androidx.media3.common.Player

internal fun isPlaybackActiveForLifecycle(
    isPlaying: Boolean,
    playWhenReady: Boolean,
    playbackState: Int
): Boolean {
    return isPlaying || when (playbackState) {
        Player.STATE_READY,
        Player.STATE_BUFFERING -> playWhenReady
        else -> false
    }
}

internal fun shouldResumeAfterLifecyclePause(
    wasPlaybackActive: Boolean,
    isPlaying: Boolean,
    playWhenReady: Boolean,
    playbackState: Int
): Boolean {
    val currentlyActive = isPlaybackActiveForLifecycle(
        isPlaying = isPlaying,
        playWhenReady = playWhenReady,
        playbackState = playbackState
    )
    return wasPlaybackActive && !currentlyActive
}

internal fun shouldRememberResumeIntentForBuffering(
    hasPendingResumeIntent: Boolean,
    isPlaying: Boolean,
    playWhenReady: Boolean,
    playbackState: Int
): Boolean {
    return (playbackState == Player.STATE_BUFFERING || playbackState == Player.STATE_IDLE) &&
        (hasPendingResumeIntent || isPlaying || playWhenReady)
}

internal fun shouldClearResumeIntentForPlayWhenReadyChange(
    playWhenReady: Boolean,
    reason: Int
): Boolean {
<<<<<<< HEAD
<<<<<<< HEAD
    return !playWhenReady && reason == Player.PLAY_WHEN_READY_CHANGE_REASON_USER_REQUEST
=======
=======
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
    // 缓冲中拔耳机、失去焦点或收到外部暂停后，旧播放意图不再有效。
    return !playWhenReady && when (reason) {
        Player.PLAY_WHEN_READY_CHANGE_REASON_USER_REQUEST,
        Player.PLAY_WHEN_READY_CHANGE_REASON_AUDIO_FOCUS_LOSS,
        Player.PLAY_WHEN_READY_CHANGE_REASON_AUDIO_BECOMING_NOISY,
        Player.PLAY_WHEN_READY_CHANGE_REASON_REMOTE,
        Player.PLAY_WHEN_READY_CHANGE_REASON_END_OF_MEDIA_ITEM -> true
        else -> false
    }
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
}

internal fun shouldAutoResumeAfterBufferingRecovery(
    hasPendingResumeIntent: Boolean,
    isPlaying: Boolean,
    playWhenReady: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
    playbackState: Int
): Boolean {
    return hasPendingResumeIntent &&
=======
=======
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
    playbackState: Int,
    suppressionReason: Int = Player.PLAYBACK_SUPPRESSION_REASON_NONE,
): Boolean {
    return suppressionReason == Player.PLAYBACK_SUPPRESSION_REASON_NONE && hasPendingResumeIntent &&
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> afc6bf1da645395cb5f2a858e2f26da36fa6903c
        !isPlaying &&
        playbackState == Player.STATE_READY
}

internal fun shouldRestorePlayerVolumeOnResume(
    shouldResume: Boolean,
    currentVolume: Float,
    shouldEnsureAudible: Boolean = false
): Boolean {
    return currentVolume <= 0f && (shouldResume || shouldEnsureAudible)
}
