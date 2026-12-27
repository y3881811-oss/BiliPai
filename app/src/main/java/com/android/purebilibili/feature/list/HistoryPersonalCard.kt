package com.android.purebilibili.feature.list

import com.android.purebilibili.core.ui.components.VideoStatusBadges
import com.android.purebilibili.core.ui.components.wallpaperAwareMediaCardBackground
import com.android.purebilibili.core.ui.AppContentColors

import com.android.purebilibili.feature.personal.PersonalMediaCardFrame
import com.android.purebilibili.feature.personal.rememberPersonalCardVideoTransition
import coil3.request.crossfade

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import com.android.purebilibili.core.ui.components.appCombinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.WatchLater
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.ui.transition.videoCardSourceBoundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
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
import androidx.compose.ui.platform.LocalConfiguration
import androidx.annotation.StringRes
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import com.android.purebilibili.R
import androidx.compose.ui.unit.dp
import com.android.purebilibili.core.ui.components.PageAwareAsyncImage
import coil3.request.ImageRequest
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.AppSpacingTokens
import com.android.purebilibili.core.ui.AppSurfaceTokens
import com.android.purebilibili.core.ui.ContainerLevel
import com.android.purebilibili.core.ui.FeedTitleHierarchy
import com.android.purebilibili.core.ui.LocalAnimatedVisibilityScope
import com.android.purebilibili.core.ui.LocalSharedTransitionScope
import com.android.purebilibili.core.ui.MediaContrastPalette
import com.android.purebilibili.core.ui.components.AppWindowAction
import com.android.purebilibili.core.ui.components.AppWindowActionMenu
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppIconButton
import com.android.purebilibili.core.ui.components.AppLinearProgressIndicator
import com.android.purebilibili.core.ui.LocalUpBadgeVisibility
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.UpBadgeName
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.feature.home.components.cards.HorizontalVideoStatRow
import com.android.purebilibili.feature.home.components.cards.PersonalVideoCardCoverMetadata
import com.android.purebilibili.feature.home.components.cards.rememberVideoCardVisibility
import com.android.purebilibili.core.ui.LocalAppThemeConfig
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
import com.android.purebilibili.core.util.LocalizedFormatUtils
import com.android.purebilibili.core.ui.feedContentTypography
import com.android.purebilibili.core.ui.skeleton.ContentSkeletonBlock
import com.android.purebilibili.core.ui.skeleton.rememberContentSkeletonBlockColor
import com.android.purebilibili.core.ui.skeleton.rememberContentSkeletonPulseState
import com.android.purebilibili.core.ui.transition.LocalVideoCardSharedElementSourceRoute
import com.android.purebilibili.core.ui.transition.LocalVideoSharedTransitionSpeedSettings
import com.android.purebilibili.core.ui.transition.VideoCardSourceChromeSnapshot
import com.android.purebilibili.core.ui.transition.VideoCardSourceCoverPresentation
import com.android.purebilibili.core.ui.transition.VideoCardSourceLayout
import com.android.purebilibili.core.ui.transition.rememberNativeVideoCardSnapshotController
import com.android.purebilibili.core.ui.transition.resolveVideoCardSharedTransitionMotionSpec
import com.android.purebilibili.core.ui.transition.shouldUseVideoCardShellSharedBounds
import com.android.purebilibili.core.ui.transition.withMeasuredCoverDecodeSize
import com.android.purebilibili.core.util.CardPositionManager
import com.android.purebilibili.core.util.FormatUtils
import com.android.purebilibili.data.model.response.HistoryBusiness
import com.android.purebilibili.data.model.response.HistoryItem
import com.android.purebilibili.feature.home.components.cards.resolveVideoCardCoverOverlayTextShadow
import com.android.purebilibili.feature.home.components.cards.HorizontalVideoCardFrame
import com.android.purebilibili.feature.plugin.rememberSponsorFeedBadgeLabel
import com.android.purebilibili.feature.personal.PersonalCardSelectMask
import com.android.purebilibili.core.util.localizedString

internal fun resolveHistoryKindLabel(business: HistoryBusiness): String = when (business) {
    HistoryBusiness.ARCHIVE -> localizedString(R.string.w13_video, "视频")
    HistoryBusiness.PGC -> localizedString(R.string.w13_bangumi, "番剧")
    HistoryBusiness.CHEESE -> localizedString(R.string.w13_classroom, "课堂")
    HistoryBusiness.LIVE -> localizedString(R.string.w13_live, "直播")
    HistoryBusiness.ARTICLE -> localizedString(R.string.w13_article, "专栏")
    HistoryBusiness.UNKNOWN -> localizedString(R.string.w13_unknown, "未知")
}

internal fun resolveHistoryProgressLabel(progress: Int, duration: Int): String =
    com.android.purebilibili.data.model.resolveHistoryProgressLabel(progress, duration)

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/** 历史列表在打开统计后才显示播放和弹幕；位置跟首页封面统计开关。 */
=======
/** 收藏和稍后再看的统计位置跟随首页封面统计设置。 */
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
/** 收藏和稍后再看的统计位置跟随首页封面统计设置。 */
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
/** 收藏和稍后再看的统计位置跟随首页封面统计设置。 */
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
/** 收藏和稍后再看的统计位置跟随首页封面统计设置。 */
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
/** 收藏和稍后再看的统计位置跟随首页封面统计设置。 */
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
/** 收藏和稍后再看的统计位置跟随首页封面统计设置。 */
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
internal enum class PersonalCardPlaybackStatPlacement { HIDDEN, INFO, COVER }

internal fun resolvePersonalCardPlaybackStatPlacement(
    enabled: Boolean,
    compactOnCover: Boolean,
): PersonalCardPlaybackStatPlacement = when {
    !enabled -> PersonalCardPlaybackStatPlacement.HIDDEN
    compactOnCover -> PersonalCardPlaybackStatPlacement.COVER
    else -> PersonalCardPlaybackStatPlacement.INFO
}

internal fun canAddHistoryToWatchLater(item: HistoryItem): Boolean =
    item.business == HistoryBusiness.ARCHIVE && item.videoItem.id > 0L

@Composable
internal fun HistoryPersonalCardSkeleton(
    modifier: Modifier = Modifier,
    blockColor: (() -> Color)? = null,
    stacked: Boolean = false,
) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val animationGate = com.android.purebilibili.core.ui.rememberDecorativeAnimationGate(
        respectComponentMotion = false,
    )
    val color = blockColor ?: rememberContentSkeletonBlockColor(rememberContentSkeletonPulseState(animated = animationGate.active))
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
    val gateModifier: Modifier
    val color: () -> Color
    if (blockColor != null) {
        gateModifier = Modifier
        color = blockColor
    } else {
        val animationGate = com.android.purebilibili.core.ui.rememberDecorativeAnimationGate(
            respectComponentMotion = false,
        )
        gateModifier = animationGate.modifier
        color = rememberContentSkeletonBlockColor(rememberContentSkeletonPulseState(animated = animationGate.active))
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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
    val blockShape = AppShapes.container(ContainerLevel.Card)

    HorizontalVideoCardFrame(
        stacked = stacked,
        fillInfoHeight = !stacked,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        modifier = modifier.then(animationGate.modifier)
=======
        modifier = modifier.then(gateModifier)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        modifier = modifier.then(gateModifier)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        modifier = modifier.then(gateModifier)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        modifier = modifier.then(gateModifier)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        modifier = modifier.then(gateModifier)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        modifier = modifier.then(gateModifier)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        modifier = modifier.then(gateModifier)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            .fillMaxWidth(),
        coverContent = {
            ContentSkeletonBlock(
                color = color,
                shape = blockShape,
                modifier = Modifier.fillMaxSize(),
            )
        },
        infoContent = {
            ContentSkeletonBlock(
                color = color,
                modifier = Modifier
                    .fillMaxWidth(0.92f)
                    .height(16.dp),
            )
            Spacer(modifier = Modifier.height(6.dp))
            ContentSkeletonBlock(
                color = color,
                modifier = Modifier
                    .fillMaxWidth(0.68f)
                    .height(16.dp),
            )
        },
        supportingContent = {
            ContentSkeletonBlock(
                color = color,
                modifier = Modifier.fillMaxWidth(0.68f).height(12.dp),
            )
            ContentSkeletonBlock(
                color = color,
                modifier = Modifier.fillMaxWidth(0.48f).height(12.dp),
            )
        },
        trailingContent = {
            ContentSkeletonBlock(
                color = color,
                modifier = Modifier.align(Alignment.BottomEnd).padding(end = 2.dp, bottom = 2.dp).size(17.dp),
            )
        },
    )
}

@OptIn(ExperimentalSharedTransitionApi::class, ExperimentalFoundationApi::class)
@Composable
internal fun HistoryPersonalCard(
    item: HistoryItem,
    selected: Boolean,
    batchMode: Boolean,
    transitionEnabled: Boolean,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
    onUpClick: (() -> Unit)?,
    onAddToWatchLater: (() -> Unit)?,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    showPlaybackStats: Boolean = false,
    compactStatsOnCover: Boolean = false,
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
    stacked: Boolean = false,
    matchRowHeight: Boolean = false,
    deleteActionLabel: String = "删除记录",
    @StringRes deleteActionLabelRes: Int? = null,
) {
    val lfmtContext = androidx.compose.ui.platform.LocalContext.current
    val video = item.videoItem
    val context = LocalContext.current
    val sponsorStatusLabel = rememberSponsorFeedBadgeLabel(video.bvid)
    val coverShape = AppShapes.mediaCover()
    val containerTarget = if (batchMode) null else resolveHistoryCardContainerTarget(item)
    val usesVideoTransition = !batchMode && containerTarget == null && item.business != HistoryBusiness.ARTICLE
    val transition = rememberPersonalCardVideoTransition(
        bvid = video.bvid,
        transitionEnabled = transitionEnabled && usesVideoTransition,
        clipShape = coverShape,
        stacked = stacked,
    )
    val progressState = remember(item.progress, video.duration, video.view_at) {
        resolveVideoDisplayProgressState(
            serverProgressSec = item.progress,
            durationSec = video.duration,
            viewAt = video.view_at,
        )
    }
<<<<<<< HEAD
<<<<<<< HEAD
    val stationaryCoverUrl = remember(video.pic) { FormatUtils.fixImageUrl(video.pic) }
=======
    val stationaryCoverUrl = com.android.purebilibili.feature.home.rememberPersonalCardCoverUrl(video)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val stationaryCoverUrl = com.android.purebilibili.feature.home.rememberPersonalCardCoverUrl(video)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val stationaryCoverRequest = remember(stationaryCoverUrl) {
        ImageRequest.Builder(context)
            .data(stationaryCoverUrl)
            .crossfade(false)
            .memoryCacheKey(stationaryCoverUrl)
            .diskCacheKey(stationaryCoverUrl)
            .build()
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val statsEnabled = showPlaybackStats && !LocalAppThemeConfig.current.focusViewingHideStatsEnabled
    val needsStatsLookup = statsEnabled && item.playbackStats == null &&
        item.business == HistoryBusiness.ARCHIVE
    val visibility = if (needsStatsLookup) rememberVideoCardVisibility(video.bvid, video.cid) else null
    val stats = if (statsEnabled) rememberHistoryPlaybackStats(item, visibility?.visible == true) else null
    val playText = stats?.let { LocalizedFormatUtils.formatStat(lfmtContext, it.view) }.orEmpty()
    val danmakuText = stats?.let { LocalizedFormatUtils.formatStat(lfmtContext, it.danmaku) }.orEmpty()
    val statPlacement = resolvePersonalCardPlaybackStatPlacement(stats != null, compactStatsOnCover)
    val cardModifier = modifier.then(visibility?.observerModifier ?: Modifier)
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
    val legacyTriggerClick = {
        if (transitionEnabled && usesVideoTransition) {
            transition.recordPosition(
                bvid = video.bvid,
                stacked = stacked,
                sourceCornerDp = 12,
                chrome = VideoCardSourceChromeSnapshot(
                    title = video.title,
                    ownerName = video.owner.name.takeIf { it.isNotBlank() }
                        ?: context.getString(if (item.business == HistoryBusiness.PGC) R.string.w9u_history_kind_pgc else R.string.w9u_unknown_author),
                    ownerFaceUrl = video.owner.face,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    viewText = playText,
                    danmakuText = danmakuText,
                    durationText = FormatUtils.formatDuration(video.duration),
                    infoPresentation = com.android.purebilibili.core.ui.transition
                        .resolveVideoCardSourceInfoPresentation(
                            publishTimeText = com.android.purebilibili.core.util.LocalizedFormatUtils.formatHistoryViewTime(lfmtContext, video.view_at),
                            showStatsInInfo = statPlacement == PersonalCardPlaybackStatPlacement.INFO,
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
                    durationText = resolveHistoryProgressLabel(progressState.progressSec, video.duration),
                    infoPresentation = com.android.purebilibili.core.ui.transition
                        .resolveVideoCardSourceInfoPresentation(
                            publishTimeText = LocalizedFormatUtils.formatHistoryViewTime(lfmtContext, video.view_at),
                            showStatsInInfo = false,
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
                            ownerBeforePublish = true,
                            showOverflowMenu = !batchMode,
                        ),
                    coverPresentation = VideoCardSourceCoverPresentation(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                        usePersonalCoverMetadata = true,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        usePersonalCoverMetadata = true,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        usePersonalCoverMetadata = true,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        usePersonalCoverMetadata = true,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        usePersonalCoverMetadata = true,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        usePersonalCoverMetadata = true,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        showDurationOnCover = true,
                        showHistoryProgressBar = progressState.showProgressBar,
                        historyProgressFraction = progressState.progressFraction,
                    ),
                    coverUrl = stationaryCoverUrl,
                    coverCacheKey = stationaryCoverUrl,
                ),
                onClick = onClick,
            )
        } else {
            onClick()
        }
    }

    val contentContainer = containerTarget?.let {
        com.android.purebilibili.core.ui.rememberNativeCardContainerTransition(
            target = it,
            onClick = legacyTriggerClick,
            enabled = transitionEnabled,
        )
    }
    val triggerClick = contentContainer?.onClick ?: legacyTriggerClick

    val coverOverlayTextStyle = remember {
        TextStyle(shadow = resolveVideoCardCoverOverlayTextShadow())
    }
    val contentTypography = com.android.purebilibili.feature.home.components.cards.horizontalVideoCardTypography()
    val owner = video.owner.name.takeIf { it.isNotBlank() }
        ?: stringResource(if (item.business == HistoryBusiness.PGC) R.string.w9u_history_kind_pgc else R.string.w9u_unknown_author)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val viewedAt = com.android.purebilibili.core.util.LocalizedFormatUtils.formatHistoryViewTime(lfmtContext, video.view_at)
    val titleMaxLines = com.android.purebilibili.core.ui.videoCardTitleMaxLines()
    // 观看时间始终保留。播放和弹幕只在历史列表打开后，按首页封面统计开关换位置。
=======
    val viewedAt = LocalizedFormatUtils.formatHistoryViewTime(lfmtContext, video.view_at)
    val titleMaxLines = com.android.purebilibili.core.ui.videoCardTitleMaxLines()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val viewedAt = LocalizedFormatUtils.formatHistoryViewTime(lfmtContext, video.view_at)
    val titleMaxLines = com.android.purebilibili.core.ui.videoCardTitleMaxLines()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val viewedAt = LocalizedFormatUtils.formatHistoryViewTime(lfmtContext, video.view_at)
    val titleMaxLines = com.android.purebilibili.core.ui.videoCardTitleMaxLines()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val viewedAt = LocalizedFormatUtils.formatHistoryViewTime(lfmtContext, video.view_at)
    val titleMaxLines = com.android.purebilibili.core.ui.videoCardTitleMaxLines()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val viewedAt = LocalizedFormatUtils.formatHistoryViewTime(lfmtContext, video.view_at)
    val titleMaxLines = com.android.purebilibili.core.ui.videoCardTitleMaxLines()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val viewedAt = LocalizedFormatUtils.formatHistoryViewTime(lfmtContext, video.view_at)
    val titleMaxLines = com.android.purebilibili.core.ui.videoCardTitleMaxLines()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val actionContent: (@Composable () -> Unit)? = if (batchMode) null else {
        {
            val visitUpLabel = stringResource(R.string.w9u_visit_up)
            val addWatchLaterLabel = stringResource(R.string.w9u_add_watch_later)
            val resolvedDeleteLabel = deleteActionLabelRes?.let { stringResource(it) }
                ?: if (deleteActionLabel == "删除记录") stringResource(R.string.w9u_delete_record) else deleteActionLabel
            Box(
                contentAlignment = Alignment.BottomCenter,
            ) {
                AppWindowActionMenu(
                    groups = listOf(
                        buildList {
                            if (onUpClick != null) {
                                add(AppWindowAction(
                                    label = visitUpLabel,
                                    icon = Icons.Outlined.PersonOutline,
                                    onClick = onUpClick,
                                ))
                            }
                            if (onAddToWatchLater != null) {
                                add(AppWindowAction(
                                    label = addWatchLaterLabel,
                                    icon = Icons.Outlined.WatchLater,
                                    onClick = onAddToWatchLater,
                                ))
                            }
                        },
                        listOf(
                            AppWindowAction(
                                label = resolvedDeleteLabel,
                                icon = Icons.Outlined.DeleteOutline,
                                iconTint = AppContentColors.error(),
                                onClick = onDelete,
                            ),
                        ),
                    ),
                    modifier = Modifier.size(29.dp),
                    // 菜单源使用紧凑锚点；可见字形由外层
                    // 严格叠放在锚点右下角，绕开 IconButton 内容居中/裁切的内部布局。
                    anchorModifier = Modifier.fillMaxSize(),
                ) {
                    Spacer(Modifier)
                }
                AppIcon(
                    Icons.Outlined.MoreVert,
                    contentDescription = stringResource(R.string.w9u_history_actions_cd),
                    tint = AppContentColors.secondaryText(),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = 2.dp, bottom = 2.dp)
                        .size(17.dp),
                )
            }
        }
    }
    if (stacked) {
        PersonalMediaCardFrame(
            stacked = true,
            stackedSupportingContentAtBottom = matchRowHeight,
            selected = selected,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            modifier = cardModifier
                .then(contentContainer?.modifier ?: transition.shellModifier)
                .onGloballyPositioned { transition.bounds.cardBounds = it.videoCardSourceBoundsInRoot() },
            nativeSnapshotModifier = transition.nativeCardSnapshot.modifier,
            coverOverlayModifier = transition.nativeCardSnapshot.coverOverlayModifier,
            coverModifier = Modifier.onGloballyPositioned {
                transition.bounds.coverBounds = it.videoCardSourceBoundsInRoot()
            },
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
            modifier = modifier
                .then(contentContainer?.modifier ?: transition.shellModifier)
                .then(transition.bounds.cardModifier),
            nativeSnapshotModifier = transition.nativeCardSnapshot.modifier,
            coverOverlayModifier = transition.nativeCardSnapshot.coverOverlayModifier,
            coverModifier = transition.bounds.coverModifier,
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
            headlineContent = {
                AppText(text = video.title, style = contentTypography.title, maxLines = titleMaxLines, overflow = com.android.purebilibili.core.ui.videoCardTitleOverflow())
            },
            supportingContent = {
                HistoryOwnerMetadata(
                    ownerName = owner,
                    ownerFaceUrl = video.owner.face,
                    viewedAt = viewedAt,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    statPlacement = statPlacement,
                    playText = playText,
                    danmakuText = danmakuText,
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
                    nameStyle = contentTypography.author,
                )
            },
            coverContent = {
                PageAwareAsyncImage(
                    model = stationaryCoverRequest,
                    contentDescription = null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    contentScale = ContentScale.Crop,
=======
                    contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(
                        com.android.purebilibili.core.ui.videoCardCoverAspectRatio()
                    ),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(
                        com.android.purebilibili.core.ui.videoCardCoverAspectRatio()
                    ),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(
                        com.android.purebilibili.core.ui.videoCardCoverAspectRatio()
                    ),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(
                        com.android.purebilibili.core.ui.videoCardCoverAspectRatio()
                    ),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(
                        com.android.purebilibili.core.ui.nonGridVideoCardCoverAspectRatio()
                    ),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(
                        com.android.purebilibili.core.ui.nonGridVideoCardCoverAspectRatio()
                    ),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    modifier = Modifier.fillMaxSize(),
                    dimInDarkTheme = true,
                )
            },
            coverOverlayContent = {
                VideoStatusBadges(
                    labels = video.statusLabels + listOfNotNull(sponsorStatusLabel),
                    modifier = Modifier.align(Alignment.TopEnd).padding(AppSpacingTokens.ExtraSmall),
                )
                HistoryCoverMetadata(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    placement = statPlacement,
                    playText = playText,
                    danmakuText = danmakuText,
                    progressText = resolveHistoryProgressLabel(progressState.progressSec, video.duration),
                    textStyle = contentTypography.coverBadge.merge(coverOverlayTextStyle),
                    modifier = Modifier.align(Alignment.BottomCenter).padding(
=======
                    progressText = resolveHistoryProgressLabel(progressState.progressSec, video.duration),
                    textStyle = contentTypography.coverBadge.merge(coverOverlayTextStyle),
                    modifier = Modifier.align(Alignment.BottomEnd).padding(
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    progressText = resolveHistoryProgressLabel(progressState.progressSec, video.duration),
                    textStyle = contentTypography.coverBadge.merge(coverOverlayTextStyle),
                    modifier = Modifier.align(Alignment.BottomEnd).padding(
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    progressText = resolveHistoryProgressLabel(progressState.progressSec, video.duration),
                    textStyle = contentTypography.coverBadge.merge(coverOverlayTextStyle),
                    modifier = Modifier.align(Alignment.BottomEnd).padding(
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    progressText = resolveHistoryProgressLabel(progressState.progressSec, video.duration),
                    textStyle = contentTypography.coverBadge.merge(coverOverlayTextStyle),
                    modifier = Modifier.align(Alignment.BottomEnd).padding(
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    progressText = resolveHistoryProgressLabel(progressState.progressSec, video.duration),
                    textStyle = contentTypography.coverBadge.merge(coverOverlayTextStyle),
                    modifier = Modifier.align(Alignment.BottomEnd).padding(
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    progressText = resolveHistoryProgressLabel(progressState.progressSec, video.duration),
                    textStyle = contentTypography.coverBadge.merge(coverOverlayTextStyle),
                    modifier = Modifier.align(Alignment.BottomEnd).padding(
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        start = 6.dp,
                        end = 6.dp,
                        bottom = if (progressState.showProgressBar) 10.dp else 6.dp,
                    ),
                )
                if (progressState.showProgressBar) {
                    AppLinearProgressIndicator(progress = { progressState.progressFraction },
                        modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth())
                }
                PersonalCardSelectMask(selected = selected)
            },
            trailingContent = actionContent?.let { action -> { action() } },
            onClick = triggerClick,
            onLongClick = onLongClick,
        )
        return
    }

    HorizontalVideoCardFrame(
        fillInfoHeight = true,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        modifier = cardModifier
=======
        modifier = modifier
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        modifier = modifier
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        modifier = modifier
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        modifier = modifier
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        modifier = modifier
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        modifier = modifier
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            .fillMaxWidth()
            .then(contentContainer?.modifier ?: transition.shellModifier)
            .clip(coverShape)
            .then(transition.nativeCardSnapshot.modifier)
            .wallpaperAwareMediaCardBackground(AppSurfaceTokens.cardContainer(), coverShape)
            .appCombinedClickable(
                onClick = triggerClick,
                onLongClick = onLongClick,
            )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            .onGloballyPositioned { transition.bounds.cardBounds = it.videoCardSourceBoundsInRoot() },
        coverModifier = Modifier.onGloballyPositioned {
            transition.bounds.coverBounds = it.videoCardSourceBoundsInRoot()
        },
=======
            .then(transition.bounds.cardModifier),
        coverModifier = transition.bounds.coverModifier,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            .then(transition.bounds.cardModifier),
        coverModifier = transition.bounds.coverModifier,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            .then(transition.bounds.cardModifier),
        coverModifier = transition.bounds.coverModifier,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            .then(transition.bounds.cardModifier),
        coverModifier = transition.bounds.coverModifier,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            .then(transition.bounds.cardModifier),
        coverModifier = transition.bounds.coverModifier,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            .then(transition.bounds.cardModifier),
        coverModifier = transition.bounds.coverModifier,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        coverOverlayModifier = transition.nativeCardSnapshot.coverOverlayModifier,
        coverContent = {
            PageAwareAsyncImage(
                dimInDarkTheme = true,
                model = stationaryCoverRequest,
                contentDescription = video.title,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                contentScale = ContentScale.Crop,
=======
                contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(
                    com.android.purebilibili.core.ui.videoCardCoverAspectRatio()
                ),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(
                    com.android.purebilibili.core.ui.videoCardCoverAspectRatio()
                ),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(
                    com.android.purebilibili.core.ui.videoCardCoverAspectRatio()
                ),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(
                    com.android.purebilibili.core.ui.videoCardCoverAspectRatio()
                ),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(
                    com.android.purebilibili.core.ui.nonGridVideoCardCoverAspectRatio()
                ),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                contentScale = com.android.purebilibili.feature.home.resolveHomeFeedCoverContentScale(
                    com.android.purebilibili.core.ui.nonGridVideoCardCoverAspectRatio()
                ),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                modifier = Modifier.fillMaxSize(),
            )
        },
        coverOverlayContent = {
            VideoStatusBadges(
                labels = video.statusLabels + listOfNotNull(sponsorStatusLabel),
                modifier = Modifier.align(Alignment.TopEnd).padding(AppSpacingTokens.ExtraSmall),
            )
            HistoryCoverMetadata(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                placement = statPlacement,
                playText = playText,
                danmakuText = danmakuText,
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
                progressText = resolveHistoryProgressLabel(progressState.progressSec, video.duration),
                textStyle = feedContentTypography().coverBadge
                    .copy(fontWeight = FontWeight.Medium)
                    .merge(coverOverlayTextStyle),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                modifier = Modifier.align(Alignment.BottomCenter).padding(
=======
                modifier = Modifier.align(Alignment.BottomEnd).padding(
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                modifier = Modifier.align(Alignment.BottomEnd).padding(
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                modifier = Modifier.align(Alignment.BottomEnd).padding(
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                modifier = Modifier.align(Alignment.BottomEnd).padding(
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                modifier = Modifier.align(Alignment.BottomEnd).padding(
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                modifier = Modifier.align(Alignment.BottomEnd).padding(
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    start = 6.dp,
                    end = 6.dp,
                    bottom = if (progressState.showProgressBar) 10.dp else 8.dp,
                ),
            )
            if (progressState.showProgressBar) {
                AppLinearProgressIndicator(
                    progress = { progressState.progressFraction },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth(),
                )
            }
            PersonalCardSelectMask(selected = selected)
        },
        infoContent = {
            AppText(
                text = video.title,
                modifier = Modifier.fillMaxWidth(),
                style = contentTypography.title,
                maxLines = titleMaxLines,
                overflow = com.android.purebilibili.core.ui.videoCardTitleOverflow(),
                tapToCopyEnabled = false,
            )
        },
        supportingContent = {
            HistoryOwnerMetadata(
                ownerName = owner,
                ownerFaceUrl = video.owner.face,
                viewedAt = viewedAt,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                statPlacement = statPlacement,
                playText = playText,
                danmakuText = danmakuText,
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
                nameStyle = contentTypography.author,
            )
        },
        trailingContent = actionContent?.let { action -> { action() } },
    )
}

@Composable
private fun HistoryOwnerMetadata(
    ownerName: String,
    ownerFaceUrl: String,
    viewedAt: String,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    statPlacement: PersonalCardPlaybackStatPlacement,
    playText: String,
    danmakuText: String,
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
    nameStyle: TextStyle,
) {
    val showAvatar = LocalUpBadgeVisibility.current.showAvatars && ownerFaceUrl.isNotBlank()
    UpBadgeName(
        name = ownerName,
        nameStyle = nameStyle,
        nameColor = AppContentColors.secondaryText(),
        spacing = 2.dp,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.fillMaxWidth(),
        leadingContent = if (showAvatar) {
            { PersonalCardOwnerFace(ownerFaceUrl) }
        } else {
            null
        },
    )
    if (viewedAt.isNotBlank()) {
        AppText(
            text = viewedAt,
            style = nameStyle,
            color = AppContentColors.secondaryText(),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            tapToCopyEnabled = false,
        )
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    if (statPlacement == PersonalCardPlaybackStatPlacement.INFO) {
        HorizontalVideoStatRow(
            playText = playText,
            danmakuText = danmakuText,
            modifier = Modifier.fillMaxWidth(),
        )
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
}

@Composable
private fun HistoryCoverMetadata(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    placement: PersonalCardPlaybackStatPlacement,
    playText: String,
    danmakuText: String,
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
    progressText: String,
    textStyle: TextStyle,
    modifier: Modifier = Modifier,
) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    PersonalVideoCardCoverMetadata(
        playText = playText.takeIf { placement == PersonalCardPlaybackStatPlacement.COVER }.orEmpty(),
        danmakuText = danmakuText.takeIf { placement == PersonalCardPlaybackStatPlacement.COVER }.orEmpty(),
        textStyle = textStyle,
        modifier = modifier.fillMaxWidth(),
    ) {
        AppText(
            text = progressText,
            color = MediaContrastPalette.Foreground,
            style = textStyle,
            maxLines = 1,
            tapToCopyEnabled = false,
        )
    }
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
    AppText(
        text = progressText,
        modifier = modifier,
        color = MediaContrastPalette.Foreground,
        style = textStyle,
        maxLines = 1,
        tapToCopyEnabled = false,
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
}

@Composable
internal fun PersonalCardOwnerFace(faceUrl: String) {
    val context = LocalContext.current
    val request = remember(faceUrl) {
        ImageRequest.Builder(context)
            .data(FormatUtils.fixImageUrl(faceUrl))
            .crossfade(false)
            .build()
    }
    PageAwareAsyncImage(
        model = request,
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(16.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant),
    )
}
