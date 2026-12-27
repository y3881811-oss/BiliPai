// 文件路径: feature/dynamic/components/DynamicSidebar.kt
package com.android.purebilibili.feature.dynamic.components

import com.android.purebilibili.core.util.backgroundImagePreload

import com.android.purebilibili.core.ui.components.appActionWithFeedback

import com.android.purebilibili.core.ui.AppContentColors

import com.android.purebilibili.core.ui.AppChromeSizeTokens
import com.android.purebilibili.core.ui.AppSpacingTokens

import com.android.purebilibili.core.ui.AppSurfaceTokens
import com.android.purebilibili.core.ui.motion.AppMotionTokens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import com.android.purebilibili.core.ui.components.appActionClickable
import com.android.purebilibili.core.ui.components.appCombinedClickable
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.foundation.layout.*
import com.android.purebilibili.core.ui.components.AppLazyColumn as LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
//  Material Icons
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppTextButton
import androidx.compose.material3.MaterialTheme
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.components.AppDropdownMenu
import com.android.purebilibili.core.ui.components.AppDropdownMenuItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.android.purebilibili.core.ui.components.AppIconButton
import com.android.purebilibili.core.ui.components.LocalAppTopBarIconDecorationEnabled
import com.android.purebilibili.core.ui.components.LocalAppTopBarIconBackdrop
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import com.android.purebilibili.core.ui.components.LocalPageImageLoadingAllowed
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.purebilibili.core.ui.components.PageAwareAsyncImage
import dev.chrisbanes.haze.HazeState
import com.android.purebilibili.core.ui.blur.hazeSourceCompat
import com.android.purebilibili.core.ui.rememberAppBackIcon
import com.android.purebilibili.core.ui.rememberAppChevronDownIcon
import com.android.purebilibili.core.ui.rememberAppChevronUpIcon
import com.android.purebilibili.core.ui.rememberAppVisibilityOffIcon
import com.android.purebilibili.core.ui.rememberAppDynamicIcon
import com.android.purebilibili.feature.dynamic.isDynamicUpPanelAllShortcut
import com.android.purebilibili.core.ui.rememberAppVisibilityOnIcon
import com.android.purebilibili.core.ui.LocalGlobalWallpaperBackdropVisible
import com.android.purebilibili.core.ui.LocalAppThemeConfig
import com.android.purebilibili.core.ui.wallpaper.LocalGlobalWallpaperBackdropSource
import com.android.purebilibili.core.ui.wallpaper.sharedGlobalWallpaperBackground
import com.android.purebilibili.core.ui.resolveGlobalWallpaperProtectiveColor
import com.android.purebilibili.core.ui.blur.BlurStyles
import com.android.purebilibili.core.ui.blur.currentUnifiedBlurIntensity
import com.android.purebilibili.feature.dynamic.isDynamicUpPanelItemSelected
import com.android.purebilibili.feature.dynamic.isDynamicUpPanelShortcut
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.feature.dynamic.resolveDynamicUpPanelMenu
import com.android.purebilibili.feature.dynamic.rememberDynamicWallpaperColor
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.feature.dynamic.resolveDynamicUpPanelMenu
import com.android.purebilibili.feature.dynamic.rememberDynamicWallpaperColor
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.feature.dynamic.resolveDynamicUpPanelMenu
import com.android.purebilibili.feature.dynamic.rememberDynamicWallpaperColor
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.feature.dynamic.resolveDynamicUpPanelMenu
import com.android.purebilibili.feature.dynamic.rememberDynamicWallpaperColor
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.feature.dynamic.resolveDynamicUpPanelMenu
import com.android.purebilibili.feature.dynamic.rememberDynamicWallpaperColor
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.feature.dynamic.resolveDynamicUpPanelMenu
import com.android.purebilibili.feature.dynamic.rememberDynamicWallpaperColor
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.feature.dynamic.resolveDynamicSidebarWidth
import com.android.purebilibili.core.ui.blur.rememberRecoverableHazeState
import com.android.purebilibili.core.ui.blur.rememberChromeBackdropSource
import com.android.purebilibili.core.ui.blur.recoverableBlurEnabled
import com.android.purebilibili.feature.home.components.BiliPaiImmersiveTopBar
import com.android.purebilibili.feature.home.components.shouldUseBiliPaiProgressiveTopBlur
import com.android.purebilibili.core.ui.blur.unifiedBlur
import com.android.purebilibili.feature.dynamic.resolveDynamicSidebarDividerTopOffset
import com.android.purebilibili.feature.dynamic.resolveDynamicSidebarReturnHeaderHeightDp
import com.android.purebilibili.feature.dynamic.SidebarUser
import com.android.purebilibili.core.util.HapticType
import com.android.purebilibili.core.util.rememberHapticFeedback
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.gestures.ScrollScope
import androidx.compose.foundation.gestures.ScrollableDefaults
import androidx.compose.runtime.derivedStateOf
import com.android.purebilibili.feature.dynamic.prefetchDynamicSidebarNeighborAvatars
import com.android.purebilibili.feature.dynamic.resolveDynamicSidebarFlingDampingFactor
import com.android.purebilibili.feature.dynamic.resolveDynamicSidebarUserAvatarUrl
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.feature.dynamic.shouldAnimateSidebarItemCascade
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R

internal fun performDynamicSidebarUserAvatarClick(
    haptic: (HapticType) -> Unit,
    onClick: () -> Unit
) {
    haptic(HapticType.LIGHT)
    onClick()
}

internal fun resolveDynamicSidebarContainerColor(
    surfaceColor: Color,
    globalWallpaperVisible: Boolean
): Color {
    return if (globalWallpaperVisible) {
        resolveGlobalWallpaperProtectiveColor(
            baseColor = surfaceColor,
            lightAlpha = 0.74f,
            darkAlpha = 0.80f
        )
    } else {
        surfaceColor
    }
}

internal fun resolveDynamicSidebarReturnHeaderColor(
    surfaceColor: Color,
    backgroundAlpha: Float,
    globalWallpaperVisible: Boolean
): Color {
    val rawColor = surfaceColor.copy(alpha = backgroundAlpha)
    if (!globalWallpaperVisible) return rawColor
    val protectiveColor = resolveGlobalWallpaperProtectiveColor(
        baseColor = surfaceColor,
        lightAlpha = 0.74f,
        darkAlpha = 0.80f
    )
    return rawColor.copy(alpha = maxOf(rawColor.alpha, protectiveColor.alpha))
}

@Composable
internal fun rememberDynamicSidebarFlingBehavior(
    velocityMultiplier: Float = resolveDynamicSidebarFlingDampingFactor()
): FlingBehavior {
    val defaultFling = ScrollableDefaults.flingBehavior()
    return remember(defaultFling, velocityMultiplier) {
        DynamicSidebarDampedFlingBehavior(defaultFling, velocityMultiplier)
    }
}

internal class DynamicSidebarDampedFlingBehavior(
    private val baseFling: FlingBehavior,
    private val velocityMultiplier: Float
) : FlingBehavior {
    override suspend fun ScrollScope.performFling(initialVelocity: Float): Float {
        val dampedVelocity = initialVelocity * velocityMultiplier
        val leftoverDamped = with(baseFling) {
            performFling(dampedVelocity)
        }
        return if (velocityMultiplier > 0f) leftoverDamped / velocityMultiplier else 0f
    }
}

/**
 *  动态侧边栏 - 显示关注的UP主（支持展开/收起、在线状态）
 */
@Composable
fun DynamicSidebar(
    users: List<SidebarUser>,
    selectedUserId: Long?,
    selfUid: Long = 0L,
    isExpanded: Boolean,
    userListState: androidx.compose.foundation.lazy.LazyListState,
    showLiveUsers: Boolean?,
    onToggleLiveUsers: () -> Unit,
    onUserClick: (Long?) -> Unit,
    onLiveClick: (Long, String, String) -> Unit,
    showHiddenUsers: Boolean,
    hiddenCount: Int,
    uplistUpdateMids: Set<Long> = emptySet(),
    onToggleShowHidden: () -> Unit,
    onTogglePin: (Long) -> Unit,
    onToggleHidden: (Long) -> Unit,
    onToggleExpand: () -> Unit,
    topPadding: androidx.compose.ui.unit.Dp, // 新增：内部处理顶部间距
    onBackClick: () -> Unit, // 新增：返回按钮回调
    chromeBackdrop: top.yukonga.miuix.kmp.blur.Backdrop? = null,
    modifier: Modifier = Modifier
) {
    val animatedWidth by animateFloatAsState(
        targetValue = resolveDynamicSidebarWidth(isExpanded).value,
        label = "sidebarWidth"
    )

    // 模糊状态
    val sidebarHazeState = rememberRecoverableHazeState()

    // 读取模糊强度设置
    val blurIntensity = currentUnifiedBlurIntensity()
    val backgroundAlpha = BlurStyles.getBackgroundAlpha(blurIntensity)
    val returnHeaderHeight = resolveDynamicSidebarReturnHeaderHeightDp().dp
    val globalWallpaperVisible = LocalGlobalWallpaperBackdropVisible.current
    val themeConfig = LocalAppThemeConfig.current
    val glassWallpaperSidebar = themeConfig.liquidGlassEnabled && globalWallpaperVisible
    // 独立记录列表，顶部效果只读取它，不记录返回按钮，避免反馈采样。
    val progressiveRequested = themeConfig.progressiveTopBlurEnabled && !themeConfig.headerBlurEnabled
    val sidebarBackdropSource = if (
        themeConfig.liquidGlassEnabled ||
        shouldUseBiliPaiProgressiveTopBlur(progressiveRequested, hasBackdrop = true)
<<<<<<< HEAD
<<<<<<< HEAD
    ) rememberChromeBackdropSource() else null
    val sidebarBackdrop = sidebarBackdropSource?.takeIf { it.isReady }?.backdrop
=======
    ) rememberChromeBackdropSource(progressiveTopBlur = progressiveRequested) else null
    val sidebarBackdrop = sidebarBackdropSource?.takeIf { it.canDrawTopChrome }?.backdrop
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    ) rememberChromeBackdropSource(progressiveTopBlur = progressiveRequested) else null
    val sidebarBackdrop = sidebarBackdropSource?.takeIf { it.canDrawTopChrome }?.backdrop
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val headerBlurActive = themeConfig.headerBlurEnabled && !glassWallpaperSidebar &&
        recoverableBlurEnabled(sidebarHazeState)
    val wallpaperSource = LocalGlobalWallpaperBackdropSource.current
    val returnIconBackdrop = if (themeConfig.liquidGlassEnabled) {
        // Sample the sidebar list so avatars behind the back button remain visible
        // through its glass. The wallpaper source alone does not contain page content.
        sidebarBackdrop ?: wallpaperSource?.takeIf { it.isReady }?.backdrop ?: chromeBackdrop
    } else chromeBackdrop
    val sidebarContainerColor = resolveDynamicSidebarContainerColor(
        surfaceColor = AppSurfaceTokens.surface(),
        globalWallpaperVisible = globalWallpaperVisible
    )
    val returnHeaderColor = resolveDynamicSidebarReturnHeaderColor(
        surfaceColor = AppSurfaceTokens.surface(),
        backgroundAlpha = backgroundAlpha,
        globalWallpaperVisible = globalWallpaperVisible
    )
    val liveUsers = remember(users, selfUid) {
        users.filter { it.isLive && !isDynamicUpPanelShortcut(it.uid, selfUid) }
    }
    val shortcutUsers = remember(users, selfUid) {
        users.filter { isDynamicUpPanelShortcut(it.uid, selfUid) && !isDynamicUpPanelAllShortcut(it.uid) }
    }
    val restUsers = remember(users, selfUid) {
        users.filter { !it.isLive && !isDynamicUpPanelShortcut(it.uid, selfUid) }
    }
    val visibleUsers = remember(liveUsers, shortcutUsers, restUsers, showLiveUsers) {
        buildList {
            if (showLiveUsers == true) addAll(liveUsers)
            addAll(shortcutUsers)
            addAll(restUsers)
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var initialEntranceActive by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(400)
        initialEntranceActive = false
    }
    val hasScrolled by remember {
        derivedStateOf {
            userListState.firstVisibleItemIndex > 0 || userListState.firstVisibleItemScrollOffset > 0
        }
    }
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val flingBehavior = rememberDynamicSidebarFlingBehavior()

    val context = LocalContext.current
    val avatarDecodeSizePx = rememberDynamicUserAvatarDecodeSizePx()
    val pageImageLoadingAllowed = LocalPageImageLoadingAllowed.current
    // Observe scrolling inside the effect: scrolling does not recompose the whole sidebar.
    // Only one small decode runs at a time, and a new viewport or inactive page cancels it.
    LaunchedEffect(userListState, visibleUsers, context, avatarDecodeSizePx, pageImageLoadingAllowed) {
        if (!pageImageLoadingAllowed) return@LaunchedEffect
        val imageLoader = coil3.SingletonImageLoader.get(context)
        prefetchDynamicSidebarNeighborAvatars(
            users = visibleUsers,
            visibleUserIds = snapshotFlow {
                if (userListState.isScrollInProgress) emptyList() else {
                    userListState.layoutInfo.visibleItemsInfo.mapNotNull { item ->
                        (item.key as? String)?.removePrefix("sidebar_")?.toLongOrNull()
                    }
                }
            },
        ) { url ->
            com.android.purebilibili.core.util.AppImageLoadPriority.prefetch {
                imageLoader.execute(
                    buildDynamicUserAvatarRequest(context, url, avatarDecodeSizePx).newBuilder()
                        .backgroundImagePreload()
                        .build(),
                )
            }
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // 侧边栏容器 - Glassmorphism 升级版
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
    // 将底色和静态壁纸一并交给录制层，避免容器和列表重复叠色。
    val sidebarBackground = if (glassWallpaperSidebar) {
        val tint = rememberDynamicWallpaperColor(sidebar = true) ?: sidebarContainerColor
        val base = if (wallpaperSource != null) {
            Modifier.sharedGlobalWallpaperBackground(AppSurfaceTokens.surface())
        } else Modifier
        base.background(tint)
    } else Modifier.background(sidebarContainerColor)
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
        modifier = modifier
            .width(animatedWidth.dp)
            .fillMaxHeight()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            .clip(androidx.compose.ui.graphics.RectangleShape) // [修复] 直角
            // Glass GLOBAL mode replays the same full-window wallpaper as the feed. Keep
            // the native sidebar's protective fill and header blur when glass is disabled.
            .then(
                if (glassWallpaperSidebar) {
                    Modifier
                        .then(
                            if (wallpaperSource != null) {
                                Modifier.sharedGlobalWallpaperBackground(AppSurfaceTokens.surface())
                            } else {
                                // Animated wallpapers stay in the full-window root player.
                                // Reveal it directly rather than painting a separate panel.
                                Modifier
                            }
                        )
                        .background(AppSurfaceTokens.surface().copy(alpha = 0.12f))
                } else Modifier.background(sidebarContainerColor)
            )
=======
            .clip(androidx.compose.ui.graphics.RectangleShape)
            .then(if (sidebarBackdropSource == null) sidebarBackground else Modifier)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            .clip(androidx.compose.ui.graphics.RectangleShape)
            .then(if (sidebarBackdropSource == null) sidebarBackground else Modifier)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            .clip(androidx.compose.ui.graphics.RectangleShape)
            .then(if (sidebarBackdropSource == null) sidebarBackground else Modifier)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            .clip(androidx.compose.ui.graphics.RectangleShape)
            .then(if (sidebarBackdropSource == null) sidebarBackground else Modifier)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            .clip(androidx.compose.ui.graphics.RectangleShape)
            .then(if (sidebarBackdropSource == null) sidebarBackground else Modifier)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            .clip(androidx.compose.ui.graphics.RectangleShape)
            .then(if (sidebarBackdropSource == null) sidebarBackground else Modifier)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    ) {
        // 内容层 - 使用 Box 重新组织布局以支持模糊
        Box(modifier = Modifier.fillMaxSize()) {
            // 可滚动内容 - 作为模糊源
            LazyColumn(
                state = userListState,
                flingBehavior = flingBehavior,
                horizontalAlignment = Alignment.CenterHorizontally,
                contentPadding = PaddingValues(
                    top = topPadding + returnHeaderHeight, // 与右侧动态顶栏同高，保证视觉中线一致
                    bottom = AppSpacingTokens.Large
                ),
                modifier = Modifier
                    .fillMaxSize()
                    .then(sidebarBackdropSource?.modifier ?: Modifier)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    .then(
                        if (sidebarBackdropSource != null) {
                            // 将壁纸一起录入背景；玻璃关闭时仍使用原生侧栏底色。
                            if (glassWallpaperSidebar && wallpaperSource != null) {
                                Modifier.sharedGlobalWallpaperBackground(AppSurfaceTokens.surface())
                                    .background(AppSurfaceTokens.surface().copy(alpha = 0.12f))
                            } else Modifier.background(
                                if (glassWallpaperSidebar) Color.Transparent else sidebarContainerColor
                            )
                        } else Modifier
                    )
=======
                    .then(if (sidebarBackdropSource != null) sidebarBackground else Modifier)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    .then(if (sidebarBackdropSource != null) sidebarBackground else Modifier)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    .then(if (sidebarBackdropSource != null) sidebarBackground else Modifier)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    .then(if (sidebarBackdropSource != null) sidebarBackground else Modifier)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    .then(if (sidebarBackdropSource != null) sidebarBackground else Modifier)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    .then(if (sidebarBackdropSource != null) sidebarBackground else Modifier)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    .then(
                        if (glassWallpaperSidebar ||
                            !com.android.purebilibili.core.ui.blur.LocalChromeBackdropRecordingAllowed.current
                        ) Modifier
                        else Modifier.hazeSourceCompat(sidebarHazeState)
                    )
            ) {
                users.firstOrNull { isDynamicUpPanelAllShortcut(it.uid) }?.let { allUser ->
                    item(key = "all_dynamics") {
                        SidebarUserItem(
                            user = allUser,
                            selfUid = selfUid,
                            selectedUserId = selectedUserId,
                            isSelected = selectedUserId == null,
                            showLabel = isExpanded,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            allowManageMenu = false,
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
                            onClick = { onUserClick(allUser.uid) },
                            onLiveClick = onLiveClick,
                            onTogglePin = { onTogglePin(allUser.uid) },
                            onToggleHidden = { onToggleHidden(allUser.uid) }
                        )
                    }
                }
                // 隐藏用户切换按钮 (胶囊样式)
                if (hiddenCount > 0 || showHiddenUsers) {
                    item(key = "hidden_toggle") {
                        Box(
                            modifier = Modifier
                                .padding(bottom = AppSpacingTokens.Medium)
                                .size(AppChromeSizeTokens.MinimumTouchTarget)
                                .clip(CircleShape)
                                .appActionClickable { onToggleShowHidden() },
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(AppSpacingTokens.DoubleExtraLarge + AppSpacingTokens.Small)
                                    .clip(CircleShape)
                                    .background(
                                        if (showHiddenUsers) AppContentColors.accent().copy(alpha = 0.2f)
                                        else AppContentColors.primaryText().copy(alpha = 0.05f)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                AppIcon(
                                    imageVector = if (showHiddenUsers) rememberAppVisibilityOnIcon() else rememberAppVisibilityOffIcon(),
                                    contentDescription = stringResource(if (showHiddenUsers) R.string.w11_hide_hidden_users else R.string.w11_show_hidden_users),
                                    tint = if (showHiddenUsers) AppContentColors.accent() else AppContentColors.secondaryText(),
                                    modifier = Modifier.size(AppSpacingTokens.Large + AppSpacingTokens.ExtraSmall)
                                )
                            }
                        }
                    }
                }

                if (liveUsers.isNotEmpty() && showLiveUsers != null) {
                    item(key = "live_fold") {
                        AppTextButton(
                            onClick = onToggleLiveUsers,
                            modifier = Modifier.fillMaxWidth(),
                            contentPadding = PaddingValues(
                                horizontal = AppSpacingTokens.None,
                                vertical = AppSpacingTokens.ExtraSmall,
                            ),
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                AppText(
                                    text = "Live(${liveUsers.size})",
                                    modifier = Modifier.fillMaxWidth(),
                                    autoSize = TextAutoSize.StepBased(
                                        minFontSize = 8.sp,
                                        maxFontSize = MaterialTheme.typography.labelSmall.fontSize,
                                        stepSize = 0.5.sp,
                                    ),
                                    fontSize = MaterialTheme.typography.labelSmall.fontSize,
                                    fontWeight = FontWeight.SemiBold,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1,
                                    softWrap = false,
                                )
                                AppIcon(
                                    imageVector = if (showLiveUsers) rememberAppChevronUpIcon() else rememberAppChevronDownIcon(),
                                    contentDescription = stringResource(if (showLiveUsers) R.string.w11_collapse_live else R.string.w11_expand_live),
                                    modifier = Modifier.size(AppSpacingTokens.Medium)
                                )
                            }
                        }
                    }
                }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                itemsIndexed(visibleUsers, key = { _, u -> "sidebar_${u.uid}" }, contentType = { _, _ -> "sidebar_user" }) { index, user ->
                    val shouldAnimate = shouldAnimateSidebarItemCascade(
                        index = index,
                        hasScrolled = hasScrolled,
                        initialEntranceActive = initialEntranceActive
                    )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    // 挂 animateItem：Live 折叠展开/收起时头像淡入淡出，其余条目随位移过渡。
                    CascadeSidebarItem(
                        index = index,
                        enabled = shouldAnimate,
                        itemModifier = Modifier.animateItem(),
                        content = {
                            val isShortcut = isDynamicUpPanelShortcut(user.uid, selfUid)
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
                    CascadeSidebarItem(
                        index = index,
                        enabled = shouldAnimate,
                        content = {
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
                            SidebarUserItem(
                                user = user,
                                selfUid = selfUid,
                                selectedUserId = selectedUserId,
                                isSelected = isDynamicUpPanelItemSelected(selectedUserId, user.uid),
                                showLabel = isExpanded,
                                showUnreadBadge = user.uid in uplistUpdateMids,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                allowManageMenu = !isShortcut,
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
                                onClick = appActionWithFeedback { onUserClick(user.uid) },
                                onLiveClick = onLiveClick,
                                onTogglePin = { onTogglePin(user.uid) },
                                onToggleHidden = { onToggleHidden(user.uid) }
                            )
                        }
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                itemsIndexed(visibleUsers, key = { _, u -> "sidebar_${u.uid}" }, contentType = { _, _ -> "sidebar_user" }) { _, user ->
                    SidebarUserItem(
                        user = user,
                        selfUid = selfUid,
                        selectedUserId = selectedUserId,
                        isSelected = isDynamicUpPanelItemSelected(selectedUserId, user.uid),
                        showLabel = isExpanded,
                        showUnreadBadge = user.uid in uplistUpdateMids,
                        onClick = appActionWithFeedback { onUserClick(user.uid) },
                        onLiveClick = onLiveClick,
                        onTogglePin = { onTogglePin(user.uid) },
                        onToggleHidden = { onToggleHidden(user.uid) }
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    )
                }
            }

            // 与动态顶栏共用渐进模糊 / 纯色渐变设置，不改变原生按钮和区域尺寸。
            BiliPaiImmersiveTopBar(
                backdrop = sidebarBackdrop,
                enabled = progressiveRequested,
                headerBlurActive = headerBlurActive,
                liquidGlassActive = themeConfig.liquidGlassEnabled,
                fadeEnabled = themeConfig.progressiveTopFadeEnabled && !themeConfig.headerBlurEnabled,
                surfaceColor = AppSurfaceTokens.surface(),
                opaqueBackgroundFallback = false,
                iconSurfaceColor = if (glassWallpaperSidebar || progressiveRequested ||
                    (themeConfig.progressiveTopFadeEnabled && !themeConfig.headerBlurEnabled)
                ) Color.Transparent else returnHeaderColor,
                extendBelowBounds = false,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(topPadding + returnHeaderHeight)
                    .then(
                        if (headerBlurActive) Modifier.unifiedBlur(sidebarHazeState)
                        else Modifier
                    )
                    .background(
                        if (glassWallpaperSidebar || progressiveRequested ||
                            (themeConfig.progressiveTopFadeEnabled && !themeConfig.headerBlurEnabled)
                        ) Color.Transparent else returnHeaderColor
                    )
                    .align(Alignment.TopCenter)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(returnHeaderHeight)
                        .align(Alignment.BottomCenter),
                    contentAlignment = Alignment.Center
                ) {
                    CompositionLocalProvider(
                        LocalAppTopBarIconDecorationEnabled provides true,
                        LocalAppTopBarIconBackdrop provides returnIconBackdrop,
                    ) {
                        AppIconButton(onClick = onBackClick) {
                            AppIcon(
                                imageVector = rememberAppBackIcon(),
                                contentDescription = stringResource(R.string.w11_back),
                                tint = AppContentColors.primaryText(),
                                modifier = Modifier.size(AppSpacingTokens.ExtraLarge)
                            )
                        }
                    }
                }
            }
        }

        // 右侧边框线 - 极细
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = resolveDynamicSidebarDividerTopOffset(topPadding))
                .fillMaxHeight()
                .width(AppSpacingTokens.Micro / 4)
                .background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f))
        )
    }
}

/**
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
 *  [新增] 瀑布入场动画包装器
 * 仅在首次入场且未滑动时对前几个项目使用递增延迟，形成瀑布展开效果
 */
@Composable
private fun CascadeSidebarItem(
    index: Int,
    enabled: Boolean = true,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    itemModifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    if (!enabled) {
        Box(modifier = itemModifier) {
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
    content: @Composable () -> Unit
) {
    val animateEntrance = remember { enabled }
    if (!animateEntrance) {
        Box {
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
            content()
        }
        return
    }

    var visible by remember { mutableStateOf(false) }
    val delay = 30 * index  // 每个项目延迟 30ms

    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(delay.toLong())
        visible = true
    }

    val offsetYState = animateFloatAsState(
        targetValue = if (visible) 0f else 20f,
        animationSpec = AppMotionTokens.emphasizedSpec(),
        label = "cascadeOffsetY"
    )

    val alphaState = animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = AppMotionTokens.standardSpec(),
        label = "cascadeAlpha"
    )

    Box(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        modifier = itemModifier
            .graphicsLayer {
                translationY = offsetYState.value
                this.alpha = alphaState.value
            }
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
        modifier = Modifier.graphicsLayer {
            translationY = offsetYState.value
            this.alpha = alphaState.value
        }
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
    ) {
        content()
    }
}

/**
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
 *  侧边栏项目（文字图标）
 */
@Composable
fun SidebarItem(
    icon: String,
    label: String?,
    isSelected: Boolean,
    isLive: Boolean,
    onClick: () -> Unit
) {
    val nativeNavigation = com.android.purebilibili.core.ui.AppInteractionColors.nativeNavigation()
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .appActionClickable(onClick = onClick)
            .padding(vertical = AppSpacingTokens.Small)
    ) {
        Box(
            modifier = Modifier
                .size(AppSpacingTokens.DoubleExtraLarge + AppSpacingTokens.Small)
                .clip(CircleShape)
                .background(
                    if (isSelected) nativeNavigation?.selectedContainer ?: MaterialTheme.colorScheme.primaryContainer
                    else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                ),
            contentAlignment = Alignment.Center
        ) {
            AppText(
                text = icon,
                fontSize = MaterialTheme.typography.labelMedium.fontSize,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) nativeNavigation?.selectedContent ?: MaterialTheme.colorScheme.onPrimaryContainer else AppContentColors.secondaryText()
            )
        }

        if (label != null) {
            Spacer(modifier = Modifier.height(AppSpacingTokens.ExtraSmall))
            AppText(
                text = label,
                fontSize = MaterialTheme.typography.labelSmall.fontSize,
                // The label sits outside the selected icon container, so it uses the
                // accent role rather than the container's paired content role.
                color = if (isSelected) nativeNavigation?.selectedContent ?: AppContentColors.accent() else AppContentColors.secondaryText(),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
internal fun DynamicSelfAvatar(face: String, isSelected: Boolean) {
    val faceUrl = remember(face) { resolveDynamicSidebarUserAvatarUrl(face) }
    var avatarLoaded by remember(faceUrl) { mutableStateOf(false) }
    val request = rememberDynamicUserAvatarRequest(face)
    val meCd = stringResource(R.string.w11_me)
    Box(
        modifier = Modifier.fillMaxSize().semantics { contentDescription = meCd },
        contentAlignment = Alignment.Center
    ) {
        // 本地图标仅作加载/失败占位，资料刷新后以真实头像替换。
        if (!avatarLoaded) {
            AppIcon(
                imageVector = Icons.Outlined.Person,
                contentDescription = null,
                tint = if (isSelected) AppContentColors.accent() else AppContentColors.secondaryText(),
                modifier = Modifier.size(AppSpacingTokens.ExtraLarge)
            )
        }
        if (faceUrl.isNotEmpty()) {
            PageAwareAsyncImage(
                model = request,
                contentDescription = null,
                modifier = Modifier.fillMaxSize().clip(CircleShape),
                contentScale = ContentScale.Crop,
                onSuccess = { avatarLoaded = true },
                onError = { avatarLoaded = false }
            )
        }
    }
}

/**
 *  侧边栏用户项（头像 + 在线状态）
 */
@Composable
fun SidebarUserItem(
    user: SidebarUser,
    selfUid: Long,
    isSelected: Boolean,
    showLabel: Boolean,
    selectedUserId: Long? = null,
    showUnreadBadge: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    allowManageMenu: Boolean = true,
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
    onClick: () -> Unit,
    onLiveClick: (Long, String, String) -> Unit,
    onTogglePin: () -> Unit,
    onToggleHidden: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }
    val glassMenuAvailable = com.android.purebilibili.core.ui.components.appGlassMenuAvailable()
    val displayName = if (user.isHidden) stringResource(R.string.w11_user_hidden_suffix_fmt, user.name) else user.name
    val isAllShortcut = isDynamicUpPanelAllShortcut(user.uid)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val menu = resolveDynamicUpPanelMenu(user.uid, selfUid)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val menu = resolveDynamicUpPanelMenu(user.uid, selfUid)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val menu = resolveDynamicUpPanelMenu(user.uid, selfUid)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val menu = resolveDynamicUpPanelMenu(user.uid, selfUid)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val menu = resolveDynamicUpPanelMenu(user.uid, selfUid)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val menu = resolveDynamicUpPanelMenu(user.uid, selfUid)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val navigationColors = com.android.purebilibili.core.ui.AppInteractionColors.nativeNavigation()
    val accentColor = navigationColors?.selectedContent
        ?: AppContentColors.selectionAccent(LocalAppThemeConfig.current.liquidGlassEnabled)
    val haptic = rememberHapticFeedback(com.android.purebilibili.core.ui.AppHapticScene.NAVIGATION)
    val targetAlpha = com.android.purebilibili.feature.dynamic.resolveDynamicUpPanelItemAlpha(
        selectedUserId = selectedUserId,
        itemUid = user.uid,
        isLive = user.isLive,
        isHidden = user.isHidden,
    )
    val animatedAlpha by androidx.compose.animation.core.animateFloatAsState(
        targetValue = targetAlpha,
        label = "sidebarUserFocusAlpha",
    )

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    DynamicUserMenuAnchor(user, enabled = allowManageMenu, onOpen = { showMenu = true }) { avatarModifier, menuSource ->
=======
    DynamicUserMenuAnchor(user, enabled = menu.canHide, onOpen = { showMenu = true }) { avatarModifier, menuSource ->
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    DynamicUserMenuAnchor(user, enabled = menu.canHide, onOpen = { showMenu = true }) { avatarModifier, menuSource ->
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    DynamicUserMenuAnchor(user, enabled = menu.canHide, onOpen = { showMenu = true }) { avatarModifier, menuSource ->
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    DynamicUserMenuAnchor(user, enabled = menu.canHide, onOpen = { showMenu = true }) { avatarModifier, menuSource ->
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    DynamicUserMenuAnchor(user, enabled = menu.canHide, onOpen = { showMenu = true }) { avatarModifier, menuSource ->
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    DynamicUserMenuAnchor(user, enabled = menu.canHide, onOpen = { showMenu = true }) { avatarModifier, menuSource ->
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = AppSpacingTokens.ExtraSmall, horizontal = AppSpacingTokens.ExtraSmall)
                // 玻璃与原生侧栏共用局部选中提示；整项裁切仅约束按压反馈。
                .clip(RoundedCornerShape(12.dp))
                .appCombinedClickable(
                    onClick = appActionWithFeedback {
                        performDynamicSidebarUserAvatarClick(
                            haptic = haptic,
                            onClick = onClick
                        )
                    },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    onLongClick = if (glassMenuAvailable) null else ({ if (allowManageMenu) showMenu = true })
=======
                    onLongClick = if (glassMenuAvailable || !menu.canHide) null else ({ showMenu = true })
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    onLongClick = if (glassMenuAvailable || !menu.canHide) null else ({ showMenu = true })
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    onLongClick = if (glassMenuAvailable || !menu.canHide) null else ({ showMenu = true })
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    onLongClick = if (glassMenuAvailable || !menu.canHide) null else ({ showMenu = true })
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    onLongClick = if (glassMenuAvailable || !menu.canHide) null else ({ showMenu = true })
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    onLongClick = if (glassMenuAvailable || !menu.canHide) null else ({ showMenu = true })
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                )
                .padding(vertical = AppSpacingTokens.Small) // 内部间距
                .graphicsLayer { alpha = animatedAlpha }
        ) {
            DynamicUserAvatarWithLiveBadge(
                user = user,
                onLiveClick = onLiveClick,
                avatarModifier = avatarModifier,
                name = if (showLabel) {
                    {
                        AppText(
                            text = displayName,
                            fontSize = MaterialTheme.typography.labelSmall.fontSize,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            color = if (isSelected) accentColor else AppContentColors.secondaryText(),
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
                            color = when {
                                isSelected -> accentColor
                                LocalGlobalWallpaperBackdropVisible.current -> AppContentColors.primaryText()
                                else -> AppContentColors.secondaryText()
                            },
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
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = AppSpacingTokens.Micro)
                        )
                    }
                } else null,
            ) {
                // 头像
                Box(
                    modifier = Modifier
                        .size(AppSpacingTokens.DoubleExtraLarge + AppSpacingTokens.Medium)
                        .then(
                            when {
                                isAllShortcut && isSelected -> Modifier.background(
                                    navigationColors?.selectedContainer ?: accentColor.copy(alpha = 0.12f),
                                    CircleShape
                                )
                                isSelected -> Modifier.border(2.dp, accentColor, CircleShape)
                                user.isLive -> Modifier.border(1.5.dp, AppContentColors.accent(), CircleShape)
                                else -> Modifier.border(AppSpacingTokens.Micro / 2, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), CircleShape)
                            }
                        )
                        .padding(AppSpacingTokens.Micro),
                    contentAlignment = Alignment.Center
                ) {
                    if (isAllShortcut) {
                        AppIcon(
                            imageVector = rememberAppDynamicIcon(),
                            contentDescription = user.name,
                            tint = if (isSelected) accentColor else AppContentColors.secondaryText(),
                            modifier = Modifier.size(AppSpacingTokens.ExtraLarge)
                        )
                    } else if (selfUid > 0L && user.uid == selfUid) {
                        DynamicSelfAvatar(face = user.face, isSelected = isSelected)
                    } else {
                        PageAwareAsyncImage(
                            model = rememberDynamicUserAvatarRequest(user.face),
                            contentDescription = user.name,
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
                if (showUnreadBadge) {
                    DynamicUpUpdateRedDot(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        modifier = Modifier.align(Alignment.BottomStart)
=======
                        modifier = Modifier.align(Alignment.TopEnd)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        modifier = Modifier.align(Alignment.TopEnd)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        modifier = Modifier.align(Alignment.TopEnd)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        modifier = Modifier.align(Alignment.TopEnd)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        modifier = Modifier.align(Alignment.TopEnd)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        modifier = Modifier.align(Alignment.TopEnd)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    )
                }
            }
        }

        AppDropdownMenu(
            expanded = showMenu,
            onDismissRequest = { showMenu = false },
            glassSource = menuSource,
            modifier = if (com.android.purebilibili.core.ui.components.appGlassMenuAvailable()) Modifier
                else Modifier.background(MaterialTheme.colorScheme.surfaceContainer) // 自适应菜单背景
        ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            AppDropdownMenuItem(
                text = { AppText(stringResource(if (user.isPinned) R.string.w11_unpin else R.string.w11_pin), color = AppContentColors.primaryText()) },
                onClick = {
                    showMenu = false
                    onTogglePin()
                }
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
            if (menu.canPin) {
                AppDropdownMenuItem(
                    text = { AppText(stringResource(if (user.isPinned) R.string.w11_unpin else R.string.w11_pin), color = AppContentColors.primaryText()) },
                    onClick = {
                        showMenu = false
                        onTogglePin()
                    }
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
            AppDropdownMenuItem(
                text = { AppText(stringResource(if (user.isHidden) R.string.w11_unhide else R.string.w11_hide), color = AppContentColors.primaryText()) },
                onClick = {
                    showMenu = false
                    onToggleHidden()
                }
            )
        }
    }
}

private val DynamicUpUpdateDotColor = Color(0xFFFF3B30)

@Composable
internal fun DynamicUpUpdateRedDot(
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(10.dp)
            .clip(CircleShape)
            .background(DynamicUpUpdateDotColor)
            .border(1.5.dp, AppSurfaceTokens.surface(), CircleShape)
    )
}
