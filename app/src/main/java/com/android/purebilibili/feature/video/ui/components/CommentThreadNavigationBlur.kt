package com.android.purebilibili.feature.video.ui.components

import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import com.android.purebilibili.core.ui.LocalComponentMotionEnabled
import com.android.purebilibili.core.ui.LocalSystemReduceMotion
import com.android.purebilibili.core.ui.adaptive.MotionTier
import com.android.purebilibili.core.ui.isAppInDarkTheme
import com.android.purebilibili.core.ui.transition.NavigationBlurBlendFrame
import com.android.purebilibili.core.ui.transition.navigationBlurBlend
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.ui.transition.resolveNavigationBlurBlendFrame
import com.android.purebilibili.feature.settings.rememberSettingsNavigationConfiguration

private const val COMMENT_THREAD_BLUR_RADIUS_DP_DARK = 18f
private const val COMMENT_THREAD_BLUR_RADIUS_DP_LIGHT = 16f
private const val COMMENT_THREAD_MAX_BLUR_RADIUS_PX = 72f
private const val COMMENT_THREAD_MIN_BLUR_RADIUS_PX = 24f
=======
import com.android.purebilibili.core.ui.transition.resolveQuantizedNavigationBlurBlendFrame
import com.android.purebilibili.feature.settings.rememberSettingsNavigationConfiguration

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.ui.transition.resolveQuantizedNavigationBlurBlendFrame
import com.android.purebilibili.feature.settings.rememberSettingsNavigationConfiguration

>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.ui.transition.resolveQuantizedNavigationBlurBlendFrame
import com.android.purebilibili.feature.settings.rememberSettingsNavigationConfiguration

>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.transition.resolveQuantizedNavigationBlurBlendFrame
import com.android.purebilibili.feature.settings.rememberSettingsNavigationConfiguration

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.transition.resolveQuantizedNavigationBlurBlendFrame
import com.android.purebilibili.feature.settings.rememberSettingsNavigationConfiguration

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.transition.resolveQuantizedNavigationBlurBlendFrame
import com.android.purebilibili.feature.settings.rememberSettingsNavigationConfiguration

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
private const val COMMENT_THREAD_SCRIM_ALPHA_DARK = 0.22f
private const val COMMENT_THREAD_SCRIM_ALPHA_LIGHT = 0.12f

internal fun resolveCommentThreadBlurFrame(
    progress: Float,
    density: Float,
    isDarkTheme: Boolean,
    motionTier: MotionTier = MotionTier.Normal,
    sdkInt: Int = Build.VERSION.SDK_INT,
): NavigationBlurBlendFrame {
    val clamped = progress.coerceIn(0f, 1f)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val radiusDp = if (isDarkTheme) COMMENT_THREAD_BLUR_RADIUS_DP_DARK else COMMENT_THREAD_BLUR_RADIUS_DP_LIGHT
    val radiusPx = (radiusDp * density.coerceAtLeast(1f))
        .coerceIn(COMMENT_THREAD_MIN_BLUR_RADIUS_PX, COMMENT_THREAD_MAX_BLUR_RADIUS_PX)
    val maxScrim = if (isDarkTheme) COMMENT_THREAD_SCRIM_ALPHA_DARK else COMMENT_THREAD_SCRIM_ALPHA_LIGHT
    return resolveNavigationBlurBlendFrame(
        progress = clamped,
        motionTier = motionTier,
        isLightBackground = !isDarkTheme,
        sdkInt = sdkInt,
        maxBlurRadiusPx = radiusPx,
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
    val maxScrim = if (isDarkTheme) COMMENT_THREAD_SCRIM_ALPHA_DARK else COMMENT_THREAD_SCRIM_ALPHA_LIGHT
    return resolveQuantizedNavigationBlurBlendFrame(
        progress = clamped,
        density = density,
        motionTier = motionTier,
        isLightBackground = !isDarkTheme,
        sdkInt = sdkInt,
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
        scrimAlpha = maxScrim * clamped,
=======
        scrimAlpha = maxScrim * clamped,
        fineRadiusSteps = true,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        scrimAlpha = maxScrim * clamped,
        fineRadiusSteps = true,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        scrimAlpha = maxScrim * clamped,
        fineRadiusSteps = true,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )
}

/** Blur the covered comment content, never the foreground thread or its controls. */
@Composable
internal fun Modifier.commentThreadNavigationBlur(
    progress: () -> Float,
): Modifier {
    val enabled = rememberSettingsNavigationConfiguration().miuixTransitionBlurEnabled &&
        LocalComponentMotionEnabled.current && !LocalSystemReduceMotion.current
    if (!enabled) return this
    val density = LocalDensity.current.density
    val isDarkTheme = isAppInDarkTheme()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // 玻璃与原生共用；按屏幕密度换算稳定半径（由 BlurRenderEffectCache 缓存）并叠加轻度暗化，
=======
    // 玻璃与原生共用；按屏幕密度换算稳定半径并叠加轻度暗化，
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    // 玻璃与原生共用；按屏幕密度换算稳定半径并叠加轻度暗化，
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    // 玻璃与原生共用；按屏幕密度换算稳定半径并叠加轻度暗化，
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
    // 仅在绘制阶段读取连续权重，确保高分屏下楼中楼与主评论分层清晰。
    return navigationBlurBlend {
=======
    // 玻璃与原生共用；按屏幕密度换算稳定半径并叠加轻度暗化，
    // 仅在绘制阶段读取连续权重，确保高分屏下楼中楼与主评论分层清晰。
    return navigationBlurBlend(freezeOpaqueSource = true) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    // 玻璃与原生共用；按屏幕密度换算稳定半径并叠加轻度暗化，
    // 仅在绘制阶段读取连续权重，确保高分屏下楼中楼与主评论分层清晰。
    return navigationBlurBlend(freezeOpaqueSource = true) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    // 玻璃与原生共用；按屏幕密度换算稳定半径并叠加轻度暗化，
    // 仅在绘制阶段读取连续权重，确保高分屏下楼中楼与主评论分层清晰。
    return navigationBlurBlend(freezeOpaqueSource = true) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        resolveCommentThreadBlurFrame(
            progress = progress(),
            density = density,
            isDarkTheme = isDarkTheme,
        )
    }
}
