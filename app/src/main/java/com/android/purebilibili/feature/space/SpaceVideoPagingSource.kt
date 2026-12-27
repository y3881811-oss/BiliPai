package com.android.purebilibili.feature.space

import androidx.paging.PagingSource
import com.android.purebilibili.core.paging.ForwardPage
import com.android.purebilibili.core.paging.ForwardPagingSource
import com.android.purebilibili.data.model.response.SpaceVideoItem
import com.android.purebilibili.data.model.response.VideoSortOrder
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive

internal data class SpaceVideoPageKey(val number: Int? = null)
internal data class SpaceVideoPageChunk(val number: Int, val items: List<SpaceVideoItem>, val total: Int)

/** 首屏或定位结果作为当前窗口种子，后续页接续该窗口，最早优先按服务端页码递减。 */
internal fun spaceVideoPagingSource(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    seed: SpaceVideoPageChunk,
=======
    seed: SpaceVideoPageChunk?,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    seed: SpaceVideoPageChunk?,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    seed: SpaceVideoPageChunk?,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    seed: SpaceVideoPageChunk?,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    seed: SpaceVideoPageChunk?,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    seed: SpaceVideoPageChunk?,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    order: VideoSortOrder,
    pageSize: Int,
    loadPage: suspend (Int) -> SpaceVideoPageChunk,
): PagingSource<SpaceVideoPageKey, SpaceVideoPageChunk> {
    val seen = mutableSetOf<String>()
    return ForwardPagingSource(SpaceVideoPageKey()) { key ->
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val chunk = key.number?.let { loadPage(it) } ?: seed
=======
        val chunk = key.number?.let { loadPage(it) } ?: seed ?: loadPage(1)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        val chunk = key.number?.let { loadPage(it) } ?: seed ?: loadPage(1)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        val chunk = key.number?.let { loadPage(it) } ?: seed ?: loadPage(1)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val chunk = key.number?.let { loadPage(it) } ?: seed ?: loadPage(1)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val chunk = key.number?.let { loadPage(it) } ?: seed ?: loadPage(1)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val chunk = key.number?.let { loadPage(it) } ?: seed ?: loadPage(1)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        currentCoroutineContext().ensureActive()
        val items = chunk.items.filter { seen.add(it.bvid.ifBlank { it.aid.toString() }) }
        val next = if (items.isEmpty()) null else resolveNextSpaceVideoPage(order, chunk.number, chunk.total, pageSize)
        ForwardPage(listOf(chunk.copy(items = items)), next?.let(::SpaceVideoPageKey))
    }
}
