package com.android.purebilibili.feature.live

import com.android.purebilibili.core.store.DanmakuSettings
import kotlin.math.roundToInt

internal enum class LiveDanmakuStyleOption {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    NormalFontScale, FullscreenFontScale, Opacity, Speed,
=======
    NormalFontScale, FullscreenFontScale, Opacity, Speed, DisplayArea,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    NormalFontScale, FullscreenFontScale, Opacity, Speed, DisplayArea,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    NormalFontScale, FullscreenFontScale, Opacity, Speed, DisplayArea,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    NormalFontScale, FullscreenFontScale, Opacity, Speed, DisplayArea,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    NormalFontScale, FullscreenFontScale, Opacity, Speed, DisplayArea,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    NormalFontScale, FullscreenFontScale, Opacity, Speed, DisplayArea,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    FontWeight, StrokeWidth, LineHeight, ScrollDuration, StaticDuration,
    SuperChatWidth, SuperChatOpacity, SuperChatScale,
}

/** 字号随全屏状态选择，其他样式保留窗口方向对应的存量设置。 */
internal fun resolveLiveDanmakuSettings(
    isLandscape: Boolean,
    isFullscreen: Boolean,
    normal: DanmakuSettings,
    fullscreen: DanmakuSettings,
): DanmakuSettings {
    val windowSettings = if (isLandscape) fullscreen else normal
    val fontSettings = if (isFullscreen) fullscreen else normal
    return windowSettings.copy(fontScale = fontSettings.fontScale)
}

/** 拖动仅覆盖样式字段，保留开关、过滤规则及另一种观看状态的字号。 */
internal fun applyLiveDanmakuStylePreview(
    saved: DanmakuSettings,
    isFullscreen: Boolean,
    preview: Map<LiveDanmakuStyleOption, Float>,
): DanmakuSettings = saved.copy(
    fontScale = preview[if (isFullscreen) LiveDanmakuStyleOption.FullscreenFontScale else LiveDanmakuStyleOption.NormalFontScale] ?: saved.fontScale,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    displayArea = preview[LiveDanmakuStyleOption.DisplayArea] ?: saved.displayArea,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    displayArea = preview[LiveDanmakuStyleOption.DisplayArea] ?: saved.displayArea,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    displayArea = preview[LiveDanmakuStyleOption.DisplayArea] ?: saved.displayArea,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    displayArea = preview[LiveDanmakuStyleOption.DisplayArea] ?: saved.displayArea,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    displayArea = preview[LiveDanmakuStyleOption.DisplayArea] ?: saved.displayArea,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    displayArea = preview[LiveDanmakuStyleOption.DisplayArea] ?: saved.displayArea,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    opacity = preview[LiveDanmakuStyleOption.Opacity] ?: saved.opacity,
    speed = preview[LiveDanmakuStyleOption.Speed] ?: saved.speed,
    fontWeight = preview[LiveDanmakuStyleOption.FontWeight]?.roundToInt() ?: saved.fontWeight,
    strokeWidth = preview[LiveDanmakuStyleOption.StrokeWidth] ?: saved.strokeWidth,
    lineHeight = preview[LiveDanmakuStyleOption.LineHeight] ?: saved.lineHeight,
    scrollDurationSeconds = preview[LiveDanmakuStyleOption.ScrollDuration] ?: saved.scrollDurationSeconds,
    staticDurationSeconds = preview[LiveDanmakuStyleOption.StaticDuration] ?: saved.staticDurationSeconds,
)

internal fun savedLiveDanmakuStyleValue(
    option: LiveDanmakuStyleOption,
    normal: DanmakuSettings,
    fullscreen: DanmakuSettings,
    isLandscape: Boolean,
    superChatWidth: Int,
    superChatOpacity: Float = 1f,
    superChatScale: Float = 1f,
): Float {
    val window = if (isLandscape) fullscreen else normal
    return when (option) {
        LiveDanmakuStyleOption.NormalFontScale -> normal.fontScale
        LiveDanmakuStyleOption.FullscreenFontScale -> fullscreen.fontScale
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        LiveDanmakuStyleOption.DisplayArea -> window.displayArea
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        LiveDanmakuStyleOption.DisplayArea -> window.displayArea
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        LiveDanmakuStyleOption.DisplayArea -> window.displayArea
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        LiveDanmakuStyleOption.DisplayArea -> window.displayArea
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        LiveDanmakuStyleOption.DisplayArea -> window.displayArea
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        LiveDanmakuStyleOption.DisplayArea -> window.displayArea
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        LiveDanmakuStyleOption.Opacity -> window.opacity
        LiveDanmakuStyleOption.Speed -> window.speed
        LiveDanmakuStyleOption.FontWeight -> window.fontWeight.toFloat()
        LiveDanmakuStyleOption.StrokeWidth -> window.strokeWidth
        LiveDanmakuStyleOption.LineHeight -> window.lineHeight
        LiveDanmakuStyleOption.ScrollDuration -> window.scrollDurationSeconds
        LiveDanmakuStyleOption.StaticDuration -> window.staticDurationSeconds
        LiveDanmakuStyleOption.SuperChatWidth -> superChatWidth.toFloat()
        LiveDanmakuStyleOption.SuperChatOpacity -> superChatOpacity
        LiveDanmakuStyleOption.SuperChatScale -> superChatScale
    }
}
