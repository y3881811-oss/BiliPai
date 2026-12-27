<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
// File: feature/video/controller/PlaybackProgressManager.kt
=======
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
package com.android.purebilibili.core.player

import android.content.Context
import android.content.SharedPreferences
import com.android.purebilibili.core.network.CoreDataLog as Logger
import com.android.purebilibili.core.store.AccountPurpose
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.store.AccountSessionStore
import com.android.purebilibili.core.store.TokenManager

/**
 * Playback Progress Manager
 * 
 * Handles playback progress save/restore with persistent storage:
 * - Cache playback position for each video
 * - Save current position when switching videos
 * - Restore position when returning to a video
 * - Persist progress to SharedPreferences
 * 
 * Requirement Reference: AC1.4 - Progress managed by PlaybackProgressManager
 */
class PlaybackProgressManager internal constructor(
    private val accountMidProvider: (() -> Long)? = null,
) {
    constructor() : this(accountMidProvider = null)
    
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
import com.android.purebilibili.core.store.AccountSessionIdentity
import com.android.purebilibili.core.store.AccountSessionStore
import com.android.purebilibili.core.store.TokenManager
import java.util.concurrent.ConcurrentHashMap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** 本地续播按观看历史账号保存。播放器按分 P 读取，缺少 cid 的列表读取稿件进度。 */
class PlaybackProgressManager internal constructor(
    private val accountMidProvider: (() -> Long)? = null,
    private val sessionProvider: () -> AccountSessionIdentity = { TokenManager.accountIdentity.value },
) {
    constructor() : this(accountMidProvider = null)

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
    companion object {
        private const val TAG = "PlaybackProgressManager"
        private const val PREFS_NAME = "video_progress"
        private const val GUEST_SCOPE_PREFIX = "guest:"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        private const val MIN_PROGRESS_TO_SAVE = 5000L // 5秒以上才保存
        // 有界化上限：每看一个视频最多写 2 个 key（cid 级 + bvid 级），4096 条覆盖极长的
        // 观看历史；超过后按最旧淘汰，内存与磁盘 XML 都保持有界。
=======
        private const val MIN_PROGRESS_TO_SAVE = 5_000L
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        private const val MIN_PROGRESS_TO_SAVE = 5_000L
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        private const val MIN_PROGRESS_TO_SAVE = 5_000L
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        private const val MIN_PROGRESS_TO_SAVE = 5_000L
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        private const val MIN_PROGRESS_TO_SAVE = 5_000L
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        private const val MIN_PROGRESS_TO_SAVE = 5_000L
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        private const val MAX_CACHED_PROGRESS_ENTRIES = 4096

        @Volatile
        private var instance: PlaybackProgressManager? = null

        fun getInstance(context: Context): PlaybackProgressManager {
            return instance ?: synchronized(this) {
                instance ?: PlaybackProgressManager().also {
                    it.init(context)
                    instance = it
                }
            }
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    }

    // savedAtMs 仅用于内存淘汰排序，不落盘；loadFromPrefs 里按加载顺序编号。
    private data class ProgressEntry(val positionMs: Long, val savedAtMs: Long)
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

        suspend fun awaitInstance(context: Context): PlaybackProgressManager =
            instance ?: withContext(Dispatchers.IO) { getInstance(context) }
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

    private var appContext: Context? = null
    private var prefs: SharedPreferences? = null

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // [性能优化] 使用 ConcurrentHashMap 保障主线程在滑动渲染热路径上的无锁极速读取（O(1) Lock-free）
    private val memoryCache = java.util.concurrent.ConcurrentHashMap<String, ProgressEntry>()

    private fun effectiveAccountMid(): Long {
        accountMidProvider?.let { return it().coerceAtLeast(0L) }
        val context = appContext
        val purposeMid = if (context != null) {
            AccountSessionStore.getPurposeAccountMid(context, AccountPurpose.WATCH_HISTORY)
        } else {
            null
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
    // 列表无锁读取，读取不改变淘汰顺序。写方法串行维护索引并一次提交偏好变更。
    private val memoryCache = ConcurrentHashMap<String, Long>()
    private val writeOrder = LinkedHashSet<String>()

    private fun effectiveAccountMid(): Long {
        accountMidProvider?.let { return it().coerceAtLeast(0L) }
        val purposeMid = appContext?.let {
            AccountSessionStore.getPurposeAccountMid(it, AccountPurpose.WATCH_HISTORY)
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
        return (purposeMid ?: TokenManager.accountIdentity.value.mid ?: TokenManager.midCache ?: 0L)
            .coerceAtLeast(0L)
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    private fun buildLegacyProgressKey(bvid: String, cid: Long): String {
        return if (cid > 0L) "$bvid#$cid" else bvid
    }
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
    /** 跨后台交接或延迟回收时同时校验主会话和观看历史用途账号。 */
    class WriteScope internal constructor(
        val session: AccountSessionIdentity,
        internal val historyMid: Long,
    )

    fun captureWriteScope(session: AccountSessionIdentity = sessionProvider()): WriteScope =
        WriteScope(session, effectiveAccountMid())

    private fun buildLegacyProgressKey(bvid: String, cid: Long): String =
        if (cid > 0L) "$bvid#$cid" else bvid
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

    private fun buildScopedProgressKey(accountMid: Long, bvid: String, cid: Long): String {
        val prefix = if (accountMid > 0L) "$accountMid:" else GUEST_SCOPE_PREFIX
        return "$prefix${buildLegacyProgressKey(bvid, cid)}"
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    
    /**
     * Initialize with context (for SharedPreferences)
     */
    fun init(context: Context) {
        val application = context.applicationContext
        appContext = application
        if (prefs == null) {
            prefs = application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            AccountSessionStore.getPurposeAccountMid(application, AccountPurpose.WATCH_HISTORY)
            loadFromPrefs()
            Logger.d(TAG, "Initialized with ${memoryCache.size} cached positions")
        }
    }
    
    /**
     * Save playback position
     */
    fun savePosition(bvid: String, cid: Long, positionMs: Long, durationMs: Long = 0L) {
        if (bvid.isEmpty() || positionMs < MIN_PROGRESS_TO_SAVE) return
        val accountMid = effectiveAccountMid()
        val key = buildScopedProgressKey(accountMid, bvid, cid)
        
        // 至少 95% 且距片尾不超过 60 秒，才视为已看完并清除记录
        val completionPositionMs = resolvePlaybackCompletionPositionMs(durationMs)
        if (durationMs > 0 && positionMs >= completionPositionMs) {
            clearPosition(bvid, cid)
            Logger.d(TAG, "Video $key completed (${positionMs}ms / ${durationMs}ms), cleared progress")
            return
        }

        val savedAtMs = System.currentTimeMillis()
        memoryCache[key] = ProgressEntry(positionMs, savedAtMs)
        val bvidFallbackKey = if (cid > 0L) buildScopedProgressKey(accountMid, bvid, cid = 0L) else null
        if (bvidFallbackKey != null) {
            memoryCache[bvidFallbackKey] = ProgressEntry(positionMs, savedAtMs)
        }
        evictOldestIfNeeded()

        prefs?.edit()?.apply {
            putLong(key, positionMs)
            if (bvidFallbackKey != null) {
                // 空间页等入口拿不到 cid 时，用 bvid 级进度兜底；播放器加载后仍优先 cid 精确进度。
                putLong(bvidFallbackKey, positionMs)
            }
        }?.apply()
        Logger.d(TAG, "Saved position for $key: ${positionMs}ms")
    }

    fun savePosition(bvid: String, positionMs: Long, durationMs: Long = 0L) {
        savePosition(bvid, cid = 0L, positionMs = positionMs, durationMs = durationMs)
    }
    
    /**
     * Save position (without duration check)
     */
    fun savePosition(bvid: String, positionMs: Long) {
        savePosition(bvid, cid = 0L, positionMs = positionMs, durationMs = 0L)
    }
    
    /**
     * Get cached playback position
     * [性能关键路径] 滑动列表热路径，严禁加锁、严禁同步读磁盘 SharedPreferences、严禁高频输出日志。
     */
    fun getCachedPosition(bvid: String, cid: Long): Long {
        if (bvid.isEmpty()) return 0L
        val accountMid = effectiveAccountMid()
        val key = buildScopedProgressKey(accountMid, bvid, cid)
        memoryCache[key]?.positionMs?.takeIf { it > 0L }?.let { return it }
        if (accountMid == 0L) {
            val legacyKey = buildLegacyProgressKey(bvid, cid)
            return memoryCache[legacyKey]?.positionMs?.takeIf { it > 0L } ?: 0L
        }
        return 0L
    }

    fun getCachedPosition(bvid: String): Long {
        return getCachedPosition(bvid, cid = 0L)
    }
    
    /**
     * Clear position cache for a specific video
     */
    fun clearPosition(bvid: String, cid: Long) {
        val accountMid = effectiveAccountMid()
        val key = buildScopedProgressKey(accountMid, bvid, cid)
        val bvidKey = if (cid > 0L) buildScopedProgressKey(accountMid, bvid, cid = 0L) else null
        val legacyKey = if (accountMid == 0L) buildLegacyProgressKey(bvid, cid) else null
        val legacyBvidKey = if (accountMid == 0L && cid > 0L) buildLegacyProgressKey(bvid, cid = 0L) else null
        memoryCache.remove(key)
        bvidKey?.let(memoryCache::remove)
        legacyKey?.let(memoryCache::remove)
        legacyBvidKey?.let(memoryCache::remove)
        prefs?.edit()?.apply {
            remove(key)
            bvidKey?.let(::remove)
            legacyKey?.let(::remove)
            legacyBvidKey?.let(::remove)
        }?.apply()
        Logger.d(TAG, "Cleared position for $key")
    }

    fun clearPosition(bvid: String) {
        clearPosition(bvid, cid = 0L)
    }
    
    /**
     * Clear all position caches
     */
    fun clearAll() {
        memoryCache.clear()
        prefs?.edit()?.clear()?.apply()
        Logger.d(TAG, "Cleared all positions")
    }
    
    /**
     * Check if there is cached position for a video
     */
    fun hasPosition(bvid: String, cid: Long): Boolean {
        return getCachedPosition(bvid, cid) > 0
    }

    fun hasPosition(bvid: String): Boolean {
        return hasPosition(bvid, cid = 0L)
    }
    
    /**
     * Get the number of cached positions
     */
    fun getCacheSize(): Int {
        return memoryCache.size
    }
    
    /**
     * Load positions from SharedPreferences to memory cache
     */
    private fun loadFromPrefs() {
        // savedAtMs 仅用于内存淘汰排序；磁盘条目无时间信息，按加载顺序编号即可。
        var loadOrder = 0L
        prefs?.all?.forEach { (key, value) ->
            if (value is Long && value > 0) {
                memoryCache[key] = ProgressEntry(value, loadOrder++)
            }
        }
    }

    internal fun seedLegacyEntryForTest(rawKey: String, positionMs: Long) {
        if (positionMs > 0L) {
            memoryCache[rawKey] = ProgressEntry(positionMs, 0L)
        }
    }

    /** 超过 [MAX_CACHED_PROGRESS_ENTRIES] 时按最旧淘汰，内存与磁盘同步删除保持有界。 */
    private fun evictOldestIfNeeded() {
        val overflow = memoryCache.size - MAX_CACHED_PROGRESS_ENTRIES
        if (overflow <= 0) return
        val evicted = memoryCache.entries.asSequence()
            .sortedBy { it.value.savedAtMs }
            .take(overflow)
            .map { it.key }
            .toList()
        val editor = prefs?.edit()
        evicted.forEach { key ->
            memoryCache.remove(key)
            editor?.remove(key)
        }
        editor?.apply()
        Logger.d(TAG, "Evicted ${evicted.size} oldest progress entries")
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

    @Synchronized
    fun init(context: Context) {
        if (prefs != null) return
        val application = context.applicationContext
        appContext = application
        AccountSessionStore.getPurposeAccountMid(application, AccountPurpose.WATCH_HISTORY)
        val storage = application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs = storage
        // 旧格式没有时间戳，重启后沿用加载顺序。
        storage.all.forEach { (key, value) ->
            if (value is Long && value > 0L) rememberPosition(key, value)
        }
        if (writeOrder.size > MAX_CACHED_PROGRESS_ENTRIES) {
            val editor = storage.edit()
            evictOldestIfNeeded(editor)
            editor.apply()
        }
        Logger.d(TAG, "Initialized with ${memoryCache.size} cached positions")
    }

    @Synchronized
    fun savePosition(
        bvid: String,
        cid: Long = 0L,
        positionMs: Long,
        durationMs: Long = 0L,
        expectedScope: WriteScope? = null,
        clearIfNearStart: Boolean = false,
    ) {
        if (bvid.isEmpty() || positionMs < 0L) return
        val nearStart = positionMs < MIN_PROGRESS_TO_SAVE
        if (nearStart && !clearIfNearStart) return
        val accountMid = effectiveAccountMid()
        if (expectedScope != null &&
            (expectedScope.historyMid != accountMid || expectedScope.session != sessionProvider())
        ) return

        if (nearStart || (durationMs > 0L && positionMs >= resolvePlaybackCompletionPositionMs(durationMs))) {
            clearPosition(accountMid, bvid, cid)
            return
        }

        val editor = prefs?.edit()
        saveEntry(accountMid, bvid, cid, positionMs, editor)
        if (cid > 0L) saveEntry(accountMid, bvid, 0L, positionMs, editor)
        evictOldestIfNeeded(editor)
        editor?.apply()
    }

    fun savePosition(bvid: String, positionMs: Long) {
        savePosition(bvid, cid = 0L, positionMs = positionMs)
    }

    fun getCachedPosition(bvid: String, cid: Long): Long {
        if (bvid.isEmpty()) return 0L
        val accountMid = effectiveAccountMid()
        memoryCache[buildScopedProgressKey(accountMid, bvid, cid)]?.let { return it }
        return if (accountMid == 0L) memoryCache[buildLegacyProgressKey(bvid, cid)] ?: 0L else 0L
    }

    fun getCachedPosition(bvid: String): Long = getCachedPosition(bvid, cid = 0L)

    @Synchronized
    fun clearPosition(bvid: String, cid: Long) {
        clearPosition(effectiveAccountMid(), bvid, cid)
    }

    private fun clearPosition(accountMid: Long, bvid: String, cid: Long) {
        val editor = prefs?.edit()
        removePosition(buildScopedProgressKey(accountMid, bvid, cid), editor)
        if (cid > 0L) removePosition(buildScopedProgressKey(accountMid, bvid, 0L), editor)
        if (accountMid == 0L) {
            removePosition(buildLegacyProgressKey(bvid, cid), editor)
            if (cid > 0L) removePosition(bvid, editor)
        }
        editor?.apply()
    }

    fun clearPosition(bvid: String) = clearPosition(bvid, cid = 0L)

    @Synchronized
    fun clearAll() {
        memoryCache.clear()
        writeOrder.clear()
        prefs?.edit()?.clear()?.apply()
    }

    fun hasPosition(bvid: String, cid: Long): Boolean = getCachedPosition(bvid, cid) > 0L

    fun hasPosition(bvid: String): Boolean = hasPosition(bvid, cid = 0L)

    fun getCacheSize(): Int = memoryCache.size

    @Synchronized
    internal fun seedLegacyEntryForTest(rawKey: String, positionMs: Long) {
        if (positionMs > 0L) rememberPosition(rawKey, positionMs)
    }

    private fun saveEntry(
        accountMid: Long,
        bvid: String,
        cid: Long,
        positionMs: Long,
        editor: SharedPreferences.Editor?,
    ) {
        if (accountMid == 0L) {
            // 游客写入带前缀的新记录后，淘汰它也不能让旧进度重新出现。
            val legacyKey = buildLegacyProgressKey(bvid, cid)
            if (memoryCache.containsKey(legacyKey)) removePosition(legacyKey, editor)
        }
        val key = buildScopedProgressKey(accountMid, bvid, cid)
        rememberPosition(key, positionMs)
        editor?.putLong(key, positionMs)
    }

    private fun rememberPosition(key: String, positionMs: Long) {
        if (memoryCache.put(key, positionMs) != null) writeOrder.remove(key)
        writeOrder.add(key)
    }

    private fun removePosition(key: String, editor: SharedPreferences.Editor?) {
        memoryCache.remove(key)
        writeOrder.remove(key)
        editor?.remove(key)
    }

    private fun evictOldestIfNeeded(editor: SharedPreferences.Editor?) {
        while (writeOrder.size > MAX_CACHED_PROGRESS_ENTRIES) {
            removePosition(writeOrder.first(), editor)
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
    }
}
