package com.android.purebilibili.feature.video.state

import androidx.media3.common.PlaybackException

internal typealias PlayerErrorRecoveryAction = com.android.purebilibili.core.player.PlayerErrorRecoveryAction
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal fun decidePlayerErrorRecovery(errorCode: Int, hasCdnAlternatives: Boolean, retryCount: Int, maxRetries: Int,
    cdnSwitchCount: Int, maxCdnSwitches: Int, isDecoderLikeFailure: Boolean, isPremiumAudioFailure: Boolean = false) =
    com.android.purebilibili.core.player.decidePlayerErrorRecovery(errorCode, hasCdnAlternatives, retryCount, maxRetries,
        cdnSwitchCount, maxCdnSwitches, isDecoderLikeFailure, isPremiumAudioFailure)
internal fun isNetworkPlaybackError(errorCode: Int) = com.android.purebilibili.core.player.isNetworkPlaybackError(errorCode)
internal fun isDecoderLikeFailure(errorMessage: String?, causeClassName: String?, errorCode: Int = 0) =
    com.android.purebilibili.core.player.isDecoderLikeFailure(errorMessage, causeClassName, errorCode)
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
