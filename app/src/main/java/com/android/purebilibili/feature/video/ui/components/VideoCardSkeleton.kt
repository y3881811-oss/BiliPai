package com.android.purebilibili.feature.video.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.android.purebilibili.core.store.HomeWallpaperEffectMode
import com.android.purebilibili.feature.home.HomeFeedSkeletonCard

/** BGM recommendations use ElegantVideoCard, so reuse its home-feed loading silhouette. */
@Composable
fun VideoCardSkeleton(
    modifier: Modifier = Modifier,
    @Suppress("UNUSED_PARAMETER") index: Int = 0,
<<<<<<< HEAD
<<<<<<< HEAD
    coverAspectRatio: Float = com.android.purebilibili.core.ui.videoCardCoverAspectRatio(),
=======
    coverAspectRatio: Float = com.android.purebilibili.core.ui.nonGridVideoCardCoverAspectRatio(),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    coverAspectRatio: Float = com.android.purebilibili.core.ui.nonGridVideoCardCoverAspectRatio(),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    compactMetadata: Boolean = false,
) {
    val animationGate = com.android.purebilibili.core.ui.rememberDecorativeAnimationGate(
        respectComponentMotion = false,
    )
    val pulse = com.android.purebilibili.core.ui.skeleton.rememberSkeletonSweepState(
        animated = animationGate.active,
    )
    HomeFeedSkeletonCard(
        pulse = { pulse.value },
        wallpaperTintEnabled = false,
        wallpaperEffectMode = HomeWallpaperEffectMode.OFF,
        isDataSaverActive = true,
        coverAspectRatio = coverAspectRatio,
        modifier = modifier.then(animationGate.modifier),
        compactMetadata = compactMetadata,
    )
}
