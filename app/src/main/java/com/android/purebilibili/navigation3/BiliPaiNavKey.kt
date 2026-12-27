package com.android.purebilibili.navigation3

import androidx.navigation3.runtime.NavKey
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.feature.home.WallpaperPageZone
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.feature.home.WallpaperPageZone
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.feature.home.WallpaperPageZone
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.feature.home.WallpaperPageZone
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.feature.home.WallpaperPageZone
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.feature.home.WallpaperPageZone
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.feature.settings.SettingsRootCategory
import com.android.purebilibili.data.model.response.FavoriteSearchScope
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonClassDiscriminator

@Serializable
@JsonClassDiscriminator("nav_key_class")
internal sealed interface BiliPaiNavKey : NavKey {
    val routeBase: String
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val wallpaperZone: WallpaperPageZone
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val wallpaperZone: WallpaperPageZone
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val wallpaperZone: WallpaperPageZone
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val wallpaperZone: WallpaperPageZone
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val wallpaperZone: WallpaperPageZone
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val wallpaperZone: WallpaperPageZone
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    @Serializable
    data object MainHost : BiliPaiNavKey {
        override val routeBase: String = "main_host"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object Home : BiliPaiNavKey {
        override val routeBase: String = "home"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.HOME
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.HOME
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.HOME
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.HOME
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.HOME
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.HOME
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object ListenVideo : BiliPaiNavKey {
        override val routeBase: String = "listen_video"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object Dynamic : BiliPaiNavKey {
        override val routeBase: String = "dynamic"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class Search(
        val keyword: String = "",
        val openId: Long = 0L,
    ) : BiliPaiNavKey {
        override val routeBase: String = "search"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object SearchTrending : BiliPaiNavKey {
        override val routeBase: String = "search_trending"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class TopicDetail(
        val topicId: Long
    ) : BiliPaiNavKey {
        override val routeBase: String = "topic"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object Settings : BiliPaiNavKey {
        override val routeBase: String = "settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class SettingsCategory(
        val category: SettingsRootCategory,
    ) : BiliPaiNavKey {
        override val routeBase: String = "settings_category"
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
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
    }

    @Serializable
    data class SettingsSection(
        val detail: com.android.purebilibili.feature.settings.SettingsDetail,
    ) : BiliPaiNavKey {
        override val routeBase: String get() = "settings_section"
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object SettingsAssistant : BiliPaiNavKey {
        override val routeBase: String = "settings_assistant"
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object SettingsSearch : BiliPaiNavKey {
        override val routeBase: String = "settings_search"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object ProcessMemory : BiliPaiNavKey {
        override val routeBase: String = "process_memory"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object PerformanceHistory : BiliPaiNavKey {
        override val routeBase: String = "performance_history"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object OpenSourceLicenses : BiliPaiNavKey {
        override val routeBase: String = "open_source_licenses"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object AppearanceSettings : BiliPaiNavKey {
        override val routeBase: String = "appearance_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object HomeSettings : BiliPaiNavKey {
        override val routeBase: String = "home_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object IconSettings : BiliPaiNavKey {
        override val routeBase: String = "icon_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
    }

    @Serializable
    data object ThemeSkins : BiliPaiNavKey {
        override val routeBase: String = "theme_skins"
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object AnimationSettings : BiliPaiNavKey {
        override val routeBase: String = "animation_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object PlaybackSettings : BiliPaiNavKey {
        override val routeBase: String = "playback_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object PermissionSettings : BiliPaiNavKey {
        override val routeBase: String = "permission_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
    @Serializable
    data object SpacePrivacySettings : BiliPaiNavKey {
        override val routeBase: String = "space_privacy_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
    @Serializable
    data object LoginActivitySettings : BiliPaiNavKey {
        override val routeBase: String = "login_activity_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
    @Serializable
    data object MessageNotificationSettings : BiliPaiNavKey {
        override val routeBase: String = "message_notification_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object CustomPushSettings : BiliPaiNavKey {
        override val routeBase: String = "custom_push_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class PluginsSettings(
        val importUrl: String? = null
    ) : BiliPaiNavKey {
        override val routeBase: String = "plugins_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class BuiltinPluginSettings(val pluginId: String) : BiliPaiNavKey {
        override val routeBase: String = "builtin_plugin_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class JsonPluginEditor(val pluginId: String? = null) : BiliPaiNavKey {
        override val routeBase: String = "json_plugin_editor"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object PluginSkinCatalog : BiliPaiNavKey {
        override val routeBase: String = "plugin_skin_catalog"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object ContentFilterHistory : BiliPaiNavKey {
        override val routeBase: String = "content_filter_history"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class JsPluginContent(
        val pluginId: String
    ) : BiliPaiNavKey {
        override val routeBase: String = "js_plugin"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class ExternalMedia(
        val launchId: String
    ) : BiliPaiNavKey {
        override val routeBase: String = "external_media"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object BottomBarSettings : BiliPaiNavKey {
        override val routeBase: String = "bottom_bar_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object SettingsShare : BiliPaiNavKey {
        override val routeBase: String = "settings_share"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object WebDavBackup : BiliPaiNavKey {
        override val routeBase: String = "webdav_backup"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object TipsSettings : BiliPaiNavKey {
        override val routeBase: String = "tips_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object KeyboardShortcutsSettings : BiliPaiNavKey {
        override val routeBase: String = "keyboard_shortcuts_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object GamepadControlSettings : BiliPaiNavKey {
        override val routeBase: String = "gamepad_control_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object BlockedListSettings : BiliPaiNavKey {
        override val routeBase: String = "blocked_list_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object CommentFraudHistorySettings : BiliPaiNavKey {
        override val routeBase: String = "comment_fraud_history_settings"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object Login : BiliPaiNavKey {
        override val routeBase: String = "login"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object Profile : BiliPaiNavKey {
        override val routeBase: String = "profile"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.OWNED_HEADER
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.OWNED_HEADER
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.OWNED_HEADER
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.OWNED_HEADER
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.OWNED_HEADER
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.OWNED_HEADER
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object ProfileAccountEdit : BiliPaiNavKey {
        override val routeBase: String = "profile_account_edit"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class AccountLedger(val kind: com.android.purebilibili.data.model.AccountLedgerKind) : BiliPaiNavKey {
        override val routeBase: String = "account_ledger"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class AicuQuery(val uid: Long = 0L, val category: String = "COMMENT") : BiliPaiNavKey {
        override val routeBase: String = "aicu"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object History : BiliPaiNavKey {
        override val routeBase: String = "history"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object PersonalRecap : BiliPaiNavKey {
        override val routeBase: String = "personal_recap"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class PersonalRecapUps(
        val window: com.android.purebilibili.feature.list.PersonalRecapWindow,
        val stats: com.android.purebilibili.feature.list.PersonalVideoRecapStats,
    ) : BiliPaiNavKey {
        override val routeBase: String = "personal_recap_ups"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class HistorySearch(val query: String = "") : BiliPaiNavKey {
        override val routeBase: String = "history_search"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object Favorite : BiliPaiNavKey {
        override val routeBase: String = "favorite"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class FavoritePgc(val cinema: Boolean) : BiliPaiNavKey {
        override val routeBase: String = "favorite"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object FavoriteSubscribed : BiliPaiNavKey {
        override val routeBase: String = "favorite_subscribed"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object Subscriptions : BiliPaiNavKey {
        override val routeBase: String = "subscriptions"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class FavoriteSearch(
        val query: String = "",
        val scope: FavoriteSearchScope = FavoriteSearchScope.CURRENT_FOLDER,
        val subscribed: Boolean = false,
    ) : BiliPaiNavKey {
        override val routeBase: String = "favorite_search"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class LikedVideos(
        val mid: Long = 0L,
        val ownerName: String = "",
        val isCoinArchive: Boolean = false,
    ) : BiliPaiNavKey {
        override val routeBase: String = "liked_videos"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object WatchLater : BiliPaiNavKey {
        override val routeBase: String = "watch_later"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class WatchLaterSearch(val query: String = "") : BiliPaiNavKey {
        override val routeBase: String = "watch_later_search"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object Onboarding : BiliPaiNavKey {
        override val routeBase: String = "onboarding"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class Following(
        val mid: Long,
        val fans: Boolean = false,
    ) : BiliPaiNavKey {
        override val routeBase: String = if (fans) "fans" else "following"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class UpowerRank(
        val mid: Long,
        val name: String = "",
        val count: Long = 0L,
    ) : BiliPaiNavKey {
        override val routeBase: String = "upower_rank"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        companion object : BiliPaiNavKey {
            override val routeBase: String = "upower_rank"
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
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
        companion object : BiliPaiNavKey {
            override val routeBase: String = "upower_rank"
            override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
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
        }
    }

    @Serializable
    data class MemberGuard(
        val mid: Long,
        val name: String = "",
        val count: Long = 0L,
    ) : BiliPaiNavKey {
        override val routeBase: String = "member_guard"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        companion object : BiliPaiNavKey {
            override val routeBase: String = "member_guard"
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
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
        companion object : BiliPaiNavKey {
            override val routeBase: String = "member_guard"
            override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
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
        }
    }

    @Serializable
    data object DownloadList : BiliPaiNavKey {
        override val routeBase: String = "download_list"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class OfflineVideoPlayer(
        val taskId: String
    ) : BiliPaiNavKey {
        override val routeBase: String = "offline_video"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object LiveList : BiliPaiNavKey {
        override val routeBase: String = "live_list"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object LiveSearch : BiliPaiNavKey {
        override val routeBase: String = "live_search"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object LiveArea : BiliPaiNavKey {
        override val routeBase: String = "live_area"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class LiveAreaDetail(
        val parentAreaId: Int,
        val areaId: Int,
        val title: String = "",
        /** 每次进入分配自增 id，避免同级分区互跳后同一分区重复入栈时 contentKey 冲突。 */
        val openId: Long = 0L
    ) : BiliPaiNavKey {
        override val routeBase: String = "live_area_detail"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object LiveMatch : BiliPaiNavKey {
        override val routeBase: String = "live_match"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    /** 原生比赛详情页，cid 为比赛 id（x/esports/match/info）。 */
    @Serializable
    data class MatchInfo(val cid: Long) : BiliPaiNavKey {
        override val routeBase: String = "match_info"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object LiveFollowing : BiliPaiNavKey {
        override val routeBase: String = "live_following"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object Inbox : BiliPaiNavKey {
        override val routeBase: String = "inbox"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object ReplyMe : BiliPaiNavKey {
        override val routeBase: String = "message/reply_me"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object AtMe : BiliPaiNavKey {
        override val routeBase: String = "message/at_me"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object LikeMe : BiliPaiNavKey {
        override val routeBase: String = "message/like_me"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object SystemNotice : BiliPaiNavKey {
        override val routeBase: String = "message/system_notice"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class Chat(
        val talkerId: Long,
        val sessionType: Int,
        val userName: String = "",
        val userFace: String = ""
    ) : BiliPaiNavKey {
        override val routeBase: String = "chat"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data object Partition : BiliPaiNavKey {
        override val routeBase: String = "partition"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class Story(
        val seedBvid: String = "",
        val seedCid: Long = 0L,
        val seedCover: String = "",
        val seedTitle: String = "",
        val sourceRoute: String? = null,
        /** 每次从卡片直达时刷新，避免 SaveableState 复用坏掉的播放器会话。 */
        val openId: Long = 0L
    ) : BiliPaiNavKey {
        override val routeBase: String = "story"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class AudioMode(
        val sourceBvid: String = "",
        val sourceCid: Long = 0L,
        val sourceResumePositionMs: Long = 0L,
        val collectionMediaId: Long = 0L,
        val collectionSeasonId: Long = 0L,
        val collectionTitle: String = "",
    ) : BiliPaiNavKey {
        override val routeBase: String = "audio_mode"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class SeasonSeriesDetail(
        val type: String,
        val id: Long,
        val mid: Long,
        val title: String = "",
        val ownerName: String = "",
        val sharedElementTransition: Boolean = false
    ) : BiliPaiNavKey {
        override val routeBase: String = "season_series_detail"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class Bangumi(
        val initialType: Int = 1
    ) : BiliPaiNavKey {
        override val routeBase: String = "bangumi"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class BangumiPlayer(
        val seasonId: Long,
        val epId: Long,
        val resumePositionMs: Long = 0L,
        val isCourse: Boolean = false,
        val preferredAid: Long = 0L,
        val mediaId: Long = 0L,
    ) : BiliPaiNavKey {
        override val routeBase: String = "bangumi/play"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class WeeklySeries(val number: Int? = null) : BiliPaiNavKey {
        override val routeBase: String = "weekly_series"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class BgmDetail(
        val musicId: String,
        val aid: Long = 0,
        val cid: Long = 0,
        val showVideos: Boolean = false,
    ) : BiliPaiNavKey {
        override val routeBase: String = "bgm_detail"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class MusicDetail(
        val sid: Long
    ) : BiliPaiNavKey {
        override val routeBase: String = "music"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class NativeMusic(
        val title: String,
        val bvid: String,
        val cid: Long
    ) : BiliPaiNavKey {
        override val routeBase: String = "native_music"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class VideoDetail(
        val bvid: String,
        val cid: Long = 0L,
        val coverUrl: String = "",
        val startAudio: Boolean = false,
        val autoPortrait: Boolean = false,
        val fullscreen: Boolean = false,
        val resumePositionMs: Long = 0L,
        val commentRootRpid: Long = 0L,
        val commentTargetRpid: Long = 0L,
        val initialVertical: Boolean = false,
        /** 「竖屏直达」+ 卡片过渡：放大进详情壳后立刻进 standalone 竖屏全屏，不进内联详情。 */
        val directPortraitEntry: Boolean = false,
        val sourceRoute: String? = null,
        /** 每次进入详情时刷新，避免同一视频复用已退出会话的 SaveableState。 */
        val openId: Long = 0L,
        val title: String = "",
        val linkStartPositionMs: Long? = null,
        val suppressPortraitAutoEnter: Boolean = false,
    ) : BiliPaiNavKey {
        override val routeBase: String = "video"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class ArticleCollection(
        val collectionId: Long,
        val title: String = "",
        val currentArticleId: Long = 0L,
    ) : BiliPaiNavKey {
        override val routeBase: String = "article_collection"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class ArticleDetail(
        val articleId: Long,
        val title: String = "",
        val commentRootRpid: Long = 0L,
        val commentTargetRpid: Long = 0L,
    ) : BiliPaiNavKey {
        override val routeBase: String = "article"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class DynamicDetail(
        val dynamicId: String,
        val commentRootRpid: Long = 0L,
        val commentTargetRpid: Long = 0L,
        val openComments: Boolean = false,
    ) : BiliPaiNavKey {
        override val routeBase: String = "dynamic_detail"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class CommentDetail(
        val oid: Long,
        val rootId: Long,
        val targetId: Long = 0L,
        val type: Int = 1,
        val enterUri: String = ""
    ) : BiliPaiNavKey {
        override val routeBase: String = "comment_detail"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class Space(
        val mid: Long,
        val targetBvid: String = "",
    ) : BiliPaiNavKey {
        override val routeBase: String = "space"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.OWNED_HEADER
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.OWNED_HEADER
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.OWNED_HEADER
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.OWNED_HEADER
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.OWNED_HEADER
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.OWNED_HEADER
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class SpaceWebVideos(
        val mid: Long,
        val ownerName: String,
        val collectionType: String = "",
        val collectionId: Long = 0L,
    ) : BiliPaiNavKey {
        override val routeBase: String = "space_web_videos"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class Category(
        val tid: Int,
        val name: String = ""
    ) : BiliPaiNavKey {
        override val routeBase: String = "category"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.BROWSING
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class Live(
        val siteId: String = "bilibili",
        val roomId: String,
        val title: String = "",
        val uname: String = ""
    ) : BiliPaiNavKey {
        override val routeBase: String = "live"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class BangumiDetail(
        val seasonId: Long,
        val epId: Long = 0L,
        val mediaId: Long = 0L,
    ) : BiliPaiNavKey {
        override val routeBase: String = "bangumi"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class BangumiReview(
        val mediaId: Long,
        val title: String = ""
    ) : BiliPaiNavKey {
        override val routeBase: String = "bangumi_review"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.DETAIL
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class Web(
        val url: String,
        val title: String = "",
        /** 官方 H5 页面（如赛事主页）需要移动端 UA 才能按手机版渲染。 */
        val mobileUserAgent: Boolean = false,
    ) : BiliPaiNavKey {
        override val routeBase: String = "web"
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    @Serializable
    data class Unknown(
        val route: String
    ) : BiliPaiNavKey {
        override val routeBase: String = route.substringBefore("?").substringBefore("/")
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        override val wallpaperZone: WallpaperPageZone get() = WallpaperPageZone.EXCLUDED
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
}
