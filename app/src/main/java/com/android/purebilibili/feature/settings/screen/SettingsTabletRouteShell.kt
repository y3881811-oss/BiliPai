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
import androidx.compose.ui.Modifier
import com.android.purebilibili.feature.settings.isSettingsSearchNavKey
import com.android.purebilibili.feature.settings.isSettingsSubtreeNavKey
import com.android.purebilibili.feature.settings.resolveSettingsCategoryNavKey
import com.android.purebilibili.feature.settings.resolveSettingsTabletShellCategory
import com.android.purebilibili.feature.settings.shouldUseSettingsSplitLayout
import com.android.purebilibili.feature.settings.ui.SettingsOpaqueSurfaceHost
import com.android.purebilibili.navigation3.BiliPaiNavKey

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
    androidx.compose.runtime.CompositionLocalProvider(
        com.android.purebilibili.feature.settings.LocalSettingsSectionPush provides onPushKey,
    ) {
        SettingsOpaqueSurfaceHost {
            SettingsTabletRouteShell(
                key = key,
                onBack = onSystemBack,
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
    }
}

@Composable
internal fun SettingsTabletRouteShell(
    key: BiliPaiNavKey,
    onBack: () -> Unit,
    onCategoryClick: (com.android.purebilibili.feature.settings.SettingsRootCategory) -> Unit,
    onSearchOpen: () -> Unit,
    phoneContent: @Composable () -> Unit,
) {
    val windowWidthDp = LocalWindowSizeClass.current.widthDp.value.toInt()
    val hasVerticalHinge = rememberSettingsHasVerticalSeparatingHinge()
    if (shouldUseSettingsSplitLayout(widthDp = windowWidthDp, hasVerticalSeparatingHinge = hasVerticalHinge) &&
        isSettingsSubtreeNavKey(key)
    ) {
        val selectedCategory = resolveSettingsTabletShellCategory(key)
        val isNestedInCategory = selectedCategory != null &&
            key != resolveSettingsCategoryNavKey(selectedCategory)
        SettingsTabletShell(
            selectedCategory = selectedCategory,
            onCategoryClick = onCategoryClick,
            onBack = onBack,
            onSearchOpen = onSearchOpen,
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
                }
            },
        )
    } else {
        phoneContent()
    }
}
