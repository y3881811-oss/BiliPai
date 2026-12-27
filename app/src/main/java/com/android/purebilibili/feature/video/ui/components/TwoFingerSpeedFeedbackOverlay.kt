package com.android.purebilibili.feature.video.ui.components

<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.liquidglass.primitives.withGlassCorners
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.liquidglass.primitives.withGlassCorners
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.ui.AppContentColors

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import com.android.purebilibili.core.ui.components.AppIcon
import androidx.compose.material3.MaterialTheme
import com.android.purebilibili.core.ui.components.AppText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.purebilibili.core.ui.blur.unifiedBlur
import com.android.purebilibili.core.ui.components.AppSurface
import com.android.purebilibili.feature.video.ui.gesture.TwoFingerSpeedGestureMode
import dev.chrisbanes.haze.HazeState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.SwapHoriz
import androidx.compose.material.icons.outlined.SwapVert
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.ContainerLevel
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R

@Composable
fun BoxScope.TwoFingerSpeedFeedbackOverlay(
    visible: Boolean,
    speed: Float,
    mode: TwoFingerSpeedGestureMode,
    hazeState: HazeState? = null,
    modifier: Modifier = Modifier
) {
    if (mode == TwoFingerSpeedGestureMode.Off) return

<<<<<<< HEAD
<<<<<<< HEAD
    val shape = AppShapes.container(ContainerLevel.Floating)
=======
    val shape = AppShapes.container(ContainerLevel.Floating).withGlassCorners(playerFeedbackGlassEnabled())
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val shape = AppShapes.container(ContainerLevel.Floating).withGlassCorners(playerFeedbackGlassEnabled())
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val cueText = when (mode) {
        TwoFingerSpeedGestureMode.Vertical -> stringResource(R.string.w10v_two_finger_v_speed)
        TwoFingerSpeedGestureMode.Horizontal -> stringResource(R.string.w10v_two_finger_h_speed)
        TwoFingerSpeedGestureMode.Off -> ""
    }
    val cueIcon = when (mode) {
        TwoFingerSpeedGestureMode.Vertical -> Icons.Outlined.SwapVert
        TwoFingerSpeedGestureMode.Horizontal -> Icons.Outlined.SwapHoriz
        TwoFingerSpeedGestureMode.Off -> Icons.Outlined.SwapVert
    }
    val gradientColors = listOf(
        AppContentColors.accent().copy(alpha = 0.18f),
        MaterialTheme.colorScheme.surface.copy(alpha = 0.10f),
        MaterialTheme.colorScheme.secondary.copy(alpha = 0.14f)
    )

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + scaleIn(initialScale = 0.94f),
        exit = fadeOut() + scaleOut(targetScale = 0.96f),
        modifier = modifier
            .align(Alignment.TopCenter)
            .padding(top = 18.dp)
    ) {
        // 没有背景采样的播放器也需要在亮画面上保持文字对比度。
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val blurModifier = if (hazeState != null) Modifier.unifiedBlur(hazeState) else Modifier
        AppSurface(
            color = if (hazeState != null) {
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
        val glass = playerFeedbackGlassEnabled()
        val blurModifier = when {
            glass -> Modifier.playerFeedbackSurface(shape, Color.Black.copy(alpha = 0.72f))
            hazeState != null -> Modifier.unifiedBlur(hazeState)
            else -> Modifier
        }
        AppSurface(
            color = if (glass) Color.Transparent else if (hazeState != null) {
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
                MaterialTheme.colorScheme.surface.copy(alpha = 0.06f)
            } else {
                Color.Black.copy(alpha = 0.72f)
            },
            contentColor = Color.White,
            tonalElevation = 0.dp,
            shadowElevation = 0.dp,
            shape = shape,
            modifier = Modifier
                .clip(shape)
                .then(blurModifier)
                .border(
                    width = 1.dp,
                    color = Color.White.copy(alpha = 0.18f),
                    shape = shape
                )
                .widthIn(min = 176.dp)
        ) {
            Box(
                modifier = Modifier
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    .background(Brush.horizontalGradient(gradientColors))
=======
                    .then(if (glass) Modifier else Modifier.background(Brush.horizontalGradient(gradientColors)))
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    .then(if (glass) Modifier else Modifier.background(Brush.horizontalGradient(gradientColors)))
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    .then(if (glass) Modifier else Modifier.background(Brush.horizontalGradient(gradientColors)))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    .then(if (glass) Modifier else Modifier.background(Brush.horizontalGradient(gradientColors)))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    .then(if (glass) Modifier else Modifier.background(Brush.horizontalGradient(gradientColors)))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    .then(if (glass) Modifier else Modifier.background(Brush.horizontalGradient(gradientColors)))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    .padding(horizontal = 18.dp, vertical = 12.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        AppIcon(
                            imageVector = cueIcon,
                            contentDescription = null,
                            tint = Color.White.copy(alpha = 0.86f),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.size(6.dp))
                        AppText(
                            text = cueText,
                            color = Color.White.copy(alpha = 0.76f),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Medium
                        )
                    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    AppText(
=======
                    if (glass) {
                        GlassSpeedNumber(speed, MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                    } else AppText(
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    if (glass) {
                        GlassSpeedNumber(speed, MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                    } else AppText(
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    if (glass) {
                        GlassSpeedNumber(speed, MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                    } else AppText(
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    if (glass) {
                        GlassSpeedNumber(speed, MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                    } else AppText(
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    if (glass) {
                        GlassSpeedNumber(speed, MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                    } else AppText(
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    if (glass) {
                        GlassSpeedNumber(speed, MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                    } else AppText(
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        text = PlaybackSpeed.formatSpeedFull(speed),
                        color = Color.White.copy(alpha = 0.98f),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
