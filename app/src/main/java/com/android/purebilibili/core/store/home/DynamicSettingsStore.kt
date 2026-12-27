package com.android.purebilibili.core.store.home

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import com.android.purebilibili.core.store.settingsDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

internal val dynamicCommentPreviewVisiblePreferencesKey =
    booleanPreferencesKey("dynamic_comment_preview_visible")

internal val dynamicUpListVisiblePreferencesKey = booleanPreferencesKey("dynamic_up_list_visible")

internal val dynamicUpListSortModePreferencesKey = intPreferencesKey("dynamic_up_list_sort_mode")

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
internal val dynamicUpUpdateRedDotVisiblePreferencesKey =
    booleanPreferencesKey("dynamic_up_update_red_dot_visible")

internal val dynamicReturnAutoRefreshMinutesPreferencesKey =
    intPreferencesKey("dynamic_return_auto_refresh_minutes")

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
internal val dynamicUpUpdateRedDotVisiblePreferencesKey =
    booleanPreferencesKey("dynamic_up_update_red_dot_visible")

internal val dynamicUpListRedDotSinkPreferencesKey =
    booleanPreferencesKey("dynamic_up_list_red_dot_sink")

internal val dynamicReturnAutoRefreshMinutesPreferencesKey =
    intPreferencesKey("dynamic_return_auto_refresh_minutes")

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
enum class DynamicUpListSortMode(
    val value: Int,
    val label: String,
    val summary: String,
) {
    /** 默认：置顶 → 直播 → 有未读更新（红点）→ 最近活跃 → 名称 */
    UPDATES_FIRST(0, "有更新优先", "置顶与直播后，有红点更新的 UP 主排在最前"),
    /** 直播与活跃优先：置顶 → 直播 → 最近活跃 → 名称 */
    RECENT_ACTIVE(1, "最近活跃", "置顶与直播后，按最近发布动态的时间排列"),
    /** 仅未读更新优先：置顶 → 有未读更新 → 最近活跃 → 名称（直播不单独提权） */
    UPDATES_ONLY_PRIORITY(2, "仅未读优先", "置顶后按红点更新与最近活跃排列，直播不单独置前"),
    /** 按名称固定排列：置顶 → 名称 */
    NAME_ASC(3, "按名称", "置顶后按 UP 主名称顺序固定排列");

    companion object {
        fun fromValue(value: Int): DynamicUpListSortMode =
            entries.firstOrNull { it.value == value } ?: UPDATES_FIRST
    }
}

data class DynamicFeedTypeFilterPreferences(
    val hideForward: Boolean = false,
    val hideLottery: Boolean = false,
    val hideGoods: Boolean = false,
    val hideReserve: Boolean = false,
    val hideArticle: Boolean = false,
    val hideLiveRcmd: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val hideChargingExclusive: Boolean = false,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val hideChargingExclusive: Boolean = false,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val hideChargingExclusive: Boolean = false,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val hideChargingExclusive: Boolean = false,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val hideChargingExclusive: Boolean = false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val hideChargingExclusive: Boolean = false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
)

object DynamicSettingsStore {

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
    const val DEFAULT_RETURN_AUTO_REFRESH_MINUTES = 5
    val RETURN_AUTO_REFRESH_MINUTE_OPTIONS = listOf(0, 3, 5, 10, 30)

    private val returnAutoRefreshMinuteValues = RETURN_AUTO_REFRESH_MINUTE_OPTIONS.toSet()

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
    private val sidebarLiveUsersVisibleKey = booleanPreferencesKey("dynamic_sidebar_live_users_visible")
    private val filterHideForwardKey = booleanPreferencesKey("dynamic_filter_hide_forward")
    private val filterHideLotteryKey = booleanPreferencesKey("dynamic_filter_hide_lottery")
    private val filterHideGoodsKey = booleanPreferencesKey("dynamic_filter_hide_goods")
    private val filterHideReserveKey = booleanPreferencesKey("dynamic_filter_hide_reserve")
    private val filterHideArticleKey = booleanPreferencesKey("dynamic_filter_hide_article")
    private val filterHideLiveRcmdKey = booleanPreferencesKey("dynamic_filter_hide_live_rcmd")
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    private val filterHideChargingExclusiveKey = booleanPreferencesKey("dynamic_filter_hide_charging_exclusive")
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    private val filterHideChargingExclusiveKey = booleanPreferencesKey("dynamic_filter_hide_charging_exclusive")
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    private val filterHideChargingExclusiveKey = booleanPreferencesKey("dynamic_filter_hide_charging_exclusive")
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    private val filterHideChargingExclusiveKey = booleanPreferencesKey("dynamic_filter_hide_charging_exclusive")
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    private val filterHideChargingExclusiveKey = booleanPreferencesKey("dynamic_filter_hide_charging_exclusive")
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    private val filterHideChargingExclusiveKey = booleanPreferencesKey("dynamic_filter_hide_charging_exclusive")
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    fun observeSidebarLiveUsersVisible(context: Context): Flow<Boolean> =
        context.settingsDataStore.data
            .map { it[sidebarLiveUsersVisibleKey] ?: true }
            .distinctUntilChanged()

    suspend fun toggleSidebarLiveUsersVisible(context: Context) {
        context.settingsDataStore.edit { preferences ->
            preferences[sidebarLiveUsersVisibleKey] = !(preferences[sidebarLiveUsersVisibleKey] ?: true)
        }
    }

    fun observeUpListVisible(context: Context): Flow<Boolean> =
        context.settingsDataStore.data.map { it[dynamicUpListVisiblePreferencesKey] ?: true }.distinctUntilChanged()

    suspend fun setUpListVisible(context: Context, visible: Boolean) {
        context.settingsDataStore.edit { it[dynamicUpListVisiblePreferencesKey] = visible }
    }

    fun observeUpListSortMode(context: Context): Flow<DynamicUpListSortMode> =
        context.settingsDataStore.data
            .map { DynamicUpListSortMode.fromValue(it[dynamicUpListSortModePreferencesKey] ?: DynamicUpListSortMode.UPDATES_FIRST.value) }
            .distinctUntilChanged()

    suspend fun setUpListSortMode(context: Context, mode: DynamicUpListSortMode) {
        context.settingsDataStore.edit { it[dynamicUpListSortModePreferencesKey] = mode.value }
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
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun resolveUpListRedDotSink(preferences: Preferences): Boolean =
        preferences[dynamicUpListRedDotSinkPreferencesKey] ?: false

    fun observeUpListRedDotSink(context: Context): Flow<Boolean> =
        context.settingsDataStore.data
            .map(::resolveUpListRedDotSink)
            .distinctUntilChanged()

    suspend fun setUpListRedDotSink(context: Context, enabled: Boolean) {
        context.settingsDataStore.edit { preferences ->
            preferences[dynamicUpListRedDotSinkPreferencesKey] = enabled
        }
    }

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    internal fun resolveUpUpdateRedDotVisible(preferences: Preferences): Boolean =
        preferences[dynamicUpUpdateRedDotVisiblePreferencesKey] ?: true

    fun observeUpUpdateRedDotVisible(context: Context): Flow<Boolean> =
        context.settingsDataStore.data
            .map(::resolveUpUpdateRedDotVisible)
            .distinctUntilChanged()

    suspend fun setUpUpdateRedDotVisible(context: Context, visible: Boolean) {
        context.settingsDataStore.edit { preferences ->
            preferences[dynamicUpUpdateRedDotVisiblePreferencesKey] = visible
        }
    }

    fun normalizeReturnAutoRefreshMinutes(value: Int): Int =
        value.takeIf { it in returnAutoRefreshMinuteValues } ?: DEFAULT_RETURN_AUTO_REFRESH_MINUTES

    fun formatReturnAutoRefreshMinutesLabel(minutes: Int): String = when (
        val normalized = normalizeReturnAutoRefreshMinutes(minutes)
    ) {
        0 -> "关闭"
        else -> "$normalized 分钟"
    }

    fun observeReturnAutoRefreshMinutes(context: Context): Flow<Int> =
        context.settingsDataStore.data
            .map { prefs ->
                normalizeReturnAutoRefreshMinutes(
                    prefs[dynamicReturnAutoRefreshMinutesPreferencesKey]
                        ?: DEFAULT_RETURN_AUTO_REFRESH_MINUTES
                )
            }
            .distinctUntilChanged()

    suspend fun setReturnAutoRefreshMinutes(context: Context, minutes: Int) {
        context.settingsDataStore.edit {
            it[dynamicReturnAutoRefreshMinutesPreferencesKey] =
                normalizeReturnAutoRefreshMinutes(minutes)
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
    internal fun resolveCommentPreviewVisible(preferences: Preferences): Boolean =
        preferences[dynamicCommentPreviewVisiblePreferencesKey] ?: false

    fun observeCommentPreviewVisible(context: Context): Flow<Boolean> =
        context.settingsDataStore.data
            .map(::resolveCommentPreviewVisible)
            .distinctUntilChanged()

    suspend fun setCommentPreviewVisible(context: Context, visible: Boolean) {
        context.settingsDataStore.edit { preferences ->
            preferences[dynamicCommentPreviewVisiblePreferencesKey] = visible
        }
    }

    fun observeFeedTypeFilters(context: Context): Flow<DynamicFeedTypeFilterPreferences> =
        context.settingsDataStore.data
            .map { prefs ->
                DynamicFeedTypeFilterPreferences(
                    hideForward = prefs[filterHideForwardKey] ?: false,
                    hideLottery = prefs[filterHideLotteryKey] ?: false,
                    hideGoods = prefs[filterHideGoodsKey] ?: false,
                    hideReserve = prefs[filterHideReserveKey] ?: false,
                    hideArticle = prefs[filterHideArticleKey] ?: false,
                    hideLiveRcmd = prefs[filterHideLiveRcmdKey] ?: false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                    hideChargingExclusive = prefs[filterHideChargingExclusiveKey] ?: false,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    hideChargingExclusive = prefs[filterHideChargingExclusiveKey] ?: false,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    hideChargingExclusive = prefs[filterHideChargingExclusiveKey] ?: false,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    hideChargingExclusive = prefs[filterHideChargingExclusiveKey] ?: false,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    hideChargingExclusive = prefs[filterHideChargingExclusiveKey] ?: false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    hideChargingExclusive = prefs[filterHideChargingExclusiveKey] ?: false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                )
            }
            .distinctUntilChanged()

    suspend fun setFeedTypeFilters(context: Context, filters: DynamicFeedTypeFilterPreferences) {
        context.settingsDataStore.edit { prefs ->
            prefs[filterHideForwardKey] = filters.hideForward
            prefs[filterHideLotteryKey] = filters.hideLottery
            prefs[filterHideGoodsKey] = filters.hideGoods
            prefs[filterHideReserveKey] = filters.hideReserve
            prefs[filterHideArticleKey] = filters.hideArticle
            prefs[filterHideLiveRcmdKey] = filters.hideLiveRcmd
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            prefs[filterHideChargingExclusiveKey] = filters.hideChargingExclusive
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            prefs[filterHideChargingExclusiveKey] = filters.hideChargingExclusive
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            prefs[filterHideChargingExclusiveKey] = filters.hideChargingExclusive
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            prefs[filterHideChargingExclusiveKey] = filters.hideChargingExclusive
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            prefs[filterHideChargingExclusiveKey] = filters.hideChargingExclusive
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            prefs[filterHideChargingExclusiveKey] = filters.hideChargingExclusive
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
    }
}
