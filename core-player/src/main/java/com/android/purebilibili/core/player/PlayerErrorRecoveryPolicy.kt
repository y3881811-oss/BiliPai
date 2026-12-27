package com.android.purebilibili.core.player

import androidx.media3.common.PlaybackException

enum class PlayerErrorRecoveryAction {
    FALLBACK_PREMIUM_AUDIO,
    SWITCH_CDN,
    RETRY_NETWORK,
    RETRY_DECODER_FALLBACK,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    RETRY_PLAYER_TIMEOUT,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    RETRY_PLAYER_TIMEOUT,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    RETRY_PLAYER_TIMEOUT,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    RETRY_PLAYER_TIMEOUT,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    RETRY_PLAYER_TIMEOUT,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    RETRY_PLAYER_TIMEOUT,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    RETRY_NON_NETWORK,
    GIVE_UP
}

fun decidePlayerErrorRecovery(
    errorCode: Int,
    hasCdnAlternatives: Boolean,
    retryCount: Int,
    maxRetries: Int,
    cdnSwitchCount: Int,
    maxCdnSwitches: Int,
    isDecoderLikeFailure: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    isPremiumAudioFailure: Boolean = false
=======
    isPremiumAudioFailure: Boolean = false,
    isPlayerTimeoutFailure: Boolean = false,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    isPremiumAudioFailure: Boolean = false,
    isPlayerTimeoutFailure: Boolean = false,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    isPremiumAudioFailure: Boolean = false,
    isPlayerTimeoutFailure: Boolean = false,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    isPremiumAudioFailure: Boolean = false,
    isPlayerTimeoutFailure: Boolean = false,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    isPremiumAudioFailure: Boolean = false,
    isPlayerTimeoutFailure: Boolean = false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    isPremiumAudioFailure: Boolean = false,
    isPlayerTimeoutFailure: Boolean = false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
): PlayerErrorRecoveryAction {
    if (isPremiumAudioFailure) {
        return PlayerErrorRecoveryAction.FALLBACK_PREMIUM_AUDIO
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
    if (isPlayerTimeoutFailure || errorCode == PlaybackException.ERROR_CODE_TIMEOUT) {
        return if (retryCount < 1) {
            PlayerErrorRecoveryAction.RETRY_PLAYER_TIMEOUT
        } else {
            PlayerErrorRecoveryAction.GIVE_UP
        }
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
    return if (isNetworkPlaybackError(errorCode)) {
        when {
            hasCdnAlternatives && cdnSwitchCount < maxCdnSwitches -> PlayerErrorRecoveryAction.SWITCH_CDN
            retryCount < maxRetries -> PlayerErrorRecoveryAction.RETRY_NETWORK
            else -> PlayerErrorRecoveryAction.GIVE_UP
        }
    } else {
        when {
            isDecoderLikeFailure && retryCount < 2 -> PlayerErrorRecoveryAction.RETRY_DECODER_FALLBACK
            retryCount < 1 -> PlayerErrorRecoveryAction.RETRY_NON_NETWORK
            else -> PlayerErrorRecoveryAction.GIVE_UP
        }
    }
}

fun isNetworkPlaybackError(errorCode: Int): Boolean {
    return errorCode in listOf(
        PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED,
        PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT,
        PlaybackException.ERROR_CODE_IO_UNSPECIFIED,
        PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS,
        PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND
    )
}

fun isDecoderErrorCode(errorCode: Int): Boolean {
    return errorCode in listOf(
        PlaybackException.ERROR_CODE_DECODER_INIT_FAILED,
        PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED,
        PlaybackException.ERROR_CODE_DECODING_FAILED,
        PlaybackException.ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES,
        PlaybackException.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED,
        PlaybackException.ERROR_CODE_DECODING_RESOURCES_RECLAIMED,
    )
}

fun isDecoderLikeFailure(
    errorMessage: String?,
    causeClassName: String?,
    errorCode: Int = 0,
): Boolean {
    if (isDecoderErrorCode(errorCode)) return true
    val message = errorMessage.orEmpty().lowercase()
    val cause = causeClassName.orEmpty().lowercase()
    return message.contains("decoder") ||
        message.contains("mediacodec") ||
        message.contains("renderer") ||
        cause.contains("decoder") ||
        cause.contains("mediacodec") ||
        cause.contains("renderer")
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

fun isPlayerTimeoutFailure(
    errorMessage: String?,
    causeClassName: String?,
    causeMessage: String? = null,
    errorCode: Int = 0,
): Boolean {
    if (errorCode == PlaybackException.ERROR_CODE_TIMEOUT) return true
    val message = errorMessage.orEmpty().lowercase()
    val causeClass = causeClassName.orEmpty().lowercase()
    val cause = causeMessage.orEmpty().lowercase()
    return causeClass.contains("exotimeoutexception") ||
        message.contains("detaching surface timed out") ||
        cause.contains("detaching surface timed out") ||
        message.contains("setting foreground mode timed out") ||
        cause.contains("setting foreground mode timed out") ||
        message.contains("player release timed out") ||
        cause.contains("player release timed out")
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
