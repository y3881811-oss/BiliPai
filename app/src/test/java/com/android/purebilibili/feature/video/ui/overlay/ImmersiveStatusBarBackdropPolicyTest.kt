package com.android.purebilibili.feature.video.ui.overlay

import com.android.purebilibili.feature.video.ambient.ambientIntervalMs
import com.android.purebilibili.feature.video.ambient.ambientSampleSize
import kotlin.test.Test
import kotlin.test.assertEquals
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
import kotlin.test.assertTrue

class ImmersiveStatusBarBackdropPolicyTest {


    @Test
    fun `ambient capture balances visual freshness with low cpu and battery overhead`() {
        assertTrue(ambientIntervalMs(glow = false, saving = false, static = false) <= 125L)
        assertEquals(96 to 54, ambientSampleSize(1920, 1080))
        assertEquals(54 to 96, ambientSampleSize(1080, 1920))
    }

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
    @Test
    fun `inline status bar blur requires platform RenderEffect support`() {
        assertFalse(shouldRenderInlineStatusBarBlur(sdkInt = 30))
        assertTrue(shouldRenderInlineStatusBarBlur(sdkInt = 31))
        assertTrue(shouldRenderInlineStatusBarBlur(sdkInt = 35))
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
