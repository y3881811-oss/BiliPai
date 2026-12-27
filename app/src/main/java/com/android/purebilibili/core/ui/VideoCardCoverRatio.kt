package com.android.purebilibili.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.compositionLocalOf

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/** Selected video-cover ratio shared by feeds, recommendations and personal lists.
 * Poster, article and collection artwork keep their explicit content-specific ratios.
 */
internal val LocalVideoCardCoverAspectRatio = compositionLocalOf { 16f / 10f }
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
/** 默认全局视频卡片封面比例（16:10）。 */
internal const val DEFAULT_VIDEO_CARD_COVER_ASPECT_RATIO = 16f / 10f

/** Selected video-cover ratio shared by global video cards (both grid and horizontal lists).
 * Poster, article and collection artwork keep their explicit content-specific ratios.
 */
internal val LocalVideoCardCoverAspectRatio = compositionLocalOf { DEFAULT_VIDEO_CARD_COVER_ASPECT_RATIO }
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

@Composable
@ReadOnlyComposable
internal fun videoCardCoverAspectRatio(): Float = LocalVideoCardCoverAspectRatio.current
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

/**
 * 相关推荐与横向列表封面比例：16:10 / 16:9 宽屏档位正常跟随；
 * 4:3 仅用于首页等网格卡片，此处保持默认 16:10，避免横卡被压窄或触发额外 cover43 请求。
 */
internal fun resolveNonGridVideoCardCoverAspectRatio(
    globalAspectRatio: Float,
): Float {
    if (!globalAspectRatio.isFinite() || globalAspectRatio <= 0f) {
        return DEFAULT_VIDEO_CARD_COVER_ASPECT_RATIO
    }
    return if (globalAspectRatio < 1.5f) {
        DEFAULT_VIDEO_CARD_COVER_ASPECT_RATIO
    } else {
        globalAspectRatio
    }
}

@Composable
@ReadOnlyComposable
internal fun nonGridVideoCardCoverAspectRatio(): Float =
    resolveNonGridVideoCardCoverAspectRatio(LocalVideoCardCoverAspectRatio.current)
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
