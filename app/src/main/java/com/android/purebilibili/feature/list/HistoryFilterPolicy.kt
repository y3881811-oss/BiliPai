package com.android.purebilibili.feature.list

import com.android.purebilibili.data.model.response.HistoryBusiness
import com.android.purebilibili.data.model.response.HistoryItem
import com.android.purebilibili.data.model.response.VideoItem
import com.android.purebilibili.R
import com.android.purebilibili.core.util.localizedString

internal enum class HistoryContentFilter(val label: String, val labelRes: Int) {
    ALL("全部", R.string.w13_all),
    VIDEO("视频", R.string.w13_video),
    PGC("番剧", R.string.w13_bangumi),
    LIVE("直播", R.string.w13_live),
    ARTICLE("专栏", R.string.w13_article);

    fun localizedLabel(): String = localizedString(labelRes, label)
}

internal fun resolveHistoryListType(filter: HistoryContentFilter): String? {
    return when (filter) {
        HistoryContentFilter.ALL -> null
        HistoryContentFilter.VIDEO -> "archive"
        HistoryContentFilter.PGC -> null
        HistoryContentFilter.LIVE -> "live"
        HistoryContentFilter.ARTICLE -> "article"
    }
}

internal fun filterHistoryItemsByContent(
    items: List<VideoItem>,
    filter: HistoryContentFilter,
    resolveHistoryItem: (VideoItem) -> HistoryItem?
): List<VideoItem> {
    if (filter == HistoryContentFilter.ALL) return items

    return items.filter { video ->
        when (resolveHistoryItem(video)?.business) {
            HistoryBusiness.PGC -> filter == HistoryContentFilter.PGC
            HistoryBusiness.LIVE -> filter == HistoryContentFilter.LIVE
            HistoryBusiness.ARTICLE -> filter == HistoryContentFilter.ARTICLE
            HistoryBusiness.CHEESE,
            HistoryBusiness.ARCHIVE,
            HistoryBusiness.UNKNOWN,
            null -> filter == HistoryContentFilter.VIDEO
        }
    }
}

internal fun shouldLoadMoreHistoryFilterResults(
    filter: HistoryContentFilter,
    filteredItemCount: Int,
    hasMore: Boolean,
    isLoading: Boolean
): Boolean {
    return filter != HistoryContentFilter.ALL &&
        filteredItemCount == 0 &&
        hasMore &&
        !isLoading
}
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/** 仅在分页静止且无程序化切换动画时回写筛选状态，避免跨页点击经过中间页时串台。 */
internal fun resolveSettledHistoryFilter(
    filters: List<HistoryContentFilter>,
    settledPage: Int,
    isScrollInProgress: Boolean,
    isTabSelectionInProgress: Boolean,
): HistoryContentFilter? {
    if (isScrollInProgress || isTabSelectionInProgress) return null
    return filters.getOrNull(settledPage)
}

/** 判断点击目标页时是否需要同步驱动 Pager（即使筛选态与目标相同，失步或残留偏移时仍需归位）。 */
internal fun shouldSyncHistoryPagerToTarget(
    currentPage: Int,
    currentPageOffsetFraction: Float,
    targetPage: Int,
    isTabSelectionInProgress: Boolean,
): Boolean = isTabSelectionInProgress ||
    currentPage != targetPage ||
    kotlin.math.abs(currentPageOffsetFraction) > 0.001f
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
