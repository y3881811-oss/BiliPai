package com.android.purebilibili.feature.video.ui.feedback

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class VideoActionCountMotionPolicyTest {
    @Test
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
    fun restoredIconsStayStillAndOnlyFreshActivationsPulse() {
        assertFalse(shouldAnimateVideoActionActivation(false, true, 0, 0, false))
        assertFalse(shouldAnimateVideoActionActivation(true, true, 1, 0, false))
        assertFalse(shouldAnimateVideoActionActivation(false, true, 1, 1, false))
        assertFalse(shouldAnimateVideoActionActivation(false, true, 2, 1, true))
        assertTrue(shouldAnimateVideoActionActivation(false, true, 2, 1, false))
    }

    @Test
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
    fun hydrationAndBackgroundRefresh_doNotAnimate() {
        assertFalse(shouldAnimateVideoActionCountChange("0", "120", 0, 0, false))
        assertFalse(shouldAnimateVideoActionCountChange("120", "121", 1, 1, false))
    }

    @Test
    fun localCountChange_canAnimateOnceIncludingZeroToOne() {
        assertTrue(shouldAnimateVideoActionCountChange("120", "121", 1, 0, false))
        assertTrue(shouldAnimateVideoActionCountChange("点赞", "1", 1, 0, false))
        assertTrue(shouldAnimateVideoActionCountChange("1", "点赞", 2, 1, false))
        assertFalse(shouldAnimateVideoActionCountChange("121", "122", 1, 1, false))
    }

    @Test
    fun formattedCountThatDidNotChange_andPlainLabelsStayStill() {
        assertFalse(shouldAnimateVideoActionCountChange("1.2万", "1.2万", 1, 0, false))
        assertFalse(shouldAnimateVideoActionCountChange("投币", "已投", 1, 0, false))
    }

    @Test
    fun reducedMotion_disablesCountMovement() {
        assertFalse(shouldAnimateVideoActionCountChange("120", "121", 1, 0, true))
    }

    @Test
    fun armingFavorite_doesNotArmLikeOrCoin() {
        val requests = VideoActionCountRequests()
        requests.requestFavorite()
        assertFalse(shouldAnimateVideoActionCountChange("10", "11", requests.like, 0, false))
        assertFalse(shouldAnimateVideoActionCountChange("10", "11", requests.coin, 0, false))
        assertTrue(shouldAnimateVideoActionCountChange("10", "11", requests.favorite, 0, false))
    }
}
