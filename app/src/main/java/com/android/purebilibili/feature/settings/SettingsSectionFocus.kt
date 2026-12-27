package com.android.purebilibili.feature.settings

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.withFrameNanos
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
internal fun SettingsSectionFocusEffect(
    listState: LazyListState,
    target: SettingsSearchTarget,
    sectionKeys: List<String>,
    legacyKeys: Map<String, String> = emptyMap(),
) {
    val request by SettingsSearchFocusController.request.collectAsStateWithLifecycle()
    LaunchedEffect(request?.token, target, sectionKeys) {
        val current = request ?: return@LaunchedEffect
        if (current.target != target) return@LaunchedEffect
        val index = resolveSettingsSectionFocusIndex(
            sectionKeys,
            current.settingId,
            fallbackKey = legacyKeys[current.focusId] ?: current.focusId,
        )
        if (index == null) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            // 形变期间来源页和目标页会同时存在，来源页不能清除另一个分组的定位。
            if (settingsDetailFor(settingsFocusKey(current.settingId, current.focusId)) != null) return@LaunchedEffect
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            // 形变期间来源页和目标页会同时存在，来源页不能清除另一个分组的定位。
            if (settingsDetailFor(settingsFocusKey(current.settingId, current.focusId)) != null) return@LaunchedEffect
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            // 形变期间来源页和目标页会同时存在，来源页不能清除另一个分组的定位。
            if (settingsDetailFor(settingsFocusKey(current.settingId, current.focusId)) != null) return@LaunchedEffect
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            // 形变期间来源页和目标页会同时存在，来源页不能清除另一个分组的定位。
            if (settingsDetailFor(settingsFocusKey(current.settingId, current.focusId)) != null) return@LaunchedEffect
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            // 形变期间来源页和目标页会同时存在，来源页不能清除另一个分组的定位。
            if (settingsDetailFor(settingsFocusKey(current.settingId, current.focusId)) != null) return@LaunchedEffect
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            // 形变期间来源页和目标页会同时存在，来源页不能清除另一个分组的定位。
            if (settingsDetailFor(settingsFocusKey(current.settingId, current.focusId)) != null) return@LaunchedEffect
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            SettingsSearchFocusController.clear(current.token)
            return@LaunchedEffect
        }
        withFrameNanos { }
        if (current.settingId == null) {
            listState.animateScrollToItem(index)
            SettingsSearchFocusController.clear(current.token)
        } else {
            listState.scrollToItem(index)
            clearUnclaimedSettingsFocusRequest(current.token)
        }
    }
}
