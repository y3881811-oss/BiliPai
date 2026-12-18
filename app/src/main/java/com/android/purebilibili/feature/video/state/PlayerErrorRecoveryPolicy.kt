package com.android.purebilibili.feature.video.state

import androidx.media3.common.PlaybackException

internal typealias PlayerErrorRecoveryAction = com.android.purebilibili.core.player.PlayerErrorRecoveryAction
<<<<<<< HEAD
internal fun decidePlayerErrorRecovery(errorCode: Int, hasCdnAlternatives: Boolean, retryCount: Int, maxRetries: Int,
    cdnSwitchCount: Int, maxCdnSwitches: Int, isDecoderLikeFailure: Boolean, isPremiumAudioFailure: Boolean = false) =
    com.android.purebilibili.core.player.decidePlayerErrorRecovery(errorCode, hasCdnAlternatives, retryCount, maxRetries,
        cdnSwitchCount, maxCdnSwitches, isDecoderLikeFailure, isPremiumAudioFailure)
internal fun isNetworkPlaybackError(errorCode: Int) = com.android.purebilibili.core.player.isNetworkPlaybackError(errorCode)
internal fun isDecoderLikeFailure(errorMessage: String?, causeClassName: String?, errorCode: Int = 0) =
    com.android.purebilibili.core.player.isDecoderLikeFailure(errorMessage, causeClassName, errorCode)
=======
internal fun decidePlayerErrorRecovery(
    errorCode: Int,
    hasCdnAlternatives: Boolean,
    retryCount: Int,
    maxRetries: Int,
    cdnSwitchCount: Int,
    maxCdnSwitches: Int,
    isDecoderLikeFailure: Boolean,
    isPremiumAudioFailure: Boolean = false,
    isPlayerTimeoutFailure: Boolean = false,
) = com.android.purebilibili.core.player.decidePlayerErrorRecovery(
    errorCode,
    hasCdnAlternatives,
    retryCount,
    maxRetries,
    cdnSwitchCount,
    maxCdnSwitches,
    isDecoderLikeFailure,
    isPremiumAudioFailure,
    isPlayerTimeoutFailure,
)
internal fun isNetworkPlaybackError(errorCode: Int) = com.android.purebilibili.core.player.isNetworkPlaybackError(errorCode)
internal fun isDecoderLikeFailure(errorMessage: String?, causeClassName: String?, errorCode: Int = 0) =
    com.android.purebilibili.core.player.isDecoderLikeFailure(errorMessage, causeClassName, errorCode)
internal fun isPlayerTimeoutFailure(
    errorMessage: String?,
    causeClassName: String?,
    causeMessage: String? = null,
    errorCode: Int = 0,
) = com.android.purebilibili.core.player.isPlayerTimeoutFailure(errorMessage, causeClassName, causeMessage, errorCode)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
