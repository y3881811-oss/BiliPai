package com.android.purebilibili.feature.dynamic.components

import com.android.purebilibili.core.ui.transition.NavigationReturnLandingStyle
import com.android.purebilibili.core.ui.transition.videoCardSourceAnchor
import com.android.purebilibili.core.ui.AppContentColors

import coil3.network.NetworkHeaders
import coil3.network.httpHeaders

import coil3.request.crossfade

import com.android.purebilibili.core.ui.AppSpacingTokens
import com.android.purebilibili.core.ui.videoCardTitleMaxLines
import com.android.purebilibili.core.ui.videoCardTitleOverflow

import com.android.purebilibili.core.ui.MediaContrastPalette

import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.ContainerLevel
import androidx.compose.ui.res.painterResource
import com.android.purebilibili.R

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import com.android.purebilibili.core.ui.components.appActionClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import com.android.purebilibili.core.ui.components.AppIcon
import androidx.compose.material3.MaterialTheme
import com.android.purebilibili.core.ui.components.AppText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.saveable.rememberSaveable
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.runtime.saveable.rememberSaveable
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.runtime.saveable.rememberSaveable
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.runtime.saveable.rememberSaveable
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.runtime.saveable.rememberSaveable
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.saveable.rememberSaveable
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.components.PageAwareAsyncImage
import coil3.request.ImageRequest
import com.android.purebilibili.core.ui.feedContentTypography
import com.android.purebilibili.core.ui.LocalAnimatedVisibilityScope
import com.android.purebilibili.core.ui.LocalSharedTransitionEnabled
import com.android.purebilibili.core.ui.LocalSharedTransitionScope
import com.android.purebilibili.core.ui.transition.LocalVideoCardSharedElementSourceRoute
import com.android.purebilibili.core.ui.transition.LocalVideoSharedTransitionSpeedSettings
import com.android.purebilibili.core.ui.transition.VideoCardSourceChromeSnapshot
import com.android.purebilibili.core.ui.transition.VideoCardSourceCoverPresentation
import com.android.purebilibili.core.ui.transition.VideoCardSourceLayout
import com.android.purebilibili.core.ui.transition.rememberNativeVideoCardSnapshotController
import com.android.purebilibili.core.ui.transition.resolveVideoCardSharedTransitionMotionSpec
import com.android.purebilibili.core.ui.transition.resolveVideoSharedTransitionPlaybackIntent
import com.android.purebilibili.core.ui.transition.LocalClickToPlayEnabled
import com.android.purebilibili.core.ui.transition.resolveVideoSharedTransitionVisualSpec
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.ui.transition.shouldUseVideoCardShellSharedBounds
import com.android.purebilibili.core.ui.transition.videoCardSourceBoundsInRoot
import com.android.purebilibili.core.ui.transition.withMeasuredCoverDecodeSize
import com.android.purebilibili.core.util.CardPositionManager
import com.android.purebilibili.feature.home.components.cards.resolveVideoCardCoverOverlayTextShadow
import com.android.purebilibili.feature.home.components.cards.videoCardShellReturnChromeAlpha
import com.android.purebilibili.feature.home.components.cards.videoCardShellReturnCoverAlpha
import com.android.purebilibili.feature.home.components.cards.HorizontalVideoStatRow
import com.android.purebilibili.feature.plugin.rememberSponsorFeedBadgeLabel
import com.android.purebilibili.data.model.response.ArchiveMajor
import androidx.compose.ui.res.stringResource

/**
 * 对齐 BiliPai 的动态视频呈现：
 * 1. 手机和平板都保持纵向视频卡
 * 2. 封面使用 16:10 比例
 * 3. 统计信息压到封面渐变层，正文只保留标题信息
 */
@Composable
@OptIn(ExperimentalSharedTransitionApi::class)
fun VideoCardLarge(
    archive: ArchiveMajor,
    onClick: () -> Unit,
    publishTs: Long = 0L,
    isCollection: Boolean = false,
    collectionTitle: String = "",
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    cornerBadgeText: String? = null,
=======
    cornerBadgeText: String? = resolveDynamicArchiveBadgeLabel(archive),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    cornerBadgeText: String? = resolveDynamicArchiveBadgeLabel(archive),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    cornerBadgeText: String? = resolveDynamicArchiveBadgeLabel(archive),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    cornerBadgeText: String? = resolveDynamicArchiveBadgeLabel(archive),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    cornerBadgeText: String? = resolveDynamicArchiveBadgeLabel(archive),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    cornerBadgeText: String? = resolveDynamicArchiveBadgeLabel(archive),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    sharedElementKey: Any? = null,
    sourceIdentity: String = archive.bvid,
) {
    val context = LocalContext.current
    val coverUrl = remember(archive.cover) { normalizeDynamicCoverUrl(archive.cover) }
    val sponsorBadge = rememberSponsorFeedBadgeLabel(archive.bvid)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val resolvedCornerBadgeText = listOfNotNull(cornerBadgeText, sponsorBadge)
=======
    val collectionBadge = if (isCollection) stringResource(R.string.w11_collection) else null
    val resolvedCornerBadgeText = listOfNotNull(cornerBadgeText, collectionBadge, sponsorBadge)
        .distinct()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val collectionBadge = if (isCollection) stringResource(R.string.w11_collection) else null
    val resolvedCornerBadgeText = listOfNotNull(cornerBadgeText, collectionBadge, sponsorBadge)
        .distinct()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val collectionBadge = if (isCollection) stringResource(R.string.w11_collection) else null
    val resolvedCornerBadgeText = listOfNotNull(cornerBadgeText, collectionBadge, sponsorBadge)
        .distinct()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val collectionBadge = if (isCollection) stringResource(R.string.w11_collection) else null
    val resolvedCornerBadgeText = listOfNotNull(cornerBadgeText, collectionBadge, sponsorBadge)
        .distinct()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val collectionBadge = if (isCollection) stringResource(R.string.w11_collection) else null
    val resolvedCornerBadgeText = listOfNotNull(cornerBadgeText, collectionBadge, sponsorBadge)
        .distinct()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val collectionBadge = if (isCollection) stringResource(R.string.w11_collection) else null
    val resolvedCornerBadgeText = listOfNotNull(cornerBadgeText, collectionBadge, sponsorBadge)
        .distinct()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        .joinToString("/")
        .takeIf { it.isNotBlank() }
    val configuration = LocalConfiguration.current
    val density = LocalDensity.current
    val screenWidthPx = remember(configuration.screenWidthDp, density) {
        with(density) { configuration.screenWidthDp.dp.toPx() }
    }
    val screenHeightPx = remember(configuration.screenHeightDp, density) {
        with(density) { configuration.screenHeightDp.dp.toPx() }
    }
    val sourceRoute = LocalVideoCardSharedElementSourceRoute.current
    val cardBoundsRef = remember { object { var value: LayoutCoordinates? = null } }
    val coverBoundsRef = remember { object { var value: LayoutCoordinates? = null } }
    val infoBoundsRef = remember { object { var value: LayoutCoordinates? = null } }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val sharedSourceInstanceId = rememberSaveable(sourceIdentity) {
        CardPositionManager.newVideoCardSourceInstanceId()
    }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val sharedSourceInstanceId = rememberSaveable(sourceIdentity) {
        CardPositionManager.newVideoCardSourceInstanceId()
    }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val sharedSourceInstanceId = rememberSaveable(sourceIdentity) {
        CardPositionManager.newVideoCardSourceInstanceId()
    }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val sharedSourceInstanceId = rememberSaveable(sourceIdentity) {
        CardPositionManager.newVideoCardSourceInstanceId()
    }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val sharedSourceInstanceId = rememberSaveable(sourceIdentity) {
        CardPositionManager.newVideoCardSourceInstanceId()
    }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val sharedSourceInstanceId = rememberSaveable(sourceIdentity) {
        CardPositionManager.newVideoCardSourceInstanceId()
    }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val nativeCardSnapshot = rememberNativeVideoCardSnapshotController(sourceIdentity)
    val stationaryCoverRequest = remember(context, coverUrl) {
        ImageRequest.Builder(context)
            .data(coverUrl)
            .httpHeaders(DYNAMIC_VIDEO_CARD_REFERER_HEADERS)
            .crossfade(false)
            .memoryCacheKey(coverUrl)
            .diskCacheKey(coverUrl)
            .build()
    }
    val triggerClick = dynamicCardClick@{
        if (CardPositionManager.isVideoNavigationDebounceActive()) {
            // 防抖窗口内的点击注定被导航层拒绝；不得覆写在飞转场的全局记录与冻结像素。
            return@dynamicCardClick
        }
        val bounds = cardBoundsRef.value
            ?.takeIf { it.isAttached }
            ?.videoCardSourceBoundsInRoot()
            ?: run {
                onClick()
                return@dynamicCardClick
            }
        val sourceCoverBounds = coverBoundsRef.value
            ?.takeIf { it.isAttached }?.videoCardSourceBoundsInRoot()
        CardPositionManager.recordVideoCardPosition(
            bvid = sourceIdentity,
            sourceRoute = sourceRoute,
            bounds = bounds,
            screenWidth = screenWidthPx,
            screenHeight = screenHeightPx,
            density = density.density,
            sourceCornerDp = 10,
            coverBounds = sourceCoverBounds,
            infoBounds = infoBoundsRef.value
                ?.takeIf { it.isAttached }?.videoCardSourceBoundsInRoot(),
            sourceLayout = VideoCardSourceLayout.STACKED,
            sourceChromeSnapshot = VideoCardSourceChromeSnapshot(
                title = archive.title,
                ownerName = collectionTitle.takeIf { isCollection }.orEmpty(),
                ownerFaceUrl = "",
                viewText = archive.stat.play,
                danmakuText = archive.stat.danmaku,
                durationText = archive.duration_text,
                infoPresentation = com.android.purebilibili.core.ui.transition
                    .resolveVideoCardSourceInfoPresentation(
                        publishTimeText = "",
                        // Dynamic cards paint duration/stats on the cover, not below it.
                        showStatsInInfo = false,
                    ),
                coverPresentation = VideoCardSourceCoverPresentation(
                    showGradientMask = true,
                    showStatsOnCover = true,
                    showSecondaryStatOnCover = true,
                    showDurationOnCover = true,
                ),
                coverUrl = coverUrl,
                coverCacheKey = coverUrl,
            ).withMeasuredCoverDecodeSize(sourceCoverBounds),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            sourceInstanceId = sharedSourceInstanceId,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            sourceInstanceId = sharedSourceInstanceId,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            sourceInstanceId = sharedSourceInstanceId,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            sourceInstanceId = sharedSourceInstanceId,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            sourceInstanceId = sharedSourceInstanceId,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            sourceInstanceId = sharedSourceInstanceId,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
        nativeCardSnapshot.captureThen(onClick)
    }

    var modifier = Modifier
        .fillMaxWidth()
        .appActionClickable(onClick = triggerClick)

    val sharedTransitionScope = LocalSharedTransitionScope.current
    val animatedVisibilityScope = LocalAnimatedVisibilityScope.current
    val sharedTransitionEnabled = LocalSharedTransitionEnabled.current
    val sharedTransitionSpeedSettings = LocalVideoSharedTransitionSpeedSettings.current
    val sharedElementReady = sharedTransitionEnabled &&
        sourceIdentity.isNotBlank() &&
        sourceRoute != null &&
        sharedTransitionScope != null &&
        animatedVisibilityScope != null
    val transitionAdaptiveInfo = com.android.purebilibili.core.ui.transition
        .LocalVideoTransitionAdaptiveInfo.current
    val sharedTransitionMotionSpec = remember(
        sourceRoute,
        sharedTransitionEnabled,
        sharedTransitionSpeedSettings,
        transitionAdaptiveInfo,
    ) {
        resolveVideoCardSharedTransitionMotionSpec(
            sourceRoute = sourceRoute,
            transitionEnabled = sharedTransitionEnabled,
            speedSettings = sharedTransitionSpeedSettings,
            adaptiveInfo = transitionAdaptiveInfo,
        )
    }
    val autoPlayOnOpenEnabled = LocalClickToPlayEnabled.current
    val videoSharedPlaybackIntent = remember(autoPlayOnOpenEnabled) {
        resolveVideoSharedTransitionPlaybackIntent(
            clickToPlayEnabled = autoPlayOnOpenEnabled
        )
    }
    val sharedTransitionVisualSpec = remember(
        sourceRoute,
        videoSharedPlaybackIntent,
        transitionAdaptiveInfo,
    ) {
        resolveVideoSharedTransitionVisualSpec(
            sourceRoute = sourceRoute,
            sourceCornerDp = 10,
            playbackIntent = videoSharedPlaybackIntent,
            adaptiveInfo = transitionAdaptiveInfo,
        )
    }
    val coverShape = RoundedCornerShape(sharedTransitionVisualSpec.sourceCornerDp.dp)
    val useCardShellSharedBounds = shouldUseVideoCardShellSharedBounds(
        sourceRoute = sourceRoute,
        transitionEnabled = sharedElementReady
    )

    Column(
        modifier = modifier
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            .videoCardSourceAnchor(sourceIdentity, coverShape, landingStyle = NavigationReturnLandingStyle.VIDEO_CARD)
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
            .videoCardSourceAnchor(
                bvid = sourceIdentity,
                shape = coverShape,
                landingStyle = NavigationReturnLandingStyle.VIDEO_CARD,
                sourceLayout = VideoCardSourceLayout.STACKED,
                sourceInstanceId = sharedSourceInstanceId,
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
            .then(nativeCardSnapshot.modifier)
            .onGloballyPositioned { coordinates ->
                cardBoundsRef.value = coordinates
            }
    ) {
        VideoCardLargeCover(
            archive = archive,
            coverUrl = coverUrl,
            coverRequest = stationaryCoverRequest,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            isCollection = isCollection,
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
            cornerBadgeText = resolvedCornerBadgeText,
            coverShape = coverShape,
            overlayModifier = nativeCardSnapshot.coverOverlayModifier,
            modifier = Modifier
                .videoCardShellReturnCoverAlpha(
                    enabled = useCardShellSharedBounds,
                    bvid = sourceIdentity,
                    sourceRoute = sourceRoute,
                )
                .onGloballyPositioned { coordinates ->
                    coverBoundsRef.value = coordinates
                },
        )
        Column(
            modifier = Modifier.onGloballyPositioned { infoBoundsRef.value = it }
                .videoCardShellReturnChromeAlpha(
                    enabled = useCardShellSharedBounds,
                    bvid = sourceIdentity,
                    sourceRoute = sourceRoute,
                )
        ) {
            Spacer(modifier = Modifier.height(AppSpacingTokens.ExtraSmall + AppSpacingTokens.Micro))
            VideoCardLargeInfo(
                archive = archive,
                isCollection = isCollection,
                collectionTitle = collectionTitle,
                publishTs = publishTs
            )
        }
    }
}

@Composable
private fun VideoCardLargeCover(
    archive: ArchiveMajor,
    coverUrl: String,
    coverRequest: ImageRequest,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    isCollection: Boolean,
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
    cornerBadgeText: String?,
    coverShape: androidx.compose.ui.graphics.Shape,
    overlayModifier: Modifier = Modifier,
    modifier: Modifier = Modifier
) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16f / 10f)
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
    val coverAspectRatio = com.android.purebilibili.core.ui.videoCardCoverAspectRatio()
=======
    val coverAspectRatio = com.android.purebilibili.core.ui.nonGridVideoCardCoverAspectRatio()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val coverAspectRatio = com.android.purebilibili.core.ui.nonGridVideoCardCoverAspectRatio()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(coverAspectRatio)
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
            .clip(coverShape)
            .background(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        val coverOverlayTextStyle = remember {
            TextStyle(shadow = resolveVideoCardCoverOverlayTextShadow())
        }
        if (coverUrl.isNotEmpty()) {
            PageAwareAsyncImage(
                model = coverRequest,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                contentScale = ContentScale.Crop
=======
                contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(coverAspectRatio)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(coverAspectRatio)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(coverAspectRatio)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(coverAspectRatio)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(coverAspectRatio)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(coverAspectRatio)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            )
        }

        Box(modifier = Modifier.fillMaxSize().then(overlayModifier)) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        val badgeText = cornerBadgeText ?: if (isCollection) stringResource(R.string.w11_collection) else null
        if (!badgeText.isNullOrBlank()) {
=======
        if (!cornerBadgeText.isNullOrBlank()) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        if (!cornerBadgeText.isNullOrBlank()) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        if (!cornerBadgeText.isNullOrBlank()) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        if (!cornerBadgeText.isNullOrBlank()) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        if (!cornerBadgeText.isNullOrBlank()) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (!cornerBadgeText.isNullOrBlank()) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(AppSpacingTokens.Small)
                    .background(AppContentColors.accent(), AppShapes.container(ContainerLevel.Tag))
                    .padding(horizontal = AppSpacingTokens.ExtraSmall + AppSpacingTokens.Micro, vertical = AppSpacingTokens.Micro)
            ) {
                AppText(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    text = badgeText,
=======
                    text = cornerBadgeText,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    text = cornerBadgeText,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    text = cornerBadgeText,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    text = cornerBadgeText,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    text = cornerBadgeText,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    text = cornerBadgeText,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    fontSize = MaterialTheme.typography.labelSmall.fontSize,
                    fontWeight = FontWeight.Bold,
                    color = AppContentColors.onAccent()
                )
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(AppSpacingTokens.TripleExtraLarge + AppSpacingTokens.ExtraLarge)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            MediaContrastPalette.Scrim.copy(alpha = 0.7f)
                        )
                    )
                )
        ) {
            val playIconSize = 50.dp
            Row(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(
                        start = AppSpacingTokens.Small,
                        end = playIconSize + AppSpacingTokens.Small + AppSpacingTokens.ExtraSmall,
                        bottom = AppSpacingTokens.ExtraSmall,
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (archive.duration_text.isNotBlank()) {
                    AppText(
                        text = archive.duration_text,
                        color = MediaContrastPalette.Foreground,
                        style = feedContentTypography().coverBadge
                            .copy(fontWeight = FontWeight.Medium)
                            .merge(coverOverlayTextStyle),
                        maxLines = 1,
                        tapToCopyEnabled = false,
                    )
                    Spacer(modifier = Modifier.size(AppSpacingTokens.ExtraSmall + AppSpacingTokens.Micro))
                }

                HorizontalVideoStatRow(
                    playText = archive.stat.play,
                    danmakuText = archive.stat.danmaku,
                    contentColor = MediaContrastPalette.Foreground,
                    singleLine = true,
                )
            }

            AppIcon(
                painter = painterResource(R.drawable.ic_pili_tv_play),
                contentDescription = stringResource(R.string.w11_play_video),
                tint = AppContentColors.accent(),
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = AppSpacingTokens.Small, bottom = AppSpacingTokens.Small)
                    .size(playIconSize),
            )
        }
        }
    }
}

@Composable
private fun VideoCardLargeInfo(
    archive: ArchiveMajor,
    isCollection: Boolean,
    collectionTitle: String,
    publishTs: Long,
    titleModifier: Modifier = Modifier
) {
    if (isCollection && collectionTitle.isNotBlank()) {
        AppText(
            text = collectionTitle,
            fontSize = MaterialTheme.typography.bodyMedium.fontSize,
            fontWeight = FontWeight.Bold,
            maxLines = videoCardTitleMaxLines(),
            overflow = videoCardTitleOverflow(),
            color = AppContentColors.primaryText()
        )
        Spacer(modifier = Modifier.height(AppSpacingTokens.Micro))
        AppText(
            text = archive.title,
            fontSize = MaterialTheme.typography.labelMedium.fontSize,
            maxLines = videoCardTitleMaxLines(),
            overflow = videoCardTitleOverflow(),
            color = AppContentColors.secondaryText(),
            modifier = titleModifier
        )
    } else {
        AppText(
            text = archive.title,
            fontSize = MaterialTheme.typography.bodyMedium.fontSize,
            fontWeight = FontWeight.Bold,
            maxLines = videoCardTitleMaxLines(),
            overflow = videoCardTitleOverflow(),
            lineHeight = MaterialTheme.typography.bodyLarge.lineHeight,
            color = AppContentColors.primaryText(),
            modifier = titleModifier
        )
    }
}

@Composable
private fun VideoCardLargeMetaText(
    text: String
) {
    AppText(
        text = text,
        fontSize = MaterialTheme.typography.labelSmall.fontSize,
        color = MediaContrastPalette.Foreground,
        maxLines = 1
    )
}

@Composable
fun VideoCardSmall(
    archive: ArchiveMajor,
    publishTs: Long = 0L,
    onClick: () -> Unit
) {
    VideoCardLarge(
        archive = archive,
        onClick = onClick,
        publishTs = publishTs
    )
}

private fun normalizeDynamicCoverUrl(rawCover: String): String {
    val raw = rawCover.trim()
    return when {
        raw.startsWith("https://") -> raw
        raw.startsWith("http://") -> raw.replace("http://", "https://")
        raw.startsWith("//") -> "https:$raw"
        raw.isNotEmpty() -> "https://$raw"
        else -> ""
    }
}

private val DYNAMIC_VIDEO_CARD_REFERER_HEADERS: NetworkHeaders =
    NetworkHeaders.Builder().set("Referer", "https://www.bilibili.com/").build()
