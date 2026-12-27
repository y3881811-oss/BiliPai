package com.android.purebilibili.core.network

import android.os.Build
import android.os.SystemClock
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import android.security.NetworkSecurityPolicy
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import android.security.NetworkSecurityPolicy
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import android.security.NetworkSecurityPolicy
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.network.policy.resolveHardcodedDnsFallback
import com.android.purebilibili.core.network.policy.shouldBypassDohForHost
import com.android.purebilibili.core.store.AppDohStore
import com.android.purebilibili.core.store.NetworkProxyStore
import okhttp3.Dns
import okhttp3.DnsCache
import okhttp3.android.AndroidDns
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import java.io.IOException
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import java.io.IOException
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import java.io.IOException
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import java.io.IOException
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import java.net.InetAddress
import java.net.UnknownHostException
import java.util.concurrent.CompletableFuture
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.ExecutionException
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import java.util.concurrent.atomic.AtomicLong
=======
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicLong
import java.util.concurrent.atomic.AtomicReference
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120

internal const val APP_DNS_FRESH_TTL_MS = 60_000L
internal const val APP_DNS_STALE_FALLBACK_TTL_MS = 300_000L
private const val APP_DNS_CACHE_MAX_HOSTS = 128

=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import java.util.concurrent.Executors
import java.util.concurrent.ScheduledExecutorService
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicLong
import java.util.concurrent.atomic.AtomicReference

internal const val APP_DNS_FRESH_TTL_MS = 60_000L
internal const val APP_DNS_STALE_FALLBACK_TTL_MS = 300_000L
internal const val APP_DNS_OPTIONAL_METADATA_TIMEOUT_MS = 600L
private const val APP_DNS_CACHE_MAX_HOSTS = 128

internal typealias MetadataTimeoutScheduler = (delayMs: Long, task: Runnable) -> () -> Unit

<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
internal fun buildNetworkDnsSignature(
    dnsServerAddresses: List<String>,
    isPrivateDnsActive: Boolean,
    privateDnsServerName: String?,
): String {
    val servers = dnsServerAddresses.joinToString(",")
    val privateHost = privateDnsServerName?.trim().orEmpty()
    return "$servers|private=$isPrivateDnsActive|host=$privateHost"
}

/** Used only by the default network callback, whose events run on the same thread. */
internal class NetworkDnsInvalidationTracker {
    private var activeNetworkId: String? = null
    private var lastDnsSignature: String? = null

    fun onAvailable(networkId: String): Boolean {
        if (activeNetworkId == networkId) return false
        activeNetworkId = networkId
        lastDnsSignature = null
        return true
    }

    fun onLost(networkId: String): Boolean {
        if (activeNetworkId != networkId) return false
        activeNetworkId = null
        lastDnsSignature = null
        return true
    }

    fun onLinkPropertiesChanged(networkId: String, dnsSignature: String): Boolean {
        if (activeNetworkId != networkId) return false
        val previous = lastDnsSignature
        lastDnsSignature = dnsSignature
        return previous != null && previous != dnsSignature
    }
}

internal class AppDnsCache(
    private val freshTtlMs: Long = APP_DNS_FRESH_TTL_MS,
    private val staleFallbackTtlMs: Long = APP_DNS_STALE_FALLBACK_TTL_MS,
    private val maxHosts: Int = APP_DNS_CACHE_MAX_HOSTS,
    private val nowMs: () -> Long = { SystemClock.elapsedRealtime() },
) {
    private data class Entry(
        val addresses: List<InetAddress>,
        val resolvedAtMs: Long,
    )

    private val generation = AtomicLong(0L)

    private val entries = object : LinkedHashMap<String, Entry>(32, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, Entry>?): Boolean =
            size > maxHosts
    }

    fun currentGeneration(): Long = generation.get()

    @Synchronized
    fun getFresh(
        hostname: String,
        expectedGeneration: Long = generation.get(),
    ): List<InetAddress>? {
        if (expectedGeneration != generation.get()) return null
        val entry = entries[hostname.lowercase()] ?: return null
        val ageMs = nowMs() - entry.resolvedAtMs
        return if (ageMs in 0L..freshTtlMs) entry.addresses else null
    }

    @Synchronized
    fun getStaleFallback(
        hostname: String,
        expectedGeneration: Long = generation.get(),
    ): List<InetAddress>? {
        if (expectedGeneration != generation.get()) return null
        val entry = entries[hostname.lowercase()] ?: return null
        val ageMs = nowMs() - entry.resolvedAtMs
        return if (ageMs in 0L..staleFallbackTtlMs) entry.addresses else null
    }

    @Synchronized
    fun put(
        hostname: String,
        addresses: List<InetAddress>,
        expectedGeneration: Long = generation.get(),
    ): Boolean {
        if (addresses.isEmpty() || expectedGeneration != generation.get()) return false
        entries[hostname.lowercase()] = Entry(addresses = addresses, resolvedAtMs = nowMs())
        return true
    }

    @Synchronized
    fun clear() {
        generation.incrementAndGet()
        entries.clear()
    }
}

private val sharedAppDnsCache = AppDnsCache()
private val sharedAndroidDnsCacheLock = Any()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
private val sharedMetadataDnsTrippedGeneration = AtomicLong(Long.MIN_VALUE)
private val sharedMetadataTimeoutExecutor: ScheduledExecutorService by lazy {
    Executors.newSingleThreadScheduledExecutor { runnable ->
        Thread(runnable, "BiliPai-DnsMetadataTimeout").apply { isDaemon = true }
    }
}

private val defaultMetadataTimeoutScheduler: MetadataTimeoutScheduler = { delayMs, task ->
    val future = sharedMetadataTimeoutExecutor.schedule(task, delayMs, TimeUnit.MILLISECONDS)
    val cancel: () -> Unit = { future.cancel(false) }
    cancel
}
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

@Volatile
private var sharedAndroidDnsCache: DnsCache? = null

private fun getOrCreateAndroidDnsCache(): DnsCache {
    sharedAndroidDnsCache?.let { return it }
    return synchronized(sharedAndroidDnsCacheLock) {
        sharedAndroidDnsCache ?: DnsCache().also { sharedAndroidDnsCache = it }
    }
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
/** 默认网络、DNS 或代理切换后，旧线路的传输记录不再适用。 */
fun currentNetworkDnsGeneration(): Long = sharedAppDnsCache.currentGeneration()

>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
/** 默认网络、DNS 或代理切换后，旧线路的传输记录不再适用。 */
fun currentNetworkDnsGeneration(): Long = sharedAppDnsCache.currentGeneration()

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
/** 默认网络、DNS 或代理切换后，旧线路的传输记录不再适用。 */
fun currentNetworkDnsGeneration(): Long = sharedAppDnsCache.currentGeneration()

>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
/** 默认网络、DNS 或代理切换后，旧线路的传输记录不再适用。 */
fun currentNetworkDnsGeneration(): Long = sharedAppDnsCache.currentGeneration()

>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
/** 默认网络、DNS 或代理切换后，旧线路的传输记录不再适用。 */
fun currentNetworkDnsGeneration(): Long = sharedAppDnsCache.currentGeneration()

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
/** 默认网络、DNS 或代理切换后，旧线路的传输记录不再适用。 */
fun currentNetworkDnsGeneration(): Long = sharedAppDnsCache.currentGeneration()

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
/** 默认网络、DNS 或代理切换后，旧线路的传输记录不再适用。 */
fun currentNetworkDnsGeneration(): Long = sharedAppDnsCache.currentGeneration()

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
fun clearAppDnsCache() {
    sharedAppDnsCache.clear()
    sharedAndroidDnsCache?.evictAll()
    AppDohResolver.resetCircuitBreaker()
}

/**
 * Android 17 needs HTTPS DNS records as well as addresses to negotiate ECH.
 * When switching between system DNS and in-app DoH at runtime, delegate both lookup() and
 * metadata-aware newCall() so system mode keeps AndroidDns ECH support while DoH toggles take
 * effect on subsequent lookups for already-created OkHttp clients.
 * Debug configurations with explicit IP fallback keep their existing resolver.
 */
fun buildAppDns(
    allowHardcodedIpFallback: Boolean = false,
    isPlaybackMedia: Boolean = false,
): Dns {
    val cachedAppDns = buildCachedAppDns(
        cache = sharedAppDnsCache,
        allowHardcodedIpFallback = allowHardcodedIpFallback,
        dohLookup = { host ->
            val dohSettings = AppDohStore.getSync()
            if (shouldBypassDohForHost(host, dohSettings, NetworkProxyStore.getSync(), isPlaybackMedia)) {
                null
            } else {
                AppDohResolver.resolve(host, dohSettings)
            }
        },
    )
    if (Build.VERSION.SDK_INT >= 37 && !allowHardcodedIpFallback) {
        val systemMetadataDns = AndroidDns(
            dnsCache = getOrCreateAndroidDnsCache(),
            includeServiceMetadata = true,
        )
        return buildSwitchingAppDns(
            useSystemMetadataDns = { !AppDohStore.getSync().isActive },
            systemMetadataDns = systemMetadataDns,
            cachedAppDns = cachedAppDns,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            trippedGeneration = sharedMetadataDnsTrippedGeneration,
            isMetadataRequired = { hostname ->
                NetworkSecurityPolicy.getInstance().getDomainEncryptionMode(hostname) ==
                    NetworkSecurityPolicy.DOMAIN_ENCRYPTION_MODE_ENABLED
            },
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
    }
    return cachedAppDns
}

internal fun buildSwitchingAppDns(
    useSystemMetadataDns: () -> Boolean,
    systemMetadataDns: Dns,
    cachedAppDns: Dns,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
): Dns = object : Dns {
    private fun activeDelegate(): Dns =
        if (useSystemMetadataDns()) systemMetadataDns else cachedAppDns

    override fun lookup(hostname: String): List<InetAddress> =
        activeDelegate().lookup(hostname)

    override fun newCall(request: Dns.Request): Dns.Call =
        activeDelegate().newCall(request)
=======
    currentGeneration: () -> Long = ::currentNetworkDnsGeneration,
): Dns = object : Dns {
    // 若当前网络下 AndroidDns（network-bound resNetworkResult）超时/失败而回退解析成功，
    // 在同网络代次内熔断 systemMetadataDns，避免每次请求重复等待超时；切网推进代次后自动恢复。
    private val trippedGeneration = AtomicLong(Long.MIN_VALUE)

    private fun shouldUseSystemMetadata(generation: Long): Boolean =
        useSystemMetadataDns() && trippedGeneration.get() != generation

    private fun tripForGeneration(generation: Long, hostname: String, reason: Throwable?) {
        if (trippedGeneration.getAndSet(generation) != generation) {
            CoreDataLog.w(
                "ApiClient",
                "AndroidDns failed for $hostname (${reason?.message ?: "empty"}), " +
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    currentGeneration: () -> Long = ::currentNetworkDnsGeneration,
    trippedGeneration: AtomicLong = AtomicLong(Long.MIN_VALUE),
    isMetadataRequired: (String) -> Boolean = { false },
    optionalMetadataTimeoutMs: Long = APP_DNS_OPTIONAL_METADATA_TIMEOUT_MS,
    scheduleMetadataTimeout: MetadataTimeoutScheduler = defaultMetadataTimeoutScheduler,
): Dns = object : Dns {
    // 若当前网络下 AndroidDns（network-bound resNetworkResult / TYPE_HTTPS）超时或失败，
    // 在同网络代次内熔断可选元数据解析，避免每次请求重复等待超时；切网推进代次后自动恢复。
    // 强制要求 ECH（DOMAIN_ENCRYPTION_MODE_ENABLED）的域名不参与降级。
    private fun shouldUseSystemMetadata(generation: Long, hostname: String): Boolean {
        if (!useSystemMetadataDns()) return false
        if (isMetadataRequired(hostname)) return true
        return trippedGeneration.get() != generation
    }

    private fun tripForGeneration(generation: Long, hostname: String, reason: String) {
        if (trippedGeneration.getAndSet(generation) != generation) {
            CoreDataLog.w(
                "ApiClient",
                "AndroidDns degraded for $hostname ($reason), " +
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    "falling back to cachedAppDns for network generation=$generation",
            )
        }
    }

    override fun lookup(hostname: String): List<InetAddress> {
        val generation = currentGeneration()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (!shouldUseSystemMetadata(generation)) {
=======
        if (!shouldUseSystemMetadata(generation, hostname)) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        if (!shouldUseSystemMetadata(generation, hostname)) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (!shouldUseSystemMetadata(generation, hostname)) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            return cachedAppDns.lookup(hostname)
        }
        val failure = try {
            val resolved = systemMetadataDns.lookup(hostname)
            if (resolved.isNotEmpty()) return resolved
            null
        } catch (error: IOException) {
            error
        }
        val fallback = cachedAppDns.lookup(hostname)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (fallback.isNotEmpty()) {
            tripForGeneration(generation, hostname, failure)
=======
        if (fallback.isNotEmpty() && !isMetadataRequired(hostname)) {
            tripForGeneration(generation, hostname, failure?.message ?: "empty")
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        if (fallback.isNotEmpty() && !isMetadataRequired(hostname)) {
            tripForGeneration(generation, hostname, failure?.message ?: "empty")
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (fallback.isNotEmpty() && !isMetadataRequired(hostname)) {
            tripForGeneration(generation, hostname, failure?.message ?: "empty")
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
        return fallback
    }

    override fun newCall(request: Dns.Request): Dns.Call {
        val generation = currentGeneration()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (!shouldUseSystemMetadata(generation)) {
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        if (!useSystemMetadataDns()) {
            return cachedAppDns.newCall(request)
        }
        if (isMetadataRequired(request.hostname)) {
            return systemMetadataDns.newCall(request)
        }
        if (trippedGeneration.get() == generation) {
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            return cachedAppDns.newCall(request)
        }
        return FallbackMetadataDnsCall(
            request = request,
            primary = systemMetadataDns.newCall(request),
            createFallback = { cachedAppDns.newCall(request) },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            onFallbackSucceeded = { cause -> tripForGeneration(generation, request.hostname, cause) },
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            allowOptionalMetadataTimeout = optionalMetadataTimeoutMs > 0L,
            optionalMetadataTimeoutMs = optionalMetadataTimeoutMs,
            scheduleMetadataTimeout = scheduleMetadataTimeout,
            onFallbackSucceeded = { cause ->
                tripForGeneration(generation, request.hostname, cause?.message ?: "empty")
            },
            onOptionalMetadataTimeout = {
                tripForGeneration(
                    generation = generation,
                    hostname = request.hostname,
                    reason = "optional HTTPS metadata timed out after ${optionalMetadataTimeoutMs}ms",
                )
            },
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
    }
}

private class FallbackMetadataDnsCall(
    override val request: Dns.Request,
    private val primary: Dns.Call,
    private val createFallback: () -> Dns.Call,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    private val onFallbackSucceeded: (Throwable?) -> Unit,
) : Dns.Call {
    private val canceled = AtomicBoolean(false)
    private val receivedIpRecord = AtomicBoolean(false)
    private val fallbackCall = AtomicReference<Dns.Call?>(null)
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private val allowOptionalMetadataTimeout: Boolean,
    private val optionalMetadataTimeoutMs: Long,
    private val scheduleMetadataTimeout: MetadataTimeoutScheduler,
    private val onFallbackSucceeded: (Throwable?) -> Unit,
    private val onOptionalMetadataTimeout: () -> Unit,
) : Dns.Call {
    private val callbackLock = Any()
    private val canceled = AtomicBoolean(false)
    private val fallbackCall = AtomicReference<Dns.Call?>(null)
    private val timeoutCancelHandle = AtomicReference<(() -> Unit)?>(null)
    private var receivedIpRecord = false
    private var fallbackStarted = false
    private var terminal = false
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    override fun enqueue(callback: Dns.Callback) {
        val outerCall = this
        primary.enqueue(object : Dns.Callback {
            override fun onRecords(call: Dns.Call, last: Boolean, records: List<Dns.Record>) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                if (records.any { it is Dns.Record.IpAddress }) {
                    receivedIpRecord.set(true)
                }
                if (last && !receivedIpRecord.get() && !canceled.get()) {
                    startFallback(callback, cause = null)
                    return
                }
                callback.onRecords(outerCall, last, records)
            }

            override fun onFailure(call: Dns.Call, e: IOException) {
                if (canceled.get() || receivedIpRecord.get()) {
                    callback.onFailure(outerCall, e)
                    return
                }
                startFallback(callback, cause = e)
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                var shouldStartFallback = false
                var cancelTimeout: (() -> Unit)? = null
                synchronized(callbackLock) {
                    if (terminal || fallbackStarted) return
                    if (records.any { it is Dns.Record.IpAddress }) {
                        receivedIpRecord = true
                    }
                    if (last && !receivedIpRecord && !canceled.get()) {
                        fallbackStarted = true
                        shouldStartFallback = true
                        cancelTimeout = timeoutCancelHandle.getAndSet(null)
                    } else {
                        if (last) {
                            terminal = true
                            cancelTimeout = timeoutCancelHandle.getAndSet(null)
                        }
                        callback.onRecords(outerCall, last, records)
                        if (
                            !last &&
                            receivedIpRecord &&
                            allowOptionalMetadataTimeout &&
                            !canceled.get() &&
                            timeoutCancelHandle.get() == null
                        ) {
                            val handle = scheduleMetadataTimeout(optionalMetadataTimeoutMs) {
                                handleOptionalMetadataTimeout(callback)
                            }
                            if (terminal || canceled.get()) {
                                handle()
                            } else {
                                timeoutCancelHandle.set(handle)
                            }
                        }
                    }
                }
                cancelTimeout?.invoke()
                if (shouldStartFallback) {
                    startFallback(callback, cause = null)
                }
            }

            override fun onFailure(call: Dns.Call, e: IOException) {
                var shouldStartFallback = false
                var cancelTimeout: (() -> Unit)? = null
                synchronized(callbackLock) {
                    if (terminal || fallbackStarted) return
                    cancelTimeout = timeoutCancelHandle.getAndSet(null)
                    if (canceled.get()) {
                        terminal = true
                        callback.onFailure(outerCall, e)
                    } else if (receivedIpRecord) {
                        terminal = true
                        if (allowOptionalMetadataTimeout) {
                            callback.onRecords(outerCall, true, emptyList())
                        } else {
                            callback.onFailure(outerCall, e)
                        }
                    } else {
                        fallbackStarted = true
                        shouldStartFallback = true
                    }
                }
                cancelTimeout?.invoke()
                if (shouldStartFallback) {
                    startFallback(callback, cause = e)
                }
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            }
        })
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private fun handleOptionalMetadataTimeout(callback: Dns.Callback) {
        val outerCall = this
        var timedOut = false
        synchronized(callbackLock) {
            if (terminal || fallbackStarted || canceled.get() || !receivedIpRecord) {
                return
            }
            terminal = true
            timeoutCancelHandle.set(null)
            timedOut = true
            callback.onRecords(outerCall, true, emptyList())
        }
        if (timedOut) {
            primary.cancel()
            onOptionalMetadataTimeout()
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private fun startFallback(callback: Dns.Callback, cause: IOException?) {
        val outerCall = this
        val fallback = createFallback()
        if (!fallbackCall.compareAndSet(null, fallback)) return
        if (canceled.get()) {
            fallback.cancel()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            callback.onFailure(outerCall, cause ?: IOException("Canceled"))
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            synchronized(callbackLock) {
                if (!terminal) {
                    terminal = true
                    callback.onFailure(outerCall, cause ?: IOException("Canceled"))
                }
            }
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            return
        }
        fallback.enqueue(object : Dns.Callback {
            override fun onRecords(call: Dns.Call, last: Boolean, records: List<Dns.Record>) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                if (records.any { it is Dns.Record.IpAddress }) {
                    onFallbackSucceeded(cause)
                }
                callback.onRecords(outerCall, last, records)
            }

            override fun onFailure(call: Dns.Call, e: IOException) {
                callback.onFailure(outerCall, e)
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                var succeededWithIp = false
                synchronized(callbackLock) {
                    if (terminal) return
                    if (records.any { it is Dns.Record.IpAddress }) {
                        succeededWithIp = true
                    }
                    if (last) {
                        terminal = true
                    }
                    callback.onRecords(outerCall, last, records)
                }
                if (succeededWithIp) {
                    onFallbackSucceeded(cause)
                }
            }

            override fun onFailure(call: Dns.Call, e: IOException) {
                synchronized(callbackLock) {
                    if (terminal) return
                    terminal = true
                    callback.onFailure(outerCall, e)
                }
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            }
        })
    }

    override fun cancel() {
        canceled.set(true)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        timeoutCancelHandle.getAndSet(null)?.invoke()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        timeoutCancelHandle.getAndSet(null)?.invoke()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        timeoutCancelHandle.getAndSet(null)?.invoke()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        primary.cancel()
        fallbackCall.get()?.cancel()
    }

    override fun isCanceled(): Boolean =
        canceled.get() || primary.isCanceled() || (fallbackCall.get()?.isCanceled() == true)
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

internal fun buildCachedAppDns(
    cache: AppDnsCache,
    allowHardcodedIpFallback: Boolean = false,
    systemLookup: (String) -> List<InetAddress> = { InetAddress.getAllByName(it).toList() },
    dohLookup: (String) -> List<InetAddress>? = { null },
): Dns {
    data class InFlightKey(val generation: Long, val host: String)

    val inFlight = ConcurrentHashMap<InFlightKey, CompletableFuture<List<InetAddress>>>()
    return Dns { hostname ->
        val normalizedHost = hostname.trim().lowercase()
        val generation = cache.currentGeneration()
        cache.getFresh(normalizedHost, generation)?.let { return@Dns it }
        // 同网络代次内按域名合并在途解析（Single-Flight）；切网推进代次后，新请求不复用旧在途且旧结果不回填。
        val flightKey = InFlightKey(generation = generation, host = normalizedHost)
        val created = CompletableFuture<List<InetAddress>>()
        val existing = inFlight.putIfAbsent(flightKey, created)
        if (existing != null) {
            return@Dns try {
                existing.get()
            } catch (error: ExecutionException) {
                throw (error.cause as? UnknownHostException)
                    ?: UnknownHostException("DNS lookup failed for $hostname").apply { initCause(error.cause) }
            } catch (interrupted: InterruptedException) {
                Thread.currentThread().interrupt()
                throw UnknownHostException("DNS lookup interrupted for $hostname").apply { initCause(interrupted) }
            }
        }
        try {
            val resolved = try {
                val dohAddresses = dohLookup(hostname)?.takeIf { it.isNotEmpty() }
                (dohAddresses ?: systemLookup(hostname)).also { addresses ->
                    if (cache.put(normalizedHost, addresses, generation)) {
                        val via = if (dohAddresses != null) "DoH" else "System"
                        CoreDataLog.d("ApiClient", "DNS resolved ($via): $hostname -> $addresses")
                    }
                }
            } catch (error: UnknownHostException) {
                cache.getStaleFallback(normalizedHost, generation)?.let { stale ->
                    CoreDataLog.w("ApiClient", "DNS transient failure for $hostname, serving stale cache")
                    stale
                } ?: run {
                    CoreDataLog.e("ApiClient", "DNS failed for $hostname: ${error.message}")
                    val fallback = resolveHardcodedDnsFallback(hostname, allowHardcodedIpFallback)
                        ?: throw error
                    CoreDataLog.w(
                        "ApiClient",
                        "Using Hardcoded IP for ${fallback.description}: ${fallback.ipAddress}"
                    )
                    listOf(InetAddress.getByName(fallback.ipAddress))
                }
            }
            created.complete(resolved)
            resolved
        } catch (error: Throwable) {
            created.completeExceptionally(error)
            throw error
        } finally {
            inFlight.remove(flightKey, created)
        }
    }
}
