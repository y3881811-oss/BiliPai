package com.android.purebilibili.core.filter

import com.android.purebilibili.core.store.ContentFilterHistory
import com.android.purebilibili.core.store.ContentFilterHit
import com.android.purebilibili.core.store.ContentFilterReason
import com.android.purebilibili.core.store.ContentFilterSnapshot
import com.android.purebilibili.core.store.ContentVideoSurface
import com.android.purebilibili.core.store.FilteredContentKind
import com.android.purebilibili.data.model.response.VideoItem
import com.android.purebilibili.plugin.sdk.FeedKind

internal fun ContentFilterSnapshot.keepsVideo(item: VideoItem, kind: FeedKind): Boolean = keepsVideo(
    bvid = item.bvid,
    aid = item.aid.takeIf { it > 0L } ?: item.id,
    title = item.title,
    mid = item.owner.mid,
    author = item.owner.name,
    followed = item.isFollowed,
<<<<<<< HEAD
<<<<<<< HEAD
=======
    zoneNames = com.android.purebilibili.feature.plugin.zoneNamesForVideo(item),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    zoneNames = com.android.purebilibili.feature.plugin.zoneNamesForVideo(item),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    surface = when (kind) {
        FeedKind.HOME_RECOMMEND -> ContentVideoSurface.RECOMMEND
        FeedKind.HOME_POPULAR -> ContentVideoSurface.POPULAR
        FeedKind.HOME_RANK -> ContentVideoSurface.RANK
        FeedKind.SEARCH -> ContentVideoSurface.SEARCH
        else -> ContentVideoSurface.OTHER
    },
)

internal fun ContentFilterSnapshot.keepsVideo(
    bvid: String, aid: Long, title: String, mid: Long, author: String,
    surface: ContentVideoSurface, followed: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
): Boolean {
    val reason = videoFilterReason(title, mid, followed, surface) ?: return true
    val matchedRule = if (reason == ContentFilterReason.KEYWORD) firstMatchingSharedKeyword(title).orEmpty() else ""
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    zoneNames: Collection<String> = emptyList(),
): Boolean {
    val reason = videoFilterReason(title, mid, followed, surface, zoneNames) ?: return true
    val matchedRule = when (reason) {
        ContentFilterReason.KEYWORD -> firstMatchingSharedKeyword(title).orEmpty()
        ContentFilterReason.CATEGORY -> firstMatchingZoneKeyword(zoneNames).orEmpty()
        ContentFilterReason.TITLE_PATTERN -> firstMatchingTitlePattern(title).orEmpty()
        ContentFilterReason.AD_TITLE -> firstMatchingAdKeyword(title).orEmpty()
        else -> ""
    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    recordFilteredVideo(bvid, aid, title, author, reason, authorMid = mid, matchedRule = matchedRule)
    return false
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal fun recordFilteredVideo(item: VideoItem, reason: ContentFilterReason, pluginName: String = "") {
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
internal fun recordFilteredVideo(
    item: VideoItem,
    reason: ContentFilterReason,
    pluginName: String = "",
    matchedRule: String = "",
) {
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
    recordFilteredVideo(
        bvid = item.bvid,
        aid = item.aid.takeIf { it > 0L } ?: item.id,
        title = item.title,
        author = item.owner.name,
        reason = reason,
        pluginName = pluginName,
        authorMid = item.owner.mid,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        matchedRule = matchedRule,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        matchedRule = matchedRule,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        matchedRule = matchedRule,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        matchedRule = matchedRule,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        matchedRule = matchedRule,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        matchedRule = matchedRule,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )
}

private fun recordFilteredVideo(
    bvid: String,
    aid: Long,
    title: String,
    author: String,
    reason: ContentFilterReason,
    pluginName: String = "",
    authorMid: Long = 0L,
    matchedRule: String = "",
) {
    val id = when {
        bvid.isNotBlank() -> bvid
        aid > 0L -> "av$aid"
        title.isBlank() -> return
        else -> "$author\u0000$title"
    }
    ContentFilterHistory.record(
        FilteredContentKind.VIDEO,
        ContentFilterHit(
            id = id,
            text = title,
            author = author,
            reason = reason,
            pluginName = pluginName,
            authorMid = authorMid,
            matchedRule = matchedRule,
        ),
    )
}
