package com.android.purebilibili.feature.settings.backup

import androidx.datastore.preferences.core.PreferencesFileSerializer
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.preferencesOf
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.datastore.preferences.core.stringPreferencesKey
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.datastore.preferences.core.stringPreferencesKey
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.datastore.preferences.core.stringPreferencesKey
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.datastore.preferences.core.stringPreferencesKey
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.plugin.js.BiliPaiJsModule
import com.android.purebilibili.core.plugin.js.BiliPaiJsPluginInstallStore
import com.android.purebilibili.core.plugin.js.BiliPaiJsPluginManifest
import kotlinx.coroutines.test.runTest
import java.io.ByteArrayOutputStream
import java.io.File
import java.nio.file.Files
import java.time.ZoneOffset
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import java.util.zip.ZipInputStream
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import java.util.zip.ZipInputStream
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import java.util.zip.ZipInputStream
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import java.util.zip.ZipInputStream
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class AppBackupArchiveEngineTest {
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
    private val label = stringPreferencesKey("label")
    private val legacyKey = stringPreferencesKey("settings_ai_api_key")

    private suspend fun settingsBytes(value: String): ByteArray {
        val output = ByteArrayOutputStream()
        PreferencesFileSerializer.writeTo(preferencesOf(label to value, legacyKey to "legacy-secret"), output)
        return output.toByteArray()
    }

    private suspend fun restoredLabel(files: File): String? {
        val prefs = File(files, "datastore/settings_prefs.preferences_pb").inputStream().use {
            PreferencesFileSerializer.readFrom(it)
        }
        assertNull(prefs[legacyKey])
        return prefs[label]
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

    @Test
    fun `round trip archives and restores settings plugins and personal keepsakes`() = runTest {
        val srcRoot = Files.createTempDirectory("bilipai_backup_src").toFile()
        val dstRoot = Files.createTempDirectory("bilipai_backup_dst").toFile()
        try {
            val srcFiles = File(srcRoot, "files").apply { mkdirs() }
            val srcPrefs = File(srcRoot, "shared_prefs").apply { mkdirs() }
            File(srcFiles, "datastore/settings_prefs.preferences_pb").apply {
                parentFile?.mkdirs()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                writeText("settings-pb-v2")
=======
                writeBytes(settingsBytes("settings-pb-v2"))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                writeBytes(settingsBytes("settings-pb-v2"))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                writeBytes(settingsBytes("settings-pb-v2"))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                writeBytes(settingsBytes("settings-pb-v2"))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            }
            File(srcFiles, "settings-profiles/custom.json").apply {
                parentFile?.mkdirs()
                writeText("""{"name":"custom"}""")
            }
            File(srcFiles, "json_plugins/demo.json").apply {
                parentFile?.mkdirs()
                writeText("""{"id":"demo"}""")
            }
            File(srcPrefs, "completion_keepsakes.xml").writeText("<map><string name=\"records_1\">ok</string></map>")
            // Sensitive credentials must never be included
            File(srcPrefs, "token_prefs.xml").writeText("<map><string name=\"cookie\">secret</string></map>")

            val srcEngine = AppBackupArchiveEngine(srcFiles, srcPrefs, "7.0.0")
            val archiveBytes = srcEngine.createArchive(nowEpochMs = 1_767_225_600_000L)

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
            ZipInputStream(archiveBytes.inputStream()).use { zip ->
                val entry = generateSequence { zip.nextEntry }.first { it.name == "datastore/settings_prefs.preferences_pb" }
                val exported = PreferencesFileSerializer.readFrom(zip.readBytes().inputStream())
                assertNull(exported[legacyKey], entry.name)
                assertEquals("settings-pb-v2", exported[label])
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
            val dstFiles = File(dstRoot, "files").apply { mkdirs() }
            val dstPrefs = File(dstRoot, "shared_prefs").apply { mkdirs() }
            val dstEngine = AppBackupArchiveEngine(dstFiles, dstPrefs, "7.0.0")

            val inspection = dstEngine.inspectArchive(archiveBytes)
            assertFalse(inspection.isLegacyV1)
            assertNotNull(inspection.manifest)
            assertEquals(4, inspection.restorableEntryCount)
            assertEquals(AppBackupScope.entries.toSet(), inspection.detectedScopes)

            val report = dstEngine.restoreArchive(archiveBytes)
            assertEquals(4, report.restoredCount)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            assertEquals("settings-pb-v2", File(dstFiles, "datastore/settings_prefs.preferences_pb").readText())
=======
            assertEquals("settings-pb-v2", restoredLabel(dstFiles))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            assertEquals("settings-pb-v2", restoredLabel(dstFiles))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            assertEquals("settings-pb-v2", restoredLabel(dstFiles))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            assertEquals("settings-pb-v2", restoredLabel(dstFiles))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            assertEquals("""{"name":"custom"}""", File(dstFiles, "settings-profiles/custom.json").readText())
            assertEquals("""{"id":"demo"}""", File(dstFiles, "json_plugins/demo.json").readText())
            assertTrue(File(dstPrefs, "completion_keepsakes.xml").readText().contains("records_1"))
            assertFalse(File(dstPrefs, "token_prefs.xml").exists())
        } finally {
            srcRoot.deleteRecursively()
            dstRoot.deleteRecursively()
        }
    }

    @Test
    fun `selective scope restore only overwrites chosen scope`() = runTest {
        val srcRoot = Files.createTempDirectory("bilipai_backup_sel_src").toFile()
        val dstRoot = Files.createTempDirectory("bilipai_backup_sel_dst").toFile()
        try {
            val srcFiles = File(srcRoot, "files").apply { mkdirs() }
            val srcPrefs = File(srcRoot, "shared_prefs").apply { mkdirs() }
            File(srcFiles, "datastore/settings_prefs.preferences_pb").apply {
                parentFile?.mkdirs()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                writeText("new-settings")
=======
                writeBytes(settingsBytes("new-settings"))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                writeBytes(settingsBytes("new-settings"))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                writeBytes(settingsBytes("new-settings"))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                writeBytes(settingsBytes("new-settings"))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            }
            File(srcPrefs, "completion_keepsakes.xml").writeText("new-keepsakes")

            val archive = AppBackupArchiveEngine(srcFiles, srcPrefs, "7.0.0").createArchive()

            val dstFiles = File(dstRoot, "files").apply { mkdirs() }
            val dstPrefs = File(dstRoot, "shared_prefs").apply { mkdirs() }
            File(dstFiles, "datastore/settings_prefs.preferences_pb").apply {
                parentFile?.mkdirs()
                writeText("existing-settings")
            }

            val report = AppBackupArchiveEngine(dstFiles, dstPrefs, "7.0.0").restoreArchive(
                zipBytes = archive,
                allowedScopes = setOf(AppBackupScope.PERSONAL),
            )

            assertEquals(1, report.restoredCount)
            assertEquals(setOf(AppBackupScope.PERSONAL), report.restoredScopes)
            assertEquals("existing-settings", File(dstFiles, "datastore/settings_prefs.preferences_pb").readText())
            assertEquals("new-keepsakes", File(dstPrefs, "completion_keepsakes.xml").readText())
        } finally {
            srcRoot.deleteRecursively()
            dstRoot.deleteRecursively()
        }
    }

    @Test
    fun `rejects path traversal and sensitive credential entries while remaining compatible with v1`() = runTest {
        assertNull(classifyBackupEntryScope("../escape.xml"))
        assertNull(classifyBackupEntryScope("/etc/passwd"))
        assertNull(classifyBackupEntryScope("datastore/webdav_backup_prefs.preferences_pb"))
        assertNull(classifyBackupEntryScope("shared_prefs/token_prefs.xml"))
        assertEquals(AppBackupScope.SETTINGS, classifyBackupEntryScope("datastore/settings_prefs.preferences_pb"))
        assertEquals(AppBackupScope.PERSONAL, classifyBackupEntryScope("shared_prefs/completion_keepsakes.xml"))

        val legacyZip = ByteArrayOutputStream().apply {
            ZipOutputStream(this).use { zip ->
                zip.putNextEntry(ZipEntry("datastore/settings_prefs.preferences_pb"))
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                zip.write("legacy-pb".toByteArray())
=======
                zip.write(settingsBytes("legacy-pb"))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                zip.write(settingsBytes("legacy-pb"))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                zip.write(settingsBytes("legacy-pb"))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                zip.write(settingsBytes("legacy-pb"))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                zip.closeEntry()
                zip.putNextEntry(ZipEntry("../evil.txt"))
                zip.write("nope".toByteArray())
                zip.closeEntry()
            }
        }.toByteArray()

        val dstRoot = Files.createTempDirectory("bilipai_backup_legacy").toFile()
        try {
            val dstFiles = File(dstRoot, "files").apply { mkdirs() }
            val dstPrefs = File(dstRoot, "shared_prefs").apply { mkdirs() }
            val engine = AppBackupArchiveEngine(dstFiles, dstPrefs, "7.0.0")

            val inspection = engine.inspectArchive(legacyZip)
            assertTrue(inspection.isLegacyV1)
            assertEquals(1, inspection.restorableEntryCount)

            val report = engine.restoreArchive(legacyZip)
            assertEquals(1, report.restoredCount)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            assertEquals("legacy-pb", File(dstFiles, "datastore/settings_prefs.preferences_pb").readText())
=======
            assertEquals("legacy-pb", restoredLabel(dstFiles))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            assertEquals("legacy-pb", restoredLabel(dstFiles))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            assertEquals("legacy-pb", restoredLabel(dstFiles))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            assertEquals("legacy-pb", restoredLabel(dstFiles))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            assertFalse(File(dstRoot, "evil.txt").exists())
        } finally {
            dstRoot.deleteRecursively()
        }
    }

    @Test
    fun `restore rolls back an earlier replacement when a later file cannot be installed`() = runTest {
        val root = Files.createTempDirectory("bilipai_backup_rollback").toFile()
        try {
            val source = File(root, "source")
            val target = File(root, "target")
            val oldSettings = File(target, "datastore/settings_prefs.preferences_pb").apply {
                parentFile?.mkdirs()
                writeText("old settings")
            }
            File(target, "json_plugins").writeText("blocks creating the plugin directory")
            File(source, "datastore/settings_prefs.preferences_pb").apply {
                parentFile?.mkdirs()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                writeText("new settings")
=======
                writeBytes(settingsBytes("new settings"))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                writeBytes(settingsBytes("new settings"))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                writeBytes(settingsBytes("new settings"))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                writeBytes(settingsBytes("new settings"))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            }
            File(source, "json_plugins/demo.json").apply {
                parentFile?.mkdirs()
                writeText("{}")
            }

            val archive = AppBackupArchiveEngine(source, File(root, "source-prefs"), "7.0.0").createArchive()
            assertFailsWith<java.io.IOException> {
                AppBackupArchiveEngine(target, File(root, "target-prefs"), "7.0.0").restoreArchive(archive)
            }
            assertEquals("old settings", oldSettings.readText())
        } finally {
            root.deleteRecursively()
        }
    }

    @Test
    fun `settings backup hands privacy choices to the active preference store`() = runTest {
        val root = Files.createTempDirectory("bilipai_settings_backup").toFile()
        try {
            val source = File(root, "source")
            val target = File(root, "target")
            val analytics = booleanPreferencesKey("analytics_enabled")
            val crash = booleanPreferencesKey("crash_tracking_enabled")
            val privacy = booleanPreferencesKey("privacy_mode_enabled")
            val archiveSettings = preferencesOf(analytics to false, crash to false, privacy to true)
            val sourceSettings = File(source, "datastore/settings_prefs.preferences_pb")
            sourceSettings.parentFile?.mkdirs()
            sourceSettings.outputStream().use { PreferencesFileSerializer.writeTo(archiveSettings, it) }
            val archive = AppBackupArchiveEngine(source, File(root, "source-prefs"), "7.0.0").createArchive()

            var activePreferences = preferencesOf(analytics to true, crash to true, privacy to false)
            val report = AppBackupArchiveEngine(target, File(root, "target-prefs"), "7.0.0") {
                activePreferences = it
            }.restoreArchive(archive)

            assertTrue(report.settingsRestored)
            assertEquals(false, activePreferences[analytics])
            assertEquals(false, activePreferences[crash])
            assertEquals(true, activePreferences[privacy])
            assertFalse(File(target, "datastore/settings_prefs.preferences_pb").exists())
        } finally {
            root.deleteRecursively()
        }
    }

    @Test
    fun `restored native JS plugin reads script in new app directory`() = runTest {
        val root = Files.createTempDirectory("bilipai_plugin_backup").toFile()
        try {
            val source = File(root, "source")
            val target = File(root, "target")
            val sourceStore = BiliPaiJsPluginInstallStore(File(source, "bilipai_js_plugins"))
            val manifest = BiliPaiJsPluginManifest(
                id = "demo.plugin",
                title = "Demo",
                version = "1.0.0",
                author = "BiliPai",
                modules = listOf(BiliPaiJsModule(title = "Demo", functionName = "load")),
            )
            sourceStore.installPlugin(manifest, "demo script", null, emptySet()).getOrThrow()
            sourceStore.setEnabled(manifest.id, true)
            val archive = AppBackupArchiveEngine(source, File(root, "source-prefs"), "7.0.0")
                .createArchive(setOf(AppBackupScope.PLUGINS))
            AppBackupArchiveEngine(target, File(root, "target-prefs"), "7.0.0").restoreArchive(archive)
            source.deleteRecursively()

            val restoredStore = BiliPaiJsPluginInstallStore(File(target, "bilipai_js_plugins"))
            val restored = restoredStore.listInstalledPlugins().single()
            assertTrue(restored.enabled)
            assertEquals("demo script", restoredStore.readScript(restored).getOrThrow())
        } finally {
            root.deleteRecursively()
        }
    }

    @Test
    fun `backup restores BPX manifest and source together`() = runTest {
        val root = Files.createTempDirectory("bilipai_bpx_backup").toFile()
        try {
            val source = File(root, "source")
            val target = File(root, "target")
            val extensions = File(source, "bpx_extensions").apply { mkdirs() }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            File(extensions, "demo.bpx.js").writeText("demo script")
            File(extensions, "demo.meta.json").writeText(
                """{
                    "manifest":{"id":"demo","name":"Demo","author":{"name":"BiliPai"}},
                    "format":"js","sha256":"demo","sourceFileName":"demo.bpx.js","installedAtMs":1,
                    "settingValues":{"preset":"compact"}
                }""".trimIndent(),
            )

            val archive = AppBackupArchiveEngine(source, File(root, "source-prefs"), "7.0.0")
                .createArchive(setOf(AppBackupScope.PLUGINS))
            val report = AppBackupArchiveEngine(target, File(root, "target-prefs"), "7.0.0").restoreArchive(archive)
            assertEquals(2, report.restoredCount)
            assertEquals("demo script", File(target, "bpx_extensions/demo.bpx.js").readText())
            assertEquals(File(extensions, "demo.meta.json").readText(), File(target, "bpx_extensions/demo.meta.json").readText())
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            val script = """
                globalThis.BPX = {manifest: {bpxVersion:2, id:"demo.plugin", name:"Demo",
                author:{name:"BiliPai"}, mounts:[{slot:"action.menu",entry:"run"}],
                settings:[{key:"preset",type:"text"},{key:"key",type:"secret"}]},
                handlers:{run(){return {toast:"OK"}}}};
            """.trimIndent()
            val preview = com.android.purebilibili.core.plugin.bpx.BpxOfflineCodec.parseBpxSource(script).getOrThrow()
            com.android.purebilibili.core.plugin.bpx.BpxInstaller.installToDirectory(
                root = extensions, preview = preview,
                settingValues = mapOf("preset" to "compact", "key" to "test-only-key"),
                protect = { it }, // Simulate a legacy plaintext record without a device key.
            ).getOrThrow()
            val archive = AppBackupArchiveEngine(source, File(root, "source-prefs"), "7.0.0")
                .createArchive(setOf(AppBackupScope.PLUGINS))
            java.util.zip.ZipInputStream(archive.inputStream()).use { zip ->
                while (zip.nextEntry != null) assertFalse(zip.readBytes().decodeToString().contains("test-only-key"))
            }
            val report = AppBackupArchiveEngine(target, File(root, "target-prefs"), "7.0.0").restoreArchive(archive)
            assertEquals(2, report.restoredCount)
            assertEquals(script, File(target, "bpx_extensions/demo.plugin.bpx.js").readText())
            val restored = com.android.purebilibili.core.plugin.bpx.BpxInstaller
                .listInstalledFromDirectory(File(target, "bpx_extensions")).single()
            assertFalse(restored.enabled)
            assertEquals(mapOf("preset" to "compact"), restored.settingValues)
            assertNull(restored.signerFingerprint)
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
        } finally {
            root.deleteRecursively()
        }
    }

    @Test
    fun `formats backup sizes and timestamps cleanly`() {
        assertEquals("512 B", formatBackupSize(512L))
        assertEquals("2.5 KB", formatBackupSize(2560L))
        assertEquals("1.50 MB", formatBackupSize(1572864L))
        assertEquals("2026-01-01 00:00", formatBackupTimestamp(1_767_225_600_000L, ZoneOffset.UTC))
        assertEquals("未知时间", formatBackupTimestamp(0L, ZoneOffset.UTC))
    }
}
