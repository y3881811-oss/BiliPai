package com.android.purebilibili.feature.settings

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.plugin.ExternalPluginInstallDecision
import com.android.purebilibili.plugin.sdk.PluginCapability
import com.android.purebilibili.plugin.sdk.PluginCapabilityManifest
import com.android.purebilibili.core.plugin.kotlinpkg.InstalledExternalPluginPackage
=======
import com.android.purebilibili.plugin.sdk.PluginCapability
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.plugin.sdk.PluginCapability
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.plugin.sdk.PluginCapability
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.plugin.sdk.PluginCapability
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.plugin.sdk.PluginCapability
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.plugin.skin.InstalledUiSkinPackage
import com.android.purebilibili.core.plugin.skin.UiSkinAssets
import com.android.purebilibili.core.plugin.skin.UiSkinManifest
import com.android.purebilibili.core.plugin.skin.UiSkinPackagePreview
import com.android.purebilibili.core.plugin.skin.UiSkinSurface
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PluginsScreenPolicyTest {

    @Test
    fun capabilityModels_markNetworkAndStorageAsSensitiveAuthorizationItems() {
        val models = resolvePluginCapabilityUiModels(
            setOf(
                PluginCapability.RECOMMENDATION_CANDIDATES,
                PluginCapability.NETWORK,
                PluginCapability.PLUGIN_STORAGE,
                PluginCapability.EXTERNAL_MEDIA_PLAYBACK
            )
        )

        assertTrue(models.first { it.capability == PluginCapability.NETWORK }.requiresExplicitApproval)
        assertTrue(models.first { it.capability == PluginCapability.PLUGIN_STORAGE }.requiresExplicitApproval)
        assertTrue(models.first { it.capability == PluginCapability.EXTERNAL_MEDIA_PLAYBACK }.requiresExplicitApproval)
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun externalInstallPreview_preservesManifestTitle() {
        val manifest = PluginCapabilityManifest(
            pluginId = "dev.example.cloud",
            displayName = "云推荐",
            version = "1.0.0",
            apiVersion = 1,
            entryClassName = "dev.example.CloudPlugin",
            capabilities = setOf(PluginCapability.NETWORK, PluginCapability.LOCAL_HISTORY_READ)
        )
        val preview = buildExternalPluginInstallPreview(
            ExternalPluginInstallDecision.RequiresUserApproval(
                manifest = manifest,
                packageSha256 = "abcdef123456",
                signerTrusted = false,
                sensitiveCapabilities = setOf(PluginCapability.NETWORK, PluginCapability.LOCAL_HISTORY_READ)
            )
        )

        assertEquals("云推荐", preview.title)
    }

    @Test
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
    fun jsonRulePluginType_mapsToHostCapabilities() {
        assertEquals(
            setOf(PluginCapability.RECOMMENDATION_CANDIDATES),
            resolveJsonRulePluginCapabilities("feed")
        )
        assertEquals(
            setOf(PluginCapability.DANMAKU_STREAM, PluginCapability.DANMAKU_MUTATION),
            resolveJsonRulePluginCapabilities("danmaku")
        )
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD

    @Test
    fun installedExternalPackageUi_preservesManifestTitle() {
        val installed = InstalledExternalPluginPackage(
            manifest = PluginCapabilityManifest(
                pluginId = "dev.example.cloud",
                displayName = "云推荐",
                version = "1.0.0",
                apiVersion = 1,
                entryClassName = "dev.example.CloudPlugin",
                capabilities = setOf(
                    PluginCapability.RECOMMENDATION_CANDIDATES,
                    PluginCapability.NETWORK
                )
            ),
            packageSha256 = "abcdef123456",
            signerSha256 = "trusted",
            grantedCapabilities = setOf(PluginCapability.RECOMMENDATION_CANDIDATES),
            packagePath = "/tmp/cloud.bpplugin",
            installedAtMillis = 1234L,
            enabled = false
        )

        val uiModel = buildInstalledExternalPluginUiModels(listOf(installed)).single()

        assertEquals("云推荐", uiModel.title)
        assertEquals("dev.example.cloud", uiModel.pluginId)
        assertEquals("abcdef123456", uiModel.packageSha256)
    }

    @Test
    fun externalKotlinPluginEntry_isLockedAndMarkedInDevelopment() {
        val state = resolveExternalKotlinPluginEntryUiState()

        assertFalse(state.enabled)
        assertEquals("开发中", state.badgeText)
        assertTrue(state.subtitle.contains("开发中"))
        assertTrue(state.subtitle.contains("锁定"))
    }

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
    @Test
    fun uiSkinInstallPreview_preservesManifestTitle() {
        val preview = UiSkinPackagePreview(
            manifest = UiSkinManifest(
                formatVersion = 1,
                skinId = "community.pastel",
                displayName = "收藏馆浅彩风",
                version = "1.0.0",
                apiVersion = 1,
                author = "BiliPai",
                surfaces = setOf(UiSkinSurface.HOME_BOTTOM_BAR),
                assets = UiSkinAssets(bottomBarTrim = "assets/bottom_trim.png"),
                styleSourceName = "KimmyXYC/bilibili-skin",
                styleSourceUrl = "https://github.com/KimmyXYC/bilibili-skin",
                licenseNote = "原创重绘资源，可作为社区包分享",
                communityShareable = true,
                containsOfficialAssets = false
            ),
            packageSha256 = "abcdef",
            assetEntries = emptyList()
        )

        val uiModel = buildUiSkinPackagePreview(preview)

        assertEquals("收藏馆浅彩风", uiModel.title)
    }


    @Test
    fun installedUiSkinPreview_preservesTitleAndDeleteCapability() {
        val installed = InstalledUiSkinPackage(
            manifest = UiSkinManifest(
                formatVersion = 1,
                skinId = "local.bilibili_skin.preview",
                displayName = "预览皮肤",
                version = "1.0.0",
                apiVersion = 1,
                surfaces = setOf(UiSkinSurface.HOME_BOTTOM_BAR, UiSkinSurface.HOME_TOP_CHROME),
                assets = UiSkinAssets(
                    bottomBarTrim = "assets/tail_bg.png",
                    topAtmosphere = "assets/head_bg.jpg"
                ),
                styleSourceName = "KimmyXYC/bilibili-skin",
                licenseNote = "仅本地使用",
                communityShareable = false,
                containsOfficialAssets = true
            ),
            packageSha256 = "abcdef123456",
            packagePath = "/tmp/preview.bpskin",
            installedAtMillis = 1234L,
            assetFiles = mapOf(
                "assets/tail_bg.png" to "/tmp/tail_bg.png",
                "assets/head_bg.jpg" to "/tmp/head_bg.jpg"
            )
        )

        val uiModel = buildInstalledUiSkinPreview(
            installed = installed,
            isActive = true
        )

        assertEquals("预览皮肤", uiModel.title)
        assertTrue(uiModel.canDelete)
    }

    @Test
    fun uiSkinImagePreviewModels_preserveLocalPathsAndVideoClassification() {
        val models = buildUiSkinImagePreviewItems(
            assetFiles = mapOf(
                "assets/tail_bg.png" to "/tmp/tail_bg.png",
                "assets/head_bg.jpg" to "/tmp/head_bg.jpg",
                "assets/head_myself_mp4_bg.mp4" to "/tmp/head_myself_mp4_bg.mp4",
                "assets/tail_icon_pub_btn_bg.png" to "/tmp/tail_icon_pub_btn_bg.png",
                "assets/unknown.png" to "/tmp/unknown.png"
            )
        )

        assertEquals(
            listOf(
                "/tmp/tail_bg.png",
                "/tmp/head_bg.jpg",
                "/tmp/head_myself_mp4_bg.mp4",
                "/tmp/tail_icon_pub_btn_bg.png",
                "/tmp/unknown.png",
            ),
            models.map { it.localPath }
        )
        assertEquals(listOf(false, false, true, false, false), models.map { it.isVideo })
    }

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
    @Test
    fun resolveInitialPluginCenterTab_defaultsToBuiltinAndRoutesImportLinksToExternal() {
        assertEquals(PluginCenterTab.BUILTIN, resolveInitialPluginCenterTab(null))
        assertEquals(PluginCenterTab.BUILTIN, resolveInitialPluginCenterTab("   "))
        assertEquals(
            PluginCenterTab.EXTERNAL,
            resolveInitialPluginCenterTab("https://example.com/rules.json"),
        )
    }

    @Test
    fun resolvePluginCenterBottomDockWidthDp_scalesForFontAndClampsToNarrowAndWideContainers() {
        assertEquals(236f, resolvePluginCenterBottomDockWidthDp(containerWidthDp = 412f, fontScale = 1f))
        assertEquals(236f, resolvePluginCenterBottomDockWidthDp(containerWidthDp = 840f, fontScale = 1f))
        assertEquals(208f, resolvePluginCenterBottomDockWidthDp(containerWidthDp = 240f, fontScale = 1f))
        assertEquals(150f, resolvePluginCenterBottomDockWidthDp(containerWidthDp = 170f, fontScale = 1f))
        assertTrue(
            resolvePluginCenterBottomDockWidthDp(containerWidthDp = 412f, fontScale = 1.3f) >
                resolvePluginCenterBottomDockWidthDp(containerWidthDp = 412f, fontScale = 1f),
        )
    }

    @Test
    fun resolvePluginCenterBottomContentPaddingDp_clearsHostInsetAndFloatingDock() {
        val standalone = resolvePluginCenterBottomContentPaddingDp(hostBottomInsetDp = 24f, dockHeightDp = 56f)
        val hosted = resolvePluginCenterBottomContentPaddingDp(hostBottomInsetDp = 88f, dockHeightDp = 56f)
        assertEquals(120f, standalone)
        assertEquals(184f, hosted)
        assertTrue(hosted > standalone)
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
