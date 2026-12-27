package com.android.purebilibili.feature.settings

import android.os.Build
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.store.PlaybackCompletionBehavior
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
import com.android.purebilibili.core.store.PlaybackCompletionBehavior
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.store.PlaybackCompletionBehavior
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.store.PlaybackCompletionBehavior
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.store.PlaybackCompletionBehavior
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.store.PlaybackCompletionBehavior
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.store.PlaybackCompletionBehavior
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class SettingsDiscoveryPolicyTest {

    @Test
    fun `filterAppearanceRecipesForApi hides liquid glass below Android 13`() {
        val belowApi33 = filterAppearanceRecipesForApi(sdkInt = Build.VERSION_CODES.S_V2)
        assertFalse(belowApi33.contains(AppearanceSceneRecipe.LIQUID_GLASS))
        assertTrue(belowApi33.contains(AppearanceSceneRecipe.NATIVE_MD3))

        val api33Plus = filterAppearanceRecipesForApi(sdkInt = Build.VERSION_CODES.TIRAMISU)
        assertTrue(api33Plus.contains(AppearanceSceneRecipe.LIQUID_GLASS))
    }

    @Test
    fun `resolveNextHiddenGemIndex wraps cleanly around catalog`() {
        assertEquals(1, resolveNextHiddenGemIndex(0, 6))
        assertEquals(0, resolveNextHiddenGemIndex(5, 6))
        assertEquals(0, resolveNextHiddenGemIndex(0, 0))
    }

    @Test
    fun `colloquial intent aliases match appearance and playback settings`() {
        assertTrue(
            resolveSettingsSearchResults("透明底栏").any { it.target == SettingsSearchTarget.INTERFACE_THEME },
            "Colloquial alias 透明底栏 should match interface/theme settings",
        )
        assertTrue(
            resolveSettingsSearchResults("声音忽大忽小").any { it.target == SettingsSearchTarget.PLAYBACK_QUALITY },
            "Colloquial alias 声音忽大忽小 should match playback settings",
        )
        assertTrue(
            resolveSettingsSearchResults("长按锁倍速").any { it.target == SettingsSearchTarget.FULLSCREEN_GESTURE },
            "Colloquial alias 长按锁倍速 should match fullscreen gesture settings",
        )
    }

    @Test
    fun `dynamic category highlight subtitles reflect active customization cleanly`() {
        assertEquals(
            "Miuix · 液态玻璃 · 动态取色 · 纯黑护眼",
            resolveAppearanceCategoryHighlightSubtitle(
                uiStyleLabel = "Miuix",
                liquidGlassEnabled = true,
                dynamicColorEnabled = true,
                amoledDarkEnabled = true,
            ),
        )
        assertEquals(
            "渐弱 20s · 响度均衡 · 自动连播",
            resolvePlaybackCategoryHighlightSubtitle(
                sleepFadeEnabled = true,
                sleepFadeDurationSec = 20,
                loudnessEnabled = true,
                autoPlayEnabled = true,
                fallbackSubtitle = "默认副标题",
            ),
        )
        assertEquals(
            "默认副标题",
            resolvePlaybackCategoryHighlightSubtitle(
                sleepFadeEnabled = false,
                sleepFadeDurationSec = 12,
                loudnessEnabled = false,
                autoPlayEnabled = false,
                fallbackSubtitle = "默认副标题",
            ),
        )
        assertEquals(
            "触感已开（9/11 场景）· 卡片动效",
            resolveAnimationCategoryHighlightSubtitle(
                hapticEnabled = true,
                enabledSceneCount = 9,
                totalSceneCount = 11,
                fallbackSubtitle = "默认",
            ),
        )
        assertEquals(
            "触感已开（柔和平衡 · 11/11 场景）· 卡片动效",
            resolveAnimationCategoryHighlightSubtitle(
                hapticEnabled = true,
                enabledSceneCount = 11,
                totalSceneCount = 11,
                fallbackSubtitle = "默认",
                hapticTextureLabel = "柔和平衡",
            ),
        )
    }

    @Test
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    fun `collectCustomizedAppearanceAndPlaybackSettings only returns non-default items`() {
        assertTrue(
=======
    fun appearanceSummaryUsesLightweightDefaultsAndReportsScheduleAndRetoning() {
        fun summary(glass: Boolean, schedule: Boolean, source: Md3ColorSource) =
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
    fun appearanceSummaryUsesLightweightDefaultsAndReportsScheduleAndRetoning() {
        fun summary(glass: Boolean, schedule: Boolean, source: Md3ColorSource) =
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    fun appearanceSummaryUsesLightweightDefaultsAndReportsScheduleAndRetoning() {
        fun summary(glass: Boolean, schedule: Boolean, source: Md3ColorSource) =
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    fun appearanceSummaryUsesLightweightDefaultsAndReportsScheduleAndRetoning() {
        fun summary(glass: Boolean, schedule: Boolean, source: Md3ColorSource) =
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    fun appearanceSummaryUsesLightweightDefaultsAndReportsScheduleAndRetoning() {
        fun summary(glass: Boolean, schedule: Boolean, source: Md3ColorSource) =
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    fun appearanceSummaryUsesLightweightDefaultsAndReportsScheduleAndRetoning() {
        fun summary(glass: Boolean, schedule: Boolean, source: Md3ColorSource) =
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    fun appearanceSummaryUsesLightweightDefaultsAndReportsScheduleAndRetoning() {
        fun summary(glass: Boolean, schedule: Boolean, source: Md3ColorSource) =
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            collectCustomizedAppearanceSettings(
                uiStyleLabel = "Material 3",
                isDefaultUiStyle = true,
                themeModeLabel = "跟随系统",
                isFollowSystemTheme = true,
                amoledDarkEnabled = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                liquidGlassEnabled = true,
                dynamicColorEnabled = true,
                focusViewingHideStatsEnabled = false,
            ).isEmpty()
        )
        val appearanceDiff = collectCustomizedAppearanceSettings(
            uiStyleLabel = "Miuix",
            isDefaultUiStyle = false,
            themeModeLabel = "深色模式",
            isFollowSystemTheme = false,
            amoledDarkEnabled = true,
            liquidGlassEnabled = false,
            dynamicColorEnabled = true,
            focusViewingHideStatsEnabled = true,
        )
        assertEquals(5, appearanceDiff.size)

        val playbackDiff = collectCustomizedPlaybackSettings(
            autoPlayEnabled = true,
            bgPlayEnabled = false,
            loudnessEnabled = true,
            sleepFadeEnabled = true,
            sleepFadeDurationSec = 25,
            longPressSpeedLockEnabled = false,
            twoFingerVerticalSpeedEnabled = true,
        )
        assertEquals(4, playbackDiff.size)
        assertTrue(playbackDiff.any { it.title == "定时渐弱淡出时长" && it.currentValue == "25 秒" })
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
                liquidGlassEnabled = glass,
                colorSource = source,
                focusViewingHideStatsEnabled = false,
                scheduleEnabled = schedule,
            )
        assertTrue(summary(false, false, Md3ColorSource.FOLLOW_WALLPAPER).isEmpty())
        val changes = summary(true, true, Md3ColorSource.WALLPAPER_RETONED)
        assertEquals(3, changes.size)
        assertTrue(changes.any { it.title == "液态玻璃" && it.defaultValue == "已关闭" })
        assertTrue(changes.any { it.title == "定时深色模式" })
        assertTrue(changes.any { it.currentValue == Md3ColorSource.WALLPAPER_RETONED.label })
    }

    @Test
    fun playbackSummaryIncludesCompletionAndHiddenFadeDuration() {
        fun summary(defaults: Boolean) = collectCustomizedPlaybackSettings(
<<<<<<< HEAD
<<<<<<< HEAD
            autoPlayEnabled = !defaults,
            bgPlayEnabled = !defaults,
            completion = if (defaults) PlaybackCompletionBehavior.STOP_AFTER_CURRENT
                else PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC,
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            autoPlayEnabled = defaults,
            bgPlayEnabled = !defaults,
            completion = if (defaults) PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC
                else PlaybackCompletionBehavior.STOP_AFTER_CURRENT,
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            stopOnExit = defaults,
            ambientEnabled = !defaults,
            loudnessEnabled = false,
            sleepFadeEnabled = defaults,
            sleepFadeDurationSec = if (defaults) 12 else 25,
            longPressSpeedLockEnabled = false,
            twoFingerVerticalSpeedEnabled = false,
        )
        assertTrue(summary(true).isEmpty())
        val changes = summary(false)
        assertEquals(7, changes.size)
<<<<<<< HEAD
<<<<<<< HEAD
        assertTrue(changes.any { it.title == "视频播完后" && it.defaultValue == "播完暂停" })
        assertTrue(changes.any { it.title == "渐弱淡出时长" && it.currentValue == "25 秒" })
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
        assertTrue(changes.any { it.title == "视频播完后" && it.defaultValue == PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC.label })
        assertTrue(changes.any { it.title == "渐弱淡出时长" && it.currentValue == "25 秒" })
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        assertTrue(changes.any { it.title == "视频播完后" && it.defaultValue == PlaybackCompletionBehavior.CONTINUE_CURRENT_LOGIC.label })
        assertTrue(changes.any { it.title == "渐弱淡出时长" && it.currentValue == "25 秒" })
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
}
