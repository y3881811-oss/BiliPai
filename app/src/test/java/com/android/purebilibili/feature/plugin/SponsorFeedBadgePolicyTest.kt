package com.android.purebilibili.feature.plugin

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.data.model.response.SponsorActionType
import com.android.purebilibili.data.model.response.SponsorCategory
import com.android.purebilibili.data.model.response.SponsorSegment
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class SponsorFeedBadgePolicyTest {

    @Test
    fun sponsorFeedBadge_sponsorSegmentShowsBadge() {
        val label = resolveSponsorFeedBadgeLabel(
            listOf(feedSegment(category = SponsorCategory.SPONSOR))
        )

        assertEquals(SPONSOR_FEED_BADGE_LABEL, label)
    }

    @Test
    fun sponsorFeedBadge_nonSponsorSegmentsShowNoBadge() {
        // 自我推广、开场片尾等类别不属于「恰饭」，不应误标。
        val label = resolveSponsorFeedBadgeLabel(
            listOf(
                feedSegment(category = SponsorCategory.SELFPROMO),
                feedSegment(category = SponsorCategory.INTRO),
                feedSegment(category = SponsorCategory.OUTRO),
            )
        )

        assertNull(label)
    }

    @Test
    fun sponsorFeedBadge_emptySegmentsShowNoBadge() {
        assertNull(resolveSponsorFeedBadgeLabel(emptyList()))
    }

    private fun feedSegment(category: String): SponsorSegment {
        return SponsorSegment(
            segment = listOf(10f, 20f),
            UUID = "uuid-$category",
            category = category,
            actionType = SponsorActionType.SKIP,
        )
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
import kotlin.test.Test
import kotlin.test.assertEquals
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.util.IdUtils
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import kotlin.test.assertSame

class SponsorFeedBadgePolicyTest {
    @Test
    fun sponsorBadgeRetry_usesBoundedExponentialBackoff() {
        assertEquals(5_000L, sponsorFeedBadgeRetryDelayMs(1))
        assertEquals(10_000L, sponsorFeedBadgeRetryDelayMs(2))
        assertEquals(20_000L, sponsorFeedBadgeRetryDelayMs(3))
        assertEquals(40_000L, sponsorFeedBadgeRetryDelayMs(4))
        assertEquals(60_000L, sponsorFeedBadgeRetryDelayMs(5))
        assertEquals(60_000L, sponsorFeedBadgeRetryDelayMs(100))
    }

    @Test
    fun sponsorBadge_preservesExistingLabelsAndDoesNotDuplicateServerBadge() {
        val existing = listOf("充电专属", "合作")
        assertSame(existing, mergeFeedStatusLabels(existing, null))
        val merged = mergeFeedStatusLabels(existing, SPONSOR_FEED_BADGE_LABEL)
        assertEquals(listOf("充电专属", "合作", "恰饭"), merged)
        assertSame(merged, mergeFeedStatusLabels(merged, SPONSOR_FEED_BADGE_LABEL))
        assertEquals(listOf("恰饭"), mergeFeedStatusLabels(emptyList(), SPONSOR_FEED_BADGE_LABEL))
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Test
    fun resolveSponsorFeedBadgeBvid_convertsAppFeedAvIdsAndRejectsNonVideos() {
        val expectedBv = IdUtils.av2bv(170001L)
        assertEquals(expectedBv, resolveSponsorFeedBadgeBvid(expectedBv))
        assertEquals(expectedBv, resolveSponsorFeedBadgeBvid("  $expectedBv  "))
        assertEquals(expectedBv, resolveSponsorFeedBadgeBvid("bv" + expectedBv.substring(2)))
        assertEquals(expectedBv, resolveSponsorFeedBadgeBvid("av170001"))
        assertEquals(expectedBv, resolveSponsorFeedBadgeBvid("AV170001"))
        assertNull(resolveSponsorFeedBadgeBvid(""))
        assertNull(resolveSponsorFeedBadgeBvid("av0"))
        assertNull(resolveSponsorFeedBadgeBvid("av-1"))
        assertNull(resolveSponsorFeedBadgeBvid("avabc"))
        assertNull(resolveSponsorFeedBadgeBvid("av2251799813685248"))
        assertNull(resolveSponsorFeedBadgeBvid("bangumi:12345"))
        assertNull(resolveSponsorFeedBadgeBvid("dynamic:67890"))
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
}
