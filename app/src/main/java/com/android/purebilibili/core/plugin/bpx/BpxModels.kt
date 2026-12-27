package com.android.purebilibili.core.plugin.bpx

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.plugin.json.Rule
import kotlinx.serialization.Serializable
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
import com.android.purebilibili.R
import com.android.purebilibili.core.plugin.json.Rule
import com.android.purebilibili.core.util.localizedString
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonEncoder
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.longOrNull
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

@Serializable
data class BpxAuthor(
    val name: String,
    val biliMid: Long? = null,
    val github: String? = null,
    val bio: String? = null,
    val avatar: String? = null,
)

@Serializable
data class BpxMount(
    val slot: String,
    val id: String = "main",
    val title: String = "",
    val entry: String? = null,
    val mode: String? = null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val target: String? = null,
    val priority: Int = 0,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val target: String? = null,
    val priority: Int = 0,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val target: String? = null,
    val priority: Int = 0,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val target: String? = null,
    val priority: Int = 0,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val target: String? = null,
    val priority: Int = 0,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
)

@Serializable
data class BpxPermissions(
    val videoContext: List<String> = emptyList(),
    val networkDomains: List<String> = emptyList(),
    val storage: Boolean = false,
    val externalPlayback: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val clipboardWrite: Boolean = false,
    val openExternalLink: Boolean = false,
    val draftRead: Boolean = false,
    val playerControl: Boolean = false,
    val events: List<String> = emptyList(),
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

@Serializable
data class BpxSettingOption(
    val label: String,
    val value: String,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
)

@Serializable
data class BpxSettingField(
    val key: String,
    val type: String,
    val title: String,
    val description: String? = null,
    val required: Boolean = false,
    val placeholder: String? = null,
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val description: String? = null,
)

@Serializable
data class BpxSettingVisibility(
    val key: String,
    val equals: String,
)

/**
 * 原生声明式设置项 DSL（支持 MD3 / Miuix / 液态玻璃三路径自动渲染）：
 * `type` 支持：`header`、`divider`、`switch`、`segment`、`select`、`slider`、`text`、`secret`、`stringList`。
 */
@Serializable
data class BpxSettingField(
    val key: String,
    val type: String,
    val title: String = "",
    val description: String? = null,
    val required: Boolean = false,
    val placeholder: String? = null,
    val default: JsonElement? = null,
    val min: Double? = null,
    val max: Double? = null,
    val step: Double? = null,
    val unit: String? = null,
    val multiline: Boolean = false,
    val visibleWhen: BpxSettingVisibility? = null,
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
    val options: List<BpxSettingOption> = emptyList(),
)

@Serializable
data class BpxSkinModePalette(
    val topAtmosphereTint: String? = null,
    val topForegroundTint: String? = null,
    val bottomBarTrimTint: String? = null,
    val bottomBarIconTint: String? = null,
    val bottomBarSelectedTint: String? = null,
    val seekbarAccent: String? = null,
)

@Serializable
data class BpxLiquidGlassPalette(
    val surfaceTint: String? = null,
    val refractionAccent: String? = null,
    val tintOpacity: Float? = null,
)

@Serializable
data class BpxSkinTokens(
    val light: BpxSkinModePalette? = null,
    val dark: BpxSkinModePalette? = null,
    val liquidGlass: BpxLiquidGlassPalette? = null,
)

@Serializable
data class BpxSkinSpec(
    val surfaces: List<String> = listOf("HOME_TOP_CHROME", "HOME_BOTTOM_BAR"),
    val tokens: BpxSkinTokens = BpxSkinTokens(),
)

@Serializable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
data class BpxManifest(
    val bpxVersion: Int = 1,
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
data class BpxComposerKey(
    val label: String,
    val insert: String = "",
    val action: String = "insert",
    val span: Int = 1,
    val hint: String? = null,
    val style: String = "normal",
    val imageUrl: String? = null,
    val variants: List<String> = emptyList(),
    val entry: String? = null,
)

@Serializable
data class BpxComposerChoice(
    val label: String,
    val insertText: String? = null,
    val replaceText: String? = null,
    val imageUrl: String? = null,
    val hint: String? = null,
)

@Serializable
data class BpxComposerTransformResult(
    val replaceText: String? = null,
    val insertText: String? = null,
    val toast: String? = null,
    val choices: List<BpxComposerChoice> = emptyList(),
)

data class BpxComposerVideoContext(
    val bvid: String = "",
    val aid: Long = 0L,
    val cid: Long = 0L,
    val title: String = "",
    val desc: String = "",
    val ownerName: String = "",
    val ownerMid: Long = 0L,
    val durationSec: Long = 0L,
    val url: String = "",
)

@Serializable
data class BpxComposerTab(
    val id: String,
    val title: String,
    val layout: String = "keyboard",
    val columns: Int = 4,
    val keys: List<BpxComposerKey> = emptyList(),
    val settingsKey: String? = null,
)

@Serializable
data class BpxComposerSpec(
    val tabs: List<BpxComposerTab> = emptyList(),
)

@Serializable
data class BpxManifest(
    val bpxVersion: Int = 2,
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
    val id: String,
    val name: String,
    val version: String = "1.0.0",
    val description: String = "",
    val license: String? = null,
    val licenseNote: String? = null,
    val author: BpxAuthor,
    val mounts: List<BpxMount> = emptyList(),
    val permissions: BpxPermissions = BpxPermissions(),
    val settings: List<BpxSettingField> = emptyList(),
    val rules: List<Rule> = emptyList(),
    val skin: BpxSkinSpec? = null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
)

@Serializable
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val composer: BpxComposerSpec? = null,
    val minAppVersionCode: Int = 1,
)

@Serializable
enum class BpxTrustStatus {
    OFFICIAL_REGISTRY,
    SIGNATURE_VERIFIED,
    COMMUNITY_UNVERIFIED,
    LOCAL_UNVERIFIED,
    SIGNATURE_INVALID,
}

@Serializable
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
data class InstalledBpxRecord(
    val manifest: BpxManifest,
    val format: String,
    val sha256: String,
    val sourceFileName: String,
    val installedAtMs: Long,
    val enabled: Boolean = true,
    val trippedCount: Int = 0,
    val settingValues: Map<String, String> = emptyMap(),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
)
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val lastError: String? = null,
    val lastErrorAtMs: Long? = null,
    val sealedSecrets: String? = null,
    val storageNamespace: String = "",
    val activationId: String = "",
    val sourceOrigin: String = "local",
    val trustStatus: BpxTrustStatus = BpxTrustStatus.LOCAL_UNVERIFIED,
    val signerFingerprint: String? = null,
) {
    val isTripped: Boolean
        get() = trippedCount >= 3 && !enabled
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

data class BpxPreviewPackage(
    val manifest: BpxManifest,
    val format: String,
    val rawSource: String,
    val sha256: String,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
) {
    fun slotDisplayLabels(): List<String> = manifest.mounts.map { mount ->
        val slotLabel = when (mount.slot) {
            "feed.pipe" -> localizedString(R.string.w17_bpx_mount_feed, "首页推荐/搜索卡片管线")
            "detail.companion" -> localizedString(R.string.w17_bpx_mount_detail, "视频详情页伴侣胶囊与半屏面板")
            "player.track" -> localizedString(R.string.w17_bpx_mount_player, "播放器进度条区间与外挂弹幕/字幕轨")
            "home.lens" -> localizedString(R.string.w17_bpx_mount_top, "首页顶栏算法透镜/频道 Tab")
            "community.craft" -> localizedString(R.string.w17_bpx_mount_cmt, "视频评论区置顶提炼与净化")
            "theme.skin" -> localizedString(R.string.w17_bpx_mount_skin, "三材质（MD3 / Miuix / 液态玻璃）光学主题")
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val sourceOrigin: String = "local",
    val trustStatus: BpxTrustStatus = BpxTrustStatus.LOCAL_UNVERIFIED,
    val signerFingerprint: String? = null,
    val changelog: String? = null,
    val sourceFileName: String? = null,
) {
    fun slotDisplayLabels(): List<String> = manifest.mounts.map { mount ->
        val slotLabel = when (mount.slot) {
            "feed.pipe" -> localizedString(R.string.w17_bpx_mount_feed, "信息流过滤规则（feed.pipe）")
            "detail.companion" -> localizedString(R.string.w17_bpx_mount_detail, "视频详情伴侣面板（detail.companion）")
            "player.track" -> localizedString(R.string.w17_bpx_mount_player, "播放器章节/字幕/弹幕轨（player.track）")
            "player.control" -> "播放器事件与受控操作（player.control）"
            "home.lens" -> localizedString(R.string.w17_bpx_mount_top, "首页推荐重排（home.lens）")
            "channel.feed" -> "独立频道内容源（channel.feed）"
            "search.source" -> "聚合搜索源（search.source）"
            "community.craft" -> localizedString(R.string.w17_bpx_mount_cmt, "评论区摘要与折叠（community.craft）")
            "comment.composer" -> "评论输入扩展键盘与表情包（comment.composer）"
            "theme.skin" -> localizedString(R.string.w17_bpx_mount_skin, "界面三材质配色主题（theme.skin）")
            "action.menu" -> when (BpxActionTarget.resolve(mount.target)) {
                BpxActionTarget.CARD -> localizedString(R.string.bpx_video_card, "视频卡片")
                BpxActionTarget.RELATED -> localizedString(R.string.bpx_related_video, "相关推荐")
                BpxActionTarget.PLAYER -> localizedString(R.string.bpx_player_more, "播放器更多")
                BpxActionTarget.COMMENT -> localizedString(R.string.bpx_comment, "评论菜单")
                else -> localizedString(R.string.bpx_video_detail, "视频详情")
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
            else -> mount.slot
        }
        if (mount.title.isNotBlank()) "$slotLabel（${mount.title}）" else slotLabel
    }
}

// ============ Runtime Slot Output Contracts ============

@Serializable
data class BpxTimestampAnchor(
    val timeSec: Double = 0.0,
    val label: String = "",
    val summary: String? = null,
)

@Serializable
data class BpxKvRow(
    val label: String = "",
    val value: String = "",
)

@Serializable
data class BpxActionButton(
    val id: String = "",
    val label: String = "",
    val copyText: String? = null,
    val openUri: String? = null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val seekSec: Double? = null,
    val callbackAction: String? = null,
    val callbackPayload: String? = null,
    val navigate: String? = null,
)

@Serializable
data class BpxFormField(
    val key: String = "",
    val type: String = "text", // "text" | "textarea" | "switch" | "select"
    val label: String = "",
    val placeholder: String? = null,
    val default: String? = null,
    val required: Boolean = false,
    val options: List<BpxSettingOption> = emptyList(),
)

@Serializable
data class BpxListItem(
    val id: String = "",
    val title: String = "",
    val subtitle: String? = null,
    val badge: String? = null,
    val meta: String? = null,
    val seekSec: Double? = null,
    val copyText: String? = null,
    val openUri: String? = null,
    val callbackAction: String? = null,
    val callbackPayload: String? = null,
    val navigate: String? = null,
)

@Serializable
data class BpxImageCardItem(
    val id: String = "",
    val title: String = "",
    val subtitle: String? = null,
    val imageUrl: String? = null,
    val badge: String? = null,
    val meta: String? = null,
    val seekSec: Double? = null,
    val copyText: String? = null,
    val openUri: String? = null,
    val callbackAction: String? = null,
    val callbackPayload: String? = null,
    val navigate: String? = null,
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

@Serializable
data class BpxSheetBlock(
    val type: String,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val title: String? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val title: String? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val title: String? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val title: String? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val title: String? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val content: String? = null,
    val items: List<BpxTimestampAnchor> = emptyList(),
    val rows: List<BpxKvRow> = emptyList(),
    val buttons: List<BpxActionButton> = emptyList(),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val headers: List<String> = emptyList(),
    val tableRows: List<List<String>> = emptyList(),
    val formFields: List<BpxFormField> = emptyList(),
    val submitLabel: String? = null,
    val callbackAction: String? = null,
    val listItems: List<BpxListItem> = emptyList(),
    val cards: List<BpxImageCardItem> = emptyList(),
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

@Serializable
data class BpxSheetDocument(
    val blocks: List<BpxSheetBlock> = emptyList(),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val title: String? = null,
    val pageId: String? = null,
    val navigation: String? = null, // "replace" | "push" | "pop"
)

// ============ P1 Channel Feed, Search Source & Controlled Player Control ============

@Serializable
data class BpxFeedItem(
    val id: String = "",
    val title: String = "",
    val subtitle: String? = null,
    val authorName: String? = null,
    val coverUrl: String? = null,
    val openUri: String? = null,
    val bvid: String? = null,
    val durationSec: Long? = null,
    val badge: String? = null,
    val publishedAt: String? = null,
)

@Serializable
data class BpxChannelFeedResult(
    val items: List<BpxFeedItem> = emptyList(),
    val hasMore: Boolean = false,
    val nextCursor: String? = null,
    val emptyHint: String? = null,
)

@Serializable
data class BpxSearchSourceResult(
    val items: List<BpxFeedItem> = emptyList(),
    val hasMore: Boolean = false,
    val total: Int? = null,
)

@Serializable
data class BpxPlayerControlResult(
    val action: String = "none", // "none" | "seek" | "setRate" | "pause" | "toast"
    val seekSec: Double? = null,
    val playbackRate: Float? = null,
    val toast: String? = null,
    val reason: String? = null,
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

@Serializable
data class BpxPinnedCommentCard(
    val title: String = localizedString(R.string.w17_bpx_cmt_digest, "评论提炼速览"),
    val summary: String? = null,
    val timestamps: List<BpxTimestampAnchor> = emptyList(),
)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
@Serializable
data class BpxCommentCraftResult(
    val pinnedCard: BpxPinnedCommentCard? = null,
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/** Accepts both legacy JS numbers and exact decimal strings for Bilibili reply IDs (> 2^53 - 1). */
internal object FlexibleRpidListSerializer : KSerializer<List<Long>> {
    private val delegate = ListSerializer(JsonPrimitive.serializer())
    override val descriptor: SerialDescriptor = delegate.descriptor

    override fun deserialize(decoder: Decoder): List<Long> {
        val jsonDecoder = decoder as? JsonDecoder
            ?: error("FlexibleRpidListSerializer only supports JSON")
        val array = jsonDecoder.decodeJsonElement() as? JsonArray ?: return emptyList()
        return array.mapNotNull { element ->
            val primitive = element as? JsonPrimitive ?: return@mapNotNull null
            if (primitive.isString) {
                primitive.content.trim().toLongOrNull()
            } else {
                primitive.longOrNull ?: primitive.content.trim().toLongOrNull()
            }
        }
    }

    override fun serialize(encoder: Encoder, value: List<Long>) {
        val jsonEncoder = encoder as? JsonEncoder
            ?: error("FlexibleRpidListSerializer only supports JSON")
        jsonEncoder.encodeJsonElement(JsonArray(value.map { JsonPrimitive(it.toString()) }))
    }
}

@Serializable
data class BpxCommentCraftResult(
    val pinnedCard: BpxPinnedCommentCard? = null,
    @Serializable(with = FlexibleRpidListSerializer::class)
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
    val foldRpids: List<Long> = emptyList(),
)

@Serializable
data class BpxLensScoreItem(
    val bvid: String = "",
    val score: Double = 0.0,
    val reasonBadge: String? = null,
)

@Serializable
data class BpxExternalDanmakuItem(
    val timeSec: Double = 0.0,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val text: String = "",
    val color: String? = null,
    val mode: String = "scroll",
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val timeMs: Long? = null,
    val text: String = "",
    val color: String? = null,
    val mode: String = "scroll",
) {
    fun resolvedTimeSec(): Double = when {
        timeMs != null && timeMs >= 0L && timeSec == 0.0 -> timeMs / 1000.0
        timeSec >= 0.0 -> timeSec
        timeMs != null && timeMs >= 0L -> timeMs / 1000.0
        else -> 0.0
    }
}

@Serializable
data class BpxPlayerMarkerItem(
    val startSec: Double = 0.0,
    val endSec: Double? = null,
    val label: String = "",
    val color: String? = null,
)

@Serializable
data class BpxExternalSubtitleCue(
    val fromSec: Double = 0.0,
    val toSec: Double = 0.0,
    val content: String = "",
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

@Serializable
data class BpxPlayerTrackResult(
    val danmaku: List<BpxExternalDanmakuItem> = emptyList(),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val markers: List<BpxPlayerMarkerItem> = emptyList(),
    val subtitles: List<BpxExternalSubtitleCue> = emptyList(),
)

@Serializable
data class BpxActionMenuResult(
    val toast: String? = null,
    val copyText: String? = null,
    val openUri: String? = null,
    val sheet: BpxSheetDocument? = null,
)

data class BpxDryRunReport(
    val slot: String,
    val entryFunction: String,
    val durationMs: Long,
    val rawOutputJson: String,
    val emittedCount: Int = 0,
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

// ============ Decentralized Static Registry (registry.json) ============

@Serializable
data class BpxRegistryMaintainer(
    val name: String = "",
    val biliMid: Long? = null,
    val url: String? = null,
)

@Serializable
data class BpxRegistryExtensionEntry(
    val id: String,
    val name: String,
    val version: String,
    val minAppVersionCode: Int = 1,
    val slots: List<String> = emptyList(),
    val description: String = "",
    val downloadUrl: String,
    val sha256: String = "",
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val signature: String? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val signature: String? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val signature: String? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val signature: String? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val signature: String? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val authorName: String = "",
    val authorBiliMid: Long? = null,
    val changelog: String = "",
)

@Serializable
data class BpxRegistryManifest(
    val registryVersion: Int = 1,
    val name: String,
    val maintainer: BpxRegistryMaintainer = BpxRegistryMaintainer(),
    val updatedAt: String = "",
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val publicKeyPem: String? = null,
    val revokedIds: List<String> = emptyList(),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val publicKeyPem: String? = null,
    val revokedIds: List<String> = emptyList(),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val publicKeyPem: String? = null,
    val revokedIds: List<String> = emptyList(),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val publicKeyPem: String? = null,
    val revokedIds: List<String> = emptyList(),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val publicKeyPem: String? = null,
    val revokedIds: List<String> = emptyList(),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val extensions: List<BpxRegistryExtensionEntry> = emptyList(),
)
