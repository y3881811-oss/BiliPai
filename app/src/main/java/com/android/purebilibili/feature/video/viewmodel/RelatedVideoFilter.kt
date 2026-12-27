package com.android.purebilibili.feature.video.viewmodel

import com.android.purebilibili.core.plugin.BuiltinPluginIds
import com.android.purebilibili.core.plugin.PluginManager
import com.android.purebilibili.data.model.response.RelatedVideo
import com.android.purebilibili.data.model.response.VideoItem
import com.android.purebilibili.data.model.response.toVideoItem
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.feature.plugin.filterVideoTagMatches
=======
import com.android.purebilibili.feature.plugin.filterVideoTagMatchesCachedAndPrefetch
import com.android.purebilibili.feature.plugin.filterVideoTagMatchesFromCache
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
import com.android.purebilibili.plugin.sdk.FeedKind
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.feature.plugin.filterVideoTagMatchesCachedAndPrefetch
import com.android.purebilibili.feature.plugin.filterVideoTagMatchesFromCache
import com.android.purebilibili.plugin.sdk.FeedKind
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/** 保留推荐接口的尺寸信息与条目身份，同时复用视频过滤规则及过滤后的顺序。 */
internal fun filterRelatedVideoCandidates(
    items: List<RelatedVideo>,
    filter: (List<VideoItem>) -> List<VideoItem>,
): List<RelatedVideo> {
    val originals = items.associateBy { it.aid to it.bvid }
    return filter(items.map { it.toVideoItem() }).mapNotNull { originals[it.aid to it.bvid] }
}

internal suspend fun filterRelatedVideoRecommendations(items: List<RelatedVideo>): List<RelatedVideo> {
    PluginManager.awaitPluginReady(BuiltinPluginIds.AD_FILTER)
    PluginManager.awaitPluginReady(BuiltinPluginIds.FEED_FILTER)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    com.android.purebilibili.core.network.NetworkModule.appContext?.let {
        com.android.purebilibili.core.store.ContentFilterRules.snapshot(it)
    }
    val filtered = filterRelatedVideoCandidates(items) {
        PluginManager.filterFeedItemsBeforeContentProjection(it, feedKind = FeedKind.GENERIC)
    }
<<<<<<< HEAD
    return filterVideoTagMatches(filtered, bvid = { it.bvid }, asVideoItem = { it.toVideoItem() })
=======
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    com.android.purebilibili.core.network.NetworkModule.appContext?.let { ctx ->
        com.android.purebilibili.core.store.ContentFilterRules.snapshot(ctx)
        com.android.purebilibili.core.plugin.json.JsonPluginManager.initialize(ctx)
    }
    val filtered = withContext(Dispatchers.Default) {
        filterRelatedVideoCandidates(items) { candidates ->
            val afterBuiltin = PluginManager.filterFeedItemsBeforeContentProjection(candidates, feedKind = FeedKind.GENERIC)
            com.android.purebilibili.core.plugin.json.JsonPluginManager.filterVideos(afterBuiltin)
        }
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    return filterVideoTagMatchesCachedAndPrefetch(
        filtered,
        bvid = { it.bvid },
        asVideoItem = { it.toVideoItem() },
    )
}

internal suspend fun filterRelatedVideoRecommendationsFromCache(
    items: List<RelatedVideo>,
): List<RelatedVideo> {
    return filterVideoTagMatchesFromCache(
        items = items,
        bvid = { it.bvid },
        asVideoItem = { it.toVideoItem() },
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
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}
