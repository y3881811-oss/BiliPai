package com.android.purebilibili.feature.home.components.cards

import java.io.File
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class VideoCardRememberOptimizationStructureTest {

    @Test
<<<<<<< HEAD
    fun elegantVideoCard_groupsPillColorsAndSharedTransitionSpecs() {
=======
    fun elegantVideoCard_groupsPillColors() {
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
        val source = File("src/main/java/com/android/purebilibili/feature/home/components/cards/VideoCard.kt")
            .readText()

        assertTrue(source.contains("val pillColors = remember(effectiveGlassEnabled, effectiveBlurEnabled, inlinePillBaseColor)"))
        assertFalse(source.contains("val coverPillColors = rememberHomeGlassPillColors("))
        assertFalse(source.contains("val emphasizedCoverPillColors = rememberHomeGlassPillColors("))
        assertFalse(source.contains("val inlinePillColors = rememberHomeGlassPillColors("))
<<<<<<< HEAD
        assertTrue(source.contains("val homeSharedTransitionSpecs = remember("))
        assertTrue(source.contains("VideoCardSharedTransitionSpecs("))
        assertTrue(source.contains("val homeSharedTransitionVisualSpec = homeSharedTransitionSpecs.visual"))
        assertFalse(source.contains("val homeSharedTransitionVisualSpec = remember("))
=======
>>>>>>> a6fabf8509623dae3eb2d5407bb831f4ceac55f0
    }
}
