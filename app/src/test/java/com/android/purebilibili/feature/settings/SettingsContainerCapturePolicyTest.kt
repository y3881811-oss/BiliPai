package com.android.purebilibili.feature.settings

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.unit.IntSize
import com.android.purebilibili.navigation3.BiliPaiNavKey
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class SettingsContainerCapturePolicyTest {
    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun cardDepthScalingDoesNotInvalidateTheCapturedOriginButRealScrollingDoes() {
        val captured = Rect(16f, 200f, 384f, 280f)
        val host = IntSize(400, 900)
        val scaled = Rect(21.52f, 207.5f, 378.48f, 285.1f)
        kotlin.test.assertTrue(matchesSettingsContainerSourceBounds(captured, captured, host, 0.97f))
        kotlin.test.assertTrue(matchesSettingsContainerSourceBounds(scaled, captured, host, 0.97f))
        kotlin.test.assertFalse(matchesSettingsContainerSourceBounds(scaled.translate(Offset(0f, 20f)), captured, host, 0.97f))
        kotlin.test.assertFalse(matchesSettingsContainerSourceBounds(scaled, captured, host, 1f))
    }

    @Test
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
    fun aMeasuredRowSuppliesTheFullExpansionOriginInHostCoordinates() {
        assertEquals(
            Rect(16f, 200f, 384f, 280f),
            resolveSettingsContainerCaptureBounds(
                Rect(16f, 224f, 384f, 304f), IntSize(368, 80),
                Offset(0f, 24f), IntSize(400, 900),
            ),
        )
    }

    @Test
    fun missingOrClippedMeasurementsDoNotProduceAWrongOrigin() {
        val rowSize = IntSize(368, 80)
        val hostSize = IntSize(400, 900)
        assertNull(resolveSettingsContainerCaptureBounds(null, rowSize, Offset.Zero, hostSize))
        assertNull(resolveSettingsContainerCaptureBounds(Rect(16f, 0f, 384f, 40f), rowSize, Offset.Zero, hostSize))
        assertNull(resolveSettingsContainerCaptureBounds(Rect(16f, 860f, 384f, 940f), rowSize, Offset.Zero, hostSize))
    }

    @Test
    fun recordedContentCardRetainsFullBoundsWhenClippedByViewportOrBottomBar() {
        val hostOrigin = Offset(0f, 24f)
        val hostSize = IntSize(400, 900)
        val cardSize = IntSize(368, 160)
        for ((full, visible) in listOf(
            Rect(16f, 824f, 384f, 984f) to Rect(16f, 824f, 384f, 844f),
            Rect(16f, -56f, 384f, 104f) to Rect(16f, 64f, 384f, 104f),
        )) {
            assertEquals(
                full.translate(-hostOrigin),
                resolveSettingsContainerCaptureBounds(
                    full, cardSize, hostOrigin, hostSize,
                    allowPartial = true, visibleBoundsInRoot = visible,
                ),
            )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            // 同一裁切来源没有完整像素时，不能把局部截图当成整卡。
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
            assertNull(resolveSettingsContainerCaptureBounds(
                full, cardSize, hostOrigin, hostSize,
                visibleBoundsInRoot = visible,
            ))
        }
    }

    @Test
    fun recordedContentCardStillRequiresAVisiblePortionAndFullGeometry() {
        val full = Rect(16f, 860f, 384f, 1020f)
        val cardSize = IntSize(368, 160)
        val hostSize = IntSize(400, 900)
        for (visible in listOf(null, Rect(16f, 860f, 384f, 860f), Rect(16f, 920f, 384f, 1020f))) {
            assertNull(resolveSettingsContainerCaptureBounds(
                full, cardSize, Offset.Zero, hostSize,
                allowPartial = true, visibleBoundsInRoot = visible,
            ))
        }
        assertNull(resolveSettingsContainerCaptureBounds(
            Rect(16f, 860f, 384f, 900f), cardSize, Offset.Zero, hostSize,
            allowPartial = true,
        ))
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun partiallyVisibleCardReturnAcceptsDepthScalingButRejectsRealScrolling() {
        val captured = Rect(16f, 860f, 384f, 1020f)
        val host = IntSize(400, 900)
        val center = Offset(200f, 450f)
        val scaled = Rect(
            center + (captured.topLeft - center) * 0.97f,
            center + (captured.bottomRight - center) * 0.97f,
        )
        kotlin.test.assertTrue(matchesSettingsContainerSourceBounds(scaled, captured, host, 0.97f))
        kotlin.test.assertFalse(matchesSettingsContainerSourceBounds(
            scaled.translate(Offset(0f, -20f)), captured, host, 0.97f,
        ))
    }

    @Test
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
    fun nestedNavigationRowsResolveToTheirActualDestination() {
        assertEquals(BiliPaiNavKey.AnimationSettings, resolveSettingsContainerTarget(SettingsSearchTarget.ANIMATION))
        assertEquals(BiliPaiNavKey.BottomBarSettings, resolveSettingsContainerTarget(SettingsSearchTarget.NAVIGATION))
        assertEquals(BiliPaiNavKey.PlaybackSettings, resolveSettingsContainerTarget(SettingsSearchTarget.FULLSCREEN_GESTURE))
        assertEquals(BiliPaiNavKey.WebDavBackup, resolveSettingsContainerTarget(SettingsSearchTarget.WEBDAV_BACKUP))
    }

    @Test
    fun localActionsDoNotArmAPageExpansion() {
        for (target in listOf(
            SettingsSearchTarget.DOWNLOAD_PATH, SettingsSearchTarget.IMAGE_SAVE_PATH,
            SettingsSearchTarget.CLEAR_CACHE, SettingsSearchTarget.EXPORT_LOGS,
            SettingsSearchTarget.OPEN_LINKS, SettingsSearchTarget.CHECK_UPDATE,
        )) assertNull(resolveSettingsContainerTarget(target))
    }
}
