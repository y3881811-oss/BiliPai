package com.android.purebilibili.feature.plugin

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
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
    }
}
