package com.android.purebilibili.feature.video.screen

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.animation.core.Animatable
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.animation.core.Animatable
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.animation.core.Animatable
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.animation.core.Animatable
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.animation.core.Animatable
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.animation.core.Animatable
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import com.android.purebilibili.core.ui.transition.VideoCardSourceLayout
import com.android.purebilibili.core.ui.transition.VideoCardTransitionBackgroundPhase
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LargeScreenVideoReturnPolicyTest {
    @Test
    fun sidePaneDragExpandsOnlyThePlayerViewportAtTheFingerProgress() {
        assertEquals(1200, resolveLargeScreenSidePanelRevealWidthPx(900, 1500, 0.5f))
        assertEquals(900, resolveLargeScreenSidePanelRevealWidthPx(900, 1500, 0f))
        assertEquals(1500, resolveLargeScreenSidePanelRevealWidthPx(900, 1500, 1f))
    }

    @Test
    fun openingStartsAtSourceAndReleasesIntoDetailViewport() {
        assertEquals(1f, progress(VideoCardTransitionBackgroundPhase.OPENING, depth = 0f))
        assertEquals(0f, progress(VideoCardTransitionBackgroundPhase.OPENING, depth = 1f))
    }

    @Test
    fun horizontalMediaUsesTheSameHandoffAsSourceInformation() {
        assertEquals(0.4f, resolveLargeScreenVideoReturnMediaProgress(
            hasLandingGeometry = true,
            phase = VideoCardTransitionBackgroundPhase.RETURNING,
            isReturning = true,
            isCommittedReturn = false,
            depth = 0.5f,
            sourceLayout = VideoCardSourceLayout.SIDE_BY_SIDE,
            sourceChromeAlpha = 0.4f,
        ))
    }

    @Test
    fun compactBarReachesItsGeometryBeforeTextAndControlsAppear() {
        val mediaProgress = resolveLargeScreenVideoReturnMediaProgress(
            hasLandingGeometry = true,
            phase = VideoCardTransitionBackgroundPhase.RETURNING,
            isReturning = true,
            isCommittedReturn = true,
            depth = 0.18f,
            sourceLayout = VideoCardSourceLayout.SIDE_BY_SIDE,
            sourceChromeAlpha = 0f,
            isNowPlayingBar = true,
        )
        assertEquals(1f, mediaProgress, 0.0001f)
    }

    @Test
    fun cancelledReturnRestoresTheDetailViewport() {
        val returning = progress(VideoCardTransitionBackgroundPhase.RETURNING, returning = true, depth = 0f)
        assertTrue(returning > 0f)
        assertEquals(0f, progress(VideoCardTransitionBackgroundPhase.HELD))
        assertFalse(shouldHideLargeScreenVideoAfterReturn(false, VideoCardTransitionBackgroundPhase.IDLE))
    }

    @Test
    fun committedReturnKeepsLandingGeometryAndYieldsDrawingToList() {
        assertEquals(1f, progress(VideoCardTransitionBackgroundPhase.IDLE, committed = true))
        assertTrue(shouldHideLargeScreenVideoAfterReturn(true, VideoCardTransitionBackgroundPhase.IDLE))
        assertFalse(shouldHideLargeScreenVideoAfterReturn(true, VideoCardTransitionBackgroundPhase.RETURNING))
    }

    @Test
    fun missingSourceGeometryLeavesPlayerUntouched() {
        assertEquals(0f, resolveLargeScreenVideoReturnMediaProgress(
            hasLandingGeometry = false,
            phase = VideoCardTransitionBackgroundPhase.RETURNING,
            isReturning = true,
            isCommittedReturn = true,
            depth = 0f,
            sourceLayout = VideoCardSourceLayout.SIDE_BY_SIDE,
        ))
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun inWindowFullscreenEnterAndExitMorphUniformlyBetweenInlineSlotAndWindow() {
=======
    fun inWindowFullscreenEnterAndExitMatchActualInlineAndWindowBounds() {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    fun inWindowFullscreenEnterAndExitMatchActualInlineAndWindowBounds() {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    fun inWindowFullscreenEnterAndExitMatchActualInlineAndWindowBounds() {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    fun inWindowFullscreenEnterAndExitMatchActualInlineAndWindowBounds() {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    fun inWindowFullscreenEnterAndExitMatchActualInlineAndWindowBounds() {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    fun inWindowFullscreenEnterAndExitMatchActualInlineAndWindowBounds() {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val windowSize = Size(1280f, 800f)
        val inlineBounds = Rect(0f, 0f, 800f, 450f)

        val enterStart = resolveLargeScreenFullscreenEnterFrame(
            inlineBounds = inlineBounds,
            windowSize = windowSize,
            progress = 0f,
            reducedMotion = false,
        )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertEquals(800f / 1280f, enterStart.scale, 0.001f)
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
        assertEquals(800f / 1280f, enterStart.scaleX, 0.001f)
        assertEquals(450f / 800f, enterStart.scaleY, 0.001f)
        assertEquals(inlineBounds.width, windowSize.width * enterStart.scaleX, 0.001f)
        assertEquals(inlineBounds.height, windowSize.height * enterStart.scaleY, 0.001f)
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
        assertEquals(inlineBounds.center.x - 640f, enterStart.translationXPx, 0.001f)
        assertEquals(inlineBounds.center.y - 400f, enterStart.translationYPx, 0.001f)
        assertTrue(enterStart.clip && enterStart.cornerRadiusDp > 0f)

        val enterEnd = resolveLargeScreenFullscreenEnterFrame(
            inlineBounds = inlineBounds,
            windowSize = windowSize,
            progress = 1f,
            reducedMotion = false,
        )
        assertEquals(LargeScreenFullscreenLayerFrame.Identity, enterEnd)
        assertEquals(
            LargeScreenFullscreenLayerFrame.Identity,
            resolveLargeScreenFullscreenEnterFrame(inlineBounds, windowSize, 0.3f, reducedMotion = true),
        )

        val exitStart = resolveLargeScreenFullscreenExitFrame(
            inlineBounds = inlineBounds,
            windowSize = windowSize,
            progress = 0f,
            reducedMotion = false,
        )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertEquals(1280f / 800f, exitStart.scale, 0.001f)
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
        assertEquals(1280f / 800f, exitStart.scaleX, 0.001f)
        assertEquals(800f / 450f, exitStart.scaleY, 0.001f)
        assertEquals(windowSize.width, inlineBounds.width * exitStart.scaleX, 0.001f)
        assertEquals(windowSize.height, inlineBounds.height * exitStart.scaleY, 0.001f)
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
        assertEquals(640f - inlineBounds.center.x, exitStart.translationXPx, 0.001f)
        assertEquals(400f - inlineBounds.center.y, exitStart.translationYPx, 0.001f)
        assertEquals(
            LargeScreenFullscreenLayerFrame.Identity,
            resolveLargeScreenFullscreenExitFrame(inlineBounds, windowSize, 1f, reducedMotion = false),
        )

        assertEquals(
            0f,
            resolveLargeScreenFullscreenExitChromeAlpha(
                LargeScreenFullscreenMorphDirection.Exiting,
                progress = 0.2f,
                reducedMotion = false,
            ),
            0.001f,
        )
        assertEquals(
            1f,
            resolveLargeScreenFullscreenExitChromeAlpha(
                LargeScreenFullscreenMorphDirection.Exiting,
                progress = 1f,
                reducedMotion = false,
            ),
            0.001f,
        )
        assertEquals(
            1f,
            resolveLargeScreenFullscreenExitChromeAlpha(
                LargeScreenFullscreenMorphDirection.Entering,
                progress = 0f,
                reducedMotion = false,
            ),
            0.001f,
        )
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
    fun rapidFullscreenTogglesRestartInsteadOfReusingStaleAnimationDirection() {
        fun phase(
            previousFullscreen: Boolean,
            direction: LargeScreenFullscreenMorphDirection,
            targetFullscreen: Boolean,
        ) = resolveLargeScreenFullscreenLayerPhase(
            transitionEnabled = true,
            surfaceTransformSupported = true,
            reducedMotion = false,
            previousFullscreen = previousFullscreen,
            direction = direction,
            targetFullscreen = targetFullscreen,
        )

        assertEquals(
            LargeScreenFullscreenLayerPhase.Start,
            phase(
                previousFullscreen = false,
                direction = LargeScreenFullscreenMorphDirection.None,
                targetFullscreen = true,
            ),
        )
        assertEquals(
            LargeScreenFullscreenLayerPhase.Start,
            phase(
                previousFullscreen = true,
                direction = LargeScreenFullscreenMorphDirection.Entering,
                targetFullscreen = false,
            ),
        )
        assertEquals(
            LargeScreenFullscreenLayerPhase.Start,
            phase(
                previousFullscreen = false,
                direction = LargeScreenFullscreenMorphDirection.Exiting,
                targetFullscreen = true,
            ),
        )
        assertEquals(
            LargeScreenFullscreenLayerPhase.Animated,
            phase(
                previousFullscreen = true,
                direction = LargeScreenFullscreenMorphDirection.Entering,
                targetFullscreen = true,
            ),
        )
        assertEquals(
            LargeScreenFullscreenLayerPhase.Identity,
            phase(
                previousFullscreen = true,
                direction = LargeScreenFullscreenMorphDirection.None,
                targetFullscreen = true,
            ),
        )
    }

    @Test
    fun cancelledFullscreenTransitionCannotClearTheNewerDirection() {
        val state = LargeScreenInWindowFullscreenMotionState(
            progress = Animatable(1f),
            initialReducedMotion = false,
        )
        val cancelledGeneration = state.beginTransition()
        val activeGeneration = state.beginTransition()
        state.direction = LargeScreenFullscreenMorphDirection.Exiting

        state.finishTransition(cancelledGeneration)
        assertEquals(LargeScreenFullscreenMorphDirection.Exiting, state.direction)

        state.finishTransition(activeGeneration)
        assertEquals(LargeScreenFullscreenMorphDirection.None, state.direction)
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
    private fun progress(
        phase: VideoCardTransitionBackgroundPhase,
        returning: Boolean = false,
        committed: Boolean = false,
        depth: Float = 1f,
    ) = resolveLargeScreenVideoReturnMediaProgress(
        hasLandingGeometry = true,
        phase = phase,
        isReturning = returning,
        isCommittedReturn = committed,
        depth = depth,
        sourceLayout = VideoCardSourceLayout.SIDE_BY_SIDE,
    )
}
