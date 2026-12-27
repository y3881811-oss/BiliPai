package com.android.purebilibili.feature.live

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import android.content.Context
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.filter.ContentListProjection
import com.android.purebilibili.core.filter.contentFiltered
import com.android.purebilibili.core.store.ContentFilterHistory
import com.android.purebilibili.core.store.ContentFilterHit
import com.android.purebilibili.core.store.ContentFilterRules
import com.android.purebilibili.core.store.ContentFilterSnapshot
import com.android.purebilibili.core.store.FilteredContentKind
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD

internal fun StateFlow<LiveListUiState>.filteredLiveContent(
    context: Context,
    scope: CoroutineScope,
    snapshots: Flow<ContentFilterSnapshot> = ContentFilterRules.observeSettings(context),
=======
import kotlinx.coroutines.flow.filterNotNull

internal fun StateFlow<LiveListUiState>.filteredLiveContent(
    scope: CoroutineScope,
    snapshots: Flow<ContentFilterSnapshot> = ContentFilterRules.current.filterNotNull(),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
): StateFlow<LiveListUiState> {
    val contentRooms = ContentListProjection<LiveRoomItem>()
    val followedRooms = ContentListProjection<LiveRoomItem>()
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import kotlinx.coroutines.flow.filterNotNull

internal const val LIVE_RECOMMEND_MIN_VISIBLE_ITEMS = 10
internal const val LIVE_RECOMMEND_MAX_AUTO_BACKFILL_PAGES = 6

internal fun countVisibleLiveRecommendRooms(
    rooms: List<LiveRoomItem>,
    rules: ContentFilterSnapshot?,
): Int {
    if (rules == null) return rooms.size
    return rooms.count { room ->
<<<<<<< HEAD
        rules.liveBlockMatch(room.title, room.uname, room.areaName) == null
=======
        rules.liveBlockMatch(room.title, room.uname, room.areaName, room.parentAreaName) == null
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
}

internal fun shouldAutoBackfillLiveRecommend(
    isRecommendTab: Boolean,
    visibleCount: Int,
    targetVisibleCount: Int,
    hasMore: Boolean,
    isLoading: Boolean,
    isLoadingMore: Boolean,
    hasError: Boolean,
    autoBackfillPagesLoaded: Int,
    lastAppendAddedRawRooms: Boolean = true,
    maxAutoBackfillPages: Int = LIVE_RECOMMEND_MAX_AUTO_BACKFILL_PAGES,
): Boolean = isRecommendTab &&
    hasMore &&
    !isLoading &&
    !isLoadingMore &&
    !hasError &&
    lastAppendAddedRawRooms &&
    visibleCount < targetVisibleCount &&
    autoBackfillPagesLoaded < maxAutoBackfillPages

internal fun StateFlow<LiveListUiState>.filteredLiveContent(
    scope: CoroutineScope,
    snapshots: Flow<ContentFilterSnapshot> = ContentFilterRules.current.filterNotNull(),
): StateFlow<LiveListUiState> {
<<<<<<< HEAD
    val contentRooms = ContentListProjection<LiveRoomItem>()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
    return contentFiltered(scope, snapshots) { state, rules ->
        state.copy(
            // 仅过滤展示列表；原始分页保留，撤销或删除规则后可直接恢复。
            contentItems = contentRooms.filter(state.contentItems, rules) { room ->
<<<<<<< HEAD
<<<<<<< HEAD
                // 直播标题/主播名名单在内容过滤插件中管理，也必须随插件开关生效。
                val match = rules.liveBlockMatch(room.title, room.uname)
=======
                // 直播标题/主播名/分区名单在内容过滤插件中管理，也必须随插件开关生效。
                val match = rules.liveBlockMatch(room.title, room.uname, room.areaName)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val recommendRooms = ContentListProjection<LiveRoomItem>()
    val areaRooms = ContentListProjection<LiveRoomItem>()
    return contentFiltered(scope, snapshots) { state, rules ->
        val ignoreAreas = state.selectedAreaIndex != LIVE_HOME_RECOMMEND_INDEX &&
            rules.liveAreaBlocksRecommendOnly
        val projection = if (ignoreAreas) areaRooms else recommendRooms
        state.copy(
            // 仅过滤展示列表；原始分页保留，撤销或删除规则后可直接恢复。
            contentItems = projection.filter(state.contentItems, rules) { room ->
                // 直播标题/主播名/分区名单在内容过滤插件中管理，也必须随插件开关生效。
                val match = rules.liveBlockMatch(
                    title = room.title,
                    upName = room.uname,
                    areaName = room.areaName,
                    parentAreaName = room.parentAreaName,
                    ignoreAreas = ignoreAreas,
                )
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                if (match != null) {
                    recordFilteredLiveRoom(room, match.first.reason, match.second)
                    false
                } else {
                    true
                }
            }.toImmutableList(),
<<<<<<< HEAD
            followItems = followedRooms.filter(state.followItems, rules) { room ->
<<<<<<< HEAD
                val match = rules.liveBlockMatch(room.title, room.uname)
=======
                val match = rules.liveBlockMatch(room.title, room.uname, room.areaName)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                // 直播标题/主播名/分区名单在内容过滤插件中管理，也必须随插件开关生效。
                val match = rules.liveBlockMatch(room.title, room.uname, room.areaName)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
                if (match != null) {
                    recordFilteredLiveRoom(room, match.first.reason, match.second)
                    false
                } else {
                    true
                }
            }.toImmutableList(),
<<<<<<< HEAD
=======
            // 直播屏蔽只作用于推荐列表；“我关注的直播”天然是关注关系，整体豁免。
            followItems = state.followItems,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            // 直播屏蔽只作用于推荐列表；“我关注的直播”天然是关注关系，整体豁免。
            followItems = state.followItems,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
    }
}

internal fun ContentFilterSnapshot.liveBlockMatch(
    title: String,
    upName: String,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
): Pair<com.android.purebilibili.core.store.LiveBlockField, String>? =
    if (keywordFilteringEnabled) liveBlocks.firstMatch(title, upName) else null
=======
    areaName: String = "",
): Pair<com.android.purebilibili.core.store.LiveBlockField, String>? =
    if (keywordFilteringEnabled) liveBlocks.firstMatch(title, upName, areaName) else null
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    areaName: String = "",
=======
    areaName: String = "",
    parentAreaName: String = "",
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    ignoreAreas: Boolean = false,
): Pair<com.android.purebilibili.core.store.LiveBlockField, String>? {
    if (!keywordFilteringEnabled) return null
    val rules = if (ignoreAreas) liveBlocks.copy(areas = emptySet()) else liveBlocks
<<<<<<< HEAD
    return rules.firstMatch(title, upName, areaName)
}
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    return rules.firstMatch(title, upName, areaName, parentAreaName)
}
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

internal fun recordFilteredLiveRoom(
    room: LiveRoomItem,
    reason: com.android.purebilibili.core.store.ContentFilterReason,
    matchedRule: String,
) {
    if (room.roomId <= 0L && room.title.isBlank()) return
    ContentFilterHistory.record(
        FilteredContentKind.LIVE,
        ContentFilterHit(
            id = if (room.roomId > 0L) room.roomId.toString() else room.title,
            text = room.title,
            author = room.uname,
            reason = reason,
            authorMid = room.uid,
            matchedRule = matchedRule,
        ),
    )
}

internal fun recordFilteredLiveRoom(
    room: com.android.purebilibili.data.model.response.LiveRoom,
    reason: com.android.purebilibili.core.store.ContentFilterReason,
    matchedRule: String,
) {
    if (room.roomid <= 0L && room.title.isBlank()) return
    ContentFilterHistory.record(
        FilteredContentKind.LIVE,
        ContentFilterHit(
            id = if (room.roomid > 0L) room.roomid.toString() else room.title,
            text = room.title,
            author = room.uname,
            reason = reason,
            authorMid = room.uid,
            matchedRule = matchedRule,
        ),
    )
}
