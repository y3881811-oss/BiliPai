package com.android.purebilibili.feature.video.ui.overlay

/** 播放器顶栏按窗口方向与全屏状态选择操作。 */
internal data class TopControlBarLayoutPolicy(
    val showTitle: Boolean,
    val showStatus: Boolean,
    val showAudio: Boolean,
    val showCast: Boolean,
    val showDanmakuActions: Boolean,
    val showEngagement: Boolean,
    val showDislike: Boolean,
) {
    val buttonWidthDp: Int get() = 42
    val buttonHeightDp: Int get() = 34
    val verticalPaddingDp: Int get() = 12
    val titleFontSp: Int get() = 16
    val statusFontSp: Int get() = 13
    val onlineCountFontSp: Int get() = 11
}

internal fun resolveTopControlBarLayoutPolicy(
    isPortrait: Boolean,
    isFullscreen: Boolean,
    horizontalScreen: Boolean = true,
    isFileSource: Boolean = false,
    isUgc: Boolean = true,
    showFullscreenActionItems: Boolean = true,
): TopControlBarLayoutPolicy = TopControlBarLayoutPolicy(
    showTitle = isFullscreen || (!horizontalScreen && !isPortrait),
    showStatus = !isPortrait && (isFullscreen || !horizontalScreen),
    showAudio = !isFileSource && isUgc && (!isFullscreen || !isPortrait),
    showCast = !isFileSource && (!isFullscreen || !isPortrait),
    showDanmakuActions = !isPortrait || isFullscreen,
    showEngagement = !isFileSource && isFullscreen && showFullscreenActionItems,
    showDislike = isUgc,
)

internal fun shouldApplyStatusBarPaddingToTopControlBar(
    isFullscreen: Boolean = false,
    statusBarVisible: Boolean = isFullscreen,
): Boolean = com.android.purebilibili.feature.video.screen
    .shouldApplyStatusBarPaddingToVideoPlayerChrome(statusBarVisible = statusBarVisible)

internal fun shouldPollTopControlBarClock(
    showCurrentTime: Boolean,
    hostLifecycleStarted: Boolean,
): Boolean = showCurrentTime && hostLifecycleStarted

internal fun shouldPollTopControlBarBattery(
    showBatteryLevel: Boolean,
    hostLifecycleStarted: Boolean,
): Boolean = showBatteryLevel && hostLifecycleStarted
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/** 全屏顶栏按钮显示配置同时作用于横屏全屏和单视频竖屏全屏；非全屏与精简竖屏保留固定布局。 */
internal fun shouldShowFullscreenTopBarItem(
    isFullscreen: Boolean,
    simplifiedPortrait: Boolean,
    item: com.android.purebilibili.core.store.FullscreenTopBarItem,
    visibleTopBarItems: Set<com.android.purebilibili.core.store.FullscreenTopBarItem>,
): Boolean = !isFullscreen || simplifiedPortrait || item in visibleTopBarItems
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
