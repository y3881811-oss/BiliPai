package com.android.purebilibili.feature.settings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.remember
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import androidx.compose.runtime.remember
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.runtime.remember
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.runtime.remember
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.runtime.remember
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.remember
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.remember
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.store.home.DynamicSettingsStore
import com.android.purebilibili.feature.dynamic.defaultDynamicTabVisibleIds
import com.android.purebilibili.feature.dynamic.resolveDynamicVisibleTabIdsAfterToggle
import kotlinx.coroutines.launch
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.core.ui.AppStatusPillBus

@Composable
internal fun HomeFeedSettingsSection() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val feedSources by SettingsManager.getFeedSources(context).collectAsStateWithLifecycle(
        initialValue = androidx.compose.runtime.remember(context) { SettingsManager.getFeedSourcesSync(context) }
    )
    val incrementalTimelineRefreshEnabled by SettingsManager.getIncrementalTimelineRefresh(context)
        .collectAsStateWithLifecycle(initialValue = false)
    val dynamicVisibleTabIds by SettingsManager.getDynamicTabVisibleTabs(context)
        .collectAsStateWithLifecycle(initialValue = defaultDynamicTabVisibleIds)
    val dynamicTabOrder by SettingsManager.getDynamicTabOrder(context)
        .collectAsStateWithLifecycle(initialValue = emptyList())
    val dynamicImagePreviewTextVisible by SettingsManager.getDynamicImagePreviewTextVisible(context)
        .collectAsStateWithLifecycle(initialValue = true)
    val dynamicCommentPreviewVisible by DynamicSettingsStore.observeCommentPreviewVisible(context)
        .collectAsStateWithLifecycle(initialValue = false)
    val dynamicDetailImageLayout by SettingsManager.getDynamicDetailImageLayout(context)
        .collectAsStateWithLifecycle(initialValue = SettingsManager.peekDynamicDetailImageLayout(context))
    val dynamicTopBarCollapseOnScroll by SettingsManager
        .getDynamicTopBarCollapseOnScroll(context)
        .collectAsStateWithLifecycle(initialValue = false)
    val dynamicFeedLayoutMode by SettingsManager
        .getDynamicFeedLayoutMode(context)
        .collectAsStateWithLifecycle(initialValue = com.android.purebilibili.core.store.SettingsManager.DynamicFeedLayoutMode.WATERFALL)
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
    val feedSources by remember(context) { SettingsManager.getFeedSources(context) }.collectAsStateWithLifecycle(
        initialValue = remember(context) { SettingsManager.getFeedSourcesSync(context) }
    )
    val incrementalTimelineRefreshEnabled by remember(context) { SettingsManager.getIncrementalTimelineRefresh(context) }
        .collectAsStateWithLifecycle(initialValue = false)
    val dynamicVisibleTabIds by remember(context) { SettingsManager.getDynamicTabVisibleTabs(context) }
        .collectAsStateWithLifecycle(initialValue = defaultDynamicTabVisibleIds)
    val dynamicTabOrder by remember(context) { SettingsManager.getDynamicTabOrder(context) }
        .collectAsStateWithLifecycle(initialValue = emptyList())
    val dynamicImagePreviewTextVisible by remember(context) { SettingsManager.getDynamicImagePreviewTextVisible(context) }
        .collectAsStateWithLifecycle(initialValue = true)
    val dynamicCommentPreviewVisible by remember(context) { DynamicSettingsStore.observeCommentPreviewVisible(context) }
        .collectAsStateWithLifecycle(initialValue = false)
    val dynamicDetailImageLayout by remember(context) { SettingsManager.getDynamicDetailImageLayout(context) }
        .collectAsStateWithLifecycle(initialValue = remember(context) { SettingsManager.peekDynamicDetailImageLayout(context) })
    val dynamicTopBarCollapseOnScroll by remember(context) {
        SettingsManager.getDynamicTopBarCollapseOnScroll(context)
    }.collectAsStateWithLifecycle(initialValue = false)
    val dynamicFeedLayoutMode by remember(context) {
        SettingsManager.getDynamicFeedLayoutMode(context)
    }.collectAsStateWithLifecycle(initialValue = com.android.purebilibili.core.store.SettingsManager.DynamicFeedLayoutMode.WATERFALL)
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
    
    FeedApiSection(
        feedSources = feedSources,
        incrementalTimelineRefreshEnabled = incrementalTimelineRefreshEnabled,
        dynamicImagePreviewTextVisible = dynamicImagePreviewTextVisible,
        dynamicCommentPreviewVisible = dynamicCommentPreviewVisible,
        dynamicDetailImageLayout = dynamicDetailImageLayout,
        dynamicTopBarCollapseOnScroll = dynamicTopBarCollapseOnScroll,
        dynamicFeedLayoutMode = dynamicFeedLayoutMode,
        dynamicVisibleTabIds = dynamicVisibleTabIds,
        dynamicTabOrder = dynamicTabOrder,
        onFeedSourcesChange = { sources ->
            scope.launch {
                SettingsManager.setFeedSources(context, sources)
                AppStatusPillBus.showOrToast(
                    context,
                    context.getString(
                        com.android.purebilibili.R.string.settings_feed_api_changed,
                        localizedFeedSourcesSummary(context, sources),
                    ),
                )
            }
        },
        onIncrementalTimelineRefreshChange = { value -> scope.launch { SettingsManager.setIncrementalTimelineRefresh(context, value) } },
        onDynamicImagePreviewTextVisibleChange = { value -> scope.launch { SettingsManager.setDynamicImagePreviewTextVisible(context, value) } },
        onDynamicCommentPreviewVisibleChange = { value -> scope.launch { DynamicSettingsStore.setCommentPreviewVisible(context, value) } },
        onDynamicDetailImageLayoutChange = { value -> scope.launch { SettingsManager.setDynamicDetailImageLayout(context, value) } },
        onDynamicTopBarCollapseOnScrollChange = { value -> scope.launch { SettingsManager.setDynamicTopBarCollapseOnScroll(context, value) } },
        onDynamicFeedLayoutModeChange = { value -> scope.launch { SettingsManager.setDynamicFeedLayoutMode(context, value) } },
        onDynamicTabOrderChange = { value -> scope.launch { SettingsManager.setDynamicTabOrder(context, value) } },
        onDynamicTabVisibilityChange = { tabId ->
            scope.launch { SettingsManager.setDynamicTabVisibleTabs(context, resolveDynamicVisibleTabIdsAfterToggle(dynamicVisibleTabIds, tabId)) }
        },
    )
}

@Composable
internal fun DynamicUpListVisibilityPreference() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val visible by DynamicSettingsStore.observeUpListVisible(context).collectAsStateWithLifecycle(initialValue = true)
=======
    val visible by remember(context) { DynamicSettingsStore.observeUpListVisible(context) }
        .collectAsStateWithLifecycle(initialValue = true)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    val visible by remember(context) { DynamicSettingsStore.observeUpListVisible(context) }
        .collectAsStateWithLifecycle(initialValue = true)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val visible by remember(context) { DynamicSettingsStore.observeUpListVisible(context) }
        .collectAsStateWithLifecycle(initialValue = true)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val visible by remember(context) { DynamicSettingsStore.observeUpListVisible(context) }
        .collectAsStateWithLifecycle(initialValue = true)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val visible by remember(context) { DynamicSettingsStore.observeUpListVisible(context) }
        .collectAsStateWithLifecycle(initialValue = true)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val visible by remember(context) { DynamicSettingsStore.observeUpListVisible(context) }
        .collectAsStateWithLifecycle(initialValue = true)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val visible by remember(context) { DynamicSettingsStore.observeUpListVisible(context) }
        .collectAsStateWithLifecycle(initialValue = true)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    SettingsItemAnchor("home.dynamic_up_list_visible") {
        com.android.purebilibili.core.ui.components.AppSwitchPreference(
            title = settingItemTitle("home.dynamic_up_list_visible"),
            subtitle = stringResource(R.string.w16b_dyn_up_strip_sub),
            icon = rememberSettingsSemanticIcon(SettingsIconRole.DYNAMIC_UP_LIST),
            checked = visible,
            onCheckedChange = { value -> scope.launch { DynamicSettingsStore.setUpListVisible(context, value) } },
        )
    }
}

@Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal fun DynamicUpListSortModePreference() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
<<<<<<< HEAD
    val sortMode by DynamicSettingsStore.observeUpListSortMode(context)
=======
    val upListVisible by remember(context) { DynamicSettingsStore.observeUpListVisible(context) }
        .collectAsStateWithLifecycle(initialValue = true)
    val sortMode by remember(context) { DynamicSettingsStore.observeUpListSortMode(context) }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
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
internal fun DynamicUpUpdateRedDotPreference() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val visible by remember(context) { DynamicSettingsStore.observeUpUpdateRedDotVisible(context) }
        .collectAsStateWithLifecycle(initialValue = true)
    SettingsItemAnchor("home.dynamic_up_update_red_dot_visible") {
        com.android.purebilibili.core.ui.components.AppSwitchPreference(
            title = settingItemTitle("home.dynamic_up_update_red_dot_visible"),
            subtitle = stringResource(R.string.feed_dynamic_up_update_red_dot_summary),
            icon = rememberSettingsSemanticIcon(SettingsIconRole.DYNAMIC_UP_UPDATE_RED_DOT),
            checked = visible,
            onCheckedChange = { value -> scope.launch { DynamicSettingsStore.setUpUpdateRedDotVisible(context, value) } },
        )
    }
}

@Composable
internal fun DynamicUpListSortModePreference() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val upListVisible by remember(context) { DynamicSettingsStore.observeUpListVisible(context) }
        .collectAsStateWithLifecycle(initialValue = true)
    val sortMode by remember(context) { DynamicSettingsStore.observeUpListSortMode(context) }
<<<<<<< HEAD
<<<<<<< HEAD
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
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        .collectAsStateWithLifecycle(initialValue = com.android.purebilibili.core.store.home.DynamicUpListSortMode.UPDATES_FIRST)
    SettingsItemAnchor("home.dynamic_up_list_sort_mode") {
        SettingsSingleChoicePreference(
            title = settingItemTitle("home.dynamic_up_list_sort_mode"),
            subtitle = sortMode.summary,
            icon = rememberSettingsSemanticIcon(SettingsIconRole.DYNAMIC_UP_LIST_SORT),
            selectedValue = sortMode.value,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            enabled = upListVisible,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            enabled = upListVisible,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            enabled = upListVisible,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            enabled = upListVisible,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            enabled = upListVisible,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            enabled = upListVisible,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            enabled = upListVisible,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            options = com.android.purebilibili.core.store.home.DynamicUpListSortMode.entries.map {
                com.android.purebilibili.core.ui.components.AppSegmentOption(it.value, it.label)
            },
            onSelectionChange = { value ->
                val mode = com.android.purebilibili.core.store.home.DynamicUpListSortMode.fromValue(value)
                scope.launch { DynamicSettingsStore.setUpListSortMode(context, mode) }
            },
        )
    }
}
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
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

@Composable
internal fun DynamicReturnAutoRefreshPreference() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val minutes by remember(context) { DynamicSettingsStore.observeReturnAutoRefreshMinutes(context) }
        .collectAsStateWithLifecycle(initialValue = DynamicSettingsStore.DEFAULT_RETURN_AUTO_REFRESH_MINUTES)
    SettingsItemAnchor("home.dynamic_return_auto_refresh_minutes") {
        SettingsSingleChoicePreference(
            title = settingItemTitle("home.dynamic_return_auto_refresh_minutes"),
            subtitle = "离开动态页超过设定时长且有新动态时，返回动态页自动回顶并刷新；无更新或筛选单个 UP 主时保留浏览位置",
            icon = rememberSettingsSemanticIcon(SettingsIconRole.DYNAMIC_RETURN_AUTO_REFRESH),
            selectedValue = minutes,
            options = DynamicSettingsStore.RETURN_AUTO_REFRESH_MINUTE_OPTIONS.map { option ->
                com.android.purebilibili.core.ui.components.AppSegmentOption(
                    value = option,
                    label = DynamicSettingsStore.formatReturnAutoRefreshMinutesLabel(option),
                )
            },
            onSelectionChange = { selected ->
                scope.launch { DynamicSettingsStore.setReturnAutoRefreshMinutes(context, selected) }
            },
        )
    }
}
<<<<<<< HEAD
<<<<<<< HEAD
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
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
