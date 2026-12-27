package com.android.purebilibili.core.plugin.js

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import android.webkit.JavascriptInterface
import android.webkit.RenderProcessGoneDetail
import android.webkit.WebView
import android.webkit.WebViewClient
import com.android.purebilibili.core.network.NetworkModule
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.network.buildAppDns
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import com.android.purebilibili.core.network.buildAppDns
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
import com.android.purebilibili.core.plugin.web.SandboxHttpCalls
import com.android.purebilibili.core.plugin.web.WebSandboxClient
import com.android.purebilibili.feature.web.WebViewProcessTimerBudget
import com.android.purebilibili.plugin.sdk.PluginCapability
import java.io.File
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap
<<<<<<< HEAD
<<<<<<< HEAD
=======
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.CancellationException
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.CancellationException
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
<<<<<<< HEAD
<<<<<<< HEAD
import okhttp3.MediaType.Companion.toMediaTypeOrNull
=======
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
import okhttp3.CookieJar
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.OkHttpClient
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import com.android.purebilibili.R
import com.android.purebilibili.core.util.localizedString

=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import android.content.Context
import com.android.purebilibili.R
import com.android.purebilibili.core.plugin.bpx.BpxHtmlSession
import com.android.purebilibili.core.plugin.bpx.BpxLogLevel
import com.android.purebilibili.core.plugin.bpx.BpxNetworkGuard
import com.android.purebilibili.core.plugin.bpx.BpxOfflineCodec
import com.android.purebilibili.core.plugin.bpx.BpxRuntimeLogStore
import com.android.purebilibili.core.plugin.web.PluginSafety
import com.android.purebilibili.core.plugin.web.PluginsPaused
import com.android.purebilibili.core.plugin.web.SandboxHostBase
import com.android.purebilibili.core.plugin.web.SandboxHostBase.bindHtmlFunctions
import com.android.purebilibili.core.plugin.web.SandboxHttpCalls
import com.android.purebilibili.core.plugin.web.WebSandboxClient
import com.android.purebilibili.core.store.TokenManager
import com.android.purebilibili.core.util.localizedString
import com.android.purebilibili.data.repository.videoMetadataAccountScope
import com.android.purebilibili.plugin.sdk.PluginCapability
import com.dokar.quickjs.QuickJs
import com.dokar.quickjs.QuickJsException
import com.dokar.quickjs.QuickJsInterruptedException
import com.dokar.quickjs.binding.define
import java.io.File
import java.io.IOException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.job
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import okhttp3.Headers
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

/**
 * 传统 `.bilipai.js`（`window.BiliPaiPlugin`）运行时的 QuickJS 统一引擎：
 * - 预览和执行均经独立脚本进程，使用每次调用的授权快照；
 * - 注入完整兼容的 `window` / `globalThis.BiliPai`（`http.{get,post}`、Jsoup `dom.parse`、`storage`、`log`）；
 * - 强制校验 `PluginCapability.NETWORK` / `PluginCapability.PLUGIN_STORAGE`（预览阶段默认双关）；
 * - 独立无 Cookie 网络栈 + SSRF 内网/回环地址拦截 + 24 MiB 内存与原生 CPU 超时中断。
 */
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
class BiliPaiJsRuntime(
    context: Context,
    private val storageRoot: File = File(context.filesDir, "bilipai_js_plugin_storage"),
    private val timeoutMillis: Long = 15_000L,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    private val moduleCache: BiliPaiJsModuleResultCache = BiliPaiJsModuleResultCache.createDefault(context)
) {
    private val appContext = context.applicationContext
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private val moduleCache: BiliPaiJsModuleResultCache = BiliPaiJsModuleResultCache.createDefault(context),
) {
    private val appContext = context.applicationContext
    private val store = BiliPaiJsPluginInstallStore.createDefault(context)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private val json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    suspend fun previewManifest(script: String): Result<BiliPaiJsPluginManifest> = runCatching {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val payload = runScript(
            pluginId = "preview",
            script = script,
            expression = buildBiliPaiJsPreviewExpression()
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val payload = runScriptInQuickJs(
            pluginId = "preview",
            script = script,
            expression = buildBiliPaiJsPreviewExpression(),
            allowNetwork = false,
            allowStorage = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
        val manifest = json.decodeFromString(BiliPaiJsPluginManifest.serializer(), payload)
        validateBiliPaiJsPluginManifest(manifest)?.let { error ->
            throw IllegalArgumentException(error)
        }
        manifest
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    }
=======
    }.onFailure { if (it is CancellationException) throw it }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    }.onFailure { if (it is CancellationException) throw it }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }.onFailure { if (it is CancellationException) throw it }

    private suspend fun <T> loadForAccount(
        installed: InstalledBiliPaiJsPlugin,
        load: suspend (String, String, () -> Boolean) -> T,
    ): Result<T> = withContext(Dispatchers.IO) {
        runCatching {
            if (PluginSafety.isPaused(appContext)) throw PluginsPaused()
            val generation = PluginSafety.generation
            val identity = TokenManager.accountIdentity.value
            val scope = videoMetadataAccountScope()
            check(store.readInstalled(installed.manifest.id) == installed) { "插件授权已变更，请重新打开" }
            val prefix = "$scope/${identity.generation}/${installed.activationId}/${installed.installedAtMillis}/${installed.sourceSha256}/"
            fun valid() = identity == TokenManager.accountIdentity.value && scope == videoMetadataAccountScope() &&
                generation == PluginSafety.generation && store.readInstalled(installed.manifest.id) == installed
            val result = load(prefix, identity.mid?.toString() ?: "guest", ::valid)
            check(valid()) { "插件会话已变化，请重新打开" }
            result
        }
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    suspend fun loadModuleItems(
        installed: InstalledBiliPaiJsPlugin,
        module: BiliPaiJsModule,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        paramsJson: String = "{}"
    ): Result<List<BiliPaiJsMediaItem>> = runCatching {
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        paramsJson: String = "{}",
        dryRun: Boolean = false,
    ): Result<List<BiliPaiJsMediaItem>> = loadForAccount(installed) { cacheScope, owner, valid ->
        if (dryRun) {
            val script = store.readScript(installed).getOrThrow()
            return@loadForAccount decodeMediaItems(runScriptInQuickJs(
                pluginId = installed.manifest.id, owner = owner, valid = valid, script = script,
                expression = buildBiliPaiJsModuleExpression(module.functionName, paramsJson),
                allowNetwork = false, allowStorage = false,
            ))
        }
        check(installed.enabled) { "插件已停用" }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val normalizedParams = paramsJson.ifBlank { "{}" }
        val moduleId = module.id.ifBlank { module.functionName }
        moduleCache.read(
            pluginId = installed.manifest.id,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            moduleId = moduleId,
            paramsJson = normalizedParams,
            cacheDurationSeconds = module.cacheDuration
        )?.let { cachedPayload ->
            return@runCatching decodeMediaItems(cachedPayload)
        }
        val script = File(installed.scriptPath).readText(Charsets.UTF_8)
        val expression = buildBiliPaiJsModuleExpression(
            functionName = module.functionName,
            paramsJson = normalizedParams
        )
        val payload = runScript(
            pluginId = installed.manifest.id,
            script = script,
            expression = expression
        )
        moduleCache.write(
            pluginId = installed.manifest.id,
            moduleId = moduleId,
            paramsJson = normalizedParams,
            cacheDurationSeconds = module.cacheDuration,
            payload = payload
        )
        decodeMediaItems(payload)
<<<<<<< HEAD
<<<<<<< HEAD
    }
=======
    }.onFailure { if (it is CancellationException) throw it }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    }.onFailure { if (it is CancellationException) throw it }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527

    fun clearPluginCache(pluginId: String) {
        moduleCache.clearPlugin(pluginId)
    }

    /**
     * 调用插件的详情函数（manifest.detailFunctionName），参数为 `{"link": ...}`，
     * 结果按 manifest.detailCacheDuration 缓存（moduleId 固定为 `__detail__`）。
     */
    suspend fun loadDetailItems(
        installed: InstalledBiliPaiJsPlugin,
        link: String
    ): Result<List<BiliPaiJsMediaItem>> = runCatching {
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            moduleId = cacheScope + moduleId,
            paramsJson = normalizedParams,
            cacheDurationSeconds = module.cacheDuration,
        )?.let { cachedPayload ->
            return@loadForAccount decodeMediaItems(cachedPayload)
        }
        val script = store.readScript(installed).getOrThrow()
        val expression = buildBiliPaiJsModuleExpression(
            functionName = module.functionName,
            paramsJson = normalizedParams,
        )
        val payload = runScriptInQuickJs(
            pluginId = installed.manifest.id,
            owner = owner,
            valid = valid,
            script = script,
            expression = expression,
            allowNetwork = PluginCapability.NETWORK in installed.grantedCapabilities,
            allowStorage = PluginCapability.PLUGIN_STORAGE in installed.grantedCapabilities,
        )
        check(valid()) { "插件会话已变化，请重新打开" }
        moduleCache.write(
            pluginId = installed.manifest.id,
            moduleId = cacheScope + moduleId,
            paramsJson = normalizedParams,
            cacheDurationSeconds = module.cacheDuration,
            payload = payload,
        )
        decodeMediaItems(payload)
    }.onFailure { if (it is CancellationException) throw it }

    fun clearPluginCache(pluginId: String) {
        require(pluginId.isNotBlank() && pluginId.safeStorageName() == pluginId)
        moduleCache.clearPlugin(pluginId)
    }

    internal fun clearRemovedPlugin(pluginId: String) {
        clearPluginCache(pluginId)
        File(storageRoot, pluginId).takeIf { dir -> dir.listFiles()?.all { it.isFile } == true }?.deleteRecursively()
        storageRoot.listFiles().orEmpty().filter { it.isDirectory }.forEach { owner ->
            owner.listFiles().orEmpty().filter { it.isDirectory }.forEach { version ->
                File(version, pluginId).deleteRecursively()
            }
        }
    }

    suspend fun loadDetailItems(
        installed: InstalledBiliPaiJsPlugin,
        link: String,
    ): Result<List<BiliPaiJsMediaItem>> = loadForAccount(installed) { cacheScope, owner, valid ->
        check(installed.enabled) { "插件已停用" }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val functionName = installed.manifest.detailFunctionName
        if (functionName.isBlank()) {
            throw IllegalArgumentException(localizedString(R.string.w17_js_no_detail_fn, "插件未声明详情函数（detailFunctionName）"))
        }
        val cacheKey = """{"link":${Json.encodeToString(link)}}"""
        moduleCache.read(
            pluginId = installed.manifest.id,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            moduleId = DETAIL_CACHE_MODULE_ID,
            paramsJson = cacheKey,
            cacheDurationSeconds = installed.manifest.detailCacheDuration
        )?.let { cachedPayload ->
            return@runCatching decodeMediaItems(cachedPayload)
        }
        val script = File(installed.scriptPath).readText(Charsets.UTF_8)
        val expression = buildBiliPaiJsModuleExpression(
            functionName = functionName,
            paramsJson = cacheKey
        )
        val payload = runScript(
            pluginId = installed.manifest.id,
            script = script,
            expression = expression
        )
        moduleCache.write(
            pluginId = installed.manifest.id,
            moduleId = DETAIL_CACHE_MODULE_ID,
            paramsJson = cacheKey,
            cacheDurationSeconds = installed.manifest.detailCacheDuration,
            payload = payload
        )
        decodeMediaItems(payload)
<<<<<<< HEAD
<<<<<<< HEAD
    }
=======
    }.onFailure { if (it is CancellationException) throw it }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    }.onFailure { if (it is CancellationException) throw it }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527

    private fun decodeMediaItems(payload: String): List<BiliPaiJsMediaItem> {
        return json.decodeFromString(ListSerializer(BiliPaiJsMediaItem.serializer()), payload)
    }

    /**
     * 调用插件的弹幕函数（manifest.danmakuFunctionName），参数为 `{"title": ...}`。
     * 仅在插件被授予 [com.android.purebilibili.plugin.sdk.PluginCapability.DANMAKU_STREAM]
     * 时可用；结果按 manifest.danmakuCacheDuration 缓存（moduleId 固定为 `__danmaku__`）。
     */
    suspend fun loadDanmuComments(
        installed: InstalledBiliPaiJsPlugin,
        title: String
    ): Result<List<BiliPaiJsDanmuComment>> = runCatching {
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            moduleId = cacheScope + DETAIL_CACHE_MODULE_ID,
            paramsJson = cacheKey,
            cacheDurationSeconds = installed.manifest.detailCacheDuration,
        )?.let { cachedPayload ->
            return@loadForAccount decodeMediaItems(cachedPayload)
        }
        val script = store.readScript(installed).getOrThrow()
        val expression = buildBiliPaiJsModuleExpression(
            functionName = functionName,
            paramsJson = cacheKey,
        )
        val payload = runScriptInQuickJs(
            pluginId = installed.manifest.id,
            owner = owner,
            valid = valid,
            script = script,
            expression = expression,
            allowNetwork = PluginCapability.NETWORK in installed.grantedCapabilities,
            allowStorage = PluginCapability.PLUGIN_STORAGE in installed.grantedCapabilities,
        )
        check(valid()) { "插件会话已变化，请重新打开" }
        moduleCache.write(
            pluginId = installed.manifest.id,
            moduleId = cacheScope + DETAIL_CACHE_MODULE_ID,
            paramsJson = cacheKey,
            cacheDurationSeconds = installed.manifest.detailCacheDuration,
            payload = payload,
        )
        decodeMediaItems(payload)
    }.onFailure { if (it is CancellationException) throw it }

    suspend fun loadDanmuComments(
        installed: InstalledBiliPaiJsPlugin,
        title: String,
    ): Result<List<BiliPaiJsDanmuComment>> = loadForAccount(installed) { cacheScope, owner, valid ->
        check(installed.enabled) { "插件已停用" }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val functionName = installed.manifest.danmakuFunctionName
        if (functionName.isBlank()) {
            throw IllegalArgumentException(localizedString(R.string.w17_js_no_dm_fn, "插件未声明弹幕函数（danmakuFunctionName）"))
        }
        if (PluginCapability.DANMAKU_STREAM !in installed.grantedCapabilities) {
            throw SecurityException(localizedString(R.string.w17_js_no_dm_perm, "插件未获得 DANMAKU_STREAM 弹幕流权限"))
        }
        val cacheKey = """{"title":${Json.encodeToString(title)}}"""
        moduleCache.read(
            pluginId = installed.manifest.id,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            moduleId = DANMAKU_CACHE_MODULE_ID,
            paramsJson = cacheKey,
            cacheDurationSeconds = installed.manifest.danmakuCacheDuration
        )?.let { cachedPayload ->
            return@runCatching decodeDanmuComments(cachedPayload)
        }
        val script = File(installed.scriptPath).readText(Charsets.UTF_8)
        val expression = buildBiliPaiJsModuleExpression(
            functionName = functionName,
            paramsJson = cacheKey
        )
        val payload = runScript(
            pluginId = installed.manifest.id,
            script = script,
            expression = expression
        )
        moduleCache.write(
            pluginId = installed.manifest.id,
            moduleId = DANMAKU_CACHE_MODULE_ID,
            paramsJson = cacheKey,
            cacheDurationSeconds = installed.manifest.danmakuCacheDuration,
            payload = payload
        )
        decodeDanmuComments(payload)
<<<<<<< HEAD
<<<<<<< HEAD
    }
=======
    }.onFailure { if (it is CancellationException) throw it }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    }.onFailure { if (it is CancellationException) throw it }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527

    private fun decodeDanmuComments(payload: String): List<BiliPaiJsDanmuComment> {
        return json.decodeFromString(ListSerializer(BiliPaiJsDanmuComment.serializer()), payload)
    }

    private companion object {
        const val DETAIL_CACHE_MODULE_ID = "__detail__"
        const val DANMAKU_CACHE_MODULE_ID = "__danmaku__"
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527

        // 独立无 Cookie 客户端：不携带主账号 Cookie / B 站默认请求头，并统一走应用代理与连接池回收。
        val isolatedHttpClient: OkHttpClient by lazy {
            OkHttpClient.Builder()
                .cookieJar(CookieJar.NO_COOKIES)
                .dns(buildAppDns())
                .proxySelector(NetworkModule.buildAppProxySelector())
                .protocols(NetworkModule.resolveSharedNetworkProtocols())
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(25, TimeUnit.SECONDS)
                .build()
                .also { NetworkModule.registerIdleConnectionPool(it.connectionPool) }
        }
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
    }

    private suspend fun runScript(
        pluginId: String,
        script: String,
        expression: String
    ): String = try {
        WebSandboxClient.runJsPlugin(
            context = appContext,
            pluginId = pluginId,
            storageRootPath = storageRoot.absolutePath,
            script = script,
            expression = expression,
            timeoutMs = timeoutMillis,
        )
    } catch (_: kotlinx.coroutines.TimeoutCancellationException) {
        currentCoroutineContext().ensureActive()
        throw IllegalStateException(
            localizedString(R.string.w17_js_exec_timeout_fmt, "执行超时（${timeoutMillis / 1000} 秒）：数据源未在时限内返回，请检查网络或数据源地址是否可达", timeoutMillis / 1000)
        )
    }

    @SuppressLint("SetJavaScriptEnabled")
    internal suspend fun runScriptLocally(
        pluginId: String,
        script: String,
        expression: String
    ): String = try {
        withTimeout(timeoutMillis) {
            val storageBridge = withContext(Dispatchers.IO) {
                StorageBridge.load(File(storageRoot, pluginId))
            }
            withContext(Dispatchers.Main.immediate) {
                val callId = UUID.randomUUID().toString()
                val result = CompletableDeferred<String>()
                val webView = WebView(appContext)
                val callbacks = CallbackBridge(result)
                val httpBridge = HttpBridge()
                var rendererGone = false
                WebViewProcessTimerBudget.activate(callId, webView)
                try {
                    webView.settings.javaScriptEnabled = true
                    webView.settings.domStorageEnabled = false
                    webView.settings.allowFileAccess = false
                    webView.settings.allowContentAccess = false
                    webView.settings.databaseEnabled = false
                    webView.settings.setGeolocationEnabled(false)
                    webView.addJavascriptInterface(callbacks, "BiliPaiNative")
                    webView.addJavascriptInterface(httpBridge, "BiliPaiHttpNative")
                    webView.addJavascriptInterface(storageBridge, "BiliPaiStorageNative")
                    webView.addJavascriptInterface(LogBridge(pluginId), "BiliPaiLogNative")
                    webView.webViewClient = object : WebViewClient() {
                        override fun onPageFinished(view: WebView, url: String?) {
                            view.evaluateJavascript(buildExecutionScript(callId, script, expression), null)
                        }

                        override fun onRenderProcessGone(view: WebView, detail: RenderProcessGoneDetail): Boolean {
                            rendererGone = true
                            WebViewProcessTimerBudget.discard(callId)
                            result.completeExceptionally(IllegalStateException("Plugin WebView renderer exited"))
                            return true
                        }
                    }
                    webView.loadDataWithBaseURL(
                        "https://plugins.bilipai.local/",
                        "<!doctype html><html><head><meta charset=\"utf-8\"></head><body></body></html>",
                        "text/html",
                        "UTF-8",
                        null
                    )
                    result.await()
                } finally {
                    WebViewProcessTimerBudget.deactivate(callId)
                    httpBridge.cancel()
                    if (!rendererGone) {
                        webView.stopLoading()
                        webView.removeJavascriptInterface("BiliPaiNative")
                        webView.removeJavascriptInterface("BiliPaiHttpNative")
                        webView.removeJavascriptInterface("BiliPaiStorageNative")
                        webView.removeJavascriptInterface("BiliPaiLogNative")
                    }
                    webView.destroy()
                }
            }
        }
    } catch (_: kotlinx.coroutines.TimeoutCancellationException) {
        currentCoroutineContext().ensureActive()
        throw IllegalStateException(
            localizedString(R.string.w17_js_exec_timeout_fmt, "执行超时（${timeoutMillis / 1000} 秒）：数据源未在时限内返回，请检查网络或数据源地址是否可达", timeoutMillis / 1000)
        )
    }

    private fun buildExecutionScript(
        callId: String,
        script: String,
        expression: String
    ): String = buildBiliPaiJsExecutionScript(callId, script, expression)

    private inner class CallbackBridge(
        private val result: CompletableDeferred<String>
    ) {
        @JavascriptInterface
        fun resolve(callId: String, payload: String) {
            result.complete(payload)
        }

        @JavascriptInterface
        fun reject(callId: String, message: String) {
            result.completeExceptionally(IllegalStateException(message.ifBlank { localizedString(R.string.w17_js_exec_fail, "JS 插件执行失败") }))
        }
    }

    private inner class HttpBridge {
        private val calls = SandboxHttpCalls()

        fun cancel() = calls.cancel()

        @JavascriptInterface
        fun get(url: String, headersJson: String): String {
<<<<<<< HEAD
<<<<<<< HEAD
=======
            validateJsPluginHttpUrl(url)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            validateJsPluginHttpUrl(url)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
            val request = Request.Builder()
                .url(url)
                .headers(parseHeaders(headersJson))
                .apply { defaultUserAgentIfMissing(this) }
                .get()
                .build()
            return executeRequest(request)
        }

        @JavascriptInterface
        fun post(url: String, body: String, headersJson: String): String {
<<<<<<< HEAD
<<<<<<< HEAD
=======
            validateJsPluginHttpUrl(url)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            validateJsPluginHttpUrl(url)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
            val requestBody = body.toRequestBody("application/json; charset=utf-8".toMediaTypeOrNull())
            val request = Request.Builder()
                .url(url)
                .headers(parseHeaders(headersJson))
                .apply { defaultUserAgentIfMissing(this) }
                .post(requestBody)
                .build()
            return executeRequest(request)
        }

<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
        private fun validateJsPluginHttpUrl(rawUrl: String) {
            val parsed = rawUrl.toHttpUrlOrNull()
                ?: throw SecurityException("JS 插件仅允许访问合法的 HTTP/HTTPS 地址")
            if (parsed.scheme != "http" && parsed.scheme != "https") {
                throw SecurityException("JS 插件仅允许 HTTP/HTTPS 协议: ${parsed.scheme}")
            }
            val host = parsed.host.lowercase()
            if (isBlockedPluginHost(host)) {
                throw SecurityException("JS 插件禁止访问本机或内网地址: $host")
            }
        }

        private fun isBlockedPluginHost(host: String): Boolean {
            if (host == "localhost" || host.endsWith(".localhost") || host.endsWith(".local")) return true
            if (host.contains(':')) {
                val normalized = host.removePrefix("[").removeSuffix("]")
                if (normalized == "::1" ||
                    normalized == "::" ||
                    normalized == "0:0:0:0:0:0:0:1" ||
                    normalized.startsWith("fe80:") ||
                    normalized.startsWith("fc") ||
                    normalized.startsWith("fd")
                ) {
                    return true
                }
            }
            val octets = host.split('.')
            if (octets.size == 4 && octets.all { it.toIntOrNull() in 0..255 }) {
                val a = octets[0].toInt()
                val b = octets[1].toInt()
                return a == 0 ||
                    a == 10 ||
                    a == 127 ||
                    (a == 169 && b == 254) ||
                    (a == 172 && b in 16..31) ||
                    (a == 192 && b == 168)
            }
            return false
        }

<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
        private fun defaultUserAgentIfMissing(builder: Request.Builder) {
            if (builder.build().header("User-Agent") == null) {
                builder.header("User-Agent", "BiliPai JS Plugin")
            }
        }

        private fun executeRequest(request: Request): String =
<<<<<<< HEAD
<<<<<<< HEAD
            calls.execute(NetworkModule.okHttpClient.newCall(request)) { response ->
=======
            calls.execute(isolatedHttpClient.newCall(request)) { response ->
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            calls.execute(isolatedHttpClient.newCall(request)) { response ->
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
                json.encodeToString(
                    HttpResponse.serializer(),
                    HttpResponse(
                        code = response.code,
                        body = response.body.string(),
                        headers = response.headers.toMap()
                    )
                )
            }

        private fun parseHeaders(headersJson: String): okhttp3.Headers {
            val map = runCatching {
                json.decodeFromString<Map<String, String>>(headersJson)
            }.getOrDefault(emptyMap())
            return okhttp3.Headers.Builder().apply {
                map.forEach { (name, value) ->
                    if (name.isNotBlank()) add(name, value)
                }
            }.build()
        }
    }

    private class StorageBridge private constructor(
        private val storageDir: File,
        private val values: ConcurrentHashMap<String, String>,
    ) {
        companion object {
            fun load(storageDir: File): StorageBridge {
                val loaded = ConcurrentHashMap<String, String>()
                storageDir.mkdirs()
                storageDir.listFiles { file -> file.isFile }?.forEach { file ->
                    loaded[file.name] = file.readText(Charsets.UTF_8)
                }
                return StorageBridge(storageDir, loaded)
            }
        }

        @JavascriptInterface
        fun get(key: String): String? = values[key]

        @JavascriptInterface
        fun set(key: String, value: String) {
            if (key.isBlank()) return
            values[key] = value
            File(storageDir, key.safeStorageName()).writeText(value, Charsets.UTF_8)
        }

        @JavascriptInterface
        fun remove(key: String) {
            values.remove(key)
            File(storageDir, key.safeStorageName()).delete()
        }
    }

    private class LogBridge(
        private val pluginId: String
    ) {
        @JavascriptInterface
        fun write(message: String) {
            Log.d("BiliPaiJsPlugin", "[$pluginId] $message")
        }
    }

    @kotlinx.serialization.Serializable
    private data class HttpResponse(
        val code: Int,
        val body: String,
        val headers: Map<String, String>
    )
}

private fun String.safeStorageName(): String {
    return replace(Regex("[^A-Za-z0-9_.-]"), "_").take(96)
}
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            moduleId = cacheScope + DANMAKU_CACHE_MODULE_ID,
            paramsJson = cacheKey,
            cacheDurationSeconds = installed.manifest.danmakuCacheDuration,
        )?.let { cachedPayload ->
            return@loadForAccount decodeDanmuComments(cachedPayload)
        }
        val script = store.readScript(installed).getOrThrow()
        val expression = buildBiliPaiJsModuleExpression(
            functionName = functionName,
            paramsJson = cacheKey,
        )
        val payload = runScriptInQuickJs(
            pluginId = installed.manifest.id,
            owner = owner,
            valid = valid,
            script = script,
            expression = expression,
            allowNetwork = PluginCapability.NETWORK in installed.grantedCapabilities,
            allowStorage = PluginCapability.PLUGIN_STORAGE in installed.grantedCapabilities,
        )
        check(valid()) { "插件会话已变化，请重新打开" }
        moduleCache.write(
            pluginId = installed.manifest.id,
            moduleId = cacheScope + DANMAKU_CACHE_MODULE_ID,
            paramsJson = cacheKey,
            cacheDurationSeconds = installed.manifest.danmakuCacheDuration,
            payload = payload,
        )
        decodeDanmuComments(payload)
    }.onFailure { if (it is CancellationException) throw it }

    private suspend fun runScriptInQuickJs(
        pluginId: String,
        owner: String = "preview",
        valid: () -> Boolean = { true },
        script: String,
        expression: String,
        allowNetwork: Boolean,
        allowStorage: Boolean,
    ): String = WebSandboxClient.runJsPlugin(
        context = appContext,
        valid = valid,
        pluginId = pluginId,
        storageRootPath = File(storageRoot, "$owner/${BpxOfflineCodec.sha256Hex(script.toByteArray())}").absolutePath,
        script = script,
        expression = expression,
        timeoutMs = timeoutMillis,
        allowNetwork = allowNetwork,
        allowStorage = allowStorage,
    )

    internal suspend fun runScriptLocally(
        pluginId: String,
        script: String,
        expression: String,
        allowNetwork: Boolean,
        allowStorage: Boolean,
    ): String {
        val calls = SandboxHttpCalls()
        val htmlSession = BpxHtmlSession()
        val storageDir = File(storageRoot, pluginId.safeStorageName())
        val quickJs = QuickJs.create(jobDispatcher = Dispatchers.Default).apply {
            memoryLimit = 24L * 1024L * 1024L
            maxStackSize = 1024L * 1024L
            evaluationTimeoutMillis = timeoutMillis.coerceAtLeast(1_000L)
        }
        val cancellation = Job(currentCoroutineContext().job)
        cancellation.invokeOnCompletion { calls.cancel() }
        try {
            quickJs.define("__LegacyHost") {
                function("httpGet") { args ->
                    if (!allowNetwork) throw SecurityException("插件未授予 NETWORK 联网权限")
                    val url = args.getOrNull(0)?.toString().orEmpty()
                    val headersJson = args.getOrNull(1)?.toString().orEmpty()
                    executeHttpGet(url, headersJson, calls)
                }
                function("httpPost") { args ->
                    if (!allowNetwork) throw SecurityException("插件未授予 NETWORK 联网权限")
                    val url = args.getOrNull(0)?.toString().orEmpty()
                    val body = args.getOrNull(1)?.toString().orEmpty()
                    val headersJson = args.getOrNull(2)?.toString().orEmpty()
                    executeHttpPost(url, body, headersJson, calls)
                }
                bindHtmlFunctions(
                    htmlSession = htmlSession,
                    prefix = "dom",
                    fragmentSuffix = "Frag",
                    defaultLimit = 200,
                )
                function("storageGet") { args ->
                    if (!allowStorage) throw SecurityException("插件未授予 PLUGIN_STORAGE 存储权限")
                    val key = args.getOrNull(0)?.toString().orEmpty()
                    if (key.isBlank()) return@function null
                    val f = File(storageDir, key.safeStorageName())
                    if (f.isFile) runCatching { f.readText(Charsets.UTF_8) }.getOrNull() else null
                }
                function("storageSet") { args ->
                    if (!allowStorage) throw SecurityException("插件未授予 PLUGIN_STORAGE 存储权限")
                    val key = args.getOrNull(0)?.toString().orEmpty()
                    val value = args.getOrNull(1)?.toString().orEmpty()
                    if (key.isBlank()) return@function Unit
                    require(value.toByteArray(Charsets.UTF_8).size <= 64 * 1024) { "存储值超过 64 KiB 上限" }
                    storageDir.mkdirs()
                    File(storageDir, key.safeStorageName()).writeText(value, Charsets.UTF_8)
                    Unit
                }
                function("storageRemove") { args ->
                    if (!allowStorage) throw SecurityException("插件未授予 PLUGIN_STORAGE 存储权限")
                    val key = args.getOrNull(0)?.toString().orEmpty()
                    if (key.isNotBlank()) File(storageDir, key.safeStorageName()).delete()
                    Unit
                }
                function("log") { args ->
                    val msg = args.getOrNull(0)?.toString().orEmpty()
                    SandboxHostBase.appendLog(pluginId, "legacy.js", BpxLogLevel.INFO, msg)
                    Unit
                }
            }

            val harness = buildBiliPaiJsQuickJsHarness(script, expression)
            return withTimeout(timeoutMillis) {
                quickJs.evaluate<String?>(
                    code = harness,
                    filename = "$pluginId.bilipai.js",
                    asModule = false,
                ) ?: "null"
            }
        } catch (_: TimeoutCancellationException) {
            quickJs.interruptEvaluation()
            currentCoroutineContext().ensureActive()
            throw IllegalStateException(
                localizedString(
                    R.string.w17_js_exec_timeout_fmt,
                    "执行超时（${timeoutMillis / 1000} 秒）：数据源未在时限内返回，请检查网络或数据源地址是否可达",
                    timeoutMillis / 1000,
                )
            )
        } catch (_: QuickJsInterruptedException) {
            throw IllegalStateException(
                localizedString(
                    R.string.w17_js_exec_timeout_fmt,
                    "执行超时（${timeoutMillis / 1000} 秒）：数据源未在时限内返回，请检查网络或数据源地址是否可达",
                    timeoutMillis / 1000,
                )
            )
        } catch (cancelled: CancellationException) {
            quickJs.interruptEvaluation()
            throw cancelled
        } catch (err: QuickJsException) {
            throw IllegalStateException(err.message?.ifBlank { null } ?: localizedString(R.string.w17_js_exec_fail, "JS 插件执行失败"), err)
        } finally {
            cancellation.complete()
            calls.cancel()
            htmlSession.close()
            quickJs.close()
        }
    }

    private fun executeHttpGet(url: String, headersJson: String, calls: SandboxHttpCalls): String {
        validatePublicHttpUrl(url)
        val req = Request.Builder()
            .url(url.trim())
            .headers(parseHeaders(headersJson))
            .get()
            .build()
        return executeOkHttp(req, calls)
    }

    private fun executeHttpPost(url: String, body: String, headersJson: String, calls: SandboxHttpCalls): String {
        validatePublicHttpUrl(url)
        val headers = parseHeaders(headersJson)
        val contentType = headers["Content-Type"] ?: "application/json; charset=utf-8"
        val req = Request.Builder()
            .url(url.trim())
            .headers(headers)
            .post(body.toRequestBody(contentType.toMediaTypeOrNull()))
            .build()
        return executeOkHttp(req, calls)
    }

    private fun executeOkHttp(request: Request, calls: SandboxHttpCalls): String {
        return try {
            calls.execute(SandboxHostBase.sharedHttpClient.newCall(request)) { response ->
                json.encodeToString(
                    HttpResponse(
                        code = response.code,
                        body = SandboxHostBase.readBoundedUtf8(response.body.source(), 4 * 1024 * 1024, "响应超过 4 MiB"),
                        headers = response.headers.toMap(),
                    )
                )
            }
        } catch (err: IOException) {
            throw SandboxHostBase.wrapNetworkFailure(err)
        }
    }

    private fun validatePublicHttpUrl(rawUrl: String) {
        val parsed = rawUrl.trim().toHttpUrlOrNull()
            ?: throw SecurityException("JS 插件仅允许访问合法的 HTTP/HTTPS 地址")
        if (parsed.scheme != "http" && parsed.scheme != "https") {
            throw SecurityException("JS 插件仅允许 HTTP/HTTPS 协议: ${parsed.scheme}")
        }
        val host = parsed.host.lowercase()
        if (BpxNetworkGuard.isBlockedHostName(host)) {
            throw SecurityException("JS 插件禁止访问本机或内网地址: $host")
        }
    }

    private fun parseHeaders(headersJson: String): Headers =
        SandboxHostBase.buildHeaders(SandboxHostBase.parseHeadersMap(json, headersJson), DEFAULT_USER_AGENT)

    private fun decodeMediaItems(payload: String): List<BiliPaiJsMediaItem> =
        json.decodeFromString(ListSerializer(BiliPaiJsMediaItem.serializer()), payload)

    private fun decodeDanmuComments(payload: String): List<BiliPaiJsDanmuComment> =
        json.decodeFromString(ListSerializer(BiliPaiJsDanmuComment.serializer()), payload)

    @Serializable
    private data class HttpResponse(
        val code: Int,
        val body: String,
        val headers: Map<String, String>,
    )

    private companion object {
        const val DETAIL_CACHE_MODULE_ID = "__detail__"
        const val DANMAKU_CACHE_MODULE_ID = "__danmaku__"
        const val DEFAULT_USER_AGENT = "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 BiliPai/QuickJS"
    }
}

private fun String.safeStorageName(): String =
    replace(Regex("[^A-Za-z0-9_.-]"), "_").take(96).also { require(it != "." && it != "..") }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

internal fun buildBiliPaiJsPreviewExpression(): String {
    return """
        const plugin = window.BiliPaiPlugin || globalThis.BiliPaiPlugin;
        if (!plugin) {
          throw new Error('未找到 BiliPaiPlugin，请使用 BiliPai 原生 JS 插件格式');
        }
        return plugin;
    """.trimIndent()
}

internal fun buildBiliPaiJsModuleExpression(
    functionName: String,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    paramsJson: String
=======
    paramsJson: String,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    paramsJson: String,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    paramsJson: String,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    paramsJson: String,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    paramsJson: String,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
): String {
    return """
        const plugin = window.BiliPaiPlugin || globalThis.BiliPaiPlugin || {};
        const functionName = ${Json.encodeToString(functionName)};
        const fn = plugin[functionName] || window[functionName] || globalThis[functionName];
        if (typeof fn !== 'function') {
          throw new Error('未找到模块函数: ' + functionName);
        }
        return fn(${paramsJson.ifBlank { "{}" }});
    """.trimIndent()
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal fun buildBiliPaiJsExecutionScript(
    callId: String,
    pluginScript: String,
    expression: String
): String {
    return """
        (function() {
          const callId = ${Json.encodeToString(callId)};
          function biliPaiWrapDomNode(node) {
            if (!node) return null;
            return {
              node: node,
              get tagName() { return node.tagName ? String(node.tagName).toLowerCase() : ''; },
              get text() { return String(node.textContent == null ? '' : node.textContent).trim(); },
              get html() { return String(node.innerHTML == null ? '' : node.innerHTML); },
              attr: function(name) { return node.getAttribute ? node.getAttribute(String(name)) : null; },
              select: function(selector) { return biliPaiWrapDomAll(node.querySelectorAll(String(selector))); },
              selectOne: function(selector) { return biliPaiWrapDomNode(node.querySelector(String(selector))); }
            };
          }
          function biliPaiWrapDomAll(nodeList) {
            var wrapped = [];
            for (var i = 0; i < nodeList.length; i++) {
              wrapped.push(biliPaiWrapDomNode(nodeList[i]));
            }
            return wrapped;
          }
          window.BiliPai = {
            http: {
              get: function(url, headers) {
                return JSON.parse(BiliPaiHttpNative.get(String(url), JSON.stringify(headers || {})));
              },
              post: function(url, body, headers) {
                return JSON.parse(BiliPaiHttpNative.post(String(url), String(body || ''), JSON.stringify(headers || {})));
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
internal fun buildBiliPaiJsQuickJsHarness(
    pluginScript: String,
    expression: String,
): String {
    return """
        await (async function() {
          globalThis.window = globalThis;
          function __wrapDomNode(raw) {
            if (!raw) return null;
            return {
              tagName: raw.tagName || '',
              text: raw.text || '',
              html: raw.html || '',
              attr: function(name) {
                const k = String(name || '');
                return (raw.attrs && Object.prototype.hasOwnProperty.call(raw.attrs, k)) ? raw.attrs[k] : null;
              },
              select: function(selector) {
                const list = JSON.parse(__LegacyHost.domSelectFrag(raw.html || '', String(selector || '')));
                return Array.isArray(list) ? list.map(__wrapDomNode) : [];
              },
              selectOne: function(selector) {
                const one = JSON.parse(__LegacyHost.domSelectOneFrag(raw.html || '', String(selector || '')));
                return __wrapDomNode(one);
              }
            };
          }
          globalThis.BiliPai = {
            http: {
              get: function(url, headers) {
                return JSON.parse(__LegacyHost.httpGet(String(url), JSON.stringify(headers || {})));
              },
              post: function(url, body, headers) {
                return JSON.parse(__LegacyHost.httpPost(String(url), String(body == null ? '' : body), JSON.stringify(headers || {})));
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
            },
            dom: {
              parse: function(html) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                var parsed = new DOMParser().parseFromString(String(html == null ? '' : html), 'text/html');
                var root = biliPaiWrapDomNode(parsed);
                root.title = String(parsed.title == null ? '' : parsed.title);
                root.body = biliPaiWrapDomNode(parsed.body);
                return root;
              }
            },
            storage: {
              get: function(key) { return BiliPaiStorageNative.get(String(key)); },
              set: function(key, value) { BiliPaiStorageNative.set(String(key), String(value)); },
              remove: function(key) { BiliPaiStorageNative.remove(String(key)); }
            },
            log: function(message) { BiliPaiLogNative.write(String(message)); }
          };
          globalThis.BiliPai = window.BiliPai;
          const finish = function(value) {
            BiliPaiNative.resolve(callId, JSON.stringify(value == null ? null : value));
          };
          const fail = function(error) {
            const message = error && error.message ? error.message : String(error);
            BiliPaiNative.reject(callId, message);
          };
          try {
            $pluginScript
            const value = (function() {
              $expression
            })();
            Promise.resolve(value).then(finish).catch(fail);
          } catch (error) {
            fail(error);
          }
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                const meta = JSON.parse(__LegacyHost.domParse(String(html == null ? '' : html)));
                const docId = meta.docId;
                const docWrapper = {
                  title: meta.title || '',
                  text: meta.text || '',
                  html: String(html == null ? '' : html),
                  select: function(selector) {
                    const list = JSON.parse(__LegacyHost.domSelect(docId, String(selector || '')));
                    return Array.isArray(list) ? list.map(__wrapDomNode) : [];
                  },
                  selectOne: function(selector) {
                    const one = JSON.parse(__LegacyHost.domSelectOne(docId, String(selector || '')));
                    return __wrapDomNode(one);
                  }
                };
                docWrapper.body = docWrapper.selectOne('body') || docWrapper;
                return docWrapper;
              }
            },
            storage: {
              get: function(key) { return __LegacyHost.storageGet(String(key || '')); },
              set: function(key, value) { __LegacyHost.storageSet(String(key || ''), String(value == null ? '' : value)); },
              remove: function(key) { __LegacyHost.storageRemove(String(key || '')); }
            },
            log: function(message) { __LegacyHost.log(String(message == null ? '' : message)); }
          };
          globalThis.window.BiliPai = globalThis.BiliPai;
          $pluginScript
          const __value = (function() {
            $expression
          })();
          const __resolved = await Promise.resolve(__value);
          return JSON.stringify(__resolved == null ? null : __resolved);
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        })();
    """.trimIndent()
}
