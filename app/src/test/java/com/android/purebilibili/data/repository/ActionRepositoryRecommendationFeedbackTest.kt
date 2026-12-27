package com.android.purebilibili.data.repository

import com.android.purebilibili.core.network.AppSignUtils
import com.android.purebilibili.core.store.TokenManager
import com.android.purebilibili.data.model.response.RecommendationFeedbackMetadata
import com.android.purebilibili.data.model.response.RecommendationFeedbackReason
import com.android.purebilibili.data.model.response.RecommendationFeedbackType
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertFailsWith

class ActionRepositoryRecommendationFeedbackTest {

    @Test
    fun `feedback credentials retain their issuing platform`() {
        val request = RecommendationFeedbackRequest(goto = "av", resourceId = "123", reasonId = 4, feedbackId = null)
        for ((platform, key) in listOf(
            TokenManager.ACCESS_TOKEN_PLATFORM_TV to AppSignUtils.TV_APP_KEY,
            TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID to AppSignUtils.ANDROID_APP_KEY,
            TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID_HD to AppSignUtils.ANDROID_HD_APP_KEY,
        )) {
            val params = buildRecommendationFeedbackParams(request, "token", 100L, platform)
            assertEquals(
                mapOf(
                    "goto" to "av",
                    "id" to "123",
                    "reason_id" to "4",
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    "build" to "1",
                    "mobi_app" to "android",
=======
                    "spmid" to "tm.recommend.0.0",
                    "build" to "1",
                    "mobi_app" to if (platform == TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID_HD) "android_hd" else "android",
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    "spmid" to "tm.recommend.0.0",
                    "build" to "1",
                    "mobi_app" to if (platform == TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID_HD) "android_hd" else "android",
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    "spmid" to "tm.recommend.0.0",
                    "build" to "1",
                    "mobi_app" to if (platform == TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID_HD) "android_hd" else "android",
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    "spmid" to "tm.recommend.0.0",
                    "build" to "1",
                    "mobi_app" to if (platform == TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID_HD) "android_hd" else "android",
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    "spmid" to "tm.recommend.0.0",
                    "build" to "1",
                    "mobi_app" to if (platform == TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID_HD) "android_hd" else "android",
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    "spmid" to "tm.recommend.0.0",
                    "build" to "1",
                    "mobi_app" to if (platform == TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID_HD) "android_hd" else "android",
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    "appkey" to key,
                    "access_key" to "token",
                    "ts" to "100",
                ),
                params,
            )
        }
        assertFailsWith<IllegalArgumentException> {
            buildRecommendationFeedbackParams(request, "token", 100L, "unknown")
        }
    }

    @Test
    fun `dislike request only contains reason id`() {
        val request = buildRecommendationFeedbackRequest(
            metadata = RecommendationFeedbackMetadata(
                goto = "av",
                param = "123",
                supportsServerSync = true
            ),
            reason = RecommendationFeedbackReason(
                id = 4,
                name = "UP主",
                type = RecommendationFeedbackType.DISLIKE
            )
        )
        val params = buildRecommendationFeedbackParams(
            request = assertNotNull(request),
            accessToken = "token",
            timestamp = 100L
        )

        assertEquals("4", params["reason_id"])
        assertFalse(params.containsKey("feedback_id"))
    }

    @Test
    fun `feedback request only contains feedback id`() {
        val request = buildRecommendationFeedbackRequest(
            metadata = RecommendationFeedbackMetadata(
                goto = "av",
                param = "123",
                supportsServerSync = true
            ),
            reason = RecommendationFeedbackReason(
                id = 2,
                name = "色情低俗",
                type = RecommendationFeedbackType.FEEDBACK
            )
        )
        val params = buildRecommendationFeedbackParams(
            request = assertNotNull(request),
            accessToken = "token",
            timestamp = 100L
        )

        assertEquals("2", params["feedback_id"])
        assertFalse(params.containsKey("reason_id"))
    }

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
    fun `feedback request carries card attribution fields`() {
        val request = buildRecommendationFeedbackRequest(
            metadata = RecommendationFeedbackMetadata(
                goto = "av",
                param = "123",
                supportsServerSync = true,
                trackId = "all_0.router-pegasus-1-2.3.4",
                creatorMid = 456L,
                rid = 17L,
                tagId = 88L,
                reportData = "report-data",
            ),
            reason = RecommendationFeedbackReason(
                id = 4,
                name = "UP主",
                type = RecommendationFeedbackType.DISLIKE
            )
        )
        val params = buildRecommendationFeedbackParams(
            request = assertNotNull(request),
            accessToken = "token",
            timestamp = 100L
        )

        assertEquals("tm.recommend.0.0", params["spmid"])
        assertEquals("all_0.router-pegasus-1-2.3.4", params["track_id"])
        assertEquals("456", params["mid"])
        assertEquals("17", params["rid"])
        assertEquals("88", params["tag_id"])
        assertEquals("report-data", params["report_data"])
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
    fun `local fallback does not build server request`() {
        val request = buildRecommendationFeedbackRequest(
            metadata = RecommendationFeedbackMetadata(
                goto = "av",
                param = "123",
                supportsServerSync = true
            ),
            reason = RecommendationFeedbackReason(name = "这个内容")
        )

        assertNull(request)
    }
}
