package com.android.purebilibili.feature.search

import com.android.purebilibili.core.filter.ContentListProjection
import com.android.purebilibili.core.filter.contentFiltered
import com.android.purebilibili.core.filter.keepsVideo
import com.android.purebilibili.data.model.response.SearchType
import com.android.purebilibili.data.model.response.VideoItem
import com.android.purebilibili.data.model.response.SearchUpItem
import com.android.purebilibili.data.model.response.LiveRoomSearchItem
import com.android.purebilibili.data.model.response.SearchLiveUserItem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.StateFlow

internal fun StateFlow<SearchUiState>.filteredSearchContent(scope: CoroutineScope): StateFlow<SearchUiState> {
    val videos = mutableMapOf<SearchType, ContentListProjection<VideoItem>>()
    val usersCache = mutableMapOf<SearchType, ContentListProjection<SearchUpItem>>()
    val roomsCache = mutableMapOf<SearchType, ContentListProjection<LiveRoomSearchItem>>()
    val liveUsersCache = mutableMapOf<SearchType, ContentListProjection<SearchLiveUserItem>>()
    return contentFiltered(scope) { state, rules ->
        fun filter(type: SearchType, page: SearchResultPageUiState): SearchResultPageUiState {
            val filtered = videos.getOrPut(type) { ContentListProjection() }.filter(page.searchResults, rules) {
                rules.keepsVideo(it, com.android.purebilibili.plugin.sdk.FeedKind.SEARCH)
            }
            val users = usersCache.getOrPut(type) { ContentListProjection() }.project(page.upResults, rules) { up ->
                if (rules.blocksUser(up.mid)) null else {
                val nested = up.res?.filterNot {
                    !rules.keepsVideo(
                        it.bvid, it.id, it.title, it.mid, it.author,
                        com.android.purebilibili.core.store.ContentVideoSurface.SEARCH,
                    )
                }
                if (nested == up.res) up else up.copy(res = nested)
                }
            }
            val rooms = roomsCache.getOrPut(type) { ContentListProjection() }.filter(page.liveResults, rules) { !rules.blocksUser(it.uid) }
            val liveUsers = liveUsersCache.getOrPut(type) { ContentListProjection() }.filter(page.liveUserResults, rules) { !rules.blocksUser(it.uid) }
            val visible = filtered.size + users.size + page.bangumiResults.size + page.matchResults.size +
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                rooms.size + liveUsers.size +
                page.articleResults.size + page.topicResults.size + page.photoResults.size
            val raw = page.searchResults.size + page.upResults.size + page.bangumiResults.size + page.matchResults.size +
                page.liveResults.size + page.liveUserResults.size + page.articleResults.size + page.topicResults.size + page.photoResults.size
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
                page.activityResults.size + rooms.size + liveUsers.size +
                page.articleResults.size + page.topicResults.size + page.photoResults.size
            val raw = page.searchResults.size + page.upResults.size + page.bangumiResults.size + page.matchResults.size +
                page.activityResults.size + page.liveResults.size + page.liveUserResults.size + page.articleResults.size + page.topicResults.size + page.photoResults.size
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
            return page.copy(
                searchResults = filtered, upResults = users,
                liveResults = rooms, liveUserResults = liveUsers,
                emptyStateReason = if (raw > 0) resolveSearchEmptyStateReason(raw, visible) else page.emptyStateReason,
            )
        }
        val pages = state.resultPages.mapValues { (type, page) -> filter(type, page) }
        val current = filter(state.searchType, state.toCurrentSearchResultPage())
        state.copy(resultPages = pages).withSearchResultPageMirrored(state.searchType, current)
    }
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

internal fun SearchUiState.videoItemsForTagBackfill(): List<VideoItem> {
    val pages = buildList {
        addAll(resultPages.values)
        add(toCurrentSearchResultPage())
    }
    return pages.flatMap { page ->
        buildList {
            addAll(page.searchResults)
            page.upResults.forEach { up ->
                up.res.orEmpty().forEach { add(it.toVideoItem()) }
            }
        }
    }.filter { it.bvid.isNotBlank() }.distinctBy { it.bvid }
}

internal fun SearchUiState.withoutBlockedVideoTags(
    blockedBvids: Set<String>,
): SearchUiState {
    if (blockedBvids.isEmpty()) return this
    val updatedPages = resultPages.mapValues { (_, page) ->
        page.withoutBlockedVideoTags(blockedBvids)
    }
    val currentPage = updatedPages[searchType]
    if (currentPage != null) {
        return copy(resultPages = updatedPages)
            .withSearchResultPageMirrored(searchType, currentPage)
    }
    val filteredSearchResults = searchResults.filterNot { it.bvid in blockedBvids }
    val filteredUpResults = upResults.withoutBlockedVideoTags(blockedBvids)
    if (filteredSearchResults.size == searchResults.size && filteredUpResults == upResults) {
        return this
    }
    val beforeVisibleCount = visibleResultCount()
    val visibleCount = filteredSearchResults.size + filteredUpResults.size +
        bangumiResults.size + matchResults.size + activityResults.size + liveResults.size +
        liveUserResults.size + articleResults.size + topicResults.size + photoResults.size
    return copy(
        resultPages = updatedPages,
        searchResults = filteredSearchResults,
        upResults = filteredUpResults,
        emptyStateReason = when {
            visibleCount > 0 -> SearchEmptyStateReason.NONE
            beforeVisibleCount > 0 -> SearchEmptyStateReason.FILTERED_OUT
            else -> emptyStateReason
        },
    )
}

internal fun SearchResultPageUiState.withoutBlockedVideoTags(
    blockedBvids: Set<String>,
): SearchResultPageUiState {
    if (blockedBvids.isEmpty()) return this
    val filteredSearchResults = searchResults.filterNot { it.bvid in blockedBvids }
    val filteredUpResults = upResults.withoutBlockedVideoTags(blockedBvids)
    if (filteredSearchResults.size == searchResults.size && filteredUpResults == upResults) {
        return this
    }
    val beforeVisibleCount = visibleResultCount()
    val visibleCount = filteredSearchResults.size + filteredUpResults.size +
        bangumiResults.size + matchResults.size + activityResults.size + liveResults.size +
        liveUserResults.size + articleResults.size + topicResults.size + photoResults.size
    return copy(
        searchResults = filteredSearchResults,
        upResults = filteredUpResults,
        totalCount = visibleCount,
        emptyStateReason = when {
            visibleCount > 0 -> SearchEmptyStateReason.NONE
            beforeVisibleCount > 0 -> SearchEmptyStateReason.FILTERED_OUT
            else -> emptyStateReason
        },
    )
}

private fun List<SearchUpItem>.withoutBlockedVideoTags(
    blockedBvids: Set<String>,
): List<SearchUpItem> = map { up ->
    val nested = up.res ?: return@map up
    val filtered = nested.filterNot { it.bvid in blockedBvids }
    if (filtered.size == nested.size) up else up.copy(res = filtered)
}

private fun SearchResultPageUiState.visibleResultCount(): Int =
    searchResults.size + upResults.size + bangumiResults.size + matchResults.size +
        activityResults.size + liveResults.size + liveUserResults.size + articleResults.size +
        topicResults.size + photoResults.size

private fun SearchUiState.visibleResultCount(): Int =
    searchResults.size + upResults.size + bangumiResults.size + matchResults.size +
        activityResults.size + liveResults.size + liveUserResults.size + articleResults.size +
        topicResults.size + photoResults.size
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
