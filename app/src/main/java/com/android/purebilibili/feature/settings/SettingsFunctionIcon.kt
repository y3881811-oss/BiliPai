package com.android.purebilibili.feature.settings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.theme.AppUiStyle
import com.android.purebilibili.core.theme.LocalAppUiStyle
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.components.AppPreferenceIconPalette
import com.android.purebilibili.core.ui.components.preferenceIconColorForKey
import com.android.purebilibili.core.ui.components.AppPreferenceLeadingIcon
import com.android.purebilibili.core.ui.components.LocalAppPreferenceIconColors

private fun settingsCategoryIconColor(category: SettingsRootCategory): Color =
    AppPreferenceIconPalette[when (canonicalSettingsRootCategory(category)) {
        SettingsRootCategory.APPEARANCE_THEME -> 9
        SettingsRootCategory.ANIMATION_HAPTICS -> 8
        SettingsRootCategory.PLAYBACK_QUALITY -> 2
        SettingsRootCategory.HOME_RECOMMENDATION -> 1
        SettingsRootCategory.NAVIGATION_INTERACTION -> 0
        SettingsRootCategory.PRIVACY_PERMISSION -> 3
        SettingsRootCategory.STORAGE_BACKUP -> 6
        SettingsRootCategory.PLUGINS_EXTENSIONS -> 4
        SettingsRootCategory.GAMEPAD_CONTROL -> 5
        else -> 7
    }]

/** Shared names from the directory keep page, search and tablet colors in sync. */
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
private val settingsFunctionIconColors: Map<String, Color> by lazy {
=======
private fun buildSettingsFunctionIconColors(): Map<String, Color> =
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
private fun buildSettingsFunctionIconColors(): Map<String, Color> =
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
private fun buildSettingsFunctionIconColors(): Map<String, Color> =
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
private fun buildSettingsFunctionIconColors(): Map<String, Color> =
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
private fun buildSettingsFunctionIconColors(): Map<String, Color> =
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
private fun buildSettingsFunctionIconColors(): Map<String, Color> =
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
private fun buildSettingsFunctionIconColors(): Map<String, Color> =
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    buildMap {
        settingsItemDirectory.forEach { item ->
            // Functional names keep semantic colors stable across page and search.
            put(item.title, preferenceIconColorForKey(item.title))
        }
        SettingsSearchTarget.entries.forEach { target ->
            put(settingsDestinationCopy(target).title, preferenceIconColorForKey(settingsDestinationCopy(target).title))
        }
        resolveSettingsRootCategoryOrder().forEach { category -> put(category.title, settingsCategoryIconColor(category)) }
        // 首页入口使用独立色组；同一入口在搜索与侧栏保持一致。
        put(settingsDestinationCopy(SettingsSearchTarget.DONATE).title, AppPreferenceIconPalette[5])
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
}
=======

private val settingsFunctionIconColors = LocalizedSettingsCache(::buildSettingsFunctionIconColors)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======

private val settingsFunctionIconColors = LocalizedSettingsCache(::buildSettingsFunctionIconColors)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======

private val settingsFunctionIconColors = LocalizedSettingsCache(::buildSettingsFunctionIconColors)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======

private val settingsFunctionIconColors = LocalizedSettingsCache(::buildSettingsFunctionIconColors)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======

private val settingsFunctionIconColors = LocalizedSettingsCache(::buildSettingsFunctionIconColors)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======

private val settingsFunctionIconColors = LocalizedSettingsCache(::buildSettingsFunctionIconColors)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======

private val settingsFunctionIconColors = LocalizedSettingsCache(::buildSettingsFunctionIconColors)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

@Composable
internal fun settingsIconColors(): Map<String, Color>? =
    if (LocalAppUiStyle.current == AppUiStyle.MIUIX ||
        com.android.purebilibili.core.ui.LocalAppIconStyle.current in setOf(
            com.android.purebilibili.core.ui.AppIconStyle.SOFT_COLORFUL,
            com.android.purebilibili.core.ui.AppIconStyle.VIVID_COLORFUL,
        )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    ) settingsFunctionIconColors else null
=======
    ) settingsFunctionIconColors() else null
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    ) settingsFunctionIconColors() else null
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    ) settingsFunctionIconColors() else null
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    ) settingsFunctionIconColors() else null
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    ) settingsFunctionIconColors() else null
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    ) settingsFunctionIconColors() else null
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    ) settingsFunctionIconColors() else null
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/** Also works for dialogs composed beside the page scaffold and the tablet sidebar. */
@Composable
internal fun SettingsFunctionIcon(
    imageVector: ImageVector?,
    title: String,
    modifier: Modifier = Modifier,
    painter: Painter? = null,
    contentDescription: String? = null,
    tint: Color = AppContentColors.primaryText(),
    nativeSize: Dp = 24.dp,
) {
    // Miuix opts in by default; explicit colorful choices also opt MD3 in. Both
    // glass states share icon geometry. AUTO retains native MD3 defaults.
    CompositionLocalProvider(LocalAppPreferenceIconColors provides settingsIconColors()) {
        AppPreferenceLeadingIcon(
            title = title,
            imageVector = imageVector,
            painter = painter,
            contentDescription = contentDescription,
            tint = tint,
            nativeSize = nativeSize,
            modifier = modifier,
        )
    }
}
