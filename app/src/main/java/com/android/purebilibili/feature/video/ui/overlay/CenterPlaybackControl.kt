package com.android.purebilibili.feature.video.ui.overlay

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Pause
import androidx.compose.runtime.Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.DisposableEffect
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.DisposableEffect
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.DisposableEffect
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.AppContentColors
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.ui.AppContentColors
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.ui.AppContentColors
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.AppContentColors
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.AppContentColors
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.AppContentColors
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.ui.LocalAppThemeConfig
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppIconButton
import com.android.purebilibili.core.ui.components.AppSurface
import com.android.purebilibili.core.ui.motion.continuityTween
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.feature.video.ui.section.LocalPlayerFeedbackCapture
import com.android.purebilibili.feature.video.ui.section.playerBackdropRecordingAllowed
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.feature.video.ui.section.LocalPlayerFeedbackCapture
import com.android.purebilibili.feature.video.ui.section.playerBackdropRecordingAllowed
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.feature.video.ui.section.LocalPlayerFeedbackCapture
import com.android.purebilibili.feature.video.ui.section.playerBackdropRecordingAllowed
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R

/** 横竖屏和各材质读取同一份选择；设置未到达时也默认隐藏中央按钮。 */
@Composable
internal fun rememberHideCenterPlayback(): Boolean {
    val context = LocalContext.current
    val hidden by remember(context) {
        com.android.purebilibili.core.store.player.PlayerSettingsStore.getHideCenterPlayback(context)
    }.collectAsStateWithLifecycle(initialValue = true)
    return hidden
}

/** The central play/pause target follows the visibility of the rest of the player controls. */
@Composable
internal fun CenterPlaybackControl(
    visible: Boolean,
    isPlaying: Boolean,
    onPlayPause: () -> Unit,
    diameter: Dp,
    modifier: Modifier = Modifier,
    viewportTopInset: Dp = 0.dp,
    loading: Boolean = false,
) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val glass = LocalAppThemeConfig.current.liquidGlassEnabled
=======
    val glassEnabled = LocalAppThemeConfig.current.playerGlassEnabled
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val glassEnabled = LocalAppThemeConfig.current.playerGlassEnabled
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val glassEnabled = LocalAppThemeConfig.current.playerGlassEnabled
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    // Inline chrome also covers the status-bar backdrop; that band is not part of the video viewport.
    Box(
        modifier = modifier.fillMaxSize().padding(top = viewportTopInset),
        contentAlignment = Alignment.Center,
    ) {
        AnimatedVisibility(
            visible = visible,
            modifier = Modifier.testTag("player_play_pause"),
            enter = fadeIn(continuityTween(200)),
            exit = fadeOut(continuityTween(200)),
        ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            val capture = LocalPlayerFeedbackCapture.current
            val backdropAllowed = glassEnabled && playerBackdropRecordingAllowed()
            if (backdropAllowed && capture != null) {
                DisposableEffect(capture) {
                    capture.feedbackConsumers++
                    onDispose { capture.feedbackConsumers-- }
                }
            }
            val resolvedBackdrop = if (backdropAllowed) {
                capture?.readyBackdrop ?: LocalPlayerPageBackdrop.current
            } else null
            val glassSurfaceActive = glassEnabled && resolvedBackdrop != null

<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            PlayerControlTouchBounds(height = diameter) {
                PlayerControlGlassDock(
                    enabled = true,
                    shape = CircleShape,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                    feedbackBackdrop = resolvedBackdrop,
                    minimumReadabilityScrimAlpha = 0.22f,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    feedbackBackdrop = resolvedBackdrop,
                    minimumReadabilityScrimAlpha = 0.22f,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    feedbackBackdrop = resolvedBackdrop,
                    minimumReadabilityScrimAlpha = 0.22f,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    modifier = Modifier.size(diameter),
                ) {
                    AppSurface(
                        shape = CircleShape,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        color = if (glass) Color.Transparent else Color.Black.copy(alpha = 0.38f),
                        border = if (glass) null else BorderStroke(1.dp, Color.White.copy(alpha = 0.18f)),
=======
                        color = if (glassSurfaceActive) Color.Transparent else Color.Black.copy(alpha = 0.38f),
                        border = if (glassSurfaceActive) null else BorderStroke(1.dp, Color.White.copy(alpha = 0.18f)),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        color = if (glassSurfaceActive) Color.Transparent else Color.Black.copy(alpha = 0.38f),
                        border = if (glassSurfaceActive) null else BorderStroke(1.dp, Color.White.copy(alpha = 0.18f)),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        color = if (glassSurfaceActive) Color.Transparent else Color.Black.copy(alpha = 0.38f),
                        border = if (glassSurfaceActive) null else BorderStroke(1.dp, Color.White.copy(alpha = 0.18f)),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        modifier = Modifier.fillMaxSize(),
                    ) {
                        AppIconButton(
                            onClick = onPlayPause,
                            modifier = Modifier.fillMaxSize(),
                        ) {
                            // Native icon-button implementations must not shift the glyph within the target.
                            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                AppIcon(
                                    imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                    contentDescription = stringResource(if (isPlaying) R.string.w9v_play_pause else R.string.w9v_play_start),
                                    tint = Color.White,
                                    modifier = Modifier.size(diameter * 0.48f),
                                )
                            }
                        }
                    }
                    if (visible && loading) {
                        BiliTvAnimatedBufferingIndicator(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            tint = Color.White,
=======
                            tint = AppContentColors.accent(),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            tint = AppContentColors.accent(),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            tint = AppContentColors.accent(),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            tint = AppContentColors.accent(),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            tint = AppContentColors.accent(),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            tint = AppContentColors.accent(),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            size = 20.dp,
                            modifier = Modifier.align(Alignment.TopEnd).offset(x = 6.dp, y = (-6).dp),
                        )
                    }
                }
            }
        }
    }
}
