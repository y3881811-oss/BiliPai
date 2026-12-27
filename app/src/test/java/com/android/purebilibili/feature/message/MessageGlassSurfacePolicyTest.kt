package com.android.purebilibili.feature.message

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.android.purebilibili.feature.home.components.cards.WallpaperPalette
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class MessageGlassSurfacePolicyTest {

    @Test
    fun bubbleWidthAdaptsToAvailableSpaceAndCapsOnLargeScreens() {
        assertEquals(0.dp, resolveMessageBubbleMaxWidth(0.dp))
        assertEquals(275.52f, resolveMessageBubbleMaxWidth(328.dp).value, 0.01f)
        assertEquals(420.dp, resolveMessageBubbleMaxWidth(600.dp))
    }

    @Test
    fun yFractionClampsToVisibleScreen() {
        assertEquals(0.5f, resolveMessageGlassYFraction(positionY = Float.NaN, screenHeightPx = 1000f))
        assertEquals(0.5f, resolveMessageGlassYFraction(positionY = 100f, screenHeightPx = 0f))
        assertEquals(0f, resolveMessageGlassYFraction(positionY = -20f, screenHeightPx = 1000f))
        assertEquals(1f, resolveMessageGlassYFraction(positionY = 2000f, screenHeightPx = 1000f))
        assertEquals(0.25f, resolveMessageGlassYFraction(positionY = 250f, screenHeightPx = 1000f))
    }

    @Test
    fun bubbleFallbackKeepsOutgoingPrimaryAndIncomingVariant() {
        val primary = Color.Red
        val variant = Color.Gray
        assertEquals(
            primary,
            resolveMessageBubbleFallbackContainerColor(
                isOwnMessage = true,
                primary = primary,
                surfaceVariant = variant,
            ),
        )
        assertEquals(
            variant,
            resolveMessageBubbleFallbackContainerColor(
                isOwnMessage = false,
                primary = primary,
                surfaceVariant = variant,
            ),
        )
    }

    @Test
    fun glassSpecReusesCardWallpaperTintWhenBackdropIsVisible() {
        val palette = WallpaperPalette(
            topColor = Color.Blue,
            bottomColor = Color.Red,
        )
        val spec = resolveMessageGlassDrawSpec(
            wallpaperPalette = palette,
            yFraction = 0f,
            isDarkTheme = true,
            defaultContainerColor = Color.White,
            defaultBorderColor = Color.Black,
            wallpaperVisible = true,
            dynamicTintEnabled = true,
        )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertEquals(0f, spec.containerColor.red)
        assertEquals(0f, spec.containerColor.green)
        assertEquals(1f, spec.containerColor.blue)
=======
        assertTrue(spec.containerColor.blue >= spec.containerColor.red)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        assertTrue(spec.containerColor.blue >= spec.containerColor.red)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        assertTrue(spec.containerColor.blue >= spec.containerColor.red)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        assertTrue(spec.containerColor.blue >= spec.containerColor.red)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        assertTrue(spec.containerColor.blue >= spec.containerColor.red)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        assertTrue(spec.containerColor.blue >= spec.containerColor.red)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        assertTrue(spec.containerColor.alpha < 1f)
    }

    @Test
    fun glassSpecFallsBackWhenTintDisabled() {
        val spec = resolveMessageGlassDrawSpec(
            wallpaperPalette = WallpaperPalette(topColor = Color.Blue, bottomColor = Color.Red),
            yFraction = 0f,
            isDarkTheme = false,
            defaultContainerColor = Color.White,
            defaultBorderColor = Color.Black,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            wallpaperVisible = true,
            dynamicTintEnabled = false,
        )
        assertEquals(Color.White, spec.containerColor)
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
            wallpaperVisible = false,
            dynamicTintEnabled = false,
        )
        assertEquals(Color.White.red, spec.containerColor.red, 0.001f)
        assertEquals(Color.White.green, spec.containerColor.green, 0.001f)
        assertEquals(Color.White.blue, spec.containerColor.blue, 0.001f)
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
        assertEquals(0f, spec.coverGlowAlpha)
    }
}
