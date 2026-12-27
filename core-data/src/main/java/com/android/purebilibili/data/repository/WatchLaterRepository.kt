package com.android.purebilibili.data.repository

import com.android.purebilibili.core.network.NetworkModule
import com.android.purebilibili.core.network.WbiKeyManager
import com.android.purebilibili.core.network.WbiUtils
import com.android.purebilibili.core.store.TokenManager
import com.android.purebilibili.data.model.response.VideoItem
import com.android.purebilibili.data.model.response.WatchLaterItem
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.android.purebilibili.data.core.R
import com.android.purebilibili.core.util.coreDataLocalizedString

data class WatchLaterPage(
    val items: List<VideoItem>,
    val totalCount: Int,
    val hasMore: Boolean,
)

fun buildWatchLaterPageParams(
    page: Int,
    viewed: Int,
    keyword: String,
    ascending: Boolean,
): Map<String, String> = mapOf(
    "pn" to page.coerceAtLeast(1).toString(),
    "ps" to "30",
    "viewed" to viewed.toString(),
    "key" to keyword.trim(),
    "asc" to ascending.toString(),
    "need_split" to "true",
    "web_location" to "333.881",
)

object WatchLaterRepository {
    private val watchLaterListCache = OnDemandRequestCache<Any, Result<List<WatchLaterItem>>>(
        maxEntries = 2,
        maxAgeMs = 15_000L,
        canCache = { it.isSuccess },
    )

    private fun currentWatchLaterSession(): Any =
        TokenManager.accountIdentity.value to TokenManager.sessDataCache

    fun invalidateWatchLaterListCache() {
        watchLaterListCache.invalidateWhere { true }
    }

    suspend fun getWatchLaterItems(session: Any = currentWatchLaterSession()): Result<List<WatchLaterItem>> =
        withContext(Dispatchers.IO) {
            try {
                TokenManager.awaitRestore()
                val effectiveSession = if (session == currentWatchLaterSession()) session else currentWatchLaterSession()
                if (TokenManager.sessDataCache.isNullOrEmpty()) {
                    return@withContext Result.success(emptyList())
                }
                val result = watchLaterListCache.getOrLoad(effectiveSession) {
                    dataRequest {
                        val response = api.getWatchLaterList()
                        if (response.code != 0) throw ContentRequestException(response.code, response.message)
                        check(effectiveSession == currentWatchLaterSession()) { "Account changed" }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        response.data?.list.orEmpty()
=======
                        val data = response.data
                        check(data != null && (data.list != null || data.count == 0)) { "无法读取稍后再看列表" }
                        data.list.orEmpty()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        val data = response.data
                        check(data != null && (data.list != null || data.count == 0)) { "无法读取稍后再看列表" }
                        data.list.orEmpty()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        val data = response.data
                        check(data != null && (data.list != null || data.count == 0)) { "无法读取稍后再看列表" }
                        data.list.orEmpty()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        val data = response.data
                        check(data != null && (data.list != null || data.count == 0)) { "无法读取稍后再看列表" }
                        data.list.orEmpty()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        val data = response.data
                        check(data != null && (data.list != null || data.count == 0)) { "无法读取稍后再看列表" }
                        data.list.orEmpty()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        val data = response.data
                        check(data != null && (data.list != null || data.count == 0)) { "无法读取稍后再看列表" }
                        data.list.orEmpty()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    }
                }
                if (effectiveSession == currentWatchLaterSession()) result
                else Result.failure(IllegalStateException("Account changed"))
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                Result.failure(error)
            }
        }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    suspend fun add(aid: Long): Result<Boolean> = dataRequest {
=======
    suspend fun add(aid: Long, session: Any = currentWatchLaterSession()): Result<Boolean> = dataRequest {
        check(session == currentWatchLaterSession()) { "账号已切换，请重试" }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    suspend fun add(aid: Long, session: Any = currentWatchLaterSession()): Result<Boolean> = dataRequest {
        check(session == currentWatchLaterSession()) { "账号已切换，请重试" }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    suspend fun add(aid: Long, session: Any = currentWatchLaterSession()): Result<Boolean> = dataRequest {
        check(session == currentWatchLaterSession()) { "账号已切换，请重试" }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    suspend fun add(aid: Long, session: Any = currentWatchLaterSession()): Result<Boolean> = dataRequest {
        check(session == currentWatchLaterSession()) { "账号已切换，请重试" }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    suspend fun add(aid: Long, session: Any = currentWatchLaterSession()): Result<Boolean> = dataRequest {
        check(session == currentWatchLaterSession()) { "账号已切换，请重试" }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    suspend fun add(aid: Long, session: Any = currentWatchLaterSession()): Result<Boolean> = dataRequest {
        check(session == currentWatchLaterSession()) { "账号已切换，请重试" }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val response = api.addToWatchLater(aid, requireCsrf())
        if (response.code != 0) throw ContentRequestException(response.code, when (response.code) {
            90001 -> coreDataLocalizedString(R.string.cd_wl_full, "稍后再看列表已满"); 90003 -> coreDataLocalizedString(R.string.cd_video_deleted, "视频已被删除"); else -> response.message
        })
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        invalidateWatchLaterListCache()
        true
    }
    suspend fun remove(aid: Long): Result<Boolean> = dataRequest {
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
        check(session == currentWatchLaterSession()) { "账号已切换，请重试" }
        invalidateWatchLaterListCache()
        true
    }
    suspend fun remove(aid: Long, session: Any = currentWatchLaterSession()): Result<Boolean> = dataRequest {
        check(session == currentWatchLaterSession()) { "账号已切换，请重试" }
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
        val response = api.deleteFromWatchLater(aid = aid, csrf = requireCsrf())
        if (response.code != 0) throw ContentRequestException(response.code, when (response.code) {
            90001 -> coreDataLocalizedString(R.string.cd_wl_full, "稍后再看列表已满"); 90003 -> coreDataLocalizedString(R.string.cd_video_deleted, "视频已被删除"); else -> response.message
        })
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        check(session == currentWatchLaterSession()) { "账号已切换，请重试" }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        check(session == currentWatchLaterSession()) { "账号已切换，请重试" }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        check(session == currentWatchLaterSession()) { "账号已切换，请重试" }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        check(session == currentWatchLaterSession()) { "账号已切换，请重试" }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        check(session == currentWatchLaterSession()) { "账号已切换，请重试" }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        check(session == currentWatchLaterSession()) { "账号已切换，请重试" }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        invalidateWatchLaterListCache()
        true
    }
    private const val PAGE_SIZE = 30
    private val api = NetworkModule.api

    suspend fun getPage(
        page: Int,
        viewed: Int,
        keyword: String,
        ascending: Boolean,
    ): Result<WatchLaterPage> = withContext(Dispatchers.IO) {
        apiCall {
            val params = buildWatchLaterPageParams(page, viewed, keyword, ascending)
            val keys = WbiKeyManager.getWbiKeys().getOrNull()
                ?: WbiKeyManager.refreshKeys().getOrThrow()
            val response = api.getWatchLaterPage(WbiUtils.sign(params, keys.first, keys.second))
            if (response.code != 0) throw ContentRequestException(response.code, response.message)
            val data = response.data
            val items = data?.list.orEmpty().map(WatchLaterItem::toVideoItem)
            val total = data?.count?.coerceAtLeast(items.size) ?: items.size
            WatchLaterPage(
                items = items,
                totalCount = total,
                hasMore = items.isNotEmpty() && page.toLong() *
                    (data?.ps?.takeIf { it > 0 } ?: minOf(PAGE_SIZE, items.size).coerceAtLeast(1)) < total,
            )
        }
    }

    suspend fun clear(cleanType: Int?): Result<Unit> = withContext(Dispatchers.IO) {
        apiCall {
            val response = api.clearWatchLater(cleanType = cleanType, csrf = requireCsrf())
            check(response.code == 0) { response.message.ifBlank { coreDataLocalizedString(R.string.cd_wl_clear_fail, "清理稍后再看失败") } }
            invalidateWatchLaterListCache()
        }
    }

    suspend fun copyOrMoveToFavorite(
        targetMediaId: Long,
        aids: Set<Long>,
        copy: Boolean,
    ): Result<Unit> = withContext(Dispatchers.IO) {
        apiCall {
            check(aids.isNotEmpty()) { coreDataLocalizedString(R.string.cd_select_video, "请选择视频") }
            val csrf = requireCsrf()
            val resources = aids.joinToString(",")
            val response = if (copy) {
                api.copyWatchLaterToFavorite(
                    targetMediaId = targetMediaId,
                    mid = TokenManager.midCache ?: error(coreDataLocalizedString(R.string.cd_login_req, "请先登录")),
                    resources = resources,
                    csrf = csrf,
                )
            } else {
                api.moveWatchLaterToFavorite(
                    targetMediaId = targetMediaId,
                    resources = resources,
                    csrf = csrf,
                )
            }
            check(response.code == 0) {
                response.message.ifBlank { if (copy) coreDataLocalizedString(R.string.cd_copy_fail, "复制失败") else coreDataLocalizedString(R.string.cd_move_fail, "移动失败") }
            }
            if (!copy) invalidateWatchLaterListCache()
        }
    }

    private fun requireCsrf(): String = TokenManager.csrfCache.orEmpty().ifBlank { throw ContentRequestException(-101, "") }

    private suspend inline fun <T> apiCall(crossinline block: suspend () -> T): Result<T> = try {
        Result.success(block())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
                if (e is kotlinx.coroutines.CancellationException) throw e
        Result.failure(e)
    }
}
