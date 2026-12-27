package com.android.purebilibili.data.repository

import com.android.purebilibili.core.network.AppSignUtils
import com.android.purebilibili.core.store.HomeFeedCardStyle
import com.android.purebilibili.core.store.TokenManager
import com.android.purebilibili.data.model.response.VideoItem
import kotlinx.coroutines.CancellationException
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class HomeFeedRequestPolicyTest {
    @Test
    fun legacyLoginRetainsPhoneIdentityAndRequestsWideCovers() {
        val initial = buildSignedHomePhoneFeedParams(idx = 0, accessToken = "test-token", platform = TokenManager.ACCESS_TOKEN_PLATFORM_TV, timestampSec = 123L)
        val next = buildSignedHomePhoneFeedParams(idx = 3, accessToken = "test-token", platform = TokenManager.ACCESS_TOKEN_PLATFORM_TV, flush = HOME_FEED_FLUSH_PULL_UP, timestampSec = 124L)
        assertEquals(AppSignUtils.TV_APP_KEY, initial["appkey"])
        assertEquals("android", initial["mobi_app"])
        assertEquals("android", initial["device"])
        assertEquals("8130300", initial["build"])
        assertEquals("test-token", initial["access_key"])
        assertEquals("true", initial["pull"])
        assertEquals("false", next["pull"])
        assertEquals("3", next["idx"])
        assertNull(initial["ps"])
        assertNull(next["ps"])
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertEquals("1", initial["column"])
        assertEquals("1", next["column"])
=======
        assertEquals("4", initial["column"])
        assertEquals("4", next["column"])
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        assertEquals("4", initial["column"])
        assertEquals("4", next["column"])
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        assertEquals("4", initial["column"])
        assertEquals("4", next["column"])
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        assertEquals("4", initial["column"])
        assertEquals("4", next["column"])
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        assertEquals("4", initial["column"])
        assertEquals("4", next["column"])
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        assertEquals("4", initial["column"])
        assertEquals("4", next["column"])
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        assertEquals("5", initial["flush"])
        assertEquals("8", next["flush"])
        assertEquals("124", next["ts"])
    }

    @Test
    fun manualRefreshRemainsPullEvenAfterPaginationAdvanced() {
        val refresh = buildSignedHomePhoneFeedParams(
            idx = 7, accessToken = "test-token", platform = TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID,
            flush = HOME_FEED_FLUSH_PULL_DOWN, timestampSec = 123L,
        )
        assertEquals("true", refresh["pull"])
        assertEquals("6", refresh["flush"])
        assertEquals("7", refresh["idx"])
    }

    @Test
    fun androidCredentialUsesItsOwnAppKeyAndSignature() {
        val android = buildSignedHomePhoneFeedParams(idx = 0, accessToken = "test-token", platform = TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID, timestampSec = 123L)
        val tv = buildSignedHomePhoneFeedParams(idx = 0, accessToken = "test-token", platform = TokenManager.ACCESS_TOKEN_PLATFORM_TV, timestampSec = 123L)
        assertEquals(AppSignUtils.ANDROID_APP_KEY, android["appkey"])
        assertNotEquals(tv["sign"], android["sign"])
        assertEquals(AppSignUtils.signForAndroidApi(android - "sign")["sign"], android["sign"])
    }

    @Test
    fun blankUnknownAndHdCredentialsCannotUsePhoneSigning() {
        assertFailsWith<IllegalArgumentException> {
            buildSignedHomePhoneFeedParams(0, " ", TokenManager.ACCESS_TOKEN_PLATFORM_TV)
        }
        for (platform in listOf(TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID_HD, "unknown")) {
            assertFailsWith<IllegalArgumentException> {
                buildSignedHomePhoneFeedParams(0, "test-token", platform)
            }
        }
    }

    @Test
    fun hdSigningUsesPhoneParametersAndOptionalAccessToken() {
        val initial = buildSignedHomeHdCredentialFeedParams(0, null, timestampSec = 123L)
        val next = buildSignedHomeHdCredentialFeedParams(1, "test-token", timestampSec = 124L)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertEquals("android_i", initial["mobi_app"])
        assertEquals("phone", initial["device"])
        assertEquals("8430300", initial["build"])
        assertEquals("1", initial["column"])
        assertEquals("8", initial["flush"])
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
        assertEquals("android_hd", initial["mobi_app"])
        assertEquals("pad", initial["device"])
        assertEquals("2001100", initial["build"])
        assertEquals("4", initial["column"])
        assertEquals("5", initial["flush"])
        assertNull(initial["window_size_type"])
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
        assertEquals("0", initial["idx"])
        assertEquals("true", initial["pull"])
        assertNull(initial["access_key"])
        assertEquals(AppSignUtils.ANDROID_HD_APP_KEY, initial["appkey"])
        assertNotNull(initial["sign"])
        assertEquals("1", next["idx"])
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertEquals("false", next["pull"])
=======
        assertEquals("true", next["pull"])
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        assertEquals("true", next["pull"])
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        assertEquals("true", next["pull"])
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        assertEquals("true", next["pull"])
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        assertEquals("true", next["pull"])
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        assertEquals("true", next["pull"])
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        assertEquals("test-token", next["access_key"])
        assertNotEquals(initial["sign"], next["sign"])
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun fourByThreeRequestsDoubleColumnCoversOnBothMobileRoutes() {
        val wideMobileCovers = usesWideMobileRecommendationCovers(HomeFeedCardStyle.OFFICIAL)
=======
    fun bothMobileRoutesSendActualGridColumns() {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    fun bothMobileRoutesSendActualGridColumns() {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    fun bothMobileRoutesSendActualGridColumns() {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    fun bothMobileRoutesSendActualGridColumns() {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    fun bothMobileRoutesSendActualGridColumns() {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    fun bothMobileRoutesSendActualGridColumns() {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val phone = buildSignedHomePhoneFeedParams(
            idx = 3,
            accessToken = "test-token",
            platform = TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            flush = HOME_FEED_FLUSH_PULL_UP,
            timestampSec = 123L,
            wideMobileCovers = wideMobileCovers,
=======
            columns = 5,
            flush = HOME_FEED_FLUSH_PULL_UP,
            timestampSec = 123L,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            columns = 5,
            flush = HOME_FEED_FLUSH_PULL_UP,
            timestampSec = 123L,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            columns = 5,
            flush = HOME_FEED_FLUSH_PULL_UP,
            timestampSec = 123L,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            columns = 5,
            flush = HOME_FEED_FLUSH_PULL_UP,
            timestampSec = 123L,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            columns = 5,
            flush = HOME_FEED_FLUSH_PULL_UP,
            timestampSec = 123L,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            columns = 5,
            flush = HOME_FEED_FLUSH_PULL_UP,
            timestampSec = 123L,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
        val hd = buildSignedHomeHdCredentialFeedParams(
            pageIndex = 0,
            accessToken = null,
            timestampSec = 123L,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            wideMobileCovers = wideMobileCovers,
        )
        assertEquals("2", phone["column"])
        assertEquals("2", hd["column"])
        assertTrue(usesWideMobileRecommendationCovers(HomeFeedCardStyle.CURRENT))
        assertTrue(usesWideMobileRecommendationCovers(HomeFeedCardStyle.BILIPAI))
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
            columns = 5,
        )
        assertEquals("4", phone["column"])
        assertEquals("4", hd["column"])
        assertEquals(
            "4",
            buildSignedHomePhoneFeedParams(0, "test-token", TokenManager.ACCESS_TOKEN_PLATFORM_TV, columns = 20)["column"],
        )
        assertEquals(
            "1",
            buildSignedHomeHdCredentialFeedParams(0, null, columns = 0)["column"],
        )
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
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Test
    fun fourThreeCoverStyleAsksServerForFourThreeCovers() {
        val phone = buildSignedHomePhoneFeedParams(
            idx = 0,
            accessToken = "test-token",
            platform = TokenManager.ACCESS_TOKEN_PLATFORM_TV,
            columns = 1,
            timestampSec = 123L,
            wideMobileCovers = false,
        )
        assertEquals("2", phone["column"])

        val widePhone = buildSignedHomePhoneFeedParams(
            idx = 0,
            accessToken = "test-token",
            platform = TokenManager.ACCESS_TOKEN_PLATFORM_TV,
            columns = 1,
            timestampSec = 123L,
        )
        assertEquals("1", widePhone["column"])

        val hd = buildSignedHomeHdCredentialFeedParams(
            pageIndex = 0,
            accessToken = "test-token",
            columns = 1,
            timestampSec = 123L,
        )
        assertEquals("android_hd", hd["mobi_app"])
        assertEquals("pad", hd["device"])
        assertEquals("2001100", hd["build"])
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Test
    fun unavailableMobileCredentialProducesWebOnlyResultAndNotice() {
        val web = listOf(VideoItem(bvid = "web"))
        val page = mergeHomeFeedResults(Result.success(web), Result.failure(IllegalStateException("missing credential"))).getOrThrow()
        assertEquals(web, page.videos)
        assertEquals(setOf(HomeFeedSource.WEB), page.sources)
        assertNotNull(page.notice)
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun missingTokenNoticeDependsOnStoredCredentialPlatform() {
        assertNull(resolveHomeFeedMissingTokenNotice(false, null, TokenManager.ACCESS_TOKEN_PLATFORM_TV))
        assertNull(resolveHomeFeedMissingTokenNotice(true, "hd-token", TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID_HD))

        val hdMissing = resolveHomeFeedMissingTokenNotice(true, "android-token", TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID)
        assertNotNull(hdMissing)
        assertTrue(hdMissing.contains("hd token") && !hdMissing.contains("手机token"))

        for ((token, platform) in listOf(
            "tv-token" to TokenManager.ACCESS_TOKEN_PLATFORM_TV,
            null to TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID_HD,
            " " to TokenManager.ACCESS_TOKEN_PLATFORM_ANDROID_HD,
            "unknown-token" to "unknown",
        )) {
            val notice = resolveHomeFeedMissingTokenNotice(true, token, platform)
            assertNotNull(notice)
            assertTrue(notice.contains("手机token") && notice.contains("hd token"))
        }
    }

    @Test
    fun mergedNoticesKeepFallbackAndHdTokenHintsOnce() {
        assertEquals("a；b", mergeHomeFeedNotices("a", null, "b", "a"))
        assertNull(mergeHomeFeedNotices(null, " "))
    }

    @Test
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun mergedFeedsDeduplicateAndKeepTheirActualSources() {
        val web = listOf(VideoItem(bvid = "shared"), VideoItem(bvid = "web"))
        val mobile = listOf(VideoItem(bvid = "phone"), VideoItem(bvid = "shared"))
        val page = mergeHomeFeedResults(Result.success(web), Result.success(mobile)).getOrThrow()
        assertEquals(listOf("phone", "shared", "web"), page.videos.map { it.bvid })
        assertEquals(setOf(HomeFeedSource.WEB, HomeFeedSource.MOBILE), page.sources)
        assertNull(page.notice)
    }

    @Test
    fun webFailureShowsMobileOnlyNotice() {
        val mobile = Result.success(listOf(VideoItem(bvid = "mobile")))
        val fallback = mergeHomeFeedResults(Result.failure(IllegalStateException("web failed")), mobile).getOrThrow()
        assertEquals(setOf(HomeFeedSource.MOBILE), fallback.sources)
        assertTrue(fallback.notice.orEmpty().contains("网页端推荐不可用"))
        val merged = mergeHomeFeedResults(Result.success(listOf(VideoItem(bvid = "web"))), mobile).getOrThrow()
        assertNull(merged.notice)
    }

    @Test
    fun emptyBranchesFailAndCancellationCannotBecomeFallback() {
        val empty = Result.success(emptyList<VideoItem>())
        assertTrue(mergeHomeFeedResults(empty, empty).isFailure)
        val cancelled = Result.failure<List<VideoItem>>(CancellationException("cancelled"))
        val videos = Result.success(listOf(VideoItem(bvid = "web")))
        assertFailsWith<CancellationException> { mergeHomeFeedResults(videos, cancelled) }
        assertFailsWith<CancellationException> { mergeHomeFeedResults(cancelled, videos) }
    }

    @Test
    fun desktopFeedParamsMatchOfficialWindowsFeedContract() {
        val initial = buildHomeDesktopFeedParams(idx = 0)
        val next = buildHomeDesktopFeedParams(idx = 2)

        assertEquals("1", initial["plat"])
        assertEquals("V1", initial["feed_version"])
        assertEquals("30", initial["ps"])
        assertEquals("0", initial["fresh_idx"])
        assertEquals("0", initial["fresh_type"])
        assertEquals("3", initial["x_num"])
        assertEquals("4", initial["y_num"])
        assertEquals("2", next["fresh_idx"])
        assertEquals("4", next["fresh_type"])
    }

    @Test
    fun sourceCursorsAdvanceOnlySucceededSources() {
        val initial = HomeFeedSourceCursors()
        assertEquals(0, initial.indexFor(HomeFeedSource.WEB))
        assertEquals(0, initial.indexFor(HomeFeedSource.DESKTOP))

        val afterPartial = initial.advance(setOf(HomeFeedSource.WEB, HomeFeedSource.DESKTOP))
        assertEquals(1, afterPartial.indexFor(HomeFeedSource.WEB))
        assertEquals(1, afterPartial.indexFor(HomeFeedSource.DESKTOP))
        assertEquals(0, afterPartial.indexFor(HomeFeedSource.MOBILE))

        val restored = HomeFeedSourceCursors.fromStorageMap(afterPartial.toStorageMap())
        assertEquals(afterPartial, restored)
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
    fun mobileFeedCursorUsesLastCardIdx() {
        val mobile = listOf(
            VideoItem(id = 1797308814L, bvid = "BV1"),
            VideoItem(id = 1797308805L, bvid = "BV2"),
        )
        val page = mergeOrderedHomeFeedResults(
            listOf(HomeFeedSource.MOBILE to Result.success(mobile))
        ).getOrThrow()

        assertEquals(1797308805, page.nextSourceCursors[HomeFeedSource.MOBILE])
        val next = HomeFeedSourceCursors().advance(page.succeededSources, page.nextSourceCursors)
        assertEquals(1797308805, next.indexFor(HomeFeedSource.MOBILE))
        assertNull(resolveNextHomeFeedCursor(HomeFeedSource.WEB, mobile))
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
    fun orderedMergeHonorsUserOrderAndProducesMultiSourceFallbackNotice() {
        val merged = mergeOrderedHomeFeedResults(
            listOf(
                HomeFeedSource.DESKTOP to Result.success(listOf(VideoItem(bvid = "D1"))),
                HomeFeedSource.MOBILE to Result.failure(IllegalStateException("mobile down")),
                HomeFeedSource.WEB to Result.success(listOf(VideoItem(bvid = "W1"))),
            )
        ).getOrThrow()

        assertEquals(listOf("D1", "W1"), merged.videos.map { it.bvid })
        assertEquals(setOf(HomeFeedSource.DESKTOP, HomeFeedSource.WEB), merged.sources)
        assertEquals(setOf(HomeFeedSource.DESKTOP, HomeFeedSource.WEB), merged.succeededSources)
        assertTrue(merged.notice.orEmpty().contains("手机端推荐不可用"))
    }
}
