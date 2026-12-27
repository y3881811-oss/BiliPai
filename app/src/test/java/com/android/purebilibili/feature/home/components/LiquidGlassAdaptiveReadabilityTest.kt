package com.android.purebilibili.feature.home.components

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.graphics.Color
=======
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import kotlin.test.assertNull
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import kotlin.test.assertNull
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import kotlin.test.assertNull
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import kotlin.test.assertNull
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import kotlin.test.assertNull
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import kotlin.test.assertNull
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import kotlin.test.Test
import kotlin.test.assertEquals

class LiquidGlassAdaptiveReadabilityTest {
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
    fun lateSampleCannotRecolorAMovedOrHiddenBar() {
        val state = LiquidGlassAdaptiveReadabilityState()
        state.inViewport = true
        val bounds = Rect(0f, 0f, 400f, 64f)
        state.updateBounds(bounds)
        val old = requireNotNull(state.sampleBounds)
        state.updateBounds(Rect(0f, 30f, 400f, 94f))
        state.updateBounds(bounds)
        state.updateLuminance(old, 1f)
        assertNull(state.foregroundTone)
        val current = requireNotNull(state.sampleBounds)
        state.updateBounds(bounds)
        state.updateLuminance(current, 0f)
        assertEquals(LiquidGlassAdaptiveForegroundTone.LIGHT, state.foregroundTone)
        state.inViewport = false
        state.updateLuminance(current, 1f)
        assertEquals(LiquidGlassAdaptiveForegroundTone.LIGHT, state.foregroundTone)
    }

    @Test
    fun sampledBrightnessUsesLinearLightBeforeAveraging() {
        assertEquals(0.2126f, averageLiquidGlassLuminance(intArrayOf(0xffff0000.toInt())), 0.00001f)
        assertEquals(0.7152f, averageLiquidGlassLuminance(intArrayOf(0xff00ff00.toInt())), 0.00001f)
        assertEquals(0.0722f, averageLiquidGlassLuminance(intArrayOf(0xff0000ff.toInt())), 0.00001f)
        assertEquals(0.21586f, averageLiquidGlassLuminance(intArrayOf(0xff808080.toInt())), 0.00001f)
        val checkerboard = IntArray(24 * 8) { if (it % 2 == 0) -1 else 0xff000000.toInt() }
        assertEquals(0.5f, averageLiquidGlassLuminance(checkerboard))
    }

    @Test
    fun allGrayLevelsPreserveForegroundChoiceAcrossTheHysteresisBand() {
        for (level in 0..255) {
            val brightness = averageLiquidGlassLuminance(intArrayOf(0xff000000.toInt() or (level * 0x010101)))
            for (previous in LiquidGlassAdaptiveForegroundTone.entries) {
                val tone = resolveLiquidGlassAdaptiveForegroundTone(previous, brightness)
                val threshold = if (previous == LiquidGlassAdaptiveForegroundTone.DARK) 174 else 201
                assertEquals(level >= threshold, tone == LiquidGlassAdaptiveForegroundTone.DARK, "gray=$level previous=$previous")
            }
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

    @Test
    fun `initial tone chooses dark foreground for a light backdrop`() {
        assertEquals(
            LiquidGlassAdaptiveForegroundTone.DARK,
            resolveLiquidGlassAdaptiveForegroundTone(
                previous = null,
                backgroundLuminance = 0.72f,
            ),
        )
    }

    @Test
    fun `initial tone chooses light foreground for a dark backdrop`() {
        assertEquals(
            LiquidGlassAdaptiveForegroundTone.LIGHT,
            resolveLiquidGlassAdaptiveForegroundTone(
                previous = null,
                backgroundLuminance = 0.28f,
            ),
        )
    }

    @Test
    fun `hysteresis keeps the current tone through the middle band`() {
        assertEquals(
            LiquidGlassAdaptiveForegroundTone.DARK,
            resolveLiquidGlassAdaptiveForegroundTone(
                previous = LiquidGlassAdaptiveForegroundTone.DARK,
                backgroundLuminance = 0.50f,
            ),
        )
        assertEquals(
            LiquidGlassAdaptiveForegroundTone.LIGHT,
            resolveLiquidGlassAdaptiveForegroundTone(
                previous = LiquidGlassAdaptiveForegroundTone.LIGHT,
                backgroundLuminance = 0.50f,
            ),
        )
    }

    @Test
    fun `tone changes only after crossing the outer threshold`() {
        assertEquals(
            LiquidGlassAdaptiveForegroundTone.LIGHT,
            resolveLiquidGlassAdaptiveForegroundTone(
                previous = LiquidGlassAdaptiveForegroundTone.DARK,
                backgroundLuminance = 0.30f,
            ),
        )
        assertEquals(
            LiquidGlassAdaptiveForegroundTone.DARK,
            resolveLiquidGlassAdaptiveForegroundTone(
                previous = LiquidGlassAdaptiveForegroundTone.LIGHT,
                backgroundLuminance = 0.70f,
            ),
        )
    }

    @Test
    fun `dark glass rejects black foreground from a stale light sample`() {
        assertEquals(
            Color.White,
            resolveLiquidGlassContrastGuardedForeground(
                sampledColor = Color.Black,
                stableColor = Color.White,
                backgroundColor = Color(0xFF171821),
            ),
        )
    }

    @Test
    fun `light glass keeps readable black adaptive foreground`() {
        assertEquals(
            Color.Black,
            resolveLiquidGlassContrastGuardedForeground(
                sampledColor = Color.Black,
                stableColor = Color.White,
                backgroundColor = Color(0xFFF2F2F4),
            ),
        )
    }
}
