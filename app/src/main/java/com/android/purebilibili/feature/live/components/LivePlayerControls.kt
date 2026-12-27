package com.android.purebilibili.feature.live.components
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.feature.video.ui.overlay.BindTabletopDetailControls
import com.android.purebilibili.feature.video.ui.overlay.LocalTabletopDetailControls
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.feature.video.ui.overlay.BindTabletopDetailControls
import com.android.purebilibili.feature.video.ui.overlay.LocalTabletopDetailControls
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.feature.video.ui.overlay.BindTabletopDetailControls
import com.android.purebilibili.feature.video.ui.overlay.LocalTabletopDetailControls
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.feature.video.ui.overlay.BindTabletopDetailControls
import com.android.purebilibili.feature.video.ui.overlay.LocalTabletopDetailControls
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.feature.video.ui.overlay.BindTabletopDetailControls
import com.android.purebilibili.feature.video.ui.overlay.LocalTabletopDetailControls
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.feature.video.ui.overlay.BindTabletopDetailControls
import com.android.purebilibili.feature.video.ui.overlay.LocalTabletopDetailControls
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.ui.components.appElasticPress
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppText

import android.media.AudioManager
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import com.android.purebilibili.core.ui.components.appActionClickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import com.android.purebilibili.core.ui.components.appHorizontalScroll as horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.saveable.rememberSaveable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.Alignment
import com.android.purebilibili.feature.video.ui.gesture.detectEdgeSafeVerticalDragGestures
import com.android.purebilibili.feature.video.ui.gesture.detectPlayerTapGestures
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.purebilibili.core.ui.components.AppWindowAction
import com.android.purebilibili.core.ui.components.appGlassMenuSource
import com.android.purebilibili.core.ui.components.AppWindowActionMenu
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.PlayCircleOutline
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.outlined.PictureInPictureAlt
import com.android.purebilibili.core.ui.rememberAppBackIcon
import com.android.purebilibili.core.ui.rememberAppCommentIcon
import com.android.purebilibili.core.ui.rememberAppPlayerChromeProfile
import com.android.purebilibili.core.ui.rememberAppPlayIcon
import com.android.purebilibili.core.ui.rememberAppRefreshIcon
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.AppSpacingTokens
import com.android.purebilibili.core.ui.AppSurfaceTokens
import com.android.purebilibili.core.ui.ContainerLevel
import com.android.purebilibili.core.ui.LocalNavigationBackHandler
import com.android.purebilibili.core.ui.components.AppSurface
import com.android.purebilibili.feature.live.resolveLiveVisualSpec
import com.android.purebilibili.feature.live.LiveStatusPalette
import com.android.purebilibili.feature.live.LivePlayerGesturePolicy
import com.android.purebilibili.feature.live.shouldToggleLiveFullscreenForDrag
import com.android.purebilibili.feature.video.ui.gesture.GestureLevelKind
import com.android.purebilibili.feature.video.ui.gesture.GestureLevelOverlayHost
import com.android.purebilibili.feature.video.ui.section.FULLSCREEN_PLAYER_BOTTOM_GESTURE_EXCLUSION_DP
import com.android.purebilibili.feature.video.ui.section.FULLSCREEN_PLAYER_EDGE_GESTURE_EXCLUSION_DP
import com.android.purebilibili.feature.video.ui.section.INLINE_PLAYER_BOTTOM_GESTURE_EXCLUSION_DP
import com.android.purebilibili.feature.video.ui.section.INLINE_PLAYER_TOP_GESTURE_EXCLUSION_DP
import com.android.purebilibili.feature.video.ui.section.VideoGestureMode
import com.android.purebilibili.feature.video.ui.section.resolveVideoPlayerGestureVerticalExclusions
import com.android.purebilibili.feature.video.ui.section.shouldIgnoreVideoPlayerDragStart
import com.android.purebilibili.feature.video.ui.section.shouldIgnoreVideoPlayerHorizontalEdgeDragStart
import android.app.Activity
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.outlined.AspectRatio
import androidx.compose.material.icons.outlined.Block
import androidx.compose.material.icons.outlined.Fullscreen
import androidx.compose.material.icons.outlined.FullscreenExit
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Pause
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.LockOpen
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.SettingsInputComponent
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculateZoom
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateCentroidSize
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateCentroidSize
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateCentroidSize
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateCentroidSize
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateCentroidSize
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateCentroidSize
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.graphics.vector.ImageVector
import com.android.purebilibili.feature.live.rememberLiveChromePalette
import com.android.purebilibili.feature.live.resolveLivePlayerControlVisualSpec
import com.android.purebilibili.feature.video.ui.overlay.PlayerGlassIconButtonSize
import com.android.purebilibili.feature.video.ui.overlay.PlayerControlGlassDock
import com.android.purebilibili.feature.video.ui.overlay.PlayerControlsBackdropHost
import com.android.purebilibili.feature.video.ui.overlay.LocalPlayerControlGlassEnabled
import androidx.compose.foundation.shape.RoundedCornerShape
import com.android.purebilibili.core.ui.AppContentColors
import com.android.purebilibili.core.ui.components.AppIconButton
import com.android.purebilibili.feature.video.ui.components.NativeDanmakuToggleButton
import com.android.purebilibili.feature.video.ui.components.PiliPlusDanmakuSettingsIcon
import com.android.purebilibili.feature.video.ui.components.PiliPlusDanmakuSendIcon
import com.android.purebilibili.core.util.HapticType
import com.android.purebilibili.core.util.rememberHapticFeedback
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource

<<<<<<< HEAD
=======
private val LivePlayerTopScrimBrush = Brush.verticalGradient(
    listOf(Color.Black.copy(alpha = 0.6f), Color.Transparent)
)
private val LivePlayerBottomScrimBrush = Brush.verticalGradient(
    listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f))
)

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
@Composable
private fun LivePlayerIconButton(
    icon: ImageVector?,
    label: String,
    selected: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    stateDescription: String? = null,
    /** 点击振动档位；null 关闭（如调用方已自行触发更强的状态反馈）。 */
    hapticType: HapticType? = HapticType.LIGHT,
    hapticScene: com.android.purebilibili.core.ui.AppHapticScene = com.android.purebilibili.core.ui.AppHapticScene.CONTROLS,
    modifier: Modifier = Modifier,
    glassShape: androidx.compose.ui.graphics.Shape = CircleShape,
    iconContent: (@Composable (Color) -> Unit)? = null,
) {
    require(label.isNotBlank()) { "Live player icon button label must not be blank" }

    val playerChromeProfile = rememberAppPlayerChromeProfile()
    val visualSpec = remember(playerChromeProfile.tabPresentation) {
        resolveLiveVisualSpec(playerChromeProfile.tabPresentation)
    }
    val glass = LocalPlayerControlGlassEnabled.current
    val touchTargetSize = visualSpec.playerButtonTouchTargetDp.dp
    val visualSize = visualSpec.playerButtonVisualSizeDp.dp
    val haptic = rememberHapticFeedback(hapticScene)

    LivePlayerGlassDock(
        enabled = glass,
        shape = glassShape,
        modifier = modifier,
    ) {
        Box(
            modifier = Modifier
                .then(if (glass) Modifier.size(PlayerGlassIconButtonSize) else Modifier.size(touchTargetSize))
                .appElasticPress(enabled = enabled && !glass, visualSize = visualSize)
                .clickable(
                    enabled = enabled,
                    role = if (stateDescription == null) Role.Button else Role.Switch,
                    onClickLabel = label,
                    onClick = {
                        hapticType?.let(haptic)
                        onClick()
                    }
                )
                .semantics(mergeDescendants = true) {
                    contentDescription = label
                    if (stateDescription != null) {
                        this.selected = selected
                        this.stateDescription = stateDescription
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            AppSurface(
                shape = CircleShape,
                // 未开启仍是可用操作，保持图标对比度；状态由底衬与语义区分。
                color = if (enabled && stateDescription != null && selected) {
                    LiveStatusPalette.MediaContent.copy(alpha = 0.16f)
                } else Color.Transparent,
                modifier = Modifier
                    .size(visualSize)
                    .alpha(if (enabled) 1f else 0.38f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    val tint = LiveStatusPalette.MediaContent
                    if (iconContent != null) iconContent(tint) else AppIcon(
                        imageVector = requireNotNull(icon), contentDescription = null,
                        tint = tint, modifier = Modifier.size(18.dp),
                    )
                }
            }
        }
    }
}

/** 直播共用控制层：点击显隐、双击播放、亮度/音量、全屏、缩放、锁定与截图。 */

// 手势分区
private enum class LiveGestureZone {
    None,
    Brightness,
    Volume,
    FullscreenToggle
}
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
@Composable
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

@Immutable
data class LivePlayerSubtitle(
    val host: String = "",
    val watched: String = "",
    val duration: String = "",
    val rank: String = "",
) {
    val hasContent: Boolean get() = host.isNotBlank() || watched.isNotBlank() ||
        duration.isNotBlank() || rank.isNotBlank()
}

@Composable
@OptIn(ExperimentalLayoutApi::class)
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
fun LivePlayerControls(
    isPlaying: Boolean,
    isFullscreen: Boolean,
    showTopBar: Boolean = true,
    title: String,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    subtitle: String = "",
=======
    subtitleContent: @Composable () -> LivePlayerSubtitle = { LivePlayerSubtitle() },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    subtitleContent: @Composable () -> LivePlayerSubtitle = { LivePlayerSubtitle() },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    subtitleContent: @Composable () -> LivePlayerSubtitle = { LivePlayerSubtitle() },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    subtitleContent: @Composable () -> LivePlayerSubtitle = { LivePlayerSubtitle() },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    subtitleContent: @Composable () -> LivePlayerSubtitle = { LivePlayerSubtitle() },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    subtitleContent: @Composable () -> LivePlayerSubtitle = { LivePlayerSubtitle() },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    onPlayPause: () -> Unit,
    onToggleFullscreen: () -> Unit,
    onBack: () -> Unit,
    onOpenRank: () -> Unit = {},
    onShareRoom: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    // 新增：弹幕开关
    isDanmakuEnabled: Boolean = true,
    onToggleDanmaku: () -> Unit = {},
    onOpenDanmakuSettings: () -> Unit = {},
    danmakuSettingsSource: com.android.purebilibili.core.ui.components.AppGlassMenuSource? = null,
    danmakuSettingsVisible: Boolean = false,
    onOpenBlockSettings: () -> Unit = {},
    // [新增] 刷新
    onRefresh: () -> Unit = {},
    isAudioOnly: Boolean = false,
    switchingAudioOnly: Boolean = false,
    onToggleAudioOnly: () -> Unit = {},
    isBackgroundPlaybackEnabled: Boolean = true,
    onToggleBackgroundPlayback: () -> Unit = {},
    onOpenShutdownTimer: () -> Unit = {},
    onOpenPlayerInfo: () -> Unit = {},
    onOpenVolume: () -> Unit = {},
    onOpenPlaybackPreferences: () -> Unit = {},
    onOpenSend: () -> Unit = {},
    showInteractionToggle: Boolean = false,
    interactionWindowVisible: Boolean = false,
    interactionWindowSource: com.android.purebilibili.core.ui.components.AppGlassMenuSource? = null,
    onToggleInteractionWindow: () -> Unit = {},
    videoFitDesc: String = "",
    videoFitOptions: List<AppWindowAction> = emptyList(),
    currentQualityDesc: String = "",
    qualityOptions: List<AppWindowAction> = emptyList(),
    // [新增] 手动线路切换
    onSourceClick: () -> Unit = {},
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    videoScale: Float = 1f,
    onScale: (Float) -> Unit = {},
=======
    videoScale: () -> Float = { 1f },
    onScale: (Float) -> Unit = {},
    onPan: (androidx.compose.ui.geometry.Offset, androidx.compose.ui.unit.IntSize) -> Unit = { _, _ -> },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    videoScale: () -> Float = { 1f },
    onScale: (Float) -> Unit = {},
    onPan: (androidx.compose.ui.geometry.Offset, androidx.compose.ui.unit.IntSize) -> Unit = { _, _ -> },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    videoScale: () -> Float = { 1f },
    onScale: (Float) -> Unit = {},
    onPan: (androidx.compose.ui.geometry.Offset, androidx.compose.ui.unit.IntSize) -> Unit = { _, _ -> },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    videoScale: () -> Float = { 1f },
    onScale: (Float) -> Unit = {},
    onPan: (androidx.compose.ui.geometry.Offset, androidx.compose.ui.unit.IntSize) -> Unit = { _, _ -> },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    videoScale: () -> Float = { 1f },
    onScale: (Float) -> Unit = {},
    onPan: (androidx.compose.ui.geometry.Offset, androidx.compose.ui.unit.IntSize) -> Unit = { _, _ -> },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    videoScale: () -> Float = { 1f },
    onScale: (Float) -> Unit = {},
    onPan: (androidx.compose.ui.geometry.Offset, androidx.compose.ui.unit.IntSize) -> Unit = { _, _ -> },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    onResetScale: () -> Unit = {},
    showPipButton: Boolean = false,
    canEnterPip: Boolean = true,
    onEnterPip: () -> Unit = {},
    applyTopSystemBarPadding: Boolean = true,
    applyBottomSystemBarPadding: Boolean = true,
    bottomControlsBottomPadding: Dp = AppSpacingTokens.None,
    // [新增] 全屏锁屏：锁定后隐藏控制栏并禁用全部手势，仅保留解锁按钮
    showLockButton: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
=======
    externalLocked: Boolean? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    externalLocked: Boolean? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    onLockedChange: (Boolean) -> Unit = {},
    // [新增] 截图当前帧并保存到相册
    onCaptureScreenshot: () -> Unit = {},
    // [新增] 点赞连击
    gesturePolicy: LivePlayerGesturePolicy = LivePlayerGesturePolicy.Shared,
    fullscreenGestureReverse: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    slideVolumeBrightnessEnabled: Boolean = true,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    slideVolumeBrightnessEnabled: Boolean = true,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    slideVolumeBrightnessEnabled: Boolean = true,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    slideVolumeBrightnessEnabled: Boolean = true,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    slideVolumeBrightnessEnabled: Boolean = true,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    slideVolumeBrightnessEnabled: Boolean = true,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    captureDanmakuTap: (androidx.compose.ui.geometry.Offset) -> com.android.purebilibili.danmaku.engine.DanmakuClickCapture? = { null },
    onDanmakuInteractionEnabledChange: (Boolean) -> Unit = {},
    // 玻璃调用方显式开启，横竖屏共用材质；原生路径沿用既有尺寸和背景。
    glassEnabled: Boolean = false,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    onBackdropRequiredChange: (Boolean) -> Unit = {},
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
    onControlsVisibilityChange: (Boolean) -> Unit = {},
    onControlMenuChange: (Boolean) -> Unit = {},
    onBackdropRequiredChange: (Boolean) -> Unit = {},
    gestureGlassVisible: MutableState<Boolean>? = null,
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
    // 手势按请求意图判定方向，旋转尚未完成时重复上滑不会反向取消全屏。
    fullscreenRequested: Boolean = isFullscreen,
) {
    var controlsWindowOffset by remember { mutableStateOf(androidx.compose.ui.geometry.Offset.Zero) }
    val latestCaptureDanmakuTap by rememberUpdatedState(captureDanmakuTap)
    var isControlsVisible by remember { mutableStateOf(true) }
    var menuExpanded by remember { mutableStateOf(false) }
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
    DisposableEffect(menuExpanded, onControlMenuChange) {
        val open = menuExpanded
        if (open) onControlMenuChange(true)
        onDispose { if (open) onControlMenuChange(false) }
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
    // 全屏锁屏状态（仅 showLockButton 场景生效）
    var isLocked by rememberSaveable { mutableStateOf(false) }
    fun unlockControls() {
        isLocked = false
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    // 全屏锁屏状态（仅 showLockButton 场景生效）；解锁按钮与普通视频一致：锁定瞬间显示、2 秒自动隐藏，单击屏幕可再唤出。
    var isLocked by rememberSaveable { mutableStateOf(false) }
    var lockedUnlockButtonVisible by remember { mutableStateOf(false) }
    LaunchedEffect(externalLocked) {
        if (externalLocked != null && externalLocked != isLocked) {
            isLocked = externalLocked
            if (!externalLocked) {
                lockedUnlockButtonVisible = false
                isControlsVisible = true
            } else {
                lockedUnlockButtonVisible = true
            }
        }
    }
    LaunchedEffect(isLocked) {
        lockedUnlockButtonVisible = isLocked
    }
    fun unlockControls() {
        isLocked = false
        lockedUnlockButtonVisible = false
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        isControlsVisible = true
    }
    LocalNavigationBackHandler(enabled = isFullscreen && isLocked, onBackCompleted = ::unlockControls)
    val latestInteractionEnabledChange by rememberUpdatedState(onDanmakuInteractionEnabledChange)
    val latestLockedChange by rememberUpdatedState(onLockedChange)
    DisposableEffect(isLocked) {
        latestInteractionEnabledChange(!isLocked)
        latestLockedChange(isLocked)
        onDispose {
            latestInteractionEnabledChange(false)
            latestLockedChange(false)
        }
    }
    val palette = rememberLiveChromePalette()
    val controlVisualSpec = remember { resolveLivePlayerControlVisualSpec() }

    val autoHide = com.android.purebilibili.feature.video.ui.overlay.rememberPlayerControlsAutoHide(3_000L)
<<<<<<< HEAD
<<<<<<< HEAD
    // 自动隐藏控制器（锁定时保持隐藏）
=======
    // 自动隐藏控制器（锁定时由解锁按钮独立计时，读屏探索期间不自动隐藏）
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
    LaunchedEffect(isControlsVisible, isPlaying, isLocked, menuExpanded, danmakuSettingsVisible, autoHide.timeoutMillis) {
        val timeout = autoHide.timeoutMillis ?: return@LaunchedEffect
        if (isControlsVisible && !isLocked && isPlaying && !menuExpanded && !danmakuSettingsVisible) {
            kotlinx.coroutines.delay(timeout)
            if (autoHide.canHide()) isControlsVisible = false
        }
    }
<<<<<<< HEAD
=======
    LaunchedEffect(isLocked, lockedUnlockButtonVisible, autoHide.timeoutMillis) {
        if (!isLocked || !lockedUnlockButtonVisible) return@LaunchedEffect
        if (autoHide.timeoutMillis == null) return@LaunchedEffect
        kotlinx.coroutines.delay(2_000L)
        if (autoHide.canHide()) lockedUnlockButtonVisible = false
    }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b

    // 退出全屏时自动解锁，避免非全屏卡在锁定状态
    LaunchedEffect(isFullscreen) {
        if (!isFullscreen) {
            isLocked = false
            isControlsVisible = true
        }
    }
=======
    LiveControlsVisibilityEffects(
        autoHide, isControlsVisible, isPlaying, isLocked, menuExpanded, danmakuSettingsVisible,
        lockedUnlockButtonVisible, isFullscreen,
        onHideControls = { isControlsVisible = false },
        onHideUnlock = { lockedUnlockButtonVisible = false },
        onExitFullscreen = {
            isLocked = false
            isControlsVisible = true
        },
    )
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    // 手势调节状态
    var isGestureVisible by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val activity = context as? Activity
    val audioManager = remember { context.getSystemService(android.content.Context.AUDIO_SERVICE) as AudioManager }
    val backIcon = rememberAppBackIcon()
    val commentIcon = rememberAppCommentIcon()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val playIcon = rememberAppPlayIcon()
    val refreshIcon = rememberAppRefreshIcon()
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
    var gestureKind by remember { mutableStateOf(GestureLevelKind.Volume) }
    var gesturePercent by remember { mutableFloatStateOf(0f) }
    // 中部手势按当前全屏状态决定进入或退出。
    var gestureZone by remember { mutableStateOf(LiveGestureZone.None) }
    val latestPlayPause by rememberUpdatedState(onPlayPause)
    val latestToggleFullscreen by rememberUpdatedState(onToggleFullscreen)
    val latestFullscreen by rememberUpdatedState(fullscreenRequested)
    val latestFullscreenGestureReverse by rememberUpdatedState(fullscreenGestureReverse)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val latestOnScale by rememberUpdatedState(onScale)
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
    val latestSlideVolumeBrightnessEnabled by rememberUpdatedState(slideVolumeBrightnessEnabled)
    val latestOnScale by rememberUpdatedState(onScale)
    val latestOnPan by rememberUpdatedState(onPan)
    val latestScale by rememberUpdatedState(videoScale)
    val liveScope = rememberCoroutineScope()
    val liveGestureSensitivity by remember(context) {
        com.android.purebilibili.core.store.SettingsManager.getGestureSensitivity(context)
    }.collectAsStateWithLifecycle(initialValue = 1.0f)
    val liveSetSystemBrightnessEnabled by remember(context) {
        com.android.purebilibili.core.store.SettingsManager.getSetSystemBrightnessEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = false)
    val latestGestureSensitivity by rememberUpdatedState(liveGestureSensitivity)
    val latestSetSystemBrightnessEnabled by rememberUpdatedState(liveSetSystemBrightnessEnabled)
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
    // 锁定/解锁、双击播放与手势切全屏的状态切换反馈；按钮点击由 LivePlayerIconButton 统一触发。
    val stateHaptic = rememberHapticFeedback(com.android.purebilibili.core.ui.AppHapticScene.PLAYER_GESTURES)

    // 锁定时控制栏强制隐藏
    val effectiveControlsVisible = (isControlsVisible || interactionWindowVisible) && !isLocked
<<<<<<< HEAD
<<<<<<< HEAD
    // 将需求交给页面控制录制周期；锁定时解锁按钮仍消费玻璃背景。
    SideEffect {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        onControlsVisibilityChange(effectiveControlsVisible)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        onControlsVisibilityChange(effectiveControlsVisible)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        onControlsVisibilityChange(effectiveControlsVisible)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        onControlsVisibilityChange(effectiveControlsVisible)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
        onBackdropRequiredChange(effectiveControlsVisible || isLocked || isGestureVisible || menuExpanded || danmakuSettingsVisible)
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val latestEffectiveControlsVisible by rememberUpdatedState(effectiveControlsVisible)
    // 将需求交给页面控制录制周期；锁屏仅在解锁按钮可见期间录制玻璃背景，按钮自动隐藏后停录省电。
    SideEffect {
        onControlsVisibilityChange(effectiveControlsVisible)
        onBackdropRequiredChange(
            effectiveControlsVisible ||
                (isLocked && lockedUnlockButtonVisible) ||
                isGestureVisible ||
                menuExpanded ||
                danmakuSettingsVisible
        )
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    val glass = glassEnabled && com.android.purebilibili.core.ui.LocalAppThemeConfig.current.liquidGlassEnabled
    PlayerControlsBackdropHost(
        enabled = glass,
        modifier = modifier
            .then(autoHide.focusModifier)
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal))
            .onGloballyPositioned { controlsWindowOffset = it.positionInWindow() }
<<<<<<< HEAD
<<<<<<< HEAD
            // 锁定时移除全部手势（单击/双击/亮度/音量拖拽）
            .then(
                if (isLocked) {
                    Modifier
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            // 锁定时仅保留单击显隐解锁按钮，屏蔽双击/缩放/亮度音量等全部播放手势
            .then(
                if (isLocked) {
                    Modifier.pointerInput(Unit) {
                        detectPlayerTapGestures(
                            detectDoubleTap = false,
                            doubleTapSlopPx = android.view.ViewConfiguration.get(context).scaledDoubleTapSlop.toFloat(),
                            onTap = { lockedUnlockButtonVisible = !lockedUnlockButtonVisible },
                            onDoubleTap = {},
                        )
                    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                } else {
                    Modifier
                        .pointerInput(Unit) {
                            awaitEachGesture {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                awaitFirstDown(requireUnconsumed = false)
                                do {
                                    val event = awaitPointerEvent()
                                    if (event.changes.count { it.pressed } >= 2) {
                                        latestOnScale(event.calculateZoom())
                                        event.changes.forEach { it.consume() }
                                    }
                                } while (event.changes.any { it.pressed })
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
                                awaitFirstDown(
                                    requireUnconsumed = false,
                                    pass = androidx.compose.ui.input.pointer.PointerEventPass.Initial,
                                )
<<<<<<< HEAD
<<<<<<< HEAD
=======
                                var observedMultiTouch = false
                                var multiTouchEnded = false
                                var blockedByThreeOrMorePointers = false
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                                var observedMultiTouch = false
                                var multiTouchEnded = false
                                var blockedByThreeOrMorePointers = false
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                var transforming = false
                                var zoom = 1f
                                var pan = androidx.compose.ui.geometry.Offset.Zero
                                while (true) {
                                    val event = awaitPointerEvent(androidx.compose.ui.input.pointer.PointerEventPass.Initial)
                                    val count = event.changes.count { it.pressed }
<<<<<<< HEAD
<<<<<<< HEAD
                                    if (count == 0 || count > 2) break
                                    if (count != 2) {
                                        if (transforming) event.changes.forEach { it.consume() }
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                    if (count >= 3 && !transforming) {
                                        blockedByThreeOrMorePointers = true
                                        observedMultiTouch = false
                                        continue
                                    }
                                    if (blockedByThreeOrMorePointers) {
                                        if (count == 0) break
                                        continue
                                    }
                                    if (count == 2 || observedMultiTouch) {
                                        event.changes.forEach { it.consume() }
                                    }
                                    if (count == 0) break
                                    if (count != 2) {
                                        multiTouchEnded = observedMultiTouch
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                        zoom = 1f
                                        pan = androidx.compose.ui.geometry.Offset.Zero
                                        continue
                                    }
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                    if (multiTouchEnded) continue
                                    if (!observedMultiTouch) {
                                        observedMultiTouch = true
                                        isGestureVisible = false
                                        gestureZone = LiveGestureZone.None
                                        continue
                                    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                    zoom *= event.calculateZoom()
                                    pan += event.calculatePan()
                                    if (!transforming) {
                                        val distance = kotlin.math.abs(zoom - 1f) * event.calculateCentroidSize(useCurrent = false)
                                        val canPan = latestScale() > 1f && pan.getDistance() > viewConfiguration.touchSlop
                                        if (distance <= viewConfiguration.touchSlop && !canPan) continue
                                        transforming = true
                                        isGestureVisible = false
                                        gestureZone = LiveGestureZone.None
                                    }
<<<<<<< HEAD
<<<<<<< HEAD
                                    event.changes.forEach { it.consume() }
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                    if (zoom != 1f) latestOnScale(zoom)
                                    latestOnPan(pan, size)
                                    zoom = 1f
                                    pan = androidx.compose.ui.geometry.Offset.Zero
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
                        }
                        .pointerInput(gesturePolicy.doubleTapPlayback) {
                            detectPlayerTapGestures(
                                detectDoubleTap = gesturePolicy.doubleTapPlayback,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                doubleTapSlopPx = 100.dp.toPx(),
=======
                                doubleTapSlopPx = android.view.ViewConfiguration.get(context).scaledDoubleTapSlop.toFloat(),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                                doubleTapSlopPx = android.view.ViewConfiguration.get(context).scaledDoubleTapSlop.toFloat(),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                                doubleTapSlopPx = android.view.ViewConfiguration.get(context).scaledDoubleTapSlop.toFloat(),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                                doubleTapSlopPx = android.view.ViewConfiguration.get(context).scaledDoubleTapSlop.toFloat(),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                                doubleTapSlopPx = android.view.ViewConfiguration.get(context).scaledDoubleTapSlop.toFloat(),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                                doubleTapSlopPx = android.view.ViewConfiguration.get(context).scaledDoubleTapSlop.toFloat(),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                captureSingleTap = { latestCaptureDanmakuTap(it + controlsWindowOffset) },
                                onTap = { isControlsVisible = !isControlsVisible },
                                onDoubleTap = { if (gesturePolicy.doubleTapPlayback) {
                                    stateHaptic(HapticType.LIGHT)
                                    latestPlayPause()
                                } },
                            )
                        }
                        .pointerInput(gesturePolicy.centerDragFullscreen) {
                            // 使用 Float 累积变化量，解决"不跟手"问题
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            var volumeAccumulator = 0f
                            var brightnessAccumulator = 0f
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
                            var volumeFraction = 0f
                            var lastAppliedVolumeStep = -1
                            var brightnessAccumulator = 0f
                            var lastAppliedBrightness = -1f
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
                            var centerDragAccumulator = 0f
                            var centerDragResolved = false

                            var maxVolume = 0

                            detectEdgeSafeVerticalDragGestures(
                                shouldIgnoreStart = { downOffset ->
                                    // 直播间横竖屏/全屏复用同一组合节点，每次手势必须读取当前实时尺寸。
                                    val containerHeight = size.height.toFloat()
                                    val containerWidth = size.width.toFloat()
<<<<<<< HEAD
<<<<<<< HEAD
                                    val exclusions = resolveVideoPlayerGestureVerticalExclusions(
                                        containerHeightPx = containerHeight,
                                        isFullscreen = latestFullscreen,
                                        controlsVisible = false,
                                        requestedBottomControlsExclusionPx = 0f,
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                    val controlsShown = latestEffectiveControlsVisible
                                    val exclusions = resolveVideoPlayerGestureVerticalExclusions(
                                        containerHeightPx = containerHeight,
                                        isFullscreen = latestFullscreen,
                                        controlsVisible = controlsShown,
                                        requestedBottomControlsExclusionPx = if (controlsShown) 96.dp.toPx() else 0f,
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                        inlineTopExclusionPx = INLINE_PLAYER_TOP_GESTURE_EXCLUSION_DP.dp.toPx(),
                                        inlineBottomExclusionPx = INLINE_PLAYER_BOTTOM_GESTURE_EXCLUSION_DP.dp.toPx(),
                                        fullscreenEdgeExclusionPx = FULLSCREEN_PLAYER_EDGE_GESTURE_EXCLUSION_DP.dp.toPx(),
                                        fullscreenBottomExclusionPx = FULLSCREEN_PLAYER_BOTTOM_GESTURE_EXCLUSION_DP.dp.toPx(),
                                    )
                                    shouldIgnoreVideoPlayerDragStart(
                                        offsetY = downOffset.y,
                                        containerHeightPx = containerHeight,
                                        topGestureExclusionPx = exclusions.topPx,
                                        bottomGestureExclusionPx = exclusions.bottomPx,
                                    ) || shouldIgnoreVideoPlayerHorizontalEdgeDragStart(
                                        offsetX = downOffset.x,
                                        containerWidthPx = containerWidth,
                                        isFullscreen = latestFullscreen,
                                        edgeGestureExclusionPx = FULLSCREEN_PLAYER_EDGE_GESTURE_EXCLUSION_DP.dp.toPx(),
                                    )
                                },
                                onDragStart = { offset ->
                                    val containerWidth = size.width.toFloat()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                    // 三分区：左 1/3 亮度、右 1/3 音量、中间 1/3 上下滑切换全屏
                                    gestureZone = when {
                                        offset.x < containerWidth / 3f -> LiveGestureZone.Brightness
                                        offset.x > 2f * containerWidth / 3f -> LiveGestureZone.Volume
                                        gesturePolicy.centerDragFullscreen -> LiveGestureZone.FullscreenToggle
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
                                    val allowLevelGestures = latestSlideVolumeBrightnessEnabled
                                    // 三分区：左 1/3 亮度、右 1/3 音量、中间 1/3 上下滑切换全屏
                                    gestureZone = when {
                                        offset.x < containerWidth / 3f && allowLevelGestures -> LiveGestureZone.Brightness
                                        offset.x > 2f * containerWidth / 3f && allowLevelGestures -> LiveGestureZone.Volume
                                        offset.x in (containerWidth / 3f)..(2f * containerWidth / 3f) &&
                                            gesturePolicy.centerDragFullscreen -> LiveGestureZone.FullscreenToggle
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
                                        else -> LiveGestureZone.None
                                    }
                                    centerDragAccumulator = 0f
                                    centerDragResolved = false
                                    when (gestureZone) {
                                        LiveGestureZone.Brightness -> {
                                            // 左侧：亮度
                                            val windowAttr = activity?.window?.attributes?.screenBrightness ?: -1f
                                            brightnessAccumulator = if (windowAttr >= 0) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                                windowAttr
                                            } else {
<<<<<<< HEAD
                                                try {
                                                    val sysBrightness = android.provider.Settings.System.getInt(
                                                        context.contentResolver,
                                                        android.provider.Settings.System.SCREEN_BRIGHTNESS
                                                    )
                                                    sysBrightness / 255f
                                                } catch (e: Exception) {
                                                    0.5f
                                                }
=======
                                                com.android.purebilibili.core.util.SystemBrightnessController
                                                    .readSystemBrightnessFraction(context)
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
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
                                                windowAttr.coerceIn(0f, 1f)
                                            } else {
                                                com.android.purebilibili.core.util.SystemBrightnessController
                                                    .readSystemBrightnessFraction(context)
                                            }
                                            lastAppliedBrightness = brightnessAccumulator
                                            gestureKind = GestureLevelKind.Brightness
                                            gesturePercent = brightnessAccumulator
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
                                        LiveGestureZone.Volume -> {
                                            // 右侧：音量
                                            val currentVol = audioManager.getStreamVolume(AudioManager.STREAM_MUSIC)
                                            maxVolume = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                            volumeAccumulator = currentVol.toFloat()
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
                                            volumeFraction = if (maxVolume > 0) {
                                                (currentVol.toFloat() / maxVolume.toFloat()).coerceIn(0f, 1f)
                                            } else {
                                                0f
                                            }
                                            lastAppliedVolumeStep = currentVol
                                            gestureKind = GestureLevelKind.Volume
                                            gesturePercent = volumeFraction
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
                                        else -> {}
                                    }
                                    isGestureVisible = gestureZone == LiveGestureZone.Brightness ||
                                        gestureZone == LiveGestureZone.Volume
                                },
                                onDragEnd = {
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
                                    if (gestureZone == LiveGestureZone.Brightness && latestSetSystemBrightnessEnabled) {
                                        val finalBrightness = brightnessAccumulator.coerceIn(0f, 1f)
                                        liveScope.launch(kotlinx.coroutines.Dispatchers.IO) {
                                            com.android.purebilibili.core.util.SystemBrightnessController
                                                .writeSystemBrightnessFraction(context, finalBrightness)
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
                                    isGestureVisible = false
                                    gestureZone = LiveGestureZone.None
                                },
                                onDragCancel = {
                                    isGestureVisible = false
                                    gestureZone = LiveGestureZone.None
                                },
                                onVerticalDrag = { _, dragAmount ->
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                    // 灵敏度基于屏幕高度: 拖动全屏高度 = 100% 调整
                                    val sensitivity = size.height.toFloat().coerceAtLeast(1f)
                                    val delta = -dragAmount / sensitivity

                                    when (gestureZone) {
                                        LiveGestureZone.Brightness -> {
                                            // 调节亮度
                                            // 亮度范围 0.0 ~ 1.0 (增加拖动系数使调节稍快一点，比如 1.5 倍)
                                            val targetBrightness = (brightnessAccumulator + delta * 1.5f).coerceIn(0.01f, 1f)
                                            brightnessAccumulator = targetBrightness // 更新累积值以保持连续性

                                            val lp = activity?.window?.attributes
                                            lp?.screenBrightness = targetBrightness
                                            activity?.window?.attributes = lp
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
                                    val sensitivity = com.android.purebilibili.feature.video.ui.section
                                        .resolveVerticalLevelGestureHeightPx(
                                            containerHeightPx = size.height.toFloat(),
                                            minBaselinePx = 220.dp.toPx(),
                                        )

                                    when (gestureZone) {
                                        LiveGestureZone.Brightness -> {
                                            // 调节亮度（保持 0..1 连续丝滑并即时响应反向拖动）
                                            val targetBrightness = com.android.purebilibili.feature.video.ui.section
                                                .resolveIncrementalLevelGestureValue(
                                                    currentFraction = brightnessAccumulator,
                                                    dragDeltaY = dragAmount,
                                                    gestureHeightPx = sensitivity,
                                                    gestureSensitivity = latestGestureSensitivity,
                                                )
                                            brightnessAccumulator = targetBrightness
                                            if (com.android.purebilibili.feature.video.ui.section
                                                    .shouldApplyGestureBrightnessUpdate(targetBrightness, lastAppliedBrightness)
                                            ) {
                                                val lp = activity?.window?.attributes
                                                lp?.screenBrightness = targetBrightness
                                                activity?.window?.attributes = lp
                                                lastAppliedBrightness = targetBrightness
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

                                            gestureKind = GestureLevelKind.Brightness
                                            gesturePercent = targetBrightness
                                        }
                                        LiveGestureZone.Volume -> {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                                            // 调节音量 (maxVolume 比如 15)
                                            if (maxVolume > 0) {
                                                // 音量需要映射到 0~maxVolume
                                                val targetVolFloat = (volumeAccumulator + delta * maxVolume * 1.2f).coerceIn(0f, maxVolume.toFloat())
                                                volumeAccumulator = targetVolFloat

                                                val newVolInt = targetVolFloat.toInt()
                                                val currentVolInt = audioManager.getStreamVolume(AudioManager.STREAM_MUSIC)

                                                if (newVolInt != currentVolInt) {
                                                    audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, newVolInt, 0)
                                                    // 注意：不要在这里重置 volumeAccumulator，否则会丢失小数部分导致卡顿
                                                }

                                                val volumePercent = if (maxVolume > 0) {
                                                    newVolInt.toFloat() / maxVolume.toFloat()
                                                } else {
                                                    0f
                                                }
                                                gestureKind = GestureLevelKind.Volume
                                                gesturePercent = volumePercent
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
                                            // 调节音量（连续滑动标尺，仅在离散步进变化时写入 AudioManager）
                                            if (maxVolume > 0) {
                                                val targetFraction = com.android.purebilibili.feature.video.ui.section
                                                    .resolveIncrementalLevelGestureValue(
                                                        currentFraction = volumeFraction,
                                                        dragDeltaY = dragAmount,
                                                        gestureHeightPx = sensitivity,
                                                        gestureSensitivity = latestGestureSensitivity,
                                                    )
                                                volumeFraction = targetFraction

                                                val newVolInt = com.android.purebilibili.feature.video.ui.section
                                                    .resolveVolumeStreamStepFromContinuousFraction(
                                                        volumeFraction = targetFraction,
                                                        maxVolumeStep = maxVolume,
                                                    )
                                                if (newVolInt != lastAppliedVolumeStep) {
                                                    audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, newVolInt, 0)
                                                    lastAppliedVolumeStep = newVolInt
                                                }

                                                gestureKind = GestureLevelKind.Volume
                                                gesturePercent = targetFraction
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
                                        }
                                        LiveGestureZone.FullscreenToggle -> {
                                            centerDragAccumulator += dragAmount
                                            val threshold = com.android.purebilibili.feature.video.ui.section.SwipeToFullscreenDragThresholdDp.toPx()
                                            if (!centerDragResolved && kotlin.math.abs(centerDragAccumulator) > threshold) {
                                                centerDragResolved = true
                                                if (shouldToggleLiveFullscreenForDrag(
                                                        dragY = centerDragAccumulator,
                                                        threshold = threshold,
                                                        isFullscreen = latestFullscreen,
                                                        reverse = latestFullscreenGestureReverse,
                                                    )
                                                ) {
                                                    stateHaptic(HapticType.MEDIUM)
                                                    latestToggleFullscreen()
                                                }
                                            }
                                        }
                                        LiveGestureZone.None -> {}
                                    }
                                }
                            )
                        }
                }
            )
    ) {
        // 亮度、音量与普通视频共用同一反馈入口；全屏使用完整玻璃轨道，内嵌播放使用紧凑尺寸。
        GestureLevelOverlayHost(
            visible = isGestureVisible,
            compact = if (glass) !isFullscreen else true,
            mode = if (gestureKind == GestureLevelKind.Brightness) {
                VideoGestureMode.Brightness
            } else {
                VideoGestureMode.Volume
            },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            percent = gesturePercent,
            glassBackdrop = com.android.purebilibili.feature.video.ui.overlay.LocalPlayerPageBackdrop.current
                .takeIf { glass },
            glassEnabled = glass,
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
            percentProvider = { gesturePercent },
            glassBackdrop = com.android.purebilibili.feature.video.ui.overlay.LocalPlayerPageBackdrop.current
                .takeIf { glass },
            glassEnabled = glass,
            gestureGlassVisible = gestureGlassVisible,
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
            // 44dp 提示与顶部 34dp 玻璃按钮共用中心线（顶部间距 13dp）。
            glassTopInset = if (isFullscreen) 8.dp else 16.dp,
            glassApplyTopSystemInsets = applyTopSystemBarPadding,
            glassTopSystemInsets = WindowInsets.statusBars,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            glassContentColorOverride = Color.White,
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
        )

        // 横竖屏共用按钮顺序；短窗口仅把放不下的文字工具收进同一菜单。
        AnimatedVisibility(
            visible = showTopBar && effectiveControlsVisible,
            enter = fadeIn(), exit = fadeOut(),
            modifier = Modifier.align(Alignment.TopCenter),
        ) {
            BoxWithConstraints {
                val fontScale = androidx.compose.ui.platform.LocalDensity.current.fontScale
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                val compactTop = maxWidth < (600 * fontScale).dp
=======
                val subtitle = if (isFullscreen) subtitleContent() else LivePlayerSubtitle()
                val compactTop = maxWidth < (600 * fontScale.coerceAtLeast(1f)).dp
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                val subtitle = if (isFullscreen) subtitleContent() else LivePlayerSubtitle()
                val compactTop = maxWidth < (600 * fontScale.coerceAtLeast(1f)).dp
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                val subtitle = if (isFullscreen) subtitleContent() else LivePlayerSubtitle()
                val compactTop = maxWidth < (600 * fontScale.coerceAtLeast(1f)).dp
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                val subtitle = if (isFullscreen) subtitleContent() else LivePlayerSubtitle()
                val compactTop = maxWidth < (600 * fontScale.coerceAtLeast(1f)).dp
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                val subtitle = if (isFullscreen) subtitleContent() else LivePlayerSubtitle()
                val compactTop = maxWidth < (600 * fontScale.coerceAtLeast(1f)).dp
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                val subtitle = if (isFullscreen) subtitleContent() else LivePlayerSubtitle()
                val compactTop = maxWidth < (600 * fontScale.coerceAtLeast(1f)).dp
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                val showShareButton = maxWidth >= (720 * fontScale).dp
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
<<<<<<< HEAD
                        .then(if (!glass) Modifier.background(Brush.verticalGradient(listOf(Color.Black.copy(alpha = 0.6f), Color.Transparent))) else Modifier)
=======
                        .then(if (!glass) Modifier.background(LivePlayerTopScrimBrush) else Modifier)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        .then(if (applyTopSystemBarPadding) Modifier.statusBarsPadding() else Modifier)
                        .padding(horizontal = 14.dp, vertical = 13.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(if (glass) 6.dp else 0.dp),
                ) {
                    if (isFullscreen) LivePlayerIconButton(backIcon, stringResource(R.string.w12_back), false, true, onBack, glassShape = CircleShape)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    Column(Modifier.weight(1f).padding(end = 10.dp)) {
                        AppText(title, color = Color.White, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        if (isFullscreen && subtitle.isNotBlank()) {
                            AppText(subtitle, color = Color.White, style = MaterialTheme.typography.bodySmall, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.appActionClickable(onClick = onOpenRank))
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
                    Column(
                        Modifier.weight(1f).padding(end = 10.dp).then(
                            if (isFullscreen && subtitle.hasContent) Modifier.appActionClickable(onClick = onOpenRank).heightIn(min = 48.dp)
                            else Modifier
                        ),
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            AppText(
                                title,
                                modifier = Modifier.weight(1f, fill = false),
                                color = Color.White,
                                style = MaterialTheme.typography.titleSmall,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            if (isFullscreen && subtitle.rank.isNotBlank()) {
                                AppText(
                                    subtitle.rank,
                                    color = Color.White.copy(alpha = 0.85f),
                                    style = MaterialTheme.typography.bodySmall,
                                    maxLines = 1,
                                    softWrap = false,
                                )
                            }
                        }
                        if (isFullscreen && subtitle.hasContent) {
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(2.dp),
                            ) {
                                if (subtitle.host.isNotBlank()) {
                                    AppText(
                                        subtitle.host,
                                        color = Color.White,
                                        style = MaterialTheme.typography.bodySmall,
                                    )
                                }
                                if (subtitle.watched.isNotBlank()) {
<<<<<<< HEAD
<<<<<<< HEAD
                                    AppText(
                                        subtitle.watched,
                                        color = Color.White,
                                        style = MaterialTheme.typography.bodySmall,
                                        maxLines = 1,
                                        softWrap = false,
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                    com.android.purebilibili.core.ui.components.AppAnimatedCounterText(
                                        text = subtitle.watched,
                                        color = Color.White,
                                        style = MaterialTheme.typography.bodySmall,
                                        identity = subtitle.host.ifBlank { "live_watched" },
                                        tabularFigures = true,
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                    )
                                }
                                if (subtitle.duration.isNotBlank()) {
                                    AppText(
                                        subtitle.duration,
                                        color = Color.White,
                                        style = MaterialTheme.typography.bodySmall,
                                        maxLines = 1,
                                        softWrap = false,
                                        overflow = TextOverflow.Ellipsis,
                                    )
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
                    }
                    if (isFullscreen && !compactTop) {
                        LivePlayerStatus(Modifier.padding(end = 10.dp))
                        LivePlayerIconButton(
                            null, stringResource(R.string.w12_live_ctrl_send_dm), false, true, onOpenSend,
                            iconContent = { tint -> PiliPlusDanmakuSendIcon(tint = tint, size = 22.dp) },
                        )
                    }
                    if (showInteractionToggle) LivePlayerIconButton(
                        Icons.Outlined.ChatBubbleOutline, stringResource(R.string.w12_live_ctrl_interact_win), interactionWindowVisible, true,
                        onToggleInteractionWindow, stateDescription = stringResource(if (interactionWindowVisible) R.string.w12_live_state_open else R.string.w12_live_state_closed),
                        modifier = if (glass && interactionWindowSource != null) {
                            Modifier.appGlassMenuSource(interactionWindowSource, onToggleInteractionWindow)
                        } else Modifier,
                    )
                    if (!compactTop && showPipButton) LivePlayerIconButton(
                        Icons.Outlined.PictureInPictureAlt, stringResource(R.string.w12_live_ctrl_pip), false, canEnterPip, onEnterPip,
                        stateDescription = if (isAudioOnly) stringResource(R.string.w12_live_ctrl_restore_video_first) else null,
                        glassShape = CircleShape,
                    )
                    if (!compactTop) LivePlayerIconButton(
                        Icons.Outlined.MusicNote, stringResource(if (isAudioOnly) R.string.w12_live_ctrl_restore_video else R.string.w12_live_ctrl_audio_only),
                        isAudioOnly, !switchingAudioOnly, onToggleAudioOnly,
                        if (switchingAudioOnly) stringResource(R.string.w12_live_ctrl_switching) else null,
                        glassShape = CircleShape,
                    )
                    if (!compactTop) LivePlayerIconButton(Icons.Outlined.PlayCircleOutline, stringResource(R.string.w12_live_ctrl_bg_play), isBackgroundPlaybackEnabled, true, onToggleBackgroundPlayback, stringResource(if (isBackgroundPlaybackEnabled) R.string.w12_live_state_enabled else R.string.w12_live_state_closed), glassShape = CircleShape)
                    if (!compactTop) LivePlayerIconButton(Icons.Outlined.Timer, stringResource(R.string.w12_live_ctrl_sleep_timer), false, true, onOpenShutdownTimer, glassShape = CircleShape)
                    if (showShareButton && onShareRoom != null) {
                        LivePlayerIconButton(Icons.Outlined.Share, stringResource(R.string.w12_live_ctrl_share_room), false, true, onShareRoom)
                    }
                    val menuSendDm = stringResource(R.string.w12_live_ctrl_send_dm)
                    val menuPip = stringResource(R.string.w12_live_ctrl_pip)
                    val menuRestoreVideoFirst = stringResource(R.string.w12_live_ctrl_restore_video_first)
                    val menuAudioToggleLabel = stringResource(if (switchingAudioOnly) R.string.w12_live_ctrl_switching_ellipsis else if (isAudioOnly) R.string.w12_live_ctrl_restore_video else R.string.w12_live_ctrl_audio_only)
                    val menuBgPlayLabel = stringResource(if (isBackgroundPlaybackEnabled) R.string.w12_live_ctrl_disable_bg_play else R.string.w12_live_ctrl_enable_bg_play)
                    val menuSleepTimer = stringResource(R.string.w12_live_ctrl_sleep_timer)
                    val menuShareRoom = stringResource(R.string.w12_live_ctrl_share_room)
                    val menuSwitchSource = stringResource(R.string.w12_live_ctrl_switch_source)
                    val menuPlayerInfo = stringResource(R.string.w12_live_ctrl_player_info)
                    val menuPlayerVolume = stringResource(R.string.w12_live_ctrl_player_volume)
                    val menuPlaybackPrefs = stringResource(R.string.w12_live_ctrl_playback_settings)
                    LivePlayerActionMenu(
                        compact = true,
                        glassShape = CircleShape,
                        onExpandedChange = { menuExpanded = it },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        anchorModifier = if (glass) Modifier.size(PlayerGlassIconButtonSize) else Modifier.size(30.dp),
=======
                        anchorModifier = if (glass) Modifier.size(PlayerGlassIconButtonSize) else Modifier.size(48.dp),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        anchorModifier = if (glass) Modifier.size(PlayerGlassIconButtonSize) else Modifier.size(48.dp),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        anchorModifier = if (glass) Modifier.size(PlayerGlassIconButtonSize) else Modifier.size(48.dp),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        anchorModifier = if (glass) Modifier.size(PlayerGlassIconButtonSize) else Modifier.size(48.dp),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        anchorModifier = if (glass) Modifier.size(PlayerGlassIconButtonSize) else Modifier.size(48.dp),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        anchorModifier = if (glass) Modifier.size(PlayerGlassIconButtonSize) else Modifier.size(48.dp),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        groups = listOf(buildList {
                            if (compactTop) {
                                if (isFullscreen) add(AppWindowAction(menuSendDm, onClick = onOpenSend))
                                if (showPipButton) add(AppWindowAction(
                                    label = menuPip,
                                    onClick = onEnterPip,
                                    enabled = canEnterPip,
                                    summary = if (isAudioOnly) menuRestoreVideoFirst else null,
                                ))
                                add(AppWindowAction(
                                    label = menuAudioToggleLabel,
                                    onClick = onToggleAudioOnly,
                                    enabled = !switchingAudioOnly,
                                ))
                                add(AppWindowAction(menuBgPlayLabel, onClick = onToggleBackgroundPlayback))
                                add(AppWindowAction(menuSleepTimer, onClick = onOpenShutdownTimer))
                            }
                            if (!showShareButton && onShareRoom != null) {
                                add(AppWindowAction(menuShareRoom, onClick = onShareRoom))
                            }
                            add(AppWindowAction(menuSwitchSource, onClick = onSourceClick))
                            add(AppWindowAction(menuPlayerInfo, onClick = onOpenPlayerInfo))
                            add(AppWindowAction(menuPlayerVolume, onClick = onOpenVolume))
                            add(AppWindowAction(menuPlaybackPrefs, onClick = onOpenPlaybackPreferences))
                        }),
                    ) { AppIcon(Icons.Outlined.Settings, stringResource(R.string.w12_live_ctrl_playback_settings), tint = Color.White, modifier = Modifier.size(18.dp)) }
                }
            }
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        AnimatedVisibility(
            visible = effectiveControlsVisible,
            enter = fadeIn(), exit = fadeOut(),
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = bottomControlsBottomPadding),
        ) {
            BoxWithConstraints {
                val fontScale = androidx.compose.ui.platform.LocalDensity.current.fontScale
                val compact = maxWidth < ((if (glass) 520 else 360) * fontScale).dp
                val twoRows = isFullscreen && compact
                val collapseTools = !twoRows && glass && maxWidth < (400 * fontScale).dp
                val collapseRefresh = !twoRows && glass && maxWidth < (320 * fontScale).dp
                val buttonSpacing = if (glass) 6.dp else 0.dp
                val bottomBarModifier = Modifier
                    .fillMaxWidth()
                    .then(if (!glass) Modifier.background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f)))) else Modifier)
                    .then(if (applyBottomSystemBarPadding) Modifier.navigationBarsPadding() else Modifier)
                    .padding(horizontal = 14.dp, vertical = 13.dp)
                val playbackButtons: @Composable () -> Unit = {
                    LivePlayerIconButton(if (isPlaying) Icons.Outlined.Pause else playIcon, stringResource(if (isPlaying) R.string.w12_live_ctrl_pause else R.string.w12_live_ctrl_play), false, true, onPlayPause)
                    if (!collapseRefresh) LivePlayerIconButton(refreshIcon, stringResource(R.string.w12_refresh), false, true, onRefresh)
                }
                val danmakuButtons: @Composable () -> Unit = {
                    if (!collapseTools) LivePlayerIconButton(Icons.Outlined.Block, stringResource(R.string.w12_live_ctrl_block), false, true, onOpenBlockSettings)
                    LivePlayerDanmakuControls(
                        enabled = isDanmakuEnabled,
                        showSettings = isFullscreen || !collapseTools,
                        onToggle = onToggleDanmaku,
                        onOpenSettings = onOpenDanmakuSettings,
                        source = danmakuSettingsSource,
                    )
                }
                val fullscreenButton: @Composable () -> Unit = {
                    LivePlayerIconButton(
                        if (isFullscreen) Icons.Outlined.FullscreenExit else Icons.Outlined.Fullscreen,
                        stringResource(if (isFullscreen) R.string.w12_live_ctrl_exit_fullscreen else R.string.w12_live_ctrl_fullscreen),
                        false, true, onToggleFullscreen,
                    )
                }
                val pictureMenus: @Composable () -> Unit = {
                    val anchorSize = Modifier.height(if (glass) 34.dp else 30.dp).widthIn(min = 50.dp, max = 90.dp)
                    val aspectRatioCd = stringResource(R.string.w12_live_ctrl_aspect_ratio)
                    LivePlayerActionMenu(
                        compact = true,
                        onExpandedChange = { menuExpanded = it },
                        anchorModifier = anchorSize.semantics { contentDescription = aspectRatioCd },
                        groups = listOf(videoFitOptions),
                    ) {
                        AppText(videoFitDesc, color = Color.White, style = MaterialTheme.typography.labelMedium, maxLines = 1,
                            modifier = Modifier.padding(horizontal = 10.dp), overflow = TextOverflow.Ellipsis)
                    }
                    if (qualityOptions.isNotEmpty()) {
                        val qualityCd = stringResource(R.string.w12_live_ctrl_quality)
                        LivePlayerActionMenu(
                            compact = true,
                            onExpandedChange = { menuExpanded = it },
                            anchorModifier = anchorSize.semantics { contentDescription = qualityCd },
                            groups = listOf(qualityOptions),
                        ) {
                            AppText(currentQualityDesc, color = Color.White, style = MaterialTheme.typography.labelMedium, maxLines = 1,
                                modifier = Modifier.padding(horizontal = 10.dp), overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
                if (twoRows) {
                    // 窄全屏换行，玻璃和原生控件各自使用已有的触控尺寸。
                    Column(bottomBarModifier, verticalArrangement = Arrangement.spacedBy(buttonSpacing)) {
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(buttonSpacing),
                        ) {
                            playbackButtons()
                            danmakuButtons()
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(buttonSpacing, Alignment.End),
                        ) {
                            pictureMenus()
                            fullscreenButton()
                        }
                    }
                } else {
                    Row(
                        modifier = bottomBarModifier,
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(buttonSpacing),
                    ) {
                        playbackButtons()
                        Spacer(Modifier.weight(1f))
                        danmakuButtons()
                        if (!compact) {
                            pictureMenus()
                        } else {
                            val actRefresh = stringResource(R.string.w12_refresh)
                            val actBlock = stringResource(R.string.w12_live_ctrl_block)
                            val actDmSettings = stringResource(R.string.w12_live_ctrl_dm_settings)
                            val actAspect = stringResource(R.string.w12_live_ctrl_aspect_fmt, videoFitDesc)
                            val actQuality = stringResource(R.string.w12_live_ctrl_quality_fmt, currentQualityDesc)
                            LivePlayerActionMenu(
                                sourceOverride = danmakuSettingsSource.takeIf { collapseTools },
                                compact = true,
                                onExpandedChange = { menuExpanded = it },
                                anchorModifier = if (glass) Modifier.size(PlayerGlassIconButtonSize) else Modifier.size(30.dp),
                                groups = listOf(buildList {
                                    if (collapseRefresh) add(AppWindowAction(actRefresh, onClick = onRefresh))
                                    if (collapseTools) {
                                        add(AppWindowAction(actBlock, onClick = onOpenBlockSettings))
                                        add(AppWindowAction(actDmSettings, onClick = onOpenDanmakuSettings))
                                    }
                                    add(AppWindowAction(actAspect, children = videoFitOptions))
                                    if (qualityOptions.isNotEmpty()) add(AppWindowAction(actQuality, children = qualityOptions))
                                }),
                            ) { AppIcon(Icons.Outlined.Tune, stringResource(if (collapseTools) R.string.w12_live_ctrl_player_tools else R.string.w12_live_ctrl_aspect_and_quality), tint = Color.White, modifier = Modifier.size(18.dp)) }
                        }
                        fullscreenButton()
                    }
                }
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
        val dock = LocalTabletopDetailControls.current?.takeIf { !isFullscreen && !isLocked }
        val bottomControls: @Composable () -> Unit = {
            LiveBottomControls(
                isPlaying = isPlaying,
                isFullscreen = isFullscreen,
                applyBottomSystemBarPadding = dock == null && applyBottomSystemBarPadding,
                onPlayPause = onPlayPause,
                onRefresh = onRefresh,
                onToggleFullscreen = onToggleFullscreen,
                isDanmakuEnabled = isDanmakuEnabled,
                onToggleDanmaku = onToggleDanmaku,
                onOpenDanmakuSettings = onOpenDanmakuSettings,
                danmakuSettingsSource = danmakuSettingsSource,
                onOpenBlockSettings = onOpenBlockSettings,
                videoFitDesc = videoFitDesc,
                videoFitOptions = videoFitOptions,
                currentQualityDesc = currentQualityDesc,
                qualityOptions = qualityOptions,
                onMenuExpandedChange = { menuExpanded = it },
            )
        }
        if (dock != null) {
            BindTabletopDetailControls(dock, bottomControls)
        } else {
            AnimatedVisibility(
                visible = effectiveControlsVisible,
                enter = fadeIn(), exit = fadeOut(),
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = bottomControlsBottomPadding),
            ) { bottomControls() }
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
        if (effectiveControlsVisible && showLockButton) {
            LivePlayerIconButton(Icons.Outlined.LockOpen, stringResource(R.string.w12_live_ctrl_lock), false, true, { isLocked = true }, hapticType = HapticType.MEDIUM, hapticScene = com.android.purebilibili.core.ui.AppHapticScene.PLAYER_GESTURES, glassShape = CircleShape, modifier = Modifier.align(Alignment.CenterStart).padding(start = AppSpacingTokens.Small))
            LivePlayerIconButton(Icons.Outlined.PhotoCamera, stringResource(R.string.w12_live_ctrl_screenshot), false, true, onCaptureScreenshot, glassShape = CircleShape, modifier = Modifier.align(Alignment.CenterEnd).padding(end = AppSpacingTokens.Small))
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (effectiveControlsVisible && videoScale != 1f) {
=======
        val zoomed by remember(videoScale) { androidx.compose.runtime.derivedStateOf { videoScale() != 1f } }
        if (effectiveControlsVisible && zoomed) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        val zoomed by remember(videoScale) { androidx.compose.runtime.derivedStateOf { videoScale() != 1f } }
        if (effectiveControlsVisible && zoomed) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        val zoomed by remember(videoScale) { androidx.compose.runtime.derivedStateOf { videoScale() != 1f } }
        if (effectiveControlsVisible && zoomed) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        val zoomed by remember(videoScale) { androidx.compose.runtime.derivedStateOf { videoScale() != 1f } }
        if (effectiveControlsVisible && zoomed) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        val zoomed by remember(videoScale) { androidx.compose.runtime.derivedStateOf { videoScale() != 1f } }
        if (effectiveControlsVisible && zoomed) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        val zoomed by remember(videoScale) { androidx.compose.runtime.derivedStateOf { videoScale() != 1f } }
        if (effectiveControlsVisible && zoomed) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            LivePlayerGlassDock(
                enabled = glass,
                modifier = Modifier.align(Alignment.CenterEnd).padding(end = 56.dp),
            ) {
                AppSurface(
                    onClick = { stateHaptic(HapticType.LIGHT); onResetScale() },
                    shape = AppShapes.container(ContainerLevel.Pill),
                    color = if (glass) Color.Transparent else palette.scrim.copy(alpha = 0.6f),
                ) {
                    AppText(stringResource(R.string.w12_live_ctrl_reset_zoom), color = LiveStatusPalette.MediaContent, modifier = Modifier.padding(AppSpacingTokens.Small))
                }
            }
        }
<<<<<<< HEAD
<<<<<<< HEAD
        // 4. 锁定状态解锁按钮（垂直居左，始终可见）
        if (isLocked) {
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        // 4. 锁定状态解锁按钮（垂直居左，2 秒自动隐藏，单击屏幕可唤出）
        AnimatedVisibility(
            visible = isLocked && lockedUnlockButtonVisible,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = AppSpacingTokens.Large),
        ) {
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            LivePlayerIconButton(
                icon = Icons.Outlined.Lock,
                label = stringResource(R.string.w12_live_ctrl_unlock),
                glassShape = CircleShape,
                selected = true,
                enabled = true,
                hapticType = HapticType.MEDIUM,
                onClick = ::unlockControls,
                hapticScene = com.android.purebilibili.core.ui.AppHapticScene.PLAYER_GESTURES,
                stateDescription = stringResource(R.string.w12_live_ctrl_locked_hint),
<<<<<<< HEAD
<<<<<<< HEAD
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = AppSpacingTokens.Large)
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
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
@Composable
private fun LiveBottomControls(
    isPlaying: Boolean,
    isFullscreen: Boolean,
    applyBottomSystemBarPadding: Boolean,
    onPlayPause: () -> Unit,
    onRefresh: () -> Unit,
    onToggleFullscreen: () -> Unit,
    isDanmakuEnabled: Boolean,
    onToggleDanmaku: () -> Unit,
    onOpenDanmakuSettings: () -> Unit,
    danmakuSettingsSource: com.android.purebilibili.core.ui.components.AppGlassMenuSource?,
    onOpenBlockSettings: () -> Unit,
    videoFitDesc: String,
    videoFitOptions: List<AppWindowAction>,
    currentQualityDesc: String,
    qualityOptions: List<AppWindowAction>,
    onMenuExpandedChange: (Boolean) -> Unit,
) {
    val glass = LocalPlayerControlGlassEnabled.current
    val playIcon = rememberAppPlayIcon()
    val refreshIcon = rememberAppRefreshIcon()
    BoxWithConstraints {
        val fontScale = androidx.compose.ui.platform.LocalDensity.current.fontScale
        val compact = maxWidth < (520 * fontScale.coerceAtLeast(1f)).dp
        val twoRows = isFullscreen && compact
        val collapseTools = !twoRows && maxWidth < (400 * fontScale.coerceAtLeast(1f)).dp
        val collapseRefresh = !twoRows && maxWidth < (320 * fontScale.coerceAtLeast(1f)).dp
        val buttonSpacing = if (glass) 6.dp else 0.dp
        val bottomBarModifier = Modifier
            .fillMaxWidth()
<<<<<<< HEAD
            .then(if (!glass) Modifier.background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f)))) else Modifier)
=======
            .then(if (!glass) Modifier.background(LivePlayerBottomScrimBrush) else Modifier)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            .then(if (applyBottomSystemBarPadding) Modifier.navigationBarsPadding() else Modifier)
            .padding(horizontal = 14.dp, vertical = 13.dp)
        val playbackButtons: @Composable () -> Unit = {
            LivePlayerIconButton(if (isPlaying) Icons.Outlined.Pause else playIcon, stringResource(if (isPlaying) R.string.w12_live_ctrl_pause else R.string.w12_live_ctrl_play), false, true, onPlayPause)
            if (!collapseRefresh) LivePlayerIconButton(refreshIcon, stringResource(R.string.w12_refresh), false, true, onRefresh)
        }
        val danmakuButtons: @Composable () -> Unit = {
            if (!collapseTools) LivePlayerIconButton(Icons.Outlined.Block, stringResource(R.string.w12_live_ctrl_block), false, true, onOpenBlockSettings)
            LivePlayerDanmakuControls(
                enabled = isDanmakuEnabled,
                showSettings = isFullscreen || !collapseTools,
                onToggle = onToggleDanmaku,
                onOpenSettings = onOpenDanmakuSettings,
                source = danmakuSettingsSource,
            )
        }
        val fullscreenButton: @Composable () -> Unit = {
            LivePlayerIconButton(
                if (isFullscreen) Icons.Outlined.FullscreenExit else Icons.Outlined.Fullscreen,
                stringResource(if (isFullscreen) R.string.w12_live_ctrl_exit_fullscreen else R.string.w12_live_ctrl_fullscreen),
                false, true, onToggleFullscreen,
            )
        }
        val pictureMenus: @Composable () -> Unit = {
            val anchorSize = Modifier.height(if (glass) 34.dp else 48.dp).widthIn(min = 50.dp, max = 90.dp)
            val aspectRatioCd = stringResource(R.string.w12_live_ctrl_aspect_ratio)
            LivePlayerActionMenu(
                compact = true,
                onExpandedChange = onMenuExpandedChange,
                anchorModifier = anchorSize.semantics { contentDescription = aspectRatioCd },
                groups = listOf(videoFitOptions),
            ) {
                AppText(videoFitDesc, color = Color.White, style = MaterialTheme.typography.labelMedium, maxLines = 1,
                    modifier = Modifier.padding(horizontal = 10.dp), overflow = TextOverflow.Ellipsis)
            }
            if (qualityOptions.isNotEmpty()) {
                val qualityCd = stringResource(R.string.w12_live_ctrl_quality)
                LivePlayerActionMenu(
                    compact = true,
                    onExpandedChange = onMenuExpandedChange,
                    anchorModifier = anchorSize.semantics { contentDescription = qualityCd },
                    groups = listOf(qualityOptions),
                ) {
                    AppText(currentQualityDesc, color = Color.White, style = MaterialTheme.typography.labelMedium, maxLines = 1,
                        modifier = Modifier.padding(horizontal = 10.dp), overflow = TextOverflow.Ellipsis)
                }
            }
        }
        if (twoRows) {
            // 窄全屏换行，玻璃和原生控件各自使用已有的触控尺寸。
            Column(bottomBarModifier, verticalArrangement = Arrangement.spacedBy(buttonSpacing)) {
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(buttonSpacing),
                ) {
                    playbackButtons()
                    danmakuButtons()
                }
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(buttonSpacing, Alignment.End),
                ) {
                    pictureMenus()
                    fullscreenButton()
                }
            }
        } else {
            Row(
                modifier = bottomBarModifier,
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(buttonSpacing),
            ) {
                playbackButtons()
                Spacer(Modifier.weight(1f))
                danmakuButtons()
                if (!compact) {
                    pictureMenus()
                } else {
                    val actRefresh = stringResource(R.string.w12_refresh)
                    val actBlock = stringResource(R.string.w12_live_ctrl_block)
                    val actDmSettings = stringResource(R.string.w12_live_ctrl_dm_settings)
                    val actAspect = stringResource(R.string.w12_live_ctrl_aspect_fmt, videoFitDesc)
                    val actQuality = stringResource(R.string.w12_live_ctrl_quality_fmt, currentQualityDesc)
                    LivePlayerActionMenu(
                        sourceOverride = danmakuSettingsSource.takeIf { collapseTools },
                        compact = true,
                        onExpandedChange = onMenuExpandedChange,
                        anchorModifier = if (glass) Modifier.size(PlayerGlassIconButtonSize) else Modifier.size(48.dp),
                        groups = listOf(buildList {
                            if (collapseRefresh) add(AppWindowAction(actRefresh, onClick = onRefresh))
                            if (collapseTools) {
                                add(AppWindowAction(actBlock, onClick = onOpenBlockSettings))
                                add(AppWindowAction(actDmSettings, onClick = onOpenDanmakuSettings))
                            }
                            add(AppWindowAction(actAspect, children = videoFitOptions))
                            if (qualityOptions.isNotEmpty()) add(AppWindowAction(actQuality, children = qualityOptions))
                        }),
                    ) { AppIcon(Icons.Outlined.Tune, stringResource(if (collapseTools) R.string.w12_live_ctrl_player_tools else R.string.w12_live_ctrl_aspect_and_quality), tint = Color.White, modifier = Modifier.size(18.dp)) }
                }
                fullscreenButton()
            }
        }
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
/** 菜单沿用真实触发源，横竖屏玻璃材质与普通视频控件共用背景。 */
@Composable
private fun LivePlayerActionMenu(
    compact: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    anchorModifier: Modifier,
    groups: List<List<AppWindowAction>>,
    modifier: Modifier = Modifier,
    glassShape: androidx.compose.ui.graphics.Shape = RoundedCornerShape(percent = 50),
    sourceOverride: com.android.purebilibili.core.ui.components.AppGlassMenuSource? = null,
    content: @Composable () -> Unit,
) {
    val glass = LocalPlayerControlGlassEnabled.current
    val source = sourceOverride ?: com.android.purebilibili.core.ui.components.rememberAppGlassMenuSource()
    LivePlayerGlassDock(
        enabled = glass,
        // 外层材质与内容共用捕获层，菜单打开后不在原位留下玻璃空壳。
        modifier = modifier.then(if (glass) Modifier.appGlassMenuSource(source) else Modifier),
        shape = glassShape,
    ) {
        AppWindowActionMenu(
            source = source.takeIf { glass },
            sourceCapturedByParent = glass,
            compact = compact,
            onExpandedChange = onExpandedChange,
            anchorModifier = anchorModifier,
            groups = groups,
            content = content,
        )
    }
}

/** 材质关闭时不提供玻璃专用的图标装饰与交互局部值。 */
@Composable
private fun LivePlayerGlassDock(
    enabled: Boolean,
    modifier: Modifier = Modifier,
    shape: androidx.compose.ui.graphics.Shape = CircleShape,
    content: @Composable BoxScope.() -> Unit,
) {
    if (enabled) {
        PlayerControlGlassDock(enabled = true, modifier = modifier, shape = shape, content = content)
    } else {
        Box(modifier = modifier, content = content)
    }
}

/** 横竖屏共用普通视频的弹幕字形；玻璃开关与设置分别使用圆形材质。 */
@Composable
private fun LivePlayerDanmakuControls(
    enabled: Boolean,
    showSettings: Boolean,
    onToggle: () -> Unit,
    onOpenSettings: () -> Unit,
    source: com.android.purebilibili.core.ui.components.AppGlassMenuSource? = null,
    modifier: Modifier = Modifier,
) {
    val glass = LocalPlayerControlGlassEnabled.current
    val playerChromeProfile = rememberAppPlayerChromeProfile()
    val nativeSize = remember(playerChromeProfile.tabPresentation) {
        resolveLiveVisualSpec(playerChromeProfile.tabPresentation).playerButtonTouchTargetDp.dp
    }
    val buttonModifier = if (glass) Modifier.size(PlayerGlassIconButtonSize) else Modifier.size(nativeSize)
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(if (glass) 4.dp else 0.dp),
    ) {
        LivePlayerGlassDock(enabled = glass, shape = CircleShape) {
            NativeDanmakuToggleButton(
                enabled = enabled,
                onToggle = onToggle,
                activeTint = AppContentColors.selectionAccent(glass),
                inactiveTint = Color.White.copy(alpha = 0.74f),
                modifier = buttonModifier,
                iconSize = 22.dp,
            )
        }
        if (showSettings) {
            LivePlayerGlassDock(
                enabled = glass,
                shape = CircleShape,
                modifier = source?.let { Modifier.appGlassMenuSource(it, onOpenSettings) } ?: Modifier,
            ) {
                AppIconButton(onClick = onOpenSettings, modifier = buttonModifier) {
                    PiliPlusDanmakuSettingsIcon(tint = Color.White.copy(alpha = 0.9f), size = 22.dp)
                }
            }
        }
    }
}
<<<<<<< HEAD
=======

@Composable
private fun LiveControlsVisibilityEffects(
    autoHide: com.android.purebilibili.feature.video.ui.overlay.PlayerControlsAutoHidePolicy,
    isControlsVisible: Boolean,
    isPlaying: Boolean,
    isLocked: Boolean,
    menuExpanded: Boolean,
    danmakuSettingsVisible: Boolean,
    lockedUnlockButtonVisible: Boolean,
    isFullscreen: Boolean,
    onHideControls: () -> Unit,
    onHideUnlock: () -> Unit,
    onExitFullscreen: () -> Unit,
) {
    // 自动隐藏控制器（锁定时由解锁按钮独立计时，读屏探索期间不自动隐藏）
    LaunchedEffect(isControlsVisible, isPlaying, isLocked, menuExpanded, danmakuSettingsVisible, autoHide.timeoutMillis) {
        val timeout = autoHide.timeoutMillis ?: return@LaunchedEffect
        if (isControlsVisible && !isLocked && isPlaying && !menuExpanded && !danmakuSettingsVisible) {
            kotlinx.coroutines.delay(timeout)
            if (autoHide.canHide()) onHideControls()
        }
    }
    LaunchedEffect(isLocked, lockedUnlockButtonVisible, autoHide.timeoutMillis) {
        if (!isLocked || !lockedUnlockButtonVisible) return@LaunchedEffect
        if (autoHide.timeoutMillis == null) return@LaunchedEffect
        kotlinx.coroutines.delay(2_000L)
        if (autoHide.canHide()) onHideUnlock()
    }

    // 退出全屏时自动解锁，避免非全屏卡在锁定状态
    LaunchedEffect(isFullscreen) {
        if (!isFullscreen) {
            onExitFullscreen()
        }
    }
}
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
