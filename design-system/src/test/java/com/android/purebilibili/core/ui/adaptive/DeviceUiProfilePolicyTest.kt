package com.android.purebilibili.core.ui.adaptive

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class DeviceUiProfilePolicyTest {

    @Test
    fun expandedTabletPrefersEnhancedMotionTier() {
        val profile = resolveDeviceUiProfileSpec(
            widthClass = AdaptiveWidthClass.Expanded,
        )

        assertEquals(MotionTier.Enhanced, profile.motionTier)
        assertTrue(profile.isTablet)
    }

    @Test
    fun mediumTabletUsesNormalMotionTier() {
        val profile = resolveDeviceUiProfileSpec(
            widthClass = AdaptiveWidthClass.Medium,
        )

        assertEquals(MotionTier.Normal, profile.motionTier)
        assertTrue(profile.isTablet)
    }

    @Test
    fun compactPhoneUsesNormalMotionAndIsNotTablet() {
        val profile = resolveDeviceUiProfileSpec(
            widthClass = AdaptiveWidthClass.Compact,
        )

        assertEquals(MotionTier.Normal, profile.motionTier)
        assertFalse(profile.isTablet)
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    @Test
    fun lowEndHardwareClassifierMatchesLowRamSmallHeapAndLegacyQuadCore() {
        assertTrue(
            isLowEndDeviceHardware(
                isLowRamDevice = true,
                maxHeapBytes = 512L * 1024 * 1024,
                sdkInt = 35,
                availableProcessors = 8,
            )
        )
        assertTrue(
            isLowEndDeviceHardware(
                isLowRamDevice = false,
                maxHeapBytes = 128L * 1024 * 1024,
                sdkInt = 31,
                availableProcessors = 8,
            )
        )
        assertTrue(
            isLowEndDeviceHardware(
                isLowRamDevice = false,
                maxHeapBytes = 256L * 1024 * 1024,
                sdkInt = 28,
                availableProcessors = 4,
            )
        )
        assertFalse(
            isLowEndDeviceHardware(
                isLowRamDevice = false,
                maxHeapBytes = 256L * 1024 * 1024,
                sdkInt = 34,
                availableProcessors = 8,
            )
        )
        assertFalse(
            isLowEndDeviceHardware(
                isLowRamDevice = false,
                maxHeapBytes = 256L * 1024 * 1024,
                sdkInt = 28,
                availableProcessors = 8,
            )
        )
    }

    @Test
    fun lowEndDeviceStartsInReducedMotionTierEvenOnLargeScreen() {
        val profile = resolveDeviceUiProfileSpec(
            widthClass = AdaptiveWidthClass.Large,
            isLowEndDevice = true,
        )

        assertEquals(MotionTier.Reduced, profile.motionTier)
        assertTrue(profile.isTablet)
    }
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}
