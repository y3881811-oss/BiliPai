package com.android.purebilibili.core.store.player

import android.content.Context
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.datastore.preferences.core.Preferences
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.datastore.preferences.core.Preferences
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.datastore.preferences.core.Preferences
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.datastore.preferences.core.Preferences
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.datastore.preferences.core.Preferences
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.datastore.preferences.core.Preferences
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import com.android.purebilibili.core.store.settingsDataStore
import kotlinx.coroutines.flow.map

internal data class PlayerMenuConfiguration(
    val order: List<String> = emptyList(),
    val hidden: Set<String> = emptySet(),
    val topShortcutId: String? = null,
    val bottomControlPlacements: Map<String, PlayerBottomControlPlacement> = emptyMap(),
)

internal enum class PlayerBottomControlPlacement(val storageValue: String) {
    BOTTOM_BAR("bottom"),
    MORE_MENU("more"),
}

/**
 * 竖屏「更多」菜单默认隐藏的高频播放操作。仅在没有已保存偏好时生效；
 * 一旦用户保存过配置（哪怕是空集合），就完全以偏好为准，用户可随时重新开启。
 */
internal val DEFAULT_PORTRAIT_HIDDEN_MENU_IDS: Set<String> = setOf(
    "danmaku_toggle",
    "send_danmaku",
    "dislike",
    "coin",
    "like",
    "favorite",
    "previous_episode",
    "next_episode",
)

internal enum class PlayerMenuStore(
    prefix: String,
    val defaultHidden: Set<String> = emptySet(),
) {
    FULLSCREEN("fullscreen_more_menu"),
    PORTRAIT("portrait_more_menu", DEFAULT_PORTRAIT_HIDDEN_MENU_IDS),
    LISTEN_VIDEO("listen_video_more_menu");

    private val orderKey = stringPreferencesKey("${prefix}_order")
    private val hiddenKey = stringSetPreferencesKey("${prefix}_hidden")
    private val topShortcutKey = stringPreferencesKey("${prefix}_top_shortcut")
    private val bottomControlPlacementsKey = stringSetPreferencesKey("${prefix}_bottom_control_placements")

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun configuration(context: Context) = context.settingsDataStore.data.map { preferences ->
=======
    fun configuration(context: Context) = context.settingsDataStore.data.map(::readConfiguration)

    internal fun readConfiguration(preferences: Preferences): PlayerMenuConfiguration =
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    fun configuration(context: Context) = context.settingsDataStore.data.map(::readConfiguration)

    internal fun readConfiguration(preferences: Preferences): PlayerMenuConfiguration =
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    fun configuration(context: Context) = context.settingsDataStore.data.map(::readConfiguration)

    internal fun readConfiguration(preferences: Preferences): PlayerMenuConfiguration =
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    fun configuration(context: Context) = context.settingsDataStore.data.map(::readConfiguration)

    internal fun readConfiguration(preferences: Preferences): PlayerMenuConfiguration =
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    fun configuration(context: Context) = context.settingsDataStore.data.map(::readConfiguration)

    internal fun readConfiguration(preferences: Preferences): PlayerMenuConfiguration =
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    fun configuration(context: Context) = context.settingsDataStore.data.map(::readConfiguration)

    internal fun readConfiguration(preferences: Preferences): PlayerMenuConfiguration =
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        PlayerMenuConfiguration(
            order = preferences[orderKey]?.split(',').orEmpty(),
            hidden = preferences[hiddenKey] ?: defaultHidden,
            topShortcutId = preferences[topShortcutKey],
            bottomControlPlacements = preferences[bottomControlPlacementsKey].orEmpty().mapNotNull { value ->
                val id = value.substringBefore(':')
                val placement = value.substringAfter(':', "")
                PlayerBottomControlPlacement.entries.firstOrNull { it.storageValue == placement }?.let { id to it }
            }.toMap(),
        )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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

    suspend fun save(context: Context, configuration: PlayerMenuConfiguration) {
        context.settingsDataStore.edit { preferences ->
            preferences[orderKey] = configuration.order.joinToString(",")
            preferences[hiddenKey] = configuration.hidden
            if (configuration.topShortcutId != null) {
                preferences[topShortcutKey] = configuration.topShortcutId
            } else {
                preferences.remove(topShortcutKey)
            }
            if (configuration.bottomControlPlacements.isEmpty()) {
                preferences.remove(bottomControlPlacementsKey)
            } else {
                preferences[bottomControlPlacementsKey] = configuration.bottomControlPlacements.mapTo(mutableSetOf()) {
                    (id, placement) -> "$id:${placement.storageValue}"
                }
            }
        }
    }
}
