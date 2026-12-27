package com.android.purebilibili.feature.settings

import java.io.File
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class SettingsSubpageChromeStructureTest {

    private val settingsPageScaffoldScreens = listOf(
        "app/src/main/java/com/android/purebilibili/feature/settings/screen/PermissionSettingsScreen.kt",
        "app/src/main/java/com/android/purebilibili/feature/settings/screen/TipsSettingsScreen.kt",
        "app/src/main/java/com/android/purebilibili/feature/settings/screen/KeyboardShortcutsSettingsScreen.kt",
        "app/src/main/java/com/android/purebilibili/feature/settings/screen/GamepadControlSettingsScreen.kt",
        "app/src/main/java/com/android/purebilibili/feature/settings/screen/PlaybackSettingsScreen.kt",
        "app/src/main/java/com/android/purebilibili/feature/settings/screen/AppearanceSettingsScreen.kt",
        "app/src/main/java/com/android/purebilibili/feature/settings/screen/AnimationSettingsScreen.kt",
        "app/src/main/java/com/android/purebilibili/feature/settings/screen/BottomBarSettingsScreen.kt",
        "app/src/main/java/com/android/purebilibili/feature/settings/screen/PluginsScreen.kt",
        "app/src/main/java/com/android/purebilibili/feature/settings/screen/IconSettingsScreen.kt",
        "app/src/main/java/com/android/purebilibili/feature/settings/screen/BlockedListScreen.kt",
        "app/src/main/java/com/android/purebilibili/feature/settings/screen/JsonPluginEditorScreen.kt",
        "app/src/main/java/com/android/purebilibili/feature/settings/screen/OpenSourceLicensesScreen.kt",
        "app/src/main/java/com/android/purebilibili/feature/settings/share/SettingsShareScreen.kt",
        "app/src/main/java/com/android/purebilibili/feature/settings/webdav/WebDavBackupScreen.kt",
    )

    @Test
    fun settingsPageScaffoldScreens_useSharedScaffold() {
        settingsPageScaffoldScreens.forEach { path ->
            val source = loadSource(path)
            assertTrue(
                source.contains("SettingsPageScaffold("),
                "$path should use SettingsPageScaffold",
            )
            assertFalse(
                source.contains("AppScaffold("),
                "$path should not declare its own AppScaffold",
            )
        }
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun settingsSubpageChromePolicy_isCentralized() {
        val source = loadSource(
            "app/src/main/java/com/android/purebilibili/feature/settings/SettingsSubpageChromePolicy.kt",
        )
        assertTrue(source.contains("AppSurfaceTokens.groupedListContainer()"))
        assertFalse(source.contains("cardContainer()"))
    }

    @Test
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
    fun permissionSettingsScreen_usesExternalScrollHostForScrollableContent() {
        val source = loadSource(
            "app/src/main/java/com/android/purebilibili/feature/settings/screen/PermissionSettingsScreen.kt",
        )

        assertTrue(source.contains("scrollHost = SettingsPageScrollHost.External"))
        assertTrue(source.contains(".verticalScroll("))
    }

    private fun loadSource(path: String): String {
        val normalizedPath = path.removePrefix("app/")
        val sourceFile = listOf(
            File(path),
            File(normalizedPath),
        ).firstOrNull { it.exists() }
        require(sourceFile != null) { "Cannot locate $path from ${File(".").absolutePath}" }
        return sourceFile.readText()
    }
}
