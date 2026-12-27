package com.android.purebilibili.feature.home

import com.android.purebilibili.core.filter.ContentListProjection
import com.android.purebilibili.core.filter.contentFiltered
import com.android.purebilibili.core.filter.keepsVideo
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
import android.content.Context
import com.android.purebilibili.core.filter.recordFilteredVideo
import com.android.purebilibili.core.store.ContentFilterRules
import com.android.purebilibili.core.store.ContentFilterSnapshot
<<<<<<< HEAD
import kotlinx.coroutines.flow.Flow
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
import com.android.purebilibili.feature.live.liveBlockMatch
import com.android.purebilibili.feature.live.recordFilteredLiveRoom
import kotlinx.coroutines.flow.Flow
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.data.model.response.VideoItem
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.StateFlow
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD

internal fun StateFlow<HomeUiState>.filteredHomeContent(scope: CoroutineScope): StateFlow<HomeUiState> {
    val videos = mutableMapOf<Pair<HomeCategory, PopularSubCategory?>, ContentListProjection<VideoItem>>()
    val todayQueue = ContentListProjection<VideoItem>()
    return contentFiltered(scope) { state, rules ->
        val projected = state.mapHomeCategoryContent { category, popular, content ->
            val cache = videos.getOrPut(category to popular) { ContentListProjection() }
            content.copy(
                videos = cache.filter(content.videos, rules) {
                    rules.keepsVideo(it, category.toFeedKind(popular))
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
import kotlinx.coroutines.flow.filterNotNull

internal fun StateFlow<HomeUiState>.filteredHomeContent(
    scope: CoroutineScope,
    context: Context? = null,
    snapshots: Flow<ContentFilterSnapshot>? = null,
): StateFlow<HomeUiState> {
    val rules = snapshots ?: context?.let(ContentFilterRules::observeSettings)
        ?: ContentFilterRules.current.filterNotNull()
    val videos = mutableMapOf<Pair<HomeCategory, PopularSubCategory?>, ContentListProjection<VideoItem>>()
    val todayQueue = ContentListProjection<VideoItem>()
    return contentFiltered(scope, rules) { state, rules ->
        val projected = state.mapHomeCategoryContent { category, popular, content ->
            val cache = videos.getOrPut(category to popular) { ContentListProjection() }
            content.copy(
                videos = cache.filter(content.videos, rules) { video ->
                    // 标题与 UP 名快捷名单都按字面量匹配，并跟随内容过滤插件开关。
                    val recommendationMatch = if (category == HomeCategory.RECOMMEND && rules.keywordFilteringEnabled) {
                        rules.recommendationBlocks.firstMatch(video.title, video.owner.name)
                    } else null
                    if (recommendationMatch != null) {
                        recordFilteredVideo(
                            video,
                            recommendationMatch.first.reason,
                            matchedRule = recommendationMatch.second,
                        )
                        false
                    } else {
                        rules.keepsVideo(video, category.toFeedKind(popular))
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
                }.toImmutableList(),
                liveRooms = content.liveRooms.filterNot { rules.blocksUser(it.uid) }.toImmutableList(),
=======
                }.toImmutableList(),
                liveRooms = content.liveRooms.filter { room ->
                    if (rules.blocksUser(room.uid)) return@filter false
                    val match = rules.liveBlockMatch(
                        title = room.title,
                        upName = room.uname,
                        areaName = room.areaName,
                        parentAreaName = room.parentName,
                    )
                    if (match != null) {
                        recordFilteredLiveRoom(room, match.first.reason, match.second)
                        false
                    } else {
                        true
                    }
                }.toImmutableList(),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                followedLiveRooms = content.followedLiveRooms.filterNot { rules.blocksUser(it.uid) }.toImmutableList(),
            )
        }
        projected.copy(todayWatchPlan = state.todayWatchPlan?.let { plan ->
            plan.copy(
                videoQueue = todayQueue.filter(plan.videoQueue, rules) {
                    rules.keepsVideo(it, com.android.purebilibili.plugin.sdk.FeedKind.HOME_RECOMMEND)
                }.toImmutableList(),
                upRanks = plan.upRanks.filterNot { rules.blocksUser(it.mid) }.toImmutableList(),
            )
        })
    }
}
