package com.android.purebilibili.core.store

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.mutablePreferencesOf
import com.android.purebilibili.core.store.home.HomeSettingsStore
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class HomeSettingsStoreParityTest {

    @Test
    fun `home store maps defaults the same way as settings manager policy`() {
        val prefs = mutablePreferencesOf()

        assertEquals(
            mapHomeSettingsFromPreferences(prefs),
            HomeSettingsStore.mapFromPreferences(prefs)
        )
    }

    @Test
    fun `home store maps populated preferences the same way as settings manager policy`() {
        val prefs = mutablePreferencesOf(
            intPreferencesKey("display_mode") to 1,
            booleanPreferencesKey("bottom_bar_floating") to false,
            intPreferencesKey("bottom_bar_label_mode") to 2
        )

        assertEquals(
            mapHomeSettingsFromPreferences(prefs),
            HomeSettingsStore.mapFromPreferences(prefs)
        )
    }

    @Test
    fun `home settings keep retired card surface effects disabled`() {
        val result = mapHomeSettingsFromPreferences(mutablePreferencesOf())

        assertFalse(result.showHomeCoverGlassBadges)
        assertFalse(result.showHomeInfoGlassBadges)
        assertEquals(HomeCardBadgeEffectMode.OFF, result.homeCardBadgeEffectMode)
        assertEquals(HomeCardInfoGlassMode.OFF, result.homeCardInfoGlassMode)
        assertEquals(HomeWallpaperEffectMode.OFF, result.homeWallpaperEffectMode)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        assertEquals(HomeWallpaperEffectScope.GLOBAL, result.homeWallpaperEffectScope)
=======
        assertEquals(HomeWallpaperEffectScope.BROWSING, result.homeWallpaperEffectScope)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        assertEquals(HomeWallpaperEffectScope.BROWSING, result.homeWallpaperEffectScope)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        assertEquals(HomeWallpaperEffectScope.BROWSING, result.homeWallpaperEffectScope)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        assertEquals(HomeWallpaperEffectScope.BROWSING, result.homeWallpaperEffectScope)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        assertEquals(HomeWallpaperEffectScope.BROWSING, result.homeWallpaperEffectScope)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        assertEquals(HomeWallpaperEffectScope.BROWSING, result.homeWallpaperEffectScope)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        assertFalse(result.showHomeUpBadges)
        assertFalse(result.showHomeUpAvatars)
        assertTrue(result.showHomePublishTime)
        assertEquals(HomeDurationStyle.OUTSIDE_COVER, result.homeDurationStyle)
    }

    @Test
    fun `home settings ignore saved retired card surface effects`() {
        val prefs = mutablePreferencesOf(
            intPreferencesKey("home_card_badge_effect_mode") to HomeCardBadgeEffectMode.LIGHT_BLUR.value,
            intPreferencesKey("home_card_info_glass_mode") to HomeCardInfoGlassMode.REALTIME_BLUR.value,
            intPreferencesKey("home_wallpaper_effect_mode") to HomeWallpaperEffectMode.OFF.value,
            intPreferencesKey("home_wallpaper_effect_scope") to HomeWallpaperEffectScope.HOME_ONLY.value,
            booleanPreferencesKey("home_up_badges_visible") to false,
            booleanPreferencesKey("home_up_avatars_visible") to false,
            booleanPreferencesKey("home_video_duration_badges_visible") to false
        )

        val result = mapHomeSettingsFromPreferences(prefs)

        assertFalse(result.showHomeCoverGlassBadges)
        assertFalse(result.showHomeInfoGlassBadges)
        assertEquals(HomeCardBadgeEffectMode.OFF, result.homeCardBadgeEffectMode)
        assertEquals(HomeCardInfoGlassMode.OFF, result.homeCardInfoGlassMode)
        assertEquals(HomeWallpaperEffectMode.OFF, result.homeWallpaperEffectMode)
        assertEquals(HomeWallpaperEffectScope.HOME_ONLY, result.homeWallpaperEffectScope)
        assertEquals(false, result.showHomeUpBadges)
        assertEquals(false, result.showHomeUpAvatars)
        assertEquals(HomeDurationStyle.HIDDEN, result.homeDurationStyle)
    }

    @Test
    fun `home settings ignore retired badge mode when info glass is unset`() {
        val prefs = mutablePreferencesOf(
            intPreferencesKey("home_card_badge_effect_mode") to HomeCardBadgeEffectMode.LIGHT_BLUR.value
        )
        val result = mapHomeSettingsFromPreferences(prefs)
        assertEquals(HomeCardBadgeEffectMode.OFF, result.homeCardBadgeEffectMode)
        assertEquals(HomeCardInfoGlassMode.OFF, result.homeCardInfoGlassMode)
    }

    @Test
    fun `home settings map legacy both glass flags off to effect off`() {
        val prefs = mutablePreferencesOf(
            booleanPreferencesKey("home_cover_glass_badges_visible") to false,
            booleanPreferencesKey("home_info_glass_badges_visible") to false
        )
        val result = mapHomeSettingsFromPreferences(prefs)
        assertEquals(HomeCardBadgeEffectMode.OFF, result.homeCardBadgeEffectMode)
        assertFalse(result.showHomeCoverGlassBadges)
        assertFalse(result.showHomeInfoGlassBadges)
    }
}
