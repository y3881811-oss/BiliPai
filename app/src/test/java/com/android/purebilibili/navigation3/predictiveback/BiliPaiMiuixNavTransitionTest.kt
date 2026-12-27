package com.android.purebilibili.navigation3.predictiveback

import kotlin.test.Test
import kotlin.test.assertEquals
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import kotlin.test.assertFalse
import kotlin.test.assertTrue
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import kotlin.test.assertFalse
import kotlin.test.assertTrue
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import kotlin.test.assertFalse
import kotlin.test.assertTrue
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import kotlin.test.assertFalse
import kotlin.test.assertTrue
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import kotlin.test.assertFalse
import kotlin.test.assertTrue
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import kotlin.test.assertFalse
import kotlin.test.assertTrue
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import top.yukonga.miuix.kmp.nav.runtime.NavChange
import top.yukonga.miuix.kmp.nav.transition.NavGesture
import top.yukonga.miuix.kmp.nav.transition.NavRole
import top.yukonga.miuix.kmp.nav.transition.NavSettle
import top.yukonga.miuix.kmp.nav.transition.NavSettlePhase
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import top.yukonga.miuix.kmp.nav.transition.NavSettleSpec
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import top.yukonga.miuix.kmp.nav.transition.NavSettleSpec
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import top.yukonga.miuix.kmp.nav.transition.NavSettleSpec
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import top.yukonga.miuix.kmp.nav.transition.NavSettleSpec
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import top.yukonga.miuix.kmp.nav.transition.NavSettleSpec
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import top.yukonga.miuix.kmp.nav.transition.NavSettleSpec
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import top.yukonga.miuix.kmp.nav.transition.NavSwipeEdge
import top.yukonga.miuix.kmp.nav.transition.NavTransitionScope
import top.yukonga.miuix.kmp.nav.transition.NavTransitions

class BiliPaiMiuixNavTransitionTest {

    @Test
    fun coveredPageBlurStartsStrongAndClearsWithNavigationDepth() {
        assertEquals(0f, resolveMiuixNavCoveredBlurProgress(-1f))
        assertEquals(0f, resolveMiuixNavCoveredBlurProgress(0f))
        assertEquals(0.25f, resolveMiuixNavCoveredBlurProgress(0.25f))
        assertEquals(0.5f, resolveMiuixNavCoveredBlurProgress(0.5f))
        assertEquals(1f, resolveMiuixNavCoveredBlurProgress(1f))
        assertEquals(1f, resolveMiuixNavCoveredBlurProgress(2f))
        assertEquals(0f, resolveMiuixNavCoveredBlurProgress(Float.NaN))
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun coveredPageBlurUsesFineContinuousStepsDownToOnePixelBeforeFading() {
        val mid = resolveMiuixNavCoveredBlurFrame(
            progress = 26.5f / 54f,
            density = 3f,
            isLightBackground = false,
            sdkInt = 35,
        )
        val tail = resolveMiuixNavCoveredBlurFrame(
            progress = 2f / 54f,
            density = 3f,
            isLightBackground = false,
            sdkInt = 35,
        )
        val subPixel = resolveMiuixNavCoveredBlurFrame(
            progress = 0.5f / 54f,
            density = 3f,
            isLightBackground = false,
            sdkInt = 35,
        )
        assertEquals(26.5f, mid.radiusPx, 0.01f)
        assertEquals(1f, mid.alpha, 0.001f)
        assertEquals(2f, tail.radiusPx, 0.01f)
        assertEquals(1f, tail.alpha, 0.001f)
        assertEquals(1f, subPixel.radiusPx, 0.01f)
        assertTrue(subPixel.alpha in 0.45f..0.55f)
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun blurWrapperPreservesEachStylesSettleTiming() {
        val styles = listOf(
            BiliPaiPredictiveBackAnimationStyle.AOSP to AospNavTransition,
            BiliPaiPredictiveBackAnimationStyle.SCALE to
                scaleNavTransition(BiliPaiPredictiveBackExitDirection.ALWAYS_RIGHT),
            BiliPaiPredictiveBackAnimationStyle.CLASSIC to ClassicNavTransition,
            BiliPaiPredictiveBackAnimationStyle.MIUIX to NavTransitions.MiuixDefault,
            BiliPaiPredictiveBackAnimationStyle.IOS to IosPageNavTransition,
            BiliPaiPredictiveBackAnimationStyle.CIRCULAR_REVEAL to CircularRevealNavTransition,
            BiliPaiPredictiveBackAnimationStyle.SIZE to SizePageNavTransition,
            BiliPaiPredictiveBackAnimationStyle.SHARED_AXIS to SharedAxisPageNavTransition,
            BiliPaiPredictiveBackAnimationStyle.ZOOM to
                pagePresetNavTransition(BiliPaiPredictiveBackAnimationStyle.ZOOM),
            BiliPaiPredictiveBackAnimationStyle.FADE to
                pagePresetNavTransition(BiliPaiPredictiveBackAnimationStyle.FADE),
        )
        for ((style, base) in styles) {
            for (blurEnabled in listOf(false, true)) {
                val wrapped = biliPaiMiuixNavTransition(
                    animation = style,
                    exitDirection = BiliPaiPredictiveBackExitDirection.ALWAYS_RIGHT,
                    isLightBackground = false,
                    miuixTransitionBlurEnabled = blurEnabled,
                    miuixPredictiveBackProgressEnabled = false,
                )
                assertEquals(base.motion.programmatic, wrapped.motion.programmatic, "$style programmatic")
                assertEquals(base.motion.commit, wrapped.motion.commit, "$style commit")
                assertEquals(base.motion.cancel, wrapped.motion.cancel, "$style cancel")
                assertEquals(base.handlesOwnClipping, wrapped.handlesOwnClipping, "$style clipping")
            }
        }
    }

    @Test
    fun aospCommitScrimUsesItsReleaseClockRatherThanPageDepth() {
        val wrapped = biliPaiMiuixNavTransition(
            animation = BiliPaiPredictiveBackAnimationStyle.AOSP,
            exitDirection = BiliPaiPredictiveBackExitDirection.ALWAYS_RIGHT,
            isLightBackground = false,
        )
        val scope = object : NavTransitionScope {
            override val relativeDepth = 0.6f
            override val role = NavRole.Covered
            override val change = NavChange.Pop
            override val gesture = NavGesture(0.4f, NavSwipeEdge.Left, 500f)
            override val settle = object : NavSettle {
                override val phase = NavSettlePhase.Commit
                override val releaseVelocity = 0f
                override val elapsedMillis = 110f
            }
            override val layoutSize = IntSize(1080, 2400)
            override val layoutDirection = LayoutDirection.Ltr
            override val density = Density(3f)
        }
        assertEquals(0.5f, wrapped.scrimFraction(scope), 0.0001f)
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
    fun pagePresetClippingAvoidsAsymmetricLeadingClipOnVerticalLeftAndFadeStyles() {
        assertTrue(pagePresetUsesHostCornerClip(BiliPaiPredictiveBackAnimationStyle.ZOOM))
        assertTrue(pagePresetUsesHostCornerClip(BiliPaiPredictiveBackAnimationStyle.RIGHT_TO_LEFT))
        assertTrue(pagePresetUsesHostCornerClip(BiliPaiPredictiveBackAnimationStyle.RIGHT_TO_LEFT_FADE))
        assertFalse(pagePresetNavTransition(BiliPaiPredictiveBackAnimationStyle.ZOOM).handlesOwnClipping)

        for (style in listOf(
            BiliPaiPredictiveBackAnimationStyle.LEFT_TO_RIGHT,
            BiliPaiPredictiveBackAnimationStyle.LEFT_TO_RIGHT_FADE,
            BiliPaiPredictiveBackAnimationStyle.UP_TO_DOWN,
            BiliPaiPredictiveBackAnimationStyle.DOWN_TO_UP,
            BiliPaiPredictiveBackAnimationStyle.FADE,
            BiliPaiPredictiveBackAnimationStyle.FADE_IN,
        )) {
            assertFalse(pagePresetUsesHostCornerClip(style), "$style host clip")
            assertTrue(pagePresetNavTransition(style).handlesOwnClipping, "$style own clip")
        }
    }

    @Test
    fun aospPredictiveHorizontalSignMirrorsRightEdgeSwipeAndRtlFallback() {
        assertEquals(1f, resolveAospPredictiveHorizontalSign(NavSwipeEdge.Left, isRtl = false))
        assertEquals(-1f, resolveAospPredictiveHorizontalSign(NavSwipeEdge.Right, isRtl = false))
        assertEquals(1f, resolveAospPredictiveHorizontalSign(null, isRtl = false))
        assertEquals(-1f, resolveAospPredictiveHorizontalSign(null, isRtl = true))
    }

    @Test
    fun scaleCommitDurationMatchesCrispExitWithoutInvisibleTail() {
        val transition = scaleNavTransition(BiliPaiPredictiveBackExitDirection.ALWAYS_RIGHT)
        val commit = transition.motion.commit as NavSettleSpec.Tween
        assertEquals(SCALE_COMMIT_DURATION_MILLIS, commit.durationMillis)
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
