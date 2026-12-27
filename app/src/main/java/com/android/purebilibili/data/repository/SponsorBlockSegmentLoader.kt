package com.android.purebilibili.data.repository

import com.android.purebilibili.data.model.response.SponsorCategory
import com.android.purebilibili.data.model.response.SponsorSegment
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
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
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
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
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.longOrNull
import okhttp3.CacheControl
import okhttp3.Request
import okhttp3.Response
import okio.ByteString.Companion.encodeUtf8
import java.io.IOException

internal fun sponsorBlockVideoHashPrefix(bvid: String): String =
    bvid.encodeUtf8().sha256().hex().take(4)

internal data class SponsorBlockOtherPart(val cid: Long, val videoDuration: Float)

internal data class SponsorBlockPlaybackSegments(
    val current: List<SponsorSegment> = emptyList(),
    val otherParts: List<SponsorBlockOtherPart> = emptyList(),
)

internal class SponsorBlockSegmentLoader(
    private val primaryServer: String,
    private val backupServer: String,
    private val json: Json,
    private val nowMs: () -> Long,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    private val router: SponsorBlockServerRouter = SponsorBlockServerRouter(nowMs),
    private val fallbackServersProvider: () -> List<String> = { emptyList() },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    private val router: SponsorBlockServerRouter = SponsorBlockServerRouter(nowMs),
    private val fallbackServersProvider: () -> List<String> = { emptyList() },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    private val router: SponsorBlockServerRouter = SponsorBlockServerRouter(nowMs),
    private val fallbackServersProvider: () -> List<String> = { emptyList() },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    private val router: SponsorBlockServerRouter = SponsorBlockServerRouter(nowMs),
    private val fallbackServersProvider: () -> List<String> = { emptyList() },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    private val router: SponsorBlockServerRouter = SponsorBlockServerRouter(nowMs),
    private val fallbackServersProvider: () -> List<String> = { emptyList() },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    private val router: SponsorBlockServerRouter = SponsorBlockServerRouter(nowMs),
    private val fallbackServersProvider: () -> List<String> = { emptyList() },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private val execute: suspend (Request) -> Response,
) {
    private data class Query(val server: String, val url: String, val directVideoId: String? = null)

    @Serializable
    private data class SegmentGroup(val videoID: String, val segments: List<JsonObject>)

    private data class RemoteSegment(val cid: Long?, val segment: SponsorSegment)
    private data class Segments(
        val byVideo: Map<String, List<RemoteSegment>>,
        val expiresAtMs: Long,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        val etag: String? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val etag: String? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val etag: String? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val etag: String? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )

    private val cache = LinkedHashMap<Query, Segments>()
    private var cacheGeneration = 0L
    private val requests = OnDemandRequestCache<Pair<Query, Long>, Segments>(
        maxEntries = CACHE_LIMIT,
        maxAgeMs = 0L,
    )
    private val hashSupport = OnDemandRequestCache<String, Boolean>(
        maxEntries = CACHE_LIMIT,
        maxAgeMs = HASH_SUPPORT_TTL_MS,
        nowMs = nowMs,
    )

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
    private data class BadgeKey(val bvid: String, val server: String)
    private data class Badge(val present: Boolean, val expiresAtMs: Long)

    // Keep only the badge decision beyond the 64 full responses, never beyond their expiry.
    private val badges = LinkedHashMap<BadgeKey, Badge>(16, 0.75f, true)
    private val badgeRevision = MutableStateFlow(0L)
    val feedRevision = badgeRevision.asStateFlow()
    private val badgeRequests = OnDemandRequestCache<Pair<BadgeKey, Long>, Boolean>(
        maxEntries = BADGE_LIMIT,
        maxAgeMs = 0L,
    )
    private val badgePermits = Semaphore(3)

    fun peekFeedBadge(bvid: String, baseUrl: String): Boolean? = synchronized(cache) {
        badges[BadgeKey(bvid, baseUrl.trimEnd('/'))]?.takeIf { it.expiresAtMs > nowMs() }?.present
    }

    fun feedBadgeRefreshDelayMs(bvid: String, baseUrl: String): Long? = synchronized(cache) {
        val now = nowMs()
        val entry = badges[BadgeKey(bvid, baseUrl.trimEnd('/'))]
            ?.takeIf { it.expiresAtMs > now }
            ?: return@synchronized null
        (entry.expiresAtMs - now).coerceAtLeast(1L)
    }

    suspend fun hasFeedBadge(bvid: String, baseUrl: String): Boolean {
        val key = BadgeKey(bvid, baseUrl.trimEnd('/'))
        val revision = badgeRevision.value
        peekFeedBadge(bvid, baseUrl)?.let { return it }
        return badgeRequests.getOrLoad(key to revision) {
            badgePermits.withPermit {
                peekFeedBadge(bvid, baseUrl) ?: load(
                    bvid, 0L, listOf(SponsorCategory.SPONSOR), key.server,
                ).any { it.category == SponsorCategory.SPONSOR }
            }
        }
    }

    private fun recordBadge(bvid: String, server: String, result: Segments, generation: Long) {
        val present = result.byVideo[bvid].orEmpty().any { it.segment.category == SponsorCategory.SPONSOR }
        synchronized(cache) {
            if (generation != cacheGeneration) return
            val key = BadgeKey(bvid, server)
            if (result.expiresAtMs <= nowMs()) {
                badges.remove(key)
                return
            }
            badges[key] = Badge(present, result.expiresAtMs)
            if (badges.size > BADGE_LIMIT) badges.remove(badges.keys.first())
        }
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
    fun clearCache() {
        synchronized(cache) {
            cacheGeneration++
            cache.clear()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            badges.clear()
            badgeRevision.update { it + 1 }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            badges.clear()
            badgeRevision.update { it + 1 }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            badges.clear()
            badgeRevision.update { it + 1 }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            badges.clear()
            badgeRevision.update { it + 1 }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
    }

    suspend fun load(bvid: String, cid: Long, categories: List<String>, baseUrl: String): List<SponsorSegment> =
        loadPlayback(bvid, cid, categories, baseUrl).current

    suspend fun loadPlayback(
        bvid: String,
        cid: Long,
        categories: List<String>,
        baseUrl: String,
        includeOtherParts: Boolean = false,
        refreshAfterMigration: Boolean = false,
    ): SponsorBlockPlaybackSegments {
        if (categories.isEmpty()) return SponsorBlockPlaybackSegments()
        val server = baseUrl.trimEnd('/')
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        val generation = synchronized(cache) { cacheGeneration }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val generation = synchronized(cache) { cacheGeneration }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val generation = synchronized(cache) { cacheGeneration }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val generation = synchronized(cache) { cacheGeneration }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        if (!refreshAfterMigration && !supportsHashQueries(server)) {
            val supportedCategories = (categories.toSet() - SponsorCategory.AIGC_CATEGORIES).sorted()
            if (supportedCategories.isEmpty()) return SponsorBlockPlaybackSegments()
            val query = Query(server, buildSponsorBlockSegmentsUrl(server, bvid, cid, supportedCategories), bvid)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            return SponsorBlockPlaybackSegments(loadQuery(query).byVideo[bvid].orEmpty().map { it.segment })
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            val result = loadQuery(query)
            // Direct queries can be limited to one part or category.
            if (cid <= 0L && SponsorCategory.SPONSOR in supportedCategories) {
                recordBadge(bvid, server, result, generation)
            }
            return SponsorBlockPlaybackSegments(result.byVideo[bvid].orEmpty().map { it.segment })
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

        // The hash response covers every matching video, part and category.
        val prefix = sponsorBlockVideoHashPrefix(bvid)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val query = Query(server, "$server/skipSegments/$prefix")
        val result = loadQuery(query, refresh = refreshAfterMigration) {
            try {
                fetch(query, revalidate = refreshAfterMigration)
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                if (refreshAfterMigration || server != primaryServer || !isRetryable(error)) throw error
                loadQuery(Query(backupServer, "$backupServer/skipSegments/$prefix"))
            }
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
        val result = if (refreshAfterMigration) {
            val query = Query(server, "$server/skipSegments/$prefix")
            loadQuery(query, refresh = true) { fetch(query, revalidate = true) }
=======
        val result = if (refreshAfterMigration) {
            val query = Query(server, "$server/skipSegments/$prefix")
            loadQuery(query, refreshBvid = bvid) { cached -> fetch(query, cached, revalidate = true) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val result = if (refreshAfterMigration) {
            val query = Query(server, "$server/skipSegments/$prefix")
            loadQuery(query, refreshBvid = bvid) { cached -> fetch(query, cached, revalidate = true) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val result = if (refreshAfterMigration) {
            val query = Query(server, "$server/skipSegments/$prefix")
            loadQuery(query, refreshBvid = bvid) { cached -> fetch(query, cached, revalidate = true) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val result = if (refreshAfterMigration) {
            val query = Query(server, "$server/skipSegments/$prefix")
            loadQuery(query, refreshBvid = bvid) { cached -> fetch(query, cached, revalidate = true) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        } else {
            val pool = router.resolveCandidatePool(
                primaryUrl = server,
                fallbackUrls = fallbackServersProvider(),
                defaultPrimaryUrl = primaryServer,
                defaultBackupUrl = backupServer,
            )
            loadHashedWithFailover(prefix, pool)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
        }
=======
        }
        if (!refreshAfterMigration) recordBadge(bvid, server, result, generation)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        }
        if (!refreshAfterMigration) recordBadge(bvid, server, result, generation)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        }
        if (!refreshAfterMigration) recordBadge(bvid, server, result, generation)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        }
        if (!refreshAfterMigration) recordBadge(bvid, server, result, generation)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val entries = result.byVideo[bvid].orEmpty()
        val selectedCategories = categories.toSet()
        return SponsorBlockPlaybackSegments(
            current = entries.mapNotNull { entry ->
                entry.segment.takeIf { (cid <= 0L || entry.cid == cid) && it.category in selectedCategories }
            },
            otherParts = if (includeOtherParts && cid > 0L) entries.mapNotNull { entry ->
                val oldCid = entry.cid ?: return@mapNotNull null
                if (oldCid == cid || entry.segment.isLocal || entry.segment.remoteServerBaseUrl != server) null
                else SponsorBlockOtherPart(oldCid, entry.segment.videoDuration)
            } else emptyList(),
        )
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    private suspend fun supportsHashQueries(server: String): Boolean {
=======
    internal suspend fun supportsHashQueries(server: String): Boolean {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    internal suspend fun supportsHashQueries(server: String): Boolean {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    internal suspend fun supportsHashQueries(server: String): Boolean {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    internal suspend fun supportsHashQueries(server: String): Boolean {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    internal suspend fun supportsHashQueries(server: String): Boolean {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    internal suspend fun supportsHashQueries(server: String): Boolean {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        if (server == primaryServer || server == backupServer) return true
        return hashSupport.getOrLoad(server) {
            // The current hash endpoint returns a JSON array even when the bucket is empty.
            val request = Request.Builder().url("$server/skipSegments/0000").build()
            execute(request).use { response ->
                when (response.code) {
                    200 -> {
                        json.decodeFromString<List<SegmentGroup>>(response.body.string())
                        true
                    }
                    404, 405, 501 -> false
                    else -> throw SponsorBlockRepository.SponsorBlockRequestException(response.code, response.body.string().take(160))
                }
            }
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
    private suspend fun loadHashedWithFailover(prefix: String, pool: List<String>): Segments {
        val candidates = router.selectReadCandidates(pool)
        var lastError: Exception? = null
        for (candidate in candidates) {
            val query = Query(candidate, "$candidate/skipSegments/$prefix")
            try {
                val loaded = loadQuery(query)
                router.recordSuccess(candidate, pool)
                return loaded
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                if (!isRetryable(error)) throw error
                router.recordFailure(candidate)
                lastError = error
            }
        }
        throw lastError ?: IOException("No available SponsorBlock server")
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
    private suspend fun loadQuery(
        query: Query,
        refresh: Boolean = false,
        fetchSegments: suspend () -> Segments = { fetch(query) },
    ): Segments {
        val generation = synchronized(cache) {
            if (refresh) {
                cacheGeneration++
                cache.remove(query)
            }
            cache[query]?.takeIf { it.expiresAtMs > nowMs() }?.let { return it }
            cacheGeneration
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private suspend fun loadQuery(
        query: Query,
        refreshBvid: String? = null,
        fetchSegments: suspend (Segments?) -> Segments = { cached -> fetch(query, cached) },
    ): Segments {
        val (stale, generation) = synchronized(cache) {
            val existing = cache[query]
            if (refreshBvid != null) {
                cacheGeneration++
                cache.remove(query)
                badges.keys.removeAll { it.bvid == refreshBvid }
                badgeRevision.update { it + 1 }
            }
            val cached = if (refreshBvid != null) existing else cache[query]
            if (refreshBvid == null && cached != null && cached.expiresAtMs > nowMs()) return cached
            cached to cacheGeneration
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
        return requests.getOrLoad(query to generation) {
            synchronized(cache) {
                cache[query]?.takeIf { it.expiresAtMs > nowMs() }
            }?.let { return@getOrLoad it }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            val result = fetchSegments()
=======
            val result = fetchSegments(stale)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            val result = fetchSegments(stale)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            val result = fetchSegments(stale)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            val result = fetchSegments(stale)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            currentCoroutineContext().ensureActive()
            synchronized(cache) {
                if (generation == cacheGeneration && result.expiresAtMs > nowMs()) {
                    cache.remove(query)
                    cache[query] = result
                    if (cache.size > CACHE_LIMIT) cache.remove(cache.keys.first())
                }
            }
            result
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    private suspend fun fetch(query: Query, revalidate: Boolean = false): Segments {
        val request = Request.Builder().url(query.url).apply {
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private suspend fun fetch(
        query: Query,
        cached: Segments?,
        revalidate: Boolean = false,
    ): Segments {
        val request = Request.Builder().url(query.url).apply {
            cached?.etag?.let { header("If-None-Match", it) }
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
            if (revalidate) cacheControl(CacheControl.FORCE_NETWORK)
        }.build()
        return execute(request).use { response ->
            val byVideo = when (response.code) {
                200 -> {
                    val body = response.body.string()
                    if (query.directVideoId == null) {
                        json.decodeFromString<List<SegmentGroup>>(body).associate { group ->
                            group.videoID to group.segments.map { entry ->
                                RemoteSegment(
                                    cid = entry["cid"]?.jsonPrimitive?.longOrNull,
                                    segment = json.decodeFromJsonElement<SponsorSegment>(entry)
                                        .copy(remoteServerBaseUrl = query.server),
                                )
                            }
                        }
                    } else {
                        mapOf(query.directVideoId to json.decodeFromString<List<SponsorSegment>>(body).map {
                            RemoteSegment(null, it.copy(remoteServerBaseUrl = query.server))
                        })
                    }
                }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                304 -> cached?.byVideo ?: throw IOException("SponsorBlock returned 304 without a cached response")
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                304 -> cached?.byVideo ?: throw IOException("SponsorBlock returned 304 without a cached response")
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                304 -> cached?.byVideo ?: throw IOException("SponsorBlock returned 304 without a cached response")
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                304 -> cached?.byVideo ?: throw IOException("SponsorBlock returned 304 without a cached response")
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                404 -> emptyMap()
                else -> throw SponsorBlockRepository.SponsorBlockRequestException(response.code, response.body.string().take(160))
            }
            val ttl = if (byVideo.values.all { it.isEmpty() }) EMPTY_TTL_MS else SEGMENTS_TTL_MS
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            Segments(byVideo, if (response.cacheControl.noStore) 0L else nowMs() + ttl)
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            Segments(
                byVideo = byVideo,
                expiresAtMs = if (response.cacheControl.noStore) 0L else nowMs() + ttl,
                etag = if (response.code == 304) response.header("ETag") ?: cached?.etag else response.header("ETag"),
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

    private fun isRetryable(error: Exception): Boolean =
        error is IOException || error is SerializationException ||
            (error is SponsorBlockRepository.SponsorBlockRequestException && error.statusCode >= 500)

    private companion object {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        const val CACHE_LIMIT = 64
        const val HASH_SUPPORT_TTL_MS = 5 * 60 * 1_000L
        const val SEGMENTS_TTL_MS = 5 * 60 * 1_000L
        const val EMPTY_TTL_MS = 30 * 1_000L
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        const val BADGE_LIMIT = 256
        const val CACHE_LIMIT = 64
        const val HASH_SUPPORT_TTL_MS = 5 * 60 * 1_000L
        const val SEGMENTS_TTL_MS = 5 * 60 * 1_000L
        const val EMPTY_TTL_MS = 2 * 60 * 1_000L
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
