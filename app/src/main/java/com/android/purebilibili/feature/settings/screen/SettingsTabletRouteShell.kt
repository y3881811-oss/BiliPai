package com.android.purebilibili.feature.settings.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.material3.adaptive.layout.calculatePaneScaffoldDirective
import com.android.purebilibili.core.util.AppFoldPosture
import com.android.purebilibili.core.util.AppHingeOrientation
import com.android.purebilibili.core.util.LocalAppWindowAdaptiveInfo
import com.android.purebilibili.core.util.LocalWindowSizeClass
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.Modifier
=======
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import com.android.purebilibili.feature.settings.SettingsRootCategory
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import com.android.purebilibili.feature.settings.SettingsRootCategory
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.feature.settings.isSettingsSearchNavKey
import com.android.purebilibili.feature.settings.isSettingsSubtreeNavKey
import com.android.purebilibili.feature.settings.resolveSettingsCategoryNavKey
import com.android.purebilibili.feature.settings.resolveSettingsTabletShellCategory
import com.android.purebilibili.feature.settings.shouldUseSettingsSplitLayout
import com.android.purebilibili.feature.settings.ui.SettingsOpaqueSurfaceHost
import com.android.purebilibili.navigation3.BiliPaiNavKey

<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
/** 平板/双栏侧栏切换一级分类的同层替换回调，由设置导航分发层统一提供。 */
internal val LocalSettingsRootCategorySelect =
    staticCompositionLocalOf<((SettingsRootCategory) -> Unit)?> { null }

internal val DEFAULT_TABLET_SETTINGS_ROOT_CATEGORY = SettingsRootCategory.APPEARANCE_THEME

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
@Composable
private fun rememberSettingsHasVerticalSeparatingHinge(): Boolean {
    val adaptiveInfo = LocalAppWindowAdaptiveInfo.current
    return adaptiveInfo.posture == AppFoldPosture.Book ||
        (adaptiveInfo.shouldAvoidHinge &&
            adaptiveInfo.foldingFeature.hingeOrientation == AppHingeOrientation.Vertical)
}

/** 与设置脚手架使用相同的窗口和铰链条件，避免单栏退化时误禁用页面导航。 */
@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
internal fun settingsHasPersistentPanes(): Boolean {
    val directive = calculatePaneScaffoldDirective(currentWindowAdaptiveInfoV2())
    val windowWidthDp = LocalWindowSizeClass.current.widthDp.value.toInt()
    val hasVerticalHinge = rememberSettingsHasVerticalSeparatingHinge()
    return shouldUseSettingsSplitLayout(windowWidthDp, hasVerticalHinge) &&
        directive.maxHorizontalPartitions > 1 &&
        LocalAppWindowAdaptiveInfo.current.posture != AppFoldPosture.Tabletop
}

@Composable
internal fun SettingsTabletNavEntryShell(
    key: BiliPaiNavKey,
    onSystemBack: () -> Unit,
    onPushKey: (BiliPaiNavKey) -> Unit,
<<<<<<< HEAD
<<<<<<< HEAD
    content: @Composable () -> Unit,
) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    SettingsOpaqueSurfaceHost {
        SettingsTabletRouteShell(
            key = key,
            onBack = onSystemBack,
            onCategoryClick = { category -> onPushKey(resolveSettingsCategoryNavKey(category)) },
            onSearchOpen = { onPushKey(BiliPaiNavKey.SettingsSearch) },
            phoneContent = content,
        )
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    defaultTabletDetailContent: (@Composable () -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    val rootCategorySelect = LocalSettingsRootCategorySelect.current
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    androidx.compose.runtime.CompositionLocalProvider(
        com.android.purebilibili.feature.settings.LocalSettingsSectionPush provides onPushKey,
    ) {
        SettingsOpaqueSurfaceHost {
            SettingsTabletRouteShell(
                key = key,
                onBack = onSystemBack,
<<<<<<< HEAD
<<<<<<< HEAD
                onCategoryClick = { category -> onPushKey(resolveSettingsCategoryNavKey(category)) },
                onSearchOpen = { onPushKey(BiliPaiNavKey.SettingsSearch) },
                phoneContent = content,
            )
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                onCategoryClick = { category ->
                    if (rootCategorySelect != null) {
                        rootCategorySelect(category)
                    } else {
                        onPushKey(resolveSettingsCategoryNavKey(category))
                    }
                },
                onSearchOpen = { onPushKey(BiliPaiNavKey.SettingsSearch) },
                defaultTabletDetailContent = defaultTabletDetailContent,
                phoneContent = content,
            )
        }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
}

@Composable
internal fun SettingsTabletRouteShell(
    key: BiliPaiNavKey,
    onBack: () -> Unit,
<<<<<<< HEAD
<<<<<<< HEAD
    onCategoryClick: (com.android.purebilibili.feature.settings.SettingsRootCategory) -> Unit,
    onSearchOpen: () -> Unit,
=======
    onCategoryClick: (SettingsRootCategory) -> Unit,
    onSearchOpen: () -> Unit,
    defaultTabletDetailContent: (@Composable () -> Unit)? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    onCategoryClick: (SettingsRootCategory) -> Unit,
    onSearchOpen: () -> Unit,
    defaultTabletDetailContent: (@Composable () -> Unit)? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    phoneContent: @Composable () -> Unit,
) {
    val windowWidthDp = LocalWindowSizeClass.current.widthDp.value.toInt()
    val hasVerticalHinge = rememberSettingsHasVerticalSeparatingHinge()
    if (shouldUseSettingsSplitLayout(widthDp = windowWidthDp, hasVerticalSeparatingHinge = hasVerticalHinge) &&
        isSettingsSubtreeNavKey(key)
    ) {
<<<<<<< HEAD
<<<<<<< HEAD
        val selectedCategory = resolveSettingsTabletShellCategory(key)
        val isNestedInCategory = selectedCategory != null &&
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val showDefaultDetail = key == BiliPaiNavKey.Settings &&
            defaultTabletDetailContent != null &&
            settingsHasPersistentPanes()
        val selectedCategory = if (showDefaultDetail) {
            DEFAULT_TABLET_SETTINGS_ROOT_CATEGORY
        } else {
            resolveSettingsTabletShellCategory(key)
        }
        val isNestedInCategory = !showDefaultDetail &&
            selectedCategory != null &&
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            key != resolveSettingsCategoryNavKey(selectedCategory)
        SettingsTabletShell(
            selectedCategory = selectedCategory,
            onCategoryClick = onCategoryClick,
            onBack = onBack,
            onSearchOpen = onSearchOpen,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            isSearchActive = isSettingsSearchNavKey(key),
=======
            isSearchActive = isSettingsSearchNavKey(key) || key == BiliPaiNavKey.SettingsAssistant,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            isSearchActive = isSettingsSearchNavKey(key) || key == BiliPaiNavKey.SettingsAssistant,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
            isNestedInCategory = isNestedInCategory,
            rightPane = {
                Box(modifier = Modifier.fillMaxSize()) {
                    phoneContent()
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            isSearchActive = isSettingsSearchNavKey(key) || key == BiliPaiNavKey.SettingsAssistant,
            isNestedInCategory = isNestedInCategory,
            rightPane = {
                Box(modifier = Modifier.fillMaxSize()) {
                    if (showDefaultDetail) {
                        defaultTabletDetailContent.invoke()
                    } else {
                        phoneContent()
                    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                }
            },
        )
    } else {
        phoneContent()
    }
}
