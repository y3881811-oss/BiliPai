package com.android.purebilibili.feature.screenshot

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AppScreenshotWatermarkPolicyTest {

    @Test
    fun promptTrigger_respectsEnabledBlockedAndCooldown() {
        assertFalse(
            shouldTriggerGlobalScreenshotPrompt(
                enabled = false,
                blocked = false,
                nowMs = 5_000L,
                lastTriggerMs = 0L,
            )
        )
        assertFalse(
            shouldTriggerGlobalScreenshotPrompt(
                enabled = true,
                blocked = true,
                nowMs = 5_000L,
                lastTriggerMs = 0L,
            )
        )
        assertTrue(
            shouldTriggerGlobalScreenshotPrompt(
                enabled = true,
                blocked = false,
                nowMs = 5_000L,
                lastTriggerMs = 0L,
            )
        )
        assertFalse(
            shouldTriggerGlobalScreenshotPrompt(
                enabled = true,
                blocked = false,
                nowMs = 6_000L,
                lastTriggerMs = 5_000L,
                cooldownMs = 1_800L,
            )
        )
        assertTrue(
            shouldTriggerGlobalScreenshotPrompt(
                enabled = true,
                blocked = false,
                nowMs = 6_800L,
                lastTriggerMs = 5_000L,
                cooldownMs = 1_800L,
            )
        )
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun watermarkHeaderHeight_scalesProportionallyAndClampsBounds() {
        assertEquals(96, resolveWatermarkHeaderHeightPx(0))
        assertEquals(88, resolveWatermarkHeaderHeightPx(720))
        assertEquals(95, resolveWatermarkHeaderHeightPx(1080))
        assertEquals(164, resolveWatermarkHeaderHeightPx(2560))

        assertEquals(140, resolveWatermarkHeaderHeightPx(0, hasVideoMetadata = true))
        assertEquals(132, resolveWatermarkHeaderHeightPx(720, hasVideoMetadata = true))
        assertEquals(143, resolveWatermarkHeaderHeightPx(1080, hasVideoMetadata = true))
        assertEquals(232, resolveWatermarkHeaderHeightPx(2560, hasVideoMetadata = true))
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun islandWatermarkPillHeight_scalesProportionallyAndClampsBounds() {
        assertEquals(60, resolveIslandWatermarkPillHeightPx(0))
        assertEquals(48, resolveIslandWatermarkPillHeightPx(720))
        assertEquals(60, resolveIslandWatermarkPillHeightPx(1080))
        assertEquals(84, resolveIslandWatermarkPillHeightPx(2560))
    }

    @Test
    fun islandWatermarkCanvasPlacement_reusesCleanStatusBarBandWhenTallEnough() {
        val placement = resolveIslandWatermarkCanvasPlacement(
            contentWidthPx = 1080,
            statusBarHeightPx = 108,
        )
        assertEquals(0, placement.extraTopBandHeightPx)
        assertEquals(60, placement.pillHeightPx)
        assertEquals(54f, placement.pillCenterYPx)
    }

    @Test
    fun islandWatermarkCanvasPlacement_prependsSafeTopBandWhenNoStatusBarSpace() {
        val regionCropPlacement = resolveIslandWatermarkCanvasPlacement(
            contentWidthPx = 1080,
            statusBarHeightPx = 0,
        )
        assertTrue(regionCropPlacement.extraTopBandHeightPx > regionCropPlacement.pillHeightPx)
        assertEquals(regionCropPlacement.extraTopBandHeightPx / 2f, regionCropPlacement.pillCenterYPx)

        val shortBarPlacement = resolveIslandWatermarkCanvasPlacement(
            contentWidthPx = 1080,
            statusBarHeightPx = 40,
        )
        assertTrue(shortBarPlacement.extraTopBandHeightPx > shortBarPlacement.pillHeightPx)
        assertEquals(shortBarPlacement.extraTopBandHeightPx / 2f, shortBarPlacement.pillCenterYPx)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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

    @Test
    fun videoMetadataLine_formatsTitleAndBvidCleanly() {
        assertEquals(null, buildWatermarkVideoMetadataLine(null, "   "))
        assertEquals("BV1xx411c7mD", buildWatermarkVideoMetadataLine(" ", "BV1xx411c7mD"))
        assertEquals("测试视频", buildWatermarkVideoMetadataLine(" 测试视频 ", null))
        assertEquals(
            "测试视频 · BV1xx411c7mD",
            buildWatermarkVideoMetadataLine(" 测试视频 ", " BV1xx411c7mD "),
        )
    }
}
