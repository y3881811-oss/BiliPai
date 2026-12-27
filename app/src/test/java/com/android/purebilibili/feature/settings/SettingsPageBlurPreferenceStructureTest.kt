package com.android.purebilibili.feature.settings

import java.io.File
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class SettingsPageBlurPreferenceStructureTest {
    @Test
    fun settingsPageChromeKeepsFrostedAndProgressivePreferencesSeparate() {
        val source = locate(
            "src/main/java/com/android/purebilibili/feature/settings/ui/SettingsPageScaffold.kt"
        ).readText()

        assertTrue(source.contains("topBarBlurEnabled: Boolean? = null"))
        assertTrue(source.contains("val headerBlurEnabled = topBarBlurEnabled ?: appThemeConfig.headerBlurEnabled"))
        assertTrue(source.contains("appThemeConfig.progressiveTopBlurEnabled && !headerBlurEnabled"))
        assertTrue(source.contains(".unifiedBlur("))
        assertTrue(source.contains("Modifier.hazeSourceCompat(hazeState)"))
        assertTrue(source.contains("surfaceType = BlurSurfaceType.HEADER"))
        assertTrue(source.contains("BiliPaiImmersiveTopBar("))
        assertTrue(source.contains(".then(chromeSource?.modifier ?: Modifier)"))
        assertFalse(source.contains("TopReadabilityChrome"))
        assertTrue(source.contains("fun settingsScrollContentPadding("))
        assertFalse(source.contains("scrollModifier.padding(padding)"))
        assertFalse(source.contains(".fillMaxSize()\n                .hazeSourceCompat(state = hazeState)"))
        val plugins = locate(
            "src/main/java/com/android/purebilibili/feature/settings/screen/PluginsScreen.kt"
        ).readText()
        assertTrue(plugins.contains("settingsScrollContentPadding("))
        assertTrue(plugins.contains("SettingsPageScaffold("))
    }

    @Test
    fun nonGlassMiuixSettingsRootUsesCollapsibleLargeTitleAndSolidFallback() {
        val scaffold = locate(
            "src/main/java/com/android/purebilibili/feature/settings/ui/SettingsPageScaffold.kt"
        ).readText()
        val settings = locate(
            "src/main/java/com/android/purebilibili/feature/settings/screen/SettingsScreen.kt"
        ).readText()

        assertTrue(scaffold.contains("topBarStyle: AppTopBarStyle = AppTopBarStyle.CENTERED"))
        assertTrue(scaffold.contains("rememberAppTopBarCollapseBehavior()"))
        assertTrue(scaffold.contains("modifier.appTopBarNestedScroll(collapseBehavior)"))
        assertTrue(scaffold.contains("!topBarBlurActive"))
        assertTrue(settings.contains("destination == SettingsNavDestination.Home"))
        assertTrue(settings.contains("AppTopBarStyle.LARGE"))
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    @Test
    fun miuixSettingsPageUsesUpstreamSurfaceIndependentlyFromGlassChrome() {
        val scaffold = locate(
            "src/main/java/com/android/purebilibili/feature/settings/ui/SettingsPageScaffold.kt"
        ).readText()

        assertTrue(scaffold.contains("AppUiStyle.MIUIX -> AppSurfaceTokens.chromeBackground()"))
        assertTrue(scaffold.contains("containerColor = if (!topBarBlurActive)"))
        assertTrue(scaffold.contains("Color.Transparent"))
    }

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
    private fun locate(path: String): File {
        return listOf(File(path), File("app/$path"))
            .firstOrNull { it.exists() }
            ?: error("Cannot locate $path from cwd")
    }
}
