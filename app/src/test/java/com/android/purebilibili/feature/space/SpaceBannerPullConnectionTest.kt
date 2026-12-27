package com.android.purebilibili.feature.space

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
=======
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
import androidx.compose.ui.unit.Velocity
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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
import kotlin.test.assertTrue

class SpaceBannerPullConnectionTest {

    @Test
    fun bannerPull_stretchesAsymptoticallyAndUnwindsConservatively() = runTest {
        val connection = SpaceBannerPullConnection(
            scope = this,
            maxPullPx = 120f,
            density = 3f,
            canPull = { true },
        )

        val firstConsumed = connection.onPostScroll(Offset.Zero, Offset(0f, 100f), NestedScrollSource.UserInput)
        val firstOffset = connection.offsetPx
        assertEquals(100f, firstConsumed.y, 0.01f)
        assertTrue(firstOffset > 0f && firstOffset < 120f)

        connection.onPostScroll(Offset.Zero, Offset(0f, 100f), NestedScrollSource.UserInput)
        val secondDelta = connection.offsetPx - firstOffset
        assertTrue(secondDelta > 0f && secondDelta < firstOffset, "rubber-band resistance should tighten smoothly")
        assertTrue(connection.offsetPx < 120f, "asymptotic pull must never hard-clamp onto maxPullPx")

        val reverseConsumed = connection.onPreScroll(Offset(0f, -300f), NestedScrollSource.UserInput)
        assertEquals(-200f, reverseConsumed.y, 0.05f)
        assertEquals(0f, connection.offsetPx, 0.001f)
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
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

    @Test
    fun bannerPull_expandsToFullPreviewWhenReleasedPastThreshold() = runTest {
        var thresholdHits = 0
        var expandHits = 0
        val connection = SpaceBannerPullConnection(
            scope = this,
            maxPullPx = 120f,
            density = 3f,
            onThresholdReached = { thresholdHits += 1 },
            onExpandToFullPreview = { expandHits += 1 },
            canPull = { true },
        )

        // Small pull below threshold does not trigger full preview.
        connection.onPostScroll(Offset.Zero, Offset(0f, 40f), NestedScrollSource.UserInput)
        assertFalse(shouldExpandSpaceBannerToFullPreview(connection.offsetPx, 120f))
        assertEquals(0, thresholdHits)

        // Pull past threshold triggers haptic callback once, then release opens full preview.
        connection.onPostScroll(Offset.Zero, Offset(0f, 400f), NestedScrollSource.UserInput)
        connection.onPostScroll(Offset.Zero, Offset(0f, 100f), NestedScrollSource.UserInput)
        assertTrue(shouldExpandSpaceBannerToFullPreview(connection.offsetPx, 120f))
        assertEquals(1, thresholdHits)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        connection.onPreFling(Velocity.Zero)
        assertEquals(1, expandHits)
        connection.cancel()
    }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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
        val stretchedOffset = connection.offsetPx
        connection.onPreFling(Velocity.Zero)
        assertEquals(1, expandHits)
        // 松手触发全图预览时应保持当前拉伸位移不反向回弹，直至预览接管释放。
        assertTrue(connection.holdingForFullPreview)
        assertEquals(stretchedOffset, connection.offsetPx, 0.01f)
        connection.releaseFullPreviewHold()
        assertFalse(connection.holdingForFullPreview)
        assertEquals(0f, connection.offsetPx, 0.01f)
        connection.cancel()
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
