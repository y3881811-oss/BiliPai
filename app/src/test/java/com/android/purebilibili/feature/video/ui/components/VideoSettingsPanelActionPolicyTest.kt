package com.android.purebilibili.feature.video.ui.components

import androidx.compose.ui.unit.dp
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class VideoSettingsPanelActionPolicyTest {

    @Test
    fun nonGlassMiuixPanelUsesSemanticSpacingWithoutChangingLegacySpecs() {
        val miuixNonGlass = resolveVideoSettingsPanelVisualSpec(
            usesTonalContainerTreatment = false,
            useMiuixNonGlassPresentation = true,
        )
        assertEquals(16.dp, miuixNonGlass.rowHorizontalPadding)
        assertEquals(12.dp, miuixNonGlass.rowVerticalPadding)
        assertEquals(20.dp, miuixNonGlass.iconSize)
        assertEquals(12.dp, miuixNonGlass.iconGap)
        assertEquals(36.dp, miuixNonGlass.chipHeight)
        assertEquals(10.dp, miuixNonGlass.chipCornerRadius)
        assertEquals(12.dp, miuixNonGlass.chipHorizontalPadding)
        assertEquals(9.dp, miuixNonGlass.chipSpacing)

        val legacyTonal = resolveVideoSettingsPanelVisualSpec(
            usesTonalContainerTreatment = true,
            useMiuixNonGlassPresentation = false,
        )
        assertEquals(13.dp, legacyTonal.chipHorizontalPadding)
        assertEquals(7.dp, legacyTonal.chipSpacing)

        val legacyMaterial = resolveVideoSettingsPanelVisualSpec(
            usesTonalContainerTreatment = false,
            useMiuixNonGlassPresentation = false,
        )
        assertEquals(14.dp, legacyMaterial.rowVerticalPadding)
        assertEquals(24.dp, legacyMaterial.iconSize)
        assertEquals(16.dp, legacyMaterial.iconGap)
        assertEquals(8.dp, legacyMaterial.chipSpacing)
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun customPanelTextKeepsLegacyTypographyOutsideMiuixNonGlassMode() {
        val source = File("src/main/java/com/android/purebilibili/feature/video/ui/components/VideoSettingsPanel.kt")
            .readText()
        val textFacade = source
            .substringAfter("private enum class VideoSettingsPanelTextRole")
            .substringBefore("internal data class VideoSettingsPanelVisualSpec")

        assertTrue(textFacade.contains("if (isMiuixNonGlassEnabled())"))
        assertTrue(textFacade.contains("MaterialTheme.typography.titleSmall"))
        assertTrue(textFacade.contains("MaterialTheme.typography.bodySmall"))
        assertTrue(textFacade.contains("MaterialTheme.typography.labelMedium"))
        assertTrue(textFacade.contains("MaterialTheme.typography.labelSmall"))
        assertTrue(textFacade.contains("fontSize = legacyFontSize"))
        assertEquals(1, source.windowed("fontSize =".length).count { it == "fontSize =" })
        assertTrue(source.contains("val useMiuixNonGlassPresentation = isMiuixNonGlassEnabled()"))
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
    fun compactPhone_usesDenseScrollablePills() {
        val policy = resolveVideoSettingsPanelActionPolicy(widthDp = 393)

        assertEquals(10, policy.rowItemSpacingDp)
        assertEquals(46, policy.pillHeightDp)
        assertEquals(116, policy.pillMinWidthDp)
        assertEquals(18, policy.pillIconSizeDp)
        assertEquals(14, policy.pillHorizontalPaddingDp)
    }

    @Test
    fun mediumTablet_expandsPillTargets() {
        val policy = resolveVideoSettingsPanelActionPolicy(widthDp = 720)

        assertEquals(12, policy.rowItemSpacingDp)
        assertEquals(48, policy.pillHeightDp)
        assertEquals(126, policy.pillMinWidthDp)
        assertEquals(18, policy.pillIconSizeDp)
        assertEquals(16, policy.pillHorizontalPaddingDp)
    }

    @Test
    fun expandedTablet_usesLargestPillTier() {
        val policy = resolveVideoSettingsPanelActionPolicy(widthDp = 1024)

        assertEquals(12, policy.rowItemSpacingDp)
        assertEquals(50, policy.pillHeightDp)
        assertEquals(136, policy.pillMinWidthDp)
        assertEquals(19, policy.pillIconSizeDp)
        assertEquals(16, policy.pillHorizontalPaddingDp)
    }

    @Test
    fun videoSettingsPanel_exposesLongPressSpeedLockSwitch() {
        val source = File("src/main/java/com/android/purebilibili/feature/video/ui/components/VideoSettingsPanel.kt")
            .readText()

        assertTrue(source.contains("R.string.w9v_long_press_speed_lock_title"))
        assertTrue(source.contains("R.string.w9v_long_press_speed_lock_sub"))
        assertTrue(source.contains("setLongPressSpeedLockEnabled"))
    }

    @Test
    fun videoSettingsPanel_usesStyleNeutralPreferenceEntrypoints() {
        val source = File("src/main/java/com/android/purebilibili/feature/video/ui/components/VideoSettingsPanel.kt")
            .readText()

        assertTrue(source.contains("VideoSettingsSwitchRow("))
        assertTrue(source.contains("AppSwitchPreference("))
        assertTrue(source.contains("AppPreference("))
        assertTrue(source.contains("rememberAppPlayerChromeProfile()"))
        assertTrue(source.contains("title = \"弹幕设置\""))
        assertTrue(source.contains("onDanmakuSettingsClick"))
    }

}
