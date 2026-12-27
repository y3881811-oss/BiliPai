package com.android.purebilibili.feature.settings

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

object SettingsSearchFocusIds {
    const val APPEARANCE_THEME = "appearance_theme"
    const val APPEARANCE_DISPLAY = "appearance_display"
    const val APPEARANCE_SPLASH = "appearance_splash"
    const val APPEARANCE_PERSONALIZATION = "appearance_personalization"
    const val APPEARANCE_TABLET = "appearance_tablet"
    const val HOME_OVERVIEW = "home_overview"

    const val PLAYBACK_DECODER = "playback_decoder"
    const val PLAYBACK_SPEED = "playback_speed"
    const val PLAYBACK_MINI_PLAYER = "playback_mini_player"
    const val PLAYBACK_GESTURE = "playback_gesture"
    const val PLAYBACK_DEBUG = "playback_debug"
    const val PLAYBACK_INTERACTION = "playback_interaction"
    const val PLAYBACK_COMMENTS = "playback_comments"
    const val PLAYBACK_FULLSCREEN = "playback_fullscreen"
    const val PLAYBACK_NETWORK = "playback_network"
    const val PLAYBACK_DATA_SAVER = "playback_data_saver"

    const val BOTTOM_BAR_BEHAVIOR = "bottom_bar_behavior"
    const val BOTTOM_BAR_START = "bottom_bar_start"
    const val BOTTOM_BAR_DISPLAY = "bottom_bar_display"
    const val BOTTOM_BAR_TOP_TABS = "bottom_bar_top_tabs"
    const val BOTTOM_BAR_SEARCH_TABS = "bottom_bar_search_tabs"
    const val BOTTOM_BAR_TABLET = "bottom_bar_tablet"
    const val BOTTOM_BAR_CURRENT = "bottom_bar_current"
    const val BOTTOM_BAR_AVAILABLE = "bottom_bar_available"

    const val ANIMATION_VISUAL_EFFECTS = "animation_visual_effects"
    const val ANIMATION_START = "animation_start"
}

data class SettingsSearchFocusRequest(
    val target: SettingsSearchTarget,
    val focusId: String,
    val token: Long = System.nanoTime(),
    val settingId: String? = null,
    val query: String = "",
)

data class SettingsSceneDetailFocus(
    val target: SettingsSearchTarget,
    val focusId: String
)

internal fun resolveSettingsItemScrollKey(settingId: String?): String? =
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    settingId?.let { id -> settingsItemDirectory.firstOrNull { it.settingId == id }?.sectionKey }
=======
    settingId?.let { id -> settingsItemById(id)?.sectionKey }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    settingId?.let { id -> settingsItemById(id)?.sectionKey }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    settingId?.let { id -> settingsItemById(id)?.sectionKey }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    settingId?.let { id -> settingsItemById(id)?.sectionKey }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    settingId?.let { id -> settingsItemById(id)?.sectionKey }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    settingId?.let { id -> settingsItemById(id)?.sectionKey }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    settingId?.let { id -> settingsItemById(id)?.sectionKey }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

internal const val HOME_LIST_CARD_ITEMS = "home_list_card_items"
internal const val HOME_LIST_REFRESH_ITEMS = "home_list_refresh_items"
internal const val ANIMATION_GLASS_PREVIEW = "animation_glass_preview"
internal const val ANIMATION_GLASS_HEADER = "animation_glass_header"
internal const val ANIMATION_GLASS_SURFACES = "animation_glass_surfaces"

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal val homeSettingsScrollItemKeys = listOf(
    "home_list_title", "home_list", HOME_LIST_CARD_ITEMS, HOME_LIST_REFRESH_ITEMS,
    "home_wallpaper_title", "home_wallpaper",
    "home_recommendation_title", "home_recommendation",
    "home_browsing_title", "home_browsing",
    "home_options",
)

internal fun animationSettingsScrollItemKeys(advancedOnly: Boolean): List<String> = buildList {
    addAll(listOf("animation_glass_title", "animation_glass", ANIMATION_GLASS_PREVIEW))
    if (!advancedOnly) {
        addAll(listOf(
            ANIMATION_GLASS_HEADER, ANIMATION_GLASS_SURFACES,
            "animation_card_title", "animation_card",
            "animation_page_title", "animation_page",
        ))
    }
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
internal fun resolveSettingsSectionFocusIndex(
    sectionKeys: List<String>,
    settingId: String?,
    fallbackKey: String,
): Int? {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val itemKey = when (val sectionKey = resolveSettingsItemScrollKey(settingId)) {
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
    val itemKey = settingsFocusKey(settingId, fallbackKey)
    return sectionKeys.indexOf(itemKey).takeIf { it >= 0 }
}

internal fun settingsFocusKey(
    settingId: String?,
    fallbackKey: String,
    section: String? = resolveSettingsItemScrollKey(settingId),
): String {
    if (settingId == "playback.playback_cdn_preference" ||
        settingId == "playback.resilient_video_buffer" ||
        settingId == "playback.weak_network_degrade_prompt_enabled"
    ) return "playback_network_hub"
    val fallback = when (fallbackKey) {
        SettingsSearchFocusIds.PLAYBACK_GESTURE -> SettingsSearchFocusIds.PLAYBACK_FULLSCREEN
        in bottomBarLegacyKeys -> bottomBarLegacyKeys.getValue(fallbackKey)
        SettingsSearchFocusIds.APPEARANCE_THEME -> "appearance_display_mode_title"
        SettingsSearchFocusIds.APPEARANCE_DISPLAY -> "appearance_text_size_title"
        SettingsSearchFocusIds.APPEARANCE_SPLASH, SettingsSearchFocusIds.APPEARANCE_PERSONALIZATION -> "appearance_splash_icon_title"
        SettingsSearchFocusIds.HOME_OVERVIEW -> "home_list_title"
        SettingsSearchFocusIds.ANIMATION_START, SettingsSearchFocusIds.ANIMATION_VISUAL_EFFECTS -> "animation_glass_title"
        "appearance.dark_theme_schedule" -> "appearance_theme_color"
        else -> fallbackKey
    }
    return when (val sectionKey = section ?: fallback) {
        "appearance_display_mode" -> when (settingId) {
            "appearance.app_orientation_policy", "appearance.hide_global_status_bar" -> "appearance_screen"
            "appearance.ui_style", null -> sectionKey
            else -> "appearance_controls"
        }
        "appearance_theme_color" -> if (settingId == "appearance.md3_color_source") "appearance_display_mode" else sectionKey
        "animation_card" -> when (settingId) {
            "animation.app_navigation_settings.settings_container_morph_enabled",
            "animation.app_navigation_settings.miuix_transition_blur_enabled",
            "animation.predictive_back_enabled", "animation.page_transition_style",
            "animation.back_preview_progress", "animation.back_exit_direction",
            "animation.full_screen_swipe_back_enabled", "animation.video_free_drag_return_enabled" -> "animation_return"
            else -> sectionKey
        }
        "animation_page" -> when {
            settingId == "animation.haptic_feedback_enabled" -> "animation_switches"
            settingId == HAPTIC_TEXTURE_SETTING_ID || settingId == HAPTIC_SCENES_SETTING_ID ||
<<<<<<< HEAD
<<<<<<< HEAD
=======
                settingId == OFFICIAL_VIBRATION_TRACK_SETTING_ID ||
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                settingId == OFFICIAL_VIBRATION_TRACK_SETTING_ID ||
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                settingId?.startsWith("animation.haptic_scene.") == true -> "animation_touch"
            settingId?.startsWith("animation.foldable_unfold_") == true -> "animation_fold"
            else -> sectionKey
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
        "home_list" -> when (settingId) {
            "appearance.full_video_card_content_visible",
            "appearance.home_feed_card_style",
            "appearance.compact_video_stats_on_cover",
            "appearance.home_duration_style",
            "appearance.home_publish_time_visible",
            "appearance.home_up_avatars_visible",
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            "appearance.home_up_badges_visible" -> HOME_LIST_CARD_ITEMS
=======
            "appearance.home_up_badges_visible",
            "appearance.show_online_count" -> HOME_LIST_CARD_ITEMS
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            "appearance.home_up_badges_visible",
            "appearance.show_online_count" -> HOME_LIST_CARD_ITEMS
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            "appearance.home_up_badges_visible",
            "appearance.show_online_count" -> HOME_LIST_CARD_ITEMS
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            "appearance.home_up_badges_visible",
            "appearance.show_online_count" -> HOME_LIST_CARD_ITEMS
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            "appearance.home_up_badges_visible",
            "appearance.show_online_count" -> HOME_LIST_CARD_ITEMS
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            "appearance.home_up_badges_visible",
            "appearance.show_online_count" -> HOME_LIST_CARD_ITEMS
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            ContentDisplaySetting.KEEP_RECOMMEND,
            ContentDisplaySetting.HOME_BACKGROUND_AUTO_REFRESH,
            "appearance.home_refresh_count",
            "appearance.home_refresh_tip_visible",
            "appearance.refresh_locator_button_visible",
            "appearance.refresh_locator_duration",
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            "appearance.home_refresh_undo_visible",
            "appearance.show_online_count" -> HOME_LIST_REFRESH_ITEMS
            else -> sectionKey
        }
        "animation_glass" -> when (settingId) {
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
            "appearance.home_refresh_undo_visible" -> HOME_LIST_REFRESH_ITEMS
            else -> sectionKey
        }
        "animation_glass" -> when (settingId) {
            "appearance.effective_liquid_glass_enabled" -> "animation_switches"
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
            "animation.header_blur_enabled",
            "animation.progressive_top_blur_enabled",
            PROGRESSIVE_BLUR_RENDERER_SETTING_ID,
            "animation.progressive_top_fade_enabled" -> ANIMATION_GLASS_HEADER
            "animation.bottom_bar_blur_enabled",
<<<<<<< HEAD
<<<<<<< HEAD
            "appearance.home_card_frosted_glass_enabled",
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            "animation.video_transition_realtime_blur_enabled",
            "animation.blur_intensity" -> ANIMATION_GLASS_SURFACES
            else -> if (settingId?.startsWith("glass.") == true) ANIMATION_GLASS_PREVIEW else sectionKey
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        else -> sectionKey ?: fallbackKey
    }
    return sectionKeys.indexOf(itemKey).takeIf { it >= 0 }
=======
        else -> sectionKey
    }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        else -> sectionKey
    }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        else -> sectionKey
    }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        else -> sectionKey
    }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        else -> sectionKey
    }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        else -> sectionKey
    }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}

internal fun isLiquidGlassAdvancedSetting(settingId: String?): Boolean = when (settingId) {
    "glass.progressive_blur_radius",
    "glass.progressive_blur_extent",
    "glass.progressive_blur_curve",
    "glass.content_readability",
    "glass.chromatic_aberration",
    "glass.content_distortion" -> true
    else -> false
}

internal object SettingsSearchHighlightTiming {
    const val HOLD_MILLIS = 1_600L
    const val FADE_MILLIS = 280
    const val UNCLAIMED_TIMEOUT_MILLIS = 5_000L
}

/** One timeout per page request; a row that is already locating owns its completion. */
internal suspend fun clearUnclaimedSettingsFocusRequest(token: Long) {
    kotlinx.coroutines.delay(SettingsSearchHighlightTiming.UNCLAIMED_TIMEOUT_MILLIS)
    SettingsSearchFocusController.clearIfUnclaimed(token)
}

object SettingsSearchFocusController {
    private val _request = MutableStateFlow<SettingsSearchFocusRequest?>(null)
    val request = _request.asStateFlow()

    private var claimedToken: Long? = null

    internal fun claim(token: Long): Boolean {
        if (_request.value?.token != token) return false
        claimedToken = token
        return true
    }

    internal fun clearIfUnclaimed(token: Long) {
        if (claimedToken != token) clear(token)
    }

    fun submit(target: SettingsSearchTarget, focusId: String?, settingId: String? = null, query: String = "") {
        claimedToken = null
        if (focusId.isNullOrBlank()) {
            _request.value = null
            return
        }
        _request.value = SettingsSearchFocusRequest(target = target, focusId = focusId, settingId = settingId, query = query.trim())
    }

    fun clear(token: Long? = null) {
        val current = _request.value ?: return
        if (token == null || current.token == token) {
            claimedToken = null
            _request.value = null
        }
    }
}

internal fun resolveAppearanceSettingsScrollIndex(
    focusId: String,
    isTablet: Boolean
): Int? {
    return when (focusId) {
        SettingsSearchFocusIds.APPEARANCE_THEME -> 0
        SettingsSearchFocusIds.APPEARANCE_DISPLAY -> 4
        SettingsSearchFocusIds.APPEARANCE_SPLASH -> 6
        SettingsSearchFocusIds.APPEARANCE_PERSONALIZATION -> 6
        SettingsSearchFocusIds.APPEARANCE_TABLET -> null
        else -> null
    }
}

internal fun resolveHomeSettingsScrollIndex(focusId: String): Int? = when (focusId) {
    SettingsSearchFocusIds.HOME_OVERVIEW -> 0
    else -> null
}

/** Ordered section keys shared by search positioning and the merged playback page. */
internal val playbackSettingsSectionKeys = listOf(
    SettingsSearchFocusIds.PLAYBACK_NETWORK,
    SettingsSearchFocusIds.PLAYBACK_DATA_SAVER,
    SettingsSearchFocusIds.PLAYBACK_SPEED,
    SettingsSearchFocusIds.PLAYBACK_INTERACTION,
    SettingsSearchFocusIds.PLAYBACK_MINI_PLAYER,
    SettingsSearchFocusIds.PLAYBACK_FULLSCREEN,
    SettingsSearchFocusIds.PLAYBACK_COMMENTS,
    SettingsSearchFocusIds.PLAYBACK_DECODER,
    SettingsSearchFocusIds.PLAYBACK_DEBUG,
)

internal fun resolvePlaybackSettingsItemScrollIndex(
    page: PlaybackSettingsPage,
    focusId: String,
    settingId: String?,
    includeNearbyHandoff: Boolean = com.android.purebilibili.feature.nearby.NEARBY_HANDOFF_ENABLED,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
): Int? {
    val sections = when (page) {
=======
    visibleSection: String? = null,
): Int? {
    val sections = visibleSection?.let { listOf(it) } ?: when (page) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    visibleSection: String? = null,
): Int? {
    val sections = visibleSection?.let { listOf(it) } ?: when (page) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    visibleSection: String? = null,
): Int? {
    val sections = visibleSection?.let { listOf(it) } ?: when (page) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    visibleSection: String? = null,
): Int? {
    val sections = visibleSection?.let { listOf(it) } ?: when (page) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    visibleSection: String? = null,
): Int? {
    val sections = visibleSection?.let { listOf(it) } ?: when (page) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    visibleSection: String? = null,
): Int? {
    val sections = visibleSection?.let { listOf(it) } ?: when (page) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        PlaybackSettingsPage.PLAYBACK -> playbackSettingsSectionKeys
        PlaybackSettingsPage.FULLSCREEN -> listOf(SettingsSearchFocusIds.PLAYBACK_FULLSCREEN)
        PlaybackSettingsPage.COMMENTS -> listOf(SettingsSearchFocusIds.PLAYBACK_COMMENTS)
        PlaybackSettingsPage.DECODER -> listOf(SettingsSearchFocusIds.PLAYBACK_DECODER)
        PlaybackSettingsPage.DIAGNOSTICS -> listOf(SettingsSearchFocusIds.PLAYBACK_DEBUG)
    }
    val section = resolveSettingsItemScrollKey(settingId) ?: when (focusId) {
        SettingsSearchFocusIds.PLAYBACK_GESTURE -> SettingsSearchFocusIds.PLAYBACK_FULLSCREEN
        else -> focusId
    }
    val itemKey = when (section) {
        SettingsSearchFocusIds.PLAYBACK_MINI_PLAYER -> PlaybackMiniPlayerGroup.forSetting(settingId).itemKey
        SettingsSearchFocusIds.PLAYBACK_FULLSCREEN -> PlaybackFullscreenGroup.forSetting(settingId).itemKey
        else -> section
    }
    val itemKeys = buildList {
        for (key in sections) {
            add(key + "_title")
            when (key) {
                SettingsSearchFocusIds.PLAYBACK_MINI_PLAYER -> {
                    PlaybackMiniPlayerGroup.entries.forEach { add(it.itemKey) }
                    if (page == PlaybackSettingsPage.PLAYBACK && includeNearbyHandoff) {
                        add("playback_nearby_handoff_title")
                        add("playback_nearby_handoff")
                    }
                }
                SettingsSearchFocusIds.PLAYBACK_FULLSCREEN -> PlaybackFullscreenGroup.entries.forEach { add(it.itemKey) }
                else -> add(key)
            }
        }
    }
    return itemKeys.indexOf(itemKey).takeIf { it >= 0 }
}

internal fun resolveBottomBarSettingsScrollIndex(
    focusId: String
): Int? {
    return when (focusId) {
        SettingsSearchFocusIds.BOTTOM_BAR_START -> 0
        SettingsSearchFocusIds.BOTTOM_BAR_BEHAVIOR -> 1
        SettingsSearchFocusIds.BOTTOM_BAR_DISPLAY -> 3
        SettingsSearchFocusIds.BOTTOM_BAR_TOP_TABS -> 5
        SettingsSearchFocusIds.BOTTOM_BAR_SEARCH_TABS -> 7
        SettingsSearchFocusIds.BOTTOM_BAR_TABLET -> 9
        SettingsSearchFocusIds.BOTTOM_BAR_CURRENT -> 11
        SettingsSearchFocusIds.BOTTOM_BAR_AVAILABLE -> 13
        else -> null
    }
}

internal fun resolveAnimationSettingsScrollIndex(
    focusId: String
): Int? {
    return when (focusId) {
        SettingsSearchFocusIds.ANIMATION_START -> 0
        SettingsSearchFocusIds.ANIMATION_VISUAL_EFFECTS -> 4
        else -> null
    }
}

internal fun resolveSettingsSceneDetailFocus(
    target: SettingsSearchTarget
): SettingsSceneDetailFocus? = when (target) {
    SettingsSearchTarget.INTERFACE_THEME -> SettingsSceneDetailFocus(
        target = SettingsSearchTarget.APPEARANCE,
        focusId = SettingsSearchFocusIds.APPEARANCE_THEME
    )
    SettingsSearchTarget.HOME_FEED -> SettingsSceneDetailFocus(
        target = SettingsSearchTarget.HOME_FEED,
        focusId = SettingsSearchFocusIds.HOME_OVERVIEW
    )
    SettingsSearchTarget.NAVIGATION -> SettingsSceneDetailFocus(
        target = SettingsSearchTarget.BOTTOM_BAR,
        focusId = SettingsSearchFocusIds.BOTTOM_BAR_TOP_TABS
    )
    SettingsSearchTarget.PLAYBACK_QUALITY -> SettingsSceneDetailFocus(
        target = SettingsSearchTarget.PLAYBACK,
        focusId = SettingsSearchFocusIds.PLAYBACK_NETWORK
    )
    SettingsSearchTarget.FULLSCREEN_GESTURE -> SettingsSceneDetailFocus(
        target = SettingsSearchTarget.PLAYBACK,
        focusId = SettingsSearchFocusIds.PLAYBACK_FULLSCREEN
    )
    SettingsSearchTarget.INTERACTION_COMMENT -> SettingsSceneDetailFocus(
        target = SettingsSearchTarget.PLAYBACK,
        focusId = SettingsSearchFocusIds.PLAYBACK_COMMENTS
    )
    SettingsSearchTarget.DIAGNOSTICS -> SettingsSceneDetailFocus(
        target = SettingsSearchTarget.PLAYBACK,
        focusId = SettingsSearchFocusIds.PLAYBACK_DEBUG
    )
    SettingsSearchTarget.DATA_BACKUP,
    SettingsSearchTarget.PRIVACY_PERMISSION,
    SettingsSearchTarget.MESSAGE_NOTIFICATION,
    SettingsSearchTarget.CUSTOM_PUSH,
    SettingsSearchTarget.ABOUT_SUPPORT,
    SettingsSearchTarget.APPEARANCE,
    SettingsSearchTarget.ANIMATION,
    SettingsSearchTarget.PLAYBACK,
    SettingsSearchTarget.BOTTOM_BAR,
    SettingsSearchTarget.PERMISSION,
    SettingsSearchTarget.SPACE_PRIVACY,
    SettingsSearchTarget.LOGIN_ACTIVITY,
    SettingsSearchTarget.BLOCKED_LIST,
    SettingsSearchTarget.SETTINGS_SHARE,
    SettingsSearchTarget.WEBDAV_BACKUP,
    SettingsSearchTarget.DOWNLOAD_PATH,
    SettingsSearchTarget.IMAGE_SAVE_PATH,
    SettingsSearchTarget.CLEAR_CACHE,
    SettingsSearchTarget.PLUGINS,
    // 设备接力从设置搜索点击时直接弹出设备面板，无需滚动焦点。
    SettingsSearchTarget.NEARBY_HANDOFF,
    SettingsSearchTarget.EXPORT_LOGS,
    SettingsSearchTarget.OPEN_SOURCE_LICENSES,
    SettingsSearchTarget.OPEN_SOURCE_HOME,
    SettingsSearchTarget.CHECK_UPDATE,
    SettingsSearchTarget.VIEW_RELEASE_NOTES,
    SettingsSearchTarget.REPLAY_ONBOARDING,
    SettingsSearchTarget.TIPS,
    SettingsSearchTarget.KEYBOARD_SHORTCUTS,
    SettingsSearchTarget.GAMEPAD_CONTROL,
    SettingsSearchTarget.OPEN_LINKS,
    SettingsSearchTarget.DONATE,
    SettingsSearchTarget.TELEGRAM,
    SettingsSearchTarget.TWITTER,
    SettingsSearchTarget.DISCLAIMER -> null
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

internal val bottomBarLegacyKeys = mapOf(
    SettingsSearchFocusIds.BOTTOM_BAR_START to "navigation_intro",
    SettingsSearchFocusIds.BOTTOM_BAR_BEHAVIOR to "navigation_behavior_title",
    SettingsSearchFocusIds.BOTTOM_BAR_DISPLAY to "navigation_display_title",
    SettingsSearchFocusIds.BOTTOM_BAR_TOP_TABS to "navigation_top_tabs_title",
    SettingsSearchFocusIds.BOTTOM_BAR_SEARCH_TABS to "navigation_search_tabs_title",
    SettingsSearchFocusIds.BOTTOM_BAR_TABLET to "navigation_tablet_title",
    SettingsSearchFocusIds.BOTTOM_BAR_CURRENT to "navigation_current_title",
    SettingsSearchFocusIds.BOTTOM_BAR_AVAILABLE to "navigation_available_title",
)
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
