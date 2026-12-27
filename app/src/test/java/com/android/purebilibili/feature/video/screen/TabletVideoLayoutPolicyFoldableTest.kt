package com.android.purebilibili.feature.video.screen

import com.android.purebilibili.core.util.AppFoldPosture
import com.android.purebilibili.core.ui.adaptive.AdaptiveFoldPosture
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class TabletVideoLayoutPolicyFoldableTest {

    @Test
    fun tabletopPostureReducesPrimaryRatio() {
        val flatPolicy = resolveTabletVideoLayoutPolicy(
            widthDp = 1280,
            foldPosture = AppFoldPosture.Flat
        )
        val tabletopPolicy = resolveTabletVideoLayoutPolicy(
            widthDp = 1280,
            foldPosture = AppFoldPosture.Tabletop
        )

        assertTrue(tabletopPolicy.useTabletopLayout)
        assertTrue(tabletopPolicy.primaryRatio < flatPolicy.primaryRatio)
        assertEquals(0.55f, tabletopPolicy.primaryRatio)
    }

    @Test
    fun bookPostureDoesNotTriggerTabletopLayout() {
        val policy = resolveTabletVideoLayoutPolicy(
            widthDp = 1280,
            foldPosture = AppFoldPosture.Book
        )

        assertFalse(policy.useTabletopLayout)
        assertEquals(0.72f, policy.primaryRatio)
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun cinemaLayoutHidesCurtainOnTabletop() {
        val policy = resolveTabletCinemaLayoutPolicy(
            widthDp = 1280,
            foldPosture = AppFoldPosture.Tabletop
        )

        assertTrue(policy.useTabletopLayout)
        assertEquals(0, policy.curtainPeekWidthDp)
        assertEquals(0, policy.curtainOpenWidthDp)
    }

    @Test
    fun cinemaLayoutKeepsCurtainOnFlat() {
        val policy = resolveTabletCinemaLayoutPolicy(
            widthDp = 1280,
            foldPosture = AppFoldPosture.Flat
        )

        assertFalse(policy.useTabletopLayout)
        assertTrue(policy.curtainOpenWidthDp > 0)
    }

    @Test
=======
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
    fun halfOpenedPosturesDisableVideoDetailSharedElementMorph() {
        assertTrue(shouldUseVideoDetailSharedElementMorph(AdaptiveFoldPosture.Flat))
        assertFalse(shouldUseVideoDetailSharedElementMorph(AdaptiveFoldPosture.Book))
        assertFalse(shouldUseVideoDetailSharedElementMorph(AdaptiveFoldPosture.Tabletop))
    }
}
