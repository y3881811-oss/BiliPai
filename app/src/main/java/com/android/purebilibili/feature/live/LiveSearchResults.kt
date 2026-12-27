package com.android.purebilibili.feature.live

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.android.purebilibili.data.repository.LIVE_SEARCH_PAGE_SIZE
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.util.toUserFriendlyMessage
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.util.toUserFriendlyMessage
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.util.toUserFriendlyMessage
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.util.toUserFriendlyMessage
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.util.toUserFriendlyMessage
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.util.toUserFriendlyMessage
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import kotlinx.coroutines.launch
import com.android.purebilibili.R
import com.android.purebilibili.core.util.localizedString

internal class LiveSearchResults<T> {
    var items by mutableStateOf<List<T>>(emptyList())
        private set
    var total by mutableStateOf<Int?>(null)
        private set
    var nextPage by mutableIntStateOf(1)
        private set
    var hasMore by mutableStateOf(false)
        private set
    var loading by mutableStateOf(false)
        private set
    var loadingMore by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set
    var moreError by mutableStateOf<String?>(null)
        private set

    private val requests = LiveBrowseRequestPolicy()
    private var job: Job? = null

    fun clear() {
        requests.invalidate()
        job?.cancel()
        items = emptyList()
        total = null
        nextPage = 1
        hasMore = false
        loading = false
        loadingMore = false
        error = null
        moreError = null
    }

    fun load(
        scope: CoroutineScope,
        keyword: String,
        reset: Boolean,
        itemKey: (T) -> Long,
        fetch: suspend (String, Int) -> Result<Pair<List<T>, Int?>>,
    ) {
        if (keyword.isBlank()) return
        val request = (if (reset) requests.refresh() else requests.loadMore(hasMore)) ?: return
        if (reset) job?.cancel()
        loading = reset
        loadingMore = !reset
        error = null
        moreError = null
        job = scope.launch {
            val result = fetch(keyword, request.page)
            if (!requests.owns(request)) return@launch
            result
                .onSuccess { (newItems, count) ->
                    requests.succeed(request)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    items = (if (reset) newItems else items + newItems).distinctBy(itemKey)
                    if (reset || count != null) total = count
                    nextPage = request.page + 1
                    hasMore = newItems.isNotEmpty() && (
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
                    val previousSize = items.size
                    items = (if (reset) newItems else items + newItems).distinctBy(itemKey)
                    if (reset || count != null) total = count
                    nextPage = request.page + 1
                    hasMore = newItems.isNotEmpty() && (reset || items.size > previousSize) && (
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
                        total?.let { items.size < it }
                            ?: (newItems.size == LIVE_SEARCH_PAGE_SIZE)
                        )
                }
                .onFailure {
                    requests.fail(request)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    if (reset) error = it.message ?: localizedString(R.string.w12_live_search_failed, "直播搜索失败")
                    else moreError = it.message ?: localizedString(R.string.w12_load_more_failed, "加载更多失败")
=======
                    if (reset) error = it.toUserFriendlyMessage(localizedString(R.string.w12_live_search_failed, "直播搜索失败"))
                    else moreError = it.toUserFriendlyMessage(localizedString(R.string.w12_load_more_failed, "加载更多失败"))
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    if (reset) error = it.toUserFriendlyMessage(localizedString(R.string.w12_live_search_failed, "直播搜索失败"))
                    else moreError = it.toUserFriendlyMessage(localizedString(R.string.w12_load_more_failed, "加载更多失败"))
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    if (reset) error = it.toUserFriendlyMessage(localizedString(R.string.w12_live_search_failed, "直播搜索失败"))
                    else moreError = it.toUserFriendlyMessage(localizedString(R.string.w12_load_more_failed, "加载更多失败"))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    if (reset) error = it.toUserFriendlyMessage(localizedString(R.string.w12_live_search_failed, "直播搜索失败"))
                    else moreError = it.toUserFriendlyMessage(localizedString(R.string.w12_load_more_failed, "加载更多失败"))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    if (reset) error = it.toUserFriendlyMessage(localizedString(R.string.w12_live_search_failed, "直播搜索失败"))
                    else moreError = it.toUserFriendlyMessage(localizedString(R.string.w12_load_more_failed, "加载更多失败"))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    if (reset) error = it.toUserFriendlyMessage(localizedString(R.string.w12_live_search_failed, "直播搜索失败"))
                    else moreError = it.toUserFriendlyMessage(localizedString(R.string.w12_load_more_failed, "加载更多失败"))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                }
            loading = false
            loadingMore = false
        }
    }
}
