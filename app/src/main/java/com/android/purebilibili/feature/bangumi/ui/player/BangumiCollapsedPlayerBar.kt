// 文件路径: feature/bangumi/ui/player/BangumiCollapsedPlayerBar.kt
package com.android.purebilibili.feature.bangumi.ui.player

import com.android.purebilibili.core.ui.AppContentColors

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.material.icons.filled.PlayArrow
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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppIconButton
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.components.AppMorphingPlayPauseIcon
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.ui.components.AppMorphingPlayPauseIcon
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.ui.components.AppMorphingPlayPauseIcon
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.components.AppMorphingPlayPauseIcon
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.components.AppMorphingPlayPauseIcon
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.components.AppMorphingPlayPauseIcon
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource

/**
 * 播放器折叠导航栏 (对齐 PiliPlus 的下滑收起播放器交互)
 *
 * 当用户下滑列表时，播放器向上收起至 56dp 紧凑顶栏。
 * 包含：返回按钮、中间的「继续播放/立即播放」快捷操作。
 * 点击整栏可展开并恢复播放。
 */
@Composable
fun BangumiCollapsedPlayerBar(
    scrollRatio: Float,
    topInset: Dp,
    isPlaying: Boolean,
    isCompleted: Boolean = false,
    hasPlayed: Boolean = true,
    onBack: () -> Unit,
    onPlayClick: () -> Unit,
    modifier: Modifier = Modifier,
    scrollRatioProvider: (() -> Float)? = null,
) {
    if (scrollRatioProvider == null && scrollRatio <= 0f) return

    Box(
        modifier = modifier
            .drawBehind {
                val ratio = (scrollRatioProvider?.invoke() ?: scrollRatio).coerceIn(0f, 1f)
                if (ratio > 0f) {
                    drawRect(
                        color = Color.Black,
                        alpha = (ratio * 0.85f).coerceIn(0f, 1f),
                    )
                }
            }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    val ratio = (scrollRatioProvider?.invoke() ?: scrollRatio).coerceIn(0f, 1f)
                    alpha = ((ratio - 0.2f) / 0.8f).coerceIn(0f, 1f)
                }
        ) {
            if (topInset > 0.dp) {
                Spacer(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(topInset)
                        .background(MaterialTheme.colorScheme.surface)
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .background(MaterialTheme.colorScheme.surface)
                    .clickable(onClick = onPlayClick),
            ) {
                Row(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    AppIconButton(
                        onClick = onBack,
                        modifier = Modifier.size(48.dp)
                    ) {
                        AppIcon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.w12_back),
                            tint = AppContentColors.primaryText(),
                        )
                    }
                }

                Row(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    AppIcon(
                        imageVector = Icons.Filled.PlayArrow,
=======
                    AppMorphingPlayPauseIcon(
                        isPlaying = isPlaying && !isCompleted,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    AppMorphingPlayPauseIcon(
                        isPlaying = isPlaying && !isCompleted,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    AppMorphingPlayPauseIcon(
                        isPlaying = isPlaying && !isCompleted,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    AppMorphingPlayPauseIcon(
                        isPlaying = isPlaying && !isCompleted,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    AppMorphingPlayPauseIcon(
                        isPlaying = isPlaying && !isCompleted,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    AppMorphingPlayPauseIcon(
                        isPlaying = isPlaying && !isCompleted,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        contentDescription = null,
                        tint = AppContentColors.accent(),
                        modifier = Modifier.size(22.dp)
                    )
                    val playLabel = stringResource(
                        when {
                            !hasPlayed -> R.string.w12_play_now
                            isCompleted -> R.string.w12_replay
                            isPlaying -> R.string.w12_pause_playback
                            else -> R.string.w12_resume_playback
                        }
                    )
                    AppText(
                        text = playLabel,
                        color = AppContentColors.accent(),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}
