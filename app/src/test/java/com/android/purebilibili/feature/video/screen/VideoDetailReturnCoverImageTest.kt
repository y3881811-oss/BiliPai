package com.android.purebilibili.feature.video.screen

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.LayoutDirection
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import kotlin.test.assertFalse
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import kotlin.test.assertFalse
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import kotlin.test.assertFalse
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import kotlin.test.assertFalse
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import kotlin.test.assertFalse
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import kotlin.test.assertFalse
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

class VideoDetailReturnCoverImageTest {
    @Test
    fun changingFromPlayerToSixteenByTenCoverRecomputesCropWithoutStretching() {
        val source = Size(320f, 180f)
        for (direction in LayoutDirection.entries) {
            for (height in listOf(180f, 190f, 200f)) {
                val target = Size(320f, height)
                val result = resolveVideoDetailCoverDrawGeometry(source, target, ContentScale.Crop, direction)
                assertEquals(result.size.width / source.width, result.size.height / source.height, .0001f)
                assertTrue(result.size.width >= target.width && result.size.height >= target.height)
                assertEquals(0f, result.offset.y)
                assertTrue(result.offset.x <= 0f)
            }
        }
        val endpoint = resolveVideoDetailCoverDrawGeometry(
            source, Size(320f, 200f), ContentScale.Crop, LayoutDirection.Ltr,
        )
        assertEquals(-18f, endpoint.offset.x)
        assertEquals(200f, endpoint.size.height, .0001f)
    }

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
    fun onlyOpaqueCoversReachingAllFourEdgesCanFadeWithoutABacking() {
        for (direction in LayoutDirection.entries) {
            for (viewport in listOf(Size(320f, 180f), Size(400f, 300f), Size(720f, 450f))) {
                val portrait = Size(180f, 320f)
                val crop = resolveVideoDetailCoverDrawGeometry(portrait, viewport, ContentScale.Crop, direction)
                val fit = resolveVideoDetailCoverDrawGeometry(portrait, viewport, ContentScale.Fit, direction)
                assertTrue(crop.coversViewport(viewport, opaque = true))
                assertFalse(crop.coversViewport(viewport, opaque = false))
                assertFalse(fit.coversViewport(viewport, opaque = true))
                for (edge in listOf(Offset(1f, 0f), Offset(-1f, 0f), Offset(0f, 1f), Offset(0f, -1f))) {
                    assertFalse(VideoDetailCoverDrawGeometry(viewport, edge).coversViewport(viewport, opaque = true))
                }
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
    fun portraitCoverCropsVerticallyAndUnavailableIntrinsicSizeFillsTheSlot() {
        val target = Size(320f, 180f)
        val portrait = resolveVideoDetailCoverDrawGeometry(
            Size(180f, 320f), target, ContentScale.Crop, LayoutDirection.Ltr,
        )
        assertEquals(320f, portrait.size.width, .0001f)
        assertEquals(0f, portrait.offset.x)
        assertTrue(portrait.offset.y < 0f)
        for (intrinsic in listOf(Size.Unspecified, Size(0f, Float.POSITIVE_INFINITY))) {
            val fallback = resolveVideoDetailCoverDrawGeometry(intrinsic, target, ContentScale.Crop, LayoutDirection.Ltr)
            assertEquals(target, fallback.size)
            assertEquals(Offset.Zero, fallback.offset)
        }
    }
}
