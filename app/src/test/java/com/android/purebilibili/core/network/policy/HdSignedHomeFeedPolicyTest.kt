package com.android.purebilibili.core.network.policy

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class HdSignedHomeFeedPolicyTest {
    @Test
    fun matchesOnlyHdSignedPhoneFeed() {
        val host = "app.bilibili.com"
        val path = "/x/v2/feed/index"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertTrue(isHdSignedHomeFeedRequest(host, path, "android_i"))
        assertFalse(isHdSignedHomeFeedRequest(host, path, "android"))
        assertFalse(isHdSignedHomeFeedRequest(host, path, "android_hd"))
        assertFalse(isHdSignedHomeFeedRequest(host, path, null))
        assertFalse(isHdSignedHomeFeedRequest(host, "$path/story", "android_i"))
        assertFalse(isHdSignedHomeFeedRequest("api.bilibili.com", path, "android_i"))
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
        assertTrue(isHdSignedHomeFeedRequest(host, path, "android_hd"))
        assertFalse(isHdSignedHomeFeedRequest(host, path, "android"))
        assertFalse(isHdSignedHomeFeedRequest(host, path, "android_i"))
        assertFalse(isHdSignedHomeFeedRequest(host, path, null))
        assertFalse(isHdSignedHomeFeedRequest(host, "$path/story", "android_hd"))
        assertFalse(isHdSignedHomeFeedRequest("api.bilibili.com", path, "android_hd"))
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
}
