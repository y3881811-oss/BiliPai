package com.android.purebilibili.feature.video.ui.section

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import kotlin.test.Test
import kotlin.test.assertFalse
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
import androidx.compose.ui.geometry.Rect
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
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
import kotlin.test.assertTrue

class PlayerPageBackdropPolicyTest {
    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun morphHidesGlassCaptureWithoutChangingTheRetainedVideoSurface() {
        assertFalse(shouldCapturePlayerPageBackdrop(true, true, true, true, false, true))
        assertTrue(shouldUsePlayerPageTexture(true, true, false, true))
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
    fun interactionRateLastsUntilTheFinalGestureOrHintLeaves() {
        val capture = PlayerPageBackdropCapture()
        assertFalse(capture.feedbackVisible)
        capture.gestureGlassVisible.value = true
        assertTrue(capture.feedbackVisible)
        capture.feedbackConsumers = 2
        capture.gestureGlassVisible.value = false
        assertTrue(capture.feedbackVisible)
        capture.feedbackConsumers--
        assertTrue(capture.feedbackVisible)
        capture.feedbackConsumers--
        assertFalse(capture.feedbackVisible)
    }

    @Test
    fun overlappingFeedbackHoldsCaptureOnlyWhileVisibleAndAllowed() {
        fun capture(count: Int, allowed: Boolean = true, mini: Boolean = false) =
            shouldCapturePlayerPageBackdrop(
                glassSupported = true, controlsRequestCapture = false, controlsExitVisible = false,
                visualWorkActive = true, miniMode = mini, overlaysSuppressed = false,
                recordingAllowed = allowed, feedbackConsumers = count,
            )
        assertTrue(capture(2))
        assertTrue(capture(1))
        assertFalse(capture(0))
        assertFalse(capture(1, allowed = false))
        assertFalse(capture(1, mini = true))
    }

    @Test
    fun losingRecordingPermissionStopsEvenAnExitFadeWithoutChangingTheSurface() {
        for (controls in listOf(false, true)) {
            for (fading in listOf(false, true)) {
                fun capture(allowed: Boolean) = shouldCapturePlayerPageBackdrop(
                    glassSupported = true,
                    controlsRequestCapture = controls,
                    controlsExitVisible = fading,
                    visualWorkActive = true,
                    miniMode = false,
                    overlaysSuppressed = false,
                    recordingAllowed = allowed,
                )
                assertFalse(capture(false))
                if (controls || fading) assertTrue(capture(true)) else assertFalse(capture(true))
            }
        }
        assertFalse(shouldUsePlayerPageTexture(hdr = false, existingTextureRequest = false))
    }

    @Test
    fun morphHidesGlassCaptureWithoutChangingTheRetainedVideoSurface() {
        assertFalse(shouldCapturePlayerPageBackdrop(true, true, true, true, false, true))
        assertTrue(shouldUsePlayerPageTexture(hdr = false, existingTextureRequest = true))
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
        // 取消返回，控制层可见时立刻恢复；普通淡出尾段仍允许采样。
        assertTrue(shouldCapturePlayerPageBackdrop(true, true, false, true, false, false))
        assertTrue(shouldCapturePlayerPageBackdrop(true, false, true, true, false, false))
        assertFalse(shouldCapturePlayerPageBackdrop(true, false, false, true, false, false))
    }

    @Test
    fun backgroundAndMiniPlayerCannotResumePageSampling() {
        assertFalse(shouldCapturePlayerPageBackdrop(true, true, true, false, false, false))
        assertFalse(shouldCapturePlayerPageBackdrop(true, true, true, true, true, false))
        assertFalse(shouldCapturePlayerPageBackdrop(false, true, true, true, false, false))
    }

    @Test
    fun onlySupportedPlayerSurfacesUsePageGlass() {
        fun supported(
            enabled: Boolean = true,
            fullscreen: Boolean = true,
            portrait: Boolean = false,
            hdr: Boolean = false,
            anime4k: Boolean = false,
            audio: Boolean = false,
            pip: Boolean = false,
            inline: Boolean = false,
        ) = supportsPlayerPageGlass(enabled, fullscreen, portrait, hdr, anime4k, audio, pip, inline)

        assertTrue(supported())
        assertTrue(supported(fullscreen = false, inline = true))
        assertFalse(supported(fullscreen = false, inline = true, enabled = false))
        assertFalse(supported(fullscreen = false, inline = true, hdr = true))
        assertTrue(supported(fullscreen = false, inline = true, portrait = true))
        assertFalse(supported(enabled = false))
        assertFalse(supported(fullscreen = false))
        assertTrue(supported(portrait = true))
        assertFalse(supported(hdr = true))
        assertFalse(supported(anime4k = true))
        assertFalse(supported(audio = true))
        assertFalse(supported(pip = true))
<<<<<<< HEAD
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun hdrOverridesEveryTextureRequestIncludingRetainedGlass() {
        for (glass in listOf(false, true)) {
            for (retained in listOf(false, true)) {
                for (existing in listOf(false, true)) {
                    assertFalse(shouldUsePlayerPageTexture(glass, retained, true, existing))
                }
            }
        }
    }

    @Test
    fun sdrRetainsTextureAfterGlassExitAndHonorsOtherTextureUsers() {
        assertTrue(shouldUsePlayerPageTexture(true, false, false, false))
        assertTrue(shouldUsePlayerPageTexture(false, true, false, false))
        assertTrue(shouldUsePlayerPageTexture(false, false, false, true))
        assertFalse(shouldUsePlayerPageTexture(false, false, false, false))
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
    fun glassRecordingDoesNotRequireTextureOrWindowDanmaku() {
        assertTrue(shouldCapturePlayerPageBackdrop(true, true, false, true, false, false))
        val texture = shouldUsePlayerPageTexture(hdr = false, existingTextureRequest = false)
        assertFalse(texture)
        assertTrue(
            com.android.purebilibili.feature.video.danmaku.shouldUseIndependentDanmakuSurface(
                useTextureVideoSurface = texture,
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======

        assertTrue(resolvePlayerGestureLevelGlassEnabled(playerGlassEnabled = true, isInPipMode = false))
        assertFalse(resolvePlayerGestureLevelGlassEnabled(playerGlassEnabled = false, isInPipMode = false))
        assertFalse(resolvePlayerGestureLevelGlassEnabled(playerGlassEnabled = true, isInPipMode = true))
    }

    @Test
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun glassUsesTextureForSdrAndKeepsSurfaceForHdr() {
        assertTrue(shouldCapturePlayerPageBackdrop(true, true, false, true, false, false))
        val sdrGlassTexture = shouldUsePlayerPageTexture(
            hdr = false,
            existingTextureRequest = false,
            glassSupported = true,
        )
        assertTrue(sdrGlassTexture)
        assertFalse(
            com.android.purebilibili.feature.video.danmaku.shouldUseIndependentDanmakuSurface(
                useTextureVideoSurface = sdrGlassTexture,
                anime4kActive = false,
                isInPipMode = false,
                sdkInt = android.os.Build.VERSION_CODES.TIRAMISU,
                preferCompatibleTextureSurface = false,
            )
        )
        val glassOffTexture = shouldUsePlayerPageTexture(
            hdr = false,
            existingTextureRequest = false,
            glassSupported = false,
        )
        assertFalse(glassOffTexture)
        assertTrue(
            com.android.purebilibili.feature.video.danmaku.shouldUseIndependentDanmakuSurface(
                useTextureVideoSurface = glassOffTexture,
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                anime4kActive = false,
                isInPipMode = false,
                sdkInt = android.os.Build.VERSION_CODES.TIRAMISU,
                preferCompatibleTextureSurface = false,
            )
        )
        assertTrue(shouldUsePlayerPageTexture(hdr = false, existingTextureRequest = true))
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertFalse(shouldUsePlayerPageTexture(hdr = true, existingTextureRequest = true))
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        assertFalse(shouldUsePlayerPageTexture(hdr = true, existingTextureRequest = true, glassSupported = true))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        assertFalse(shouldUsePlayerPageTexture(hdr = true, existingTextureRequest = true, glassSupported = true))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        assertFalse(shouldUsePlayerPageTexture(hdr = true, existingTextureRequest = true, glassSupported = true))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Test
    fun inWindowFullscreenKeepsSdrTextureWithPlayerGlassOff() {
        fun usesTexture(hdr: Boolean) = shouldUsePlayerPageTexture(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            glassSupported = false,
            retainedGlassTexture = false,
=======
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
            hdr = hdr,
            existingTextureRequest = false,
            inWindowFullscreenHost = true,
        )

        assertTrue(usesTexture(hdr = false))
        assertFalse(usesTexture(hdr = true))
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
    fun surfaceGlassBoundsPreferLiveViewportOverStaleCapturedBounds() {
        val collapsedCapture = Rect(left = 270f, top = 110f, right = 810f, bottom = 414f)
        val expandedLive = Rect(left = 0f, top = 110f, right = 1080f, bottom = 717f)

        assertEquals(
            expandedLive,
            resolvePlayerSurfaceGlassBounds(liveBounds = expandedLive, capturedBounds = collapsedCapture),
        )
        assertEquals(
            collapsedCapture,
            resolvePlayerSurfaceGlassBounds(liveBounds = null, capturedBounds = collapsedCapture),
        )
        assertEquals(
            collapsedCapture,
            resolvePlayerSurfaceGlassBounds(liveBounds = Rect.Zero, capturedBounds = collapsedCapture),
        )
        assertNull(resolvePlayerSurfaceGlassBounds(liveBounds = Rect.Zero, capturedBounds = Rect.Zero))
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
