package com.android.purebilibili.feature.settings
import com.android.purebilibili.R
import com.android.purebilibili.core.util.localizedString

internal fun settingItemPath(item: PlaybackSettingItem): String {
    val owner = when (item.page) {
        SettingsRootCategory.VIDEO_DECODER,
        SettingsRootCategory.COMMENTS_CONTENT,
        SettingsRootCategory.FULLSCREEN_GESTURE -> SettingsRootCategory.PLAYBACK_QUALITY.title
        SettingsRootCategory.PLAYER_DIAGNOSTICS -> SettingsRootCategory.SYSTEM_ABOUT.title
        else -> item.page.title
    }
    val page = when {
        item.page == SettingsRootCategory.PLAYER_DIAGNOSTICS -> localizedString(R.string.settings_section_developer, "问题排查")
        item.target == SettingsSearchTarget.PLAYBACK -> localizedString(R.string.w10v_playback_settings, "播放设置")
        else -> null
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val section = when (item.sectionKey) {
=======
    val key = settingsFocusKey(item.settingId, item.sectionKey, section = item.sectionKey)
    val section = settingsDetailFor(key)?.let { localizedString(it.title, it.fallback) } ?: when (key) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val key = settingsFocusKey(item.settingId, item.sectionKey, section = item.sectionKey)
    val section = settingsDetailFor(key)?.let { localizedString(it.title, it.fallback) } ?: when (key) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val key = settingsFocusKey(item.settingId, item.sectionKey, section = item.sectionKey)
    val section = settingsDetailFor(key)?.let { localizedString(it.title, it.fallback) } ?: when (key) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val key = settingsFocusKey(item.settingId, item.sectionKey, section = item.sectionKey)
    val section = settingsDetailFor(key)?.let { localizedString(it.title, it.fallback) } ?: when (key) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val key = settingsFocusKey(item.settingId, item.sectionKey, section = item.sectionKey)
    val section = settingsDetailFor(key)?.let { localizedString(it.title, it.fallback) } ?: when (key) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val key = settingsFocusKey(item.settingId, item.sectionKey, section = item.sectionKey)
    val section = settingsDetailFor(key)?.let { localizedString(it.title, it.fallback) } ?: when (key) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        SettingsSearchFocusIds.PLAYBACK_DECODER -> localizedString(R.string.pb_page_decoder, "视频解码")
        SettingsSearchFocusIds.PLAYBACK_SPEED -> localizedString(R.string.pb_section_speed, "播放速度")
        SettingsSearchFocusIds.PLAYBACK_MINI_PLAYER -> localizedString(R.string.pb_section_mini_bg, "小窗与后台")
        SettingsSearchFocusIds.PLAYBACK_NETWORK -> localizedString(R.string.pb_section_network_quality, "网络与画质")
        SettingsSearchFocusIds.PLAYBACK_DATA_SAVER -> localizedString(R.string.pb_jump_data_saver, "省流量")
        SettingsSearchFocusIds.PLAYBACK_DEBUG -> localizedString(R.string.settings_group_player, "播放器")
        SettingsSearchFocusIds.PLAYBACK_INTERACTION -> localizedString(R.string.pb_jump_interaction, "字幕与连播")
        SettingsSearchFocusIds.PLAYBACK_COMMENTS -> localizedString(R.string.pb_jump_comments, "互动与评论")
        SettingsSearchFocusIds.PLAYBACK_FULLSCREEN -> localizedString(R.string.pb_page_fullscreen, "全屏与手势")
        "appearance_display_mode" -> localizedString(R.string.appearance_section_interface_effects, "界面与效果")
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        "appearance_theme_color" -> localizedString(R.string.w16a_path_theme_color, "主题与色彩")
        "appearance_text_size" -> localizedString(R.string.appearance_section_text_size, "文字与大小")
        "appearance_splash_icon" -> localizedString(R.string.appearance_section_splash_icon, "开屏与图标")
        "appearance_language" -> localizedString(R.string.appearance_section_language, "语言")
        "home_list" -> localizedString(R.string.home_settings_section_list, "首页与列表")
        "home_wallpaper" -> localizedString(R.string.appearance_home_wallpaper_section, "页面壁纸")
        "home_recommendation" -> localizedString(R.string.appearance_content_feed_section, "内容与推荐流")
        "home_browsing" -> localizedString(R.string.appearance_browse_gestures_section, "浏览交互与手势")
        "home_options" -> localizedString(R.string.appearance_recommend_dynamic_section, "推荐与动态")
        "animation_page" -> localizedString(R.string.animation_section_page, "页面动画")
        "animation_card" -> localizedString(R.string.animation_section_card, "过渡动画")
        "animation_glass" -> localizedString(R.string.animation_glass_section_title, "液态玻璃与磨砂")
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
        "navigation_behavior" -> localizedString(R.string.nav_section_behavior, "导航行为")
        "navigation_top_tabs" -> localizedString(R.string.nav_section_top_tabs, "顶部标签")
        "navigation_tablet" -> localizedString(R.string.nav_section_tablet, "平板导航")
        com.android.purebilibili.core.performance.PERFORMANCE_CAPTURE_SECTION -> com.android.purebilibili.core.performance.PERFORMANCE_CAPTURE_SECTION_TITLE
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        "custom_push_options" -> settingsDestinationCopy(SettingsSearchTarget.CUSTOM_PUSH).title
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        "custom_push_options" -> settingsDestinationCopy(SettingsSearchTarget.CUSTOM_PUSH).title
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        "custom_push_options" -> settingsDestinationCopy(SettingsSearchTarget.CUSTOM_PUSH).title
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        "custom_push_options" -> settingsDestinationCopy(SettingsSearchTarget.CUSTOM_PUSH).title
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        "custom_push_options" -> settingsDestinationCopy(SettingsSearchTarget.CUSTOM_PUSH).title
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        "custom_push_options" -> settingsDestinationCopy(SettingsSearchTarget.CUSTOM_PUSH).title
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        "custom_push_options" -> settingsDestinationCopy(SettingsSearchTarget.CUSTOM_PUSH).title
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        "diagnostics_options" -> localizedString(R.string.settings_group_app_logs, "应用日志")
        "help_options" -> if (item.settingId == "help.easter_egg_enabled") localizedString(R.string.about_group_usage_feedback, "使用与反馈") else localizedString(R.string.plug_bpx_update, "更新")
        else -> null
    }
    return listOfNotNull(localizedString(R.string.settings_title, "设置"), owner, page, section).distinct().joinToString(" / ")
}
