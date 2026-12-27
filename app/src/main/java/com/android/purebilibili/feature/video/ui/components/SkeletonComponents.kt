package com.android.purebilibili.feature.video.ui.components

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.ui.videoCardTitleMaxLines
import com.android.purebilibili.feature.home.HomeFeedCardLayout
import com.android.purebilibili.core.ui.AppContentColors

=======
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
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.semantics.clearAndSetSemantics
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
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.luminance
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.android.purebilibili.feature.home.components.cards.HorizontalVideoCardFrame
import com.android.purebilibili.core.ui.AppSurfaceTokens
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.ContainerLevel
import com.android.purebilibili.feature.video.screen.phoneVideoDetailTabBarMinHeight
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R

/**
 *  骨架屏组件 - iOS 风格加载占位
 */

internal val LocalVideoDetailLoadingTitle = staticCompositionLocalOf { "" }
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
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.android.purebilibili.R
import com.android.purebilibili.core.theme.AppUiStyle
import com.android.purebilibili.core.theme.LocalAppUiStyle
import com.android.purebilibili.core.ui.AppChromeSizeTokens
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.LocalAppThemeConfig
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.ContainerLevel
import com.android.purebilibili.core.ui.performance.LocalRuntimeVisualGuard
import com.android.purebilibili.core.ui.rememberDecorativeAnimationGate
import com.android.purebilibili.core.ui.skeleton.ContentSkeletonText
import com.android.purebilibili.core.ui.skeleton.rememberContentSkeletonBlockColor
import com.android.purebilibili.core.ui.skeleton.rememberSkeletonBreathingEnabled
import com.android.purebilibili.core.ui.skeleton.rememberSkeletonSweepState
import com.android.purebilibili.core.ui.skeleton.skeletonBackground
import com.android.purebilibili.core.ui.videoCardTitleMaxLines
import com.android.purebilibili.feature.home.HomeFeedCardLayout
import com.android.purebilibili.feature.home.components.cards.HorizontalVideoCardFrame
import com.android.purebilibili.feature.video.screen.phoneVideoDetailTabBarMinHeight
import com.android.purebilibili.feature.video.screen.resolveVideoContentTabBarDanmakuActionLayoutPolicy
import com.android.purebilibili.feature.video.screen.resolveVideoContentTabBarLayoutSpec
import com.android.purebilibili.feature.video.screen.resolveVideoContentTabBarStartPaddingDp
import com.android.purebilibili.feature.video.ui.section.VIDEO_DETAIL_BASE_ACTION_COUNT
import com.android.purebilibili.feature.video.ui.section.resolveVideoDetailActionButtonHorizontalPadding
import com.android.purebilibili.feature.video.ui.section.resolveVideoDetailActionRowItemSpacing
import com.android.purebilibili.feature.video.ui.section.shouldUseCompactUpInfoLayout

internal val LocalVideoDetailLoadingTitle = staticCompositionLocalOf { "" }
internal val LocalDetailSweepAllowed = compositionLocalOf { false }
private val LocalDetailSkeletonFill = compositionLocalOf<(() -> Color)?> { null }

/** 每个可见加载分栏只持有一条时间线，正文接管时底层占位恢复静态。 */
@Composable
internal fun VideoDetailSkeletonLayer(loading: Boolean, content: @Composable () -> Unit) {
    val gate = if (loading && LocalDetailSweepAllowed.current && rememberSkeletonBreathingEnabled() &&
        !LocalRuntimeVisualGuard.current.value.downgraded
    ) rememberDecorativeAnimationGate(respectComponentMotion = false) else null
    val fill = if (gate?.active == true) {
        rememberContentSkeletonBlockColor(
            rememberSkeletonSweepState(initialPosition = -1.5f, durationMillis = 1500),
        )
    } else null
    Box(Modifier.fillMaxSize().then(gate?.modifier ?: Modifier)) {
        CompositionLocalProvider(LocalDetailSkeletonFill provides fill, content = content)
    }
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

// 骨架方块
@Composable
fun SkeletonBox(
    modifier: Modifier = Modifier,
    height: Dp = 16.dp,
    cornerRadius: Dp = 8.dp
) {
    SkeletonBlock(
        modifier = modifier.height(height),
        shape = RoundedCornerShape(cornerRadius)
    )
}

// 圆形骨架 (头像)
@Composable
fun SkeletonCircle(size: Dp = 48.dp) {
    SkeletonBlock(modifier = Modifier.size(size), shape = CircleShape)
}

/**
 *  视频详情页内容骨架屏（不包含播放器区域）
 */
@Composable
fun VideoDetailSkeleton(
    showRelatedSkeleton: Boolean = true,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        VideoDetailTabBarSkeleton(height = phoneVideoDetailTabBarMinHeight)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
        ) {
            VideoDetailUpInfoSkeleton()
            VideoDetailTitleInfoSkeleton()
            VideoDetailActionButtonsSkeleton()
        }
=======
        VideoDetailTabBarSkeleton(tablet = false, showDanmakuActions = true)
        VideoDetailHeaderSkeleton(tablet = false)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
        VideoDetailTabBarSkeleton(tablet = false, showDanmakuActions = true)
        VideoDetailHeaderSkeleton(tablet = false)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        VideoDetailTabBarSkeleton(tablet = false, showDanmakuActions = true)
        VideoDetailHeaderSkeleton(tablet = false)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        VideoDetailTabBarSkeleton(tablet = false, showDanmakuActions = true)
        VideoDetailHeaderSkeleton(tablet = false)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        VideoDetailTabBarSkeleton(tablet = false, showDanmakuActions = true)
        VideoDetailHeaderSkeleton(tablet = false)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        VideoDetailTabBarSkeleton(tablet = false, showDanmakuActions = true)
        VideoDetailHeaderSkeleton(tablet = false)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        VideoDetailTabBarSkeleton(tablet = false, showDanmakuActions = true)
        VideoDetailHeaderSkeleton(tablet = false)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        if (showRelatedSkeleton) {
            repeat(RELATED_VIDEO_SKELETON_ROW_COUNT) {
                RelatedVideoGridRowSkeleton()
            }
        }
    }
}

/** Loading content follows the pane bounds when a foldable changes posture. */
@Composable
internal fun VideoDetailInfoPaneSkeleton(modifier: Modifier = Modifier) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    LazyColumn(modifier = modifier.fillMaxSize()) {
        item {
            VideoDetailUpInfoSkeleton()
            VideoDetailTitleInfoSkeleton()
            VideoDetailActionButtonsSkeleton()
        }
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
    LazyColumn(modifier = modifier.fillMaxSize(), userScrollEnabled = false) {
        item { VideoDetailHeaderSkeleton(tablet = true) }
    }
}

@Composable
private fun VideoDetailHeaderSkeleton(tablet: Boolean) {
    val md3 = LocalAppUiStyle.current == AppUiStyle.MATERIAL3
    val inset = if (md3) 16.dp else 12.dp
    Column(
        modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surface)
            .then(if (tablet) Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp) else Modifier),
        verticalArrangement = Arrangement.spacedBy(if (tablet) 12.dp else 4.dp),
    ) {
        VideoDetailUpInfoSkeleton(horizontalPadding = if (tablet) 0.dp else inset)
        VideoDetailTitleInfoSkeleton(horizontalPadding = inset, verticalPadding = if (md3) 4.dp else 3.dp)
        VideoDetailActionButtonsSkeleton()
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
    }
}

@Composable
internal fun VideoDetailSecondaryPaneSkeleton(
    showComments: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    modifier: Modifier = Modifier,
    showIntro: Boolean = false,
) {
    LazyColumn(modifier = modifier.fillMaxSize()) {
        item { VideoDetailTabBarSkeleton() }
        if (showIntro) {
            item {
                VideoDetailUpInfoSkeleton()
                VideoDetailTitleInfoSkeleton()
                VideoDetailActionButtonsSkeleton()
            }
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
    showDanmakuActions: Boolean,
    modifier: Modifier = Modifier,
    showIntro: Boolean = false,
    applyStatusBarPadding: Boolean = true,
) {
    val pane = if (applyStatusBarPadding) {
        modifier.windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top))
    } else modifier
    LazyColumn(modifier = pane.fillMaxSize(), userScrollEnabled = false) {
        item { VideoDetailTabBarSkeleton(tablet = true, showDanmakuActions = showDanmakuActions) }
        if (showIntro) {
            item { VideoDetailHeaderSkeleton(tablet = true) }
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
        } else items(
            count = if (showComments) 6 else RELATED_VIDEO_SKELETON_ROW_COUNT,
            key = { index -> if (showComments) "comment_skeleton_$index" else "related_skeleton_$index" },
            contentType = { if (showComments) "comment_skeleton" else "related_skeleton" },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        ) {
            if (showComments) {
                com.android.purebilibili.core.ui.skeleton.CommentListItemSkeleton()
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
        ) { index ->
            if (showComments) {
                com.android.purebilibili.core.ui.skeleton.CommentListItemSkeleton(
                    slotIndex = index,
                    blockColorProvider = LocalDetailSkeletonFill.current,
                )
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
            } else {
                RelatedVideoGridRowSkeleton()
            }
        }
    }
}

@Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
private fun VideoDetailTabBarSkeleton(height: Dp = 46.dp) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SkeletonBox(
            modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp),
            height = 36.dp,
            cornerRadius = 18.dp
        )
        SkeletonBox(
            modifier = Modifier.width(54.dp),
            height = 28.dp,
            cornerRadius = 14.dp
        )
        Spacer(modifier = Modifier.width(8.dp))
        SkeletonBox(
            modifier = Modifier.width(64.dp),
            height = 28.dp,
            cornerRadius = 14.dp
        )
        Spacer(modifier = Modifier.width(8.dp))
        SkeletonBox(
            modifier = Modifier.size(28.dp),
            height = 28.dp,
            cornerRadius = 14.dp
        )
    }
}

@Composable
private fun VideoDetailUpInfoSkeleton() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SkeletonCircle(size = 44.dp)
        Spacer(Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            SkeletonBox(modifier = Modifier.width(116.dp), height = 16.dp, cornerRadius = 8.dp)
            Spacer(modifier = Modifier.height(4.dp))
            SkeletonBox(modifier = Modifier.width(88.dp), height = 12.dp, cornerRadius = 6.dp)
        }
        SkeletonBox(modifier = Modifier.width(76.dp), height = 36.dp, cornerRadius = 18.dp)
    }
}

@Composable
private fun VideoDetailTitleInfoSkeleton() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            val loadingTitle = LocalVideoDetailLoadingTitle.current
            if (loadingTitle.isNotBlank()) {
                com.android.purebilibili.core.ui.components.AppText(
                    text = loadingTitle,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium,
                    color = AppContentColors.primaryText(),
                    maxLines = 2,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                )
            } else {
                SkeletonBox(
                    modifier = Modifier.weight(1f),
                    height = 18.dp,
                    cornerRadius = 9.dp
                )
            }
            Spacer(Modifier.width(8.dp))
            SkeletonBox(
                modifier = Modifier.size(20.dp),
                height = 20.dp,
                cornerRadius = 10.dp
            )
        }
        Spacer(Modifier.height(4.dp))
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
private fun VideoDetailTabBarSkeleton(tablet: Boolean, showDanmakuActions: Boolean) {
    val width = LocalConfiguration.current.screenWidthDp
    val context = LocalContext.current
    val layout = remember(width) { resolveVideoContentTabBarLayoutSpec(width) }
    val actions = remember(width, context) { resolveVideoContentTabBarDanmakuActionLayoutPolicy(width, context) }
    val start = if (tablet) 16.dp else resolveVideoContentTabBarStartPaddingDp(
        reusesLiquidGlassDock = LocalAppThemeConfig.current.liquidGlassEnabled,
        containerHorizontalPaddingDp = layout.containerHorizontalPaddingDp,
    ).dp
    val tabHeight = if (tablet) AppChromeSizeTokens.BottomBarMatchedSegmentedControlHeightDp.dp
        else layout.segmentedControlHeightDp.dp
    val vertical = if (tablet) 12.dp else 0.dp
    Row(
        modifier = Modifier.fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(start = start, end = if (tablet) 16.dp else layout.containerHorizontalPaddingDp.dp,
                top = vertical, bottom = vertical)
            .heightIn(min = if (tablet) tabHeight else phoneVideoDetailTabBarMinHeight),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SkeletonBox(Modifier.weight(1f), height = tabHeight, cornerRadius = tabHeight / 2)
        if (showDanmakuActions) {
            Spacer(Modifier.width(8.dp))
            val toggleWidth = if (tablet) actions.toggleButtonSizeDp.dp else 40.dp
            Row(Modifier.height(AppChromeSizeTokens.MinimumTouchTarget), verticalAlignment = Alignment.CenterVertically) {
                for (slot in listOf(40.dp, toggleWidth)) {
                    Box(Modifier.width(slot), contentAlignment = Alignment.Center) {
                        SkeletonCircle(actions.toggleIconSizeDp.dp)
                    }
                }
                Spacer(Modifier.width(actions.toggleTrailingPaddingDp.dp))
            }
        }
    }
}

@Composable
private fun VideoDetailUpInfoSkeleton(horizontalPadding: Dp) {
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val compact = shouldUseCompactUpInfoLayout(maxWidth.value.toInt())
        val avatar = if (compact) 32.dp else 35.dp
        Column(Modifier.fillMaxWidth().padding(horizontal = horizontalPadding, vertical = 4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                SkeletonCircle(size = avatar)
                Spacer(Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    SkeletonBox(modifier = Modifier.width(116.dp), height = 16.dp)
                    Spacer(modifier = Modifier.height(2.dp))
                    SkeletonBox(modifier = Modifier.width(88.dp), height = 12.dp)
                }
                if (!compact) SkeletonBox(Modifier.width(68.dp), height = 28.dp, cornerRadius = 14.dp)
            }
            if (compact) {
                Spacer(Modifier.height(4.dp))
                SkeletonBox(Modifier.padding(start = avatar + 10.dp).width(56.dp), height = 26.dp, cornerRadius = 13.dp)
            }
        }
    }
}

@Composable
private fun VideoDetailTitleInfoSkeleton(horizontalPadding: Dp, verticalPadding: Dp) {
    Column(Modifier.fillMaxWidth().padding(horizontal = horizontalPadding, vertical = verticalPadding)) {
        // 用入口标题测量真实换行，仅正文绘制文字，避免交接时叠出两份字形。
        val title = LocalVideoDetailLoadingTitle.current.ifBlank { stringResource(R.string.w10v_skeleton_title) }
        val color = videoSkeletonBlockColor()
        ContentSkeletonText(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
            colorProvider = remember(color) { { color } },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 2,
        )
        Spacer(Modifier.height(verticalPadding))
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
        Row(verticalAlignment = Alignment.CenterVertically) {
            SkeletonBox(modifier = Modifier.width(56.dp), height = 11.dp, cornerRadius = 6.dp)
            Spacer(Modifier.width(10.dp))
            SkeletonBox(modifier = Modifier.width(54.dp), height = 11.dp, cornerRadius = 6.dp)
            Spacer(Modifier.width(10.dp))
            SkeletonBox(modifier = Modifier.width(72.dp), height = 11.dp, cornerRadius = 6.dp)
            Spacer(Modifier.width(10.dp))
            SkeletonBox(modifier = Modifier.width(84.dp), height = 11.dp, cornerRadius = 6.dp)
        }
        Spacer(Modifier.height(6.dp))
        SkeletonBox(modifier = Modifier.width(104.dp), height = 24.dp, cornerRadius = 10.dp)
    }
}

@Composable
private fun VideoDetailActionButtonsSkeleton() {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(6) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 56.dp)
                    .padding(horizontal = 4.dp, vertical = 2.dp),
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
    val count = VIDEO_DETAIL_BASE_ACTION_COUNT
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(resolveVideoDetailActionRowItemSpacing(count)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(count) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .padding(horizontal = resolveVideoDetailActionButtonHorizontalPadding(count), vertical = 2.dp),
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
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                SkeletonBlock(modifier = Modifier.size(24.dp), shape = CircleShape)
                Spacer(modifier = Modifier.height(4.dp))
                SkeletonBox(modifier = Modifier.width(42.dp), height = 11.dp, cornerRadius = 6.dp)
            }
        }
    }
}

@Composable
private fun RelatedVideoGridRowSkeleton() {
    val cardLayout = rememberRelatedVideoCardLayout()
    RelatedVideoGridRowSkeleton(cardLayout = cardLayout)
}

/** Same viewport, cover ratio and horizontal/stacked frame as a real recommendation row. */
@Composable
internal fun RelatedVideoGridRowSkeleton(
    cardLayout: HomeFeedCardLayout,
    modifier: Modifier = Modifier,
    cardPresentation: RelatedVideoCardLayout? = null,
) {
    val rowModifier = modifier
        .fillMaxWidth()
        .clearAndSetSemantics { }
        .padding(horizontal = cardLayout.outerPaddingDp.dp)
    val row: @Composable (RelatedVideoCardLayout) -> Unit = { presentation ->
        val stacked = presentation == RelatedVideoCardLayout.STACKED
        RelatedVideoItemSkeleton(
            modifier = Modifier.fillMaxWidth().padding(vertical = if (stacked) 7.dp else 6.dp),
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            coverAspectRatio = cardLayout.coverAspectRatio.takeIf { stacked },
=======
            coverAspectRatio = cardLayout.coverAspectRatio,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            coverAspectRatio = cardLayout.coverAspectRatio,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            coverAspectRatio = cardLayout.coverAspectRatio,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            coverAspectRatio = cardLayout.coverAspectRatio,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            coverAspectRatio = cardLayout.coverAspectRatio,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            coverAspectRatio = cardLayout.coverAspectRatio,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            stacked = stacked,
        )
    }
    // 列表已经按栏宽解析卡片样式时，直接测量行内容。
    if (cardPresentation != null) {
        Box(modifier = rowModifier) { row(cardPresentation) }
    } else {
        BoxWithConstraints(modifier = rowModifier) {
            row(resolveRelatedVideoCardLayout(maxWidth.value.toInt()))
        }
    }
}

@Composable
@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
private fun RelatedVideoItemSkeleton(
    modifier: Modifier = Modifier,
    coverAspectRatio: Float?,
    stacked: Boolean = false,
) {
    val typography = com.android.purebilibili.feature.home.components.cards.horizontalVideoCardTypography()
    HorizontalVideoCardFrame(
        plainHorizontal = true,
        fillInfoHeight = true,
        coverAspectRatio = coverAspectRatio,
        stacked = stacked,
        trailingContent = { Spacer(Modifier.size(29.dp)) },
        modifier = modifier,
        coverContent = {
            SkeletonBlock(
                modifier = Modifier.fillMaxSize(),
                shape = androidx.compose.ui.graphics.RectangleShape,
            )
        },
        infoContent = {
            val title = stringResource(R.string.w10v_skeleton_title)
            val titleLines = if (stacked) 1 else minOf(2, videoCardTitleMaxLines())
            RelatedSkeletonText(
                text = if (titleLines == 1) title else "$title\n$title",
                style = typography.title,
                maxLines = titleLines,
                minLines = titleLines,
                modifier = Modifier.fillMaxWidth(),
            )
        },
        supportingContent = {
            Column(verticalArrangement = Arrangement.spacedBy(com.android.purebilibili.core.ui.AppSpacingTokens.ExtraSmall)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(com.android.purebilibili.core.ui.AppSpacingTokens.Small),
                ) {
                    RelatedSkeletonText("00-00", MaterialTheme.typography.labelMedium)
                    if (com.android.purebilibili.core.ui.LocalUpBadgeVisibility.current.showAvatars) {
                        SkeletonBlock(modifier = Modifier.size(16.dp), shape = CircleShape)
                    }
                    RelatedSkeletonText(stringResource(R.string.w10v_skeleton_up), MaterialTheme.typography.labelMedium, modifier = Modifier.weight(1f))
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    RelatedSkeletonText(stringResource(R.string.w10v_skeleton_stats), typography.statistic)
                    RelatedSkeletonText("▤ 0000", typography.statistic)
                }
            }
        },
    )
}

/** Measure text with the same typography/font scale as the loaded card. */
@Composable
private fun RelatedSkeletonText(
    text: String,
    style: androidx.compose.ui.text.TextStyle,
    modifier: Modifier = Modifier,
    maxLines: Int = 1,
    minLines: Int = 1,
) {
    val color = videoSkeletonBlockColor()
    com.android.purebilibili.core.ui.skeleton.ContentSkeletonText(
        text = text,
        style = style,
        colorProvider = remember(color) { { color } },
        modifier = modifier,
        maxLines = maxLines,
        minLines = minLines,
    )
}

@Composable
private fun SkeletonBlock(
    modifier: Modifier,
    shape: Shape = AppShapes.container(ContainerLevel.Chip)
) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    Box(modifier.background(videoSkeletonBlockColor(), shape))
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
    val fill = LocalDetailSkeletonFill.current
    Box(
        if (fill == null) modifier.background(videoSkeletonBlockColor(), shape)
        else modifier.skeletonBackground(fill, shape),
    )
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
}

@Composable
private fun videoSkeletonBlockColor(): Color {
    val isDarkTheme = MaterialTheme.colorScheme.background.luminance() < 0.5f
    return AppContentColors.primaryText().copy(alpha = if (isDarkTheme) 0.10f else 0.11f)
}
