package com.android.purebilibili.core.ui.popup

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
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
import androidx.compose.ui.graphics.compositeOver
import com.android.purebilibili.core.theme.ACCESSIBLE_TEXT_MIN_CONTRAST
import com.android.purebilibili.core.theme.calculateContrastRatio
import com.android.purebilibili.feature.home.components.resolveLiquidGlassTuning
import kotlin.test.assertTrue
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
import com.android.purebilibili.core.store.home.GlassPopupPalette
import com.materialkolor.hct.Hct
import kotlin.test.Test
import kotlin.test.assertEquals

class AppGlassPopupPaletteTest {
    @Test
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
    fun gestureDigitsKeepContrastOnBlackAndWhiteVideoFrames() {
        val tuning = resolveLiquidGlassTuning(progress = 0.5f)
        for (dark in listOf(false, true)) {
            val text = if (dark) Color.White else Color.Black
            val tint = resolveGestureGlassSurfaceColor(dark, tuning)
            for (frame in listOf(Color.Black, Color.White)) {
                assertTrue(calculateContrastRatio(text, tint.compositeOver(frame)) >= ACCESSIBLE_TEXT_MIN_CONTRAST)
            }
        }
    }

    @Test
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
    fun missingOrUnknownPaletteKeepsOriginalColors() {
        assertEquals(GlassPopupPalette.DOCK, GlassPopupPalette.fromValue(0))
        assertEquals(GlassPopupPalette.DOCK, GlassPopupPalette.fromValue(-1))
        assertEquals(GlassPopupPalette.THEME_FROSTED, GlassPopupPalette.fromValue(1))
    }

    @Test
    fun lightTintUsesThemeSurfaceBrightAtFiftyFivePercent() {
        val colors = lightColorScheme(surfaceBright = Color(0xFFFFF1F7))
        assertEquals(colors.surfaceBright.copy(alpha = 0.55f), resolveThemeFrostedPopupColor(false, colors))
    }

    @Test
    fun darkTintRaisesCardHctToneBySevenAndUsesSixtyThreePercent() {
        val colors = darkColorScheme(surfaceContainer = Color(0xFF252130))
        val tint = resolveThemeFrostedPopupColor(true, colors)
        val before = Hct.fromInt(colors.surfaceContainer.toArgb())
        val expected = Color(Hct.from(before.hue, before.chroma, before.tone + 7.0).toInt()).copy(alpha = 0.63f)
        assertEquals(expected, tint)
    }
}
