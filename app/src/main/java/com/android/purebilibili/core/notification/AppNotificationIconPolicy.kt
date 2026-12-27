package com.android.purebilibili.core.notification

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.android.purebilibili.R
import com.android.purebilibili.core.store.MultiProcessPreferences
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.store.normalizeAppIconKey
import kotlinx.coroutines.flow.first

private const val APP_ICON_MULTIPROCESS_STORE = "app_icon_sync"
private val KEY_MULTIPROCESS_APP_ICON = stringPreferencesKey("current_icon")

/**
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
 * 通知 small icon 必须是单色透明底资源：自适应启动图标自带彩色背景层，
 * 在部分系统上会被渲染成纯色色块，因此按所选图标变体映射到对应单色资源。
 */
internal fun resolveAppNotificationSmallIconRes(iconKey: String): Int {
    return when (normalizeAppIconKey(iconKey)) {
        "icon_blue_snow_maid" -> R.mipmap.ic_launcher_blue_snow_maid_monochrome
        "icon_blue_snow_maid_announcement" -> R.mipmap.ic_launcher_blue_snow_maid_announcement_monochrome
        "icon_blue_snow_maid_front" -> R.mipmap.ic_launcher_blue_snow_maid_front_monochrome
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 * 通知 small icon 必须是 24dp 规范的单色透明底资源（主体约占画布 88%）：
 * 既避免自适应启动图标彩色背景被系统渲染成色块，也避免直接复用 108dp 自适应 monochrome 层导致留白过大、视觉偏小。
 */
internal fun resolveAppNotificationSmallIconRes(iconKey: String): Int {
    return when (normalizeAppIconKey(iconKey)) {
        "icon_blue_snow_maid",
        "icon_blue_snow_maid_front" -> R.drawable.ic_notif_blue_snow_maid
        "icon_blue_snow_maid_announcement" -> R.drawable.ic_notif_blue_snow_maid_announcement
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
        "icon_bilipai",
        "icon_bilipai_pink",
        "icon_bilipai_white",
        "icon_bilipai_theme",
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        "icon_bilipai_monet" -> R.mipmap.ic_launcher_bilipai_monet_foreground
        "icon_3d" -> R.drawable.ic_launcher_play_window_monochrome
        else -> R.mipmap.ic_launcher_blue_snow_maid_monochrome
=======
        "icon_bilipai_monet" -> R.drawable.ic_notif_bilipai
        "icon_3d" -> R.drawable.ic_notif_play_window
        else -> R.drawable.ic_notif_blue_snow_maid
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        "icon_bilipai_monet" -> R.drawable.ic_notif_bilipai
        "icon_3d" -> R.drawable.ic_notif_play_window
        else -> R.drawable.ic_notif_blue_snow_maid
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        "icon_bilipai_monet" -> R.drawable.ic_notif_bilipai
        "icon_3d" -> R.drawable.ic_notif_play_window
        else -> R.drawable.ic_notif_blue_snow_maid
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        "icon_bilipai_monet" -> R.drawable.ic_notif_bilipai
        "icon_3d" -> R.drawable.ic_notif_play_window
        else -> R.drawable.ic_notif_blue_snow_maid
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        "icon_bilipai_monet" -> R.drawable.ic_notif_bilipai
        "icon_3d" -> R.drawable.ic_notif_play_window
        else -> R.drawable.ic_notif_blue_snow_maid
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
}

internal fun resolveAppNotificationSmallIconRes(context: Context): Int =
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    resolveAppNotificationSmallIconRes(SettingsManager.getAppIconSync(context))
=======
    resolveAppNotificationSmallIconRes(SettingsManager.getEffectiveAppIconSync(context))
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    resolveAppNotificationSmallIconRes(SettingsManager.getEffectiveAppIconSync(context))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    resolveAppNotificationSmallIconRes(SettingsManager.getEffectiveAppIconSync(context))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    resolveAppNotificationSmallIconRes(SettingsManager.getEffectiveAppIconSync(context))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    resolveAppNotificationSmallIconRes(SettingsManager.getEffectiveAppIconSync(context))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

internal suspend fun syncMultiProcessAppIconKey(context: Context, normalizedKey: String) {
    MultiProcessPreferences.get(context, APP_ICON_MULTIPROCESS_STORE).edit { prefs ->
        prefs[KEY_MULTIPROCESS_APP_ICON] = normalizedKey
    }
}

internal suspend fun resolveCurrentAppNotificationSmallIconRes(context: Context): Int {
    val multiProcessKey = MultiProcessPreferences.get(context, APP_ICON_MULTIPROCESS_STORE)
        .data
        .first()[KEY_MULTIPROCESS_APP_ICON]
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val effectiveKey = multiProcessKey ?: SettingsManager.getAppIconSync(context)
=======
    val effectiveKey = multiProcessKey ?: SettingsManager.getEffectiveAppIconSync(context)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val effectiveKey = multiProcessKey ?: SettingsManager.getEffectiveAppIconSync(context)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val effectiveKey = multiProcessKey ?: SettingsManager.getEffectiveAppIconSync(context)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val effectiveKey = multiProcessKey ?: SettingsManager.getEffectiveAppIconSync(context)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val effectiveKey = multiProcessKey ?: SettingsManager.getEffectiveAppIconSync(context)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    return resolveAppNotificationSmallIconRes(effectiveKey)
}
