package com.android.purebilibili.feature.onboarding

import com.android.purebilibili.core.store.HomeTopLayoutOrder
import com.android.purebilibili.core.store.SettingsManager
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class OnboardingSettingsGuidePolicyTest {

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
    fun recommendedProfileAppliesRequestedFirstInstallDefaults() {
=======
    fun recommendedProfileUsesBalancedDefaultsWithoutForcedDataSaver() {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    fun recommendedProfileUsesBalancedDefaultsWithoutForcedDataSaver() {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val preset = resolveOnboardingSettingsGuidePreset(OnboardingSettingsProfile.RECOMMENDED)

        assertFalse(preset.bottomBarFloating)
        assertFalse(preset.androidNativeLiquidGlassEnabled)
        assertFalse(preset.bottomBarLiquidGlassEnabled)
        assertEquals(SettingsManager.TopTabLabelMode.TEXT_ONLY, preset.topTabLabelMode)
        assertEquals(
            listOf("RECOMMEND", "FOLLOW", "POPULAR", "LIVE", "GAME"),
            preset.topTabOrderIds
        )
        assertEquals(preset.topTabOrderIds.toSet(), preset.topTabVisibleIds)
        assertEquals(5, preset.topTabVisibleIds.size)
        assertTrue(OnboardingSettingsProfile.RECOMMENDED.subtitle.contains("五个"))
        assertEquals(HomeTopLayoutOrder.SEARCH_THEN_TABS, preset.homeTopLayoutOrder)
<<<<<<< HEAD
<<<<<<< HEAD
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun allProfilesKeepExpensiveTransitionsOptIn() {
        OnboardingSettingsProfile.entries.forEach { profile ->
            val preset = resolveOnboardingSettingsGuidePreset(profile)
            assertFalse(preset.cardTransitionEnabled, profile.name)
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
    fun allProfilesEnableCardTransitionsAndKeepGlassOptIn() {
        OnboardingSettingsProfile.entries.forEach { profile ->
            val preset = resolveOnboardingSettingsGuidePreset(profile)
            assertTrue(preset.cardTransitionEnabled, profile.name)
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
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        assertEquals(SettingsManager.DataSaverMode.OFF, preset.dataSaverMode)
        assertTrue(preset.cardTransitionEnabled)
        assertTrue(preset.uiEntranceAnimationEnabled)
    }

    @Test
    fun performanceProfileDisablesHeavyTransitionsAndDiffersFromRecommended() {
        val recommended = resolveOnboardingSettingsGuidePreset(OnboardingSettingsProfile.RECOMMENDED)
        val performance = resolveOnboardingSettingsGuidePreset(OnboardingSettingsProfile.PERFORMANCE)

        assertFalse(performance.cardTransitionEnabled)
        assertFalse(performance.uiEntranceAnimationEnabled)
        assertEquals(SettingsManager.DataSaverMode.OFF, performance.dataSaverMode)
        assertFalse(recommended.cardTransitionEnabled == performance.cardTransitionEnabled)
        OnboardingSettingsProfile.entries.forEach { profile ->
            val preset = resolveOnboardingSettingsGuidePreset(profile)
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            assertFalse(preset.androidNativeLiquidGlassEnabled, profile.name)
            assertFalse(preset.bottomBarLiquidGlassEnabled, profile.name)
        }
    }

    @Test
    fun dataSaverProfileUsesLowQualityHomeCoverOnlyInDataSaver() {
        val preset = resolveOnboardingSettingsGuidePreset(OnboardingSettingsProfile.DATA_SAVER)

        assertEquals(SettingsManager.DataSaverMode.MOBILE_ONLY, preset.dataSaverMode)
        assertTrue(preset.lowQualityHomeCoverInDataSaver)
    }
}
