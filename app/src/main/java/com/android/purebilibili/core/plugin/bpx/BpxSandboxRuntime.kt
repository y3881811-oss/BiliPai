package com.android.purebilibili.core.plugin.bpx

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import android.annotation.SuppressLint
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Base64
import android.webkit.JavascriptInterface
import android.webkit.RenderProcessGoneDetail
import android.webkit.WebView
import android.webkit.WebViewClient
import com.android.purebilibili.core.network.NetworkModule
import com.android.purebilibili.core.network.buildAppDns
import com.android.purebilibili.core.plugin.web.SandboxHttpCalls
import com.android.purebilibili.core.plugin.web.WebSandboxClient
import com.android.purebilibili.core.util.Logger
import com.android.purebilibili.feature.web.WebViewProcessTimerBudget
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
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
import com.android.purebilibili.core.plugin.web.PluginSafety
import com.android.purebilibili.core.plugin.web.PluginsPaused
import com.android.purebilibili.core.plugin.web.WebSandboxClient
import com.android.purebilibili.core.store.TokenManager
import com.android.purebilibili.core.util.localizedString
import com.android.purebilibili.data.repository.OnDemandRequestCache
import com.android.purebilibili.data.repository.recommendationAccountScope
import com.android.purebilibili.data.repository.videoMetadataAccountScope
import java.io.File
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlinx.serialization.builtins.ListSerializer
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
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import okhttp3.CookieJar
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.net.URI
import java.security.MessageDigest
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec
import com.android.purebilibili.R
import com.android.purebilibili.core.util.localizedString

/**
 * `.bpx` 隔离脚本运行时（Beta）：
 * 1. 严格使用 CookieJar.NO_COOKIES 独立网络栈，物理级阻断 B 站登录 SESSDATA / bili_jct 泄露；
 * 2. 精确校验 `manifest.permissions.networkDomains` 二级域名白名单；
 * 3. 原生桥接 `BiliPai.http.{get, post, streamSse}`、`BiliPai.crypto`、`BiliPai.storage` 与增量 `emit()`；
 * 4. 在 `:web` 进程复用驻留沙盒，由沙盒服务在空闲、解绑或内存压力时释放。
 */
object BpxSandboxRuntime {
    private const val TAG = "BpxSandbox"
    private val json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }
    private val mutex = Mutex()

    private val isolatedHttpClient by lazy {
        OkHttpClient.Builder()
            .cookieJar(CookieJar.NO_COOKIES)
            .dns(buildAppDns())
<<<<<<< HEAD
<<<<<<< HEAD
=======
            .proxySelector(NetworkModule.buildAppProxySelector())
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            .proxySelector(NetworkModule.buildAppProxySelector())
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
            .protocols(NetworkModule.resolveSharedNetworkProtocols())
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(25, TimeUnit.SECONDS)
            .build()
            .also { NetworkModule.registerIdleConnectionPool(it.connectionPool) }
    }

    private var warmWebView: WebView? = null
    private val mainHandler = Handler(Looper.getMainLooper())
    private val activeRuns = ConcurrentHashMap<String, ActiveRunContext>()

    private data class ActiveRunContext(
        val extensionId: String,
        val allowedDomains: Set<String>,
        val storageDir: File,
        val deferred: CompletableDeferred<String>,
        val onEmit: ((String) -> Unit)? = null,
        val httpCalls: SandboxHttpCalls = SandboxHttpCalls(),
    )

    @Serializable
    private data class SandboxHttpResponse(
        val status: Int,
        val body: String,
        val headers: Map<String, String> = emptyMap(),
    )

    internal fun releaseWarmSandboxLocally() {
        val view = warmWebView ?: return
        warmWebView = null
        destroySandbox(view)
    }

    private fun destroySandbox(view: WebView, rendererGone: Boolean = false) {
        if (!rendererGone) {
            view.stopLoading()
            view.removeJavascriptInterface("BpxNativeBridge")
        }
        view.destroy()
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/** The host owns grants, cache and lifecycle. Only the private service evaluates scripts. */
object BpxSandboxRuntime {
    internal const val HOME_LENS_TOTAL_BUDGET_MS = 5_000L
    internal const val PLAYER_TRACK_TOTAL_BUDGET_MS = 18_000L
    private val json = Json { ignoreUnknownKeys = true }
    private val cache = BpxSlotResultCache()
    private val revision = java.util.concurrent.atomic.AtomicLong()
    internal val trackRevision: Long get() = revision.get()
    private val requests = OnDemandRequestCache<String, String>(maxEntries = 32, maxAgeMs = 0L)

    internal suspend fun verifySyntax(context: Context, script: String) {
        WebSandboxClient.runBpx(
            context = context, extensionId = "preview", allowedDomains = emptySet(),
            storageDirPath = "", allowStorage = false, slot = "preview", verifyOnly = true,
            script = script, entryFunction = "", arg1Json = "{}", arg2Json = "{}",
            timeoutMs = 5_000L, onEmit = null,
        )
    }

    internal fun clearResults(extensionId: String) = cache.invalidateExtension(extensionId)

    fun invalidateCache(extensionId: String) {
        revision.incrementAndGet()
        cache.invalidateExtension(extensionId)
        requests.invalidateWhere { it.startsWith("$extensionId|") }
    }

    fun clearAllCaches() {
        revision.incrementAndGet()
        cache.clear()
        requests.clearCompleted()
    }

    private fun session(slot: String): String {
        val scope = if (slot == "home.lens") recommendationAccountScope() else videoMetadataAccountScope()
        return "$scope/${TokenManager.accountIdentity.value.generation}/${PluginSafety.generation}"
    }

    private fun current(record: InstalledBpxRecord, slot: String, expected: String) =
        !PluginSafety.paused.value && session(slot) == expected && BpxInstaller.isCurrent(record)

    private fun decodeSheet(record: InstalledBpxRecord, raw: String): BpxSheetDocument =
        json.decodeFromString(BpxSheetDocument.serializer(), raw).also { record.manifest.permissions.checkSheet(it) }

    private fun decodeAction(record: InstalledBpxRecord, raw: String): BpxActionMenuResult =
        json.decodeFromString(BpxActionMenuResult.serializer(), raw).also {
            record.manifest.permissions.checkAction(it)
            it.sheet?.let { sheet -> record.manifest.permissions.checkSheet(sheet) }
        }

    private fun validateOutput(record: InstalledBpxRecord, slot: String, raw: String) {
        when (slot) {
            "detail.companion" -> decodeSheet(record, raw)
            "action.menu" -> {
                val action = decodeAction(record, raw)
                require(!action.copyText.isNullOrBlank() || !action.toast.isNullOrBlank() ||
                    !action.openUri.isNullOrBlank() || !action.sheet?.blocks.isNullOrEmpty()) { "扩展未返回有效操作" }
            }
            "home.lens" -> json.decodeFromString(ListSerializer(BpxLensScoreItem.serializer()), raw)
            "community.craft" -> json.decodeFromString(BpxCommentCraftResult.serializer(), raw)
            "comment.composer" -> json.decodeFromString(BpxComposerTransformResult.serializer(), raw).also { res ->
                require(
                    res.replaceText != null ||
                        res.insertText != null ||
                        !res.toast.isNullOrBlank() ||
                        res.choices.isNotEmpty()
                ) {
                    "扩展未返回有效文本操作、候选结果或提示"
                }
                val allowedDomains = record.manifest.permissions.networkDomains
                    .map { it.lowercase().trim().trimEnd('.') }
                    .toSet()
                res.choices.forEach { choice ->
                    require(choice.label.isNotBlank()) { "候选结果缺少 label" }
                    choice.imageUrl?.takeIf { it.isNotBlank() }?.let { img ->
                        BpxNetworkGuard.validateUrl(img, allowedDomains)
                    }
                }
            }
            "player.track" -> json.decodeFromString(BpxPlayerTrackResult.serializer(), raw)
            "channel.feed" -> json.decodeFromString(BpxChannelFeedResult.serializer(), raw).also {
                record.manifest.permissions.checkFeedItems(it.items)
            }
            "search.source" -> json.decodeFromString(BpxSearchSourceResult.serializer(), raw).also {
                record.manifest.permissions.checkFeedItems(it.items)
            }
            "player.control" -> json.decodeFromString(BpxPlayerControlResult.serializer(), raw).also {
                BpxPlayerControlPolicy.sanitizeAndValidate(record.manifest.permissions, it, durationSec = 0L)
            }
            else -> error("不支持的脚本插槽")
        }
    }

    private suspend fun invoke(
        context: Context, record: InstalledBpxRecord, mount: BpxMount, input: JsonObject,
        dry: Boolean = false, entryOverride: String? = null, emit: ((String) -> Unit)? = null,
    ): Result<String> = withContext(Dispatchers.IO) {
        val slot = mount.slot
        val expected = session(slot)
        runCatching {
            if (PluginSafety.isPaused(context)) throw PluginsPaused()
            BpxCompatibility.requireSupported(record.manifest)
            check(record.format == "js" && (record.enabled || dry) && mount in record.manifest.mounts) { "扩展未启用或挂载已变化" }
            check(current(record, slot, expected)) { "扩展状态已变化" }
            if (slot == "action.menu") {
                val target = requireNotNull(BpxActionTarget.resolve(mount.target))
                require(input["target"] == JsonPrimitive(target.wire)) { "动作位置与授权不一致" }
            }
            val args = record.manifest.permissions.filterContext(input).toString()
            val ttl = if (dry) 0L else when (slot) {
                "home.lens", "channel.feed" -> 60_000L
                "search.source" -> 30_000L
                "community.craft" -> 120_000L
                "player.track" -> 300_000L
                else -> 0L
            }
            val result = if (ttl == 0L) {
                execute(context, record, mount, args, expected, dry, entryOverride, emit)
            } else {
                val key = listOf(record.manifest.id, record.sha256, record.activationId, record.installedAtMs, slot, mount.id,
                    entryOverride ?: mount.entry, expected, BpxSettingsPolicy.settingsFingerprint(record.settingValues),
                    BpxOfflineCodec.sha256Hex(args.toByteArray())).joinToString("|")
                cache.get(key) ?: requests.getOrLoad(key) {
                    cache.get(key) ?: execute(context, record, mount, args, expected, false, entryOverride, null).also {
                        if (current(record, slot, expected)) cache.put(record.manifest.id, key, it, ttl)
                    }
                }
            }
            check(current(record, slot, expected)) { "扩展会话已变化" }
            result
        }.onFailure { if (it is CancellationException) throw it }
    }

    private suspend fun execute(
        context: Context, record: InstalledBpxRecord, mount: BpxMount, args: String,
        expected: String, dry: Boolean, entryOverride: String?, emit: ((String) -> Unit)?,
    ): String {
        val id = record.manifest.id
        val slot = mount.slot
        val permissions = record.manifest.permissions
        val owner = if (slot == "home.lens") recommendationAccountScope()
            else TokenManager.accountIdentity.value.mid?.toString() ?: "guest"
        val storage = File(context.applicationContext.filesDir, "bpx_storage/$id/${record.storageNamespace}/$owner")
        val settings = BpxSettingsPolicy.buildTypedSettingsJson(record.manifest.settings,
            if (dry) emptyMap() else record.settingValues)
        val hasSecrets = !dry && record.manifest.settings.any { it.type == "secret" && !record.settingValues[it.key].isNullOrEmpty() }
        val started = System.nanoTime()
        val diagnosticSlot = if (dry) "$slot:dry_run" else slot
        try {
            val script = BpxInstaller.readScriptSource(context, record)
                ?: error(localizedString(R.string.w17_bpx_src_not_found, "找不到扩展源码文件或校验不一致"))
            check(current(record, slot, expected))
            val entryName = entryOverride?.trim()?.takeIf { it.isNotBlank() } ?: mount.handler()
            val raw = WebSandboxClient.runBpx(
                context = context, extensionId = id, storageDirPath = storage.absolutePath,
                valid = { current(record, slot, expected) },
                allowedDomains = if (dry || slot == "player.control") emptySet() else permissions.networkDomains.toSet(),
                allowStorage = !dry && permissions.storage, slot = diagnosticSlot, script = script,
                entryFunction = entryName, arg1Json = args, arg2Json = settings.toString(),
                timeoutMs = if (dry) 6_000L else when (slot) {
                    "detail.companion" -> 25_000L
                    "channel.feed" -> 15_000L
                    "player.track" -> 12_000L
                    "action.menu", "comment.composer", "search.source" -> 10_000L
                    "player.control" -> 2_000L
                    else -> 2_500L
                },
                onLog = if (hasSecrets) null else { line ->
                    if (current(record, slot, expected)) BpxRuntimeLogStore.append(id, diagnosticSlot, BpxLogLevel.INFO, line)
                },
                onEmit = emit?.let { callback -> { text -> if (current(record, slot, expected)) callback(text) } },
            )
            currentCoroutineContext().ensureActive()
            check(current(record, slot, expected)) { "扩展会话已变化" }
            validateOutput(record, slot, raw)
            if (!dry) BpxInstaller.recordExecutionSuccess(context, record)
            val durationMs = (System.nanoTime() - started) / 1_000_000
            BpxRuntimeLogStore.append(id, diagnosticSlot, BpxLogLevel.INFO, "执行完成", durationMs)
            BpxRuntimeLogStore.recordTrace(
                extensionId = id,
                slot = diagnosticSlot,
                entryFunction = entryName,
                durationMs = durationMs,
                ok = true,
                inputSummary = args,
                outputPreview = raw,
                redacted = hasSecrets,
            )
            return raw
        } catch (cancel: CancellationException) {
            throw cancel
        } catch (failure: Exception) {
            val rawMessage = failure.message?.take(400) ?: "扩展执行失败"
            val isTransientNetwork = rawMessage.contains(BPX_NETWORK_ERROR_PREFIX)
            val message = if (hasSecrets) "扩展执行失败，已隐藏敏感配置相关信息" else rawMessage
            val durationMs = (System.nanoTime() - started) / 1_000_000
            if (current(record, slot, expected) && failure !is PluginsPaused) {
                BpxRuntimeLogStore.append(id, diagnosticSlot, BpxLogLevel.ERROR, message, durationMs)
                BpxRuntimeLogStore.recordTrace(
                    extensionId = id,
                    slot = diagnosticSlot,
                    entryFunction = entryOverride?.trim()?.takeIf { it.isNotBlank() } ?: mount.handler(),
                    durationMs = durationMs,
                    ok = false,
                    inputSummary = args,
                    errorMessage = message,
                    redacted = hasSecrets,
                )
                if (!dry) BpxInstaller.recordCircuitBreakerFailure(context, record, message, countTowardTrip = !isTransientNetwork)
            }
            throw IllegalStateException(message)
        }
    }

    private fun BpxMount.handler() = entry?.trim()?.takeIf { it.isNotBlank() } ?: when (slot) {
        "detail.companion" -> "onOpenSheet"
        "community.craft" -> "enhanceComments"
        "home.lens" -> "rerankCandidates"
        "player.track" -> "loadTracks"
        "player.control" -> "onPlayerEvent"
        "channel.feed" -> "loadChannelFeed"
        "search.source" -> "search"
        "action.menu" -> "onAction"
        "comment.composer" -> "onComposerAction"
        else -> error("没有可执行的脚本插槽")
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

    suspend fun runCompanionSheet(
        context: Context,
        record: InstalledBpxRecord,
        mount: BpxMount,
        videoContextJson: JsonObject,
        onEmit: (BpxSheetDocument) -> Unit,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    ): Result<BpxSheetDocument> = runCatching {
        val script = BpxInstaller.readScriptSource(context, record)
            ?: throw IllegalStateException(localizedString(R.string.w17_bpx_src_not_found, "找不到扩展源码文件"))
        val entryFn = mount.entry?.takeIf { it.isNotBlank() } ?: "onOpenSheet"
        val settingsJson = buildSettingsJson(record)
        val rawResult = executeInSandbox(
            context = context,
            record = record,
            script = script,
            entryFunction = entryFn,
            arg1Json = json.encodeToString(JsonObject.serializer(), videoContextJson),
            arg2Json = json.encodeToString(JsonObject.serializer(), settingsJson),
            timeoutMs = 25_000L,
            onEmit = { partialJson ->
                runCatching { json.decodeFromString(BpxSheetDocument.serializer(), partialJson) }
                    .getOrNull()
                    ?.let(onEmit)
            },
        )
        json.decodeFromString(BpxSheetDocument.serializer(), rawResult)
    }.onFailure { err ->
        currentCoroutineContext().ensureActive()
        Logger.w(TAG, "Companion extension ${record.manifest.id} failed: ${err.message}")
        BpxInstaller.recordCircuitBreakerFailure(context, record.manifest.id)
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
    ): Result<BpxSheetDocument> =
        invoke(context, record, mount, videoContextJson) { raw ->
            runCatching { decodeSheet(record, raw) }.getOrNull()?.let(onEmit)
        }.mapCatching { decodeSheet(record, it) }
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

    suspend fun runCommunityCraft(
        context: Context,
        record: InstalledBpxRecord,
        mount: BpxMount,
        commentsSnapshotJson: JsonObject,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    ): Result<BpxCommentCraftResult> = runCatching {
        val script = BpxInstaller.readScriptSource(context, record)
            ?: throw IllegalStateException(localizedString(R.string.w17_bpx_src_not_found, "找不到扩展源码文件"))
        val entryFn = mount.entry?.takeIf { it.isNotBlank() } ?: "enhanceComments"
        val settingsJson = buildSettingsJson(record)
        val rawResult = executeInSandbox(
            context = context,
            record = record,
            script = script,
            entryFunction = entryFn,
            arg1Json = json.encodeToString(JsonObject.serializer(), commentsSnapshotJson),
            arg2Json = json.encodeToString(JsonObject.serializer(), settingsJson),
            timeoutMs = 2_500L,
            onEmit = null,
        )
        json.decodeFromString(BpxCommentCraftResult.serializer(), rawResult)
    }.onFailure { err ->
        currentCoroutineContext().ensureActive()
        Logger.w(TAG, "Community craft extension ${record.manifest.id} failed: ${err.message}")
        BpxInstaller.recordCircuitBreakerFailure(context, record.manifest.id)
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
    ): Result<BpxCommentCraftResult> =
        invoke(context, record, mount, commentsSnapshotJson).mapCatching {
            json.decodeFromString(BpxCommentCraftResult.serializer(), it)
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

    suspend fun applyHomeLensIfEnabled(
        context: Context,
        videos: List<com.android.purebilibili.data.model.response.VideoItem>,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    ): List<com.android.purebilibili.data.model.response.VideoItem> {
        if (videos.size <= 1) return videos
        BpxInstaller.ensureLoaded(context)
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        consumedBvids: Set<String> = emptySet(),
    ): List<com.android.purebilibili.data.model.response.VideoItem> {
        if (videos.size <= 1 || PluginSafety.isPaused(context)) return videos
        BpxInstaller.ensureLoaded(context)
        val owner = session("home.lens")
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
        val lensExtensions = BpxInstaller.extensionsFlow.value.filter { rec ->
            rec.enabled && rec.format == "js" && rec.manifest.mounts.any { it.slot == "home.lens" }
        }
        if (lensExtensions.isEmpty()) return videos

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        var current = videos
        for (rec in lensExtensions) {
            val mount = rec.manifest.mounts.firstOrNull { it.slot == "home.lens" } ?: continue
            val reranked = runSingleHomeLens(context, rec, mount, current).getOrNull() ?: continue
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val boundedConsumed = consumedBvids.asSequence()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .take(120)
            .toList()
        var current = videos
        val startedAtMs = android.os.SystemClock.elapsedRealtime()
        for (rec in lensExtensions) {
            if (android.os.SystemClock.elapsedRealtime() - startedAtMs >= HOME_LENS_TOTAL_BUDGET_MS) {
                BpxRuntimeLogStore.append(
                    rec.manifest.id,
                    "home.lens",
                    BpxLogLevel.WARN,
                    "已超出推荐重排总预算（${HOME_LENS_TOTAL_BUDGET_MS}ms），保留前序结果并跳过",
                )
                break
            }
            val mount = rec.manifest.mounts.firstOrNull { it.slot == "home.lens" } ?: continue
            val reranked = runSingleHomeLens(context, rec, mount, current, boundedConsumed).getOrNull() ?: continue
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
            if (reranked.isEmpty()) continue
            val byBvid = current.associateBy { it.bvid }
            val ordered = mutableListOf<com.android.purebilibili.data.model.response.VideoItem>()
            val placed = HashSet<String>()
            for (scored in reranked) {
                val item = byBvid[scored.bvid] ?: continue
                if (!placed.add(scored.bvid)) continue
                val badge = scored.reasonBadge?.trim().orEmpty()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                val decorated = if (badge.isNotEmpty() && !item.title.startsWith("[$badge]")) {
                    item.copy(title = "[$badge] ${item.title}")
=======
                val decorated = if (badge.isNotEmpty() && item.recommendationReason != badge) {
                    item.copy(recommendationReason = badge)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                val decorated = if (badge.isNotEmpty() && item.recommendationReason != badge) {
                    item.copy(recommendationReason = badge)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                val decorated = if (badge.isNotEmpty() && item.recommendationReason != badge) {
                    item.copy(recommendationReason = badge)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                val decorated = if (badge.isNotEmpty() && item.recommendationReason != badge) {
                    item.copy(recommendationReason = badge)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                val decorated = if (badge.isNotEmpty() && item.recommendationReason != badge) {
                    item.copy(recommendationReason = badge)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                } else item
                ordered.add(decorated)
            }
            for (item in current) {
                if (placed.add(item.bvid)) ordered.add(item)
            }
            current = ordered
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        return current
=======
        return if (owner == session("home.lens") && lensExtensions.all { BpxInstaller.isCurrent(it) }) current else videos
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        return if (owner == session("home.lens") && lensExtensions.all { BpxInstaller.isCurrent(it) }) current else videos
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        return if (owner == session("home.lens") && lensExtensions.all { BpxInstaller.isCurrent(it) }) current else videos
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        return if (owner == session("home.lens") && lensExtensions.all { BpxInstaller.isCurrent(it) }) current else videos
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        return if (owner == session("home.lens") && lensExtensions.all { BpxInstaller.isCurrent(it) }) current else videos
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    private suspend fun runSingleHomeLens(
        context: Context,
        record: InstalledBpxRecord,
        mount: BpxMount,
        videos: List<com.android.purebilibili.data.model.response.VideoItem>,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    ): Result<List<BpxLensScoreItem>> = runCatching {
        val script = BpxInstaller.readScriptSource(context, record)
            ?: throw IllegalStateException(localizedString(R.string.w17_bpx_src_not_found, "找不到扩展源码文件"))
        val entryFn = mount.entry?.takeIf { it.isNotBlank() } ?: "rerankCandidates"
=======
        consumedBvids: List<String>,
    ): Result<List<BpxLensScoreItem>> {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        consumedBvids: List<String>,
    ): Result<List<BpxLensScoreItem>> {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        consumedBvids: List<String>,
    ): Result<List<BpxLensScoreItem>> {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        consumedBvids: List<String>,
    ): Result<List<BpxLensScoreItem>> {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        consumedBvids: List<String>,
    ): Result<List<BpxLensScoreItem>> {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val reqJson = buildJsonObject {
            put(
                "candidates",
                buildJsonArray {
                    videos.take(60).forEach { v ->
                        add(
                            buildJsonObject {
                                put("bvid", JsonPrimitive(v.bvid))
                                put("title", JsonPrimitive(v.title))
                                put("durationSec", JsonPrimitive(v.duration))
                                put("playCount", JsonPrimitive(v.stat.view))
                                put("likeCount", JsonPrimitive(v.stat.like))
                                put("ownerName", JsonPrimitive(v.owner.name))
                            }
                        )
                    }
                }
            )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            put("consumedBvids", buildJsonArray {})
        }
        val settingsJson = buildSettingsJson(record)
        val rawResult = executeInSandbox(
            context = context,
            record = record,
            script = script,
            entryFunction = entryFn,
            arg1Json = json.encodeToString(JsonObject.serializer(), reqJson),
            arg2Json = json.encodeToString(JsonObject.serializer(), settingsJson),
            timeoutMs = 2_500L,
            onEmit = null,
        )
        json.decodeFromString(
            kotlinx.serialization.builtins.ListSerializer(BpxLensScoreItem.serializer()),
            rawResult,
        )
    }.onFailure { err ->
        currentCoroutineContext().ensureActive()
        Logger.w(TAG, "Home lens extension ${record.manifest.id} failed: ${err.message}")
        BpxInstaller.recordCircuitBreakerFailure(context, record.manifest.id)
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            put("consumedBvids", buildJsonArray { consumedBvids.forEach { add(JsonPrimitive(it)) } })
        }
        return invoke(context, record, mount, reqJson).mapCatching {
            json.decodeFromString(ListSerializer(BpxLensScoreItem.serializer()), it)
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
    }

    suspend fun runPlayerTracks(
        context: Context,
        bvid: String,
        aid: Long,
        cid: Long,
        title: String,
        durationSec: Long,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    ): List<BpxExternalDanmakuItem> {
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        desc: String = "",
    ): List<BpxExternalDanmakuItem> = runPlayerTracksFull(
        context = context,
        bvid = bvid,
        aid = aid,
        cid = cid,
        title = title,
        durationSec = durationSec,
        desc = desc,
    ).danmaku

    suspend fun runPlayerTracksFull(
        context: Context,
        bvid: String,
        aid: Long,
        cid: Long,
        title: String,
        durationSec: Long,
        desc: String = "",
    ): BpxPlayerTrackResult = withContext(Dispatchers.Default) {
        if (PluginSafety.isPaused(context)) return@withContext BpxPlayerTrackResult()
        val account = TokenManager.accountIdentity.value
        val safety = PluginSafety.generation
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
        BpxInstaller.ensureLoaded(context)
        val trackExtensions = BpxInstaller.extensionsFlow.value.filter { rec ->
            rec.enabled && rec.format == "js" && rec.manifest.mounts.any { it.slot == "player.track" }
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (trackExtensions.isEmpty()) return emptyList()
=======
        if (trackExtensions.isEmpty()) return@withContext BpxPlayerTrackResult()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        if (trackExtensions.isEmpty()) return@withContext BpxPlayerTrackResult()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        if (trackExtensions.isEmpty()) return@withContext BpxPlayerTrackResult()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        if (trackExtensions.isEmpty()) return@withContext BpxPlayerTrackResult()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (trackExtensions.isEmpty()) return@withContext BpxPlayerTrackResult()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

        val ctxJson = buildJsonObject {
            put("bvid", JsonPrimitive(bvid))
            put("aid", JsonPrimitive(aid))
            put("cid", JsonPrimitive(cid))
            put("title", JsonPrimitive(title))
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            put("durationSec", JsonPrimitive(durationSec))
        }
        val merged = mutableListOf<BpxExternalDanmakuItem>()
        for (rec in trackExtensions) {
            val mount = rec.manifest.mounts.firstOrNull { it.slot == "player.track" } ?: continue
            runCatching {
                val script = BpxInstaller.readScriptSource(context, rec)
                    ?: throw IllegalStateException(localizedString(R.string.w17_bpx_src_not_found, "找不到扩展源码文件"))
                val entryFn = mount.entry?.takeIf { it.isNotBlank() } ?: "loadTracks"
                val settingsJson = buildSettingsJson(rec)
                val raw = executeInSandbox(
                    context = context,
                    record = rec,
                    script = script,
                    entryFunction = entryFn,
                    arg1Json = json.encodeToString(JsonObject.serializer(), ctxJson),
                    arg2Json = json.encodeToString(JsonObject.serializer(), settingsJson),
                    timeoutMs = 12_000L,
                    onEmit = null,
                )
                json.decodeFromString(BpxPlayerTrackResult.serializer(), raw)
            }.onSuccess { result ->
                merged.addAll(result.danmaku.take(2_500))
            }.onFailure { err ->
                currentCoroutineContext().ensureActive()
                Logger.w(TAG, "Player track extension ${rec.manifest.id} failed: ${err.message}")
                BpxInstaller.recordCircuitBreakerFailure(context, rec.manifest.id)
            }
        }
        return merged
    }

    private fun buildSettingsJson(record: InstalledBpxRecord): JsonObject = buildJsonObject {
        record.settingValues.forEach { (k, v) -> put(k, JsonPrimitive(v)) }
    }

    @SuppressLint("SetJavaScriptEnabled")
    private suspend fun ensureSandboxWebView(ctx: Context): WebView = withContext(Dispatchers.Main) {
        val app = ctx.applicationContext
        warmWebView?.let { return@withContext it }

        val createdReady = CompletableDeferred<Unit>()
        var rendererGone = false
        val wv = WebView(app).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = false
            settings.allowFileAccess = false
            settings.allowContentAccess = false
            settings.databaseEnabled = false
            settings.setGeolocationEnabled(false)
            addJavascriptInterface(HostJavascriptBridge(), "BpxNativeBridge")
            webViewClient = object : WebViewClient() {
                override fun onPageFinished(view: WebView, url: String?) {
                    createdReady.complete(Unit)
                }

                override fun onRenderProcessGone(view: WebView, detail: RenderProcessGoneDetail): Boolean {
                    rendererGone = true
                    val error = IllegalStateException("BPX WebView renderer exited")
                    if (warmWebView === view) warmWebView = null
                    activeRuns.keys.forEach { runId -> WebViewProcessTimerBudget.discard(runId) }
                    createdReady.completeExceptionally(error)
                    activeRuns.values.forEach { it.deferred.completeExceptionally(error) }
                    destroySandbox(view, rendererGone = true)
                    return true
                }
            }
            loadDataWithBaseURL(
                "https://bpx-sandbox.local/",
                "<!doctype html><html><head><meta charset=\"utf-8\"></head><body></body></html>",
                "text/html",
                "UTF-8",
                null,
            )
        }
        try {
            createdReady.await()
            warmWebView = wv
            wv
        } catch (error: Exception) {
            if (!rendererGone) destroySandbox(wv)
            throw error
        }
    }

    private suspend fun executeInSandbox(
        context: Context,
        record: InstalledBpxRecord,
        script: String,
        entryFunction: String,
        arg1Json: String,
        arg2Json: String,
        timeoutMs: Long,
        onEmit: ((String) -> Unit)?,
    ): String {
        val app = context.applicationContext
        val safeId = record.manifest.id.replace(Regex("[^A-Za-z0-9_.-]"), "_")
        val storageDir = File(File(app.filesDir, "bpx_storage"), safeId)
        val allowedDomains = record.manifest.permissions.networkDomains.map { it.lowercase().trim() }.toSet()
        return WebSandboxClient.runBpx(
            context = app,
            extensionId = record.manifest.id,
            allowedDomains = allowedDomains,
            storageDirPath = storageDir.absolutePath,
            script = script,
            entryFunction = entryFunction,
            arg1Json = arg1Json,
            arg2Json = arg2Json,
            timeoutMs = timeoutMs,
            onEmit = onEmit,
        )
    }

    internal suspend fun executeLocallyInSandbox(
        context: Context,
        extensionId: String,
        allowedDomains: Set<String>,
        storageDir: File,
        script: String,
        entryFunction: String,
        arg1Json: String,
        arg2Json: String,
        timeoutMs: Long,
        onEmit: ((String) -> Unit)?,
    ): String = mutex.withLock {
        val runId = UUID.randomUUID().toString()
        val deferred = CompletableDeferred<String>()
        val run = ActiveRunContext(
            extensionId = extensionId,
            allowedDomains = allowedDomains,
            storageDir = storageDir,
            deferred = deferred,
            onEmit = onEmit,
        )
        activeRuns[runId] = run
        try {
            withTimeout(timeoutMs) {
                val wv = ensureSandboxWebView(context)
                WebViewProcessTimerBudget.activate(runId, wv)
                val harness = buildSandboxHarnessJs(runId, script, entryFunction, arg1Json, arg2Json)
                withContext(Dispatchers.Main) {
                    wv.evaluateJavascript(harness, null)
                }
                deferred.await()
            }
        } catch (cancelled: CancellationException) {
            activeRuns.remove(runId)
            run.httpCalls.cancel()
            withContext(NonCancellable + Dispatchers.Main.immediate) {
                WebViewProcessTimerBudget.deactivate(runId)
                releaseWarmSandboxLocally()
            }
            throw cancelled
        } finally {
            withContext(NonCancellable + Dispatchers.Main.immediate) {
                WebViewProcessTimerBudget.deactivate(runId)
            }
            activeRuns.remove(runId)?.httpCalls?.cancel()
        }
    }

    private fun buildSandboxHarnessJs(
        runId: String,
        userScript: String,
        entryFn: String,
        arg1Json: String,
        arg2Json: String,
    ): String {
        val rid = json.encodeToString(runId)
        val fnName = json.encodeToString(entryFn)
        return """
        (async function() {
          const __runId = $rid;
          try {
            globalThis.BPX = undefined;
            const __sseCallbacks = Object.create(null);
            globalThis.__bpxOnSseEvent = function(cbId, dataStr) {
              const fn = __sseCallbacks[cbId];
              if (fn) { try { fn({ data: dataStr }); } catch (_) {} }
            };
            globalThis.BiliPai = {
              http: {
                get: (url, headers) => Promise.resolve(JSON.parse(BpxNativeBridge.httpGet(__runId, String(url), JSON.stringify(headers || {})))),
                post: (url, body, headers) => Promise.resolve(JSON.parse(BpxNativeBridge.httpPost(__runId, String(url), String(body || ''), JSON.stringify(headers || {})))),
                streamSse: (url, init, onEvent) => new Promise((resolve, reject) => {
                  const cbId = 'sse_' + Math.random().toString(36).slice(2);
                  __sseCallbacks[cbId] = onEvent;
                  try {
                    const err = BpxNativeBridge.httpStreamSse(__runId, cbId, String(url), JSON.stringify(init || {}));
                    delete __sseCallbacks[cbId];
                    if (err) reject(new Error(err)); else resolve();
                  } catch (e) {
                    delete __sseCallbacks[cbId];
                    reject(e);
                  }
                })
              },
              crypto: {
                md5: (s) => String(BpxNativeBridge.md5(String(s))),
                sha256: (s) => String(BpxNativeBridge.sha256(String(s))),
                hmacSha256: (k, m) => String(BpxNativeBridge.hmacSha256(String(k), String(m))),
                base64Encode: (s) => String(BpxNativeBridge.base64Encode(String(s))),
                base64Decode: (s) => String(BpxNativeBridge.base64Decode(String(s)))
              },
              storage: {
                get: (k) => Promise.resolve(BpxNativeBridge.storageGet(__runId, String(k))),
                set: (k, v) => { BpxNativeBridge.storageSet(__runId, String(k), String(v)); return Promise.resolve(); },
                remove: (k) => { BpxNativeBridge.storageRemove(__runId, String(k)); return Promise.resolve(); }
              },
              log: (lvl, msg) => BpxNativeBridge.log(__runId, String(lvl), String(msg))
            };
            $userScript
            const pkg = globalThis.BPX;
            const fn = pkg && pkg.handlers && pkg.handlers[$fnName];
            if (typeof fn !== 'function') throw new Error('未找到插槽处理函数: ' + $fnName);
            const emit = (doc) => BpxNativeBridge.emitPartial(__runId, JSON.stringify(doc || {}));
            const out = await fn($arg1Json, $arg2Json, emit);
            BpxNativeBridge.resolveRun(__runId, JSON.stringify(out || {}));
          } catch (err) {
            BpxNativeBridge.rejectRun(__runId, (err && err.message) ? String(err.message) : String(err));
          }
        })();
        """.trimIndent()
    }

    private class HostJavascriptBridge {
        private fun requireDomainAllowed(run: ActiveRunContext, rawUrl: String): URI {
            val uri = URI(rawUrl.trim())
            val scheme = uri.scheme?.lowercase()
            require(scheme == "https" || scheme == "http") { localizedString(R.string.w17_sbx_https_only_fmt, "仅支持 HTTP(S) 请求: $rawUrl", rawUrl) }
            val host = uri.host?.lowercase()?.trim() ?: throw SecurityException(localizedString(R.string.w17_sbx_bad_host, "URL 缺少有效域名"))
            if (host !in run.allowedDomains) {
                throw SecurityException(localizedString(R.string.w17_sbx_unauth_domain_fmt, "拦截未授权域名请求: $host（未在 permissions.networkDomains 中声明）", host))
            }
            return uri
        }

        @JavascriptInterface
        fun httpGet(runId: String, url: String, headersJson: String): String {
            val run = activeRuns[runId] ?: throw IllegalStateException(localizedString(R.string.w17_sbx_closed, "沙盒会话已结束"))
            requireDomainAllowed(run, url)
            val req = Request.Builder()
                .url(url)
                .headers(parseHeaders(headersJson))
                .get()
                .build()
            return run.httpCalls.execute(isolatedHttpClient.newCall(req)) { resp ->
                json.encodeToString(
                    SandboxHttpResponse(
                        status = resp.code,
                        body = resp.body.string(),
                        headers = resp.headers.toMap(),
                    )
                )
            }
        }

        @JavascriptInterface
        fun httpPost(runId: String, url: String, body: String, headersJson: String): String {
            val run = activeRuns[runId] ?: throw IllegalStateException(localizedString(R.string.w17_sbx_closed, "沙盒会话已结束"))
            requireDomainAllowed(run, url)
            val headers = parseHeaders(headersJson)
            val contentType = headers["Content-Type"] ?: "application/json; charset=utf-8"
            val req = Request.Builder()
                .url(url)
                .headers(headers)
                .post(body.toRequestBody(contentType.toMediaTypeOrNull()))
                .build()
            return run.httpCalls.execute(isolatedHttpClient.newCall(req)) { resp ->
                json.encodeToString(
                    SandboxHttpResponse(
                        status = resp.code,
                        body = resp.body.string(),
                        headers = resp.headers.toMap(),
                    )
                )
            }
        }

        @JavascriptInterface
        fun httpStreamSse(runId: String, cbId: String, url: String, initJson: String): String {
            val run = activeRuns[runId] ?: return localizedString(R.string.w17_sbx_closed, "沙盒会话已结束")
            return try {
                requireDomainAllowed(run, url)
                val initObj = json.parseToJsonElement(initJson) as? JsonObject ?: JsonObject(emptyMap())
                val method = (initObj["method"] as? JsonPrimitive)?.content?.uppercase() ?: "POST"
                val bodyStr = (initObj["body"] as? JsonPrimitive)?.content.orEmpty()
                val headersObj = initObj["headers"] as? JsonObject
                val headersBuilder = okhttp3.Headers.Builder()
                headersObj?.forEach { (k, v) ->
                    (v as? JsonPrimitive)?.content?.let { headersBuilder.add(k, it) }
                }
                val headers = headersBuilder.build()
                val reqBuilder = Request.Builder().url(url).headers(headers)
                if (method == "GET") {
                    reqBuilder.get()
                } else {
                    val ct = headers["Content-Type"] ?: "application/json; charset=utf-8"
                    reqBuilder.post(bodyStr.toRequestBody(ct.toMediaTypeOrNull()))
                }
                run.httpCalls.execute(isolatedHttpClient.newCall(reqBuilder.build())) { resp ->
                    if (!resp.isSuccessful) {
                        return@execute "HTTP ${resp.code}: ${resp.body.string().take(180)}"
                    }
                    val source = resp.body.source()
                    while (!source.exhausted() && activeRuns.containsKey(runId)) {
                        val line = source.readUtf8Line() ?: break
                        if (line.startsWith("data:")) {
                            val dataPayload = line.removePrefix("data:").trim()
                            if (dataPayload.isNotEmpty()) {
                                val jsCall = "globalThis.__bpxOnSseEvent && globalThis.__bpxOnSseEvent(${json.encodeToString(cbId)}, ${json.encodeToString(dataPayload)});"
                                mainHandler.post {
                                    if (activeRuns.containsKey(runId)) warmWebView?.evaluateJavascript(jsCall, null)
                                }
                            }
                        }
                    }
                    ""
                }
            } catch (e: Exception) {
                e.message ?: localizedString(R.string.w17_sbx_sse_fail, "SSE 请求失败")
            }
        }

        @JavascriptInterface
        fun emitPartial(runId: String, docJson: String) {
            activeRuns[runId]?.onEmit?.invoke(docJson)
        }

        @JavascriptInterface
        fun resolveRun(runId: String, payloadJson: String) {
            activeRuns[runId]?.deferred?.complete(payloadJson)
        }

        @JavascriptInterface
        fun rejectRun(runId: String, message: String) {
            activeRuns[runId]?.deferred?.completeExceptionally(
                IllegalStateException(message.ifBlank { localizedString(R.string.w17_sbx_exec_err, "扩展脚本执行异常") })
            )
        }

        @JavascriptInterface
        fun storageGet(runId: String, key: String): String? {
            val dir = activeRuns[runId]?.storageDir ?: return null
            val f = File(dir, key.replace(Regex("[^A-Za-z0-9_.-]"), "_"))
            return if (f.isFile) runCatching { f.readText() }.getOrNull() else null
        }

        @JavascriptInterface
        fun storageSet(runId: String, key: String, value: String) {
            val dir = activeRuns[runId]?.storageDir ?: return
            if (value.length > 65536) return
            val f = File(dir, key.replace(Regex("[^A-Za-z0-9_.-]"), "_"))
            runCatching { f.writeText(value) }
        }

        @JavascriptInterface
        fun storageRemove(runId: String, key: String) {
            val dir = activeRuns[runId]?.storageDir ?: return
            File(dir, key.replace(Regex("[^A-Za-z0-9_.-]"), "_")).delete()
        }

        @JavascriptInterface
        fun md5(input: String): String = digestHex("MD5", input)

        @JavascriptInterface
        fun sha256(input: String): String = digestHex("SHA-256", input)

        @JavascriptInterface
        fun hmacSha256(key: String, message: String): String {
            val mac = Mac.getInstance("HmacSHA256")
            mac.init(SecretKeySpec(key.toByteArray(Charsets.UTF_8), "HmacSHA256"))
            return mac.doFinal(message.toByteArray(Charsets.UTF_8)).joinToString("") { "%02x".format(it) }
        }

        @JavascriptInterface
        fun base64Encode(input: String): String =
            Base64.encodeToString(input.toByteArray(Charsets.UTF_8), Base64.NO_WRAP)

        @JavascriptInterface
        fun base64Decode(b64: String): String =
            Base64.decode(b64, Base64.DEFAULT).toString(Charsets.UTF_8)

        @JavascriptInterface
        fun log(runId: String, level: String, message: String) {
            val extId = activeRuns[runId]?.extensionId ?: "unknown"
            Logger.d(TAG, "[$extId][$level] $message")
        }

        private fun digestHex(algorithm: String, text: String): String =
            MessageDigest.getInstance(algorithm)
                .digest(text.toByteArray(Charsets.UTF_8))
                .joinToString("") { "%02x".format(it) }

        private fun parseHeaders(headersJson: String): okhttp3.Headers {
            val obj = runCatching { json.parseToJsonElement(headersJson) as? JsonObject }.getOrNull()
            val builder = okhttp3.Headers.Builder()
            obj?.forEach { (k, v) ->
                (v as? JsonPrimitive)?.content?.takeIf { k.isNotBlank() }?.let { builder.add(k, it) }
            }
            if (builder["User-Agent"] == null) {
                builder.add("User-Agent", "BiliPai-BPX-Sandbox/1.0")
            }
            return builder.build()
        }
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
            put("desc", JsonPrimitive(desc))
            put("url", JsonPrimitive("https://www.bilibili.com/video/$bvid"))
            put("durationSec", JsonPrimitive(durationSec))
        }
        val mergedDanmaku = mutableListOf<BpxExternalDanmakuItem>()
        val mergedMarkers = mutableListOf<BpxPlayerMarkerItem>()
        val mergedSubtitles = mutableListOf<BpxExternalSubtitleCue>()
        val startedAtMs = android.os.SystemClock.elapsedRealtime()
        for (rec in trackExtensions) {
            if (android.os.SystemClock.elapsedRealtime() - startedAtMs >= PLAYER_TRACK_TOTAL_BUDGET_MS) {
                BpxRuntimeLogStore.append(
                    rec.manifest.id,
                    "player.track",
                    BpxLogLevel.WARN,
                    "已超出播放器轨道总预算（${PLAYER_TRACK_TOTAL_BUDGET_MS}ms），保留前序结果并跳过",
                )
                break
            }
            val mount = rec.manifest.mounts.firstOrNull { it.slot == "player.track" } ?: continue
            val result = invoke(context, rec, mount, ctxJson).mapCatching {
                json.decodeFromString(BpxPlayerTrackResult.serializer(), it)
            }.getOrNull() ?: continue
            mergedDanmaku.addAll(normalizeDanmakuTimes(result.danmaku.take(2_500)))
            mergedMarkers.addAll(result.markers.take(64))
            mergedSubtitles.addAll(result.subtitles.take(1_500))
        }
        if (account != TokenManager.accountIdentity.value || safety != PluginSafety.generation ||
            trackExtensions.any { !BpxInstaller.isCurrent(it) }
        ) return@withContext BpxPlayerTrackResult()
        BpxPlayerTrackResult(
            danmaku = mergedDanmaku,
            markers = mergedMarkers.sortedBy { it.startSec },
            subtitles = mergedSubtitles.sortedBy { it.fromSec },
        )
    }

    suspend fun runActionMenu(
        context: Context,
        record: InstalledBpxRecord,
        mount: BpxMount,
        actionContextJson: JsonObject,
    ): Result<BpxActionMenuResult> =
        invoke(context, record, mount, actionContextJson).mapCatching { decodeAction(record, it) }

    suspend fun runComposerTransform(
        context: Context,
        record: InstalledBpxRecord,
        mount: BpxMount,
        entryFunction: String?,
        composerContextJson: JsonObject,
    ): Result<BpxComposerTransformResult> =
        invoke(context, record, mount, composerContextJson, entryOverride = entryFunction).mapCatching { raw ->
            json.decodeFromString(BpxComposerTransformResult.serializer(), raw)
        }

    suspend fun runChannelFeed(
        context: Context,
        record: InstalledBpxRecord,
        mount: BpxMount,
        page: Int = 1,
        pageSize: Int = 20,
        cursor: String? = null,
        filter: String? = null,
    ): Result<BpxChannelFeedResult> {
        val req = buildJsonObject {
            put("channelId", JsonPrimitive(mount.id))
            put("page", JsonPrimitive(page.coerceAtLeast(1)))
            put("pageSize", JsonPrimitive(pageSize.coerceIn(1, 50)))
            cursor?.takeIf { it.isNotBlank() }?.let { put("cursor", JsonPrimitive(it)) }
            filter?.takeIf { it.isNotBlank() }?.let { put("filter", JsonPrimitive(it)) }
        }
        return invoke(context, record, mount, req).mapCatching { raw ->
            json.decodeFromString(BpxChannelFeedResult.serializer(), raw).also {
                record.manifest.permissions.checkFeedItems(it.items)
            }
        }
    }

    suspend fun runSearchSource(
        context: Context,
        record: InstalledBpxRecord,
        mount: BpxMount,
        query: String,
        page: Int = 1,
        pageSize: Int = 20,
    ): Result<BpxSearchSourceResult> {
        val req = buildJsonObject {
            put("query", JsonPrimitive(query.trim()))
            put("page", JsonPrimitive(page.coerceAtLeast(1)))
            put("pageSize", JsonPrimitive(pageSize.coerceIn(1, 50)))
        }
        return invoke(context, record, mount, req).mapCatching { raw ->
            json.decodeFromString(BpxSearchSourceResult.serializer(), raw).also {
                record.manifest.permissions.checkFeedItems(it.items)
            }
        }
    }

    suspend fun runAggregatedSearch(
        context: Context,
        query: String,
        page: Int = 1,
        pageSize: Int = 20,
    ): List<Pair<InstalledBpxRecord, Result<BpxSearchSourceResult>>> = withContext(Dispatchers.IO) {
        val trimmed = query.trim()
        if (trimmed.isEmpty() || PluginSafety.isPaused(context)) return@withContext emptyList()
        BpxInstaller.ensureLoaded(context)
        val targets = BpxInstaller.extensionsFlow.value.mapNotNull { rec ->
            if (!rec.enabled || rec.format != "js" || rec.manifest.bpxVersion != 2) return@mapNotNull null
            val mount = rec.manifest.mounts.firstOrNull { it.slot == "search.source" } ?: return@mapNotNull null
            rec to mount
        }
        targets.map { (rec, mount) ->
            rec to runSearchSource(context, rec, mount, trimmed, page, pageSize)
        }
    }

    suspend fun runPlayerControl(
        context: Context,
        eventName: String,
        bvid: String,
        aid: Long,
        cid: Long,
        durationSec: Long,
        positionMs: Long,
        rate: Float = 1f,
        isPlaying: Boolean = true,
    ): List<Pair<InstalledBpxRecord, BpxPlayerControlResult>> = withContext(Dispatchers.Default) {
        if (eventName !in bpxPlayerEventNames || PluginSafety.isPaused(context)) return@withContext emptyList()
        BpxInstaller.ensureLoaded(context)
        val controllers = BpxInstaller.extensionsFlow.value.mapNotNull { rec ->
            if (!rec.enabled || rec.format != "js" || rec.manifest.bpxVersion != 2) return@mapNotNull null
            if (rec.manifest.permissions.events.isNotEmpty() && eventName !in rec.manifest.permissions.events) return@mapNotNull null
            val mount = rec.manifest.mounts.firstOrNull { it.slot == "player.control" } ?: return@mapNotNull null
            rec to mount
        }
        if (controllers.isEmpty()) return@withContext emptyList()
        val req = buildJsonObject {
            put("event", JsonPrimitive(eventName))
            put("bvid", JsonPrimitive(bvid))
            put("aid", JsonPrimitive(aid))
            put("cid", JsonPrimitive(cid))
            put("durationSec", JsonPrimitive(durationSec))
            put("positionMs", JsonPrimitive(positionMs.coerceAtLeast(0L)))
            put("rate", JsonPrimitive(rate))
            put("isPlaying", JsonPrimitive(isPlaying))
        }
        controllers.mapNotNull { (rec, mount) ->
            val res = invoke(context, rec, mount, req).mapCatching { raw ->
                val parsed = json.decodeFromString(BpxPlayerControlResult.serializer(), raw)
                BpxPlayerControlPolicy.sanitizeAndValidate(rec.manifest.permissions, parsed, durationSec)
            }.getOrNull() ?: return@mapNotNull null
            if (res.action == "none") null else rec to res
        }
    }

    suspend fun runDryRun(context: Context, record: InstalledBpxRecord): Result<BpxDryRunReport> {
        if (record.format != "js") {
            return Result.failure(IllegalStateException("声明式扩展无需脚本试运行"))
        }
        val mount = record.manifest.mounts.firstOrNull { it.slot != "theme.skin" && it.slot != "feed.pipe" }
            ?: return Result.failure(IllegalStateException("没有可执行的脚本插槽"))
        val key = if (mount.slot == "comment.composer") {
            record.manifest.composer?.tabs?.asSequence()
                ?.flatMap { it.keys.asSequence() }
                ?.firstOrNull { it.action == "script" }
                ?: return Result.failure(IllegalStateException("当前键盘没有可试运行的脚本按键"))
        } else null
        val entryOverride = key?.entry?.trim()
        val started = System.nanoTime()
        var emitted = 0
        return invoke(context, record, mount, buildDryRunSampleContext(mount, key?.label), dry = true, entryOverride = entryOverride) { emitted++ }
            .map { raw -> BpxDryRunReport(mount.slot, entryOverride ?: mount.handler(), (System.nanoTime() - started) / 1_000_000, raw, emitted) }
    }

    private fun buildDryRunSampleContext(mount: BpxMount, keyLabel: String?): JsonObject = when (mount.slot) {
        "action.menu" -> {
            val target = requireNotNull(BpxActionTarget.resolve(mount.target))
            if (target == BpxActionTarget.COMMENT) buildJsonObject {
                put("target", JsonPrimitive(target.wire))
                put("comment", buildJsonObject {
                    put("content", JsonPrimitive("测试评论"))
                    put("memberName", JsonPrimitive("示例用户"))
                    put("rpid", JsonPrimitive("10001"))
                })
            } else bpxVideoAction(target, "BV1xx411c7mD", 170001L, 279786L, "测试视频", "示例作者", 1L,
                desc = if (target == BpxActionTarget.DETAIL) "测试简介" else null, positionMs = 32_000L)
        }
        "home.lens" -> buildJsonObject {
            put("candidates", buildJsonArray {
                add(buildJsonObject {
                    put("bvid", JsonPrimitive("BV1xx411c7mD"))
                    put("title", JsonPrimitive("【硬核科普】QuickJS 引擎原理解析"))
                    put("durationSec", JsonPrimitive(920))
                    put("playCount", JsonPrimitive(18500))
                    put("likeCount", JsonPrimitive(2400))
                    put("ownerName", JsonPrimitive("测试UP主"))
                })
            })
            put("consumedBvids", buildJsonArray {})
        }
        "comment.composer" -> buildJsonObject {
            put("keyLabel", JsonPrimitive(requireNotNull(keyLabel)))
            put("draft", JsonPrimitive("1:20 开头 3:05 反转 7:40 总结"))
            put("selection", JsonPrimitive(""))
            put("positionMs", JsonPrimitive(80_000L))
            put("replyTo", JsonPrimitive("示例用户"))
        }
        "channel.feed" -> buildJsonObject {
            put("channelId", JsonPrimitive(mount.id))
            put("page", JsonPrimitive(1))
            put("pageSize", JsonPrimitive(10))
        }
        "search.source" -> buildJsonObject {
            put("query", JsonPrimitive("BiliPai"))
            put("page", JsonPrimitive(1))
            put("pageSize", JsonPrimitive(10))
        }
        "player.control" -> buildJsonObject {
            put("event", JsonPrimitive("player.position"))
            put("bvid", JsonPrimitive("BV1xx411c7mD"))
            put("aid", JsonPrimitive(170001L))
            put("cid", JsonPrimitive(279786L))
            put("durationSec", JsonPrimitive(480))
            put("positionMs", JsonPrimitive(32_000L))
            put("rate", JsonPrimitive(1.0))
            put("isPlaying", JsonPrimitive(true))
        }
        "community.craft" -> buildJsonObject {
            put("bvid", JsonPrimitive("BV1xx411c7mD"))
            put("comments", buildJsonArray {
                add(buildJsonObject {
                    put("rpid", JsonPrimitive("10001"))
                    put("memberName", JsonPrimitive("热心课代表"))
                    put("content", JsonPrimitive("01:20 原理讲解 05:45 性能实测"))
                    put("likeCount", JsonPrimitive(320))
                })
            })
        }
        else -> buildJsonObject {
            put("bvid", JsonPrimitive("BV1xx411c7mD"))
            put("aid", JsonPrimitive(170001L))
            put("cid", JsonPrimitive(279786L))
            put("title", JsonPrimitive("BiliPai Dry-Run 样例视频"))
            put("desc", JsonPrimitive("用于验证扩展输出格式的测试简介"))
            put("ownerName", JsonPrimitive("示例作者"))
            put("ownerMid", JsonPrimitive(1L))
            put("url", JsonPrimitive("https://www.bilibili.com/video/BV1xx411c7mD"))
            put("durationSec", JsonPrimitive(480))
            put("subtitles", buildJsonArray {
                add(buildJsonObject {
                    put("fromSec", JsonPrimitive(10.0))
                    put("toSec", JsonPrimitive(18.0))
                    put("content", JsonPrimitive("大家好，这是一条用于试运行的样例字幕"))
                })
            })
        }
    }

    private fun normalizeDanmakuTimes(items: List<BpxExternalDanmakuItem>): List<BpxExternalDanmakuItem> =
        items.map { item -> item.copy(timeSec = item.resolvedTimeSec()) }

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
