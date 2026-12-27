package com.android.purebilibili.feature.live

import com.android.purebilibili.core.ui.AppContentColors

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.foundation.systemGestureExclusion
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.foundation.systemGestureExclusion
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.foundation.systemGestureExclusion
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.foundation.systemGestureExclusion
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.foundation.systemGestureExclusion
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.foundation.systemGestureExclusion
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.ui.components.appCombinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import com.android.purebilibili.core.ui.components.AppSurface
import com.android.purebilibili.core.ui.components.AppText
import androidx.compose.runtime.Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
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
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onPlaced
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onPlaced
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.ui.adaptive.onSecondaryClick
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.size
import com.android.purebilibili.core.ui.components.appGlassMenuSource
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.platform.LocalDensity
import com.android.purebilibili.core.ui.components.PageAwareAsyncImage
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.AppSpacingTokens
import com.android.purebilibili.core.ui.AppTypographyTokens
import com.android.purebilibili.core.ui.AppSurfaceTokens
import com.android.purebilibili.core.ui.LocalGlobalWallpaperBackdropVisible
import com.android.purebilibili.core.ui.resolveGlobalWallpaperProtectiveColor
import com.android.purebilibili.feature.home.components.cards.LocalWallpaperPalette
import com.android.purebilibili.feature.home.components.cards.wallpaperCardBlurSample
import com.android.purebilibili.core.ui.ContainerLevel
import com.android.purebilibili.core.ui.LocalAnimatedVisibilityScope
import com.android.purebilibili.core.ui.LocalSharedTransitionScope
import com.android.purebilibili.core.ui.transition.liveCoverSharedElementKey
import com.android.purebilibili.core.ui.rememberAppTopChromePolicy
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
private val liveCoverGradient = Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.54f)))

@androidx.compose.runtime.Immutable
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
private val liveCoverGradient = Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.54f)))

@androidx.compose.runtime.Immutable
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
private val liveCoverGradient = Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.54f)))

@androidx.compose.runtime.Immutable
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
private val liveCoverGradient = Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.54f)))

@androidx.compose.runtime.Immutable
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
private val liveCoverGradient = Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.54f)))

@androidx.compose.runtime.Immutable
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
private val liveCoverGradient = Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.54f)))

@androidx.compose.runtime.Immutable
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
internal data class LiveRoomCardUiModel(
    val roomId: Long,
    val title: String,
    val coverUrl: String,
    val hostName: String,
    val viewerCount: Int?,
    val areaName: String,
    val viewerText: String = "",
    val feedback: List<com.android.purebilibili.data.model.response.LiveFeedbackGroup> = emptyList(),
)

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
internal fun LiveRoomCard(
    model: LiveRoomCardUiModel,
    onClick: () -> Unit,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    onLongPress: (() -> Unit)? = null,
=======
    onLongPress: ((androidx.compose.ui.geometry.Rect) -> Unit)? = null,
    onBoundsChanged: ((androidx.compose.ui.geometry.Rect) -> Unit)? = null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    onLongPress: ((androidx.compose.ui.geometry.Rect) -> Unit)? = null,
    onBoundsChanged: ((androidx.compose.ui.geometry.Rect) -> Unit)? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    onLongPress: ((androidx.compose.ui.geometry.Rect) -> Unit)? = null,
    onBoundsChanged: ((androidx.compose.ui.geometry.Rect) -> Unit)? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    onLongPress: ((androidx.compose.ui.geometry.Rect) -> Unit)? = null,
    onBoundsChanged: ((androidx.compose.ui.geometry.Rect) -> Unit)? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    onLongPress: ((androidx.compose.ui.geometry.Rect) -> Unit)? = null,
    onBoundsChanged: ((androidx.compose.ui.geometry.Rect) -> Unit)? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    onLongPress: ((androidx.compose.ui.geometry.Rect) -> Unit)? = null,
    onBoundsChanged: ((androidx.compose.ui.geometry.Rect) -> Unit)? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    enableSharedCoverTransition: Boolean = false,
    modifier: Modifier = Modifier,
    onFeedback: ((com.android.purebilibili.core.ui.components.AppGlassMenuSource) -> Unit)? = null,
    searchResult: Boolean = false,
) {
    val topChromePolicy = rememberAppTopChromePolicy()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val visualSpec = resolveLiveVisualSpec(topChromePolicy.tabPresentation)
=======
    val visualSpec = androidx.compose.runtime.remember(topChromePolicy.tabPresentation) { resolveLiveVisualSpec(topChromePolicy.tabPresentation) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val visualSpec = androidx.compose.runtime.remember(topChromePolicy.tabPresentation) { resolveLiveVisualSpec(topChromePolicy.tabPresentation) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val visualSpec = androidx.compose.runtime.remember(topChromePolicy.tabPresentation) { resolveLiveVisualSpec(topChromePolicy.tabPresentation) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val visualSpec = androidx.compose.runtime.remember(topChromePolicy.tabPresentation) { resolveLiveVisualSpec(topChromePolicy.tabPresentation) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val visualSpec = androidx.compose.runtime.remember(topChromePolicy.tabPresentation) { resolveLiveVisualSpec(topChromePolicy.tabPresentation) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val visualSpec = androidx.compose.runtime.remember(topChromePolicy.tabPresentation) { resolveLiveVisualSpec(topChromePolicy.tabPresentation) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val metrics = visualSpec.homeMetrics
    val sharedTransitionScope = LocalSharedTransitionScope.current
    val animatedVisibilityScope = LocalAnimatedVisibilityScope.current
    val cardColor = AppSurfaceTokens.cardContainer()
    val wallpaperVisible = LocalGlobalWallpaperBackdropVisible.current
    val wallpaperSample = LocalWallpaperPalette.current?.blurredViewport.takeIf { wallpaperVisible }
    val infoBackground = if (wallpaperVisible) {
        val plate = resolveGlobalWallpaperProtectiveColor(cardColor, lightAlpha = 0.68f, darkAlpha = 0.75f)
        if (wallpaperSample != null) {
            Modifier.wallpaperCardBlurSample(wallpaperSample, wallpaperCoordinates = null).background(plate)
        } else Modifier.background(plate)
    } else Modifier
    val containerTransition = rememberLiveCardContainerTransition(
        roomId = model.roomId,
        title = model.title,
        hostName = model.hostName,
        color = cardColor,
        cornerRadius = metrics.cardRadiusDp.dp,
        onClick = onClick,
        enabled = enableSharedCoverTransition,
    )

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val boundsCallback by rememberUpdatedState(onBoundsChanged)
    val cardBounds = remember { mutableStateOf<Rect?>(null) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val boundsCallback by rememberUpdatedState(onBoundsChanged)
    val cardBounds = remember { mutableStateOf<Rect?>(null) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val boundsCallback by rememberUpdatedState(onBoundsChanged)
    val cardBounds = remember { mutableStateOf<Rect?>(null) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val boundsCallback by rememberUpdatedState(onBoundsChanged)
    val cardBounds = remember { mutableStateOf<Rect?>(null) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val boundsCallback by rememberUpdatedState(onBoundsChanged)
    // 仅持有 LayoutCoordinates 引用，长按或右键时惰性计算 boundsInWindow()，
    // 避免直播列表滚动时每帧遍历坐标树并回写快照状态。
    val cardCoordsRef = remember { arrayOfNulls<LayoutCoordinates>(1) }
    val resolveCardBounds: () -> Rect? = {
        cardCoordsRef[0]?.takeIf { it.isAttached }?.boundsInWindow()
    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    Box(
        modifier = modifier
            .fillMaxWidth()
            .then(containerTransition.modifier)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            .onSecondaryClick(onLongPress?.let { callback -> { _: Offset -> callback() } })
            .appCombinedClickable(
                onClick = containerTransition.onClick,
                onLongClick = onLongPress,
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
            .onGloballyPositioned { coordinates ->
                val bounds = coordinates.boundsInWindow()
                cardBounds.value = bounds
                boundsCallback?.invoke(bounds)
            }
            .onSecondaryClick(onLongPress?.let { callback -> { _: Offset ->
                cardBounds.value?.let(callback)
            } })
            .appCombinedClickable(
                onClick = containerTransition.onClick,
                onLongClick = { cardBounds.value?.let { bounds -> onLongPress?.invoke(bounds) } },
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
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            .onPlaced { coordinates ->
                cardCoordsRef[0] = coordinates
                boundsCallback?.let { callback ->
                    callback(coordinates.boundsInWindow())
                }
            }
            .onSecondaryClick(onLongPress?.let { callback -> { _: Offset ->
                resolveCardBounds()?.let(callback)
            } })
            .appCombinedClickable(
                onClick = containerTransition.onClick,
                onLongClick = { resolveCardBounds()?.let { bounds -> onLongPress?.invoke(bounds) } },
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                role = Role.Button
            )
    ) {
    AppSurface(
        shape = RoundedCornerShape(metrics.cardRadiusDp.dp),
        color = if (wallpaperVisible) Color.Transparent else cardColor,
        border = null,
        tonalElevation = AppSpacingTokens.None,
        shadowElevation = AppSpacingTokens.None,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column {
            LiveRoomCover(
                modifier = Modifier.fillMaxWidth(),
                sharedElementModifier = if (
                    enableSharedCoverTransition &&
                    !containerTransition.enabled &&
                    sharedTransitionScope != null &&
                    animatedVisibilityScope != null
                ) {
                    with(sharedTransitionScope) {
                        Modifier.sharedElement(
                            sharedContentState = rememberSharedContentState(
                                key = liveCoverSharedElementKey(model.roomId),
                            ),
                            animatedVisibilityScope = animatedVisibilityScope,
                        )
                    }
                } else {
                    Modifier
                },
            ) {
                PageAwareAsyncImage(
                    dimInDarkTheme = true,
                    model = model.coverUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .heightIn(min = 50.dp)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.54f)))),
=======
                        .background(liveCoverGradient),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        .background(liveCoverGradient),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        .background(liveCoverGradient),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        .background(liveCoverGradient),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        .background(liveCoverGradient),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        .background(liveCoverGradient),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                )
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .padding(
                            horizontal = 10.dp,
                            vertical = 4.dp,
                        ),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    AppText(
                        text = if (searchResult) model.hostName else model.areaName.ifBlank { stringResource(R.string.w12_live_room) },
                        color = LiveStatusPalette.MediaContent.copy(alpha = 0.92f),
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f),
                    )
                    val lfmtLiveCtx = androidx.compose.ui.platform.LocalContext.current
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    val viewerLabel = model.viewerText.ifBlank {
                        model.viewerCount?.let { stringResource(R.string.w12_live_watched_fmt, formatLiveViewerCount(it) { v -> com.android.purebilibili.core.util.LocalizedFormatUtils.formatStat(lfmtLiveCtx, v) }) }.orEmpty()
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
                    val configuration = androidx.compose.ui.platform.LocalConfiguration.current
                    val viewerLabel = androidx.compose.runtime.remember(model.viewerText, model.viewerCount, configuration, lfmtLiveCtx) {
                        model.viewerText.ifBlank {
                            model.viewerCount?.let { count ->
                                val formatted = formatLiveViewerCount(count) { value ->
                                    com.android.purebilibili.core.util.LocalizedFormatUtils.formatStat(lfmtLiveCtx, value)
                                }
                                lfmtLiveCtx.getString(R.string.w12_live_watched_fmt, formatted)
                            }.orEmpty()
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
                    if (viewerLabel.isNotEmpty()) {
                        Spacer(Modifier.width(AppSpacingTokens.Small))
                        AppText(
                            text = viewerLabel,
                            color = LiveStatusPalette.MediaContent,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFeatureSettings = AppTypographyTokens.TabularNumerals
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.widthIn(max = 110.dp),
                        )
                    }
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = ((if (searchResult) 60 else visualSpec.roomCardDetailsMinHeightDp) * LocalDensity.current.fontScale).dp)
                    .then(infoBackground)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    .padding(start = 5.dp, top = 8.dp, end = 5.dp, bottom = 4.dp),
=======
                    .padding(start = 5.dp, top = 8.dp, end = if (model.feedback.isNotEmpty() && onFeedback != null) 48.dp else 5.dp, bottom = 4.dp),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    .padding(start = 5.dp, top = 8.dp, end = if (model.feedback.isNotEmpty() && onFeedback != null) 48.dp else 5.dp, bottom = 4.dp),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    .padding(start = 5.dp, top = 8.dp, end = if (model.feedback.isNotEmpty() && onFeedback != null) 48.dp else 5.dp, bottom = 4.dp),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    .padding(start = 5.dp, top = 8.dp, end = if (model.feedback.isNotEmpty() && onFeedback != null) 48.dp else 5.dp, bottom = 4.dp),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    .padding(start = 5.dp, top = 8.dp, end = if (model.feedback.isNotEmpty() && onFeedback != null) 48.dp else 5.dp, bottom = 4.dp),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    .padding(start = 5.dp, top = 8.dp, end = if (model.feedback.isNotEmpty() && onFeedback != null) 48.dp else 5.dp, bottom = 4.dp),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                AppText(
                    text = model.title,
                    color = AppContentColors.primaryText(),
                    style = MaterialTheme.typography.bodyMedium.copy(letterSpacing = 0.3.sp),
                    minLines = 2,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                if (!searchResult) {
                AppText(
                    text = model.hostName,
                    color = AppContentColors.secondaryText(),
                    style = MaterialTheme.typography.bodySmall,
                    minLines = 1,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                }
            }
        }
    }
    if (model.feedback.isNotEmpty() && onFeedback != null) {
        val feedbackSource = com.android.purebilibili.core.ui.components.rememberAppGlassMenuSource()
        com.android.purebilibili.core.ui.components.AppIconButton(
            onClick = { onFeedback(feedbackSource) },
            modifier = Modifier
                .align(Alignment.BottomEnd)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                .size(29.dp)
=======
                .size(48.dp)
                .systemGestureExclusion()
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                .size(48.dp)
                .systemGestureExclusion()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                .size(48.dp)
                .systemGestureExclusion()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                .size(48.dp)
                .systemGestureExclusion()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                .size(48.dp)
                .systemGestureExclusion()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                .size(48.dp)
                .systemGestureExclusion()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                .appGlassMenuSource(feedbackSource, onOpen = { onFeedback(feedbackSource) }),
        ) {
            com.android.purebilibili.core.ui.components.AppIcon(
                androidx.compose.material.icons.Icons.Outlined.MoreVert,
                contentDescription = stringResource(R.string.w12_live_dislike_feedback_cd),
                tint = AppContentColors.secondaryText(),
                modifier = Modifier.size(17.dp),
            )
        }
    }
    }
}

@Composable
internal fun LiveRoomCover(
    modifier: Modifier = Modifier,
    sharedElementModifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier.aspectRatio(LIVE_ROOM_COVER_ASPECT_RATIO).then(sharedElementModifier),
        content = content,
    )
}
