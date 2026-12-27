package com.android.purebilibili.feature.video.screen

import androidx.compose.runtime.compositionLocalOf

/** 外层已提供列表/详情分栏时，详情内部使用纵向简介与相关推荐。 */
internal val LocalVideoCompanionPane = compositionLocalOf { false }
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

/** 仅在来源页与视频可分栏时提供外层实际采用的占屏模式。手动单栏无需等待展开。 */
internal val LocalCompanionVideoFillsWindow = compositionLocalOf<Boolean?> { null }

/** 大屏伴随分栏当前正在右栏播放的视频 BVID，供左栏列表实时高亮正在播放卡片。 */
internal val LocalCompanionActiveVideoBvid = compositionLocalOf<String?> { null }

internal fun isCompanionActiveVideoCard(
    activeBvid: String?,
    cardBvid: String,
): Boolean = !activeBvid.isNullOrBlank() && activeBvid == cardBvid

/**
 * 伴随右栏连续切换普通视频时复用详情宿主（ViewModel/ExoPlayer/PlayerView/弹幕宿主），
 * 仅做页内换片避免整棵组合重建与 PlaybackService 反复启停。
 * 含特殊直达模式（听视频/自动竖屏/直达评论楼层/全屏直入/显式跳转时间戳）仍新建宿主会话。
 */
internal fun shouldReuseCompanionVideoDetailHost(
    hasPreviousHost: Boolean,
    previousUsesSpecialEntryMode: Boolean,
    incomingUsesSpecialEntryMode: Boolean,
    incomingHasExplicitLinkSeek: Boolean,
    incomingOpenId: Long,
): Boolean = hasPreviousHost &&
    !previousUsesSpecialEntryMode &&
    !incomingUsesSpecialEntryMode &&
    !incomingHasExplicitLinkSeek &&
    incomingOpenId == 0L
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
