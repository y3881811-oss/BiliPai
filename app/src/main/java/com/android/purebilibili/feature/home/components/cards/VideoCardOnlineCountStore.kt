package com.android.purebilibili.feature.home.components.cards

import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import com.android.purebilibili.core.network.NetworkModule
import com.android.purebilibili.core.ui.components.LocalPageImageLoadingAllowed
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
import androidx.compose.runtime.State
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import com.android.purebilibili.core.network.NetworkModule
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
import com.android.purebilibili.data.model.response.VideoItem
import java.util.concurrent.ConcurrentHashMap
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

private const val VIDEO_CARD_ONLINE_COUNT_TTL_MS = 60_000L

// 有界化上限：正常一屏可见卡片不到 20 张，512 条足够覆盖一次长会话的所有滚动历史。
internal const val VIDEO_CARD_ONLINE_COUNT_MAX_ENTRIES = 512

internal fun shouldLoadVideoCardOnlineCount(
    showOnlineCount: Boolean,
    bvid: String,
    cid: Long
): Boolean {
    return showOnlineCount && bvid.isNotBlank() && cid > 0L
}

internal fun resolveVideoCardOnlineCountText(
    showOnlineCount: Boolean,
    onlineCount: String
): String {
    return if (showOnlineCount) onlineCount.trim() else ""
}

internal fun resolveVideoCardOnlineCountKey(bvid: String, cid: Long): String {
    return "${bvid.trim()}#$cid"
}

private data class VideoCardOnlineCountCacheEntry(
    val text: String,
    val fetchedAtMs: Long
)

internal class VideoCardOnlineCountStore(
    private val fetchOnlineCount: suspend (String, Long) -> String,
    private val nowMs: () -> Long = { System.currentTimeMillis() },
    private val ttlMs: Long = VIDEO_CARD_ONLINE_COUNT_TTL_MS,
    private val maxEntries: Int = VIDEO_CARD_ONLINE_COUNT_MAX_ENTRIES
) {
    private val states = ConcurrentHashMap<String, MutableStateFlow<String>>()
    private val cache = ConcurrentHashMap<String, VideoCardOnlineCountCacheEntry>()
    private val inFlight = ConcurrentHashMap<String, Unit>()
    // A composed card keeps its flow even when scroll/transition budgets pause collection.
    private val owners = ConcurrentHashMap<String, Int>()
    internal val stateEntryCount: Int get() = states.size

    fun retain(bvid: String, cid: Long) {
        owners.merge(resolveVideoCardOnlineCountKey(bvid, cid), 1) { count, increment -> count + increment }
    }

    fun release(bvid: String, cid: Long) {
        owners.computeIfPresent(resolveVideoCardOnlineCountKey(bvid, cid)) { _, count ->
            (count - 1).takeIf { it > 0 }
        }
        sweepCachesIfOverCap()
    }

    fun observe(bvid: String, cid: Long): StateFlow<String> {
        val key = resolveVideoCardOnlineCountKey(bvid = bvid, cid = cid)
        val state = states.computeIfAbsent(key) {
            MutableStateFlow(cache[key]?.text.orEmpty())
        }
        // Observation alone can allocate thousands of entries without a successful request.
        sweepCachesIfOverCap(protectedKey = key)
        return state.asStateFlow()
    }

    suspend fun refreshIfNeeded(bvid: String, cid: Long) {
        if (!shouldLoadVideoCardOnlineCount(showOnlineCount = true, bvid = bvid, cid = cid)) {
            return
        }

        val normalizedBvid = bvid.trim()
        val key = resolveVideoCardOnlineCountKey(bvid = normalizedBvid, cid = cid)
        val state = states.computeIfAbsent(key) {
            MutableStateFlow(cache[key]?.text.orEmpty())
        }
        val currentTimeMs = nowMs()
        val cached = cache[key]
        if (cached != null && currentTimeMs - cached.fetchedAtMs < ttlMs) {
            if (state.value != cached.text) {
                state.value = cached.text
            }
            return
        }
        if (inFlight.putIfAbsent(key, Unit) != null) {
            return
        }

        try {
            val text = fetchOnlineCount(normalizedBvid, cid).trim()
            if (text.isNotEmpty()) {
                cache[key] = VideoCardOnlineCountCacheEntry(
                    text = text,
                    fetchedAtMs = nowMs()
                )
                sweepCachesIfOverCap()
            } else {
                cache.remove(key)
            }
            state.value = text
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            state.value = ""
        } finally {
            inFlight.remove(key)
            sweepCachesIfOverCap(protectedKey = key)
        }
    }

    /**
     * 长时间刷首页会为每张卡片累积一个 StateFlow + 缓存条目且永不释放。
     * 超过容量上限后：过期条目直接清 cache，未被订阅（卡片已不可见）的 StateFlow 一并清；
     * 仍超限再按最旧 fetchedAtMs 淘汰。仍被订阅的 StateFlow 保留，避免冻结可见卡片。
     */
    @Synchronized
    private fun sweepCachesIfOverCap(protectedKey: String? = null) {
        if (cache.size > maxEntries) {
            val now = nowMs()
            val staleIterator = cache.entries.iterator()
            while (staleIterator.hasNext()) {
                val entry = staleIterator.next()
                if (now - entry.value.fetchedAtMs >= ttlMs) {
                    staleIterator.remove()
                    removeUnsubscribedState(entry.key, protectedKey)
                }
            }
        }
        if (cache.size > maxEntries) {
            cache.entries.asSequence()
                .sortedBy { it.value.fetchedAtMs }
                .take(cache.size - maxEntries)
                .toList()
                .forEach { entry ->
                    cache.remove(entry.key)
                    removeUnsubscribedState(entry.key, protectedKey)
                }
        }
        if (states.size > maxEntries) {
            for (key in states.keys) {
                if (states.size <= maxEntries) break
                removeUnsubscribedState(key, protectedKey)
            }
        }
    }

    fun trimForBackground() {
        cache.clear()
        for (key in states.keys) {
            removeUnsubscribedState(key)
        }
    }

    private fun removeUnsubscribedState(key: String, protectedKey: String? = null) {
        if (key == protectedKey || owners.containsKey(key) || inFlight.containsKey(key)) return
        val flow = states[key] ?: return
        if (flow.subscriptionCount.value == 0) {
            states.remove(key, flow)
        }
    }
}

@Volatile
private var onlineCountStoreInitialized = false

private val defaultVideoCardOnlineCountStore by lazy {
    onlineCountStoreInitialized = true
    VideoCardOnlineCountStore(
        fetchOnlineCount = { bvid, cid ->
            val response = NetworkModule.api.getOnlineCount(bvid = bvid, cid = cid)
            if (response.code == 0) {
                response.data?.total.orEmpty()
            } else {
                ""
            }
        }
    )
}

internal fun trimVideoCardOnlineCountStoreForBackground() {
    if (onlineCountStoreInitialized) {
        defaultVideoCardOnlineCountStore.trimForBackground()
    }
}

@Composable
internal fun rememberVideoCardOnlineCount(
    video: VideoItem,
    showOnlineCount: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    isVisibleInWindow: Boolean = true,
): String {
    if (!shouldLoadVideoCardOnlineCount(showOnlineCount, video.bvid, video.cid)) {
        return ""
    }
    return key(video.bvid, video.cid) {
        rememberActiveVideoCardOnlineCount(bvid = video.bvid, cid = video.cid, isVisibleInWindow = isVisibleInWindow)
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
    imageWorkAllowed: State<Boolean>,
): State<String>? {
    if (!shouldLoadVideoCardOnlineCount(showOnlineCount, video.bvid, video.cid)) {
        return null
    }
    return key(video.bvid, video.cid) {
        rememberActiveVideoCardOnlineCount(bvid = video.bvid, cid = video.cid, imageWorkAllowed = imageWorkAllowed)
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
}

@Composable
private fun rememberActiveVideoCardOnlineCount(
    bvid: String,
    cid: Long,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    isVisibleInWindow: Boolean,
): String {
=======
    imageWorkAllowed: State<Boolean>,
): State<String> {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    imageWorkAllowed: State<Boolean>,
): State<String> {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    imageWorkAllowed: State<Boolean>,
): State<String> {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    imageWorkAllowed: State<Boolean>,
): State<String> {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    imageWorkAllowed: State<Boolean>,
): State<String> {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    imageWorkAllowed: State<Boolean>,
): State<String> {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val onlineCountFlow = remember(bvid, cid) {
        defaultVideoCardOnlineCountStore.observe(
            bvid = bvid,
            cid = cid
        )
    }
    DisposableEffect(bvid, cid, onlineCountFlow) {
        defaultVideoCardOnlineCountStore.retain(bvid, cid)
        onDispose { defaultVideoCardOnlineCountStore.release(bvid, cid) }
    }
    val homeCardAuxiliaryWorkAllowed = LocalHomeCardAuxiliaryWorkAllowed.current
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val latestBaseAllowed = rememberUpdatedState(isVisibleInWindow && LocalPageImageLoadingAllowed.current)
    // Keep the last displayed text while home is covered or scrolling. Dropping only the
    // subscription avoids applying another visible card's shared request result mid-flight.
    var onlineCount by remember(bvid, cid, onlineCountFlow) { mutableStateOf(onlineCountFlow.value) }

    LaunchedEffect(bvid, cid, onlineCountFlow, homeCardAuxiliaryWorkAllowed) {
        snapshotFlow { latestBaseAllowed.value && homeCardAuxiliaryWorkAllowed.value }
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
    // Keep the last displayed text while home is covered or scrolling. Dropping only the
    // subscription avoids applying another visible card's shared request result mid-flight.
    val onlineCount = remember(bvid, cid, onlineCountFlow) { mutableStateOf(onlineCountFlow.value.trim()) }

    LaunchedEffect(bvid, cid, onlineCountFlow, imageWorkAllowed, homeCardAuxiliaryWorkAllowed) {
        snapshotFlow { imageWorkAllowed.value && homeCardAuxiliaryWorkAllowed.value }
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
            .distinctUntilChanged()
            .collectLatest { allowed ->
                if (!allowed) return@collectLatest
                launch {
                    defaultVideoCardOnlineCountStore.refreshIfNeeded(
                        bvid = bvid,
                        cid = cid,
                    )
                }
                onlineCountFlow.collect { latest ->
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    onlineCount = latest
=======
                    onlineCount.value = resolveVideoCardOnlineCountText(true, latest)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    onlineCount.value = resolveVideoCardOnlineCountText(true, latest)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    onlineCount.value = resolveVideoCardOnlineCountText(true, latest)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    onlineCount.value = resolveVideoCardOnlineCountText(true, latest)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    onlineCount.value = resolveVideoCardOnlineCountText(true, latest)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    onlineCount.value = resolveVideoCardOnlineCountText(true, latest)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                }
            }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    return resolveVideoCardOnlineCountText(
        showOnlineCount = true,
        onlineCount = onlineCount
    )
=======
    return onlineCount
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    return onlineCount
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    return onlineCount
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    return onlineCount
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    return onlineCount
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    return onlineCount
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}
