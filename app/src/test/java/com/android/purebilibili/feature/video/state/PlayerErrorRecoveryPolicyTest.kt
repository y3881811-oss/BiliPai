package com.android.purebilibili.feature.video.state

import androidx.media3.common.PlaybackException
import kotlin.test.Test
import kotlin.test.assertEquals

class PlayerErrorRecoveryPolicyTest {

    @Test
    fun networkErrorPrefersCdnSwitchWhenAlternativesExist() {
        val action = decidePlayerErrorRecovery(
            errorCode = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT,
            hasCdnAlternatives = true,
            retryCount = 0,
            maxRetries = 3,
            cdnSwitchCount = 0,
            maxCdnSwitches = 2,
            isDecoderLikeFailure = false
        )

        assertEquals(PlayerErrorRecoveryAction.SWITCH_CDN, action)
    }

    @Test
    fun networkErrorRetriesWhenNoCdnAlternatives() {
        val action = decidePlayerErrorRecovery(
            errorCode = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT,
            hasCdnAlternatives = false,
            retryCount = 0,
            maxRetries = 3,
            cdnSwitchCount = 2,
            maxCdnSwitches = 2,
            isDecoderLikeFailure = false
        )

        assertEquals(PlayerErrorRecoveryAction.RETRY_NETWORK, action)
    }

    @Test
    fun decoderLikeFailureFallsBackToSafeCodecFirst() {
        val action = decidePlayerErrorRecovery(
            errorCode = PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK,
            hasCdnAlternatives = false,
            retryCount = 0,
            maxRetries = 3,
            cdnSwitchCount = 0,
            maxCdnSwitches = 2,
            isDecoderLikeFailure = true
        )

        assertEquals(PlayerErrorRecoveryAction.RETRY_DECODER_FALLBACK, action)
    }

    @Test
    fun premiumAudioFailureBypassesGenericRetryLoop() {
        val action = decidePlayerErrorRecovery(
            errorCode = PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK,
            hasCdnAlternatives = true,
            retryCount = 0,
            maxRetries = 3,
            cdnSwitchCount = 0,
            maxCdnSwitches = 2,
            isDecoderLikeFailure = false,
            isPremiumAudioFailure = true
        )

        assertEquals(PlayerErrorRecoveryAction.FALLBACK_PREMIUM_AUDIO, action)
    }

    @Test
    fun decoderLikeFailureAllowsSecondaryThenAvcFallback() {
        val secondFallback = decidePlayerErrorRecovery(
            errorCode = PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK,
            hasCdnAlternatives = false,
            retryCount = 1,
            maxRetries = 3,
            cdnSwitchCount = 0,
            maxCdnSwitches = 2,
            isDecoderLikeFailure = true
        )
        val exhausted = decidePlayerErrorRecovery(
            errorCode = PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK,
            hasCdnAlternatives = false,
            retryCount = 2,
            maxRetries = 3,
            cdnSwitchCount = 0,
            maxCdnSwitches = 2,
            isDecoderLikeFailure = true
        )

        assertEquals(PlayerErrorRecoveryAction.RETRY_DECODER_FALLBACK, secondFallback)
        assertEquals(PlayerErrorRecoveryAction.GIVE_UP, exhausted)
    }

    @Test
    fun nonNetworkNonDecoderRetriesOnce() {
        val action = decidePlayerErrorRecovery(
            errorCode = PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK,
            hasCdnAlternatives = false,
            retryCount = 0,
            maxRetries = 3,
            cdnSwitchCount = 0,
            maxCdnSwitches = 2,
            isDecoderLikeFailure = false
        )

        assertEquals(PlayerErrorRecoveryAction.RETRY_NON_NETWORK, action)
    }

    @Test
    fun givesUpWhenRetryBudgetExhausted() {
        val action = decidePlayerErrorRecovery(
            errorCode = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT,
            hasCdnAlternatives = false,
            retryCount = 3,
            maxRetries = 3,
            cdnSwitchCount = 2,
            maxCdnSwitches = 2,
            isDecoderLikeFailure = false
        )

        assertEquals(PlayerErrorRecoveryAction.GIVE_UP, action)
    }

    @Test
    fun detectsDecoderLikeFailureFromMessageAndCauseHints() {
        val fromMessage = isDecoderLikeFailure(
            errorMessage = "Decoder init failed: OMX.qcom.video.decoder.hevc",
            causeClassName = null
        )
        val fromCause = isDecoderLikeFailure(
            errorMessage = null,
            causeClassName = "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer\$DecoderInitializationException"
        )

        assertEquals(true, fromMessage)
        assertEquals(true, fromCause)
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

    @Test
    fun detectsPlayerTimeoutFailureWithoutConfusingNetworkTimeout() {
        assertEquals(
            true,
            isPlayerTimeoutFailure(
                errorMessage = "Unexpected runtime error",
                causeClassName = null,
                causeMessage = null,
                errorCode = PlaybackException.ERROR_CODE_TIMEOUT,
            )
        )
        assertEquals(
            true,
            isPlayerTimeoutFailure(
                errorMessage = "Unexpected runtime error",
                causeClassName = "androidx.media3.exoplayer.ExoTimeoutException",
                causeMessage = "Detaching surface timed out.",
                errorCode = PlaybackException.ERROR_CODE_UNSPECIFIED,
            )
        )
        assertEquals(
            true,
            isPlayerTimeoutFailure(
                errorMessage = "Detaching surface timed out.",
                causeClassName = null,
                causeMessage = null,
                errorCode = PlaybackException.ERROR_CODE_UNSPECIFIED,
            )
        )
        assertEquals(
            false,
            isPlayerTimeoutFailure(
                errorMessage = "Read timed out",
                causeClassName = "java.net.SocketTimeoutException",
                causeMessage = "timeout",
                errorCode = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT,
            )
        )
    }

    @Test
    fun playerTimeoutNeverSwitchesCdnAndRetriesAtMostOnce() {
        val firstAttempt = decidePlayerErrorRecovery(
            errorCode = PlaybackException.ERROR_CODE_TIMEOUT,
            hasCdnAlternatives = true,
            retryCount = 0,
            maxRetries = 3,
            cdnSwitchCount = 0,
            maxCdnSwitches = 2,
            isDecoderLikeFailure = false,
            isPlayerTimeoutFailure = true,
        )
        val exhausted = decidePlayerErrorRecovery(
            errorCode = PlaybackException.ERROR_CODE_TIMEOUT,
            hasCdnAlternatives = true,
            retryCount = 1,
            maxRetries = 3,
            cdnSwitchCount = 0,
            maxCdnSwitches = 2,
            isDecoderLikeFailure = false,
            isPlayerTimeoutFailure = true,
        )

        assertEquals(PlayerErrorRecoveryAction.RETRY_PLAYER_TIMEOUT, firstAttempt)
        assertEquals(PlayerErrorRecoveryAction.GIVE_UP, exhausted)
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
