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
    return !playWhenReady && reason == Player.PLAY_WHEN_READY_CHANGE_REASON_USER_REQUEST
=======
    // 缓冲中拔耳机、失去焦点或收到外部暂停后，旧播放意图不再有效。
    return !playWhenReady && when (reason) {
        Player.PLAY_WHEN_READY_CHANGE_REASON_USER_REQUEST,
        Player.PLAY_WHEN_READY_CHANGE_REASON_AUDIO_FOCUS_LOSS,
        Player.PLAY_WHEN_READY_CHANGE_REASON_AUDIO_BECOMING_NOISY,
        Player.PLAY_WHEN_READY_CHANGE_REASON_REMOTE,
        Player.PLAY_WHEN_READY_CHANGE_REASON_END_OF_MEDIA_ITEM -> true
        else -> false
    }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
}

internal fun shouldAutoResumeAfterBufferingRecovery(
    hasPendingResumeIntent: Boolean,
    isPlaying: Boolean,
    playWhenReady: Boolean,
<<<<<<< HEAD
    playbackState: Int
): Boolean {
    return hasPendingResumeIntent &&
=======
    playbackState: Int,
    suppressionReason: Int = Player.PLAYBACK_SUPPRESSION_REASON_NONE,
): Boolean {
    return suppressionReason == Player.PLAYBACK_SUPPRESSION_REASON_NONE && hasPendingResumeIntent &&
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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
