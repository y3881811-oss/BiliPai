package com.android.purebilibili.feature.home.components.cards

import java.io.File
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class VideoCardRememberOptimizationStructureTest {

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun elegantVideoCard_groupsPillColorsAndSharedTransitionSpecs() {
=======
    fun elegantVideoCard_groupsPillColors() {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    fun elegantVideoCard_groupsPillColors() {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    fun elegantVideoCard_groupsPillColors() {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    fun elegantVideoCard_groupsPillColors() {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    fun elegantVideoCard_groupsPillColors() {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    fun elegantVideoCard_groupsPillColors() {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val source = File("src/main/java/com/android/purebilibili/feature/home/components/cards/VideoCard.kt")
            .readText()

        assertTrue(source.contains("val pillColors = remember(effectiveGlassEnabled, effectiveBlurEnabled, inlinePillBaseColor)"))
        assertFalse(source.contains("val coverPillColors = rememberHomeGlassPillColors("))
        assertFalse(source.contains("val emphasizedCoverPillColors = rememberHomeGlassPillColors("))
        assertFalse(source.contains("val inlinePillColors = rememberHomeGlassPillColors("))
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertTrue(source.contains("val homeSharedTransitionSpecs = remember("))
        assertTrue(source.contains("VideoCardSharedTransitionSpecs("))
        assertTrue(source.contains("val homeSharedTransitionVisualSpec = homeSharedTransitionSpecs.visual"))
        assertFalse(source.contains("val homeSharedTransitionVisualSpec = remember("))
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
    }
}
