// 文件路径: feature/plugin/SponsorFeedBadge.kt
package com.android.purebilibili.feature.plugin

import android.content.Context
import androidx.compose.runtime.Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.getValue
=======
import androidx.compose.runtime.State
import androidx.compose.runtime.compositionLocalOf
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.runtime.State
import androidx.compose.runtime.compositionLocalOf
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.runtime.State
import androidx.compose.runtime.compositionLocalOf
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.runtime.State
import androidx.compose.runtime.compositionLocalOf
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.State
import androidx.compose.runtime.compositionLocalOf
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.State
import androidx.compose.runtime.compositionLocalOf
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.key
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.platform.LocalContext
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.android.purebilibili.core.ui.components.VideoStatusBadges
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.purebilibili.core.coroutines.AppScope
import com.android.purebilibili.core.plugin.BuiltinPluginIds
import com.android.purebilibili.core.plugin.PluginManager
import com.android.purebilibili.core.ui.components.LocalListAuxiliaryWorkAllowed
import com.android.purebilibili.core.ui.components.LocalPageImageLoadingAllowed
import com.android.purebilibili.core.ui.rememberVisualWorkActive
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.util.Logger
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.data.model.response.SponsorCategory
import com.android.purebilibili.data.model.response.SponsorSegment
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.util.IdUtils
import com.android.purebilibili.core.util.Logger
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.util.IdUtils
import com.android.purebilibili.core.util.Logger
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.data.repository.SponsorBlockRepository
import com.android.purebilibili.feature.home.components.cards.LocalHomeCardAuxiliaryWorkAllowed
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/** 本地库或当前社区服务器存在恰饭片段时显示。 */
internal const val SPONSOR_FEED_BADGE_LABEL = "恰饭"

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal fun resolveSponsorFeedBadgeLabel(segments: List<SponsorSegment>): String? {
    return if (segments.any { it.category == SponsorCategory.SPONSOR }) {
        SPONSOR_FEED_BADGE_LABEL
    } else {
        null
    }
}

/**
 * 列表恰饭角标的进程内缓存：列表页同屏可能同时出现同一 bvid 的主卡与转发卡，
 * 且空结果（非恰饭）占绝大多数，需要比播放页片段缓存更长的 TTL 避免滚动往返反复请求。
 */
internal object SponsorFeedBadgeStore {
    private const val CACHE_LIMIT = 256
    private const val CACHE_TTL_MS = 30 * 60 * 1000L

    internal data class CachedFeedBadge(val label: String?, val expiresAtMs: Long)

    internal data class ActiveGateConfig(
        val config: SponsorBlockFeedBadgeConfig,
        val localRevision: Int?,
    )

    private data class RemoteBadgeKey(val bvid: String, val serverBaseUrl: String)

    private val cache = LinkedHashMap<RemoteBadgeKey, CachedFeedBadge>()
    // Optional badges are serialized. Waiting callers recheck the cache after acquiring
    // the permit; cancellation leaves no independent request or stale in-flight owner.
    private val requests = Mutex()

=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
private const val FEED_BADGE_RETRY_BASE_MS = 5_000L
private const val FEED_BADGE_RETRY_MAX_MS = 60_000L
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
private const val FEED_BADGE_RETRY_BASE_MS = 5_000L
private const val FEED_BADGE_RETRY_MAX_MS = 60_000L
private const val MAX_SPONSOR_AID = 1L shl 51

/**
 * 统一规范化视频卡片标识：App 端推荐流等接口可能只返回 aid（表现为 `av12345`），
 * 需先转为标准 BV 号再查询社区与本地空降角标；非视频条目（如 `bangumi:` / `dynamic:`）返回 null。
 */
internal fun resolveSponsorFeedBadgeBvid(videoId: String): String? {
    val trimmed = videoId.trim()
    if (trimmed.isEmpty()) return null
    if (trimmed.startsWith("BV")) return trimmed
    if (trimmed.startsWith("bv")) return "BV" + trimmed.substring(2)
    if (trimmed.startsWith("av", ignoreCase = true)) {
        val aid = trimmed.substring(2).toLongOrNull() ?: return null
        if (aid !in 1L until MAX_SPONSOR_AID) return null
        return IdUtils.av2bv(aid).takeIf { it.startsWith("BV") }
    }
    return null
}
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

internal data class SponsorFeedBadgeDisplay(
    val label: String?,
    val applyLabel: Boolean,
    val refreshAfterMs: Long? = null,
    val retryableFailure: Boolean = false,
)

internal fun sponsorFeedBadgeRetryDelayMs(failureAttempt: Int): Long {
    var delay = FEED_BADGE_RETRY_BASE_MS
    repeat((failureAttempt - 1).coerceIn(0, 4)) {
        delay = (delay * 2).coerceAtMost(FEED_BADGE_RETRY_MAX_MS)
    }
    return delay
}

internal object SponsorFeedBadgeStore {
    internal data class ActiveGateConfig(
        val config: SponsorBlockFeedBadgeConfig,
        val localRevision: Int?,
        val remoteRevision: Long?,
    )

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    @Volatile
    private var sharedGate: StateFlow<ActiveGateConfig?>? = null

    /**
     * 全应用共享单一插件与配置监听流，避免列表每张视频卡片各自新建 `combine` 与 DataStore 订阅。
     */
    fun observeActiveGate(context: Context): StateFlow<ActiveGateConfig?> {
        sharedGate?.let { return it }
        return synchronized(this) {
            sharedGate?.let { return@synchronized it }
            val appContext = context.applicationContext
            combine(
                PluginManager.pluginsFlow.map { plugins ->
                    plugins.any { it.plugin.id == BuiltinPluginIds.SPONSOR_BLOCK && it.enabled }
                }.distinctUntilChanged(),
                sponsorBlockFeedBadgeConfigFlow(appContext),
                LocalSponsorStore.revision,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            ) { pluginEnabled, config, revision ->
                if (!pluginEnabled || !config.enabled) null
                else ActiveGateConfig(
                    config = config,
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                SponsorBlockRepository.feedBadgeRevision,
            ) { pluginEnabled, config, revision, remoteRevision ->
                if (!pluginEnabled || !config.enabled) null
                else ActiveGateConfig(
                    config = config,
                    remoteRevision = remoteRevision.takeUnless {
                        config.dataSourceMode == SponsorBlockDataSourceMode.LOCAL_ONLY
                    },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    localRevision = revision.takeUnless {
                        config.dataSourceMode == SponsorBlockDataSourceMode.REMOTE_ONLY
                    },
                )
            }.distinctUntilChanged().stateIn(
                scope = AppScope.ioScope,
                started = SharingStarted.WhileSubscribed(5_000L),
                initialValue = null,
            ).also { sharedGate = it }
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    internal fun peekCachedRemoteBadge(bvid: String, config: SponsorBlockFeedBadgeConfig): CachedFeedBadge? {
        if (config.dataSourceMode != SponsorBlockDataSourceMode.REMOTE_ONLY) return null
        return cachedBadge(RemoteBadgeKey(bvid, config.serverBaseUrl))
    }

    private fun cachedBadge(key: RemoteBadgeKey): CachedFeedBadge? = synchronized(cache) {
        cache[key]?.takeIf { it.expiresAtMs > android.os.SystemClock.elapsedRealtime() }?.also {
            cache.remove(key)
            cache[key] = it
        }
    }

    suspend fun badgeLabel(context: Context, bvid: String, config: SponsorBlockFeedBadgeConfig): String? {
        if (config.dataSourceMode != SponsorBlockDataSourceMode.LOCAL_ONLY) {
            val key = RemoteBadgeKey(bvid, config.serverBaseUrl)
            val remote = try {
                val cached = cachedBadge(key)
                if (cached != null) cached.label else requests.withLock {
                    val latest = cachedBadge(key)
                    if (latest != null) latest.label else queryRemoteBadgeLabel(key)
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun peekRemote(bvid: String, config: SponsorBlockFeedBadgeConfig): Boolean? =
        if (config.dataSourceMode == SponsorBlockDataSourceMode.LOCAL_ONLY) null
        else SponsorBlockRepository.peekFeedBadge(bvid, config.serverBaseUrl)

    suspend fun badgeLabel(context: Context, bvid: String, config: SponsorBlockFeedBadgeConfig): String? =
        loadBadge(context, bvid, config).label

    suspend fun loadBadge(
        context: Context,
        bvid: String,
        config: SponsorBlockFeedBadgeConfig,
    ): SponsorFeedBadgeDisplay {
        var retryableFailure = false
        if (config.dataSourceMode != SponsorBlockDataSourceMode.LOCAL_ONLY) {
            try {
                if (SponsorBlockRepository.hasFeedBadge(bvid, config.serverBaseUrl)) {
                    return SponsorFeedBadgeDisplay(
                        label = SPONSOR_FEED_BADGE_LABEL,
                        applyLabel = true,
                        refreshAfterMs = SponsorBlockRepository.feedBadgeRefreshDelayMs(bvid, config.serverBaseUrl),
                    )
                }
                if (config.dataSourceMode == SponsorBlockDataSourceMode.REMOTE_ONLY) {
                    return SponsorFeedBadgeDisplay(
                        label = null,
                        applyLabel = true,
                        refreshAfterMs = SponsorBlockRepository.feedBadgeRefreshDelayMs(bvid, config.serverBaseUrl),
                    )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                Logger.w("SponsorFeedBadge", "查询社区恰饭角标失败: ${error.message}")
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                null
            }
            if (remote != null || config.dataSourceMode == SponsorBlockDataSourceMode.REMOTE_ONLY) return remote
        }
        return SPONSOR_FEED_BADGE_LABEL.takeIf { LocalSponsorStore.hasLocalSponsorBadge(context, bvid) }
    }

    private suspend fun queryRemoteBadgeLabel(key: RemoteBadgeKey): String? {
        val label = resolveSponsorFeedBadgeLabel(
            SponsorBlockRepository.loadSegments(
                bvid = key.bvid,
                categories = listOf(SponsorCategory.SPONSOR),
                baseUrl = key.serverBaseUrl,
            )
        )
        currentCoroutineContext().ensureActive()
        synchronized(cache) {
            cache[key] = CachedFeedBadge(label, android.os.SystemClock.elapsedRealtime() + CACHE_TTL_MS)
            while (cache.size > CACHE_LIMIT) {
                cache.remove(cache.keys.first())
            }
        }
        return label
    }

    fun clearCache() {
        synchronized(cache) {
            cache.clear()
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                retryableFailure = true
                if (config.dataSourceMode == SponsorBlockDataSourceMode.REMOTE_ONLY) {
                    return SponsorFeedBadgeDisplay(
                        label = null,
                        applyLabel = false,
                        refreshAfterMs = FEED_BADGE_RETRY_BASE_MS,
                        retryableFailure = true,
                    )
                }
            }
        }
        return try {
            val localLabel = withContext(Dispatchers.IO) {
                SPONSOR_FEED_BADGE_LABEL.takeIf { LocalSponsorStore.hasLocalSponsorBadge(context, bvid) }
            }
            SponsorFeedBadgeDisplay(
                label = localLabel,
                applyLabel = true,
                refreshAfterMs = if (retryableFailure) {
                    FEED_BADGE_RETRY_BASE_MS
                } else {
                    SponsorBlockRepository.feedBadgeRefreshDelayMs(bvid, config.serverBaseUrl)
                        .takeIf { config.dataSourceMode != SponsorBlockDataSourceMode.LOCAL_ONLY }
                },
                retryableFailure = retryableFailure,
            )
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (error: Exception) {
            Logger.w("SponsorFeedBadge", "查询本地恰饭角标失败: ${error.message}")
            SponsorFeedBadgeDisplay(
                label = null,
                applyLabel = false,
                refreshAfterMs = FEED_BADGE_RETRY_BASE_MS,
                retryableFailure = true,
            )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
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
/**
 * 动态与 UP 主页列表卡的恰饭角标状态：未知与真实非恰饭都返回 null（不显示），
 * 状态随 bvid 重置；空降助手禁用或列表标记开关关闭时立即清空且零协程开销。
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
// 宿主只传递 State，开关变动仅通知读取它的卡片。
internal val LocalSponsorFeedBadgeGate =
    compositionLocalOf<State<SponsorFeedBadgeStore.ActiveGateConfig?>?> { null }

@Composable
internal fun rememberSponsorFeedBadgeGate(): State<SponsorFeedBadgeStore.ActiveGateConfig?> {
    val context = LocalContext.current
    return remember(context) { SponsorFeedBadgeStore.observeActiveGate(context) }
        .collectAsStateWithLifecycle()
}

/**
 * 视频卡片按 bvid 获取角标。关闭空降助手或列表标记时，不启动卡片级查询。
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
 */
@Composable
internal fun rememberSponsorFeedBadgeLabel(bvid: String): String? {
    if (!bvid.startsWith("BV")) return null
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val context = LocalContext.current
    val activeGate by remember(context) { SponsorFeedBadgeStore.observeActiveGate(context) }
        .collectAsStateWithLifecycle()
    val gate = activeGate ?: return null
=======
    val gateState = LocalSponsorFeedBadgeGate.current ?: rememberSponsorFeedBadgeGate()
    val gate = gateState.value ?: return null
    val context = LocalContext.current
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val gateState = LocalSponsorFeedBadgeGate.current ?: rememberSponsorFeedBadgeGate()
    val gate = gateState.value ?: return null
    val context = LocalContext.current
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
    val cachedRemote = remember(bvid, gate) {
        SponsorFeedBadgeStore.peekCachedRemoteBadge(bvid, gate.config)
    }
    if (cachedRemote != null) return cachedRemote.label
=======
    val gateState = LocalSponsorFeedBadgeGate.current ?: rememberSponsorFeedBadgeGate()
    val gate = gateState.value ?: return null
    val context = LocalContext.current
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val gateState = LocalSponsorFeedBadgeGate.current ?: rememberSponsorFeedBadgeGate()
    val gate = gateState.value ?: return null
    val context = LocalContext.current
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 */
@Composable
internal fun rememberSponsorFeedBadgeLabel(bvid: String): String? {
    val resolvedBvid = resolveSponsorFeedBadgeBvid(bvid) ?: return null
    val gateState = LocalSponsorFeedBadgeGate.current ?: rememberSponsorFeedBadgeGate()
    val gate = gateState.value ?: return null
    val context = LocalContext.current
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val visualWorkActive = rememberVisualWorkActive()
    val pageImageLoadingAllowed = LocalPageImageLoadingAllowed.current
    val listAuxiliaryWorkAllowed = LocalListAuxiliaryWorkAllowed.current
    val homeCardAuxiliaryWorkAllowed = LocalHomeCardAuxiliaryWorkAllowed.current
    val latestBaseAllowed = rememberUpdatedState(visualWorkActive && pageImageLoadingAllowed)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    return key(bvid) {
        produceState<String?>(
            initialValue = null,
            bvid,
            gate,
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
    val homeVisibility = com.android.purebilibili.feature.home.components.cards.LocalHomeCardVisibility.current
    return key(bvid, gate) {
        val initial = remember {
            SPONSOR_FEED_BADGE_LABEL.takeIf { SponsorFeedBadgeStore.peekRemote(bvid, gate.config) == true }
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val homeVisibility = com.android.purebilibili.feature.home.components.cards.LocalHomeCardVisibility.current
    return key(resolvedBvid, gate) {
        val initial = remember {
            SPONSOR_FEED_BADGE_LABEL.takeIf { SponsorFeedBadgeStore.peekRemote(resolvedBvid, gate.config) == true }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
        produceState<String?>(
            initialValue = initial,
            homeVisibility,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            listAuxiliaryWorkAllowed,
            homeCardAuxiliaryWorkAllowed,
        ) {
            snapshotFlow {
                latestBaseAllowed.value &&
                    listAuxiliaryWorkAllowed.value &&
                    homeCardAuxiliaryWorkAllowed.value
            }
                .distinctUntilChanged()
                .collectLatest { allowed ->
                    if (!allowed) return@collectLatest
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    delay(180L)
                    value = SponsorFeedBadgeStore.badgeLabel(context, bvid, gate.config)
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
                    var failureAttempt = 0
                    var firstLookup = true
                    while (true) {
                        val cached = SponsorFeedBadgeStore.peekRemote(bvid, gate.config)
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    var failureAttempt = 0
                    var firstLookup = true
                    while (true) {
                        val cached = SponsorFeedBadgeStore.peekRemote(resolvedBvid, gate.config)
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        // 首页卡片已有滚动停止等待，其他列表仍过滤快速滑过的卡片。
                        if (firstLookup && homeVisibility == null && cached == null) delay(180L)
                        firstLookup = false
                        val display = SponsorFeedBadgeStore.loadBadge(
                            context.applicationContext,
<<<<<<< HEAD
<<<<<<< HEAD
                            bvid,
=======
                            resolvedBvid,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            resolvedBvid,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            gate.config,
                        )
                        currentCoroutineContext().ensureActive()
                        if (gate.remoteRevision != null &&
                            gate.remoteRevision != SponsorBlockRepository.feedBadgeRevision.value
                        ) {
                            break
                        }
                        if (display.applyLabel) value = display.label
                        val waitMs = display.refreshAfterMs ?: break
                        if (display.retryableFailure) failureAttempt++
                        else failureAttempt = 0
                        delay(
                            if (display.retryableFailure) {
                                sponsorFeedBadgeRetryDelayMs(failureAttempt)
                            } else {
                                waitMs
                            }
                        )
                    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                }
        }.value
    }
}
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

internal fun mergeFeedStatusLabels(labels: List<String>, sponsor: String?): List<String> =
    if (sponsor == null || sponsor in labels) labels else labels + sponsor

@Composable
internal fun FeedVideoStatusBadges(
    bvid: String,
    labels: List<String>,
    modifier: Modifier,
) {
    val sponsor = rememberSponsorFeedBadgeLabel(bvid)
    VideoStatusBadges(
        labels = remember(labels, sponsor) { mergeFeedStatusLabels(labels, sponsor) },
        modifier = modifier,
    )
}
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
