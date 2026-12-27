package com.android.purebilibili.feature.home

import com.android.purebilibili.core.util.appendDistinctByKey
import com.android.purebilibili.core.util.prependDistinctByKey
import com.android.purebilibili.data.model.response.VideoItem
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList

internal fun mapHomeFollowDynamicItemsToVideos(
    items: List<com.android.purebilibili.data.model.response.DynamicItem>,
    blockedMids: Set<Long>,
): List<com.android.purebilibili.data.model.response.VideoItem> {
    return items.mapNotNull { item ->
        if ((item.modules.module_author?.mid ?: 0) in blockedMids) return@mapNotNull null

        val archive = item.modules.module_dynamic?.major?.archive ?: return@mapNotNull null
        if (!shouldIncludeHomeFollowDynamicInVideoFeed(archive.bvid)) {
            return@mapNotNull null
        }

        val resolvedAid = resolveDynamicArchiveAid(
            archiveAid = archive.aid,
            fallbackId = 0L
        )
        com.android.purebilibili.data.model.response.VideoItem(
            id = resolvedAid,
            bvid = archive.bvid,
            dynamicId = item.id_str.trim(),
            aid = resolvedAid,
            title = archive.title,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            isChargingArc = archive.isChargingExclusive,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            isChargingArc = archive.isChargingExclusive,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            isChargingArc = archive.isChargingExclusive,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            isChargingArc = archive.isChargingExclusive,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            isChargingArc = archive.isChargingExclusive,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            isChargingArc = archive.isChargingExclusive,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            pic = archive.cover,
            duration = parseDurationText(archive.duration_text),
            owner = com.android.purebilibili.data.model.response.Owner(
                mid = item.modules.module_author?.mid ?: 0,
                name = item.modules.module_author?.name ?: "",
                face = item.modules.module_author?.face ?: ""
            ),
            stat = com.android.purebilibili.data.model.response.Stat(
                view = parseStatText(archive.stat.play),
                danmaku = parseStatText(archive.stat.danmaku)
            )
        )
    }
}

//  解析时长文本 "10:24" -> 624 秒
private fun parseDurationText(text: String): Int {
    val parts = text.split(":")
    return try {
        when (parts.size) {
            2 -> parts[0].toInt() * 60 + parts[1].toInt()
            3 -> parts[0].toInt() * 3600 + parts[1].toInt() * 60 + parts[2].toInt()
            else -> 0
        }
    } catch (e: Exception) { 0 }
}

//  解析统计文本 "123.4万" -> 1234000
private fun parseStatText(text: String): Int {
    return try {
        if (text.contains("万")) {
            (text.replace("万", "").toFloat() * 10000).toInt()
        } else if (text.contains("亿")) {
            (text.replace("亿", "").toFloat() * 100000000).toInt()
        } else {
            text.toIntOrNull() ?: 0
        }
    } catch (e: Exception) { 0 }
}

internal data class HomeFollowFeedMerge(
    val videos: ImmutableList<VideoItem>,
    val insertedCount: Int,
    val canPrepend: Boolean,
)

internal fun mergeHomeFollowFeed(
    currentVideos: List<VideoItem>,
    incomingVideos: List<VideoItem>,
    isLoadMore: Boolean,
    incrementalRefreshEnabled: Boolean,
    usedUpdateBaseline: Boolean,
    forceReplace: Boolean,
    requestVideos: List<VideoItem> = currentVideos,
): HomeFollowFeedMerge {
    val removedKeys = if (requestVideos === currentVideos) emptySet() else {
        val currentKeys = currentVideos.mapTo(HashSet(), HomeFeedMergePolicy::keyOf)
        requestVideos.mapNotNullTo(HashSet()) { video ->
            HomeFeedMergePolicy.keyOf(video).takeUnless { it in currentKeys }
        }
    }
    val eligibleVideos = if (removedKeys.isEmpty()) incomingVideos else {
        incomingVideos.filterNot { HomeFeedMergePolicy.keyOf(it) in removedKeys }
    }
    val canPrepend = !forceReplace &&
        (usedUpdateBaseline || (!isLoadMore && incrementalRefreshEnabled)) &&
        (currentVideos.isEmpty() || run {
            val currentBvids = currentVideos.mapTo(HashSet()) { it.bvid }
            val currentIds = currentVideos.mapTo(HashSet()) { it.id }
            eligibleVideos.any { it.bvid in currentBvids || it.id in currentIds }
        })
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val merged = when {
        forceReplace -> eligibleVideos
        isLoadMore -> appendDistinctByKey(currentVideos, eligibleVideos, HomeFeedMergePolicy::keyOf)
        canPrepend -> prependDistinctByKey(currentVideos, eligibleVideos, HomeFeedMergePolicy::keyOf)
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
    val retained = if (!forceReplace && (isLoadMore || canPrepend)) {
        syncFollowChargeBadges(currentVideos, eligibleVideos)
    } else currentVideos
    val merged = when {
        forceReplace -> eligibleVideos
        isLoadMore -> appendDistinctByKey(retained, eligibleVideos, HomeFeedMergePolicy::keyOf)
        canPrepend -> prependDistinctByKey(retained, eligibleVideos, HomeFeedMergePolicy::keyOf)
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
        else -> eligibleVideos
    }.toImmutableList()
    return HomeFollowFeedMerge(merged, (merged.size - currentVideos.size).coerceAtLeast(0), canPrepend)
}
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

// 增量合并保留旧卡片的位置和本地状态，只同步同一动态、同一稿件的充电标记。
private fun syncFollowChargeBadges(current: List<VideoItem>, incoming: List<VideoItem>): List<VideoItem> {
    if (current.isEmpty() || incoming.isEmpty()) return current
    val latest = incoming.associateBy(HomeFeedMergePolicy::keyOf)
    var updated: MutableList<VideoItem>? = null
    current.forEachIndexed { index, video ->
        val fresh = latest[HomeFeedMergePolicy.keyOf(video)] ?: return@forEachIndexed
        if (fresh.bvid == video.bvid && fresh.isChargingArc != video.isChargingArc) {
            val result = updated ?: current.toMutableList().also { updated = it }
            result[index] = video.copy(isChargingArc = fresh.isChargingArc)
        }
    }
    return updated ?: current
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
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
