package com.android.purebilibili.feature.profile

import com.android.purebilibili.core.util.WindowWidthSizeClass

data class ProfileLayoutTokens(
    val heroHeightFraction: Float = 0.36f,
    val heroMinHeightDp: Int = 336,
    val heroMaxHeightDp: Int = 360,
    val contentSheetTopOverlapDp: Int = 0,
    val contentSheetTopPaddingDp: Int = 8,
    val contentSheetBottomPaddingDp: Int = 24,
    val heroBottomInsetDp: Int = 16,
    val sectionSpacingDp: Int = 20,
    val tabletWallpaperRevealHeightDp: Int = 224
)

data class ProfileCardTokens(
    val widthDp: Int = 148,
    val coverAspectRatio: Float = 3f / 4f,
    val metadataHeightDp: Int = 56,
    val gapDp: Int = 12
)

fun resolveProfileLayoutTokens(): ProfileLayoutTokens = ProfileLayoutTokens()

fun resolveProfileCardTokens(): ProfileCardTokens = ProfileCardTokens()

fun resolveProfileHeroHeightDp(
    screenHeightDp: Int,
    widthSizeClass: WindowWidthSizeClass = WindowWidthSizeClass.Compact
): Float {
    val tokens = resolveProfileLayoutTokens()
    val widthScale = when (widthSizeClass) {
        WindowWidthSizeClass.Expanded,
        WindowWidthSizeClass.Large,
        WindowWidthSizeClass.ExtraLarge,
        WindowWidthSizeClass.Medium -> 0.92f
        WindowWidthSizeClass.Compact -> 1f
    }
    return (screenHeightDp * tokens.heroHeightFraction * widthScale)
        .coerceIn(tokens.heroMinHeightDp.toFloat(), tokens.heroMaxHeightDp.toFloat())
}

fun resolveProfileTopBannerHeightDp(
    widthSizeClass: WindowWidthSizeClass,
    screenHeightDp: Int = referenceProfileScreenHeightDp(widthSizeClass)
): Float {
    return resolveProfileHeroHeightDp(screenHeightDp = screenHeightDp, widthSizeClass = widthSizeClass)
}

fun resolveProfileTabletWallpaperRevealHeightDp(
    useSplitLayout: Boolean,
    hasWallpaper: Boolean,
    tokens: ProfileLayoutTokens = resolveProfileLayoutTokens()
): Int = if (useSplitLayout && hasWallpaper) tokens.tabletWallpaperRevealHeightDp else 0

internal fun referenceProfileScreenHeightDp(widthSizeClass: WindowWidthSizeClass): Int {
    return when (widthSizeClass) {
        WindowWidthSizeClass.Compact -> 800
        WindowWidthSizeClass.Medium -> 900
        WindowWidthSizeClass.Expanded -> 1000
        WindowWidthSizeClass.Large -> 1000
        WindowWidthSizeClass.ExtraLarge -> 1000
    }
}

fun resolveProfileCardCoverHeightDp(cardTokens: ProfileCardTokens = resolveProfileCardTokens()): Float {
    return cardTokens.widthDp / cardTokens.coverAspectRatio
}

fun resolveProfileCardHeightDp(cardTokens: ProfileCardTokens = resolveProfileCardTokens()): Float {
    return resolveProfileCardCoverHeightDp(cardTokens) + cardTokens.metadataHeightDp
}

// Shared geometry repair for both native and liquid-glass profiles, not a material override.
internal const val PROFILE_EXPANDED_AVATAR_SIZE_DP = 96f
internal const val PROFILE_EXPANDED_AVATAR_TOP_DP = 35f
internal const val PROFILE_EXPANDED_NAME_TOP_DP = 147.3f
internal const val PROFILE_EXPANDED_NAME_SCALE = 1.12f

internal fun resolveProfileAvatarSizePx(
    density: Float,
    expandedFraction: Float,
    circularCutoutWidthPx: Float,
): Float {
    val endSizePx = if (circularCutoutWidthPx > 0f) circularCutoutWidthPx * 0.5f else 24f * density
    return endSizePx + (PROFILE_EXPANDED_AVATAR_SIZE_DP * density - endSizePx) *
        expandedFraction.coerceIn(0f, 1f)
}

internal fun resolveProfileIdentityStatsTopPx(
    statusBarTopPx: Float,
    density: Float,
    nameHeightPx: Int,
    uidHeightPx: Int,
): Float = statusBarTopPx + maxOf(
    215f * density,
    PROFILE_EXPANDED_NAME_TOP_DP * density +
        nameHeightPx * PROFILE_EXPANDED_NAME_SCALE + uidHeightPx + 30f * density,
)

internal const val PROFILE_TABLET_DYNAMIC_MAX_WIDTH_DP = 640
internal const val PROFILE_TABLET_DYNAMIC_MEDIA_MAX_WIDTH_DP = 320

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
internal data class ProfileDockClearanceDp(
    val leftDp: Float,
    val rightDp: Float,
)

internal fun resolveProfileDockClearanceDp(
    dockOnLeft: Boolean?,
    dockWidthDp: Float,
    edgePaddingDp: Float,
    safeEdgeDp: Float,
): ProfileDockClearanceDp {
    if (dockOnLeft == null || dockWidthDp <= 0f) {
        return ProfileDockClearanceDp(leftDp = 0f, rightDp = 0f)
    }
    val clearance = (dockWidthDp + edgePaddingDp + 8f + safeEdgeDp).coerceAtLeast(0f)
    return if (dockOnLeft) {
        ProfileDockClearanceDp(leftDp = clearance, rightDp = 0f)
    } else {
        ProfileDockClearanceDp(leftDp = 0f, rightDp = clearance)
    }
}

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
internal fun resolveProfileTabletBannerHeightDp(
    topBarInsetDp: Float,
    revealHeightDp: Int,
): Float {
    if (revealHeightDp <= 0) return 0f
    return topBarInsetDp.coerceAtLeast(0f) + revealHeightDp
}

internal fun resolveProfileTabletBannerParallaxShiftPx(
    scrollOffsetPx: Float,
    bannerHeightPx: Float,
): Float {
    if (bannerHeightPx <= 0f || scrollOffsetPx <= 0f) return 0f
    return -(scrollOffsetPx * 0.35f).coerceAtMost(bannerHeightPx * 0.45f)
}

internal fun resolveProfileTabletScrollOffsetPx(
    railScrollPx: Int,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    feedFirstVisibleItemIndex: Int,
    feedFirstVisibleItemScrollOffset: Int,
    approximateRowHeightPx: Float = 180f,
): Float {
    val feedScrollPx = if (feedFirstVisibleItemIndex > 0) {
        maxOf(
            approximateRowHeightPx * feedFirstVisibleItemIndex + feedFirstVisibleItemScrollOffset,
            PROFILE_PINNED_TOP_CHROME_FADE_RANGE_PX.toFloat() * 3f,
        )
    } else {
        feedFirstVisibleItemScrollOffset.toFloat().coerceAtLeast(0f)
    }
    return maxOf(railScrollPx.toFloat().coerceAtLeast(0f), feedScrollPx)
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
    feedScrollPx: Float,
): Float {
    return maxOf(
        railScrollPx.toFloat().coerceAtLeast(0f),
        feedScrollPx.takeIf { it.isFinite() }?.coerceAtLeast(0f) ?: 0f,
    )
}

internal fun resolveProfileTabletFeedScrollOffsetPx(
    bodyItemOffsetPx: Int?,
    stickyHeaderHeightPx: Int,
): Float {
    if (bodyItemOffsetPx == null || stickyHeaderHeightPx < 0) {
        return 0f
    }
    return (stickyHeaderHeightPx - bodyItemOffsetPx).coerceAtLeast(0).toFloat()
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

internal fun resolveProfileTabletTopChromeProgress(
    scrollOffsetPx: Float,
    fadeRangePx: Float = PROFILE_PINNED_TOP_CHROME_FADE_RANGE_PX.toFloat(),
): Float {
    if (fadeRangePx <= 0f) return 0f
    return (scrollOffsetPx / fadeRangePx).coerceIn(0f, 1f)
}

internal fun resolveProfileFavoriteGridColumns(paneWidthDp: Float): Int {
    return if (paneWidthDp >= 520f) 2 else 1
}

internal fun resolveProfileTabletRailWidthBoundsDp(windowWidthDp: Int): Pair<Int, Int> {
    return when {
        windowWidthDp >= 1000 -> 320 to 380
        windowWidthDp >= 720 -> 300 to 356
        else -> 280 to 332
    }
}
