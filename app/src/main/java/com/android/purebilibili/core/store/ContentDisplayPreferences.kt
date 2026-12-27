package com.android.purebilibili.core.store

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import com.android.purebilibili.R
import com.android.purebilibili.core.util.localizedString

internal data class ContentImageSettings(
    val listQuality: Int = 0,
    val previewQuality: Int = 0,
    val darkDimPercent: Int = 0,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val preferLowQualityCoverInDataSaver: Boolean = false,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val preferLowQualityCoverInDataSaver: Boolean = false,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val preferLowQualityCoverInDataSaver: Boolean = false,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val preferLowQualityCoverInDataSaver: Boolean = false,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val preferLowQualityCoverInDataSaver: Boolean = false,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val preferLowQualityCoverInDataSaver: Boolean = false,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
)

internal enum class ScrollFeedbackPreset(val value: Int, private val defaultLabel: String) {
    STANDARD(0, "标准"), GENTLE(1, "稳重"), LIVELY(2, "灵动");
    val label: String
        get() = when (this) {
            STANDARD -> R.string.w15_tw_curve_std
            else -> null
        }?.let { localizedString(it, defaultLabel) } ?: defaultLabel

    companion object {
        fun fromValue(value: Int) = entries.firstOrNull { it.value == value } ?: STANDARD
    }
}

internal object ContentDisplayPreferences {
    val listQualityKey = intPreferencesKey("content_list_image_quality")
    val previewQualityKey = intPreferencesKey("content_preview_image_quality")
    val darkDimKey = intPreferencesKey("content_dark_image_dim_percent")
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val previewRotateButtonVisibleKey = booleanPreferencesKey("content_preview_rotate_button_visible")
=======
    val lowQualityCoverInDataSaverKey = booleanPreferencesKey("low_quality_home_cover_in_data_saver")
    val previewRotateButtonVisibleKey = booleanPreferencesKey("content_preview_rotate_button_visible")
    val profileSpacePullExpandFullImageKey = booleanPreferencesKey("profile_space_pull_expand_full_image")
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val lowQualityCoverInDataSaverKey = booleanPreferencesKey("low_quality_home_cover_in_data_saver")
    val previewRotateButtonVisibleKey = booleanPreferencesKey("content_preview_rotate_button_visible")
    val profileSpacePullExpandFullImageKey = booleanPreferencesKey("profile_space_pull_expand_full_image")
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val lowQualityCoverInDataSaverKey = booleanPreferencesKey("low_quality_home_cover_in_data_saver")
    val previewRotateButtonVisibleKey = booleanPreferencesKey("content_preview_rotate_button_visible")
    val profileSpacePullExpandFullImageKey = booleanPreferencesKey("profile_space_pull_expand_full_image")
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val lowQualityCoverInDataSaverKey = booleanPreferencesKey("low_quality_home_cover_in_data_saver")
    val previewRotateButtonVisibleKey = booleanPreferencesKey("content_preview_rotate_button_visible")
    val profileSpacePullExpandFullImageKey = booleanPreferencesKey("profile_space_pull_expand_full_image")
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val lowQualityCoverInDataSaverKey = booleanPreferencesKey("low_quality_home_cover_in_data_saver")
    val previewRotateButtonVisibleKey = booleanPreferencesKey("content_preview_rotate_button_visible")
    val profileSpacePullExpandFullImageKey = booleanPreferencesKey("profile_space_pull_expand_full_image")
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val lowQualityCoverInDataSaverKey = booleanPreferencesKey("low_quality_home_cover_in_data_saver")
    val previewRotateButtonVisibleKey = booleanPreferencesKey("content_preview_rotate_button_visible")
    val profileSpacePullExpandFullImageKey = booleanPreferencesKey("profile_space_pull_expand_full_image")
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val springKey = intPreferencesKey("scroll_feedback_preset")
    val rememberPlayerAdjustmentsKey = booleanPreferencesKey("remember_player_adjustments")
    val rotationSensitivityKey = intPreferencesKey("player_rotation_sensitivity")
    val playerControlsTimeoutKey = intPreferencesKey("player_controls_timeout_seconds")
    val danmakuRefreshModeKey = intPreferencesKey("playback_danmaku_refresh_mode")
    const val DANMAKU_REFRESH_AUTO = 0
    const val DANMAKU_REFRESH_POWER_SAVING = 1
    const val DANMAKU_REFRESH_SMOOTH = 2
    val dynamicVisibilityCheckKey = booleanPreferencesKey("dynamic_auto_visibility_check")
    val keepRecommendKey = booleanPreferencesKey("recommend_keep_old_content")
    val homeBackgroundAutoRefreshMinutesKey = intPreferencesKey("home_background_auto_refresh_minutes")
    const val DEFAULT_HOME_BACKGROUND_AUTO_REFRESH_MINUTES = 30
    private val legacyIncremental = booleanPreferencesKey("incremental_timeline_refresh")
    private val legacyTip = booleanPreferencesKey("home_refresh_tip_visible")
    private val qualityValues = setOf(0, 40, 70, 90, 100)
    private val dimValues = setOf(0, 10, 20, 30)
    private val backgroundAutoRefreshMinuteValues = setOf(0, 15, 30, 60)

    @Volatile var rememberAdjustmentsSnapshot: Boolean? = null
        private set

    @Volatile var imageSnapshot = ContentImageSettings()
        private set

    fun normalizeQuality(value: Int): Int = value.takeIf { it in qualityValues } ?: 0
    fun normalizeDim(value: Int): Int = value.takeIf { it in dimValues } ?: 0

    fun images(context: Context) = context.settingsDataStore.data.map { prefs ->
        ContentImageSettings(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            normalizeQuality(prefs[listQualityKey] ?: 0),
            normalizeQuality(prefs[previewQualityKey] ?: 0),
            normalizeDim(prefs[darkDimKey] ?: 0),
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
            listQuality = normalizeQuality(prefs[listQualityKey] ?: 0),
            previewQuality = normalizeQuality(prefs[previewQualityKey] ?: 0),
            darkDimPercent = normalizeDim(prefs[darkDimKey] ?: 0),
            preferLowQualityCoverInDataSaver = prefs[lowQualityCoverInDataSaverKey] ?: false,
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
        )
    }.distinctUntilChanged()

    fun publishImageSnapshot(settings: ContentImageSettings) { imageSnapshot = settings }

    fun previewRotateButtonVisible(context: Context) = context.settingsDataStore.data
        .map { prefs -> prefs[previewRotateButtonVisibleKey] ?: true }
        .distinctUntilChanged()

    suspend fun setPreviewRotateButtonVisible(context: Context, visible: Boolean) {
        context.settingsDataStore.edit { it[previewRotateButtonVisibleKey] = visible }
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
    fun profileSpacePullExpandFullImage(context: Context) = context.settingsDataStore.data
        .map { prefs -> prefs[profileSpacePullExpandFullImageKey] ?: true }
        .distinctUntilChanged()

    suspend fun setProfileSpacePullExpandFullImage(context: Context, enabled: Boolean) {
        context.settingsDataStore.edit { it[profileSpacePullExpandFullImageKey] = enabled }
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
    fun spring(context: Context) = context.settingsDataStore.data
        .map { ScrollFeedbackPreset.fromValue(it[springKey] ?: 0) }.distinctUntilChanged()

    // 首次采用独立开关时延续旧版实际行为，不改变动态流原有的增量配置。
    fun keepRecommend(context: Context) = context.settingsDataStore.data.map { prefs ->
        prefs[keepRecommendKey] ?: resolveLegacyRecommendRetention(prefs[legacyIncremental], prefs[legacyTip])
    }.distinctUntilChanged().onStart {
        context.settingsDataStore.edit { prefs ->
            if (prefs[keepRecommendKey] == null) {
                prefs[keepRecommendKey] = resolveLegacyRecommendRetention(prefs[legacyIncremental], prefs[legacyTip])
            }
        }
    }

    suspend fun setKeepRecommend(context: Context, keep: Boolean) {
        context.settingsDataStore.edit { it[keepRecommendKey] = keep }
    }

    fun normalizeHomeBackgroundAutoRefreshMinutes(value: Int): Int =
        value.takeIf { it in backgroundAutoRefreshMinuteValues }
            ?: DEFAULT_HOME_BACKGROUND_AUTO_REFRESH_MINUTES

    fun homeBackgroundAutoRefreshMinutes(context: Context) = context.settingsDataStore.data.map { prefs ->
        normalizeHomeBackgroundAutoRefreshMinutes(
            prefs[homeBackgroundAutoRefreshMinutesKey] ?: DEFAULT_HOME_BACKGROUND_AUTO_REFRESH_MINUTES
        )
    }.distinctUntilChanged()

    suspend fun setHomeBackgroundAutoRefreshMinutes(context: Context, minutes: Int) {
        context.settingsDataStore.edit {
            it[homeBackgroundAutoRefreshMinutesKey] = normalizeHomeBackgroundAutoRefreshMinutes(minutes)
        }
    }

    suspend fun setImage(context: Context, key: Preferences.Key<Int>, value: Int) {
        require(key == listQualityKey || key == previewQualityKey || key == darkDimKey)
        context.settingsDataStore.edit { it[key] = if (key == darkDimKey) normalizeDim(value) else normalizeQuality(value) }
    }

    fun syncRememberPlayerAdjustments(preferences: Preferences) {
        rememberAdjustmentsSnapshot = preferences[rememberPlayerAdjustmentsKey] ?: true
    }

    fun rememberPlayerAdjustments(context: Context) = context.settingsDataStore.data
        .map { (it[rememberPlayerAdjustmentsKey] ?: true).also { value -> rememberAdjustmentsSnapshot = value } }
        .distinctUntilChanged()

    suspend fun setRememberPlayerAdjustments(context: Context, remember: Boolean) {
        context.settingsDataStore.edit { it[rememberPlayerAdjustmentsKey] = remember }
        rememberAdjustmentsSnapshot = remember
    }

    fun rotationSensitivity(context: Context) = context.settingsDataStore.data.map {
        com.android.purebilibili.core.util.PlayerRotationSensitivity.fromValue(it[rotationSensitivityKey] ?: 0)
    }.distinctUntilChanged()

    suspend fun setRotationSensitivity(context: Context, value: com.android.purebilibili.core.util.PlayerRotationSensitivity) {
        context.settingsDataStore.edit { it[rotationSensitivityKey] = value.value }
    }

    fun playerControlsTimeout(context: Context) = context.settingsDataStore.data.map {
        normalizePlayerControlsTimeout(it[playerControlsTimeoutKey] ?: 0)
    }.distinctUntilChanged()

    fun normalizePlayerControlsTimeout(value: Int): Int = value.takeIf { it in setOf(-1, 0, 8, 15, 30) } ?: 0

    suspend fun setPlayerControlsTimeout(context: Context, seconds: Int) {
        context.settingsDataStore.edit { it[playerControlsTimeoutKey] = normalizePlayerControlsTimeout(seconds) }
    }

    fun danmakuRefreshMode(context: Context) = context.settingsDataStore.data.map {
        normalizeDanmakuRefreshMode(it[danmakuRefreshModeKey] ?: DANMAKU_REFRESH_AUTO)
    }.distinctUntilChanged()

    fun normalizeDanmakuRefreshMode(value: Int): Int = when (value) {
        DANMAKU_REFRESH_POWER_SAVING, DANMAKU_REFRESH_SMOOTH -> value
        else -> DANMAKU_REFRESH_AUTO
    }

    suspend fun setDanmakuRefreshMode(context: Context, mode: Int) {
        context.settingsDataStore.edit { it[danmakuRefreshModeKey] = normalizeDanmakuRefreshMode(mode) }
    }

    fun dynamicVisibilityCheck(context: Context) = context.settingsDataStore.data
        .map { it[dynamicVisibilityCheckKey] ?: false }.distinctUntilChanged()

    suspend fun setDynamicVisibilityCheck(context: Context, enabled: Boolean) {
        context.settingsDataStore.edit { it[dynamicVisibilityCheckKey] = enabled }
    }

    suspend fun setSpring(context: Context, preset: ScrollFeedbackPreset) {
        context.settingsDataStore.edit { it[springKey] = preset.value }
    }
}

internal fun resolveLegacyRecommendRetention(incremental: Boolean?, tip: Boolean?): Boolean =
    (incremental ?: false) || (tip ?: true)

internal fun resolveHomeBackgroundAutoRefreshTimeoutMs(minutes: Int): Long? =
    ContentDisplayPreferences.normalizeHomeBackgroundAutoRefreshMinutes(minutes)
        .takeIf { it > 0 }
        ?.let { it * 60_000L }
