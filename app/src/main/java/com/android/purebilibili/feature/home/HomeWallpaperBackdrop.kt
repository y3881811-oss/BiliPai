package com.android.purebilibili.feature.home

import com.android.purebilibili.core.ui.LocalGlobalWallpaperBackdropVisible
import com.android.purebilibili.core.ui.wallpaper.LocalGlobalWallpaperUri
import com.android.purebilibili.core.ui.wallpaper.LocalGlobalWallpaperBackdropSource
import com.android.purebilibili.core.ui.wallpaper.sharedGlobalWallpaperBackground
import com.android.purebilibili.core.ui.wallpaper.LocalHomeWallpaperSelection
import com.android.purebilibili.core.ui.wallpaper.WallpaperTransform
import com.android.purebilibili.core.ui.wallpaper.WallpaperMediaLoadState
import com.android.purebilibili.core.util.LocalWindowSizeClass
import androidx.compose.ui.unit.IntSize
import coil3.request.crossfade

import com.android.purebilibili.core.ui.MediaContrastPalette
import com.android.purebilibili.core.ui.rememberDecorativeAnimationGate

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.ui.Alignment
import androidx.compose.material3.MaterialTheme
import com.android.purebilibili.core.ui.wallpaper.WallpaperReadabilityProfile
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.ui.wallpaper.resolveWallpaperBodyTintAlpha
import com.android.purebilibili.core.ui.wallpaper.resolveWallpaperProtectionAlpha
=======
import com.android.purebilibili.core.ui.wallpaper.resolveWallpaperBackdropOverlaySpec
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.ui.wallpaper.resolveWallpaperBackdropOverlaySpec
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.ui.wallpaper.resolveWallpaperBackdropOverlaySpec
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.wallpaper.resolveWallpaperBackdropOverlaySpec
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.wallpaper.resolveWallpaperBackdropOverlaySpec
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.wallpaper.resolveWallpaperBackdropOverlaySpec
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.feature.home.components.cards.LocalWallpaperPalette
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.ui.graphics.luminance
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.ui.graphics.luminance
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.ui.graphics.luminance
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.ui.graphics.luminance
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.ui.graphics.luminance
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.graphics.luminance
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.size.Scale
import com.android.purebilibili.core.ui.adaptive.MotionTier
import com.android.purebilibili.core.ui.motion.rememberSystemReduceMotion
import com.android.purebilibili.core.ui.transition.VideoCardTransitionBackgroundPhase
import com.android.purebilibili.core.ui.transition.resolveVideoCardTransitionExposure
import com.android.purebilibili.core.ui.transition.videoCardTransitionBackgroundEffect
import com.android.purebilibili.core.ui.wallpaper.isVideoWallpaper

/** 开启全局动态壁纸时，首页和聊天共用导航根层的播放实例。 */
internal val LocalRootOwnsMovingWallpaper = compositionLocalOf { false }

/**
 * App 根层全局壁纸。
 * 景深值直接延迟读取根层单时钟，不再经每帧 Snapshot 状态桥接。
 */
@Composable
internal fun DepthSyncedGlobalHomeWallpaperBackdrop(
    wallpaperUri: String,
    appearance: HomeWallpaperBackdropAppearance,
    baseColor: Color,
    depthProgressProvider: () -> Float,
    depthPhaseProvider: () -> VideoCardTransitionBackgroundPhase,
    depthGestureRestoreProvider: () -> Boolean,
    sourceBoundsProvider: () -> Rect? = { null },
    isDataSaverActive: Boolean = false,
    isLightBackground: Boolean = false,
    realtimeBlurEnabled: Boolean = true,
    playbackEnabled: Boolean = true,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    isStaticWallpaper: Boolean? = null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    isStaticWallpaper: Boolean? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    isStaticWallpaper: Boolean? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    isStaticWallpaper: Boolean? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    isStaticWallpaper: Boolean? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    isStaticWallpaper: Boolean? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    modifier: Modifier = Modifier,
) {
    val phase = depthPhaseProvider()
    val applyDepth = shouldApplyVideoCardDepthToGlobalHomeWallpaper(
        wallpaperVisible = appearance.visible,
        phase = phase,
    )
    val motionTier =
        if (rememberSystemReduceMotion()) MotionTier.Reduced else MotionTier.Normal
    val playbackGate = if (playbackEnabled && appearance.visible) {
        rememberDecorativeAnimationGate(respectComponentMotion = false)
    } else null
    Box(
        modifier = modifier
            .fillMaxSize()
            .then(playbackGate?.modifier ?: Modifier)
            .then(
                if (applyDepth) {
                    Modifier.videoCardTransitionBackgroundEffect(
                        progressProvider = depthProgressProvider,
                        phaseProvider = depthPhaseProvider,
                        exposureProvider = {
                            resolveVideoCardTransitionExposure(
                                phase = depthPhaseProvider(),
                                predictiveBackInProgress = false,
                                gestureRestoreInProgress = depthGestureRestoreProvider(),
                            )
                        },
                        isGestureRestoreInProgressProvider = depthGestureRestoreProvider,
                        motionTierProvider = { motionTier },
                        isLightBackgroundProvider = { isLightBackground },
                        realtimeBlurEnabledProvider = { realtimeBlurEnabled },
                        sourceBoundsProvider = sourceBoundsProvider,
                    )
                } else {
                    Modifier
                }
            )
    ) {
        HomeWallpaperBackdrop(
            wallpaperUri = wallpaperUri,
            appearance = appearance,
            baseColor = baseColor,
            isDataSaverActive = isDataSaverActive,
            playbackEnabled = playbackGate?.active == true,
            reuseGlobalSource = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            isStaticWallpaper = isStaticWallpaper,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            isStaticWallpaper = isStaticWallpaper,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            isStaticWallpaper = isStaticWallpaper,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            isStaticWallpaper = isStaticWallpaper,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            isStaticWallpaper = isStaticWallpaper,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            isStaticWallpaper = isStaticWallpaper,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            playbackPriority = -10,
        )
    }
}

@Composable
internal fun HomeWallpaperBackdrop(
    wallpaperUri: String,
    appearance: HomeWallpaperBackdropAppearance,
    baseColor: Color,
    isDataSaverActive: Boolean = false,
    playbackEnabled: Boolean = true,
    modifier: Modifier = Modifier,
    reuseGlobalSource: Boolean = true,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    isStaticWallpaper: Boolean? = null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    isStaticWallpaper: Boolean? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    isStaticWallpaper: Boolean? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    isStaticWallpaper: Boolean? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    isStaticWallpaper: Boolean? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    isStaticWallpaper: Boolean? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    transformProvider: (() -> WallpaperTransform)? = null,
    playbackPriority: Int = 0,
    onMediaLoadState: (WallpaperMediaLoadState) -> Unit = {},
    onMediaSourceSize: (IntSize) -> Unit = {},
    readabilityOverride: WallpaperReadabilityProfile? = null,
    localProtectionScale: Float = 1f,
) {
    // Static GLOBAL wallpapers are decoded and treated once by the app root. Replaying the
    // same recording also aligns home/card sources with every other destination.
    if (reuseGlobalSource && appearance.visible &&
        LocalGlobalWallpaperBackdropVisible.current &&
        LocalGlobalWallpaperBackdropSource.current != null &&
        wallpaperUri == LocalGlobalWallpaperUri.current
    ) {
        Box(modifier.fillMaxSize().sharedGlobalWallpaperBackground(baseColor))
        return
    }
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(baseColor)
    ) {
        if (!appearance.visible) return@Box

        val selection = LocalHomeWallpaperSelection.current
        val isTablet = LocalWindowSizeClass.current.isTablet
        val usesHomeSelection = selection.uri == wallpaperUri ||
            (selection.uri.isBlank() && wallpaperUri == LocalGlobalWallpaperUri.current)
        val savedTransform = if (usesHomeSelection) {
            if (isTablet) selection.tabletTransform else selection.mobileTransform
        } else WallpaperTransform()
        val mediaTransform = transformProvider ?: { savedTransform }
        val readability = readabilityOverride ?: LocalWallpaperPalette.current?.readability
            ?.takeIf { usesHomeSelection && transformProvider == null }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val bodyAlpha = if (readability != null) resolveWallpaperBodyTintAlpha(appearance.baseBackgroundAlpha)
            else appearance.baseBackgroundAlpha
        val scrimAlpha = if (readability != null) appearance.scrimAlpha * 0.35f else appearance.scrimAlpha
        val bottomAlpha = readability?.bottom?.let {
            resolveWallpaperProtectionAlpha(it, baseColor, MaterialTheme.colorScheme.onSurface, appearance.blurRadiusDp > 0f)
        } ?: appearance.bottomScrimAlpha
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
        val isDarkTheme = baseColor.luminance() < 0.5f
        val overlaySpec = resolveWallpaperBackdropOverlaySpec(
            readability = readability,
            isDarkTheme = isDarkTheme,
            baseBackgroundAlpha = appearance.baseBackgroundAlpha,
            scrimAlpha = appearance.scrimAlpha,
            bottomScrimAlpha = appearance.bottomScrimAlpha,
            baseColor = baseColor,
            foregroundColor = MaterialTheme.colorScheme.onSurface,
            blurred = appearance.blurRadiusDp > 0f,
        )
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
        val context = LocalContext.current
        val configuration = LocalConfiguration.current
        val density = LocalDensity.current
        val decodeSize = remember(
            configuration.screenWidthDp,
            configuration.screenHeightDp,
            density.density,
            isDataSaverActive,
            appearance.blurRadiusDp
        ) {
            resolveHomeWallpaperDecodeSizePx(
                screenWidthDp = configuration.screenWidthDp,
                screenHeightDp = configuration.screenHeightDp,
                density = density.density,
                isDataSaverActive = isDataSaverActive,
                blurRadiusDp = appearance.blurRadiusDp
            )
        }
        val imageRequest = remember(context, wallpaperUri, decodeSize) {
            val cacheKey = "home_wallpaper_${wallpaperUri.hashCode()}_${decodeSize.first}x${decodeSize.second}"
            ImageRequest.Builder(context)
                .data(wallpaperUri)
                .size(decodeSize.first, decodeSize.second)
                .scale(Scale.FILL)
                .memoryCacheKey(cacheKey)
                .diskCacheKey(cacheKey)
                .crossfade(180)
                .build()
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val imageModifier = Modifier
            .fillMaxSize()
            .then(
                if (appearance.blurRadiusDp > 0f) {
=======
        val lowBlurBudgetForced = com.android.purebilibili.core.ui.performance.isLowBlurBudgetForced()
        val imageModifier = Modifier
            .fillMaxSize()
            .then(
                if (appearance.blurRadiusDp > 0f && !lowBlurBudgetForced) {
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
                    Modifier.blur(appearance.blurRadiusDp.dp)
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
        val resolvedStaticWallpaper = isStaticWallpaper
            ?: com.android.purebilibili.core.ui.wallpaper.rememberIsStaticWallpaper(wallpaperUri)
        // 静态壁纸在列表滚动时不会逐帧变更，不应订阅运行时模糊降级或退化为原图。
        val lowBlurBudgetForced = if (appearance.blurRadiusDp > 0f && !resolvedStaticWallpaper) {
            com.android.purebilibili.core.ui.performance.isLowBlurBudgetForced()
        } else {
            false
        }
        val effectiveBlurRadiusDp = resolveEffectiveHomeWallpaperBlurRadiusDp(
            requestedBlurRadiusDp = appearance.blurRadiusDp,
            isStaticWallpaper = resolvedStaticWallpaper,
            lowBlurBudgetForced = lowBlurBudgetForced,
        )
        val imageModifier = Modifier
            .fillMaxSize()
            .then(
                if (effectiveBlurRadiusDp > 0f) {
                    Modifier.blur(effectiveBlurRadiusDp.dp)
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
                } else {
                    Modifier
                }
            )

        com.android.purebilibili.core.ui.wallpaper.WallpaperMedia(
            uri = wallpaperUri,
            imageModel = imageRequest,
            playbackEnabled = playbackEnabled && !isDataSaverActive,
            transformProvider = mediaTransform,
            playbackPriority = playbackPriority,
            onLoadState = onMediaLoadState,
            onSourceSize = onMediaSourceSize,
            modifier = imageModifier
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                .background(baseColor.copy(alpha = bodyAlpha))
=======
                .background(baseColor.copy(alpha = overlaySpec.bodyAlpha))
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                .background(baseColor.copy(alpha = overlaySpec.bodyAlpha))
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                .background(baseColor.copy(alpha = overlaySpec.bodyAlpha))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                .background(baseColor.copy(alpha = overlaySpec.bodyAlpha))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                .background(baseColor.copy(alpha = overlaySpec.bodyAlpha))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                .background(baseColor.copy(alpha = overlaySpec.bodyAlpha))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                .background(MediaContrastPalette.Scrim.copy(alpha = scrimAlpha))
        )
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
                .background(MediaContrastPalette.Scrim.copy(alpha = overlaySpec.scrimAlpha))
        )
        if (overlaySpec.topScrimAlpha > 0.001f) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .height((140f * localProtectionScale.coerceIn(0.05f, 1f)).dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                baseColor.copy(alpha = overlaySpec.topScrimAlpha),
                                Color.Transparent,
                            )
                        )
                    )
            )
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
        Box(
            modifier = Modifier
                .then(
                    if (readability != null) Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .height((160f * localProtectionScale.coerceIn(0.05f, 1f)).dp)
                    else Modifier.fillMaxSize()
                )
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            baseColor.copy(alpha = bottomAlpha)
=======
                            baseColor.copy(alpha = overlaySpec.bottomScrimAlpha)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            baseColor.copy(alpha = overlaySpec.bottomScrimAlpha)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            baseColor.copy(alpha = overlaySpec.bottomScrimAlpha)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            baseColor.copy(alpha = overlaySpec.bottomScrimAlpha)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            baseColor.copy(alpha = overlaySpec.bottomScrimAlpha)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            baseColor.copy(alpha = overlaySpec.bottomScrimAlpha)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        )
                    )
                )
        )
    }
}

/**
 * The first wallpaper glass path only samples stable image content. Animated media keeps the
 * existing lightweight tint until a frame-aware source is available.
 */
internal fun isStaticHomeWallpaperUri(uri: String): Boolean {
    val extension = uri
        .substringBefore('?')
        .substringBefore('#')
        .substringAfterLast('.', missingDelimiterValue = "")
        .lowercase()
    return !isVideoWallpaper(uri) && extension !in setOf("gif", "webp")
}
