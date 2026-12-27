package com.android.purebilibili.feature.settings.webdav

import java.net.URLDecoder
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import java.net.URI
=======
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.HttpUrl.Companion.toHttpUrl
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.HttpUrl.Companion.toHttpUrl
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.HttpUrl.Companion.toHttpUrl
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.HttpUrl.Companion.toHttpUrl
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.HttpUrl.Companion.toHttpUrl
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.HttpUrl.Companion.toHttpUrl
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import okhttp3.HttpUrl.Companion.toHttpUrl
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import java.nio.charset.StandardCharsets
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.util.Locale
import com.android.purebilibili.R
import com.android.purebilibili.core.util.localizedString

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
private val SNAPSHOT_NAME = Regex("""bilipai-backup-[0-9]{8}-[0-9]{6}\.zip""")
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
private val SNAPSHOT_NAME = Regex("""bilipai-backup-[0-9]{8}-[0-9]{6}\.zip""")
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
private val SNAPSHOT_NAME = Regex("""bilipai-backup-[0-9]{8}-[0-9]{6}\.zip""")
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
private val SNAPSHOT_NAME = Regex("""bilipai-backup-[0-9]{8}-[0-9]{6}\.zip""")
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
private val SNAPSHOT_NAME = Regex("""bilipai-backup-[0-9]{8}-[0-9]{6}\.zip""")
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
private val SNAPSHOT_NAME = Regex("""bilipai-backup-[0-9]{8}-[0-9]{6}\.zip""")
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
private val SNAPSHOT_NAME = Regex("""bilipai-backup-[0-9]{8}-[0-9]{6}\.zip""")
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
private val RESPONSE_BLOCK_REGEX = Regex(
    pattern = "<[^>]*:?response[^>]*>(.*?)</[^>]*:?response>",
    options = setOf(RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE)
)
private val RFC_1123_FORMATTER: DateTimeFormatter = DateTimeFormatter.RFC_1123_DATE_TIME
private val FILE_TIME_FORMATTER: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss", Locale.US)

internal const val DEFAULT_WEBDAV_REMOTE_DIR = "/BiliPai/backups"
internal const val DEFAULT_WEBDAV_MAX_REMOTE_BACKUPS = 7
internal val WEBDAV_RETENTION_PRESETS = listOf(5, 7, 15, 30, 0)

internal fun selectWebDavBackupsToPrune(
    entries: List<WebDavBackupEntry>,
    maxRetained: Int,
): List<WebDavBackupEntry> {
    if (maxRetained <= 0 || entries.size <= maxRetained) return emptyList()
    return entries
        .sortedWith(
            compareByDescending<WebDavBackupEntry> { it.lastModifiedEpochMs }
                .thenByDescending { it.fileName }
        )
        .drop(maxRetained)
}

data class WebDavBackupEntry(
    val fileName: String,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val href: String,
=======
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
    val sizeBytes: Long,
    val lastModifiedEpochMs: Long
)

internal fun ensureWebDavCollectionUrl(url: String): String {
    val trimmed = url.trim()
    if (trimmed.isEmpty()) return trimmed
    return if (trimmed.endsWith("/")) trimmed else "$trimmed/"
}

/**
 * 目录创建决策:多数 WebDAV 服务器对「已存在目录」的 MKCOL 返回 405,
 * 但部分实现(409/412/403 等)会让无条件 MKCOL 直接失败。因此创建前先
 * PROPFIND(Depth: 0)探测:已存在则跳过,404 才创建,探测异常时回退
 * 幂等 MKCOL 并再次确认。
 */
internal enum class WebDavDirectoryAction {
    /** 探测确认已存在,无需创建。 */
    EXISTS,

    /** 探测为 404,需要 MKCOL 创建。 */
    CREATE,

    /** 探测异常(非 404 非成功),回退幂等 MKCOL 并再次确认。 */
    CREATE_OR_VERIFY,
}

internal fun resolveWebDavDirectoryAction(
    probeStatus: Int?,
): WebDavDirectoryAction = when (probeStatus) {
    in setOf(200, 207) -> WebDavDirectoryAction.EXISTS
    404 -> WebDavDirectoryAction.CREATE
    else -> WebDavDirectoryAction.CREATE_OR_VERIFY
}

internal fun resolveWebDavDirectoryProbeError(
    probeStatus: Int,
    url: String,
): String = when (probeStatus) {
    401 -> localizedString(R.string.w16a_wd_401_fmt, "WebDAV 认证失败(401),请检查用户名/密码: $url", url)
    403 -> localizedString(R.string.w16a_wd_403_fmt, "WebDAV 无权限访问该目录(403): $url", url)
    else -> localizedString(R.string.w16a_wd_http_dir_fmt, "无法访问 WebDAV 目录: HTTP $probeStatus ($url)", probeStatus, url)
}

internal fun buildWebDavPropfindBody(): String {
    return """
        <?xml version="1.0" encoding="utf-8"?>
        <d:propfind xmlns:d="DAV:">
          <d:prop>
            <d:getlastmodified/>
            <d:getcontentlength/>
          </d:prop>
        </d:propfind>
    """.trimIndent()
}

internal fun normalizeWebDavBaseUrl(raw: String): String {
    val trimmed = raw.trim()
    if (trimmed.isEmpty()) return ""
    return trimmed.removeSuffix("/")
}

internal fun normalizeWebDavRemoteDir(raw: String): String {
    val parts = raw
        .trim()
        .replace('\\', '/')
        .split('/')
        .map { it.trim() }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        .filter { it.isNotEmpty() }
=======
        .filter { it.isNotEmpty() && it != "." && it != ".." }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        .filter { it.isNotEmpty() && it != "." && it != ".." }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        .filter { it.isNotEmpty() && it != "." && it != ".." }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        .filter { it.isNotEmpty() && it != "." && it != ".." }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        .filter { it.isNotEmpty() && it != "." && it != ".." }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        .filter { it.isNotEmpty() && it != "." && it != ".." }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        .filter { it.isNotEmpty() && it != "." && it != ".." }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    if (parts.isEmpty()) return DEFAULT_WEBDAV_REMOTE_DIR
    return "/" + parts.joinToString("/")
}

internal fun buildWebDavBackupFileName(epochMs: Long): String {
    val time = LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMs), ZoneOffset.UTC)
    return "bilipai-backup-${time.format(FILE_TIME_FORMATTER)}.zip"
}

internal fun parseWebDavBackupEntries(xml: String): List<WebDavBackupEntry> {
    return RESPONSE_BLOCK_REGEX
        .findAll(xml)
        .mapNotNull { match ->
            val block = match.groupValues.getOrNull(1) ?: return@mapNotNull null
            val href = extractXmlTagValue(block, "href") ?: return@mapNotNull null
            val decodedHref = decodeXml(href)
            val fileName = extractFileNameFromHref(decodedHref) ?: return@mapNotNull null
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            if (!fileName.endsWith(".zip", ignoreCase = true)) return@mapNotNull null
=======
            if (!SNAPSHOT_NAME.matches(fileName)) return@mapNotNull null
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            if (!SNAPSHOT_NAME.matches(fileName)) return@mapNotNull null
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            if (!SNAPSHOT_NAME.matches(fileName)) return@mapNotNull null
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            if (!SNAPSHOT_NAME.matches(fileName)) return@mapNotNull null
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            if (!SNAPSHOT_NAME.matches(fileName)) return@mapNotNull null
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            if (!SNAPSHOT_NAME.matches(fileName)) return@mapNotNull null
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            if (!SNAPSHOT_NAME.matches(fileName)) return@mapNotNull null
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

            val size = extractXmlTagValue(block, "getcontentlength")
                ?.trim()
                ?.toLongOrNull()
                ?: 0L
            val lastModifiedMs = parseLastModified(
                raw = extractXmlTagValue(block, "getlastmodified"),
                fileName = fileName
            )

            WebDavBackupEntry(
                fileName = fileName,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                href = decodedHref,
=======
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
                sizeBytes = size,
                lastModifiedEpochMs = lastModifiedMs
            )
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        .distinctBy { it.fileName }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        .distinctBy { it.fileName }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        .distinctBy { it.fileName }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        .distinctBy { it.fileName }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        .distinctBy { it.fileName }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        .distinctBy { it.fileName }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        .distinctBy { it.fileName }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        .sortedWith(compareByDescending<WebDavBackupEntry> { it.lastModifiedEpochMs }
            .thenByDescending { it.fileName })
        .toList()
}

internal fun selectLatestWebDavBackup(entries: List<WebDavBackupEntry>): WebDavBackupEntry? {
    return entries
        .maxWithOrNull(compareBy<WebDavBackupEntry> { it.lastModifiedEpochMs }.thenBy { it.fileName })
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal fun resolveWebDavDownloadUrl(baseUrl: String, hrefOrPath: String): String {
    val candidate = hrefOrPath.trim()
    if (candidate.startsWith("http://") || candidate.startsWith("https://")) {
        return candidate
    }

    val normalizedBase = normalizeWebDavBaseUrl(baseUrl)
    if (candidate.startsWith("/")) {
        val baseUri = URI(normalizedBase)
        val origin = "${baseUri.scheme}://${baseUri.authority}"
        return origin + candidate
    }
    return "$normalizedBase/$candidate"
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
// 远端列表只提供快照文件名，读写均使用本次配置的同一目录。
internal fun webDavSnapshotUrl(config: WebDavBackupConfig, fileName: String): String {
    require(SNAPSHOT_NAME.matches(fileName))
    val directory = normalizeWebDavRemoteDir(config.remoteDir).removePrefix("/")
    return normalizeWebDavBaseUrl(config.baseUrl).toHttpUrl().newBuilder()
        .addPathSegments(directory)
        .addPathSegment(fileName)
        .build().toString()
}

internal fun validWebDavBaseUrl(raw: String): Boolean {
    val url = raw.trim().toHttpUrlOrNull() ?: return false
    return url.username.isEmpty() && url.password.isEmpty() && url.query == null && url.fragment == null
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
}

private fun extractXmlTagValue(block: String, localTagName: String): String? {
    val regex = Regex(
        pattern = "<[^>]*:?$localTagName[^>]*>(.*?)</[^>]*:?$localTagName>",
        options = setOf(RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE)
    )
    val raw = regex.find(block)?.groupValues?.getOrNull(1)?.trim() ?: return null
    return raw.takeIf { it.isNotEmpty() }
}

private fun extractFileNameFromHref(href: String): String? {
    val normalized = href.trim()
    if (normalized.endsWith("/")) return null
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val segment = normalized.substringAfterLast('/', missingDelimiterValue = "")
=======
    val segment = normalized.substringAfterLast('/')
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    val segment = normalized.substringAfterLast('/')
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val segment = normalized.substringAfterLast('/')
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val segment = normalized.substringAfterLast('/')
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val segment = normalized.substringAfterLast('/')
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val segment = normalized.substringAfterLast('/')
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val segment = normalized.substringAfterLast('/')
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    if (segment.isBlank()) return null
    return runCatching {
        URLDecoder.decode(segment, StandardCharsets.UTF_8.name())
    }.getOrDefault(segment)
}

private fun parseLastModified(raw: String?, fileName: String): Long {
    if (!raw.isNullOrBlank()) {
        try {
            return ZonedDateTime.parse(raw.trim(), RFC_1123_FORMATTER).toInstant().toEpochMilli()
        } catch (_: DateTimeParseException) {
            // fall through to filename parsing
        }
    }

    val fileTimePart = fileName
        .removePrefix("bilipai-backup-")
        .removeSuffix(".zip")
    return runCatching {
        LocalDateTime.parse(fileTimePart, FILE_TIME_FORMATTER)
            .toInstant(ZoneOffset.UTC)
            .toEpochMilli()
    }.getOrDefault(0L)
}

private fun decodeXml(raw: String): String {
    return raw
        .replace("&amp;", "&")
        .replace("&lt;", "<")
        .replace("&gt;", ">")
        .replace("&quot;", "\"")
        .replace("&apos;", "'")
}
