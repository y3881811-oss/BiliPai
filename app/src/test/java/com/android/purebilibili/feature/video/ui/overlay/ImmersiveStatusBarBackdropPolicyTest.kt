package com.android.purebilibili.feature.video.ui.overlay

import com.android.purebilibili.feature.video.ambient.ambientIntervalMs
import com.android.purebilibili.feature.video.ambient.ambientSampleSize
import kotlin.test.Test
import kotlin.test.assertEquals
<<<<<<< HEAD
=======
import kotlin.test.assertFalse
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
import kotlin.test.assertTrue

class ImmersiveStatusBarBackdropPolicyTest {


    @Test
    fun `ambient capture balances visual freshness with low cpu and battery overhead`() {
        assertTrue(ambientIntervalMs(glow = false, saving = false, static = false) <= 125L)
        assertEquals(96 to 54, ambientSampleSize(1920, 1080))
        assertEquals(54 to 96, ambientSampleSize(1080, 1920))
    }

<<<<<<< HEAD
=======
    @Test
    fun `inline status bar blur requires platform RenderEffect support`() {
        assertFalse(shouldRenderInlineStatusBarBlur(sdkInt = 30))
        assertTrue(shouldRenderInlineStatusBarBlur(sdkInt = 31))
        assertTrue(shouldRenderInlineStatusBarBlur(sdkInt = 35))
    }

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
}
