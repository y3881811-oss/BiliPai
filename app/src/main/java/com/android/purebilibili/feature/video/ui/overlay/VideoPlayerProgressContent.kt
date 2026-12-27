package com.android.purebilibili.feature.video.ui.overlay

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.heightIn
import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.sp
import com.android.purebilibili.core.store.ChapterBarPosition
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.util.FormatUtils
import com.android.purebilibili.data.model.response.SponsorProgressMarker
import com.android.purebilibili.data.model.response.VideoshotData
import com.android.purebilibili.data.model.response.ViewPoint
import com.android.purebilibili.feature.video.progress.PbpRidgeSample
import com.android.purebilibili.feature.video.ui.components.ChapterListPanel
import com.android.purebilibili.feature.video.ui.components.PlayerListPopupPlacement
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R

/** Each consumer reads progress in its own restart scope, outside the control bar shell. */
@Composable
internal fun PlayerControlProgressBar(
    progressProvider: () -> PlayerProgress,
    displayPositionProvider: () -> Long,
    isSeekScrubbing: Boolean,
    layoutPolicy: VideoProgressBarLayoutPolicy,
    onSeek: (Long) -> Unit,
    onSeekStart: () -> Unit,
    onSeekDragStart: (Long) -> Unit,
    onSeekDragUpdate: (Long) -> Unit,
    onSeekDragCancel: () -> Unit,
    videoshotData: VideoshotData?,
    viewPoints: List<ViewPoint>,
    sponsorMarkers: List<SponsorProgressMarker>,
    pbpRidgeSamples: List<PbpRidgeSample>,
    currentChapterProvider: () -> String?,
    onChapterClick: () -> Unit,
    modifier: Modifier = Modifier,
    abLoopPointAMs: Long? = null,
    abLoopPointBMs: Long? = null,
    seekAreaHeight: Dp? = null,
    verticalHeightScale: Float = 1f,
    horizontalSeekOnly: Boolean = false,
    chapterBar: (@Composable BoxScope.() -> Unit)? = null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    fineScrubBottomOffsetDp: Dp = 0.dp,
    onFineScrubbingChanged: (Boolean) -> Unit = {},
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    fineScrubBottomOffsetDp: Dp = 0.dp,
    onFineScrubbingChanged: (Boolean) -> Unit = {},
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    fineScrubBottomOffsetDp: Dp = 0.dp,
    onFineScrubbingChanged: (Boolean) -> Unit = {},
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    fineScrubBottomOffsetDp: Dp = 0.dp,
    onFineScrubbingChanged: (Boolean) -> Unit = {},
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    fineScrubBottomOffsetDp: Dp = 0.dp,
    onFineScrubbingChanged: (Boolean) -> Unit = {},
    videoAspectRatio: Float? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    fineScrubBottomOffsetDp: Dp = 0.dp,
    onFineScrubbingChanged: (Boolean) -> Unit = {},
    videoAspectRatio: Float? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
) {
    val duration by remember(progressProvider) {
        derivedStateOf { progressProvider().duration }
    }
    val currentChapter by remember(currentChapterProvider) {
        derivedStateOf { currentChapterProvider() }
    }
    val currentPositionProvider = remember(progressProvider) {
        { progressProvider().current }
    }
    val bufferedPositionProvider = remember(progressProvider) {
        { progressProvider().buffered }
    }
    VideoProgressBar(
        currentPosition = 0L,
        displayPositionMs = 0L,
        displayPositionProvider = displayPositionProvider,
        currentPositionProvider = currentPositionProvider,
        bufferedPositionProvider = bufferedPositionProvider,
        duration = duration,
        bufferedPosition = 0L,
        isSeekScrubbing = isSeekScrubbing,
        layoutPolicy = layoutPolicy,
        onSeek = onSeek,
        onSeekStart = onSeekStart,
        onSeekDragStart = onSeekDragStart,
        onSeekDragUpdate = onSeekDragUpdate,
        onSeekDragCancel = onSeekDragCancel,
        videoshotData = videoshotData,
        viewPoints = viewPoints,
        sponsorMarkers = sponsorMarkers,
        pbpRidgeSamples = pbpRidgeSamples,
        abLoopPointAMs = abLoopPointAMs,
        abLoopPointBMs = abLoopPointBMs,
        currentChapter = currentChapter,
        onChapterClick = onChapterClick,
        modifier = modifier,
        seekAreaHeight = seekAreaHeight,
        verticalHeightScale = verticalHeightScale,
        horizontalSeekOnly = horizontalSeekOnly,
        chapterBar = chapterBar,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        fineScrubBottomOffsetDp = fineScrubBottomOffsetDp,
        onFineScrubbingChanged = onFineScrubbingChanged,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        fineScrubBottomOffsetDp = fineScrubBottomOffsetDp,
        onFineScrubbingChanged = onFineScrubbingChanged,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        fineScrubBottomOffsetDp = fineScrubBottomOffsetDp,
        onFineScrubbingChanged = onFineScrubbingChanged,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        fineScrubBottomOffsetDp = fineScrubBottomOffsetDp,
        onFineScrubbingChanged = onFineScrubbingChanged,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        fineScrubBottomOffsetDp = fineScrubBottomOffsetDp,
        onFineScrubbingChanged = onFineScrubbingChanged,
        videoAspectRatio = videoAspectRatio,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        fineScrubBottomOffsetDp = fineScrubBottomOffsetDp,
        onFineScrubbingChanged = onFineScrubbingChanged,
        videoAspectRatio = videoAspectRatio,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )
}

@Composable
internal fun PlayerControlViewPointSegments(
    progressProvider: () -> PlayerProgress,
    viewPoints: List<ViewPoint>,
    onSeek: (Long) -> Unit,
    spacing: Dp,
    modifier: Modifier = Modifier,
    positionProvider: (() -> Long)? = null,
    interactive: Boolean = true,
    onChapterListClick: (() -> Unit)? = null,
    isPlacedAtTop: Boolean = false,
    onTogglePosition: (() -> Unit)? = null,
) {
    if (viewPoints.isEmpty()) return
    val durationMs by remember(progressProvider) {
        derivedStateOf { progressProvider().duration }
    }
    if (durationMs <= 0L) return
    val fallbackPositionProvider = remember(progressProvider) {
        { progressProvider().current }
    }
    ViewPointSegmentBar(
        viewPoints = viewPoints,
        durationMs = durationMs,
        currentPositionMs = 0L,
        positionProvider = positionProvider ?: fallbackPositionProvider,
        onSeek = onSeek,
        modifier = modifier,
        interactive = interactive,
        onChapterListClick = onChapterListClick,
        isPlacedAtTop = isPlacedAtTop,
        onTogglePosition = onTogglePosition,
    )
    Spacer(modifier = Modifier.height(spacing))
}

@Composable
internal fun ProgressTimeText(
    positionProvider: () -> Long,
    durationProvider: () -> Long,
    modifier: Modifier = Modifier,
    singleLine: Boolean = false,
) {
    val seconds by remember(positionProvider) { derivedStateOf { positionProvider() / 1000L } }
    val durationSeconds by remember(durationProvider) { derivedStateOf { durationProvider() / 1000L } }
    val duration = FormatUtils.formatDuration(durationSeconds.coerceAtMost(Int.MAX_VALUE.toLong()).toInt())
    val style = TextStyle(
        fontSize = if (singleLine) 11.sp else 10.sp,
        lineHeight = if (singleLine) 16.sp else 12.sp,
        fontWeight = FontWeight.Medium,
        fontFamily = FontFamily.Default,
        fontFeatureSettings = "tnum",
        platformStyle = PlatformTextStyle(includeFontPadding = false),
    )
    val measurer = rememberTextMeasurer()
    val density = LocalDensity.current
    val width = remember(duration, measurer, density, singleLine) {
        val template = if (singleLine) "$duration / $duration" else duration
        with(density) { measurer.measure(template, style).size.width.toDp() }
    }
    if (singleLine) {
        AppText(
            text = "${FormatUtils.formatDuration(seconds.coerceAtMost(Int.MAX_VALUE.toLong()).toInt())} / $duration",
            color = Color.White,
            style = style,
            modifier = modifier.width(width),
            maxLines = 1,
            softWrap = false,
            tapToCopyEnabled = false,
        )
        return
    }
    Column(
        modifier = modifier.width(width),
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.Center,
    ) {
        AppText(
            text = FormatUtils.formatDuration(seconds.coerceAtMost(Int.MAX_VALUE.toLong()).toInt()),
            color = Color.White, style = style, textAlign = TextAlign.End,
            modifier = Modifier.fillMaxWidth(), maxLines = 1, softWrap = false, tapToCopyEnabled = false,
        )
        AppText(
            text = duration, color = Color(0xFFD0D0D0), style = style,
            maxLines = 1, softWrap = false, tapToCopyEnabled = false,
        )
    }
}

@Composable
internal fun OverlayPersistentProgressBar(
    progressProvider: () -> PlayerProgress,
    modifier: Modifier = Modifier,
) {
    PersistentBottomProgressBar(
        progressProvider = progressProvider,
        modifier = modifier,
    )
}

@Composable
internal fun OverlayChapterListPanel(
    progressProvider: () -> PlayerProgress,
    viewPoints: List<ViewPoint>,
    onSeek: (Long) -> Unit,
    onDismiss: () -> Unit,
    placement: PlayerListPopupPlacement = PlayerListPopupPlacement.START,
    anchorBounds: IntRect? = null,
    isFullscreen: Boolean = false,
    playerBounds: IntRect? = null,
    showViewPoints: Boolean = true,
    onShowViewPointsChange: ((Boolean) -> Unit)? = null,
    chapterBarPosition: ChapterBarPosition = ChapterBarPosition.BOTTOM,
    onChapterBarPositionChange: ((ChapterBarPosition) -> Unit)? = null,
) {
    ChapterListPanel(
        viewPoints = viewPoints,
        currentPositionMs = progressProvider().current,
        onSeek = onSeek,
        onDismiss = onDismiss,
        placement = placement,
        anchorBounds = anchorBounds,
        isFullscreen = isFullscreen,
        playerBounds = playerBounds,
        showViewPoints = showViewPoints,
        onShowViewPointsChange = onShowViewPointsChange,
        chapterBarPosition = chapterBarPosition,
        onChapterBarPositionChange = onChapterBarPositionChange,
    )
}

/** 常驻章节的可见条贴底（横屏全屏置顶），点击区域向画面内侧扩展；锁屏时仅展示。 */
@Composable
internal fun OverlayPersistentChapterBar(
    progressProvider: () -> PlayerProgress,
    viewPoints: List<ViewPoint>,
    onChapterClick: () -> Unit,
    enabled: Boolean,
    modifier: Modifier = Modifier,
    barModifier: Modifier = Modifier,
    alignTop: Boolean = false,
    onHeightChanged: (Int) -> Unit = {},
) {
    val latestOnHeightChanged by rememberUpdatedState(onHeightChanged)
    val durationMs by remember(progressProvider) {
        derivedStateOf { progressProvider().duration }
    }
    if (viewPoints.isEmpty() || durationMs <= 0L) return
    val positionProvider = remember(progressProvider) {
        { progressProvider().current }
    }
    DisposableEffect(Unit) {
        onDispose { latestOnHeightChanged(0) }
    }
    Box(
        modifier = modifier
            .onSizeChanged { latestOnHeightChanged(if (alignTop) 0 else it.height) }
            .fillMaxWidth()
            .clickable(
                enabled = enabled,
                role = Role.Button,
                onClickLabel = stringResource(R.string.w9v_view_full_chapters),
                onClick = onChapterClick,
            )
            .heightIn(min = if (alignTop) 36.dp else 36.dp),
        // 保留点击高度，可见章节条紧贴外边缘，不留多余黑边。
        contentAlignment = if (alignTop) Alignment.TopCenter else Alignment.BottomCenter,
    ) {
        ViewPointSegmentBar(
            viewPoints = viewPoints,
            durationMs = durationMs,
            currentPositionMs = 0L,
            positionProvider = positionProvider,
            onSeek = {},
            interactive = false,
            modifier = barModifier,
        )
    }
}
