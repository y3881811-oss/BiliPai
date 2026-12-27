// SPDX-License-Identifier: GPL-3.0-only
package com.android.purebilibili.navigation3.predictiveback

import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.motion.AppMotionEasing
import top.yukonga.miuix.kmp.nav.transition.NavMotion
import top.yukonga.miuix.kmp.nav.transition.NavSettleSpec
import top.yukonga.miuix.kmp.nav.transition.NavTransition
import top.yukonga.miuix.kmp.nav.transition.navGraphicsTransition

internal data class PageTransitionPreset(
    val originX: Float = 0f,
    val originY: Float = 0f,
    val fades: Boolean = false,
    val minimumScale: Float = 1f,
    val coveredPageMovement: Boolean = false,
    val offsetDp: Float = 0f,
)

internal fun resolvePageTransitionPreset(style: BiliPaiPredictiveBackAnimationStyle): PageTransitionPreset =
    requireNotNull(pageTransitionPresetOrNull(style)) { "Not a page transition preset: $style" }

internal fun pageTransitionPresetOrNull(style: BiliPaiPredictiveBackAnimationStyle): PageTransitionPreset? =
    when (style) {
        BiliPaiPredictiveBackAnimationStyle.FADE -> PageTransitionPreset(fades = true, offsetDp = 50f)
        BiliPaiPredictiveBackAnimationStyle.FADE_IN -> PageTransitionPreset(fades = true)
        BiliPaiPredictiveBackAnimationStyle.RIGHT_TO_LEFT -> PageTransitionPreset(originX = 1f)
        BiliPaiPredictiveBackAnimationStyle.LEFT_TO_RIGHT -> PageTransitionPreset(originX = -1f)
        BiliPaiPredictiveBackAnimationStyle.UP_TO_DOWN -> PageTransitionPreset(originY = -1f)
        BiliPaiPredictiveBackAnimationStyle.DOWN_TO_UP -> PageTransitionPreset(originY = 1f)
        BiliPaiPredictiveBackAnimationStyle.RIGHT_TO_LEFT_FADE ->
            PageTransitionPreset(originX = 1f, fades = true, coveredPageMovement = true)
        BiliPaiPredictiveBackAnimationStyle.LEFT_TO_RIGHT_FADE ->
            PageTransitionPreset(originX = -1f, fades = true, coveredPageMovement = true)
        BiliPaiPredictiveBackAnimationStyle.ZOOM -> PageTransitionPreset(fades = true, minimumScale = 0.92f)
        else -> null
    }

internal const val PAGE_PRESET_DURATION_MILLIS = 300
internal const val PAGE_PRESET_BACK_COMMIT_MILLIS = 220
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
internal const val FULLSCREEN_VIDEO_SWITCH_DURATION_MILLIS = 280
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
internal const val FULLSCREEN_VIDEO_SWITCH_DURATION_MILLIS = 280
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
internal const val FULLSCREEN_VIDEO_SWITCH_DURATION_MILLIS = 280
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
internal const val FULLSCREEN_VIDEO_SWITCH_DURATION_MILLIS = 280
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
internal const val FULLSCREEN_VIDEO_SWITCH_DURATION_MILLIS = 280
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
internal const val FULLSCREEN_VIDEO_SWITCH_DURATION_MILLIS = 280
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
internal const val FULLSCREEN_VIDEO_SWITCH_DURATION_MILLIS = 280
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

internal val PagePresetMotion = NavMotion(
    programmatic = NavSettleSpec.Tween(PAGE_PRESET_DURATION_MILLIS, AppMotionEasing.Md3Standard),
    commit = NavSettleSpec.Tween(PAGE_PRESET_BACK_COMMIT_MILLIS, AppMotionEasing.Md3Standard, matchReleaseVelocity = true),
    cancel = NavSettleSpec.Spring(stiffness = 1500f),
)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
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
internal val FullscreenVideoSwitchMotion = NavMotion(
    programmatic = NavSettleSpec.Tween(FULLSCREEN_VIDEO_SWITCH_DURATION_MILLIS, AppMotionEasing.Md3Standard),
    commit = NavSettleSpec.Tween(PAGE_PRESET_BACK_COMMIT_MILLIS, AppMotionEasing.Md3Standard, matchReleaseVelocity = true),
    cancel = NavSettleSpec.Spring(stiffness = 1500f),
)

/** 横屏全屏内无卡片形变源地切换视频时，使用柔和的横屏全屏交叉淡入与轻位移过渡，避免硬切。 */
internal fun shouldUseFullscreenVideoSwitchTransition(
    targetKey: com.android.purebilibili.navigation3.BiliPaiNavKey?,
    cardMorphAvailable: Boolean,
): Boolean = !cardMorphAvailable &&
    targetKey is com.android.purebilibili.navigation3.BiliPaiNavKey.VideoDetail &&
    targetKey.fullscreen

internal fun fullscreenVideoSwitchNavTransition(
    reduceMotion: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
): NavTransition = navGraphicsTransition(
    opaqueDepth = 1f,
    motion = FullscreenVideoSwitchMotion,
    scrim = { 0.35f },
) { scope ->
    val depth = scope.relativeDepth
    val width = scope.layoutSize.width.toFloat()
    if (depth <= 0f) {
        val progress = topProgress(depth)
        val remaining = 1f - progress
        alpha = progress
        if (!reduceMotion) {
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
): NavTransition = if (reduceMotion) {
    InstantPageNavTransition
} else {
    navGraphicsTransition(
        opaqueDepth = 1f,
        motion = FullscreenVideoSwitchMotion,
        scrim = { 0.35f },
    ) { scope ->
        val depth = scope.relativeDepth
        val width = scope.layoutSize.width.toFloat()
        if (depth <= 0f) {
            val progress = topProgress(depth)
            val remaining = 1f - progress
            alpha = progress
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
            val scale = 0.965f + 0.035f * progress
            scaleX = scale
            scaleY = scale
            translationX = snapTranslationToPixelEdge(0.06f * remaining * width, scale, width)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        }
    } else {
        val cover = coverProgress(depth)
        alpha = (1f - 0.85f * cover).coerceIn(0f, 1f)
        if (!reduceMotion) {
=======
        } else {
            val cover = coverProgress(depth)
            alpha = (1f - 0.85f * cover).coerceIn(0f, 1f)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        } else {
            val cover = coverProgress(depth)
            alpha = (1f - 0.85f * cover).coerceIn(0f, 1f)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        } else {
            val cover = coverProgress(depth)
            alpha = (1f - 0.85f * cover).coerceIn(0f, 1f)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        } else {
            val cover = coverProgress(depth)
            alpha = (1f - 0.85f * cover).coerceIn(0f, 1f)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        } else {
            val cover = coverProgress(depth)
            alpha = (1f - 0.85f * cover).coerceIn(0f, 1f)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        } else {
            val cover = coverProgress(depth)
            alpha = (1f - 0.85f * cover).coerceIn(0f, 1f)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            val scale = 1f - 0.03f * cover
            scaleX = scale
            scaleY = scale
            translationX = snapTranslationToPixelEdge(-0.04f * cover * width, scale, width)
        }
    }
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
/** 普通页面共用；卡片、设置容器和分栏通过 entry 自身的转场覆盖此策略。 */
internal fun pagePresetNavTransition(style: BiliPaiPredictiveBackAnimationStyle): NavTransition {
    val preset = resolvePageTransitionPreset(style)
    return navGraphicsTransition(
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
/** 仅右侧进场或四角缩放预设使用宿主圆角裁切，纵向/左向/纯淡入避免只裁左侧出现不对称圆角。 */
internal fun pagePresetUsesHostCornerClip(style: BiliPaiPredictiveBackAnimationStyle): Boolean =
    when (style) {
        BiliPaiPredictiveBackAnimationStyle.ZOOM,
        BiliPaiPredictiveBackAnimationStyle.RIGHT_TO_LEFT,
        BiliPaiPredictiveBackAnimationStyle.RIGHT_TO_LEFT_FADE -> true
        else -> false
    }

/** 普通页面共用；卡片、设置容器和分栏通过 entry 自身的转场覆盖此策略。 */
internal fun pagePresetNavTransition(style: BiliPaiPredictiveBackAnimationStyle): NavTransition {
    val preset = resolvePageTransitionPreset(style)
    val base = navGraphicsTransition(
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
        opaqueDepth = 1f,
        motion = PagePresetMotion,
        scrim = { 0f },
    ) { scope ->
        // 仅由导航的有限进度驱动，在图层读取；进入、返回、取消沿同一路径往返。
        val depth = scope.relativeDepth
        val width = scope.layoutSize.width.toFloat()
        val height = scope.layoutSize.height.toFloat()
        if (depth <= 0f) {
            val progress = topProgress(depth)
            val remaining = 1f - progress
            scaleX = preset.minimumScale + (1f - preset.minimumScale) * progress
            scaleY = scaleX
            translationX = snapTranslationToPixelEdge(preset.originX * remaining * width, scaleX, width)
            translationY = snapTranslationToPixelEdge(
                (preset.originY * height + with(scope.density) { preset.offsetDp.dp.toPx() }) * remaining,
                scaleY, height,
            )
            alpha = if (preset.fades) progress else 1f
        } else if (preset.coveredPageMovement) {
            translationX = -preset.originX * coverProgress(depth) * width
        }
    }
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
    return if (pagePresetUsesHostCornerClip(style)) {
        base
    } else {
        object : NavTransition by base {
            override val handlesOwnClipping: Boolean = true
        }
    }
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
}
