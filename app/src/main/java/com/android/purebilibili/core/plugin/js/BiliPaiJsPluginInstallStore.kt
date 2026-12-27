package com.android.purebilibili.core.plugin.js

import android.content.Context
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.plugin.sdk.PluginCapability
import java.io.File
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.plugin.PluginChange
import com.android.purebilibili.core.plugin.PluginFamily
import com.android.purebilibili.core.plugin.PluginLifecycle
import com.android.purebilibili.core.plugin.bpx.BpxOfflineCodec
import com.android.purebilibili.core.plugin.bpx.replaceAtomically
import com.android.purebilibili.plugin.sdk.PluginCapability
import java.io.File
import kotlinx.coroutines.launch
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
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class InstalledBiliPaiJsPlugin(
    val manifest: BiliPaiJsPluginManifest,
    val sourceUrl: String? = null,
    val scriptPath: String,
    val installedAtMillis: Long,
    val enabled: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val grantedCapabilities: Set<PluginCapability> = emptySet()
=======
    val grantedCapabilities: Set<PluginCapability> = emptySet(),
    val sourceSha256: String = "",
    val activationId: String = "",
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val grantedCapabilities: Set<PluginCapability> = emptySet(),
    val sourceSha256: String = "",
    val activationId: String = "",
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val grantedCapabilities: Set<PluginCapability> = emptySet(),
    val sourceSha256: String = "",
    val activationId: String = "",
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val grantedCapabilities: Set<PluginCapability> = emptySet(),
    val sourceSha256: String = "",
    val activationId: String = "",
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val grantedCapabilities: Set<PluginCapability> = emptySet(),
    val sourceSha256: String = "",
    val activationId: String = "",
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
)

class BiliPaiJsPluginInstallStore(
    private val rootDir: File,
    private val clock: () -> Long = { System.currentTimeMillis() }
) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    private var notifyRuntime: (() -> Unit)? = null
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    private var notifyRuntime: (() -> Unit)? = null
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    private var notifyRuntime: (() -> Unit)? = null
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    private var notifyRuntime: (() -> Unit)? = null
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    private var notifyRuntime: (() -> Unit)? = null
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private val metadataDir = File(rootDir, "installed")
    private val packageDir = File(rootDir, "packages")
    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true
        encodeDefaults = true
    }

    fun installPlugin(
        manifest: BiliPaiJsPluginManifest,
        script: String,
        sourceUrl: String?,
        grantedCapabilities: Set<PluginCapability>
    ): Result<InstalledBiliPaiJsPlugin> = runCatching {
        validateBiliPaiJsPluginManifest(manifest)?.let { error ->
            throw IllegalArgumentException(error)
        }
        val pluginDir = File(packageDir, manifest.id)
        pluginDir.mkdirs()
        metadataDir.mkdirs()
        val scriptFile = File(pluginDir, "plugin.js")
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        scriptFile.writeText(script, Charsets.UTF_8)
=======
        val previous = scriptFile.takeIf { it.isFile }?.readText()
        val wasEnabled = readInstalled(manifest.id)?.enabled == true
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        val previous = scriptFile.takeIf { it.isFile }?.readText()
        val wasEnabled = readInstalled(manifest.id)?.enabled == true
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val previous = scriptFile.takeIf { it.isFile }?.readText()
        val wasEnabled = readInstalled(manifest.id)?.enabled == true
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val previous = scriptFile.takeIf { it.isFile }?.readText()
        val wasEnabled = readInstalled(manifest.id)?.enabled == true
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val previous = scriptFile.takeIf { it.isFile }?.readText()
        val wasEnabled = readInstalled(manifest.id)?.enabled == true
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val installed = InstalledBiliPaiJsPlugin(
            manifest = manifest,
            sourceUrl = sourceUrl,
            scriptPath = scriptFile.absolutePath,
            installedAtMillis = clock(),
            enabled = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            grantedCapabilities = grantedCapabilities intersect manifest.permissions
        )
        writeInstalled(installed)
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            sourceSha256 = BpxOfflineCodec.sha256Hex(script.toByteArray()),
            activationId = java.util.UUID.randomUUID().toString(),
            grantedCapabilities = grantedCapabilities intersect manifest.permissions
        )
        scriptFile.replaceAtomically(script)
        try {
            writeInstalled(installed)
        } catch (failure: Exception) {
            if (previous != null) scriptFile.replaceAtomically(previous) else scriptFile.delete()
            throw failure
        }
        notifyRuntime?.invoke()
        PluginLifecycle.journal.publish(PluginFamily.JS, manifest.id,
            if (previous == null) PluginChange.INSTALLED else PluginChange.UPDATED)
        if (wasEnabled) PluginLifecycle.journal.publish(PluginFamily.JS, manifest.id, PluginChange.DISABLED)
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
        installed
    }

    fun listInstalledPlugins(): List<InstalledBiliPaiJsPlugin> {
        return metadataDir
            .takeIf { it.exists() }
            ?.listFiles { file -> file.isFile && file.extension == "json" }
            .orEmpty()
            .mapNotNull { file -> readInstalled(file.nameWithoutExtension) }
            .sortedBy { it.manifest.title }
    }

    fun readScript(installed: InstalledBiliPaiJsPlugin): Result<String> = runCatching {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        File(installed.scriptPath).readText(Charsets.UTF_8)
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val bytes = File(installed.scriptPath).readBytes()
        require(installed.sourceSha256.isEmpty() || BpxOfflineCodec.sha256Hex(bytes) == installed.sourceSha256) {
            "插件已被替换或源码校验失败，请重新打开"
        }
        bytes.decodeToString()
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

    fun setEnabled(pluginId: String, enabled: Boolean): InstalledBiliPaiJsPlugin? {
        val installed = readInstalled(pluginId) ?: return null
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val updated = installed.copy(enabled = enabled)
        writeInstalled(updated)
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        if (installed.enabled == enabled) return installed
        val updated = installed.copy(enabled = enabled, activationId = java.util.UUID.randomUUID().toString())
        writeInstalled(updated)
        notifyRuntime?.invoke()
        PluginLifecycle.journal.publish(PluginFamily.JS, pluginId, PluginChange.toggle(enabled))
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
        return updated
    }

    fun removePlugin(pluginId: String): Boolean {
        val installed = readInstalled(pluginId) ?: return false
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        File(installed.scriptPath).delete()
        File(packageDir, pluginId).deleteRecursively()
        metadataFile(pluginId).delete()
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        if (!metadataFile(pluginId).delete()) return false
        File(packageDir, installed.manifest.id).deleteRecursively()
        notifyRuntime?.invoke()
        PluginLifecycle.journal.publish(PluginFamily.JS, pluginId, PluginChange.REMOVED)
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
        return true
    }

    fun readInstalled(pluginId: String): InstalledBiliPaiJsPlugin? {
        val file = metadataFile(pluginId)
        if (!file.exists()) return null
        return runCatching {
            val installed = json.decodeFromString(InstalledBiliPaiJsPlugin.serializer(), file.readText(Charsets.UTF_8))
            require(installed.manifest.id == pluginId && validateBiliPaiJsPluginManifest(installed.manifest) == null)
            // 安装记录可能来自另一台设备，脚本始终从当前应用的安装目录读取。
            installed.copy(scriptPath = File(File(packageDir, pluginId), "plugin.js").absolutePath)
        }.getOrNull()
    }

    private fun writeInstalled(installed: InstalledBiliPaiJsPlugin) {
        metadataDir.mkdirs()
        metadataFile(installed.manifest.id)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            .writeText(json.encodeToString(InstalledBiliPaiJsPlugin.serializer(), installed), Charsets.UTF_8)
=======
            .replaceAtomically(json.encodeToString(InstalledBiliPaiJsPlugin.serializer(), installed))
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            .replaceAtomically(json.encodeToString(InstalledBiliPaiJsPlugin.serializer(), installed))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            .replaceAtomically(json.encodeToString(InstalledBiliPaiJsPlugin.serializer(), installed))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            .replaceAtomically(json.encodeToString(InstalledBiliPaiJsPlugin.serializer(), installed))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            .replaceAtomically(json.encodeToString(InstalledBiliPaiJsPlugin.serializer(), installed))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    private fun metadataFile(pluginId: String): File {
        return File(metadataDir, "$pluginId.json")
    }

    companion object {
        fun createDefault(context: Context): BiliPaiJsPluginInstallStore {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            return BiliPaiJsPluginInstallStore(File(context.filesDir, "bilipai_js_plugins"))
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            return BiliPaiJsPluginInstallStore(File(context.filesDir, "bilipai_js_plugins")).apply {
                notifyRuntime = {
                    com.android.purebilibili.core.coroutines.AppScope.ioScope.launch {
                        com.android.purebilibili.core.plugin.web.WebSandboxClient.cancelExpired()
                    }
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
        }
    }
}
