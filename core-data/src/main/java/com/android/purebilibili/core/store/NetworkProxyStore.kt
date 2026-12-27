package com.android.purebilibili.core.store

import android.content.Context
import com.android.purebilibili.core.network.policy.AppHttpProxySettings
import com.android.purebilibili.core.network.policy.ProxyRouteMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.concurrent.atomic.AtomicLong

/**
 * Sync-readable HTTP proxy prefs for OkHttp [ProxySelector].
 * SharedPreferences only — must be available before network clients are first used.
 */
object NetworkProxyStore {
    private const val PREFS = "network_proxy_prefs"
    private const val KEY_ENABLED = "enabled"
    private const val KEY_HOST = "host"
    private const val KEY_PORT = "port"
    private const val KEY_ROUTE_MODE = "route_mode"
    private const val KEY_PROXIED_DOMAINS = "proxied_domains"
    private const val KEY_PROXY_MEDIA_ENABLED = "proxy_media_enabled"

    @Volatile
    private var cached: AppHttpProxySettings = AppHttpProxySettings()

    @Volatile
    private var initialized: Boolean = false

    private val mutableSettings = MutableStateFlow(AppHttpProxySettings())
    private val proxyRevision = AtomicLong(0L)

    val settings: StateFlow<AppHttpProxySettings> = mutableSettings.asStateFlow()

    fun revision(): Long = proxyRevision.get()

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    @Synchronized
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    @Synchronized
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    @Synchronized
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    @Synchronized
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    @Synchronized
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    @Synchronized
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    @Synchronized
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun init(context: Context) {
        if (initialized) return
        val loaded = load(context.applicationContext)
        cached = loaded
        mutableSettings.value = loaded
        initialized = true
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun getSync(): AppHttpProxySettings = cached
=======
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
    /** 网络工作线程首个请求可能早于后台预热，必须先恢复配置再选路。UI 订阅 settings。 */
    fun getSync(): AppHttpProxySettings {
        if (!initialized) com.android.purebilibili.core.network.NetworkModule.appContext?.let(::init)
        return cached
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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

    fun getSync(context: Context): AppHttpProxySettings {
        if (!initialized) {
            init(context)
        }
        return cached
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    @Synchronized
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    @Synchronized
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    @Synchronized
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    @Synchronized
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    @Synchronized
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    @Synchronized
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    @Synchronized
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun save(context: Context, settings: AppHttpProxySettings) {
        val appContext = context.applicationContext
        val normalized = settings.copy(
            host = settings.host.trim(),
            portText = settings.portText.trim(),
            proxiedDomains = settings.proxiedDomains.map { it.trim().lowercase() }.filter { it.isNotEmpty() },
        )
        appContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putBoolean(KEY_ENABLED, normalized.enabled)
            .putString(KEY_HOST, normalized.host)
            .putString(KEY_PORT, normalized.portText)
            .putString(KEY_ROUTE_MODE, normalized.routeMode.name)
            .putStringSet(KEY_PROXIED_DOMAINS, normalized.proxiedDomains.toSet())
            .putBoolean(KEY_PROXY_MEDIA_ENABLED, normalized.proxyMediaEnabled)
            .apply()
        cached = normalized
        mutableSettings.value = normalized
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        initialized = true
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        initialized = true
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        initialized = true
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        initialized = true
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        initialized = true
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        initialized = true
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        initialized = true
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        proxyRevision.incrementAndGet()
        com.android.purebilibili.core.network.NetworkModule.onProxySettingsChanged()
    }

    private fun load(context: Context): AppHttpProxySettings {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        return AppHttpProxySettings(
            enabled = prefs.getBoolean(KEY_ENABLED, false),
            host = prefs.getString(KEY_HOST, "").orEmpty(),
            portText = prefs.getString(KEY_PORT, "").orEmpty(),
            routeMode = runCatching {
                ProxyRouteMode.valueOf(prefs.getString(KEY_ROUTE_MODE, null).orEmpty())
            }.getOrDefault(ProxyRouteMode.GLOBAL),
            proxiedDomains = prefs.getStringSet(KEY_PROXIED_DOMAINS, emptySet())
                .orEmpty()
                .map { it.trim().lowercase() }
                .filter { it.isNotEmpty() }
                .sorted(),
            proxyMediaEnabled = prefs.getBoolean(KEY_PROXY_MEDIA_ENABLED, false),
        )
    }
}
