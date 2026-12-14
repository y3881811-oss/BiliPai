package com.android.purebilibili.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.compositionLocalOf

<<<<<<< HEAD
/** Selected video-cover ratio shared by feeds, recommendations and personal lists.
 * Poster, article and collection artwork keep their explicit content-specific ratios.
 */
internal val LocalVideoCardCoverAspectRatio = compositionLocalOf { 16f / 10f }
=======
/** 默认全局视频卡片封面比例（16:10）。 */
internal const val DEFAULT_VIDEO_CARD_COVER_ASPECT_RATIO = 16f / 10f

/** Selected video-cover ratio shared by global video cards (both grid and horizontal lists).
 * Poster, article and collection artwork keep their explicit content-specific ratios.
 */
internal val LocalVideoCardCoverAspectRatio = compositionLocalOf { DEFAULT_VIDEO_CARD_COVER_ASPECT_RATIO }
>>>>>>> 5accaa04c995f4793b83f28375225fc3a7d4dc94

@Composable
@ReadOnlyComposable
internal fun videoCardCoverAspectRatio(): Float = LocalVideoCardCoverAspectRatio.current
