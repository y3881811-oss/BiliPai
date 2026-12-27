package com.android.purebilibili.feature.live

import com.android.purebilibili.data.repository.LiveDanmakuPermission
import androidx.lifecycle.LifecycleOwner
import android.app.Activity
import com.android.purebilibili.core.ui.components.PageAwareAsyncImage
import androidx.compose.ui.res.stringResource
import com.android.purebilibili.R
import com.android.purebilibili.core.util.toUserFriendlyMessage

import com.android.purebilibili.core.player.isInMultiWindowPlaybackMode
import com.android.purebilibili.core.player.rememberIsInMultiWindowPlaybackMode
import com.android.purebilibili.core.player.withAppVideoDecoderDiagnostics
import com.android.purebilibili.core.player.withAppVideoDecoderPreference
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.feature.video.state.applyAppPlaybackDefaults
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b

import com.android.purebilibili.core.ui.common.verticalPriorityHorizontalPagerSwipe
=======
import com.android.purebilibili.feature.video.state.applyAppPlaybackDefaults

>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.feature.video.state.applyAppPlaybackDefaults

>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.feature.video.state.applyAppPlaybackDefaults

>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.feature.video.state.applyAppPlaybackDefaults

>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.feature.video.state.applyAppPlaybackDefaults

>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.feature.video.state.applyAppPlaybackDefaults

>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.ui.components.appGlassMenuSource
import com.android.purebilibili.core.ui.AppContentColors

import androidx.compose.ui.graphics.Color

import com.android.purebilibili.core.ui.components.AppDurationPicker
import com.android.purebilibili.core.ui.components.AppFilterChip
import com.android.purebilibili.feature.video.ui.components.resolvePlayerSleepTimerPresets
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.navigation.animatePagerSelection
import com.android.purebilibili.core.ui.components.AppHorizontalDivider
import com.android.purebilibili.core.theme.resolveAccessibleContainerColors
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

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.content.pm.ActivityInfo
import android.net.Uri
import android.os.SystemClock
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.Toast
import com.android.purebilibili.core.ui.LocalNavigationBackHandler
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.annotation.OptIn
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.focusable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import com.android.purebilibili.core.ui.components.AppHorizontalPager as HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
=======
import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import com.android.purebilibili.core.ui.components.appVerticalScroll as verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ForwardToInbox
import androidx.compose.material.icons.filled.MoreVert
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.material.icons.outlined.Block
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material.icons.outlined.Check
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
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Devices
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.OpenInBrowser
import androidx.compose.material.icons.outlined.Share
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.material.icons.outlined.Refresh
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
import com.android.purebilibili.core.ui.components.AppIcon
import androidx.compose.material3.MaterialTheme
import com.android.purebilibili.core.ui.components.AppSlider
import com.android.purebilibili.core.ui.components.AppText
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.android.purebilibili.core.ui.components.LocalAppBulletinController
import com.android.purebilibili.core.ui.components.showOrToast
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.graphicsLayer
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.WindowInfo
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.input.key.onKeyEvent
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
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
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.unit.sp
=======
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.ui.zIndex
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.ui.zIndex
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.viewmodel.compose.viewModel
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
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
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.TrackSelectionParameters
import com.android.purebilibili.feature.video.danmaku.rememberPlayerDanmakuTargetFrameRateHz
import com.android.purebilibili.feature.video.danmaku.shouldUseIndependentDanmakuSurface
import com.android.purebilibili.core.ui.LocalVisualWorkAllowed
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.shouldKeepPlayerDanmakuWorkForReturn
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.ui.shouldKeepPlayerDanmakuWorkForReturn
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.ui.shouldKeepPlayerDanmakuWorkForReturn
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.shouldKeepPlayerDanmakuWorkForReturn
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import com.android.purebilibili.core.ui.shouldKeepPlayerDanmakuWorkForReturn
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import com.android.purebilibili.core.ui.shouldKeepPlayerDanmakuWorkForReturn
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.ui.shouldRunVisualWork
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.okhttp.OkHttpDataSource
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.ui.PlayerView
import com.android.purebilibili.core.util.Logger
import com.android.purebilibili.core.util.BilibiliNavigationTarget
import com.android.purebilibili.core.util.BilibiliNavigationTargetParser
import com.android.purebilibili.core.ui.common.AppSelectedTextAction
import com.android.purebilibili.core.util.AnalyticsHelper
import com.android.purebilibili.core.util.CrashReporter
import com.android.purebilibili.core.store.DanmakuSettings
import com.android.purebilibili.core.store.DanmakuSettingsScope
import com.android.purebilibili.core.store.SettingsManager
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.store.resolveDanmakuSettingsScope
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
import com.android.purebilibili.core.util.LocalWindowSizeClass
import com.android.purebilibili.core.util.AppFoldPosture
import com.android.purebilibili.core.util.tabletopUpperViewportLayout
import com.android.purebilibili.core.util.LocalAppWindowAdaptiveInfo
import com.android.purebilibili.core.util.applyPlayerRequestedOrientation
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.data.model.response.LiveQuality
import com.android.purebilibili.data.repository.LiveRedPocketInfo
import com.android.purebilibili.feature.video.screen.findActivity
import com.android.purebilibili.feature.live.components.LiveChatSection
import com.android.purebilibili.feature.live.components.LiveChatInputBar
import com.android.purebilibili.feature.live.components.rememberLiveRoomMedalControl
import com.android.purebilibili.feature.video.ui.feedback.followActionAnchor
import com.android.purebilibili.feature.live.components.LiveContributionRankSheet
import com.android.purebilibili.feature.live.components.LiveDmBlockSheet
import com.android.purebilibili.feature.live.components.LiveEmoticonPanel
import com.android.purebilibili.feature.live.components.LivePlayerControls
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
import com.android.purebilibili.data.repository.LiveRedPocketInfo
import com.android.purebilibili.feature.video.screen.findActivity
import com.android.purebilibili.feature.live.components.LiveChatInputBar
import com.android.purebilibili.feature.live.components.rememberLiveRoomMedalControl
import com.android.purebilibili.feature.live.components.LiveContributionRankSheet
import com.android.purebilibili.feature.live.components.LiveDmBlockSheet
import com.android.purebilibili.feature.live.components.LiveEmoticonPanel
import com.android.purebilibili.feature.live.components.LivePlayerSubtitle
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
import com.android.purebilibili.feature.live.components.LiveReportDialog
import com.android.purebilibili.feature.live.components.LiveSendDanmakuSheet
import com.android.purebilibili.feature.live.components.LiveStreamSourceSheet
import com.android.purebilibili.feature.live.components.LiveSuperChatSection
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.feature.live.components.LiveVotePanel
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
import com.android.purebilibili.feature.live.components.LiveSuperChatFlashOverlay
import com.android.purebilibili.feature.live.components.LiveSuperChatStrip
import com.android.purebilibili.feature.live.components.LocalLiveSuperChatSelectionActions
import com.android.purebilibili.feature.live.components.LiveShareToMessageSheet
import com.android.purebilibili.core.ui.components.AppSegmentOption
import com.android.purebilibili.core.ui.components.AppThemeAdaptiveTabRow
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import top.yukonga.miuix.kmp.blur.layerBackdrop
import top.yukonga.miuix.kmp.blur.rememberLayerBackdrop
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
import com.android.purebilibili.feature.video.player.MiniPlayerManager
import com.android.purebilibili.feature.video.player.shouldContinuePlaybackDuringPause
import com.android.purebilibili.feature.video.state.isPlaybackActiveForLifecycle
import com.android.purebilibili.feature.video.state.shouldResumeAfterLifecyclePause
import com.android.purebilibili.feature.video.ui.overlay.shouldRebindFullscreenSurfaceOnResume
import com.android.purebilibili.feature.video.ui.section.rebindPlayerSurfaceIfNeeded
import com.android.purebilibili.feature.video.ui.section.shouldKickPlaybackAfterSurfaceRecovery
import com.android.purebilibili.feature.video.ui.overlay.LiveDanmakuOverlay
import com.android.purebilibili.feature.video.ui.overlay.shouldKeepLiveDanmakuActiveInMultiWindow
import com.android.purebilibili.feature.video.ui.components.VideoAspectRatio
import com.android.purebilibili.feature.video.player.PlayerKeyAction
import com.android.purebilibili.feature.video.player.resolvePlayerKeyAction
import com.android.purebilibili.feature.video.ui.components.createVideoPlayerView
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.feature.video.ui.section.BasicDesktopPlayerContextMenu
import com.android.purebilibili.feature.video.ui.section.rememberVideoPlayerDesktopPointerState
import com.android.purebilibili.feature.video.ui.section.withBasicDesktopPlayerPointerInteractions
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
import com.android.purebilibili.feature.video.ui.section.PlayerPageBackdropCapture
import com.android.purebilibili.feature.video.ui.section.PlayerPageBackdropCaptureEffect
import com.android.purebilibili.feature.video.ui.section.playerOutputViewport
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import com.android.purebilibili.core.ui.LocalSharedTransitionScope
import com.android.purebilibili.core.ui.LocalAnimatedVisibilityScope
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.AppModalBottomSheet
import com.android.purebilibili.core.ui.rememberAppBackIcon
import com.android.purebilibili.core.ui.rememberAppPlayerChromeProfile
import com.android.purebilibili.core.ui.rememberAppProfileAddIcon
import com.android.purebilibili.core.ui.rememberAppAnalyticsIcon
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
import com.android.purebilibili.feature.video.ui.section.BasicDesktopPlayerContextMenu
import com.android.purebilibili.feature.video.ui.section.rememberVideoPlayerDesktopPointerState
import com.android.purebilibili.feature.video.ui.section.withBasicDesktopPlayerPointerInteractions
import com.android.purebilibili.feature.video.ui.section.PlayerPageBackdropCapture
import com.android.purebilibili.feature.video.ui.section.PlayerPageBackdropCaptureEffect
import com.android.purebilibili.feature.video.ui.section.PlayerSurfaceGlassLayer
import com.android.purebilibili.feature.video.ui.section.playerOutputViewport
import androidx.compose.animation.ExperimentalSharedTransitionApi
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.ui.LocalSharedTransitionScope
import com.android.purebilibili.core.ui.LocalAnimatedVisibilityScope
import com.android.purebilibili.core.ui.AppAlertDialog
import com.android.purebilibili.core.ui.rememberAppBackIcon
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
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import com.android.purebilibili.core.ui.LocalSharedTransitionScope
import com.android.purebilibili.core.ui.LocalAnimatedVisibilityScope
import com.android.purebilibili.core.ui.rememberAppBackIcon
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import com.android.purebilibili.core.ui.AppShapes
import com.android.purebilibili.core.ui.AppSpacingTokens
import com.android.purebilibili.core.theme.AppUiStyle
import com.android.purebilibili.core.theme.LocalAppUiStyle
import com.android.purebilibili.core.ui.AppIconStyle
import com.android.purebilibili.core.ui.LocalAppIconStyle
import com.android.purebilibili.core.ui.AppSurfaceTokens
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.ui.motion.AppMotionTokens
import com.android.purebilibili.core.ui.motion.rememberSystemReduceMotion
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
import com.android.purebilibili.core.ui.ContainerLevel
import com.android.purebilibili.core.ui.components.AppButton
import com.android.purebilibili.core.ui.components.AppIconButton
import com.android.purebilibili.core.ui.components.AppWindowAction
import com.android.purebilibili.core.ui.components.AppWindowActionMenu
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import com.android.purebilibili.core.ui.components.AppOutlinedTextField
import com.android.purebilibili.core.ui.components.AppSurface
import com.android.purebilibili.core.ui.components.AppSingleChoiceRow
import com.android.purebilibili.core.ui.components.AppSwitch
import com.android.purebilibili.core.ui.components.AppTextButton
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.withLock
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
import com.android.purebilibili.core.ui.components.AppSurface
import com.android.purebilibili.core.ui.components.AppSwitch
import com.android.purebilibili.core.ui.components.AppTextButton
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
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
import kotlin.math.roundToInt
import androidx.lifecycle.compose.currentStateAsState
import com.android.purebilibili.feature.video.playback.session.PlaybackWindowLifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.purebilibili.core.util.localizedString
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import com.android.purebilibili.core.ui.AppDialogAction
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

private const val TAG = "LivePlayerScreen"

@OptIn(UnstableApi::class, ExperimentalSharedTransitionApi::class)
@kotlin.OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun LivePlayerScreen(
    roomId: String,
    title: String,
    uname: String,
    onBack: () -> Unit,
    onUserClick: (Long) -> Unit,
    viewModel: LivePlayerViewModel = viewModel(),
    siteId: String = "bilibili",
    startFullscreen: Boolean = false,
    onOpenWeb: ((String) -> Unit)? = null,
    onSearchSelectedText: ((String) -> Unit)? = null,
    onOpenSelectedVideo: ((BilibiliNavigationTarget.Video) -> Unit)? = null,
) {
    val context = LocalContext.current
    val settingsStyle = LocalAppUiStyle.current
    val settingsIconStyle = LocalAppIconStyle.current
    LiveRoomTheme {
        com.android.purebilibili.core.ui.popup.AppGlassPopupHost(
            glassAvailable = com.android.purebilibili.core.ui.LocalAppThemeConfig.current.popupGlassEnabled &&
                com.android.purebilibili.core.ui.blur.shouldAllowHomeChromeLiquidGlass(android.os.Build.VERSION.SDK_INT),
            tuning = com.android.purebilibili.feature.home.components.LocalLiquidGlassRenderConfig.current.tuning,
        ) {
            val config = com.android.purebilibili.core.ui.LocalAppThemeConfig.current
            androidx.compose.runtime.CompositionLocalProvider(
                com.android.purebilibili.core.ui.LocalAppThemeConfig provides config.copy(liquidGlassEnabled = config.playerGlassEnabled),
                LocalLiveSuperChatSelectionActions provides { selection ->
                    buildList {
                        if (onOpenSelectedVideo != null) {
                            val video = BilibiliNavigationTargetParser.parse(selection) as? BilibiliNavigationTarget.Video
                            if (video != null) add(AppSelectedTextAction(context.getString(R.string.sm_live_action_video)) {
                                onOpenSelectedVideo(video)
                            })
                        }
                        if (onSearchSelectedText != null) {
                            add(AppSelectedTextAction(context.getString(R.string.common_search), onSearchSelectedText))
                        }
                    }
                },
            ) {
                LiveRoomScreen(
                    roomId, title, uname, onBack, onUserClick, viewModel, siteId, startFullscreen,
                    settingsStyle, settingsIconStyle, onOpenWeb,
                )
            }
        }
    }
}

@OptIn(UnstableApi::class, ExperimentalSharedTransitionApi::class)
@kotlin.OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
private fun LiveRoomScreen(
    roomId: String,
    title: String,
    uname: String,
    onBack: () -> Unit,
    onUserClick: (Long) -> Unit,
    viewModel: LivePlayerViewModel,
    siteId: String,
    startFullscreen: Boolean,
    settingsStyle: AppUiStyle,
    settingsIconStyle: AppIconStyle,
    onOpenWeb: ((String) -> Unit)?,
) {
    val sharedSurfaceVisible = com.android.purebilibili.navigation3.LocalNavigationSharedSurfaceVisible.current
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val sharedTextureSurfaceVisible =
        com.android.purebilibili.navigation3.LocalNavigationSharedTextureSurfaceVisible.current
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val sharedTextureSurfaceVisible =
        com.android.purebilibili.navigation3.LocalNavigationSharedTextureSurfaceVisible.current
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val sharedTextureSurfaceVisible =
        com.android.purebilibili.navigation3.LocalNavigationSharedTextureSurfaceVisible.current
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val sharedTextureSurfaceVisible =
        com.android.purebilibili.navigation3.LocalNavigationSharedTextureSurfaceVisible.current
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val sharedTextureSurfaceVisible =
        com.android.purebilibili.navigation3.LocalNavigationSharedTextureSurfaceVisible.current
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val sharedTextureSurfaceVisible =
        com.android.purebilibili.navigation3.LocalNavigationSharedTextureSurfaceVisible.current
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val bilibiliRoomId = roomId.toLongOrNull() ?: 0L
    val context = LocalContext.current
    val activity = remember(context) { context.findActivity() }
    // 📺 [新增] 获取小窗管理器
    val miniPlayerManager = remember { MiniPlayerManager.getInstance(context) }
    val configuration = LocalConfiguration.current
    val windowSizeClass = LocalWindowSizeClass.current
    val hingeAdaptiveInfo = LocalAppWindowAdaptiveInfo.current
    val displayContext = hingeAdaptiveInfo.displayContext
    val lifecycleOwner = LocalLifecycleOwner.current
    val coroutineScope = rememberCoroutineScope()
    val liveSnackbarHostState = remember { androidx.compose.material3.SnackbarHostState() }
    val showLiveFeedback: (String) -> Unit = { feedbackMessage ->
        if (feedbackMessage.isNotBlank()) {
            coroutineScope.launch {
                liveSnackbarHostState.currentSnackbarData?.dismiss()
                liveSnackbarHostState.showSnackbar(
                    message = feedbackMessage,
                    duration = androidx.compose.material3.SnackbarDuration.Short,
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
    val liveKeyboardFocusRequester = remember { FocusRequester() }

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
    // Shared Element Transition Scopes
    val sharedTransitionScope = LocalSharedTransitionScope.current
    val animatedVisibilityScope = LocalAnimatedVisibilityScope.current

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val roomAccount by com.android.purebilibili.core.store.TokenManager.accountIdentity.collectAsStateWithLifecycle()
    val canInteractWithRoom = (roomAccount.mid ?: 0L) > 0L
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val palette = rememberLiveChromePalette()
    val roomColorTokens = resolveLiveBiliPaiRoomColorTokens()

    // 状态
    var showDanmakuSettingsDialog by remember { mutableStateOf(false) }
    val liveDanmakuSettingsSource = com.android.purebilibili.core.ui.components.rememberAppGlassMenuSource()
    val liveInteractionWindowSource = com.android.purebilibili.core.ui.components.rememberAppGlassMenuSource()
    val showBlockDialogState = remember { mutableStateOf(false) }
    var showBlockDialog by showBlockDialogState
    var showPlayerInfoDialog by remember { mutableStateOf(false) }
    var showShutdownTimerDialog by remember { mutableStateOf(false) }
    val showVolumeDialogState = remember { mutableStateOf(false) }
    var showVolumeDialog by showVolumeDialogState
    val showPlaybackPreferencesState = remember { mutableStateOf(false) }
    var showPlaybackPreferences by showPlaybackPreferencesState
    var showContributionRankSheet by remember { mutableStateOf(false) }
    val showSendDanmakuSheetState = rememberSaveable(roomId, siteId) { mutableStateOf(false) }
    var showSendDanmakuSheet by showSendDanmakuSheetState
    val showEmoticonSheetState = rememberSaveable(roomId, siteId) { mutableStateOf(false) }
    var showEmoticonSheet by showEmoticonSheetState
    val danmakuDraftState = rememberSaveable(roomId, siteId, stateSaver = TextFieldValue.Saver) {
        mutableStateOf(TextFieldValue(""))
    }
    var danmakuDraft by danmakuDraftState
    var showShareMessageSheet by remember { mutableStateOf(false) }
    var fansPanelUrl by remember(roomId, siteId, roomAccount) { mutableStateOf<String?>(null) }
    val showStreamSourceSheetState = remember { mutableStateOf(false) }
    var showStreamSourceSheet by showStreamSourceSheetState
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
    val roomColorTokens = resolveLiveBiliPaiRoomColorTokens()

    val panels = key(roomId, siteId, roomAccount) { rememberLiveRoomPanels() }
    val liveDanmakuSettingsSource = com.android.purebilibili.core.ui.components.rememberAppGlassMenuSource()
    val liveInteractionWindowSource = com.android.purebilibili.core.ui.components.rememberAppGlassMenuSource()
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
    fun openDanmakuInput(showEmoticons: Boolean = false) {
        if (siteId == "bilibili" && !canInteractWithRoom) {
            showLiveFeedback(context.getString(R.string.sm_live_not_logged_in))
            return
        }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        showEmoticonSheet = showEmoticons
        showSendDanmakuSheet = true
    }
    val reportTargetState = remember(roomId, siteId) { mutableStateOf<LiveDanmakuItem?>(null) }
    var reportTarget by reportTargetState
=======
        panels.showEmoticonSheet = showEmoticons
        panels.showSendDanmakuSheet = true
    }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        panels.showEmoticonSheet = showEmoticons
        panels.showSendDanmakuSheet = true
    }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        panels.showEmoticonSheet = showEmoticons
        panels.showSendDanmakuSheet = true
    }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        panels.showEmoticonSheet = showEmoticons
        panels.showSendDanmakuSheet = true
    }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        panels.showEmoticonSheet = showEmoticons
        panels.showSendDanmakuSheet = true
    }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        panels.showEmoticonSheet = showEmoticons
        panels.showSendDanmakuSheet = true
    }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    var fullscreenRequested by rememberSaveable { mutableStateOf(startFullscreen) }
    var manualFullscreenRequested by rememberSaveable { mutableStateOf(startFullscreen) }
    var manualPortraitHoldActive by rememberSaveable { mutableStateOf(false) }
    var retainLandscapeFullscreen by rememberSaveable(roomId, siteId) { mutableStateOf(false) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var isScreenLocked by remember(roomId, siteId) { mutableStateOf(false) }
    val autoRotateEnabled by remember(context) {
        SettingsManager.getAutoRotateEnabled(context)
    }.collectAsStateWithLifecycle(
        initialValue = remember(context) { SettingsManager.isAutoRotateEnabledSync(context) }
    )
    val landscapeHoldEnabled by remember(context) {
        SettingsManager.getLandscapeHoldEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = false)
    val rotationSensitivity by remember(context) {
        com.android.purebilibili.core.store.ContentDisplayPreferences.rotationSensitivity(context)
    }.collectAsStateWithLifecycle(initialValue = com.android.purebilibili.core.util.PlayerRotationSensitivity.STANDARD)
    val systemAutoRotateEnabled by com.android.purebilibili.feature.video.screen.rememberSystemAutoRotateEnabled(context)
    var isPlaying by remember { mutableStateOf(true) }
    var selectedInteractionTab by rememberSaveable(roomId, siteId) { mutableIntStateOf(0) }
    val chatListState = androidx.compose.foundation.lazy.rememberLazyListState()
    val superChatListState = androidx.compose.foundation.lazy.rememberLazyListState()
    var showLandscapeInteraction by rememberSaveable(roomId, siteId) { mutableStateOf(false) }
    var landscapeInteractionCollapsed by remember(roomId, siteId) { mutableStateOf(false) }
    var followingLatestChat by rememberSaveable(roomId, siteId) { mutableStateOf(true) }
=======
    val controls = rememberLiveRoomControlState(roomId, siteId)
    val playback = remember(roomId, siteId) { LivePlaybackSignals() }
    val chatState = key(roomId, siteId) { rememberLiveChatState() }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val controls = rememberLiveRoomControlState(roomId, siteId)
    val playback = remember(roomId, siteId) { LivePlaybackSignals() }
    val chatState = key(roomId, siteId) { rememberLiveChatState() }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val controls = rememberLiveRoomControlState(roomId, siteId)
    val playback = remember(roomId, siteId) { LivePlaybackSignals() }
    val chatState = key(roomId, siteId) { rememberLiveChatState() }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val controls = rememberLiveRoomControlState(roomId, siteId)
    val playback = remember(roomId, siteId) { LivePlaybackSignals() }
    val chatState = key(roomId, siteId) { rememberLiveChatState() }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val controls = rememberLiveRoomControlState(roomId, siteId)
    val playback = remember(roomId, siteId) { LivePlaybackSignals() }
    val chatState = key(roomId, siteId) { rememberLiveChatState() }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val controls = rememberLiveRoomControlState(roomId, siteId)
    val playback = remember(roomId, siteId) { LivePlaybackSignals() }
    val chatState = key(roomId, siteId) { rememberLiveChatState() }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val isPipRequestedState = remember { mutableStateOf(false) }
    var isPipRequested by isPipRequestedState
    val resumePlaybackOnForegroundState = remember { mutableStateOf(false) }
    var resumePlaybackOnForeground by resumePlaybackOnForegroundState
    val playerViewRefState = remember { mutableStateOf<PlayerView?>(null) }
    var playerViewRef by playerViewRefState
    var trackSelectionBeforeAudioOnly by remember { mutableStateOf<TrackSelectionParameters?>(null) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    var liveVideoSize by remember(roomId, siteId) { mutableStateOf(androidx.media3.common.VideoSize.UNKNOWN) }
    var videoScale by rememberSaveable(roomId, siteId) { mutableFloatStateOf(1f) }
    var videoAspectRatio by remember { mutableStateOf(VideoAspectRatio.FIT) }
<<<<<<< HEAD
    val savedBackgroundPlaybackEnabled by remember(context) { SettingsManager.getBackgroundPlaybackEnabled(context) }
        .collectAsStateWithLifecycle(initialValue = remember(context) { SettingsManager.getBackgroundPlaybackEnabledSync(context) })
=======
    val savedBackgroundPlaybackEnabled by remember(context) { SettingsManager.effectiveBackgroundPlayback(context) }
        .collectAsStateWithLifecycle(initialValue = remember(context) { !SettingsManager.getStopPlaybackOnExitSync(context) && SettingsManager.getBackgroundPlaybackEnabledSync(context) })
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
    val autoEnterFullscreenEnabled by remember(context) {
        SettingsManager.getAutoEnterFullscreen(context)
    }.collectAsStateWithLifecycle(initialValue = false)
    val autoExitFullscreenEnabled by remember(context) {
        SettingsManager.getAutoExitFullscreen(context)
    }.collectAsStateWithLifecycle(initialValue = true)
    val fullscreenGestureReverse by remember(context) {
        SettingsManager.getFullscreenGestureReverse(context)
    }.collectAsStateWithLifecycle(initialValue = false)
    var didAutoEnterFullscreen by rememberSaveable(roomId, siteId) { mutableStateOf(false) }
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
    var shutdownAtMillis by rememberSaveable(roomId, siteId) { mutableStateOf<Long?>(null) }
    var shutdownMinutes by rememberSaveable(roomId, siteId) { mutableStateOf<Int?>(null) }
    var shutdownExitsApp by rememberSaveable(roomId, siteId) { mutableStateOf(false) }
    val showLivePipButton = remember(activity) {
        shouldShowLivePipButton(android.os.Build.VERSION.SDK_INT) &&
            activity?.packageManager?.hasSystemFeature(android.content.pm.PackageManager.FEATURE_PICTURE_IN_PICTURE) == true
    }
    var isInSystemPip by remember(activity) { mutableStateOf(activity?.isInPictureInPictureMode == true) }
    DisposableEffect(activity) {
        val host = activity as? androidx.activity.ComponentActivity
        val listener = androidx.core.util.Consumer<androidx.core.app.PictureInPictureModeChangedInfo> { info ->
            isInSystemPip = info.isInPictureInPictureMode
            isPipRequested = false
        }
        host?.addOnPictureInPictureModeChangedListener(listener)
        onDispose { host?.removeOnPictureInPictureModeChangedListener(listener) }
    }
    val pipPresentation = isInSystemPip || isPipRequested
    val successState = uiState as? LivePlayerState.Success
    val isLiveAudioOnly = successState?.isAudioOnly == true
    val switchingAudioOnly by viewModel.switchingAudioOnly.collectAsStateWithLifecycle()
    val canEnterLivePip = successState != null && !isLiveAudioOnly && !switchingAudioOnly
    val roomInfo = successState?.roomInfo ?: RoomInfo()
    val anchorInfo = successState?.anchorInfo ?: AnchorInfo()
<<<<<<< HEAD
<<<<<<< HEAD
=======
    var medalRefreshTrigger by remember(roomId, siteId, roomAccount) { mutableIntStateOf(0) }
    var liveLikeBurstCount by remember(roomId, siteId, roomAccount) { mutableIntStateOf(0) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    var medalRefreshTrigger by remember(roomId, siteId, roomAccount) { mutableIntStateOf(0) }
    var liveLikeBurstCount by remember(roomId, siteId, roomAccount) { mutableIntStateOf(0) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val medalContent = key(roomId, siteId, roomAccount, anchorInfo.uid) {
        if (siteId == "bilibili" && canInteractWithRoom && anchorInfo.uid > 0L) {
            rememberLiveRoomMedalControl(
                userId = roomAccount.mid ?: 0L,
                anchorId = anchorInfo.uid,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                panelVisibleState = panels.medalVisible,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                panelVisibleState = panels.medalVisible,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                panelVisibleState = panels.medalVisible,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                panelVisibleState = panels.medalVisible,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
                onUserClick = onUserClick,
=======
                panelVisibleState = panels.medalVisible,
                onUserClick = onUserClick,
                refreshTrigger = medalRefreshTrigger,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                panelVisibleState = panels.medalVisible,
                onUserClick = onUserClick,
                refreshTrigger = medalRefreshTrigger,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            )
        } else {
            null
        }
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val currentIsRoomLive by rememberUpdatedState(roomInfo.liveStatus == 1)
    val currentIsRoomConfirmedEnded by rememberUpdatedState(successState != null && roomInfo.liveStatus != 1)
    val currentAutoEnterFullscreen by rememberUpdatedState(autoEnterFullscreenEnabled)
    val currentAutoExitFullscreen by rememberUpdatedState(autoExitFullscreenEnabled)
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
    val isPortraitLive = shouldPresentLiveAsPortrait(
        isPortraitStream = roomInfo.isPortrait,
        fullscreenRequested = fullscreenRequested,
        retainLandscapeFullscreen = retainLandscapeFullscreen,
    )
    val liveRoomTitle = roomInfo.title.ifBlank { title }
    val liveCoverForUi = roomInfo.background.ifBlank { roomInfo.cover }
    val currentQualityDesc = successState
        ?.qualityList
        ?.find { it.qn == successState.currentQuality }
        ?.desc
        ?: context.getString(R.string.sm_live_quality_auto)

    // 直播布局只看当前可用窗口，分屏/自由窗口不会沿用物理平板布局。
    val isTablet = windowSizeClass.isTablet
    val isLandscape = configuration.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE
    val isLiveActivityInMultiWindowMode = activity?.let {
        com.android.purebilibili.feature.video.screen.isActivityInMultiWindowOrFloatingMode(
            activity = it,
            displayContext = displayContext,
        )
    } ?: displayContext.isInMultiWindowMode
    val appOrientationPolicy = com.android.purebilibili.core.util.LocalAppOrientationPolicy.current
    val isLiveOrientationDriven =
        appOrientationPolicy != com.android.purebilibili.core.store.AppOrientationPolicy.LOCK_LANDSCAPE &&
            com.android.purebilibili.core.util.shouldUsePhonePlayerOrientation(displayContext) &&
            !displayContext.usesInWindowFullscreen
    val liveRequestedOrientationMode = resolveLiveRequestedOrientationMode(
        displayContext = displayContext,
        isFullscreen = fullscreenRequested,
        isPortraitLive = isPortraitLive,
        isInMultiWindowMode = isLiveActivityInMultiWindowMode,
        appOrientationPolicy = appOrientationPolicy,
    )
    val isFullscreen = shouldPresentLiveFullscreen(
        fullscreenRequested = fullscreenRequested,
        isLandscape = isLandscape,
        orientationMode = liveRequestedOrientationMode,
        waitForOrientationMatch = isLiveOrientationDriven,
    )
    LaunchedEffect(fullscreenRequested, isLandscape, liveRequestedOrientationMode, pipPresentation) {
        if (fullscreenRequested && isLandscape && !pipPresentation &&
            liveRequestedOrientationMode == LiveRequestedOrientationMode.SensorLandscape
        ) {
            retainLandscapeFullscreen = true
        }
    }
    val liveLayoutMode = resolveLiveRoomLayoutMode(
        isLandscape = isLandscape,
        isTablet = isTablet,
        isFullscreen = isFullscreen,
        isPortraitLive = isPortraitLive,
        hasObstructingHinge = hingeAdaptiveInfo.shouldAvoidHinge,
    )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val playerGesturePolicy = LivePlayerGesturePolicy.Shared
    var captureLiveDanmakuTap by remember(roomId, siteId) {
        mutableStateOf<((androidx.compose.ui.geometry.Offset) -> com.android.purebilibili.danmaku.engine.DanmakuClickCapture?)?>(null)
    }
    var liveDanmakuInteractionEnabled by remember(roomId, siteId) { mutableStateOf(true) }
    val liveVisualWorkActive = com.android.purebilibili.core.ui.rememberVisualWorkActive()
    val liveDanmakuSettingsScope = remember(isLandscape) {
        resolveDanmakuSettingsScope(isLandscape = isLandscape)
    }
    val normalDanmakuSettings by remember(context) {
        SettingsManager.getDanmakuSettings(context, DanmakuSettingsScope.PORTRAIT)
    }.collectAsStateWithLifecycle(initialValue = DanmakuSettings())
    val fullscreenDanmakuSettings by remember(context) {
        SettingsManager.getDanmakuSettings(context, DanmakuSettingsScope.LANDSCAPE)
    }.collectAsStateWithLifecycle(initialValue = DanmakuSettings())
    val pendingLiveDanmakuStyles = remember(roomId, siteId, liveDanmakuSettingsScope, isFullscreen) {
        mutableStateMapOf<LiveDanmakuStyleOption, Float>()
    }
    val draggingLiveDanmakuStyles = remember(roomId, siteId, liveDanmakuSettingsScope, isFullscreen, showDanmakuSettingsDialog) {
        mutableStateMapOf<LiveDanmakuStyleOption, Float>()
    }
    // 已提交值保留至存储回流，关闭面板仅丢弃未提交的拖动预览。
    val liveDanmakuStylePreview = pendingLiveDanmakuStyles + draggingLiveDanmakuStyles
    val liveDanmakuWriteMutex = remember { kotlinx.coroutines.sync.Mutex() }
    // 直播字号按普通／全屏选择；其余样式仍沿用当前窗口方向的设置。
    val liveDanmakuSettings = applyLiveDanmakuStylePreview(
        resolveLiveDanmakuSettings(isLandscape, isFullscreen, normalDanmakuSettings, fullscreenDanmakuSettings),
        isFullscreen,
        liveDanmakuStylePreview,
    )
    val liveDanmakuDisplayArea = liveDanmakuSettings.displayArea
    val liveSuperChatEnabled by remember(context) {
        SettingsManager.getLiveSuperChatEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = true)
    LaunchedEffect(liveSuperChatEnabled) { viewModel.setSuperChatEnabled(liveSuperChatEnabled) }
    val liveSuperChatPanelEnabled by remember(context) {
        SettingsManager.getLiveSuperChatPanelEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = true)
    val liveSuperChatFlashEnabled by remember(context) {
        SettingsManager.getLiveSuperChatFlashEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = true)
    val liveSuperChatPersistent by remember(context) {
        SettingsManager.getLiveSuperChatPersistent(context)
    }.collectAsStateWithLifecycle(initialValue = false)
    val savedLiveSuperChatMaxWidthDp by remember(context) {
        SettingsManager.getLiveSuperChatMaxWidthDp(context)
    }.collectAsStateWithLifecycle(initialValue = 360)
    val savedLiveSuperChatOpacity by remember(context) {
        SettingsManager.getLiveSuperChatFlashOpacity(context)
    }.collectAsStateWithLifecycle(initialValue = 1f)
    val savedLiveSuperChatScale by remember(context) {
        SettingsManager.getLiveSuperChatFlashScale(context)
    }.collectAsStateWithLifecycle(initialValue = 1f)
    val liveSuperChatMaxWidthDp = liveDanmakuStylePreview[LiveDanmakuStyleOption.SuperChatWidth]?.roundToInt()
        ?: savedLiveSuperChatMaxWidthDp
    val liveSuperChatOpacity = liveDanmakuStylePreview[LiveDanmakuStyleOption.SuperChatOpacity] ?: savedLiveSuperChatOpacity
    val liveSuperChatScale = liveDanmakuStylePreview[LiveDanmakuStyleOption.SuperChatScale] ?: savedLiveSuperChatScale
    LaunchedEffect(
        normalDanmakuSettings, fullscreenDanmakuSettings, savedLiveSuperChatMaxWidthDp,
        savedLiveSuperChatOpacity, savedLiveSuperChatScale, pendingLiveDanmakuStyles,
    ) {
        pendingLiveDanmakuStyles.entries.toList().forEach { (option, value) ->
            val saved = savedLiveDanmakuStyleValue(
                option, normalDanmakuSettings, fullscreenDanmakuSettings, isLandscape,
                savedLiveSuperChatMaxWidthDp, savedLiveSuperChatOpacity, savedLiveSuperChatScale,
            )
            if (kotlin.math.abs(saved - value) < 0.0001f) pendingLiveDanmakuStyles.remove(option)
        }
    }
    val liveKeyboardControlsEnabled by remember(context) {
        SettingsManager.getLiveKeyboardControlsEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = true)
    LaunchedEffect(liveKeyboardControlsEnabled, liveLayoutMode) {
        if (liveKeyboardControlsEnabled) liveKeyboardFocusRequester.requestFocus()
    }
    val liveDanmakuEnabledPreference by remember(context) {
        SettingsManager.getLiveDanmakuEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = true)
    val pipNoDanmaku by remember(context) {
        SettingsManager.getPipNoDanmakuEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = false)

    // 先请求目标方向，布局按真实窗口方向提交；竖向直播与窗口内全屏保持各自策略。
    fun toggleFullscreen() {
        val targetFullscreen = !fullscreenRequested
        if (!targetFullscreen) showLandscapeInteraction = false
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
    val liveVisualWorkActive = com.android.purebilibili.core.ui.rememberVisualWorkActive()
    val preferences = rememberLiveRoomPreferences(roomId, siteId, isLandscape, isFullscreen)
    LivePreferenceEffects(preferences, viewModel)
    // 先请求目标方向，布局按真实窗口方向提交；竖向直播与窗口内全屏保持各自策略。
    fun toggleFullscreen() {
        val targetFullscreen = !fullscreenRequested
        if (!targetFullscreen) controls.interactionRequested = false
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
        manualFullscreenRequested = targetFullscreen
        manualPortraitHoldActive = !targetFullscreen
        val orientationMode = resolveLiveRequestedOrientationMode(
            displayContext = displayContext,
            isFullscreen = targetFullscreen,
            isPortraitLive = isPortraitLive,
            isInMultiWindowMode = isLiveActivityInMultiWindowMode,
            appOrientationPolicy = appOrientationPolicy,
        )
        retainLandscapeFullscreen = targetFullscreen &&
            orientationMode == LiveRequestedOrientationMode.SensorLandscape &&
            (roomInfo.isVideoOrientationConfirmed || isLandscape)
        val requestedOrientation = orientationMode.toActivityOrientation()
        val effectiveOrientation = if (requestedOrientation == ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE) {
            com.android.purebilibili.feature.video.screen.resolveCurrentExactLandscapeOrientation(
                activity?.requestedOrientation
            ) ?: requestedOrientation
        } else {
            requestedOrientation
        }
        activity?.applyPlayerRequestedOrientation(
            requestedOrientation = effectiveOrientation,
            displayContext = displayContext,
        )
        fullscreenRequested = targetFullscreen
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val currentToggleFullscreen by rememberUpdatedState({ toggleFullscreen() })

    fun toggleLiveDanmaku() {
        val current = successState?.isDanmakuEnabled ?: liveDanmakuEnabledPreference
=======

    fun toggleLiveDanmaku() {
        val current = successState?.isDanmakuEnabled ?: preferences.enabled
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======

    fun toggleLiveDanmaku() {
        val current = successState?.isDanmakuEnabled ?: preferences.enabled
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======

    fun toggleLiveDanmaku() {
        val current = successState?.isDanmakuEnabled ?: preferences.enabled
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======

    fun toggleLiveDanmaku() {
        val current = successState?.isDanmakuEnabled ?: preferences.enabled
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======

    fun toggleLiveDanmaku() {
        val current = successState?.isDanmakuEnabled ?: preferences.enabled
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======

    fun toggleLiveDanmaku() {
        val current = successState?.isDanmakuEnabled ?: preferences.enabled
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val next = !current
        viewModel.setDanmakuEnabled(next)
        coroutineScope.launch { SettingsManager.setLiveDanmakuEnabled(context, next) }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    LaunchedEffect(roomId, liveDanmakuEnabledPreference, successState?.playUrl) {
        if (successState != null) viewModel.setDanmakuEnabled(liveDanmakuEnabledPreference)
=======
    LaunchedEffect(roomId, preferences.enabled, successState?.playUrl) {
        if (successState != null) viewModel.setDanmakuEnabled(preferences.enabled)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    LaunchedEffect(roomId, preferences.enabled, successState?.playUrl) {
        if (successState != null) viewModel.setDanmakuEnabled(preferences.enabled)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    LaunchedEffect(roomId, preferences.enabled, successState?.playUrl) {
        if (successState != null) viewModel.setDanmakuEnabled(preferences.enabled)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    LaunchedEffect(roomId, preferences.enabled, successState?.playUrl) {
        if (successState != null) viewModel.setDanmakuEnabled(preferences.enabled)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    LaunchedEffect(roomId, preferences.enabled, successState?.playUrl) {
        if (successState != null) viewModel.setDanmakuEnabled(preferences.enabled)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    LaunchedEffect(roomId, preferences.enabled, successState?.playUrl) {
        if (successState != null) viewModel.setDanmakuEnabled(preferences.enabled)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }

    fun exitLiveRoom() {
        // The visible back affordance means leave the room. Toggling fullscreen here first
        // briefly selects LandscapeSplit on tablets/foldables and exposes its chat column.
        // System back remains responsible for the conventional exit-fullscreen-first flow.
        // 导航层统一决定转入小窗或停播，按钮与系统返回使用同一退出策略。
        onBack()
    }

    val captureAndShareScreenshot = com.android.purebilibili.feature.video.ui.components.rememberVideoScreenshotAction()
    fun captureLiveScreenshot() {
        val playerView = playerViewRef
        if (playerView == null) {
            showLiveFeedback(context.getString(R.string.sm_live_screenshot_not_ready))
        } else {
            captureAndShareScreenshot(playerView, 0, 0, liveRoomTitle)
        }
    }

    fun copyLiveUrl() {
        val liveUrl = "https://live.bilibili.com/$roomId"
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText(context.getString(R.string.sm_live_room_link_label), liveUrl))
        showLiveFeedback(context.getString(R.string.sm_live_room_link_copied))
    }

    fun shareLiveUrl() {
        val liveUrl = "https://live.bilibili.com/$roomId"
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, liveUrl)
        }
        context.startActivity(Intent.createChooser(sendIntent, context.getString(R.string.sm_live_share_room)))
    }

    fun openLiveUrl() {
        val liveUrl = "https://live.bilibili.com/$roomId"
        if (onOpenWeb != null) onOpenWeb(liveUrl)
        else context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(liveUrl)))
    }

    fun openBlockSettings() {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        if (canInteractWithRoom) showBlockDialog = true
=======
        if (canInteractWithRoom) panels.showBlockDialog = true
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        if (canInteractWithRoom) panels.showBlockDialog = true
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        if (canInteractWithRoom) panels.showBlockDialog = true
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        if (canInteractWithRoom) panels.showBlockDialog = true
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        if (canInteractWithRoom) panels.showBlockDialog = true
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        if (canInteractWithRoom) panels.showBlockDialog = true
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        else showLiveFeedback(context.getString(R.string.sm_live_not_logged_in))
    }

    fun openRedPocket(info: LiveRedPocketInfo) {
        val url = info.h5Url
        if (url.isBlank()) {
            showLiveFeedback(context.getString(R.string.sm_live_red_pocket_unavailable))
            return
        }
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }

    fun shareLiveToMessage() {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        showShareMessageSheet = true
=======
        panels.showShareMessageSheet = true
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        panels.showShareMessageSheet = true
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        panels.showShareMessageSheet = true
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        panels.showShareMessageSheet = true
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        panels.showShareMessageSheet = true
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        panels.showShareMessageSheet = true
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }


    fun addLiveBlockKeyword(keyword: String) {
        val trimmed = keyword.trim()
        if (trimmed.isBlank()) return
        coroutineScope.launch {
            val scope = if (isLandscape) DanmakuSettingsScope.LANDSCAPE else DanmakuSettingsScope.PORTRAIT
            val currentRaw = SettingsManager.getDanmakuBlockRulesRaw(context, scope).first()
            val nextRaw = listOf(currentRaw, trimmed)
                .filter { it.isNotBlank() }
                .joinToString(separator = "\n")
            SettingsManager.setDanmakuBlockRulesRaw(context, nextRaw, scope)
            showLiveFeedback(context.getString(R.string.sm_live_block_word_added))
        }
    }

    fun enterLivePip() {
        if (!showLivePipButton || !canEnterLivePip || pipPresentation) return
        val hostActivity = activity ?: return
        try {
            isPipRequested = true
            miniPlayerManager.updatePlaybackRoutePipRequest(true)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            val sourceRatio = if (liveVideoSize.width > 0 && liveVideoSize.height > 0) {
                liveVideoSize.width * liveVideoSize.pixelWidthHeightRatio / liveVideoSize.height
=======
            val sourceRatio = if (playback.videoSize.width > 0 && playback.videoSize.height > 0) {
                playback.videoSize.width * playback.videoSize.pixelWidthHeightRatio / playback.videoSize.height
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            val sourceRatio = if (playback.videoSize.width > 0 && playback.videoSize.height > 0) {
                playback.videoSize.width * playback.videoSize.pixelWidthHeightRatio / playback.videoSize.height
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            val sourceRatio = if (playback.videoSize.width > 0 && playback.videoSize.height > 0) {
                playback.videoSize.width * playback.videoSize.pixelWidthHeightRatio / playback.videoSize.height
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            val sourceRatio = if (playback.videoSize.width > 0 && playback.videoSize.height > 0) {
                playback.videoSize.width * playback.videoSize.pixelWidthHeightRatio / playback.videoSize.height
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            val sourceRatio = if (playback.videoSize.width > 0 && playback.videoSize.height > 0) {
                playback.videoSize.width * playback.videoSize.pixelWidthHeightRatio / playback.videoSize.height
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            val sourceRatio = if (playback.videoSize.width > 0 && playback.videoSize.height > 0) {
                playback.videoSize.width * playback.videoSize.pixelWidthHeightRatio / playback.videoSize.height
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            } else if (isPortraitLive) 9f / 16f else 16f / 9f
            val pipRatio = sourceRatio.coerceIn(1f / 2.39f, 2.39f)
            val paramsBuilder = android.app.PictureInPictureParams.Builder()
                .setAspectRatio(android.util.Rational((pipRatio * 10_000).roundToInt(), 10_000))
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
                paramsBuilder.setSeamlessResizeEnabled(true)
            }
            if (hostActivity.enterPictureInPictureMode(paramsBuilder.build())) return
        } catch (e: RuntimeException) {
            Logger.w(TAG, "进入画中画失败", e)
        }
        isPipRequested = false
        miniPlayerManager.updatePlaybackRoutePipRequest(false)
        showLiveFeedback(context.getString(R.string.sm_live_pip_failed))
    }

    val likeBulletinController by rememberUpdatedState(
        LocalAppBulletinController.current.takeUnless { pipPresentation },
    )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                is LivePlayerEvent.Toast -> {
                    showLiveFeedback(event.message)
                }
                is LivePlayerEvent.LikeFeedback -> {
                    likeBulletinController.showOrToast(context, event.message)
                }
                is LivePlayerEvent.DanmakuSent -> {
                    if (danmakuDraft.text.trim() == event.message) {
                        danmakuDraft = TextFieldValue("")
                        showSendDanmakuSheet = false
                        showEmoticonSheet = false
                    }
                }
                LivePlayerEvent.EmoticonSent -> {
                    // 表情发送结束同样关闭输入，不能因收起表情面板而重新弹出键盘。
                    showSendDanmakuSheet = false
                    showEmoticonSheet = false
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
    LiveRoomEventEffect(viewModel, panels, showLiveFeedback) { event ->
        likeBulletinController.showOrToast(
            context = context,
            message = event.message,
            tone = com.android.purebilibili.core.ui.components.AppBulletinTone.Success,
            compact = true,
            durationMs = 1_200L,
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

    // 全屏返回先恢复直播间布局。
    LocalNavigationBackHandler(enabled = fullscreenRequested) { toggleFullscreen() }

    DisposableEffect(roomId) {
        miniPlayerManager.resetNavigationFlag()
        CrashReporter.setLastScreen("live_player")
        CrashReporter.markLiveSessionStart(roomId = bilibiliRoomId, title = title, uname = uname)
        CrashReporter.markLivePlaybackStage("screen_enter")
        onDispose {
            CrashReporter.markLiveSessionEnd("screen_dispose")
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // 播放器相关逻辑
    // ... (保持不变)
    val dataSourceFactory = remember(roomId) {
        val sessData = com.android.purebilibili.core.store.TokenManager.sessDataCache ?: ""
        val buvid3 = com.android.purebilibili.core.store.TokenManager.buvid3Cache ?: ""
        val cookies = "SESSDATA=$sessData; buvid3=$buvid3"

        // 直播流切至共享 playbackOkHttpClient，复用 AppDns、Happy Eyeballs、连接池及媒体分流代理策略。
        OkHttpDataSource.Factory(
            okhttp3.Call.Factory { request ->
                com.android.purebilibili.core.network.NetworkModule.playbackOkHttpClient.newCall(request)
            }
        )
            .setDefaultRequestProperties(mapOf(
                "Referer" to "https://live.bilibili.com/$roomId",
                "User-Agent" to "Mozilla/5.0 (Linux; Android 11; Pixel 5) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36",
                "Cookie" to cookies
            ))
    }

    val exoPlayer = remember(dataSourceFactory) {
<<<<<<< HEAD
        // 与视频/番剧/小窗播放器一致：显式声明媒体用途并接管音频焦点，
        // 否则直播忽略用户的 audio_focus_enabled 开关，被其他音频短暂抢占后偶发丢声。
        val handleAudioFocus = SettingsManager.getAudioFocusEnabledSync(context)
        ExoPlayer.Builder(context)
            .setLoadControl(com.android.purebilibili.feature.video.state.createLiveLoadControl())
            .setRenderersFactory(
                androidx.media3.exoplayer.DefaultRenderersFactory(context)
=======
        // 与视频/番剧/小窗播放器一致：统一使用应用音频渲染工厂、音频焦点、拔耳机暂停与唤醒锁策略，
        // 避免熄屏后台听直播断流及缺失响度均衡 / FFmpeg 扩展音频解码。
        val created = ExoPlayer.Builder(context)
            .setLoadControl(com.android.purebilibili.feature.video.state.createLiveLoadControl())
            .setRenderersFactory(
                com.android.purebilibili.core.player.createAppAudioRenderersFactory(context)
                    .setExtensionRendererMode(
                        androidx.media3.exoplayer.DefaultRenderersFactory.EXTENSION_RENDERER_MODE_ON
                    )
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
                    .withAppVideoDecoderPreference(context)
            )
            .setMediaSourceFactory(DefaultMediaSourceFactory(dataSourceFactory))
            // Media3 1.11+ 默认开启动态调度；直播流对低延迟追帧更敏感，显式关闭以保留固定轮询追帧节奏。
            .experimentalSetDynamicSchedulingEnabled(false)
<<<<<<< HEAD
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(C.USAGE_MEDIA)
                    .setContentType(C.AUDIO_CONTENT_TYPE_MOVIE)
                    .build(),
                /* handleAudioFocus= */ handleAudioFocus,
            )
            .setHandleAudioBecomingNoisy(true)
            .build().withAppVideoDecoderDiagnostics(context).apply { playWhenReady = true }
    }
=======
            .applyAppPlaybackDefaults(
                context = context,
                applyFastSeek = false,
            )
            .build()
            .withAppVideoDecoderDiagnostics(context)
            .apply { playWhenReady = true }
        com.android.purebilibili.core.lifecycle.AbandonableResource(created) {
            if (!miniPlayerManager.isPlayerManaged(it)) it.release()
        }
    }.value
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
    val backgroundSession = com.android.purebilibili.feature.video.player.rememberPlayerBackgroundPlaybackSession(exoPlayer, "live:$bilibiliRoomId")
    val backgroundOverride by backgroundSession.selection.collectAsStateWithLifecycle()
    val backgroundPlaybackEnabled = backgroundOverride ?: savedBackgroundPlaybackEnabled
    fun toggleBackgroundPlayback() {
        val newValue = !backgroundPlaybackEnabled
        backgroundSession.select(newValue)
        coroutineScope.launch { backgroundSession.saveIfRemembered(context, newValue) }
        showLiveFeedback(context.getString(if (newValue) R.string.sm_live_bg_play_on else R.string.sm_live_bg_play_off))
    }
=======
    val exoPlayer = rememberLivePlayer(roomId, miniPlayerManager)
    val backgroundSession = com.android.purebilibili.feature.video.player.rememberPlayerBackgroundPlaybackSession(exoPlayer, "live:$bilibiliRoomId")
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val exoPlayer = rememberLivePlayer(roomId, miniPlayerManager)
    val backgroundSession = com.android.purebilibili.feature.video.player.rememberPlayerBackgroundPlaybackSession(exoPlayer, "live:$bilibiliRoomId")
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val exoPlayer = rememberLivePlayer(roomId, miniPlayerManager)
    val backgroundSession = com.android.purebilibili.feature.video.player.rememberPlayerBackgroundPlaybackSession(exoPlayer, "live:$bilibiliRoomId")
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val exoPlayer = rememberLivePlayer(roomId, miniPlayerManager)
    val backgroundSession = com.android.purebilibili.feature.video.player.rememberPlayerBackgroundPlaybackSession(exoPlayer, "live:$bilibiliRoomId")
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
    com.android.purebilibili.feature.video.screen.VideoDetailKeepScreenOnEffect(
        window = activity?.window,
        player = exoPlayer,
    )
    val liveHdrSurfaceRequired = com.android.purebilibili.feature.video.ui.components.rememberVideoSurfaceHdrRequired(exoPlayer)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // 横竖屏播放器共用玻璃采样与纹理请求；关闭玻璃后不改变原生控件布局。
    val livePageGlassSupported =
        com.android.purebilibili.core.ui.LocalAppThemeConfig.current.liquidGlassEnabled &&
            com.android.purebilibili.core.ui.blur.shouldAllowHomeChromeLiquidGlass(android.os.Build.VERSION.SDK_INT) &&
            !liveHdrSurfaceRequired && !isLiveAudioOnly && !pipPresentation
    var retainedLiveGlassTexture by remember(roomId, siteId) { mutableStateOf(false) }
    LaunchedEffect(livePageGlassSupported) {
        if (livePageGlassSupported) retainedLiveGlassTexture = true
    }
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val exoPlayer = rememberLivePlayer(roomId, miniPlayerManager)
    val backgroundSession = com.android.purebilibili.feature.video.player.rememberPlayerBackgroundPlaybackSession(exoPlayer, "live:$bilibiliRoomId")
    com.android.purebilibili.feature.video.screen.VideoDetailKeepScreenOnEffect(
        window = activity?.window,
        player = exoPlayer,
        enabled = !isLiveAudioOnly,
    )
    val liveHdrSurfaceRequired = com.android.purebilibili.feature.video.ui.components.rememberVideoSurfaceHdrRequired(exoPlayer)
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    // 横竖屏播放器共用玻璃采样；关闭玻璃后不改变原生控件布局。
    val liveGlassRuntimeSupported =
        com.android.purebilibili.core.ui.blur.shouldAllowHomeChromeLiquidGlass(android.os.Build.VERSION.SDK_INT) &&
            !liveHdrSurfaceRequired && !isLiveAudioOnly && !pipPresentation
    val livePageGlassSupported =
        com.android.purebilibili.core.ui.LocalAppThemeConfig.current.liquidGlassEnabled &&
            liveGlassRuntimeSupported
    val liveBackdropSupported =
        (com.android.purebilibili.core.ui.LocalAppThemeConfig.current.liquidGlassEnabled ||
            com.android.purebilibili.core.ui.LocalAppThemeConfig.current.popupGlassEnabled) &&
            liveGlassRuntimeSupported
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
    val liveHostLifecycleState by lifecycleOwner.lifecycle.currentStateAsState()
    LaunchedEffect(liveHostLifecycleState, pipPresentation, exoPlayer) {
        // 从系统小窗直接关闭时，页面已经暂停，需在窗口结束后重新应用后台播放开关。
        if (liveHostLifecycleState == Lifecycle.State.CREATED && !pipPresentation &&
            !miniPlayerManager.isMiniMode && !miniPlayerManager.shouldContinueBackgroundAudio() &&
            exoPlayer.playWhenReady
        ) {
            resumePlaybackOnForeground = true
            exoPlayer.pause()
            viewModel.setLivePlaybackRequested(false)
        }
    }
    val livePageActive = LocalVisualWorkAllowed.current
<<<<<<< HEAD
<<<<<<< HEAD
    val liveDanmakuInVisibleMultiWindow = shouldKeepLiveDanmakuActiveInMultiWindow(
        pageActive = livePageActive,
        lifecycleState = liveHostLifecycleState,
        inMultiWindowPlayback = rememberIsInMultiWindowPlaybackMode(),
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val liveInMultiWindowPlayback = rememberIsInMultiWindowPlaybackMode() ||
        (isLiveActivityInMultiWindowMode && !pipPresentation)
    val liveDanmakuInVisibleMultiWindow = shouldKeepLiveDanmakuActiveInMultiWindow(
        pageActive = livePageActive,
        lifecycleState = liveHostLifecycleState,
        inMultiWindowPlayback = liveInMultiWindowPlayback,
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )
    val liveChatWorkActive = liveVisualWorkActive || liveDanmakuInVisibleMultiWindow
    val landscapeInteractionAvailable = isLandscape &&
        (isFullscreen || liveLayoutMode == LiveRoomLayoutMode.LandscapeOverlay)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val landscapeInteractionVisible = showLandscapeInteraction && landscapeInteractionAvailable &&
        liveChatWorkActive && !miniPlayerManager.isMiniMode && !pipPresentation &&
        liveDanmakuInteractionEnabled
    LocalNavigationBackHandler(enabled = landscapeInteractionVisible) { showLandscapeInteraction = false }
    var liveBackdropRequired by remember(roomId, siteId) { mutableStateOf(true) }
    val liveNavigationScope = com.android.purebilibili.core.ui.LocalVideoDetailNavigationTransitionScope.current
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
    val landscapeInteractionVisible = controls.interactionRequested && landscapeInteractionAvailable &&
        liveChatWorkActive && !miniPlayerManager.isMiniMode && !pipPresentation &&
        controls.danmakuInteractive
    LocalNavigationBackHandler(enabled = landscapeInteractionVisible) { controls.interactionRequested = false }
    val liveNavigationScope = com.android.purebilibili.core.ui.LocalVideoDetailNavigationTransitionScope.current
    val keepLiveDanmakuForReturn = liveNavigationScope?.let {
        shouldKeepPlayerDanmakuWorkForReturn(it.gestureActive, it.isRemoving)
    } == true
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
    val liveTransitionCapturePaused by remember(liveNavigationScope) {
        derivedStateOf {
            liveNavigationScope?.let {
                it.isRunning || it.isRemoving || it.relativeDepth != 0f
            } == true
        }
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val useTextureSurfaceForLivePlayer = com.android.purebilibili.feature.video.ui.section.shouldUsePlayerPageTexture(
        glassSupported = livePageGlassSupported,
        retainedGlassTexture = retainedLiveGlassTexture,
        hdr = liveHdrSurfaceRequired,
        existingTextureRequest = shouldUseTextureSurfaceForLivePlayer(
            hasSharedTransitionScope = sharedTransitionScope != null,
            hasAnimatedVisibilityScope = animatedVisibilityScope != null,
            requiresHdrSurfaceOutput = liveHdrSurfaceRequired,
            hasContainerTransition = LocalLiveCardContainerActive.current,
        ),
    )
    val livePlayerBackdrop = remember { PlayerPageBackdropCapture() }
    val hasLiveTextureView = playerViewRef?.videoSurfaceView is android.view.TextureView
    PlayerPageBackdropCaptureEffect(
        capture = livePlayerBackdrop,
        glassSupported = livePageGlassSupported && hasLiveTextureView,
        visualWorkActive = liveVisualWorkActive,
        miniMode = miniPlayerManager.isMiniMode,
        overlaysSuppressed = liveTransitionCapturePaused || !sharedSurfaceVisible ||
            com.android.purebilibili.core.ui.performance.isLowBlurBudgetForced(),
        requestCapture = { liveBackdropRequired || landscapeInteractionVisible },
        hasTextureView = { hasLiveTextureView },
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
    val liveFreeDragRegion = com.android.purebilibili.navigation3.LocalVideoFreeDragRegionState.current
    val liveFreeDragNestedScrollObserver = remember(liveFreeDragRegion) {
        liveFreeDragRegion?.let {
            com.android.purebilibili.navigation3.createVideoFreeDragNestedScrollObserver(it)
        }
    }
    val hasContainerTransition = LocalLiveCardContainerActive.current
    val hasFreeDragDestination = liveFreeDragRegion != null
    val sessionTextureRequest = remember(
        roomId,
        siteId,
        hasFreeDragDestination,
        sharedTransitionScope != null,
        animatedVisibilityScope != null,
        hasContainerTransition,
    ) {
        hasFreeDragDestination || shouldUseTextureSurfaceForLivePlayer(
            hasSharedTransitionScope = sharedTransitionScope != null,
            hasAnimatedVisibilityScope = animatedVisibilityScope != null,
            hasContainerTransition = hasContainerTransition,
        )
    }
    val useTextureSurfaceForLivePlayer = com.android.purebilibili.feature.video.ui.section.shouldUsePlayerPageTexture(
        hdr = liveHdrSurfaceRequired,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        glassSupported = livePageGlassSupported,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        glassSupported = livePageGlassSupported,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        glassSupported = livePageGlassSupported,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        existingTextureRequest = sessionTextureRequest && !liveHdrSurfaceRequired,
    )
    val effectiveSharedSurfaceVisible =
        com.android.purebilibili.navigation3.resolveEffectiveSharedSurfaceVisible(
            sharedSurfaceVisible = sharedSurfaceVisible,
            sharedTextureSurfaceVisible = sharedTextureSurfaceVisible,
            useTextureSurface = useTextureSurfaceForLivePlayer && !isLiveAudioOnly,
            anime4kActive = false,
            firstFrameReady = playback.firstFrameReady,
        )
    val sharedLiveTextureState =
        com.android.purebilibili.navigation3.LocalNavigationSharedLiveTextureState.current
    val liveTextureMorphReady = !isFullscreen &&
        !pipPresentation &&
        !isLiveAudioOnly &&
        useTextureSurfaceForLivePlayer &&
        effectiveSharedSurfaceVisible &&
        playback.firstFrameReady
    SideEffect {
        sharedLiveTextureState?.active = liveTextureMorphReady
    }
    DisposableEffect(sharedLiveTextureState) {
        onDispose {
            sharedLiveTextureState?.active = false
        }
    }
    val livePlayerBackdrop = remember { PlayerPageBackdropCapture() }
    val glassMenuActive = com.android.purebilibili.core.ui.components.LocalAppGlassMenuActive.current
    PlayerPageBackdropCaptureEffect(
        capture = livePlayerBackdrop,
        glassSupported = liveBackdropSupported,
        visualWorkActive = liveVisualWorkActive,
        miniMode = miniPlayerManager.isMiniMode,
        overlaysSuppressed = liveTransitionCapturePaused || !effectiveSharedSurfaceVisible ||
            com.android.purebilibili.core.ui.performance.isLowBlurBudgetForced(),
        requestCapture = { controls.backdropRequired || landscapeInteractionVisible || glassMenuActive },
        hasTextureView = { playerViewRef?.videoSurfaceView is android.view.TextureView },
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
        drawVideoDirectly = true,
    )

    val liveCover = liveCoverForUi
    val liveTitle = liveRoomTitle
    LiveRoomAudioTimerAndNearbyEffects(
        context = context,
        activity = activity,
        exoPlayer = exoPlayer,
        viewModel = viewModel,
        miniPlayerManager = miniPlayerManager,
        playerViewRefProvider = { playerViewRef },
        isLiveAudioOnly = isLiveAudioOnly,
        trackSelectionBeforeAudioOnlyProvider = { trackSelectionBeforeAudioOnly },
        onTrackSelectionBeforeAudioOnlyChange = { trackSelectionBeforeAudioOnly = it },
        shutdownAtMillis = shutdownAtMillis,
        shutdownExitsApp = shutdownExitsApp,
        onShutdownTimerFired = {
            shutdownAtMillis = null
            shutdownMinutes = null
            resumePlaybackOnForeground = false
        },
        showLiveFeedback = showLiveFeedback,
        bilibiliRoomId = bilibiliRoomId,
        liveTitle = liveTitle,
        liveCover = liveCover,
        uname = uname,
        siteId = siteId,
        successState = successState,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        liveDanmakuEnabledPreference = liveDanmakuEnabledPreference,
        currentQualityDesc = currentQualityDesc,
    )

    // ... (播放监听与 URL 管理保持不变)

    // 播放状态监听
    val playUrl = (uiState as? LivePlayerState.Success)?.playUrl
    val currentPlaybackRevision = successState?.playbackRevision ?: 0L
    val currentPlayUrlState by rememberUpdatedState(playUrl)
    val currentPlaybackRevisionState by rememberUpdatedState(currentPlaybackRevision)
    var livePlayWhenReady by remember(exoPlayer) { mutableStateOf(exoPlayer.playWhenReady) }
    var liveReadySourceKey by remember(exoPlayer) { mutableStateOf<Pair<String, Long>?>(null) }
    val hasPlaybackReadyForCurrentSource =
        !playUrl.isNullOrEmpty() && liveReadySourceKey == (playUrl to currentPlaybackRevision)

    DisposableEffect(exoPlayer) {
        val listener = object : Player.Listener {
            override fun onVideoSizeChanged(videoSize: androidx.media3.common.VideoSize) {
                liveVideoSize = videoSize
                viewModel.updateVideoOrientation(videoSize.width, videoSize.height, videoSize.pixelWidthHeightRatio)
            }

            override fun onRenderedFirstFrame() {
                currentPlayUrlState?.takeIf { it.isNotEmpty() }?.let { activeUrl ->
                    liveReadySourceKey = activeUrl to currentPlaybackRevisionState
                }
                viewModel.onFirstFrameRendered()
                CrashReporter.markLivePlaybackStage("first_frame_rendered")
                Logger.d("LiveStartup", "room=$bilibiliRoomId stage=first_frame rev=$currentPlaybackRevisionState")
            }

            override fun onPlayerError(error: androidx.media3.common.PlaybackException) {
                val httpResponseCode = generateSequence<Throwable>(error) { it.cause }
                    .filterIsInstance<androidx.media3.datasource.HttpDataSource.InvalidResponseCodeException>()
                    .firstOrNull()
                    ?.responseCode
                when (resolveLivePlaybackErrorRecovery(error.errorCode, httpResponseCode)) {
                    LivePlaybackErrorRecovery.SEEK_TO_LIVE_EDGE -> {
                        CrashReporter.markLivePlaybackStage("recover_live_edge")
                        Logger.w(TAG, "直播播放落后于可用窗口，回到直播边缘")
                        exoPlayer.seekToDefaultPosition()
                        exoPlayer.prepare()
                    }
                    LivePlaybackErrorRecovery.TRY_NEXT_SOURCE -> {
                        CrashReporter.markLivePlaybackStage("recover_next_source")
                        Logger.w(
                            TAG,
                            localizedString(R.string.w12_live_source_failed_switch_fmt, localizedString(R.string.w12_live_source_failed_switch_fmt, "直播源播放失败，切换备用线路：code=${httpResponseCode ?: error.errorCode}", (httpResponseCode ?: error.errorCode).toString()), (httpResponseCode ?: error.errorCode).toString())
                        )
                        viewModel.tryNextUrl()
                    }
                    LivePlaybackErrorRecovery.NONE -> {
                        Logger.e(TAG, "ExoPlayer Error: ${error.message}")
                        CrashReporter.markLivePlaybackStage("player_error")
                        CrashReporter.reportLiveError(
                            roomId = bilibiliRoomId,
                            errorType = "exo_player_error",
                            errorMessage = error.message ?: "unknown",
                            exception = error
                        )
                    }
                }
            }
            override fun onIsPlayingChanged(playing: Boolean) {
                isPlaying = playing
                if (playing) {
                    currentPlayUrlState?.takeIf { it.isNotEmpty() }?.let { activeUrl ->
                        liveReadySourceKey = activeUrl to currentPlaybackRevisionState
                    }
                    viewModel.onPlaybackStarted()
                    if (currentAutoEnterFullscreen && !didAutoEnterFullscreen) {
                        didAutoEnterFullscreen = true
                        if (!fullscreenRequested) currentToggleFullscreen()
                    }
                }
                CrashReporter.markLivePlaybackStage(if (playing) "playing" else "not_playing")
            }
            override fun onPlayWhenReadyChanged(playWhenReady: Boolean, reason: Int) {
                livePlayWhenReady = playWhenReady
                viewModel.setLivePlaybackRequested(playWhenReady)
            }
            // 📺 [新增] 直播流结束时自动关闭小窗
            override fun onPlaybackStateChanged(playbackState: Int) {
                if (playbackState == Player.STATE_READY) {
                    currentPlayUrlState?.takeIf { it.isNotEmpty() }?.let { activeUrl ->
                        liveReadySourceKey = activeUrl to currentPlaybackRevisionState
                    }
                }
                val isMiniLiveMode = miniPlayerManager.isMiniMode && miniPlayerManager.isLiveMode
                if (playbackState == Player.STATE_ENDED && isMiniLiveMode) {
                    Logger.d(TAG, "📺 直播流结束，自动关闭小窗")
                    miniPlayerManager.dismiss()
                } else if (shouldRecoverUnexpectedLiveEnd(
                        playbackState = playbackState,
                        playWhenReady = exoPlayer.playWhenReady,
                        isRoomLive = currentIsRoomLive,
                        isMiniLiveMode = isMiniLiveMode
                    )
                ) {
                    Logger.w(TAG, "直播流意外结束，尝试切换播放源")
                    viewModel.tryNextUrl()
                } else if (shouldAutoExitLiveFullscreenOnEnded(
                        playbackState = playbackState,
                        autoExitFullscreenEnabled = currentAutoExitFullscreen,
                        isRoomConfirmedEnded = currentIsRoomConfirmedEnded,
                        fullscreenRequested = fullscreenRequested,
                    )
                ) {
                    currentToggleFullscreen()
                }
            }
        }
        exoPlayer.addListener(listener)
        onDispose { exoPlayer.removeListener(listener) }
    }

    // 慢源首帧等待预算：连得上但迟迟不出首帧且仍有备用线路时主动换源，避免死等 15s 读超时。
    LaunchedEffect(
        exoPlayer,
        playUrl,
        currentPlaybackRevision,
        livePlayWhenReady,
        hasPlaybackReadyForCurrentSource,
    ) {
        if (!shouldScheduleLiveFirstFrameTimeout(
                playUrl = playUrl,
                playWhenReady = livePlayWhenReady,
                hasPlaybackReady = hasPlaybackReadyForCurrentSource,
                hasAlternativeSource = viewModel.hasAlternativeLiveSource(),
            )
        ) {
            return@LaunchedEffect
        }
        kotlinx.coroutines.delay(LIVE_FIRST_FRAME_TIMEOUT_MS)
        if (exoPlayer.playWhenReady &&
            exoPlayer.playbackState != Player.STATE_READY &&
            !exoPlayer.isPlaying &&
            viewModel.hasAlternativeLiveSource()
        ) {
            CrashReporter.markLivePlaybackStage("recover_first_frame_timeout")
            Logger.w(
                "LiveStartup",
                "room=$bilibiliRoomId stage=first_frame_timeout_switch rev=$currentPlaybackRevision timeoutMs=$LIVE_FIRST_FRAME_TIMEOUT_MS"
            )
            viewModel.tryNextUrl()
        }
    }

    // 播放 URL 管理
    LaunchedEffect(siteId, roomId) {
        val savedQuality = SettingsManager.getLivePreferredQuality(
            context, com.android.purebilibili.core.util.NetworkUtils.isWifi(context),
        ).first()
        viewModel.loadLiveStream(bilibiliRoomId, qn = savedQuality)
    }
    // 刷新地址即使返回相同 URL，也需要重新 prepare 已失败的播放源。
    LaunchedEffect(exoPlayer, playUrl, successState?.playbackRevision) {
        if (!playUrl.isNullOrEmpty()) {
            CrashReporter.markLivePlaybackStage("prepare_media_source")
            try {
                // 交给已配置的 DefaultMediaSourceFactory 按 URL/响应识别 HLS、fMP4 或 FLV；
                // 非 m3u8 地址不再被一律强制标记成 FLV。
                exoPlayer.setMediaItem(MediaItem.fromUri(playUrl))
                exoPlayer.prepare()
                miniPlayerManager.updateMediaMetadata(
                    title = liveTitle.ifBlank { context.getString(R.string.sm_live_status_streaming) },
                    artist = uname.ifBlank { context.getString(R.string.sm_live_generic) },
                    coverUrl = liveCover
                )
                CrashReporter.markLivePlaybackStage("media_source_prepared")
            } catch (e: Exception) {
                Logger.e(TAG, "Play failed", e)
                CrashReporter.markLivePlaybackStage("prepare_media_source_failed")
                CrashReporter.reportLiveError(
                    roomId = bilibiliRoomId,
                    errorType = "media_prepare_failed",
                    errorMessage = e.message ?: "play failed",
                    exception = e
                )
            }
            // 埋点
            AnalyticsHelper.logLivePlay(bilibiliRoomId, title, uname)
        } else {
            exoPlayer.stop()
            exoPlayer.clearMediaItems()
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
        liveDanmakuEnabledPreference = preferences.enabled,
        currentQualityDesc = currentQualityDesc,
    )

    LiveRoomPlaybackEffects(
        exoPlayer, viewModel, miniPlayerManager, playback, playerViewRefState,
        livePlayerBackdrop, liveHdrSurfaceRequired, successState, roomId, siteId,
        title, uname, fullscreenRequested, ::toggleFullscreen,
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

    LivePlaybackWindowLifecycleEffect(
        lifecycleOwner = lifecycleOwner,
        activity = activity,
        exoPlayer = exoPlayer,
        miniPlayerManager = miniPlayerManager,
        viewModel = viewModel,
        isLiveAudioOnly = isLiveAudioOnly,
        bilibiliRoomId = bilibiliRoomId,
        fullscreenRequested = { fullscreenRequested },
        isPipRequestedState = isPipRequestedState,
        resumePlaybackOnForegroundState = resumePlaybackOnForegroundState,
        playerViewRefState = playerViewRefState,
    )

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // 横屏时隐藏系统栏
    val hideGlobalStatusBar = com.android.purebilibili.core.ui.LocalHideGlobalStatusBar.current
    LaunchedEffect(isLandscape, liveLayoutMode, isFullscreen, hideGlobalStatusBar) {
        val window = activity?.window ?: return@LaunchedEffect
        val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)
        windowInsetsController.isAppearanceLightStatusBars = false
        windowInsetsController.isAppearanceLightNavigationBars = false

        if (
            liveLayoutMode == LiveRoomLayoutMode.LandscapeOverlay ||
            (liveLayoutMode == LiveRoomLayoutMode.PortraitVerticalOverlay && isFullscreen)
        ) {
            // 隐藏状态栏和导航栏
            windowInsetsController.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            windowInsetsController.hide(WindowInsetsCompat.Type.systemBars())
        } else {
            // 恢复显示
            com.android.purebilibili.core.ui.showSystemBarsRespectingGlobalPolicy(
                insetsController = windowInsetsController,
                hideGlobalStatusBar = hideGlobalStatusBar,
            )
        }
    }

    val hideGlobalStatusBarOnExit = com.android.purebilibili.core.ui.LocalHideGlobalStatusBar.current
    //  [修复] 离开直播间时恢复系统栏：横屏沉浸只由上方 LaunchedEffect 的翻转分支解除，
    //  此前 onDispose 不恢复，经小窗/深链等非翻转路径离开会泄漏隐藏的系统栏。
    DisposableEffect(activity, hideGlobalStatusBarOnExit) {
        val roomWindow = activity?.window
        val barController = roomWindow?.let { WindowCompat.getInsetsController(it, it.decorView) }
        val previousLightStatus = barController?.isAppearanceLightStatusBars
        val previousLightNavigation = barController?.isAppearanceLightNavigationBars
        onDispose {
            val exitWindow = activity?.window ?: return@onDispose
            val exitController = WindowCompat.getInsetsController(exitWindow, exitWindow.decorView)
            com.android.purebilibili.core.ui.showSystemBarsRespectingGlobalPolicy(
                insetsController = exitController,
                hideGlobalStatusBar = hideGlobalStatusBarOnExit,
            )
            previousLightStatus?.let { exitController.isAppearanceLightStatusBars = it }
            previousLightNavigation?.let { exitController.isAppearanceLightNavigationBars = it }
        }
    }

=======
    LiveRoomSystemBars(activity, isLandscape, liveLayoutMode, isFullscreen)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    LiveRoomSystemBars(activity, isLandscape, liveLayoutMode, isFullscreen)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    LiveRoomSystemBars(activity, isLandscape, liveLayoutMode, isFullscreen)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    LiveRoomSystemBars(activity, isLandscape, liveLayoutMode, isFullscreen)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    LiveRoomSystemBars(activity, isLandscape, liveLayoutMode, isFullscreen)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    LiveRoomSystemBars(activity, isLandscape, liveLayoutMode, isFullscreen)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    LiveRoomOrientationEffects(
        activity = activity,
        displayContext = displayContext,
        appOrientationPolicy = appOrientationPolicy,
        liveRequestedOrientationMode = liveRequestedOrientationMode,
        pipPresentation = pipPresentation,
        isPortraitLive = isPortraitLive,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        isScreenLocked = isScreenLocked,
        autoRotateEnabled = autoRotateEnabled,
        systemAutoRotateEnabled = systemAutoRotateEnabled,
=======
        isScreenLocked = controls.locked,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        isScreenLocked = controls.locked,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        isScreenLocked = controls.locked,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        isScreenLocked = controls.locked,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        isScreenLocked = controls.locked,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        isScreenLocked = controls.locked,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        isLiveOrientationDriven = isLiveOrientationDriven,
        isFullscreen = isFullscreen,
        manualFullscreenRequested = manualFullscreenRequested,
        manualPortraitHoldActive = manualPortraitHoldActive,
        isLiveActivityInMultiWindowMode = isLiveActivityInMultiWindowMode,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        landscapeHoldEnabled = landscapeHoldEnabled,
        rotationSensitivity = rotationSensitivity,
        onReleaseManualPortraitHold = { manualPortraitHoldActive = false },
        onSensorEnterLandscape = { fullscreenRequested = true },
        onSensorExitToPortrait = {
            showLandscapeInteraction = false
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
        onReleaseManualPortraitHold = { manualPortraitHoldActive = false },
        onSensorEnterLandscape = { fullscreenRequested = true },
        onSensorExitToPortrait = {
            controls.interactionRequested = false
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
            retainLandscapeFullscreen = false
            fullscreenRequested = false
        },
    )

    // 布局结构
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val superChatOverlayEnabled = liveSuperChatEnabled && liveSuperChatFlashEnabled
=======
    val superChatOverlayEnabled = preferences.superChatEnabled && preferences.flashEnabled
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    val superChatOverlayEnabled = preferences.superChatEnabled && preferences.flashEnabled
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    val superChatOverlayEnabled = preferences.superChatEnabled && preferences.flashEnabled
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    val superChatOverlayEnabled = preferences.superChatEnabled && preferences.flashEnabled
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    val superChatOverlayEnabled = preferences.superChatEnabled && preferences.flashEnabled
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val superChatOverlayEnabled = preferences.superChatEnabled && preferences.flashEnabled
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val showFullscreenSuperChat = shouldShowLiveSuperChatFlash(
        showMediaOverlays = isFullscreen && !pipPresentation && successState != null,
        isLandscape = isLandscape,
        isDanmakuEnabled = successState?.isDanmakuEnabled == true,
        flashEnabled = superChatOverlayEnabled,
    )
    val onSuperChatCountdownPauseChange: (LiveDanmakuItem, Boolean) -> Unit = { item, paused ->
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        viewModel.setSuperChatMenuOpen(bilibiliRoomId, item.superChatId, paused)
    }
    val onSuperChatReport: (LiveDanmakuItem) -> Unit = { item ->
        if (canInteractWithRoom) reportTarget = item
        else showLiveFeedback(context.getString(R.string.sm_live_not_logged_in))
    }
    var superChatDialogWindow by remember(roomId, siteId) { mutableStateOf<WindowInfo?>(null) }
    val onSuperChatDialogWindowChanged: (WindowInfo, Boolean) -> Unit = remember(roomId, siteId) {
        { window, attached ->
            if (attached) superChatDialogWindow = window
            else if (superChatDialogWindow === window) superChatDialogWindow = null
        }
    }
    var chatMenuWindow by remember(roomId, siteId) { mutableStateOf<WindowInfo?>(null) }
    val onChatMenuWindowChanged: (WindowInfo, Boolean) -> Unit = remember(roomId, siteId) {
        { window, attached ->
            if (attached) chatMenuWindow = window
            else if (chatMenuWindow === window) chatMenuWindow = null
        }
    }
    // 房间内的原生菜单和醒目留言窗口可以接管焦点，画面仍在可见的直播页面内。
    val liveDanmakuVisualWorkActive = liveChatWorkActive ||
        shouldRunVisualWork(
            pageActive = livePageActive,
            resumed = liveHostLifecycleState.isAtLeast(Lifecycle.State.RESUMED),
            focused = superChatDialogWindow?.isWindowFocused == true || chatMenuWindow?.isWindowFocused == true,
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
        viewModel.setSuperChatMenuOpen(successState?.roomInfo?.roomId?.takeIf { it > 0L } ?: bilibiliRoomId, item.superChatId, paused)
    }
    val onSuperChatReport: (LiveDanmakuItem) -> Unit = { item ->
        if (canInteractWithRoom) panels.reportTarget = item
        else showLiveFeedback(context.getString(R.string.sm_live_not_logged_in))
    }
<<<<<<< HEAD
<<<<<<< HEAD
    // 房间内的原生菜单和醒目留言窗口可以接管焦点，画面仍在可见的直播页面内。
    val liveDanmakuVisualWorkActive = {
        keepLiveDanmakuForReturn || liveChatWorkActive || shouldRunVisualWork(
            pageActive = livePageActive,
            resumed = liveHostLifecycleState.isAtLeast(Lifecycle.State.RESUMED),
            focused = panels.chatWindowFocused,
        )
    }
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
    // 弹幕是画面内容，打开菜单/弹层或在系统分屏/自由小窗可见时不因失焦暂停，进后台后停止。
    val liveDanmakuVisualWorkActive = {
        com.android.purebilibili.feature.video.ui.overlay.shouldRunLiveDanmakuRenderWork(
            pageActive = livePageActive,
            lifecycleState = liveHostLifecycleState,
            isInPipMode = pipPresentation,
            inMultiWindowPlayback = liveInMultiWindowPlayback,
            keepForReturn = keepLiveDanmakuForReturn,
        )
    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    val superChatStrip: @Composable (Modifier) -> Unit = { modifier ->
        key(roomId, siteId) {
            LiveRoomUpdates(viewModel.superChatItems) { items ->
                LiveSuperChatStrip(
                    items = items,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    persistent = liveSuperChatPersistent,
                    countdownEnabled = !miniPlayerManager.isMiniMode,
                    remainingSeconds = viewModel::superChatRemainingSeconds,
                    maxCardWidthDp = liveSuperChatMaxWidthDp,
                    opacity = liveSuperChatOpacity,
                    scale = liveSuperChatScale,
                    onUserClick = onUserClick,
                    onReport = onSuperChatReport,
                    onCountdownPauseChange = onSuperChatCountdownPauseChange,
                    onDialogWindowChanged = onSuperChatDialogWindowChanged,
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
                    persistent = preferences.persistent,
                    countdownEnabled = !miniPlayerManager.isMiniMode,
                    remainingSeconds = viewModel::superChatRemainingSeconds,
                    maxCardWidthDp = preferences.flashStyle.value.width,
                    opacity = preferences.flashStyle.value.opacity,
                    scale = preferences.flashStyle.value.scale,
                    onUserClick = onUserClick,
                    onReport = onSuperChatReport,
                    onCountdownPauseChange = onSuperChatCountdownPauseChange,
                    onDialogWindowChanged = panels::onSuperChatWindow,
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
                    modifier = modifier,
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
    val playerContent = @Composable {
<<<<<<< HEAD
=======
        val liveDesktopPointerState = rememberVideoPlayerDesktopPointerState()
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(roomColorTokens.baseBackgroundColor)
<<<<<<< HEAD
=======
                .withBasicDesktopPlayerPointerInteractions(
                    pointerState = liveDesktopPointerState,
                    player = exoPlayer,
                    isFullscreen = isFullscreen,
                    isScreenLocked = isScreenLocked,
                    isInPipMode = pipPresentation,
                    controlsVisible = true,
                    hasActiveOverlay = showDanmakuSettingsDialog || showStreamSourceSheet ||
                        showVolumeDialog || showPlaybackPreferences || showPlayerInfoDialog ||
                        showShutdownTimerDialog || showContributionRankSheet,
                    allowSeek = false,
                )
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
                .then(
                    if (useTextureSurfaceForLivePlayer && sharedTransitionScope != null && animatedVisibilityScope != null) {
                        with(sharedTransitionScope) {
                            Modifier.sharedElement(
                                sharedContentState = rememberSharedContentState(key = com.android.purebilibili.core.ui.transition.liveCoverSharedElementKey(bilibiliRoomId)),
                                animatedVisibilityScope = animatedVisibilityScope
                            )
                        }
                    } else Modifier
                )
        ) {
            // Video View：全屏悬停态收进上半屏，控制条留于下半屏触控区。
            val liveTabletopFullscreen = isFullscreen && !pipPresentation &&
                hingeAdaptiveInfo.posture == AppFoldPosture.Tabletop
            Box(
                modifier = Modifier
                    .tabletopUpperViewportLayout(
                        enabled = liveTabletopFullscreen,
                        adaptiveInfo = hingeAdaptiveInfo,
                    )
                    .fillMaxSize()
                    .clipToBounds()
                    .then(livePlayerBackdrop.videoModifier),
                contentAlignment = if (liveLayoutMode == LiveRoomLayoutMode.PortraitVerticalOverlay && !isFullscreen) Alignment.TopCenter else Alignment.Center
            ) {
                val viewportAspectRatio = videoAspectRatio
                val displayVideoSize = remember(liveVideoSize) {
                    androidx.media3.common.VideoSize(
                        (liveVideoSize.width * liveVideoSize.pixelWidthHeightRatio).roundToInt(),
                        liveVideoSize.height,
                    )
                }
                val viewportModifier = Modifier
                    .graphicsLayer {
                        scaleX = videoScale
                        scaleY = videoScale
                    }
                    .playerOutputViewport(viewportAspectRatio, displayVideoSize)

                com.android.purebilibili.core.ui.foldable.ReportActiveFoldableSurfaceView(
                    active = !useTextureSurfaceForLivePlayer,
                )
                key(exoPlayer, useTextureSurfaceForLivePlayer) {
                    AndroidView(
                        factory = { ctx ->
                            createVideoPlayerView(ctx, useTextureSurfaceForLivePlayer).apply {
                                if (!useTextureSurfaceForLivePlayer) setEnableComposeSurfaceSyncWorkaround(true)
                                player = if (shouldBindLivePlayerViewForAudioOnly(isLiveAudioOnly)) exoPlayer else null
                                useController = false
                                setShowBuffering(PlayerView.SHOW_BUFFERING_NEVER)
                                resizeMode = viewportAspectRatio.playerResizeMode
                                layoutParams = FrameLayout.LayoutParams(
                                    ViewGroup.LayoutParams.MATCH_PARENT,
                                    ViewGroup.LayoutParams.MATCH_PARENT,
                                )
                            }
                        },
                        update = { playerView ->
                            playerView.player = if (shouldBindLivePlayerViewForAudioOnly(isLiveAudioOnly)) exoPlayer else null
                            if (playerView.resizeMode != viewportAspectRatio.playerResizeMode) {
                                playerView.resizeMode = viewportAspectRatio.playerResizeMode
                            }
                            playerView.visibility = if (sharedSurfaceVisible) android.view.View.VISIBLE else android.view.View.INVISIBLE
                            playerView.alpha = if (sharedSurfaceVisible) 1f else 0f
                            playerView.videoSurfaceView?.alpha = if (sharedSurfaceVisible) 1f else 0f
                            playerViewRef = playerView
                        },
                        onRelease = { view ->
                            if (playerViewRef === view) playerViewRef = null
                            view.player = null
                        },
                        modifier = viewportModifier,
                    )
                }
                // 封面常驻就绪，避免侧滑或点击返回隐藏 PlayerView 首帧才异步挂载封面造成闪黑。
                if (liveCover.isNotBlank()) {
                    PageAwareAsyncImage(
                        model = com.android.purebilibili.core.util.FormatUtils.fixImageUrl(liveCover),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer { alpha = if (!sharedSurfaceVisible) 1f else 0f }
                            .background(Color.Black),
                    )
                }
            }

            val successState = uiState as? LivePlayerState.Success
            val liveDanmakuLayerEnabled =
                !(pipPresentation && pipNoDanmaku) &&
                shouldRenderLiveDanmakuOverlayForAudioOnly(
                    isDanmakuEnabled = successState?.isDanmakuEnabled == true,
                    isAudioOnly = isLiveAudioOnly,
                )
            val showLiveDanmakuOverlay = sharedSurfaceVisible &&
                (liveLayoutMode != LiveRoomLayoutMode.PortraitVerticalOverlay || isFullscreen || pipPresentation)
            val liveDanmakuInPip = pipPresentation
            if (liveDanmakuLayerEnabled) {
                val liveDanmakuActive = showLiveDanmakuOverlay && (
                    (liveDanmakuVisualWorkActive && !miniPlayerManager.isMiniMode) ||
                        (liveDanmakuInPip && !pipNoDanmaku)
                    )
                val useIndependentLiveDanmakuSurface = shouldUseIndependentDanmakuSurface(
                    useTextureVideoSurface = useTextureSurfaceForLivePlayer,
                    anime4kActive = false,
                    capturePlayerPage = livePageGlassSupported,
                    isInPipMode = liveDanmakuInPip,
                )
                val liveDanmakuTargetFrameRateHz = rememberPlayerDanmakuTargetFrameRateHz(
                    player = exoPlayer,
                    isPlaying = isPlaying && liveDanmakuActive,
                    videoSurfaceView = playerViewRef?.videoSurfaceView,
                )
                // 隐藏时保留渲染器并暂停，恢复后跟随直播时间；画中画沿用弹幕显示偏好。
                LiveDanmakuOverlay(
                    danmakuFlow = viewModel.danmakuFlow,
                    sessionKey = "$siteId:$roomId",
                    active = liveDanmakuActive,
                    interactionEnabled = liveDanmakuInteractionEnabled && liveVisualWorkActive &&
                        !liveDanmakuInPip && !miniPlayerManager.isMiniMode,
                    onCaptureReady = { captureLiveDanmakuTap = it },
                    onUserClick = onUserClick,
                    onReport = { item ->
                        if (canInteractWithRoom) reportTarget = item
                        else showLiveFeedback(context.getString(R.string.sm_live_login_required))
                    },
                    isFullscreen = isFullscreen,
                    displayArea = liveDanmakuDisplayArea,
                    danmakuSettings = liveDanmakuSettings,
                    useIndependentSurface = useIndependentLiveDanmakuSurface,
                    surfaceVisible = showLiveDanmakuOverlay,
                    targetFrameRateHz = liveDanmakuTargetFrameRateHz,
                    modifier = Modifier.fillMaxSize()
                        .then(livePlayerBackdrop.danmakuModifier)
                        .graphicsLayer {
                            alpha = if (showLiveDanmakuOverlay) 1f else 0f
                        },
                )
            }

            // 玻璃控件与菜单只消费同级视频、弹幕源，不将自身录入背景。
            if (!pipPresentation) CompositionLocalProvider(
                com.android.purebilibili.feature.video.ui.overlay.LocalPlayerPageBackdrop provides
                    livePlayerBackdrop.readyBackdrop,
            ) {
                val controlsStats by viewModel.liveRoomStats.collectAsStateWithLifecycle()
                val controlsClockActive = roomInfo.liveStartTime > 0L &&
                    liveHostLifecycleState.isAtLeast(Lifecycle.State.STARTED)
                val controlsClock by produceState(
                    System.currentTimeMillis(),
                    roomInfo.roomId,
                    roomInfo.liveStartTime,
                    controlsClockActive,
                ) {
                    if (!controlsClockActive) return@produceState
                    while (true) {
                        value = System.currentTimeMillis()
                        delay(30_000L)
                    }
                }
                val watchedDisplay = controlsStats.watchedText.ifBlank { roomInfo.watchedText }
                val onlineRankDisplay = controlsStats.onlineRankText.ifBlank { roomInfo.onlineRankText }
                val controlsSubtitle = remember(
                    isFullscreen,
                    anchorInfo.uname,
                    uname,
                    watchedDisplay,
                    onlineRankDisplay,
                    roomInfo.liveStartTime,
                    controlsClock,
                ) {
                    if (isFullscreen) {
                        listOf(
                            anchorInfo.uname.ifBlank { uname },
                            watchedDisplay,
                            onlineRankDisplay,
                            formatLiveDuration(roomInfo.liveStartTime, controlsClock),
                        ).filter { it.isNotBlank() }.joinToString("  ")
                    } else {
                        listOf(
                            watchedDisplay,
                            formatLiveDuration(roomInfo.liveStartTime, controlsClock),
                        ).filter { it.isNotBlank() }.joinToString(" · ")
                    }
                }
                LivePlayerControls(
                    glassEnabled = livePageGlassSupported,
                    onBackdropRequiredChange = { liveBackdropRequired = it },
                    isPlaying = exoPlayer.playWhenReady,
                    isFullscreen = isFullscreen,
                    gesturePolicy = playerGesturePolicy,
                    fullscreenRequested = fullscreenRequested,
                    fullscreenGestureReverse = fullscreenGestureReverse,
                    captureDanmakuTap = { captureLiveDanmakuTap?.invoke(it) },
                    onDanmakuInteractionEnabledChange = { liveDanmakuInteractionEnabled = it },
                    showTopBar = shouldShowLivePlayerControlsTopBar(
                        layoutMode = liveLayoutMode,
                        isFullscreen = isFullscreen
                    ),
                    title = liveRoomTitle,
                    subtitle = controlsSubtitle,
                    onOpenRank = { showContributionRankSheet = true },
                    onShareRoom = if (isFullscreen) ::shareLiveUrl else null,
                    onPlayPause = {
                        if (exoPlayer.playWhenReady) exoPlayer.pause() else exoPlayer.play()
                    },
                    onToggleFullscreen = { toggleFullscreen() },
                    onBack = {
                        when {
                            landscapeInteractionVisible -> showLandscapeInteraction = false
                            fullscreenRequested -> toggleFullscreen()
                            else -> exitLiveRoom()
                        }
                    },
                    // 弹幕开关
                    isDanmakuEnabled = successState?.isDanmakuEnabled ?: true,
                    onToggleDanmaku = { toggleLiveDanmaku() },
                    onOpenDanmakuSettings = { showDanmakuSettingsDialog = true },
                    danmakuSettingsSource = liveDanmakuSettingsSource,
                    danmakuSettingsVisible = showDanmakuSettingsDialog,
                    onOpenBlockSettings = ::openBlockSettings,
                    // [新增] 刷新
                    onRefresh = { viewModel.retry() },
                    isAudioOnly = successState?.isAudioOnly ?: false,
                    switchingAudioOnly = switchingAudioOnly,
                    onToggleAudioOnly = { viewModel.toggleAudioOnly() },
                    isBackgroundPlaybackEnabled = backgroundPlaybackEnabled,
                    onToggleBackgroundPlayback = { toggleBackgroundPlayback() },
                    onOpenShutdownTimer = { showShutdownTimerDialog = true },
                    onOpenPlayerInfo = { showPlayerInfoDialog = true },
                    onOpenVolume = { showVolumeDialog = true },
                    onOpenPlaybackPreferences = { showPlaybackPreferences = true },
                    onOpenSend = { openDanmakuInput() },
                    showInteractionToggle = landscapeInteractionAvailable,
                    interactionWindowVisible = landscapeInteractionVisible,
                    interactionWindowSource = liveInteractionWindowSource,
                    onToggleInteractionWindow = { showLandscapeInteraction = !showLandscapeInteraction },
                    videoFitDesc = localizedVideoAspectRatioLabel(videoAspectRatio),
                    videoFitOptions = remember(videoAspectRatio) {
                        listOf(VideoAspectRatio.STRETCH, VideoAspectRatio.FIT, VideoAspectRatio.FILL,
                            VideoAspectRatio.FIT_WIDTH, VideoAspectRatio.FIT_HEIGHT, VideoAspectRatio.ORIGINAL,
                            VideoAspectRatio.SCALE_DOWN, VideoAspectRatio.RATIO_4_3, VideoAspectRatio.RATIO_16_9).map { mode ->
                            AppWindowAction(mode.displayName, selected = mode == videoAspectRatio,
                                onClick = { videoAspectRatio = mode })
                        }
                    },
                    currentQualityDesc = currentQualityDesc,
                    qualityOptions = remember(successState?.qualityList, successState?.currentQuality) {
                        successState?.qualityList.orEmpty().map { quality ->
                            AppWindowAction(quality.desc, selected = quality.qn == successState?.currentQuality,
                                onClick = { viewModel.changeQuality(quality.qn) })
                        }
                    },
                    onSourceClick = { showStreamSourceSheet = true },
                    videoScale = videoScale,
<<<<<<< HEAD
                    onScale = { zoom -> videoScale = (videoScale * zoom).coerceIn(0.5f, 3f) },
=======
                    onScale = { zoom ->
                        val next = (videoScale * zoom).coerceIn(0.5f, 3f)
                        val movingTowardOne = (videoScale > 1f && next <= videoScale) || (videoScale < 1f && next >= videoScale)
                        videoScale = if (movingTowardOne && kotlin.math.abs(next - 1f) < 0.04f) 1f else next
                    },
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
                    onResetScale = { videoScale = 1f },
                    showPipButton = showLivePipButton,
                    canEnterPip = canEnterLivePip,
                    onEnterPip = { enterLivePip() },
                    showLockButton = isFullscreen,
                    onLockedChange = { isScreenLocked = it },
                    onCaptureScreenshot = { captureLiveScreenshot() },
                    applyTopSystemBarPadding = shouldApplyLiveTopControlSystemInsets(
                        layoutMode = liveLayoutMode,
                        isFullscreen = isFullscreen
                    ),
                    applyBottomSystemBarPadding = shouldApplyLiveBottomControlSystemInsets(
                        layoutMode = liveLayoutMode,
                        isFullscreen = isFullscreen,
                        hasReservedBottomOverlay = false
                    ),
                    bottomControlsBottomPadding = 0.dp,
                )
                if (!isLiveAudioOnly && successState != null) {
                    val liveQualityIds = remember(successState.qualityList) {
                        successState.qualityList.map { it.qn }
                    }
                    val liveQualityLabels = remember(successState.qualityList) {
                        successState.qualityList.map { it.desc }
                    }
                    com.android.purebilibili.feature.video.ui.overlay.WeakNetworkDegradeOverlayHost(
                        player = exoPlayer,
                        mediaKey = "live:$siteId:$roomId",
                        currentQuality = successState.currentQuality,
                        qualityIds = liveQualityIds,
                        qualityLabels = liveQualityLabels,
                        onSelectLowerQuality = { target -> viewModel.changeQuality(target.qualityId) },
                        secondaryActionLabel = stringResource(R.string.sm_live_switch_route),
                        onSecondaryAction = { showStreamSourceSheet = true },
                        useGlass = livePageGlassSupported,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(
                                top = if (isFullscreen) 56.dp else 44.dp,
                                start = 12.dp,
                                end = 12.dp,
                            ),
                    )
                }
            }

            if (showFullscreenSuperChat && isLandscape && liveDanmakuInteractionEnabled) {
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
    val durationClock = rememberLiveDurationClock(roomInfo.liveStartTime, liveVisualWorkActive)
    val playerContent = @Composable {
        val liveDesktopPointerState = rememberVideoPlayerDesktopPointerState()
        LiveRoomPlayerFrame(
            controls = controls,
            panels = panels,
            liveFreeDragRegion = liveFreeDragRegion,
            background = roomColorTokens.baseBackgroundColor,
            liveDesktopPointerState = liveDesktopPointerState,
            exoPlayer = exoPlayer,
            isFullscreen = isFullscreen,
            pipPresentation = pipPresentation,
            landscapeInteractionVisible = landscapeInteractionVisible,
            transition = if (useTextureSurfaceForLivePlayer && sharedTransitionScope != null && animatedVisibilityScope != null) {
                with(sharedTransitionScope) {
                    Modifier.sharedElement(
                        sharedContentState = rememberSharedContentState(
                            key = com.android.purebilibili.core.ui.transition.liveCoverSharedElementKey(bilibiliRoomId),
                        ),
                        animatedVisibilityScope = animatedVisibilityScope,
                    )
                }
            } else Modifier,
        ) {
            LiveRoomViewport(
                controls, playback, livePlayerBackdrop, exoPlayer, playerViewRefState,
                useTextureSurfaceForLivePlayer, isLiveAudioOnly, effectiveSharedSurfaceVisible,
                isFullscreen, pipPresentation, liveLayoutMode, liveCover,
            )

            LiveRoomDanmakuLayer(
                preferences, controls, playback, viewModel, exoPlayer, playerViewRefState,
                livePlayerBackdrop, "$siteId:$roomId", successState?.isDanmakuEnabled == true,
                isLiveAudioOnly, effectiveSharedSurfaceVisible, liveLayoutMode, isFullscreen, pipPresentation,
                liveDanmakuVisualWorkActive, liveVisualWorkActive, miniPlayerManager,
                useTextureSurfaceForLivePlayer, onUserClick,
                onReport = { item ->
                    if (canInteractWithRoom) panels.reportTarget = item
                    else showLiveFeedback(context.getString(R.string.sm_live_login_required))
                },
            )

            if (!pipPresentation) LiveRoomPlayerControls(
                controls = controls,
                panels = panels,
                viewModel = viewModel,
                exoPlayer = exoPlayer,
                mediaKey = "live:$siteId:$roomId",
                successState = successState,
                livePlayerBackdrop = livePlayerBackdrop,
                livePageGlassSupported = livePageGlassSupported,
                playback = playback,
                isFullscreen = isFullscreen,
                fullscreenRequested = fullscreenRequested,
                liveLayoutMode = liveLayoutMode,
                liveRoomTitle = liveRoomTitle,
                hostName = anchorInfo.uname.ifBlank { uname },
                durationClock = durationClock,
                currentQualityDesc = currentQualityDesc,
                liveDanmakuSettingsSource = liveDanmakuSettingsSource,
                liveInteractionWindowSource = liveInteractionWindowSource,
                landscapeInteractionAvailable = landscapeInteractionAvailable,
                landscapeInteractionVisible = landscapeInteractionVisible,
                switchingAudioOnly = switchingAudioOnly,
                backgroundSession = backgroundSession,
                showLiveFeedback = showLiveFeedback,
                roomScope = coroutineScope,
                showLivePipButton = showLivePipButton,
                canEnterLivePip = canEnterLivePip,
                shareLiveUrl = ::shareLiveUrl,
                toggleFullscreen = ::toggleFullscreen,
                exitLiveRoom = ::exitLiveRoom,
                toggleLiveDanmaku = ::toggleLiveDanmaku,
                openBlockSettings = ::openBlockSettings,
                openDanmakuInput = { openDanmakuInput() },
                enterLivePip = ::enterLivePip,
                captureLiveScreenshot = ::captureLiveScreenshot,
            )

            if (showFullscreenSuperChat && isLandscape && controls.danmakuInteractive) {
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
                BoxWithConstraints(Modifier.matchParentSize().safeDrawingPadding()) {
                    superChatStrip(Modifier.padding(top = maxOf(72.dp, maxHeight * 0.34f)))
                }
            }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            BasicDesktopPlayerContextMenu(
                pointerState = liveDesktopPointerState,
                isPlaying = exoPlayer.playWhenReady,
=======
            BasicDesktopPlayerContextMenu(
                pointerState = liveDesktopPointerState,
                isPlaying = playback.playWhenReady,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            BasicDesktopPlayerContextMenu(
                pointerState = liveDesktopPointerState,
                isPlaying = playback.playWhenReady,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            BasicDesktopPlayerContextMenu(
                pointerState = liveDesktopPointerState,
                isPlaying = playback.playWhenReady,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            BasicDesktopPlayerContextMenu(
                pointerState = liveDesktopPointerState,
                isPlaying = playback.playWhenReady,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            BasicDesktopPlayerContextMenu(
                pointerState = liveDesktopPointerState,
                isPlaying = playback.playWhenReady,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            BasicDesktopPlayerContextMenu(
                pointerState = liveDesktopPointerState,
                isPlaying = playback.playWhenReady,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                isFullscreen = isFullscreen,
                danmakuEnabled = successState?.isDanmakuEnabled ?: true,
                onTogglePlayPause = {
                    if (exoPlayer.playWhenReady) exoPlayer.pause() else exoPlayer.play()
                },
                onToggleFullscreen = { toggleFullscreen() },
                onToggleDanmaku = { toggleLiveDanmaku() },
                onPipClick = if (canEnterLivePip && !pipPresentation) ({ enterLivePip() }) else null,
                onScreenshotClick = { captureLiveScreenshot() },
                copyLinkLabel = liveRoomTitle,
                copyLinkUrlProvider = {
                    if (bilibiliRoomId > 0L) "https://live.bilibili.com/$bilibiliRoomId" else null
                },
                onCopyLinkFeedback = showLiveFeedback,
            )

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
            if (successState?.isAudioOnly == true) {
                Box(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .clip(AppShapes.container(ContainerLevel.Pill))
                        .background(roomColorTokens.baseBackgroundColor.copy(alpha = 0.46f))
                        .padding(
                            horizontal = AppSpacingTokens.Large,
                            vertical = AppSpacingTokens.Medium
                        )
                ) {
                    AppText(
                        text = stringResource(R.string.sm_live_audio_only),
                        color = roomColorTokens.inputOverlayColor,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            // Loading/Error Indicator
            if (uiState is LivePlayerState.Loading) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    com.android.purebilibili.feature.video.ui.overlay.BiliTvAnimatedBufferingIndicator(tint = AppContentColors.accent())
                }
            } else if (successState != null) {
                com.android.purebilibili.feature.video.ui.overlay.PlayerBufferingIndicator(
                    player = exoPlayer, modifier = Modifier.align(Alignment.Center),
                )
            }
            if (uiState is LivePlayerState.Error) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        AppText(
                            (uiState as LivePlayerState.Error).message,
                            color = roomColorTokens.inputOverlayColor
                        )
                        AppButton(onClick = { viewModel.retry() }) { AppText(stringResource(R.string.common_retry)) }
                    }
                }
            }
        }
    }

    val chatContent: @Composable (Boolean, Boolean) -> Unit = { isOverlay, showHeader ->
        LiveRoomUpdates(viewModel.chatHistory) { chatHistory ->
            val visibleMessages = remember(chatHistory, liveSuperChatEnabled) {
                if (liveSuperChatEnabled) chatHistory else chatHistory.filterNot { it.item.isSuperChat }
            }
            LiveChatSection(
                compact = landscapeInteractionAvailable,
                messages = visibleMessages,
                anchorUid = anchorInfo.uid,
                canInteract = canInteractWithRoom,
                isOverlay = isOverlay,
                onUserClick = onUserClick,
                onAtUser = { item ->
                    viewModel.setReplyTarget(item)
                    openDanmakuInput()
                },
                onBlockUser = { item ->
                    if (item.uid > 0L) {
                        viewModel.shieldUser(item.uid)
                    } else {
                        val keyword = item.uname.ifBlank { item.text }
                        if (keyword.isNotBlank()) addLiveBlockKeyword(keyword)
                    }
                },
                onReportDanmaku = { item ->
                    reportTarget = item
                },
                listState = chatListState,
                followingLatest = followingLatestChat,
                onFollowingLatestChange = { followingLatestChat = it },
                onMenuWindowChanged = onChatMenuWindowChanged,
                active = (!landscapeInteractionAvailable || (landscapeInteractionVisible && !landscapeInteractionCollapsed)) &&
                    selectedInteractionTab == 0 && liveChatWorkActive &&
                    !miniPlayerManager.isMiniMode && !pipPresentation,
                modifier = Modifier.fillMaxSize()
            )
        }
    }

    val interactionInput: @Composable (Boolean) -> Unit = { isOverlay ->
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
            LivePlaybackStatus(exoPlayer, uiState, roomColorTokens, viewModel::retry)
        }
    }

    val interactionInput: @Composable () -> Unit = {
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
        LiveChatInputBar(
            compact = landscapeInteractionAvailable,
            isOverlay = true,
            isDanmakuEnabled = successState?.isDanmakuEnabled ?: true,
            onToggleDanmaku = { toggleLiveDanmaku() },
<<<<<<< HEAD
<<<<<<< HEAD
            onLike = { count -> viewModel.clickLike(count) },
            onOpenEmote = { openDanmakuInput(showEmoticons = true) },
            onOpenSend = { openDanmakuInput() },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            selectedPage = selectedInteractionTab,
            showPageIndicator = liveSuperChatEnabled && liveSuperChatPanelEnabled,
=======
            selectedPage = chatState.selectedTab,
            showPageIndicator = preferences.superChatEnabled && preferences.panelEnabled,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            selectedPage = chatState.selectedTab,
            showPageIndicator = preferences.superChatEnabled && preferences.panelEnabled,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            selectedPage = chatState.selectedTab,
            showPageIndicator = preferences.superChatEnabled && preferences.panelEnabled,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            selectedPage = chatState.selectedTab,
            showPageIndicator = preferences.superChatEnabled && preferences.panelEnabled,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            onLike = { count ->
                viewModel.clickLike(count) {
                    // 点赞是点亮灰勋章的直接途径；提交成功后立刻回读房间勋章状态。
                    medalRefreshTrigger++
                }
            },
            onOpenEmote = { openDanmakuInput(showEmoticons = true) },
            onOpenSend = { openDanmakuInput() },
            selectedPage = chatState.selectedTab,
            showPageIndicator = preferences.superChatEnabled && preferences.panelEnabled,
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            canLike = canInteractWithRoom,
            onLikeUnavailable = {
                likeBulletinController.showOrToast(context, context.getString(R.string.sm_live_not_logged_in))
            },
            medalContent = medalContent,
<<<<<<< HEAD
<<<<<<< HEAD
=======
            onLikeCountChange = { count ->
                if (liveLikeBurstCount != count) liveLikeBurstCount = count
            },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            onLikeCountChange = { count ->
                if (liveLikeBurstCount != count) liveLikeBurstCount = count
            },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
    }

    val interactionContent: @Composable (Boolean, Boolean) -> Unit = { isOverlay, includeFooter ->
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        LiveRoomCountUpdates(viewModel.superChatItems) { superChatCount ->
            LivePrimaryInteractionPanel(
                compact = landscapeInteractionAvailable,
                isOverlay = isOverlay,
                selectedTab = selectedInteractionTab,
                showSuperChat = liveSuperChatEnabled && liveSuperChatPanelEnabled,
                superChatCount = superChatCount,
                onSelectedTab = { selectedInteractionTab = it },
                chatContent = { chatContent(isOverlay, false) },
                persistentFooter = if (includeFooter) { { interactionInput(isOverlay) } } else null,
                superChatContent = {
                    LiveRoomUpdates(viewModel.superChatItems) { superChatItems ->
                        LiveSuperChatSection(
                            items = superChatItems,
                            listState = superChatListState,
                            onCountdownPauseChange = onSuperChatCountdownPauseChange,
                            persistent = liveSuperChatPersistent,
                            modifier = Modifier.fillMaxSize(),
                            onExpired = { item ->
                                if (item.superChatId > 0L) {
                                    viewModel.dismissSuperChat(item.superChatId)
                                }
                            },
                            onUserClick = onUserClick,
                            onReport = onSuperChatReport,
                        )
                    }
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
        LivePrimaryInteractionPanel(
            compact = landscapeInteractionAvailable,
            isOverlay = isOverlay,
            selectedTab = chatState.selectedTab,
            showSuperChat = preferences.superChatEnabled && preferences.panelEnabled,
            superChats = viewModel.superChatItems,
            onSelectedTab = { chatState.selectedTab = it },
            chatContent = {
                LiveChatHistoryPane(
                    state = chatState,
                    viewModel = viewModel,
                    preferences = preferences,
                    panels = panels,
                    anchorUid = anchorInfo.uid,
                    canInteractWithRoom = canInteractWithRoom,
                    isOverlay = isOverlay,
                    compact = landscapeInteractionAvailable,
                    landscapeInteractionVisible = landscapeInteractionVisible,
                    active = liveChatWorkActive && !miniPlayerManager.isMiniMode && !pipPresentation,
                    onUserClick = onUserClick,
                    openDanmakuInput = { openDanmakuInput() },
                    addLiveBlockKeyword = ::addLiveBlockKeyword,
                    onChatMenuWindowChanged = panels::onChatMenuWindow,
                )
            },
            persistentFooter = if (includeFooter) interactionInput else null,
            superChatContent = {
                LiveRoomUpdates(viewModel.superChatItems, subscribed = chatState.selectedTab == 1) { superChatItems ->
                    LiveSuperChatSection(
                        items = superChatItems,
                        active = chatState.selectedTab == 1 && liveChatWorkActive &&
                            (!landscapeInteractionAvailable || !chatState.collapsed),
                        listState = chatState.superChats,
                        onCountdownPauseChange = onSuperChatCountdownPauseChange,
                        persistent = preferences.persistent,
                        modifier = Modifier.fillMaxSize(),
                        remainingSeconds = viewModel::superChatRemainingSeconds,
                        onUserClick = onUserClick,
                        onReport = onSuperChatReport,
                    )
                }
            },
        )
    }

    val keyboardModifier = liveRoomKeyboardModifier(
<<<<<<< HEAD
<<<<<<< HEAD
        preferences, panels, liveLayoutMode, pipPresentation, exoPlayer,
        ::toggleFullscreen, ::toggleLiveDanmaku, ::captureLiveScreenshot, viewModel::clickLike,
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        preferences = preferences,
        panels = panels,
        liveLayoutMode = liveLayoutMode,
        pipPresentation = pipPresentation,
        isFullscreen = isFullscreen,
        isScreenLocked = controls.locked,
        onToggleScreenLock = {
            if (isFullscreen || controls.locked) {
                controls.locked = !controls.locked
            }
        },
        exoPlayer = exoPlayer,
        toggleFullscreen = ::toggleFullscreen,
        toggleLiveDanmaku = ::toggleLiveDanmaku,
        captureLiveScreenshot = ::captureLiveScreenshot,
        onLike = viewModel::clickLike,
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )

    val roomAppBar: @Composable () -> Unit = {
        val barStats by viewModel.liveRoomStats.collectAsStateWithLifecycle()
        val barClock = durationClock.value
        val watchedDisplay = barStats.watchedText.ifBlank { roomInfo.watchedText }
        val onlineRankDisplay = barStats.onlineRankText.ifBlank { roomInfo.onlineRankText }
        val barDuration = remember(roomInfo.liveStartTime, barClock) {
            formatLiveDuration(roomInfo.liveStartTime, barClock)
        }
        androidx.compose.runtime.CompositionLocalProvider(
            com.android.purebilibili.core.ui.components.LocalAppGlassMenuBackdrop provides
                livePlayerBackdrop.readyBackdrop,
        ) {
            LivePortraitOverlayAppBar(
                roomTitle = liveRoomTitle,
                anchorInfo = anchorInfo,
                watchedText = watchedDisplay,
                durationText = barDuration,
                onBack = { exitLiveRoom() },
                onUserClick = onUserClick,
                onOpenFansPanel = if (siteId == "bilibili" && canInteractWithRoom &&
                    roomInfo.roomId > 0L && anchorInfo.uid > 0L
                ) {
                    {
                        val liveId = roomInfo.roomId
                        val anchorId = anchorInfo.uid
                        panels.fansPanelUrl = "https://live.bilibili.com/p/html/live-app-fanspanel/index.html" +
                            "?roomId=$liveId&anchorId=$anchorId&room_id=$liveId&anchor_id=$anchorId"
                    }
                } else {
                    null
                },
                onCopyLink = { copyLiveUrl() },
                onShare = { shareLiveUrl() },
                onShareToMessage = { shareLiveToMessage() },
                onOpenBrowser = { openLiveUrl() },
                onlineRankText = onlineRankDisplay,
                onOpenRank = { panels.showContributionRankSheet = true },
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
            )
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val liveKeyboardShortcutOverrides = com.android.purebilibili.core.ui.adaptive.LocalKeyboardShortcutOverrides.current
    val keyboardModifier = if (liveKeyboardControlsEnabled) {
        Modifier
            .focusRequester(liveKeyboardFocusRequester)
            .focusGroup()
            .onKeyEvent { event ->
                val action = resolvePlayerKeyAction(
                    event = event,
                    isInPipMode = pipPresentation,
                    isTextInputActive = showSendDanmakuSheet || showShareMessageSheet,
                    overrides = liveKeyboardShortcutOverrides,
                ) ?: return@onKeyEvent false
                when (action) {
                    PlayerKeyAction.PlayPause -> {
                        if (exoPlayer.playWhenReady) exoPlayer.pause() else exoPlayer.play()
                        true
                    }
                    PlayerKeyAction.VolumeUp, PlayerKeyAction.VolumeDown -> {
                        val direction = if (action == PlayerKeyAction.VolumeUp) {
                            android.media.AudioManager.ADJUST_RAISE
                        } else {
                            android.media.AudioManager.ADJUST_LOWER
                        }
                        (context.getSystemService(Context.AUDIO_SERVICE) as? android.media.AudioManager)
                            ?.adjustStreamVolume(
                                android.media.AudioManager.STREAM_MUSIC,
                                direction,
                                android.media.AudioManager.FLAG_SHOW_UI,
                            )
                        true
                    }
                    PlayerKeyAction.ToggleMute -> {
                        exoPlayer.volume = if (exoPlayer.volume > 0f) 0f else 1f
                        true
                    }
                    PlayerKeyAction.ToggleFullscreen -> {
                        toggleFullscreen()
                        true
                    }
                    PlayerKeyAction.ToggleDanmaku -> {
                        toggleLiveDanmaku()
                        true
                    }
                    PlayerKeyAction.ToggleLike -> {
                        viewModel.clickLike()
                        true
                    }
                    PlayerKeyAction.TakeScreenshot -> {
                        captureLiveScreenshot()
                        true
                    }
                    else -> false
                }
            }
            .focusable()
    } else {
        Modifier
    }

    val roomAppBar: @Composable () -> Unit = {
        val barStats by viewModel.liveRoomStats.collectAsStateWithLifecycle()
        val barClockActive = roomInfo.liveStartTime > 0L &&
<<<<<<< HEAD
            liveHostLifecycleState.isAtLeast(Lifecycle.State.STARTED)
=======
            com.android.purebilibili.core.ui.rememberVisualWorkActive()
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
        val barClock by produceState(
            System.currentTimeMillis(),
            roomInfo.roomId,
            roomInfo.liveStartTime,
            barClockActive,
        ) {
            if (!barClockActive) return@produceState
            while (true) {
                value = System.currentTimeMillis()
                delay(30_000L)
            }
        }
        val watchedDisplay = barStats.watchedText.ifBlank { roomInfo.watchedText }
        val onlineRankDisplay = barStats.onlineRankText.ifBlank { roomInfo.onlineRankText }
        val barSubtitle = remember(watchedDisplay, roomInfo.liveStartTime, barClock) {
            listOf(
                watchedDisplay,
                formatLiveDuration(roomInfo.liveStartTime, barClock),
            ).filter { it.isNotBlank() }.joinToString(" · ")
        }
        LivePortraitOverlayAppBar(
            roomTitle = liveRoomTitle,
            anchorInfo = anchorInfo,
            subtitle = barSubtitle,
            onBack = { exitLiveRoom() },
            onUserClick = onUserClick,
            onOpenFansPanel = if (siteId == "bilibili" && canInteractWithRoom &&
                roomInfo.roomId > 0L && anchorInfo.uid > 0L
            ) {
                {
                    val liveId = roomInfo.roomId
                    val anchorId = anchorInfo.uid
                    fansPanelUrl = "https://live.bilibili.com/p/html/live-app-fanspanel/index.html" +
                        "?roomId=$liveId&anchorId=$anchorId&room_id=$liveId&anchor_id=$anchorId"
                }
            } else {
                null
            },
            onCopyLink = { copyLiveUrl() },
            onShare = { shareLiveUrl() },
            onShareToMessage = { shareLiveToMessage() },
            onOpenBrowser = { openLiveUrl() },
            onlineRankText = onlineRankDisplay,
            onOpenRank = { showContributionRankSheet = true },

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
    LiveFreeDragCoordinator(
        liveFreeDragRegion, !isFullscreen && !pipPresentation && !isLandscape && !controls.locked,
        liveLayoutMode, panels,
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

    // 统一容器承载直播布局和页面级浮层。
    Box(
        modifier = Modifier
            .fillMaxSize()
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
            .then(
                if (liveFreeDragNestedScrollObserver != null) {
                    Modifier.nestedScroll(liveFreeDragNestedScrollObserver)
                } else Modifier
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
            .then(keyboardModifier)

    ) {
    LiveRoomLayout(
        mode = if (pipPresentation) LiveRoomLayoutMode.LandscapeOverlay else liveLayoutMode,
        isFullscreen = isFullscreen || pipPresentation,
        backgroundUrl = when (liveLayoutMode) {
            LiveRoomLayoutMode.PortraitPanel, LiveRoomLayoutMode.PortraitVerticalOverlay -> roomInfo.appBackground
            else -> roomInfo.background
        },
        hasObstructingHinge = hingeAdaptiveInfo.shouldAvoidHinge,
        modifier = Modifier.fillMaxSize(),
        header = roomAppBar,
        player = playerContent,
        interaction = interactionContent,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        inputFooter = { interactionInput(true) },
=======
        inputFooter = interactionInput,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        inputFooter = interactionInput,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        inputFooter = interactionInput,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        inputFooter = interactionInput,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        inputFooter = interactionInput,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        inputFooter = interactionInput,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        superChat = if (!isLandscape && !isFullscreen && !pipPresentation &&
            successState != null && superChatOverlayEnabled
        ) {
            {
                superChatStrip(
                    Modifier.windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal))
                )
            }
        } else null,
    )

<<<<<<< HEAD
<<<<<<< HEAD
    if (landscapeInteractionVisible) {
        com.android.purebilibili.feature.live.components.LiveLandscapeInteractionWindow(
            roomKey = "$siteId:$roomId",
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            glass = livePageGlassSupported,
            source = liveInteractionWindowSource,
            backdrop = livePlayerBackdrop.readyBackdrop,
            onClose = { showLandscapeInteraction = false },
            modifier = Modifier.fillMaxSize(),
            onCollapsedChange = { landscapeInteractionCollapsed = it },
            headerAction = {
                LiveRoomCountUpdates(viewModel.superChatItems) { superChatCount ->
                    if (liveSuperChatEnabled && liveSuperChatPanelEnabled &&
                        (superChatCount > 0 || selectedInteractionTab == 1)
                    ) {
                        AppTextButton(onClick = { selectedInteractionTab = if (selectedInteractionTab == 0) 1 else 0 }) {
                            AppText(
                                if (selectedInteractionTab == 1) stringResource(R.string.sm_live_danmaku_short) else stringResource(R.string.sm_live_sc_count, if (superChatCount > 99) "99+" else superChatCount.toString()),
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    if (!pipPresentation && liveLikeBurstCount > 0) {
        val burstScale = remember { Animatable(0.84f) }
        val burstAlpha = remember { Animatable(0f) }
        LaunchedEffect(Unit) {
            burstAlpha.animateTo(1f, tween(durationMillis = 120))
        }
        LaunchedEffect(liveLikeBurstCount) {
            burstScale.snapTo(if (liveLikeBurstCount == 1) 0.84f else 1.14f)
            burstScale.animateTo(1f, tween(durationMillis = 140))
        }
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .fillMaxSize()
                .zIndex(120f),
            contentAlignment = Alignment.Center,
        ) {
            androidx.compose.foundation.layout.Box(
                modifier = Modifier
                    .graphicsLayer(
                        scaleX = burstScale.value,
                        scaleY = burstScale.value,
                        alpha = burstAlpha.value,
                    )
                    .background(
                        roomColorTokens.baseBackgroundColor.copy(alpha = 0.42f),
                        androidx.compose.foundation.shape.RoundedCornerShape(28.dp),
                    )
                    .padding(horizontal = 28.dp, vertical = 18.dp),
            ) {
                AppText(
                    text = "❤ x$liveLikeBurstCount",
                    style = MaterialTheme.typography.displaySmall,
                    color = androidx.compose.ui.graphics.Color.White,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }

    if (landscapeInteractionVisible) {
        com.android.purebilibili.feature.live.components.LiveLandscapeInteractionWindow(
            roomKey = "$siteId:$roomId",
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            glass = com.android.purebilibili.core.ui.LocalAppThemeConfig.current.popupGlassEnabled,
            source = liveInteractionWindowSource,
            backdrop = livePlayerBackdrop.readyBackdrop,
            onClose = { controls.interactionRequested = false },
            modifier = Modifier.fillMaxSize(),
            onCollapsedChange = { chatState.collapsed = it },
            headerAction = {
                LiveRoomCountUpdates(viewModel.superChatItems) { superChatCount ->
                    if (preferences.superChatEnabled && preferences.panelEnabled &&
                        (superChatCount > 0 || chatState.selectedTab == 1)
                    ) {
                        AppTextButton(onClick = { chatState.selectedTab = if (chatState.selectedTab == 0) 1 else 0 }) {
                            AppText(
                                if (chatState.selectedTab == 1) stringResource(R.string.sm_live_danmaku_short) else stringResource(R.string.sm_live_sc_count, if (superChatCount > 99) "99+" else superChatCount.toString()),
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
                                maxLines = 1,
                            )
                        }
                    }
                }
            },
        ) { interactionContent(true, true) }
    }

    if (showFullscreenSuperChat && !isLandscape) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        LiveSuperChatFlashOverlay(
            flashFlow = viewModel.superChatFlashFlow,
            onCountdownPauseChange = onSuperChatCountdownPauseChange,
            onUserClick = onUserClick,
            onReport = onSuperChatReport,
            persistUntilDismiss = liveSuperChatPersistent,
            maxWidthDp = liveSuperChatMaxWidthDp,
            opacity = liveSuperChatOpacity,
            cardScale = liveSuperChatScale,
            modifier = Modifier.fillMaxSize()
        )
    }

    LivePlaybackDialogs(
        roomId = roomId,
        errorState = uiState as? LivePlayerState.Error,
        viewModel = viewModel,
        exoPlayer = exoPlayer,
        exitLiveRoom = { exitLiveRoom() },
        showVolumeDialogState = showVolumeDialogState,
        showPlaybackPreferencesState = showPlaybackPreferencesState,
    )

    LiveRoomSettingsAndSheetDialogsHost(
        context = context,
        coroutineScope = coroutineScope,
        viewModel = viewModel,
        successState = successState,
        settingsStyle = settingsStyle,
        settingsIconStyle = settingsIconStyle,
        isFullscreen = isFullscreen,
        isLandscape = isLandscape,
        isPlaying = isPlaying,
        liveDanmakuSettingsSource = liveDanmakuSettingsSource,
        livePlayerBackdrop = { livePlayerBackdrop.readyBackdrop },
        showDanmakuSettingsDialog = showDanmakuSettingsDialog,
        onDismissDanmakuSettingsDialog = { showDanmakuSettingsDialog = false },
        liveDanmakuDisplayArea = liveDanmakuDisplayArea,
        liveDanmakuStylePreview = liveDanmakuStylePreview,
        normalDanmakuSettings = normalDanmakuSettings,
        fullscreenDanmakuSettings = fullscreenDanmakuSettings,
        liveDanmakuSettings = liveDanmakuSettings,
        liveDanmakuSettingsScope = liveDanmakuSettingsScope,
        draggingLiveDanmakuStyles = draggingLiveDanmakuStyles,
        pendingLiveDanmakuStyles = pendingLiveDanmakuStyles,
        liveDanmakuWriteMutex = liveDanmakuWriteMutex,
        savedLiveSuperChatMaxWidthDp = savedLiveSuperChatMaxWidthDp,
        savedLiveSuperChatOpacity = savedLiveSuperChatOpacity,
        savedLiveSuperChatScale = savedLiveSuperChatScale,
        liveSuperChatEnabled = liveSuperChatEnabled,
        liveSuperChatPanelEnabled = liveSuperChatPanelEnabled,
        liveSuperChatFlashEnabled = liveSuperChatFlashEnabled,
        liveSuperChatPersistent = liveSuperChatPersistent,
        liveSuperChatMaxWidthDp = liveSuperChatMaxWidthDp,
        liveSuperChatOpacity = liveSuperChatOpacity,
        liveSuperChatScale = liveSuperChatScale,
        liveKeyboardControlsEnabled = liveKeyboardControlsEnabled,
        onToggleLiveDanmaku = { toggleLiveDanmaku() },
        onOpenBlockSettings = { openBlockSettings() },
        showLiveFeedback = showLiveFeedback,
        showBlockDialogState = showBlockDialogState,
        reportTargetState = reportTargetState,
        showPlayerInfoDialog = showPlayerInfoDialog,
        onDismissPlayerInfoDialog = { showPlayerInfoDialog = false },
        bilibiliRoomId = bilibiliRoomId,
        liveRoomTitle = liveRoomTitle,
        currentQualityDesc = currentQualityDesc,
        videoAspectRatio = videoAspectRatio,
        showShutdownTimerDialog = showShutdownTimerDialog,
        onDismissShutdownTimerDialog = { showShutdownTimerDialog = false },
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
        LiveFlashStyleContent(preferences.flashStyle) { style ->
            LiveSuperChatFlashOverlay(
                flashFlow = viewModel.superChatFlashFlow,
                onCountdownPauseChange = onSuperChatCountdownPauseChange,
                onUserClick = onUserClick,
                onReport = onSuperChatReport,
                persistUntilDismiss = preferences.persistent,
                maxWidthDp = style.width,
                opacity = style.opacity,
                cardScale = style.scale,
                modifier = Modifier.fillMaxSize()
            )
        }
    }

    LivePlaybackDialogs(
        viewModel = viewModel,
        exoPlayer = exoPlayer,
<<<<<<< HEAD
<<<<<<< HEAD
=======
        isLandscape = isLandscape,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        isLandscape = isLandscape,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        showVolumeDialogState = panels.showVolumeDialogState,
        showPlaybackPreferencesState = panels.showPlaybackPreferencesState,
    )

    LiveDanmakuPreferencesDialog(
        context, coroutineScope, viewModel, preferences, panels, successState?.isDanmakuEnabled ?: true,
        settingsStyle, settingsIconStyle, liveDanmakuSettingsSource, livePlayerBackdrop,
        onToggleLiveDanmaku = { toggleLiveDanmaku() },
        onOpenBlockSettings = { openBlockSettings() },
        showLiveFeedback = showLiveFeedback,
    )
    LiveModerationDialogs(
        viewModel = viewModel,
        showBlockDialogState = panels.showBlockDialogState,
        reportTargetState = panels.reportTargetState,
        blockImageOnlyDanmaku = preferences.blockImages,
        onBlockImageOnlyDanmakuChange = { enabled ->
            viewModel.setBlockImageOnlyDanmaku(enabled)
            // 用户可能切换开关后立刻退出播放页；保存必须脱离 Compose scope 的取消链。
            coroutineScope.launch {
                withContext(NonCancellable) {
                    SettingsManager.setBlockLiveImageOnlyDanmaku(context, enabled)
                }
            }
        },
    )
    LiveRoomSheetDialogs(
        panels = panels,
<<<<<<< HEAD
<<<<<<< HEAD
=======
        isLandscape = isLandscape,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        isLandscape = isLandscape,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        successState = successState,
        playback = playback,
        showLiveFeedback = showLiveFeedback,
        bilibiliRoomId = bilibiliRoomId,
        liveRoomTitle = liveRoomTitle,
        currentQualityDesc = currentQualityDesc,
        controls = controls,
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
        shutdownAtMillis = shutdownAtMillis,
        shutdownMinutes = shutdownMinutes,
        shutdownExitsApp = shutdownExitsApp,
        onShutdownExitsAppChange = { shutdownExitsApp = it },
        onApplyShutdownMinutes = { minutes ->
            shutdownMinutes = minutes.takeIf { it > 0 }
            shutdownAtMillis = shutdownMinutes?.let { SystemClock.elapsedRealtime() + it * 60_000L }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            showShutdownTimerDialog = false
=======
            panels.showShutdownTimerDialog = false
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            panels.showShutdownTimerDialog = false
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            panels.showShutdownTimerDialog = false
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            panels.showShutdownTimerDialog = false
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            panels.showShutdownTimerDialog = false
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            panels.showShutdownTimerDialog = false
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            val message = if (minutes == 0) {
                context.getString(R.string.sm_live_timer_cancelled)
            } else if (shutdownExitsApp) {
                context.getString(R.string.sm_live_timer_exit_app_in, minutes)
            } else {
                context.getString(R.string.sm_live_timer_pause_in, minutes)
            }
            showLiveFeedback(message)
        },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        showContributionRankSheet = showContributionRankSheet,
        onDismissContributionRankSheet = { showContributionRankSheet = false },
        anchorInfo = anchorInfo,
        roomInfo = roomInfo,
        onUserClick = onUserClick,
        fansPanelUrl = fansPanelUrl,
        onDismissFansPanel = { fansPanelUrl = null },
        showShareMessageSheet = showShareMessageSheet,
        onDismissShareMessageSheet = { showShareMessageSheet = false },
=======
        anchorInfo = anchorInfo,
        roomInfo = roomInfo,
        onUserClick = onUserClick,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        anchorInfo = anchorInfo,
        roomInfo = roomInfo,
        onUserClick = onUserClick,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        anchorInfo = anchorInfo,
        roomInfo = roomInfo,
        onUserClick = onUserClick,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        anchorInfo = anchorInfo,
        roomInfo = roomInfo,
        onUserClick = onUserClick,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        anchorInfo = anchorInfo,
        roomInfo = roomInfo,
        onUserClick = onUserClick,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        anchorInfo = anchorInfo,
        roomInfo = roomInfo,
        onUserClick = onUserClick,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        liveCoverForUi = liveCoverForUi,
    )

    LiveDanmakuInputSheetHost(
        viewModel = viewModel,
        danmakuPermission = successState?.danmakuPermission,
        medalContent = medalContent,
        showLiveFeedback = showLiveFeedback,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        showSendDanmakuSheetState = showSendDanmakuSheetState,
        showEmoticonSheetState = showEmoticonSheetState,
        danmakuDraftState = danmakuDraftState,
=======
        showSendDanmakuSheetState = panels.showSendDanmakuSheetState,
        showEmoticonSheetState = panels.showEmoticonSheetState,
        danmakuDraftState = panels.danmakuDraftState,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        showSendDanmakuSheetState = panels.showSendDanmakuSheetState,
        showEmoticonSheetState = panels.showEmoticonSheetState,
        danmakuDraftState = panels.danmakuDraftState,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        showSendDanmakuSheetState = panels.showSendDanmakuSheetState,
        showEmoticonSheetState = panels.showEmoticonSheetState,
        danmakuDraftState = panels.danmakuDraftState,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        showSendDanmakuSheetState = panels.showSendDanmakuSheetState,
        showEmoticonSheetState = panels.showEmoticonSheetState,
        danmakuDraftState = panels.danmakuDraftState,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        showSendDanmakuSheetState = panels.showSendDanmakuSheetState,
        showEmoticonSheetState = panels.showEmoticonSheetState,
        danmakuDraftState = panels.danmakuDraftState,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        showSendDanmakuSheetState = panels.showSendDanmakuSheetState,
        showEmoticonSheetState = panels.showEmoticonSheetState,
        danmakuDraftState = panels.danmakuDraftState,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )

    LiveStreamSourceSheetHost(
        viewModel = viewModel,
        showLiveFeedback = showLiveFeedback,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        showStreamSourceSheetState = showStreamSourceSheetState,
=======
        showStreamSourceSheetState = panels.showStreamSourceSheetState,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        showStreamSourceSheetState = panels.showStreamSourceSheetState,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        showStreamSourceSheetState = panels.showStreamSourceSheetState,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        showStreamSourceSheetState = panels.showStreamSourceSheetState,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        showStreamSourceSheetState = panels.showStreamSourceSheetState,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        showStreamSourceSheetState = panels.showStreamSourceSheetState,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )

    if (!pipPresentation) {
        com.android.purebilibili.core.ui.components.AppSnackbarHost(
            hostState = liveSnackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 16.dp),
        )
    }
    }
}

@Composable
private fun LiveRoomAudioTimerAndNearbyEffects(
    context: android.content.Context,
    activity: android.app.Activity?,
    exoPlayer: ExoPlayer,
    viewModel: LivePlayerViewModel,
    miniPlayerManager: MiniPlayerManager,
    playerViewRefProvider: () -> PlayerView?,
    isLiveAudioOnly: Boolean,
    trackSelectionBeforeAudioOnlyProvider: () -> androidx.media3.common.TrackSelectionParameters?,
    onTrackSelectionBeforeAudioOnlyChange: (androidx.media3.common.TrackSelectionParameters?) -> Unit,
    shutdownAtMillis: Long?,
    shutdownExitsApp: Boolean,
    onShutdownTimerFired: () -> Unit,
    showLiveFeedback: (String) -> Unit,
    bilibiliRoomId: Long,
    liveTitle: String,
    liveCover: String,
    uname: String,
    siteId: String,
    successState: LivePlayerState.Success?,
    liveDanmakuEnabledPreference: Boolean,
    currentQualityDesc: String,
) {
    LaunchedEffect(exoPlayer, isLiveAudioOnly) {
        if (isLiveAudioOnly) {
            if (trackSelectionBeforeAudioOnlyProvider() == null) {
                onTrackSelectionBeforeAudioOnlyChange(exoPlayer.trackSelectionParameters)
            }
            exoPlayer.trackSelectionParameters = resolveLiveTrackSelectionParametersForAudioOnly(
                currentTrackSelectionParameters = exoPlayer.trackSelectionParameters,
                isAudioOnly = true,
            )
            exoPlayer.clearVideoSurface()
            playerViewRefProvider()?.player = null
            CrashReporter.markLivePlaybackStage("audio_only_video_disabled")
        } else {
            trackSelectionBeforeAudioOnlyProvider()?.let { originalParams ->
                exoPlayer.trackSelectionParameters = originalParams
                onTrackSelectionBeforeAudioOnlyChange(null)
                CrashReporter.markLivePlaybackStage("audio_only_video_restored")
            }
            playerViewRefProvider()?.player = exoPlayer
        }
    }

    LaunchedEffect(shutdownAtMillis, exoPlayer) {
        val target = shutdownAtMillis ?: return@LaunchedEffect
        delay((target - SystemClock.elapsedRealtime()).coerceAtLeast(0L))
        if (shutdownAtMillis != target) return@LaunchedEffect
        onShutdownTimerFired()
        exoPlayer.pause()
        viewModel.setLivePlaybackRequested(false)
        if (shutdownExitsApp) {
            miniPlayerManager.markLeavingByNavigation(forceStop = true)
            activity?.finishAffinity()
        } else {
            showLiveFeedback(context.getString(R.string.sm_live_timer_paused_toast))
        }
    }

    LaunchedEffect(exoPlayer, liveCover, liveTitle, uname) {
        miniPlayerManager.setLiveInfo(
            roomId = bilibiliRoomId,
            title = liveTitle,
            cover = liveCover,
            uname = uname,
            externalPlayer = exoPlayer,
        )
    }

    val nearbyLiveQualityId = successState?.currentQuality ?: 0
    val nearbyLiveDanmakuEnabled = successState?.isDanmakuEnabled ?: liveDanmakuEnabledPreference
    val nearbyLiveAvailableQualities = remember(successState?.qualityList) {
        successState?.qualityList?.map { it.qn }.orEmpty()
    }
    DisposableEffect(
        exoPlayer,
        bilibiliRoomId,
        liveTitle,
        uname,
        liveCover,
        siteId,
        nearbyLiveQualityId,
        currentQualityDesc,
        nearbyLiveDanmakuEnabled,
        nearbyLiveAvailableQualities,
    ) {
        if (siteId == "bilibili" && bilibiliRoomId > 0L) {
            com.android.purebilibili.feature.nearby.NearbyPlaybackBridge.bindLive(
                roomId = bilibiliRoomId,
                title = liveTitle,
                uname = uname,
                cover = liveCover,
                player = exoPlayer,
                qualityId = nearbyLiveQualityId,
                qualityLabel = currentQualityDesc.takeUnless { it == context.getString(R.string.sm_live_quality_auto) }.orEmpty(),
                danmakuEnabled = nearbyLiveDanmakuEnabled,
                availableQualityIds = nearbyLiveAvailableQualities,
                onChangeQuality = { viewModel.changeQuality(it) },
            )
        }
        onDispose {
            com.android.purebilibili.feature.nearby.NearbyPlaybackBridge.unbindLive(exoPlayer)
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
private fun LiveRoomSettingsAndSheetDialogsHost(
    context: Context,
    coroutineScope: kotlinx.coroutines.CoroutineScope,
    viewModel: LivePlayerViewModel,
    successState: LivePlayerState.Success?,
    settingsStyle: com.android.purebilibili.core.theme.AppUiStyle,
    settingsIconStyle: com.android.purebilibili.core.ui.AppIconStyle,
    isFullscreen: Boolean,
    isLandscape: Boolean,
    isPlaying: Boolean,
    liveDanmakuSettingsSource: com.android.purebilibili.core.ui.components.AppGlassMenuSource,
    livePlayerBackdrop: () -> top.yukonga.miuix.kmp.blur.Backdrop?,
    showDanmakuSettingsDialog: Boolean,
    onDismissDanmakuSettingsDialog: () -> Unit,
    liveDanmakuDisplayArea: Float,
    liveDanmakuStylePreview: Map<LiveDanmakuStyleOption, Float>,
    normalDanmakuSettings: DanmakuSettings,
    fullscreenDanmakuSettings: DanmakuSettings,
    liveDanmakuSettings: DanmakuSettings,
    liveDanmakuSettingsScope: DanmakuSettingsScope,
    draggingLiveDanmakuStyles: MutableMap<LiveDanmakuStyleOption, Float>,
    pendingLiveDanmakuStyles: MutableMap<LiveDanmakuStyleOption, Float>,
    liveDanmakuWriteMutex: kotlinx.coroutines.sync.Mutex,
    savedLiveSuperChatMaxWidthDp: Int,
    savedLiveSuperChatOpacity: Float,
    savedLiveSuperChatScale: Float,
    liveSuperChatEnabled: Boolean,
    liveSuperChatPanelEnabled: Boolean,
    liveSuperChatFlashEnabled: Boolean,
    liveSuperChatPersistent: Boolean,
    liveSuperChatMaxWidthDp: Int,
    liveSuperChatOpacity: Float,
    liveSuperChatScale: Float,
    liveKeyboardControlsEnabled: Boolean,
    onToggleLiveDanmaku: () -> Unit,
    onOpenBlockSettings: () -> Unit,
    showLiveFeedback: (String) -> Unit,
    showBlockDialogState: MutableState<Boolean>,
    reportTargetState: MutableState<LiveDanmakuItem?>,
    showPlayerInfoDialog: Boolean,
    onDismissPlayerInfoDialog: () -> Unit,
    bilibiliRoomId: Long,
    liveRoomTitle: String,
    currentQualityDesc: String,
    videoAspectRatio: VideoAspectRatio,
    showShutdownTimerDialog: Boolean,
    onDismissShutdownTimerDialog: () -> Unit,
    shutdownAtMillis: Long?,
    shutdownMinutes: Int?,
    shutdownExitsApp: Boolean,
    onShutdownExitsAppChange: (Boolean) -> Unit,
    onApplyShutdownMinutes: (Int) -> Unit,
    showContributionRankSheet: Boolean,
    onDismissContributionRankSheet: () -> Unit,
    anchorInfo: AnchorInfo,
    roomInfo: RoomInfo,
    onUserClick: (Long) -> Unit,
    fansPanelUrl: String?,
    onDismissFansPanel: () -> Unit,
    showShareMessageSheet: Boolean,
    onDismissShareMessageSheet: () -> Unit,
    liveCoverForUi: String,
) {
    if (showDanmakuSettingsDialog) {
        LiveDanmakuSettingsDialog(
            uiStyle = settingsStyle,
            iconStyle = settingsIconStyle,
            isFullscreen = isFullscreen,
            source = liveDanmakuSettingsSource,
            backdrop = livePlayerBackdrop(),
            danmakuEnabled = successState?.isDanmakuEnabled ?: true,
            displayArea = liveDanmakuDisplayArea,
            normalFontScale = liveDanmakuStylePreview[LiveDanmakuStyleOption.NormalFontScale] ?: normalDanmakuSettings.fontScale,
            fullscreenFontScale = liveDanmakuStylePreview[LiveDanmakuStyleOption.FullscreenFontScale] ?: fullscreenDanmakuSettings.fontScale,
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
private fun LiveDanmakuPreferencesDialog(
    context: Context,
    coroutineScope: kotlinx.coroutines.CoroutineScope,
    viewModel: LivePlayerViewModel,
    preferences: LiveRoomPreferences,
    panels: LiveRoomPanels,
    danmakuEnabled: Boolean,
    settingsStyle: AppUiStyle,
    settingsIconStyle: AppIconStyle,
    liveDanmakuSettingsSource: com.android.purebilibili.core.ui.components.AppGlassMenuSource,
    livePlayerBackdrop: PlayerPageBackdropCapture,
    onToggleLiveDanmaku: () -> Unit,
    onOpenBlockSettings: () -> Unit,
    showLiveFeedback: (String) -> Unit,
) {
    if (panels.showDanmakuSettingsDialog) {
        DisposableEffect(preferences) { onDispose { preferences.discardPreview() } }
        val liveDanmakuSettings = preferences.danmaku
        val onDismissDanmakuSettingsDialog = { panels.showDanmakuSettingsDialog = false }
        LiveDanmakuSettingsDialog(
            uiStyle = settingsStyle,
            iconStyle = settingsIconStyle,
            isFullscreen = preferences.isFullscreen,
            source = liveDanmakuSettingsSource,
            backdrop = livePlayerBackdrop.readyBackdrop,
            danmakuEnabled = danmakuEnabled,
            displayArea = liveDanmakuSettings.displayArea,
            normalFontScale = preferences.preview[LiveDanmakuStyleOption.NormalFontScale] ?: preferences.normal.fontScale,
            fullscreenFontScale = preferences.preview[LiveDanmakuStyleOption.FullscreenFontScale] ?: preferences.fullscreen.fontScale,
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
            advancedSettings = liveDanmakuSettings,
            opacity = liveDanmakuSettings.opacity,
            speed = liveDanmakuSettings.speed,
            allowScroll = liveDanmakuSettings.allowScroll,
            allowTop = liveDanmakuSettings.allowTop,
            allowBottom = liveDanmakuSettings.allowBottom,
            allowColorful = liveDanmakuSettings.allowColorful,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            superChatEnabled = liveSuperChatEnabled,
            onSuperChatEnabledChange = { enabled ->
                coroutineScope.launch { SettingsManager.setLiveSuperChatEnabled(context, enabled) }
            },
            superChatPanelEnabled = liveSuperChatPanelEnabled,
            onToggleSuperChatPanel = {
                coroutineScope.launch { SettingsManager.setLiveSuperChatPanelEnabled(context, !liveSuperChatPanelEnabled) }
            },
            superChatFlashEnabled = liveSuperChatFlashEnabled,
            superChatPersistent = liveSuperChatPersistent,
            superChatMaxWidthDp = liveSuperChatMaxWidthDp,
            superChatOpacity = liveSuperChatOpacity,
            superChatScale = liveSuperChatScale,
            keyboardControlsEnabled = liveKeyboardControlsEnabled,
            onToggleDanmaku = onToggleLiveDanmaku,
            onDisplayAreaSelected = { area ->
                coroutineScope.launch {
                    SettingsManager.setDanmakuArea(context, area, liveDanmakuSettingsScope)
                }
            },
            onStylePreview = { option, value -> draggingLiveDanmakuStyles[option] = value },
            onStyleChanged = { option, value ->
                val saved = savedLiveDanmakuStyleValue(
                    option, normalDanmakuSettings, fullscreenDanmakuSettings, isLandscape,
                    savedLiveSuperChatMaxWidthDp, savedLiveSuperChatOpacity, savedLiveSuperChatScale,
                )
                if (kotlin.math.abs(saved - value) < 0.0001f) pendingLiveDanmakuStyles.remove(option)
                else pendingLiveDanmakuStyles[option] = value
                draggingLiveDanmakuStyles.remove(option)
                coroutineScope.launch {
                    try {
                        liveDanmakuWriteMutex.withLock {
                            when (option) {
                                LiveDanmakuStyleOption.NormalFontScale -> SettingsManager.setDanmakuFontScale(context, value, DanmakuSettingsScope.PORTRAIT)
                                LiveDanmakuStyleOption.FullscreenFontScale -> SettingsManager.setDanmakuFontScale(context, value, DanmakuSettingsScope.LANDSCAPE)
                                LiveDanmakuStyleOption.Opacity -> SettingsManager.setDanmakuOpacity(context, value, liveDanmakuSettingsScope)
                                LiveDanmakuStyleOption.Speed -> SettingsManager.setDanmakuSpeed(context, value, liveDanmakuSettingsScope)
                                LiveDanmakuStyleOption.FontWeight -> SettingsManager.setDanmakuFontWeight(context, value.roundToInt(), liveDanmakuSettingsScope)
                                LiveDanmakuStyleOption.StrokeWidth -> SettingsManager.setDanmakuStrokeWidth(context, value, liveDanmakuSettingsScope)
                                LiveDanmakuStyleOption.LineHeight -> SettingsManager.setDanmakuLineHeight(context, value, liveDanmakuSettingsScope)
                                LiveDanmakuStyleOption.ScrollDuration -> SettingsManager.setDanmakuScrollDurationSeconds(context, value, liveDanmakuSettingsScope)
                                LiveDanmakuStyleOption.StaticDuration -> SettingsManager.setDanmakuStaticDurationSeconds(context, value, liveDanmakuSettingsScope)
                                LiveDanmakuStyleOption.SuperChatWidth -> SettingsManager.setLiveSuperChatMaxWidthDp(context, value.roundToInt())
                                LiveDanmakuStyleOption.SuperChatOpacity -> SettingsManager.setLiveSuperChatFlashOpacity(context, value)
                                LiveDanmakuStyleOption.SuperChatScale -> SettingsManager.setLiveSuperChatFlashScale(context, value)
                            }
                        }
                    } catch (cancelled: kotlinx.coroutines.CancellationException) {
                        throw cancelled
                    } catch (error: Exception) {
                        if (pendingLiveDanmakuStyles[option] == value) pendingLiveDanmakuStyles.remove(option)
                        showLiveFeedback(context.getString(R.string.sm_live_dm_save_failed))
                    }
                }
            },
            onMassiveModeChanged = { value ->
                coroutineScope.launch { SettingsManager.setDanmakuMassiveMode(context, value, liveDanmakuSettingsScope) }
            },
            onTextColorChanged = { color ->
                coroutineScope.launch { SettingsManager.setDanmakuTextColor(context, color, liveDanmakuSettingsScope) }
            },
            onStaticToScrollChanged = { value ->
                coroutineScope.launch { SettingsManager.setDanmakuStaticToScroll(context, value, liveDanmakuSettingsScope) }
            },
            onFixedVelocityChanged = { value ->
                coroutineScope.launch { SettingsManager.setDanmakuScrollFixedVelocity(context, value, liveDanmakuSettingsScope) }
            },
            onToggleAllowScroll = {
                coroutineScope.launch {
                    SettingsManager.setDanmakuAllowScroll(context, !liveDanmakuSettings.allowScroll, liveDanmakuSettingsScope)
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
            superChatEnabled = preferences.superChatEnabled,
            onSuperChatEnabledChange = { enabled ->
                coroutineScope.launch { SettingsManager.setLiveSuperChatEnabled(context, enabled) }
            },
            superChatPanelEnabled = preferences.panelEnabled,
            onToggleSuperChatPanel = {
                coroutineScope.launch { SettingsManager.setLiveSuperChatPanelEnabled(context, !preferences.panelEnabled) }
            },
            superChatFlashEnabled = preferences.flashEnabled,
            superChatPersistent = preferences.persistent,
            superChatMaxWidthDp = preferences.flashStyle.value.width,
            superChatOpacity = preferences.flashStyle.value.opacity,
            superChatScale = preferences.flashStyle.value.scale,
            keyboardControlsEnabled = preferences.keyboardEnabled,
            onToggleDanmaku = onToggleLiveDanmaku,
            onStylePreview = preferences::previewStyle,
            onStyleChanged = { option, value ->
                preferences.commitStyle(option, value, context, coroutineScope, showLiveFeedback)
            },
            onMassiveModeChanged = { value ->
                coroutineScope.launch { SettingsManager.setDanmakuMassiveMode(context, value, preferences.scope) }
            },
            onTextColorChanged = { color ->
                coroutineScope.launch { SettingsManager.setDanmakuTextColor(context, color, preferences.scope) }
            },
            onStaticToScrollChanged = { value ->
                coroutineScope.launch { SettingsManager.setDanmakuStaticToScroll(context, value, preferences.scope) }
            },
            onFixedVelocityChanged = { value ->
                coroutineScope.launch { SettingsManager.setDanmakuScrollFixedVelocity(context, value, preferences.scope) }
            },
            onToggleAllowScroll = {
                coroutineScope.launch {
                    SettingsManager.setDanmakuAllowScroll(context, !liveDanmakuSettings.allowScroll, preferences.scope)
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
            },
            onToggleAllowTop = {
                coroutineScope.launch {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    SettingsManager.setDanmakuAllowTop(context, !liveDanmakuSettings.allowTop, liveDanmakuSettingsScope)
=======
                    SettingsManager.setDanmakuAllowTop(context, !liveDanmakuSettings.allowTop, preferences.scope)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    SettingsManager.setDanmakuAllowTop(context, !liveDanmakuSettings.allowTop, preferences.scope)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    SettingsManager.setDanmakuAllowTop(context, !liveDanmakuSettings.allowTop, preferences.scope)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    SettingsManager.setDanmakuAllowTop(context, !liveDanmakuSettings.allowTop, preferences.scope)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    SettingsManager.setDanmakuAllowTop(context, !liveDanmakuSettings.allowTop, preferences.scope)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    SettingsManager.setDanmakuAllowTop(context, !liveDanmakuSettings.allowTop, preferences.scope)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                }
            },
            onToggleAllowBottom = {
                coroutineScope.launch {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    SettingsManager.setDanmakuAllowBottom(context, !liveDanmakuSettings.allowBottom, liveDanmakuSettingsScope)
=======
                    SettingsManager.setDanmakuAllowBottom(context, !liveDanmakuSettings.allowBottom, preferences.scope)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    SettingsManager.setDanmakuAllowBottom(context, !liveDanmakuSettings.allowBottom, preferences.scope)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    SettingsManager.setDanmakuAllowBottom(context, !liveDanmakuSettings.allowBottom, preferences.scope)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    SettingsManager.setDanmakuAllowBottom(context, !liveDanmakuSettings.allowBottom, preferences.scope)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    SettingsManager.setDanmakuAllowBottom(context, !liveDanmakuSettings.allowBottom, preferences.scope)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    SettingsManager.setDanmakuAllowBottom(context, !liveDanmakuSettings.allowBottom, preferences.scope)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                }
            },
            onToggleAllowColorful = {
                coroutineScope.launch {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    SettingsManager.setDanmakuAllowColorful(context, !liveDanmakuSettings.allowColorful, liveDanmakuSettingsScope)
=======
                    SettingsManager.setDanmakuAllowColorful(context, !liveDanmakuSettings.allowColorful, preferences.scope)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    SettingsManager.setDanmakuAllowColorful(context, !liveDanmakuSettings.allowColorful, preferences.scope)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    SettingsManager.setDanmakuAllowColorful(context, !liveDanmakuSettings.allowColorful, preferences.scope)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    SettingsManager.setDanmakuAllowColorful(context, !liveDanmakuSettings.allowColorful, preferences.scope)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    SettingsManager.setDanmakuAllowColorful(context, !liveDanmakuSettings.allowColorful, preferences.scope)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    SettingsManager.setDanmakuAllowColorful(context, !liveDanmakuSettings.allowColorful, preferences.scope)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                }
            },
            onToggleSuperChatFlash = {
                coroutineScope.launch {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    SettingsManager.setLiveSuperChatFlashEnabled(context, !liveSuperChatFlashEnabled)
                }
            },
            onToggleSuperChatPersistent = {
                viewModel.setSuperChatPersistence(!liveSuperChatPersistent)
                coroutineScope.launch {
                    SettingsManager.setLiveSuperChatPersistent(context, !liveSuperChatPersistent)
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
                    SettingsManager.setLiveSuperChatFlashEnabled(context, !preferences.flashEnabled)
                }
            },
            onToggleSuperChatPersistent = {
                viewModel.setSuperChatPersistence(!preferences.persistent)
                coroutineScope.launch {
                    SettingsManager.setLiveSuperChatPersistent(context, !preferences.persistent)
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
            },
            onToggleKeyboardControls = {
                coroutineScope.launch {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    SettingsManager.setLiveKeyboardControlsEnabled(context, !liveKeyboardControlsEnabled)
=======
                    SettingsManager.setLiveKeyboardControlsEnabled(context, !preferences.keyboardEnabled)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                    SettingsManager.setLiveKeyboardControlsEnabled(context, !preferences.keyboardEnabled)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    SettingsManager.setLiveKeyboardControlsEnabled(context, !preferences.keyboardEnabled)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    SettingsManager.setLiveKeyboardControlsEnabled(context, !preferences.keyboardEnabled)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    SettingsManager.setLiveKeyboardControlsEnabled(context, !preferences.keyboardEnabled)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    SettingsManager.setLiveKeyboardControlsEnabled(context, !preferences.keyboardEnabled)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                }
            },
            onOpenBlock = {
                onDismissDanmakuSettingsDialog()
                onOpenBlockSettings()
            },
            onDismiss = onDismissDanmakuSettingsDialog,
        )
    }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD

    LiveModerationDialogs(
        viewModel = viewModel,
        showBlockDialogState = showBlockDialogState,
        reportTargetState = reportTargetState,
    )

    if (showPlayerInfoDialog) {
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
}

@Composable
private fun LiveRoomSheetDialogs(
    panels: LiveRoomPanels,
<<<<<<< HEAD
<<<<<<< HEAD
=======
    isLandscape: Boolean,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    isLandscape: Boolean,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    successState: LivePlayerState.Success?,
    playback: LivePlaybackSignals,
    showLiveFeedback: (String) -> Unit,
    bilibiliRoomId: Long,
    liveRoomTitle: String,
    currentQualityDesc: String,
    controls: LiveRoomControlState,
    shutdownAtMillis: Long?,
    shutdownMinutes: Int?,
    shutdownExitsApp: Boolean,
    onShutdownExitsAppChange: (Boolean) -> Unit,
    onApplyShutdownMinutes: (Int) -> Unit,
    anchorInfo: AnchorInfo,
    roomInfo: RoomInfo,
    onUserClick: (Long) -> Unit,
    liveCoverForUi: String,
) {
    if (panels.showPlayerInfoDialog) {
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
        LivePlayerInfoDialog(
            roomId = bilibiliRoomId,
            roomTitle = liveRoomTitle,
            currentQuality = currentQualityDesc,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            videoFit = localizedVideoAspectRatioLabel(videoAspectRatio),
            isAudioOnly = successState?.isAudioOnly ?: false,
            isPlaying = isPlaying,
            playUrl = successState?.playUrl.orEmpty(),
            onDismiss = onDismissPlayerInfoDialog,
        )
    }

    if (showShutdownTimerDialog) {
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
            videoFit = localizedVideoAspectRatioLabel(controls.aspectRatio),
            isAudioOnly = successState?.isAudioOnly ?: false,
            isPlaying = playback.playing,
            playUrl = successState?.playUrl.orEmpty(),
<<<<<<< HEAD
<<<<<<< HEAD
=======
            isLandscape = isLandscape,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            isLandscape = isLandscape,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            onDismiss = { panels.showPlayerInfoDialog = false },
        )
    }

    if (panels.showShutdownTimerDialog) {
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
        LiveShutdownTimerDialog(
            activeTargetMillis = shutdownAtMillis,
            selectedMinutes = shutdownMinutes,
            exitApp = shutdownExitsApp,
<<<<<<< HEAD
<<<<<<< HEAD
            onExitAppChange = onShutdownExitsAppChange,
            onSetMinutes = onApplyShutdownMinutes,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            onDismiss = onDismissShutdownTimerDialog,
        )
    }

    if (showContributionRankSheet) {
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            isLandscape = isLandscape,
            onExitAppChange = onShutdownExitsAppChange,
            onSetMinutes = onApplyShutdownMinutes,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            isLandscape = isLandscape,
            onExitAppChange = onShutdownExitsAppChange,
            onSetMinutes = onApplyShutdownMinutes,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            onDismiss = { panels.showShutdownTimerDialog = false },
        )
    }

    if (panels.showContributionRankSheet) {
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
        LiveContributionRankSheet(
            roomTitle = liveRoomTitle,
            anchorInfo = anchorInfo,
            roomInfo = roomInfo,
            onUserClick = onUserClick,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            onDismiss = onDismissContributionRankSheet,
        )
    }

    fansPanelUrl?.let { url ->
        com.android.purebilibili.feature.web.WebViewScreen(
            url = url,
            title = stringResource(R.string.sm_live_fans_club),
            onBack = onDismissFansPanel,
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
            onDismiss = { panels.showContributionRankSheet = false },
        )
    }

    panels.fansPanelUrl?.let { url ->
        com.android.purebilibili.feature.web.WebViewScreen(
            url = url,
            title = stringResource(R.string.sm_live_fans_club),
            onBack = { panels.fansPanelUrl = null },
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
            mobileUserAgent = true,
            sheetHeightFraction = 0.8f,
        )
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    if (showShareMessageSheet) {
=======
    if (panels.showShareMessageSheet) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    if (panels.showShareMessageSheet) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    if (panels.showShareMessageSheet) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    if (panels.showShareMessageSheet) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    if (panels.showShareMessageSheet) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    if (panels.showShareMessageSheet) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        LiveShareToMessageSheet(
            roomId = bilibiliRoomId,
            roomTitle = liveRoomTitle,
            cover = liveCoverForUi,
            author = anchorInfo.uname,
            authorId = anchorInfo.uid,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            onDismiss = onDismissShareMessageSheet,
=======
            onDismiss = { panels.showShareMessageSheet = false },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            onDismiss = { panels.showShareMessageSheet = false },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            onDismiss = { panels.showShareMessageSheet = false },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            onDismiss = { panels.showShareMessageSheet = false },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            onDismiss = { panels.showShareMessageSheet = false },
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            onDismiss = { panels.showShareMessageSheet = false },
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            onResult = { _, message -> showLiveFeedback(message) },
        )
    }
}

@Composable
private fun LivePortraitOverlayAppBar(
    roomTitle: String,
    anchorInfo: AnchorInfo,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    subtitle: String,
=======
    watchedText: String,
    durationText: String,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    watchedText: String,
    durationText: String,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    watchedText: String,
    durationText: String,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    watchedText: String,
    durationText: String,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    watchedText: String,
    durationText: String,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    watchedText: String,
    durationText: String,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    onBack: () -> Unit,
    onUserClick: (Long) -> Unit,
    onOpenFansPanel: (() -> Unit)?,
    onCopyLink: () -> Unit,
    onShare: () -> Unit,
    onShareToMessage: () -> Unit,
    onOpenBrowser: () -> Unit,
    onlineRankText: String,
    onOpenRank: () -> Unit,
    modifier: Modifier = Modifier
) {
    val roomColorTokens = resolveLiveBiliPaiRoomColorTokens()
    val backIcon = rememberAppBackIcon()
    val glass = com.android.purebilibili.core.ui.LocalAppThemeConfig.current.liquidGlassEnabled
    val headerModifier = modifier
        .fillMaxWidth()
        .statusBarsPadding()
        .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal))
        .height(56.dp)
        .padding(horizontal = 14.dp)
    val moreSource = com.android.purebilibili.core.ui.components.rememberAppGlassMenuSource()
    Row(modifier = headerModifier, verticalAlignment = Alignment.CenterVertically) {
        LiveRoomHeaderGlassButton(glass = glass) {
            AppIconButton(
                onClick = onBack,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                modifier = Modifier.size(if (glass) 34.dp else 40.dp)
=======
                modifier = Modifier.size(if (glass) 34.dp else 48.dp)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                modifier = Modifier.size(if (glass) 34.dp else 48.dp)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                modifier = Modifier.size(if (glass) 34.dp else 48.dp)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                modifier = Modifier.size(if (glass) 34.dp else 48.dp)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                modifier = Modifier.size(if (glass) 34.dp else 48.dp)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                modifier = Modifier.size(if (glass) 34.dp else 48.dp)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            ) {
                AppIcon(
                    backIcon,
                    contentDescription = stringResource(R.string.common_back),
                    tint = roomColorTokens.inputOverlayColor
                )
            }
        }

        Row(
            modifier = Modifier.weight(1f).padding(horizontal = 10.dp)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                .clickable(enabled = anchorInfo.uid > 0L) { onUserClick(anchorInfo.uid) },
=======
                .clickable(enabled = anchorInfo.uid > 0L) { onUserClick(anchorInfo.uid) }.heightIn(min = 48.dp),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                .clickable(enabled = anchorInfo.uid > 0L) { onUserClick(anchorInfo.uid) }.heightIn(min = 48.dp),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                .clickable(enabled = anchorInfo.uid > 0L) { onUserClick(anchorInfo.uid) }.heightIn(min = 48.dp),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                .clickable(enabled = anchorInfo.uid > 0L) { onUserClick(anchorInfo.uid) }.heightIn(min = 48.dp),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                .clickable(enabled = anchorInfo.uid > 0L) { onUserClick(anchorInfo.uid) }.heightIn(min = 48.dp),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                .clickable(enabled = anchorInfo.uid > 0L) { onUserClick(anchorInfo.uid) }.heightIn(min = 48.dp),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            PageAwareAsyncImage(
                model = anchorInfo.face,
                contentDescription = stringResource(R.string.sm_live_streamer_avatar),
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(34.dp).clip(CircleShape),
            )
            Column(Modifier.weight(1f)) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                Row(verticalAlignment = Alignment.CenterVertically) {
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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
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
                    AppText(
                        anchorInfo.uname.ifBlank { roomTitle },
                        modifier = Modifier.weight(1f, fill = false),
                        color = LiveStatusPalette.MediaContent,
                        style = MaterialTheme.typography.bodyMedium, maxLines = 1, overflow = TextOverflow.Ellipsis,
                    )
                    if (onlineRankText.isNotBlank()) {
<<<<<<< HEAD
<<<<<<< HEAD
                        AppText(
                            onlineRankText,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            modifier = Modifier.padding(start = 10.dp).clickable(onClick = onOpenRank),
                            color = LiveStatusPalette.MediaContent, style = MaterialTheme.typography.bodySmall,
                            maxLines = 1, overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
                AppText(
                    subtitle, color = LiveStatusPalette.MediaContent.copy(alpha = 0.75f),
                    style = MaterialTheme.typography.bodySmall, maxLines = 1, overflow = TextOverflow.Ellipsis,
                )
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
                            modifier = Modifier.clickable(onClick = onOpenRank),
                            color = LiveStatusPalette.MediaContent,
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis,
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        com.android.purebilibili.core.ui.components.AppAnimatedCounterText(
                            text = onlineRankText,
                            modifier = Modifier.clickable(onClick = onOpenRank),
                            color = LiveStatusPalette.MediaContent,
                            style = MaterialTheme.typography.bodySmall,
                            identity = anchorInfo.uid,
                            tabularFigures = true,
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        )
                    }
                }
                val subtitleColor = LiveStatusPalette.MediaContent.copy(alpha = 0.75f)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    if (watchedText.isNotBlank()) {
<<<<<<< HEAD
<<<<<<< HEAD
                        AppText(
                            watchedText,
                            color = subtitleColor,
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis,
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        com.android.purebilibili.core.ui.components.AppAnimatedCounterText(
                            text = watchedText,
                            color = subtitleColor,
                            style = MaterialTheme.typography.bodySmall,
                            identity = anchorInfo.uid,
                            tabularFigures = true,
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        )
                    }
                    if (durationText.isNotBlank()) {
                        AppText(
                            durationText,
                            modifier = Modifier.weight(1f),
                            color = subtitleColor,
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
        LiveRoomHeaderGlassButton(
            glass = glass,
            modifier = if (glass) Modifier.appGlassMenuSource(moreSource) else Modifier,
        ) {
            val nearbyHandoff = com.android.purebilibili.feature.nearby.LocalNearbyHandoff.current
            AppWindowActionMenu(
                compact = glass,
                source = moreSource.takeIf { glass },
                sourceCapturedByParent = glass,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                anchorModifier = Modifier.size(if (glass) 34.dp else 30.dp),
                modifier = Modifier.size(if (glass) 34.dp else 30.dp),
=======
                anchorModifier = Modifier.size(if (glass) 34.dp else 48.dp),
                modifier = Modifier.size(if (glass) 34.dp else 48.dp),
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                anchorModifier = Modifier.size(if (glass) 34.dp else 48.dp),
                modifier = Modifier.size(if (glass) 34.dp else 48.dp),
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                anchorModifier = Modifier.size(if (glass) 34.dp else 48.dp),
                modifier = Modifier.size(if (glass) 34.dp else 48.dp),
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                anchorModifier = Modifier.size(if (glass) 34.dp else 48.dp),
                modifier = Modifier.size(if (glass) 34.dp else 48.dp),
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                anchorModifier = Modifier.size(if (glass) 34.dp else 48.dp),
                modifier = Modifier.size(if (glass) 34.dp else 48.dp),
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                anchorModifier = Modifier.size(if (glass) 34.dp else 48.dp),
                modifier = Modifier.size(if (glass) 34.dp else 48.dp),
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                groups = listOf(
                    buildList {
                        if (nearbyHandoff != null && com.android.purebilibili.feature.nearby.NEARBY_HANDOFF_ENABLED) {
                            add(AppWindowAction(
                                label = com.android.purebilibili.feature.nearby.NEARBY_TITLE,
                                icon = Icons.Outlined.Devices,
                                onClick = nearbyHandoff.openDevices,
                            ))
                        }
                        if (onOpenFansPanel != null) add(AppWindowAction(
                            label = stringResource(R.string.sm_live_fans_club),
                            icon = Icons.Outlined.Groups,
                            onClick = onOpenFansPanel,
                        ))
                        add(AppWindowAction(
                            label = stringResource(R.string.sm_live_copy_link),
                            icon = Icons.Outlined.ContentCopy,
                            onClick = onCopyLink,
                        ))
                        add(AppWindowAction(
                            label = stringResource(R.string.sm_live_share_room),
                            icon = Icons.Outlined.Share,
                            onClick = onShare,
                        ))
                        add(AppWindowAction(
                            label = stringResource(R.string.sm_live_open_in_browser),
                            icon = Icons.Outlined.OpenInBrowser,
                            onClick = onOpenBrowser,
                        ))
                        add(AppWindowAction(
                            label = stringResource(R.string.sm_live_share_to_chat),
                            icon = Icons.AutoMirrored.Outlined.ForwardToInbox,
                            onClick = onShareToMessage,
                        ))
                    },
                ),
            ) {
                AppIcon(
                    Icons.Filled.MoreVert,
                    contentDescription = stringResource(R.string.sm_live_more_actions),
                    tint = roomColorTokens.inputOverlayColor
                )
            }
        }
    }
}

/** 顶栏只有两个操作键拥有玻璃表面，主播信息区不附加材质或形变。 */
@Composable
private fun LiveRoomHeaderGlassButton(
    glass: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    if (!glass) {
        content()
        return
    }
    com.android.purebilibili.feature.home.components.BottomBarMatchedReusableLiquidDock(
        shape = CircleShape,
        modifier = modifier.size(34.dp),
        backdrop = LocalLiveRoomHeaderBackdrop.current,
        reuseEnabled = true,
        elasticFeedbackEnabled = true,
        useNeutralLiquidContainer = true,
        shellLensIntensity = com.android.purebilibili.feature.home.components.resolveFloatingDockGeometryScale(34f),
        captureShellForContent = false,
    ) {
        CompositionLocalProvider(
            com.android.purebilibili.core.ui.components.LocalAppIconButtonGlassSurfaceProvided provides true,
            com.android.purebilibili.core.ui.components.LocalAppTopBarIconDecorationEnabled provides false,
        ) { content() }
    }
}

@Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
private fun LivePrimaryInteractionPanel(
    compact: Boolean = false,
    isOverlay: Boolean = false,
    selectedTab: Int,
    showSuperChat: Boolean,
    superChatCount: Int,
    onSelectedTab: (Int) -> Unit,
    chatContent: @Composable () -> Unit,
    superChatContent: @Composable () -> Unit,
    persistentFooter: (@Composable () -> Unit)? = null,
) {
    val pagerState = rememberPagerState(
        initialPage = selectedTab.coerceIn(0, if (showSuperChat) 1 else 0),
        pageCount = { if (showSuperChat) 2 else 1 },
    )
    val latestOnSelectedTab by rememberUpdatedState(onSelectedTab)
    val pagerScope = rememberCoroutineScope()
    // 点击 SC 入口与手势翻页共用页码；横竖屏恢复时直接定位。
    LaunchedEffect(selectedTab, showSuperChat, pagerState) {
        val target = selectedTab.coerceIn(0, if (showSuperChat) 1 else 0)
        if (pagerState.currentPage != target) pagerState.scrollToPage(target)
        if (selectedTab != target) latestOnSelectedTab(target)
    }
    LaunchedEffect(pagerState) {
        snapshotFlow { pagerState.settledPage }.collect { latestOnSelectedTab(it) }
    }
    Column(Modifier.fillMaxSize().background(Color.Transparent)) {
        com.android.purebilibili.core.ui.components.AppHorizontalPager(
            state = pagerState,
            userScrollEnabled = false,
            modifier = Modifier.weight(1f)
                .verticalPriorityHorizontalPagerSwipe(pagerState),
        ) { page ->
            Box(Modifier.fillMaxSize().padding(top = if (compact) 0.dp else if (isOverlay) 12.dp else 0.dp, bottom = if (compact) 4.dp else 12.dp)) {
                if (page == 0) {
                    chatContent()
                    // 紧凑悬浮窗的切换入口位于标题栏，不覆盖消息，也不挤占正文高度。
                    if (!compact && showSuperChat && superChatCount > 0) {
                        AppSurface(
                            onClick = { pagerScope.launch { pagerState.animateScrollToPage(1, animationSpec = androidx.compose.animation.core.tween(200)) } },
                            modifier = Modifier.align(Alignment.TopEnd).padding(12.dp),
                            shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp),
                            color = Color.White.copy(alpha = 0.18f),
                        ) {
                            AppText("SC($superChatCount) ›", color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp))
                        }
                    }
                } else superChatContent()
            }
        }
        persistentFooter?.invoke()
    }
}

@Composable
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
@kotlin.OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
private fun LiveDanmakuSettingsDialog(
    uiStyle: AppUiStyle,
    iconStyle: AppIconStyle,
    isFullscreen: Boolean,
    source: com.android.purebilibili.core.ui.components.AppGlassMenuSource?,
    backdrop: top.yukonga.miuix.kmp.blur.Backdrop?,
    danmakuEnabled: Boolean,
    displayArea: Float,
    normalFontScale: Float,
    fullscreenFontScale: Float,
    advancedSettings: DanmakuSettings,
    opacity: Float,
    speed: Float,
    allowScroll: Boolean,
    allowTop: Boolean,
    allowBottom: Boolean,
    allowColorful: Boolean,
    superChatEnabled: Boolean,
    onSuperChatEnabledChange: (Boolean) -> Unit,
    superChatPanelEnabled: Boolean,
    onToggleSuperChatPanel: () -> Unit,
    superChatFlashEnabled: Boolean,
    superChatPersistent: Boolean,
    superChatMaxWidthDp: Int,
    superChatOpacity: Float,
    superChatScale: Float,
    keyboardControlsEnabled: Boolean,
    onToggleDanmaku: () -> Unit,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    onDisplayAreaSelected: (Float) -> Unit,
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
    onStylePreview: (LiveDanmakuStyleOption, Float) -> Unit,
    onStyleChanged: (LiveDanmakuStyleOption, Float) -> Unit,
    onTextColorChanged: (Int) -> Unit = {},
    onMassiveModeChanged: (Boolean) -> Unit,
    onStaticToScrollChanged: (Boolean) -> Unit,
    onFixedVelocityChanged: (Boolean) -> Unit,
    onToggleAllowScroll: () -> Unit,
    onToggleAllowTop: () -> Unit,
    onToggleAllowBottom: () -> Unit,
    onToggleAllowColorful: () -> Unit,
    onToggleSuperChatFlash: () -> Unit,
    onToggleSuperChatPersistent: () -> Unit,
    onToggleKeyboardControls: () -> Unit,
    onOpenBlock: () -> Unit,
    onDismiss: () -> Unit
) = LiveRoomTheme(uiStyle = uiStyle, iconStyle = iconStyle, popupBackdrop = backdrop) {
    var section by remember { mutableIntStateOf(0) }
    val configuration = LocalConfiguration.current
    val layoutPolicy = com.android.purebilibili.feature.video.ui.components.resolveDanmakuSettingsPanelLayoutPolicy(
        isFullscreen = isFullscreen,
        screenWidthDp = configuration.screenWidthDp,
        screenHeightDp = configuration.screenHeightDp,
    )
    com.android.purebilibili.feature.video.ui.components.DanmakuSettingsPanelHost(
        isFullscreen = isFullscreen,
        layoutPolicy = layoutPolicy,
        onDismiss = onDismiss,
        source = source,
        uiStyle = uiStyle,
    ) { requestDismiss ->
        com.android.purebilibili.feature.video.ui.components.DanmakuSettingsPanelFrame(
            layoutPolicy = layoutPolicy,
            containerColor = AppSurfaceTokens.surface(),
        ) {
            // 玻璃页在同一面板内进入和返回；原生材质保留分区栏。
            val glass = com.android.purebilibili.feature.video.ui.components.LocalPlayerGlassSettingsSurface.current
            val sectionScrollStates = List(3) { rememberScrollState() }
            com.android.purebilibili.feature.video.ui.components.DanmakuSettingsPanelBody(
                onDismiss = requestDismiss,
                title = if (glass) when (section) {
                    1 -> stringResource(R.string.sm_live_dm_title_adv)
                    2 -> stringResource(R.string.sm_live_dm_title_opts)
                    else -> stringResource(R.string.sm_live_dm_title_basic)
                } else stringResource(R.string.sm_live_dm_title_basic),
                onBack = if (glass && section != 0) ({ section = 0 }) else null,
                scrollState = sectionScrollStates[section],
                navigation = {
                    if (!glass) AppThemeAdaptiveTabRow(
                        options = listOf(stringResource(R.string.sm_live_dm_tab_basic), stringResource(R.string.sm_live_dm_tab_style), stringResource(R.string.sm_live_dm_tab_live)).mapIndexed { index, label -> AppSegmentOption(index, label) },
                        selectedValue = section,
                        onSelectionChange = { section = it },
                        role = com.android.purebilibili.core.ui.components.AppTabRowRole.SECONDARY,
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                        miuixBackdrop = if (glass) com.android.purebilibili.core.ui.components.LocalAppGlassMenuBackdrop.current else null,
                        liquidGlassAdaptIndicatorToLabel = !glass,
                    )
                },
            ) {
                when (section) {
                    0 -> {
                        LiveSettingSwitchRow(
                            title = stringResource(R.string.sm_live_dm_display_toggle),
                            checked = danmakuEnabled,
                            onCheckedChange = { onToggleDanmaku() }
                        )
                        LiveDanmakuAreaSelector(
                            currentArea = displayArea,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                            onAreaSelected = onDisplayAreaSelected
=======
                            onPreview = { onStylePreview(LiveDanmakuStyleOption.DisplayArea, it) },
                            onAreaSelected = { onStyleChanged(LiveDanmakuStyleOption.DisplayArea, it) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            onPreview = { onStylePreview(LiveDanmakuStyleOption.DisplayArea, it) },
                            onAreaSelected = { onStyleChanged(LiveDanmakuStyleOption.DisplayArea, it) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            onPreview = { onStylePreview(LiveDanmakuStyleOption.DisplayArea, it) },
                            onAreaSelected = { onStyleChanged(LiveDanmakuStyleOption.DisplayArea, it) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            onPreview = { onStylePreview(LiveDanmakuStyleOption.DisplayArea, it) },
                            onAreaSelected = { onStyleChanged(LiveDanmakuStyleOption.DisplayArea, it) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            onPreview = { onStylePreview(LiveDanmakuStyleOption.DisplayArea, it) },
                            onAreaSelected = { onStyleChanged(LiveDanmakuStyleOption.DisplayArea, it) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            onPreview = { onStylePreview(LiveDanmakuStyleOption.DisplayArea, it) },
                            onAreaSelected = { onStyleChanged(LiveDanmakuStyleOption.DisplayArea, it) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        )
                        LiveDanmakuStyleSliderRow(
                            label = stringResource(R.string.sm_live_dm_normal_size),
                            valueText = { "${(it * 100).roundToInt()}%" },
                            value = normalFontScale,
                            valueRange = 0.5f..2.5f,
                            steps = 199,
                            defaultValue = DanmakuSettings().fontScale,
                            onValuePreview = { onStylePreview(LiveDanmakuStyleOption.NormalFontScale, it) },
                            onValueChangeFinished = { onStyleChanged(LiveDanmakuStyleOption.NormalFontScale, it) }
                        )
                        LiveDanmakuStyleSliderRow(
                            label = stringResource(R.string.sm_live_dm_full_size),
                            valueText = { "${(it * 100).roundToInt()}%" },
                            value = fullscreenFontScale,
                            valueRange = 0.5f..2.5f,
                            steps = 199,
                            defaultValue = DanmakuSettings().fontScale,
                            onValuePreview = { onStylePreview(LiveDanmakuStyleOption.FullscreenFontScale, it) },
                            onValueChangeFinished = { onStyleChanged(LiveDanmakuStyleOption.FullscreenFontScale, it) }
                        )
                        LiveDanmakuStyleSliderRow(
                            label = stringResource(R.string.sm_live_dm_opacity),
                            valueText = { "${(it * 100).roundToInt()}%" },
                            value = opacity,
                            valueRange = 0f..1f,
                            steps = 99,
                            defaultValue = DanmakuSettings().opacity,
                            onValuePreview = { onStylePreview(LiveDanmakuStyleOption.Opacity, it) },
                            onValueChangeFinished = { onStyleChanged(LiveDanmakuStyleOption.Opacity, it) }
                        )
                        LiveDanmakuStyleSliderRow(
                            label = stringResource(R.string.sm_live_dm_speed),
                            valueText = { "${(it * 100).roundToInt()}%" },
                            value = speed,
                            valueRange = 0.5f..3.0f,
                            steps = 249,
                            defaultValue = DanmakuSettings().speed,
                            onValuePreview = { onStylePreview(LiveDanmakuStyleOption.Speed, it) },
                            onValueChangeFinished = { onStyleChanged(LiveDanmakuStyleOption.Speed, it) }
                        )
                        AppText(stringResource(R.string.sm_live_dm_filter_type), style = com.android.purebilibili.core.ui.appSectionLabelTextStyle())
                        FlowRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            com.android.purebilibili.core.ui.components.AppFilterChip(!allowScroll, onToggleAllowScroll, label = { AppText(stringResource(R.string.sm_live_dm_scroll)) })
                            com.android.purebilibili.core.ui.components.AppFilterChip(!allowTop, onToggleAllowTop, label = { AppText(stringResource(R.string.sm_live_dm_top)) })
                            com.android.purebilibili.core.ui.components.AppFilterChip(!allowBottom, onToggleAllowBottom, label = { AppText(stringResource(R.string.sm_live_dm_bottom)) })
                            com.android.purebilibili.core.ui.components.AppFilterChip(!allowColorful, onToggleAllowColorful, label = { AppText(stringResource(R.string.sm_live_dm_color)) })
                        }
                    }
                    1 -> LiveDanmakuAdvancedSettings(
                        settings = advancedSettings,
                        scrollEnabled = false,
                        onStyleChanged = onStyleChanged,
                        onStylePreview = onStylePreview,
                        onTextColorChanged = onTextColorChanged,
                        onMassiveModeChanged = onMassiveModeChanged,
                        onStaticToScrollChanged = onStaticToScrollChanged,
                        onFixedVelocityChanged = onFixedVelocityChanged,
                    )
                    else -> {
                        if (glass) com.android.purebilibili.feature.video.ui.components.DanmakuSettingsSectionTitle(stringResource(R.string.sm_live_sc_section))
                        LiveSettingSwitchRow(
                            title = stringResource(R.string.sm_live_sc_show),
                            checked = superChatEnabled,
                            onCheckedChange = onSuperChatEnabledChange,
                        )
                        LiveSettingSwitchRow(
                            title = stringResource(R.string.sm_live_sc_chat_tab),
                            checked = superChatPanelEnabled,
                            onCheckedChange = { onToggleSuperChatPanel() },
                        )
                        LiveSettingSwitchRow(
                            title = stringResource(R.string.sm_live_sc_banner_popup),
                            checked = superChatFlashEnabled,
                            onCheckedChange = { onToggleSuperChatFlash() }
                        )
                        LiveSettingSwitchRow(
                            title = stringResource(R.string.sm_live_sc_sticky),
                            checked = superChatPersistent,
                            onCheckedChange = { onToggleSuperChatPersistent() }
                        )
                        com.android.purebilibili.feature.live.components.LiveSuperChatPreview(
                            maxWidthDp = superChatMaxWidthDp,
                            opacity = superChatOpacity,
                            cardScale = superChatScale,
                            modifier = Modifier.fillMaxWidth(),
                        )
                        LiveDanmakuStyleSliderRow(
                            label = stringResource(R.string.sm_live_sc_width),
                            valueText = { "${it.roundToInt()} dp" },
                            value = superChatMaxWidthDp.toFloat(),
                            valueRange = 260f..640f,
                            steps = 18,
                            defaultValue = 360f,
                            onValuePreview = { onStylePreview(LiveDanmakuStyleOption.SuperChatWidth, it) },
                            onValueChangeFinished = { onStyleChanged(LiveDanmakuStyleOption.SuperChatWidth, it) }
                        )
                        LiveDanmakuStyleSliderRow(
                            label = stringResource(R.string.sm_live_sc_opacity),
                            valueText = { "${(it * 100).roundToInt()}%" },
                            value = superChatOpacity,
                            valueRange = 0.1f..1f,
                            steps = 17,
                            defaultValue = 1f,
                            onValuePreview = { onStylePreview(LiveDanmakuStyleOption.SuperChatOpacity, it) },
                            onValueChangeFinished = { onStyleChanged(LiveDanmakuStyleOption.SuperChatOpacity, it) },
                        )
                        LiveDanmakuStyleSliderRow(
                            label = stringResource(R.string.sm_live_sc_scale),
                            valueText = { "${(it * 100).roundToInt()}%" },
                            value = superChatScale,
                            valueRange = 0.1f..1f,
                            steps = 17,
                            defaultValue = 1f,
                            onValuePreview = { onStylePreview(LiveDanmakuStyleOption.SuperChatScale, it) },
                            onValueChangeFinished = { onStyleChanged(LiveDanmakuStyleOption.SuperChatScale, it) },
                        )
                        AppTextButton(
                            enabled = superChatMaxWidthDp != 360 || superChatOpacity != 1f || superChatScale != 1f,
                            onClick = {
                                onStyleChanged(LiveDanmakuStyleOption.SuperChatWidth, 360f)
                                onStyleChanged(LiveDanmakuStyleOption.SuperChatOpacity, 1f)
                                onStyleChanged(LiveDanmakuStyleOption.SuperChatScale, 1f)
                            },
                        ) { AppText(stringResource(R.string.sm_live_sc_reset)) }
                        if (glass) com.android.purebilibili.feature.video.ui.components.DanmakuSettingsSectionTitle(stringResource(R.string.sm_live_section_actions))
                        LiveSettingSwitchRow(
                            title = stringResource(R.string.sm_live_keyboard_controls),
                            checked = keyboardControlsEnabled,
                            onCheckedChange = { onToggleKeyboardControls() }
                        )
                        if (keyboardControlsEnabled) {
                            AppText(
                                stringResource(R.string.sm_live_keyboard_desc),
                                color = AppContentColors.secondaryText(),
                                style = MaterialTheme.typography.bodySmall,
                            )
                        }
                    }
                }
                if (glass && section == 0) {
                    com.android.purebilibili.feature.video.ui.components.DanmakuSettingsAction(
                        title = stringResource(R.string.sm_live_adv_settings), onClick = { section = 1 },
                    )
                    com.android.purebilibili.feature.video.ui.components.DanmakuSettingsAction(
                        title = stringResource(R.string.sm_live_dm_title_opts), onClick = { section = 2 },
                    )
                }
                com.android.purebilibili.feature.video.ui.components.DanmakuSettingsAction(
                    title = stringResource(R.string.sm_live_block_manager),
                    onClick = onOpenBlock,
                )
            }
        }
    }
}

@Composable
internal fun LiveDanmakuStyleSliderRow(
    label: String,
    valueText: (Float) -> String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    steps: Int,
    defaultValue: Float,
    onValuePreview: (Float) -> Unit,
    onValueChangeFinished: (Float) -> Unit,
    modifier: Modifier = Modifier,
) {
    com.android.purebilibili.feature.video.ui.components.DanmakuSettingsSlider(
        label = label, valueText = valueText, value = value, valueRange = valueRange,
        steps = steps, defaultValue = defaultValue, onValuePreview = onValuePreview,
        onValueChangeFinished = onValueChangeFinished, modifier = modifier,
    )
}

@Composable
private fun LiveDanmakuAreaSelector(
    currentArea: Float,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    onPreview: (Float) -> Unit,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    onPreview: (Float) -> Unit,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    onPreview: (Float) -> Unit,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    onPreview: (Float) -> Unit,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    onPreview: (Float) -> Unit,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    onPreview: (Float) -> Unit,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    onAreaSelected: (Float) -> Unit
) {
    com.android.purebilibili.feature.video.ui.components.DanmakuSettingsSlider(
        label = stringResource(R.string.sm_live_display_area),
        value = currentArea,
        valueRange = 0.25f..1f,
        steps = 2,
        defaultValue = 0.5f,
        valueText = { "${(it * 100).roundToInt()}%" },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        onValuePreview = onAreaSelected,
=======
        onValuePreview = onPreview,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        onValuePreview = onPreview,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        onValuePreview = onPreview,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        onValuePreview = onPreview,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        onValuePreview = onPreview,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        onValuePreview = onPreview,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        onValueChangeFinished = onAreaSelected,
    )
}

@Composable
private fun LiveSettingSwitchRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = AppSpacingTokens.TripleExtraLarge),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AppText(title, modifier = Modifier.weight(1f))
        AppSwitch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun LivePlayerInfoDialog(
    roomId: Long,
    roomTitle: String,
    currentQuality: String,
    videoFit: String,
    isAudioOnly: Boolean,
    isPlaying: Boolean,
    playUrl: String,
<<<<<<< HEAD
<<<<<<< HEAD
    onDismiss: () -> Unit
) {
    AppAlertDialog(
        onDismissRequest = onDismiss,
        title = { AppText(stringResource(R.string.sm_live_info_title)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(AppSpacingTokens.Small)) {
                LiveInfoLine(stringResource(R.string.sm_live_info_room), roomId.toString())
                LiveInfoLine(stringResource(R.string.sm_live_info_title_field), roomTitle.ifBlank { "-" })
                LiveInfoLine(stringResource(R.string.sm_live_info_quality), currentQuality)
                LiveInfoLine(stringResource(R.string.sm_live_info_ratio), videoFit)
                LiveInfoLine(stringResource(R.string.sm_live_info_mode), stringResource(if (isAudioOnly) R.string.sm_live_info_mode_audio else R.string.sm_live_info_mode_video))
                LiveInfoLine(stringResource(R.string.sm_live_info_state), stringResource(if (isPlaying) R.string.sm_live_info_state_playing else R.string.sm_live_info_state_paused))
                LiveInfoLine(stringResource(R.string.sm_live_info_url), playUrl.take(96).ifBlank { "-" })
            }
        },
        confirmButton = {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            AppTextButton(onClick = onDismiss) { AppText(stringResource(R.string.common_close)) }
=======
            AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.common_close)) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.common_close)) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.common_close)) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.common_close)) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
        }
    )
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    isLandscape: Boolean,
    onDismiss: () -> Unit,
) {
    val configuration = LocalConfiguration.current
    com.android.purebilibili.feature.live.components.LiveRoomSharpSheet(
        isLandscape = isLandscape,
        onDismissRequest = onDismiss,
    ) { isSideSheet ->
        val contentModifier = if (isSideSheet) {
            Modifier.fillMaxWidth().weight(1f)
        } else {
            Modifier.fillMaxWidth().heightIn(max = (configuration.screenHeightDp * 0.72f).dp)
        }
        val bottomInsetModifier = if (isSideSheet) Modifier else Modifier.navigationBarsPadding()
        Column(Modifier.fillMaxWidth().then(bottomInsetModifier)) {
            com.android.purebilibili.feature.live.components.LiveRoomSheetHeader(
                title = stringResource(R.string.sm_live_info_title),
                isSideSheet = isSideSheet,
                onClose = onDismiss,
            )
            Column(
                modifier = contentModifier
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = AppSpacingTokens.Large),
            ) {
                com.android.purebilibili.core.ui.components.AppPreferenceGroup {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = AppSpacingTokens.Large,
                                vertical = AppSpacingTokens.Medium,
                            ),
                        verticalArrangement = Arrangement.spacedBy(AppSpacingTokens.Medium),
                    ) {
                        LiveInfoLine(stringResource(R.string.sm_live_info_room), roomId.toString())
                        LiveInfoLine(stringResource(R.string.sm_live_info_title_field), roomTitle.ifBlank { "-" })
                        LiveInfoLine(stringResource(R.string.sm_live_info_quality), currentQuality)
                        LiveInfoLine(stringResource(R.string.sm_live_info_ratio), videoFit)
                        LiveInfoLine(
                            stringResource(R.string.sm_live_info_mode),
                            stringResource(if (isAudioOnly) R.string.sm_live_info_mode_audio else R.string.sm_live_info_mode_video),
                        )
                        LiveInfoLine(
                            stringResource(R.string.sm_live_info_state),
                            stringResource(if (isPlaying) R.string.sm_live_info_state_playing else R.string.sm_live_info_state_paused),
                        )
                        LiveInfoLine(stringResource(R.string.sm_live_info_url), playUrl.take(160).ifBlank { "-" })
                    }
                }
            }
        }
    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}

@Composable
private fun LiveInfoLine(
    label: String,
    value: String
) {
    Row(verticalAlignment = Alignment.Top) {
        AppText(
            text = label,
            color = AppContentColors.secondaryText(),
<<<<<<< HEAD
<<<<<<< HEAD
=======
            style = MaterialTheme.typography.bodyMedium,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            style = MaterialTheme.typography.bodyMedium,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            modifier = Modifier.width(
                AppSpacingTokens.TripleExtraLarge + AppSpacingTokens.ExtraLarge
            )
        )
        AppText(
            text = value,
<<<<<<< HEAD
<<<<<<< HEAD
            modifier = Modifier.weight(1f),
            maxLines = 3,
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            color = AppContentColors.primaryText(),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f),
            maxLines = 4,
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            overflow = TextOverflow.Ellipsis
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LiveShutdownTimerDialog(
    activeTargetMillis: Long?,
    selectedMinutes: Int?,
    exitApp: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
=======
    isLandscape: Boolean,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    isLandscape: Boolean,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    onExitAppChange: (Boolean) -> Unit,
    onSetMinutes: (Int) -> Unit,
    onDismiss: () -> Unit,
) {
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val configuration = LocalConfiguration.current
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val configuration = LocalConfiguration.current
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    var customMinutes by rememberSaveable(selectedMinutes) { mutableIntStateOf(selectedMinutes ?: 30) }
    var editingCustomTime by rememberSaveable { mutableStateOf(false) }
    val remainingSeconds by produceState<Long?>(null, activeTargetMillis) {
        val target = activeTargetMillis
        if (target == null) {
            value = null
            return@produceState
        }
        while (true) {
            val remaining = (target - SystemClock.elapsedRealtime()).coerceAtLeast(0L)
            value = (remaining + 999L) / 1_000L
            if (remaining == 0L) break
            delay(minOf(1_000L, remaining))
        }
    }
<<<<<<< HEAD
<<<<<<< HEAD
    AppAlertDialog(
        onDismissRequest = onDismiss,
        title = { AppText(stringResource(R.string.sm_live_timer_title)) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    com.android.purebilibili.feature.live.components.LiveRoomSharpSheet(
        isLandscape = isLandscape,
        onDismissRequest = onDismiss,
    ) { isSideSheet ->
        val contentModifier = if (isSideSheet) {
            Modifier.fillMaxWidth().weight(1f)
        } else {
            Modifier.fillMaxWidth().heightIn(max = (configuration.screenHeightDp * 0.78f).dp)
        }
        val bottomInsetModifier = if (isSideSheet) Modifier else Modifier.navigationBarsPadding()
        Column(Modifier.fillMaxWidth().then(bottomInsetModifier)) {
            com.android.purebilibili.feature.live.components.LiveRoomSheetHeader(
                title = stringResource(R.string.sm_live_timer_title),
                isSideSheet = isSideSheet,
                onClose = onDismiss,
            )
            Column(
                modifier = contentModifier
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
                    .padding(bottom = AppSpacingTokens.Large),
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                verticalArrangement = Arrangement.spacedBy(AppSpacingTokens.Small),
            ) {
                remainingSeconds?.let { seconds ->
                    val minutes = seconds / 60
                    val secondsWithinMinute = (seconds % 60).toString().padStart(2, '0')
<<<<<<< HEAD
<<<<<<< HEAD
                    AppText(stringResource(R.string.sm_live_timer_remaining, minutes, secondsWithinMinute), color = AppContentColors.accent())
                }
                resolvePlayerSleepTimerPresets(selectedMinutes).forEach { minutes ->
                    val selected = (selectedMinutes ?: 0) == minutes
                    AppSurface(
                        onClick = { onSetMinutes(minutes) },
                        shape = AppShapes.container(ContainerLevel.Card),
                        color = if (selected) MaterialTheme.colorScheme.secondaryContainer
                            else AppSurfaceTokens.surfaceContainerHigh().copy(alpha = 0.72f),
                        modifier = Modifier.fillMaxWidth().semantics { this.selected = selected },
                    ) {
                        AppText(
                            text = if (minutes == 0) stringResource(R.string.sm_live_timer_disabled) else stringResource(R.string.sm_live_timer_minutes, minutes),
                            modifier = Modifier.padding(
                                horizontal = AppSpacingTokens.Medium,
                                vertical = AppSpacingTokens.Medium,
                            ),
                        )
                    }
                }
                AppTextButton(onClick = { editingCustomTime = !editingCustomTime }) { AppText(stringResource(R.string.common_custom)) }
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    AppText(
                        stringResource(R.string.sm_live_timer_remaining, minutes, secondsWithinMinute),
                        color = AppContentColors.accent(),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = AppSpacingTokens.ExtraSmall),
                    )
                }
                resolvePlayerSleepTimerPresets(selectedMinutes).forEach { minutes ->
                    val selected = (selectedMinutes ?: 0) == minutes
                    com.android.purebilibili.core.ui.components.AppSingleChoiceRow(
                        selected = selected,
                        onClick = { onSetMinutes(minutes) },
                    ) {
                        AppText(
                            text = if (minutes == 0) {
                                stringResource(R.string.sm_live_timer_disabled)
                            } else {
                                stringResource(R.string.sm_live_timer_minutes, minutes)
                            },
                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
                AppTextButton(onClick = { editingCustomTime = !editingCustomTime }) {
                    AppText(stringResource(R.string.common_custom))
                }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                if (editingCustomTime) {
                    AppDurationPicker(
                        minutes = customMinutes,
                        onMinutesChange = { customMinutes = it },
                        modifier = Modifier.fillMaxWidth(),
                    )
<<<<<<< HEAD
<<<<<<< HEAD
                }
                AppText(stringResource(R.string.sm_live_timer_end_action))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(AppSpacingTokens.Small)) {
                    AppFilterChip(selected = !exitApp, onClick = { onExitAppChange(false) }, label = { AppText(stringResource(R.string.sm_live_timer_pause_live)) })
                    AppFilterChip(selected = exitApp, onClick = { onExitAppChange(true) }, label = { AppText(stringResource(R.string.sm_live_timer_exit_app)) })
                }
            }
        },
        confirmButton = {
            if (editingCustomTime) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                AppTextButton(enabled = customMinutes > 0, onClick = { onSetMinutes(customMinutes) }) {
=======
                AppDialogAction(enabled = customMinutes > 0, onClick = { onSetMinutes(customMinutes) }) {
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                AppDialogAction(enabled = customMinutes > 0, onClick = { onSetMinutes(customMinutes) }) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                AppDialogAction(enabled = customMinutes > 0, onClick = { onSetMinutes(customMinutes) }) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                AppDialogAction(enabled = customMinutes > 0, onClick = { onSetMinutes(customMinutes) }) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
                    AppText(stringResource(R.string.sm_live_apply))
                }
            }
        },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        dismissButton = { AppTextButton(onClick = onDismiss) { AppText(stringResource(R.string.common_close)) } },
=======
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.common_close)) } },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.common_close)) } },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.common_close)) } },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        dismissButton = { AppDialogAction(onClick = onDismiss) { AppText(stringResource(R.string.common_close)) } },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
    )
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                        com.android.purebilibili.core.ui.components.AppButton(
                            enabled = customMinutes > 0,
                            onClick = { onSetMinutes(customMinutes) },
                        ) {
                            AppText(stringResource(R.string.sm_live_apply))
                        }
                    }
                }
                Spacer(Modifier.height(AppSpacingTokens.ExtraSmall))
                AppText(
                    stringResource(R.string.sm_live_timer_end_action),
                    style = MaterialTheme.typography.labelLarge,
                    color = AppContentColors.secondaryText(),
                    modifier = Modifier.padding(horizontal = 4.dp),
                )
                FlowRow(horizontalArrangement = Arrangement.spacedBy(AppSpacingTokens.Small)) {
                    AppFilterChip(
                        selected = !exitApp,
                        onClick = { onExitAppChange(false) },
                        label = { AppText(stringResource(R.string.sm_live_timer_pause_live)) },
                    )
                    AppFilterChip(
                        selected = exitApp,
                        onClick = { onExitAppChange(true) },
                        label = { AppText(stringResource(R.string.sm_live_timer_exit_app)) },
                    )
                }
            }
        }
    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
}


@Composable
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
private fun localizedVideoAspectRatioLabel(
=======
internal fun localizedVideoAspectRatioLabel(
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
internal fun localizedVideoAspectRatioLabel(
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
internal fun localizedVideoAspectRatioLabel(
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
internal fun localizedVideoAspectRatioLabel(
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
internal fun localizedVideoAspectRatioLabel(
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
internal fun localizedVideoAspectRatioLabel(
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    ratio: com.android.purebilibili.feature.video.ui.components.VideoAspectRatio,
): String = when (ratio) {
    com.android.purebilibili.feature.video.ui.components.VideoAspectRatio.FIT -> stringResource(R.string.sm_live_ratio_fit)
    com.android.purebilibili.feature.video.ui.components.VideoAspectRatio.FILL -> stringResource(R.string.sm_live_ratio_fill)
    com.android.purebilibili.feature.video.ui.components.VideoAspectRatio.STRETCH -> stringResource(R.string.sm_live_ratio_stretch)
    com.android.purebilibili.feature.video.ui.components.VideoAspectRatio.FIT_WIDTH -> stringResource(R.string.sm_live_ratio_fit_width)
    com.android.purebilibili.feature.video.ui.components.VideoAspectRatio.FIT_HEIGHT -> stringResource(R.string.sm_live_ratio_fit_height)
    com.android.purebilibili.feature.video.ui.components.VideoAspectRatio.ORIGINAL -> stringResource(R.string.sm_live_ratio_original)
    com.android.purebilibili.feature.video.ui.components.VideoAspectRatio.SCALE_DOWN -> stringResource(R.string.sm_live_ratio_scale_down)
    else -> ratio.displayName
}

@Composable
private fun LivePlaybackWindowLifecycleEffect(
    lifecycleOwner: LifecycleOwner,
    activity: Activity?,
    exoPlayer: ExoPlayer,
    miniPlayerManager: MiniPlayerManager,
    viewModel: LivePlayerViewModel,
    isLiveAudioOnly: Boolean,
    bilibiliRoomId: Long,
    fullscreenRequested: () -> Boolean,
    isPipRequestedState: MutableState<Boolean>,
    resumePlaybackOnForegroundState: MutableState<Boolean>,
    playerViewRefState: MutableState<PlayerView?>,
) {
    var isPipRequested by isPipRequestedState
    var resumePlaybackOnForeground by resumePlaybackOnForegroundState
    var playerViewRef by playerViewRefState

    // 生命周期管理
    val currentIsLiveAudioOnly by rememberUpdatedState(isLiveAudioOnly)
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
    DisposableEffect(exoPlayer, miniPlayerManager) {
        miniPlayerManager.retainPlayerForPage(exoPlayer)
        onDispose {
            miniPlayerManager.releasePlayerFromPage(exoPlayer)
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
    DisposableEffect(lifecycleOwner, activity) {
=======
    DisposableEffect(lifecycleOwner, activity, exoPlayer) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        val playbackLifecycle = PlaybackWindowLifecycle()
        val observer = LifecycleEventObserver { _, event ->
            val keepVisiblePlayback = activity.isInMultiWindowPlaybackMode() ||
                com.android.purebilibili.feature.web.WebSheetWindows.contains(activity)
            when (playbackLifecycle.playbackEvent(event, keepVisiblePlayback)) {
                Lifecycle.Event.ON_PAUSE -> {
                    val isInPictureInPictureMode =
                        android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N &&
                            (activity?.isInPictureInPictureMode == true)
                    val isBackgroundAudioEnabled = miniPlayerManager.shouldContinueBackgroundAudio()
                    val wasPlaybackActive = isPlaybackActiveForLifecycle(
                        isPlaying = exoPlayer.isPlaying,
                        playWhenReady = exoPlayer.playWhenReady,
                        playbackState = exoPlayer.playbackState
                    )
                    val shouldKeepPlayingInBackground = shouldContinuePlaybackDuringPause(
                        isMiniMode = miniPlayerManager.isMiniMode,
                        isPip = isInPictureInPictureMode || isPipRequested ||
                            miniPlayerManager.shouldKeepPlaybackForPipTransition(),
                        isBackgroundAudio = isBackgroundAudioEnabled,
                        wasPlaybackActive = wasPlaybackActive
                    )
                    val shouldPausePlayback = shouldPauseLivePlaybackOnPause(
                        isInPictureInPictureMode = isInPictureInPictureMode,
                        isPipRequested = isPipRequested,
                        shouldKeepPlayingInBackground = shouldKeepPlayingInBackground
                    )
                    // 只有页面主动暂停的播放才需要在返回时恢复。
                    resumePlaybackOnForeground = shouldPausePlayback &&
                        (resumePlaybackOnForeground || wasPlaybackActive)
                    if (shouldPausePlayback) {
                        exoPlayer.pause()
                        viewModel.setLivePlaybackRequested(false)
                        CrashReporter.markLivePlaybackStage("lifecycle_pause")
                    } else {
<<<<<<< HEAD
<<<<<<< HEAD
=======
                        if (isBackgroundAudioEnabled && wasPlaybackActive) {
                            miniPlayerManager.refreshMediaSessionBinding()
                        }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        if (isBackgroundAudioEnabled && wasPlaybackActive) {
                            miniPlayerManager.refreshMediaSessionBinding()
                        }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        CrashReporter.markLivePlaybackStage("lifecycle_pause_keep_playing")
                    }
                }
                Lifecycle.Event.ON_RESUME -> {
                    if (activity?.isInPictureInPictureMode != true) {
                        isPipRequested = false
                        miniPlayerManager.updatePlaybackRoutePipRequest(false)
                    }
                    val shouldResumePlayback = shouldResumeAfterLifecyclePause(
                        wasPlaybackActive = resumePlaybackOnForeground,
                        isPlaying = exoPlayer.isPlaying,
                        playWhenReady = exoPlayer.playWhenReady,
                        playbackState = exoPlayer.playbackState
                    )
                    resumePlaybackOnForeground = false
                    Logger.d(TAG, "ON_RESUME live policy: shouldResume=$shouldResumePlayback")
                    val view = playerViewRef
                    if (!currentIsLiveAudioOnly && shouldRebindFullscreenSurfaceOnResume(
                            hasPlayerView = view != null,
                            hasPlayer = true
                        )
                    ) {
                        rebindPlayerSurfaceIfNeeded(
                            playerView = view!!,
                            player = exoPlayer
                        )
                        Logger.d(TAG, "🎬 ON_RESUME live surface rebind applied")
                    }
                    if (shouldResumePlayback) {
                        exoPlayer.play()
                    } else if (shouldKickPlaybackAfterSurfaceRecovery(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                            suppressionReason = exoPlayer.playbackSuppressionReason,
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
                            suppressionReason = exoPlayer.playbackSuppressionReason,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                            suppressionReason = exoPlayer.playbackSuppressionReason,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                            suppressionReason = exoPlayer.playbackSuppressionReason,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                            suppressionReason = exoPlayer.playbackSuppressionReason,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                            suppressionReason = exoPlayer.playbackSuppressionReason,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                            suppressionReason = exoPlayer.playbackSuppressionReason,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                            playWhenReady = exoPlayer.playWhenReady,
                            isPlaying = exoPlayer.isPlaying,
                            playbackState = exoPlayer.playbackState
                        )
                    ) {
                        exoPlayer.play()
                        Logger.d(TAG, "▶️ ON_RESUME live playback kicked after surface recovery")
                    }
                    viewModel.setLivePlaybackRequested(exoPlayer.playWhenReady)
                    CrashReporter.markLivePlaybackStage("lifecycle_resume")
                }
                else -> {}
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            if (isPipRequested) miniPlayerManager.updatePlaybackRoutePipRequest(false)
            playerViewRef = null
            // 📺 [修改] 仅当 MiniPlayerManager 未持有该播放器时才释放
            if (!miniPlayerManager.isPlayerManaged(exoPlayer)) {
                exoPlayer.release()
                Logger.d(TAG, "📺 播放器未被小窗持有，释放")
            } else {
                // 交出播放器进入应用内小窗时记录退出前的全屏状态，供重新展开时恢复方向。
                miniPlayerManager.noteLiveRestoreFullscreen(bilibiliRoomId, fullscreenRequested())
                Logger.d(TAG, "📺 播放器被小窗持有，保留")
            }
<<<<<<< HEAD
<<<<<<< HEAD
            activity?.window?.clearFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
=======
            activity?.window?.let(com.android.purebilibili.feature.video.screen.AppWindowKeepScreenOnCoordinator::clearIfIdle)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            activity?.window?.let(com.android.purebilibili.feature.video.screen.AppWindowKeepScreenOnCoordinator::clearIfIdle)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            viewModel.pauseLiveHeartbeat()
        }
    }
}

@Composable
private fun LivePlaybackDialogs(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    roomId: String,
    errorState: LivePlayerState.Error?,
    viewModel: LivePlayerViewModel,
    exoPlayer: ExoPlayer,
    exitLiveRoom: () -> Unit,
=======
    viewModel: LivePlayerViewModel,
    exoPlayer: ExoPlayer,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    viewModel: LivePlayerViewModel,
    exoPlayer: ExoPlayer,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    viewModel: LivePlayerViewModel,
    exoPlayer: ExoPlayer,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    viewModel: LivePlayerViewModel,
    exoPlayer: ExoPlayer,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    viewModel: LivePlayerViewModel,
    exoPlayer: ExoPlayer,
    isLandscape: Boolean,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    viewModel: LivePlayerViewModel,
    exoPlayer: ExoPlayer,
    isLandscape: Boolean,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    showVolumeDialogState: MutableState<Boolean>,
    showPlaybackPreferencesState: MutableState<Boolean>,
) {
    var showVolumeDialog by showVolumeDialogState
    var showPlaybackPreferences by showPlaybackPreferencesState

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    // 播放错误允许关闭提示继续重试，或直接退出直播间。
    if (errorState != null) {
        val error = errorState.message
        var showError by remember(roomId, error) { mutableStateOf(true) }
        if (showError) AppAlertDialog(
            onDismissRequest = { showError = false },
            title = { AppText(error) },
            confirmButton = { AppTextButton(onClick = { showError = false; exitLiveRoom() }) { AppText(stringResource(R.string.sm_live_exit_room)) } },
            dismissButton = { AppTextButton(onClick = { showError = false }) { AppText(stringResource(R.string.common_close)) } },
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
    if (showPlaybackPreferences) {
        com.android.purebilibili.feature.live.components.LivePlaybackPreferencesDialog(
=======
    if (showPlaybackPreferences) {
        com.android.purebilibili.feature.live.components.LivePlaybackPreferencesDialog(
            isLandscape = isLandscape,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    if (showPlaybackPreferences) {
        com.android.purebilibili.feature.live.components.LivePlaybackPreferencesDialog(
            isLandscape = isLandscape,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            onDismiss = { showPlaybackPreferences = false },
            onQualityChanged = viewModel::reloadPlaybackPreferences,
        )
    }

    if (showVolumeDialog) {
<<<<<<< HEAD
<<<<<<< HEAD
        var volume by remember(exoPlayer) { mutableFloatStateOf(exoPlayer.volume) }
        AppAlertDialog(
            onDismissRequest = { showVolumeDialog = false },
            title = { AppText(stringResource(R.string.sm_live_volume_title, (volume * 100).roundToInt())) },
            text = {
                AppSlider(value = volume, onValueChange = {
                    volume = it
                    exoPlayer.volume = it
                }, valueRange = 0f..1f)
            },
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            confirmButton = { AppTextButton(onClick = { showVolumeDialog = false }) { AppText(stringResource(R.string.common_done)) } },
=======
            confirmButton = { AppDialogAction(onClick = { showVolumeDialog = false }) { AppText(stringResource(R.string.common_done)) } },
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            confirmButton = { AppDialogAction(onClick = { showVolumeDialog = false }) { AppText(stringResource(R.string.common_done)) } },
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            confirmButton = { AppDialogAction(onClick = { showVolumeDialog = false }) { AppText(stringResource(R.string.common_done)) } },
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            confirmButton = { AppDialogAction(onClick = { showVolumeDialog = false }) { AppText(stringResource(R.string.common_done)) } },
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        LiveVolumeSheet(
            exoPlayer = exoPlayer,
            isLandscape = isLandscape,
            onDismiss = { showVolumeDialog = false },
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        )
    }
}

@Composable
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
private fun LiveVolumeSheet(
    exoPlayer: ExoPlayer,
    isLandscape: Boolean,
    onDismiss: () -> Unit,
) {
    var volume by remember(exoPlayer) { mutableFloatStateOf(exoPlayer.volume) }
    com.android.purebilibili.feature.live.components.LiveRoomSharpSheet(
        isLandscape = isLandscape,
        onDismissRequest = onDismiss,
    ) { isSideSheet ->
        val bottomInsetModifier = if (isSideSheet) Modifier else Modifier.navigationBarsPadding()
        Column(Modifier.fillMaxWidth().then(bottomInsetModifier)) {
            com.android.purebilibili.feature.live.components.LiveRoomSheetHeader(
                title = stringResource(R.string.sm_live_volume_title, (volume * 100).roundToInt()),
                isSideSheet = isSideSheet,
                onClose = onDismiss,
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(top = AppSpacingTokens.Small, bottom = AppSpacingTokens.Large),
                verticalArrangement = Arrangement.spacedBy(AppSpacingTokens.Medium),
            ) {
                AppSlider(
                    value = volume,
                    onValueChange = {
                        volume = it
                        exoPlayer.volume = it
                    },
                    valueRange = 0f..1f,
                    modifier = Modifier.fillMaxWidth(),
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                ) {
                    com.android.purebilibili.core.ui.components.AppButton(onClick = onDismiss) {
                        AppText(stringResource(R.string.common_done))
                    }
                }
            }
        }
    }
}

@Composable
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
private fun LiveModerationDialogs(
    viewModel: LivePlayerViewModel,
    showBlockDialogState: MutableState<Boolean>,
    reportTargetState: MutableState<LiveDanmakuItem?>,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    blockImageOnlyDanmaku: Boolean,
    onBlockImageOnlyDanmakuChange: (Boolean) -> Unit,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    blockImageOnlyDanmaku: Boolean,
    onBlockImageOnlyDanmakuChange: (Boolean) -> Unit,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    blockImageOnlyDanmaku: Boolean,
    onBlockImageOnlyDanmakuChange: (Boolean) -> Unit,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    blockImageOnlyDanmaku: Boolean,
    onBlockImageOnlyDanmakuChange: (Boolean) -> Unit,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    blockImageOnlyDanmaku: Boolean,
    onBlockImageOnlyDanmakuChange: (Boolean) -> Unit,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    blockImageOnlyDanmaku: Boolean,
    onBlockImageOnlyDanmakuChange: (Boolean) -> Unit,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
) {
    var showBlockDialog by showBlockDialogState
    var reportTarget by reportTargetState

    if (showBlockDialog) {
        val shieldInfo by viewModel.shieldInfo.collectAsStateWithLifecycle()
        val updatingRules by viewModel.isUpdatingShieldRules.collectAsStateWithLifecycle()
        LiveDmBlockSheet(
            shieldInfo = shieldInfo,
            isLoggedIn = com.android.purebilibili.core.store.TokenManager.midCache != null,
            isUpdatingRules = updatingRules,
            onAddKeyword = { keyword -> viewModel.addShieldKeyword(keyword) },
            onAddUser = viewModel::shieldUser,
            onDeleteKeyword = { keyword -> viewModel.deleteShieldKeyword(keyword) },
            onUnblockUser = { user -> viewModel.unshieldUser(user.uid) },
            onSetRule = viewModel::setSilentRule,
            onSetGlobalEnabled = viewModel::setGlobalShieldEnabled,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            blockImageOnlyDanmaku = blockImageOnlyDanmaku,
            onBlockImageOnlyDanmakuChange = onBlockImageOnlyDanmakuChange,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            blockImageOnlyDanmaku = blockImageOnlyDanmaku,
            onBlockImageOnlyDanmakuChange = onBlockImageOnlyDanmakuChange,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            blockImageOnlyDanmaku = blockImageOnlyDanmaku,
            onBlockImageOnlyDanmakuChange = onBlockImageOnlyDanmakuChange,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            blockImageOnlyDanmaku = blockImageOnlyDanmaku,
            onBlockImageOnlyDanmakuChange = onBlockImageOnlyDanmakuChange,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            blockImageOnlyDanmaku = blockImageOnlyDanmaku,
            onBlockImageOnlyDanmakuChange = onBlockImageOnlyDanmakuChange,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            blockImageOnlyDanmaku = blockImageOnlyDanmaku,
            onBlockImageOnlyDanmakuChange = onBlockImageOnlyDanmakuChange,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            onDismiss = { showBlockDialog = false }
        )
    }

    reportTarget?.let { target ->
        LiveReportDialog(
            target = target,
            onDismiss = { reportTarget = null },
            onReport = { reason ->
                viewModel.reportDanmaku(target, reason)
                reportTarget = null
            }
        )
    }
}

@Composable
private fun LiveDanmakuInputSheetHost(
    viewModel: LivePlayerViewModel,
    danmakuPermission: LiveDanmakuPermission?,
    medalContent: (@Composable () -> Unit)?,
    showLiveFeedback: (String) -> Unit,
    showSendDanmakuSheetState: MutableState<Boolean>,
    showEmoticonSheetState: MutableState<Boolean>,
    danmakuDraftState: MutableState<TextFieldValue>,
) {
    val context = LocalContext.current
    var showSendDanmakuSheet by showSendDanmakuSheetState
    var showEmoticonSheet by showEmoticonSheetState
    var danmakuDraft by danmakuDraftState

    if (showSendDanmakuSheet) {
        val replyTarget by viewModel.replyTarget.collectAsStateWithLifecycle()
        val isSending by viewModel.isSending.collectAsStateWithLifecycle()
        val emoticonPackages by viewModel.emoticonPackages.collectAsStateWithLifecycle()
        LiveSendDanmakuSheet(
            onDismiss = {
                showSendDanmakuSheet = false
                showEmoticonSheet = false
            },
            onSend = { message, color, mode ->
                viewModel.sendDanmaku(message, color, mode)
            },
            message = danmakuDraft,
            emoticonPackages = emoticonPackages,
            onMessageChange = { danmakuDraft = it },
            permission = danmakuPermission ?: LiveDanmakuPermission(),
            replyTarget = replyTarget,
            isSending = isSending,
            onClearReply = viewModel::clearReplyTarget,
            onOpenEmote = { showEmoticonSheet = !showEmoticonSheet },
            medalContent = medalContent,
            emoticonContent = if (showEmoticonSheet) ({
                LiveEmoticonPanel(
                    packages = emoticonPackages,
                    enabled = !isSending && (danmakuPermission?.canSend != false),
                    onInsertText = { item ->
                        val maxLength = danmakuPermission?.maxLength?.takeIf { it > 0 } ?: 40
                        insertLiveTextEmoticon(danmakuDraft, item, maxLength)
                            .onSuccess { danmakuDraft = it }
                            .onFailure { showLiveFeedback(it.toUserFriendlyMessage(context.getString(R.string.sm_live_emoji_failed))) }
                    },
                    onSendEmoticon = viewModel::sendEmoticon,
                )
            }) else null,
        )
    }
}

@Composable
private fun LiveStreamSourceSheetHost(
    viewModel: LivePlayerViewModel,
    showLiveFeedback: (String) -> Unit,
    showStreamSourceSheetState: MutableState<Boolean>,
) {
    val context = LocalContext.current
    var showStreamSourceSheet by showStreamSourceSheetState

    if (showStreamSourceSheet) {
        val candidates = viewModel.playbackCandidatesSnapshot()
        val (activeCandidateIndex, activeUrlIndex) = viewModel.currentPlaybackPosition()
        val liveSourceProbes by viewModel.liveSourceProbes.collectAsStateWithLifecycle()
        val isProbingLiveSources by viewModel.isProbingLiveSources.collectAsStateWithLifecycle()
        if (candidates.isNotEmpty()) {
            LiveStreamSourceSheet(
                candidates = candidates,
                activeCandidateIndex = activeCandidateIndex,
                activeUrlIndex = activeUrlIndex,
                probeResults = liveSourceProbes,
                isProbing = isProbingLiveSources,
                onProbeSources = viewModel::probeLiveSources,
                onApplyFastest = {
                    if (viewModel.selectFastestProbedSource()) {
                        showStreamSourceSheet = false
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        showLiveFeedback("已切换至实测最快直播线路")
                    } else {
                        showLiveFeedback("当前已是实测最快线路")
=======
                        showLiveFeedback(context.getString(R.string.live_switched_route))
                    } else {
                        showLiveFeedback(context.getString(R.string.live_already_fastest))
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
                        showLiveFeedback(context.getString(R.string.live_switched_route))
                    } else {
                        showLiveFeedback(context.getString(R.string.live_already_fastest))
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                        showLiveFeedback(context.getString(R.string.live_switched_route))
                    } else {
                        showLiveFeedback(context.getString(R.string.live_already_fastest))
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                        showLiveFeedback(context.getString(R.string.live_switched_route))
                    } else {
                        showLiveFeedback(context.getString(R.string.live_already_fastest))
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                        showLiveFeedback(context.getString(R.string.live_switched_route))
                    } else {
                        showLiveFeedback(context.getString(R.string.live_already_fastest))
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                        showLiveFeedback(context.getString(R.string.live_switched_route))
                    } else {
                        showLiveFeedback(context.getString(R.string.live_already_fastest))
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    }
                },
                onSelect = { candidateIndex, urlIndex ->
                    viewModel.switchPlaybackCandidate(candidateIndex, urlIndex)
                    showStreamSourceSheet = false
                },
                onDismiss = { showStreamSourceSheet = false }
            )
        } else {
            // 无候选时直接关闭并提示
            LaunchedEffect(Unit) {
                showLiveFeedback(context.getString(R.string.sm_live_no_route_available))
                showStreamSourceSheet = false
            }
        }
    }
}

@Composable
private fun LiveRoomOrientationEffects(
    activity: Activity?,
    displayContext: com.android.purebilibili.core.util.AppDisplayContext,
    appOrientationPolicy: com.android.purebilibili.core.store.AppOrientationPolicy,
    liveRequestedOrientationMode: LiveRequestedOrientationMode,
    pipPresentation: Boolean,
    isPortraitLive: Boolean,
    isScreenLocked: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    autoRotateEnabled: Boolean,
    systemAutoRotateEnabled: Boolean,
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
    isLiveOrientationDriven: Boolean,
    isFullscreen: Boolean,
    manualFullscreenRequested: Boolean,
    manualPortraitHoldActive: Boolean,
    isLiveActivityInMultiWindowMode: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    landscapeHoldEnabled: Boolean,
    rotationSensitivity: com.android.purebilibili.core.util.PlayerRotationSensitivity,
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
    onReleaseManualPortraitHold: () -> Unit,
    onSensorEnterLandscape: () -> Unit,
    onSensorExitToPortrait: () -> Unit,
) {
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
    val context = LocalContext.current
    val autoRotateEnabled by remember(context) {
        SettingsManager.getAutoRotateEnabled(context)
    }.collectAsStateWithLifecycle(
        initialValue = remember(context) { SettingsManager.isAutoRotateEnabledSync(context) }
    )
    val landscapeHoldEnabled by remember(context) {
        SettingsManager.getLandscapeHoldEnabled(context)
    }.collectAsStateWithLifecycle(initialValue = false)
    val rotationSensitivity by remember(context) {
        com.android.purebilibili.core.store.ContentDisplayPreferences.rotationSensitivity(context)
    }.collectAsStateWithLifecycle(initialValue = com.android.purebilibili.core.util.PlayerRotationSensitivity.STANDARD)
    val systemAutoRotateEnabled by com.android.purebilibili.feature.video.screen.rememberSystemAutoRotateEnabled(context)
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
    var previousLiveDisplayRole by remember {
        mutableStateOf(displayContext.foldableDisplayRole)
    }
    LaunchedEffect(activity, displayContext.foldableDisplayRole) {
        if (
            com.android.purebilibili.core.util.shouldReleaseOrientationLockOnDisplayRoleChange(
                previousRole = previousLiveDisplayRole,
                nextRole = displayContext.foldableDisplayRole,
            )
        ) {
            onReleaseManualPortraitHold()
            activity?.applyPlayerRequestedOrientation(
                requestedOrientation = com.android.purebilibili.core.util.resolveAppBaseRequestedOrientation(
                    appOrientationPolicy
                ),
                displayContext = displayContext,
            )
        }
        previousLiveDisplayRole = displayContext.foldableDisplayRole
    }
    LaunchedEffect(activity, displayContext, liveRequestedOrientationMode, pipPresentation, isScreenLocked) {
        if (pipPresentation) return@LaunchedEffect
        val targetOrientation = if (isScreenLocked) {
            ActivityInfo.SCREEN_ORIENTATION_LOCKED
        } else {
            liveRequestedOrientationMode.toActivityOrientation()
        }
        val effectiveOrientation = if (targetOrientation == ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE) {
            com.android.purebilibili.feature.video.screen.resolveCurrentExactLandscapeOrientation(
                activity?.requestedOrientation
            ) ?: targetOrientation
        } else {
            targetOrientation
        }
        activity?.applyPlayerRequestedOrientation(
            requestedOrientation = effectiveOrientation,
            displayContext = displayContext,
        )
    }

    com.android.purebilibili.feature.video.screen.PhoneAutoRotateSensorEffect(
        activity = activity,
        displayContext = displayContext,
        enabled = !pipPresentation && !isPortraitLive && !isScreenLocked,
        autoRotateEnabled = com.android.purebilibili.core.util.resolveEffectiveAutoRotateSensorEnabled(
            autoRotateEnabled = autoRotateEnabled,
            appOrientationPolicy = appOrientationPolicy,
        ),
        systemAutoRotateEnabled = systemAutoRotateEnabled,
        isOrientationDrivenFullscreen = isLiveOrientationDriven,
        fullscreenMode = com.android.purebilibili.core.store.FullscreenMode.AUTO,
        isFullscreenMode = isFullscreen,
        manualFullscreenRequested = manualFullscreenRequested,
        manualPortraitHoldActive = manualPortraitHoldActive,
        isInMultiWindowMode = isLiveActivityInMultiWindowMode,
        isInPictureInPictureMode = pipPresentation,
        landscapeHoldEnabled = landscapeHoldEnabled,
        rotationSensitivity = rotationSensitivity,
        onReleaseManualPortraitHold = onReleaseManualPortraitHold,
        // 主动请求的全屏由直播间退出操作结束，传感器仍可在两侧横屏之间切换。
        onClearManualFullscreenRequest = {},
        onSensorEnterLandscape = onSensorEnterLandscape,
        onSensorExitToPortrait = onSensorExitToPortrait,
    )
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

@OptIn(UnstableApi::class)
@Composable
private fun LivePlayerSurface(
    exoPlayer: ExoPlayer,
    useTextureSurfaceForLivePlayer: Boolean,
    isLiveAudioOnly: Boolean,
    sharedSurfaceVisible: Boolean,
    resizeModeValue: Int,
    playerViewRefState: MutableState<PlayerView?>,
    viewportModifier: Modifier,
) {
    var playerViewRef by playerViewRefState
    key(exoPlayer, useTextureSurfaceForLivePlayer) {
        AndroidView(
            factory = { ctx ->
                createVideoPlayerView(ctx, useTextureSurfaceForLivePlayer).apply {
                    if (!useTextureSurfaceForLivePlayer) setEnableComposeSurfaceSyncWorkaround(true)
                    player = if (shouldBindLivePlayerViewForAudioOnly(isLiveAudioOnly)) exoPlayer else null
                    useController = false
                    setShowBuffering(PlayerView.SHOW_BUFFERING_NEVER)
                    resizeMode = resizeModeValue
                    layoutParams = FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT,
                    )
                }
            },
            update = { playerView ->
                playerView.player = if (shouldBindLivePlayerViewForAudioOnly(isLiveAudioOnly)) exoPlayer else null
                if (playerView.resizeMode != resizeModeValue) {
                    playerView.resizeMode = resizeModeValue
                }
                playerView.visibility = if (sharedSurfaceVisible) android.view.View.VISIBLE else android.view.View.INVISIBLE
                playerView.alpha = if (sharedSurfaceVisible) 1f else 0f
                playerView.videoSurfaceView?.alpha = if (sharedSurfaceVisible) 1f else 0f
                playerViewRef = playerView
            },
            onRelease = { view ->
                if (playerViewRef === view) playerViewRef = null
                view.player = null
            },
            modifier = viewportModifier,
        )
    }
}

@Composable
private fun LiveFreeDragCoordinator(
    liveFreeDragRegion: com.android.purebilibili.navigation3.VideoFreeDragRegionState?,
    pageAllowsDrag: Boolean,
    liveLayoutMode: LiveRoomLayoutMode,
    panels: LiveRoomPanels,
) {
    val liveFreeDragPageAllowed = pageAllowsDrag && !panels.blocksPlayerInput
    val liveFreeDragInPanelMode = liveFreeDragPageAllowed &&
        liveLayoutMode == LiveRoomLayoutMode.PortraitPanel
    SideEffect {
        liveFreeDragRegion?.let { region ->
            region.enabled = liveFreeDragPageAllowed
            region.allowHorizontalSwipe = liveFreeDragInPanelMode
            region.allowPullDown = liveFreeDragInPanelMode
<<<<<<< HEAD
<<<<<<< HEAD
=======
            region.allowBottomSwipeUp = liveFreeDragPageAllowed
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            region.allowBottomSwipeUp = liveFreeDragPageAllowed
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        }
    }
    DisposableEffect(liveFreeDragRegion) {
        onDispose { liveFreeDragRegion?.clear() }
    }
}


@Composable
private fun LiveFlashStyleContent(style: State<LiveFlashStyle>, content: @Composable (LiveFlashStyle) -> Unit) {
    content(style.value)
}

@Composable
private fun rememberLiveDurationClock(start: Long, active: Boolean): State<Long> =
    produceState(System.currentTimeMillis(), start, active) {
        if (!active || start <= 0L) return@produceState
        while (true) {
            value = System.currentTimeMillis()
            delay(30_000L)
        }
    }

@Composable
internal fun LiveControlsSubtitle(
    viewModel: LivePlayerViewModel,
    room: RoomInfo,
    host: String,
    clock: State<Long>,
): LivePlayerSubtitle {
    val stats by viewModel.liveRoomStats.collectAsStateWithLifecycle()
    val now = clock.value
    return remember(host, stats, room, now) {
        LivePlayerSubtitle(
            host = host,
            watched = stats.watchedText.ifBlank { room.watchedText },
            rank = stats.onlineRankText.ifBlank { room.onlineRankText },
            duration = formatLiveDuration(room.liveStartTime, now),
        )
    }
}


@Stable
internal class LivePlaybackSignals {
    var playing by mutableStateOf(false)
    var playWhenReady by mutableStateOf(true)
    var videoSize by mutableStateOf(androidx.media3.common.VideoSize.UNKNOWN)
    var firstFrameReady by mutableStateOf(false)
}

@OptIn(UnstableApi::class)
@Composable
private fun rememberLivePlayer(roomId: String, miniPlayerManager: MiniPlayerManager): ExoPlayer {
    val context = LocalContext.current
    val dataSourceFactory = remember(roomId) {
        val sessData = com.android.purebilibili.core.store.TokenManager.sessDataCache ?: ""
        val buvid3 = com.android.purebilibili.core.store.TokenManager.buvid3Cache ?: ""
        val cookies = "SESSDATA=$sessData; buvid3=$buvid3"

        // 直播流切至共享 playbackOkHttpClient，复用 AppDns、Happy Eyeballs、连接池及媒体分流代理策略。
        OkHttpDataSource.Factory(
            okhttp3.Call.Factory { request ->
                com.android.purebilibili.core.network.NetworkModule.playbackOkHttpClient.newCall(request)
            }
        )
            .setDefaultRequestProperties(mapOf(
                "Referer" to "https://live.bilibili.com/$roomId",
                "User-Agent" to "Mozilla/5.0 (Linux; Android 11; Pixel 5) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36",
                "Cookie" to cookies
            ))
    }

    return remember(dataSourceFactory) {
        // 与视频/番剧/小窗播放器一致：统一使用应用音频渲染工厂、音频焦点、拔耳机暂停与唤醒锁策略，
        // 避免熄屏后台听直播断流及缺失响度均衡 / FFmpeg 扩展音频解码。
        val created = ExoPlayer.Builder(context)
            .setLoadControl(com.android.purebilibili.feature.video.state.createLiveLoadControl())
            .setRenderersFactory(
                com.android.purebilibili.core.player.createAppAudioRenderersFactory(context)
                    .setExtensionRendererMode(
                        androidx.media3.exoplayer.DefaultRenderersFactory.EXTENSION_RENDERER_MODE_ON
                    )
                    .withAppVideoDecoderPreference(context)
            )
            .setMediaSourceFactory(DefaultMediaSourceFactory(dataSourceFactory))
            // Media3 1.11+ 默认开启动态调度；直播流对低延迟追帧更敏感，显式关闭以保留固定轮询追帧节奏。
            .experimentalSetDynamicSchedulingEnabled(false)
            .applyAppPlaybackDefaults(
                context = context,
                applyFastSeek = false,
            )
            .build()
            .withAppVideoDecoderDiagnostics(context)
            .apply { playWhenReady = true }
        com.android.purebilibili.core.lifecycle.AbandonableResource(created) {
            if (!miniPlayerManager.isPlayerManaged(it)) it.release()
        }
    }.value
}

@OptIn(UnstableApi::class)
@Composable
private fun LiveRoomPlaybackEffects(
    exoPlayer: ExoPlayer,
    viewModel: LivePlayerViewModel,
    miniPlayerManager: MiniPlayerManager,
    playback: LivePlaybackSignals,
    playerViewRefState: State<PlayerView?>,
    livePlayerBackdrop: PlayerPageBackdropCapture,
    liveHdrSurfaceRequired: Boolean,
    successState: LivePlayerState.Success?,
    roomId: String,
    siteId: String,
    title: String,
    uname: String,
    fullscreenRequested: Boolean,
    toggleFullscreen: () -> Unit,
) {
    val context = LocalContext.current
    val bilibiliRoomId = roomId.toLongOrNull() ?: 0L
    val roomInfo = successState?.roomInfo ?: RoomInfo()
    val liveTitle = roomInfo.title.ifBlank { title }
    val liveCover = roomInfo.background.ifBlank { roomInfo.cover }
    val requested by rememberUpdatedState(fullscreenRequested)
    val currentToggleFullscreen by rememberUpdatedState(toggleFullscreen)
    val autoEnterFullscreenEnabled by remember(context) {
        SettingsManager.getAutoEnterFullscreen(context)
    }.collectAsStateWithLifecycle(initialValue = false)
    val autoExitFullscreenEnabled by remember(context) {
        SettingsManager.getAutoExitFullscreen(context)
    }.collectAsStateWithLifecycle(initialValue = true)
    var didAutoEnterFullscreen by rememberSaveable(roomId, siteId) { mutableStateOf(false) }
    val currentIsRoomLive by rememberUpdatedState(roomInfo.liveStatus == 1)
    val currentIsRoomConfirmedEnded by rememberUpdatedState(successState != null && roomInfo.liveStatus != 1)
    val currentAutoEnterFullscreen by rememberUpdatedState(autoEnterFullscreenEnabled)
    val currentAutoExitFullscreen by rememberUpdatedState(autoExitFullscreenEnabled)
    val playUrl = successState?.playUrl
    val currentPlaybackRevision = successState?.playbackRevision ?: 0L
    val currentPlayUrlState by rememberUpdatedState(playUrl)
    val currentPlaybackRevisionState by rememberUpdatedState(currentPlaybackRevision)
    var liveReadySourceKey by remember(exoPlayer) { mutableStateOf<Pair<String, Long>?>(null) }
    val hasPlaybackReadyForCurrentSource =
        !playUrl.isNullOrEmpty() && liveReadySourceKey == (playUrl to currentPlaybackRevision)
    com.android.purebilibili.feature.video.ambient.rememberStandaloneAmbientPresentation(
        player = exoPlayer,
        playerView = playerViewRefState.value,
        identity = liveReadySourceKey ?: roomId,
        quality = 0,
        width = playback.videoSize.width,
        height = playback.videoSize.height,
        enabled = false,
        firstFrameReady = hasPlaybackReadyForCurrentSource,
        hdr = liveHdrSurfaceRequired,
        anime4k = false,
        glassFrame = livePlayerBackdrop.surfaceFrame,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        glassFeedbackVisible = livePlayerBackdrop.feedbackVisible,
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    )

    DisposableEffect(exoPlayer, viewModel, playback) {
        val listener = object : Player.Listener {
            override fun onVideoSizeChanged(videoSize: androidx.media3.common.VideoSize) {
                playback.videoSize = videoSize
                viewModel.updateVideoOrientation(videoSize.width, videoSize.height, videoSize.pixelWidthHeightRatio)
            }

            override fun onRenderedFirstFrame() {
                playback.firstFrameReady = true
                currentPlayUrlState?.takeIf { it.isNotEmpty() }?.let { activeUrl ->
                    liveReadySourceKey = activeUrl to currentPlaybackRevisionState
                }
                viewModel.onFirstFrameRendered()
                CrashReporter.markLivePlaybackStage("first_frame_rendered")
                Logger.d("LiveStartup", "room=$bilibiliRoomId stage=first_frame rev=$currentPlaybackRevisionState")
            }

            override fun onPlayerError(error: androidx.media3.common.PlaybackException) {
                playback.firstFrameReady = false
                val httpResponseCode = generateSequence<Throwable>(error) { it.cause }
                    .filterIsInstance<androidx.media3.datasource.HttpDataSource.InvalidResponseCodeException>()
                    .firstOrNull()
                    ?.responseCode
                when (resolveLivePlaybackErrorRecovery(error.errorCode, httpResponseCode)) {
                    LivePlaybackErrorRecovery.SEEK_TO_LIVE_EDGE -> {
                        CrashReporter.markLivePlaybackStage("recover_live_edge")
                        Logger.w(TAG, "直播播放落后于可用窗口，回到直播边缘")
                        exoPlayer.seekToDefaultPosition()
                        exoPlayer.prepare()
                    }
                    LivePlaybackErrorRecovery.TRY_NEXT_SOURCE -> {
                        CrashReporter.markLivePlaybackStage("recover_next_source")
                        Logger.w(
                            TAG,
                            localizedString(R.string.w12_live_source_failed_switch_fmt, "直播源播放失败，切换备用线路：code=%1\$s", (httpResponseCode ?: error.errorCode).toString())
                        )
                        viewModel.tryNextUrl()
                    }
                    LivePlaybackErrorRecovery.NONE -> {
                        Logger.e(TAG, "ExoPlayer Error: ${error.message}")
                        CrashReporter.markLivePlaybackStage("player_error")
                        CrashReporter.reportLiveError(
                            roomId = bilibiliRoomId,
                            errorType = "exo_player_error",
                            errorMessage = error.message ?: "unknown",
                            exception = error
                        )
                    }
                }
            }
            override fun onIsPlayingChanged(playing: Boolean) {
                playback.playing = playing
                if (playing) {
                    currentPlayUrlState?.takeIf { it.isNotEmpty() }?.let { activeUrl ->
                        liveReadySourceKey = activeUrl to currentPlaybackRevisionState
                    }
                    viewModel.onPlaybackStarted()
                    if (currentAutoEnterFullscreen && !didAutoEnterFullscreen) {
                        didAutoEnterFullscreen = true
                        if (!requested) currentToggleFullscreen()
                    }
                }
                CrashReporter.markLivePlaybackStage(if (playing) "playing" else "not_playing")
            }
            override fun onPlayWhenReadyChanged(playWhenReady: Boolean, reason: Int) {
                playback.playWhenReady = playWhenReady
                viewModel.setLivePlaybackRequested(playWhenReady)
            }
            // 📺 [新增] 直播流结束时自动关闭小窗
            override fun onPlaybackStateChanged(playbackState: Int) {
                if (playbackState == Player.STATE_READY) {
                    currentPlayUrlState?.takeIf { it.isNotEmpty() }?.let { activeUrl ->
                        liveReadySourceKey = activeUrl to currentPlaybackRevisionState
                    }
                }
                val isMiniLiveMode = miniPlayerManager.isMiniMode && miniPlayerManager.isLiveMode
                if (playbackState == Player.STATE_ENDED && isMiniLiveMode) {
                    Logger.d(TAG, "📺 直播流结束，自动关闭小窗")
                    miniPlayerManager.dismiss()
                } else if (shouldRecoverUnexpectedLiveEnd(
                        playbackState = playbackState,
                        playWhenReady = exoPlayer.playWhenReady,
                        isRoomLive = currentIsRoomLive,
                        isMiniLiveMode = isMiniLiveMode
                    )
                ) {
                    Logger.w(TAG, "直播流意外结束，尝试切换播放源")
                    viewModel.tryNextUrl()
                } else if (shouldAutoExitLiveFullscreenOnEnded(
                        playbackState = playbackState,
                        autoExitFullscreenEnabled = currentAutoExitFullscreen,
                        isRoomConfirmedEnded = currentIsRoomConfirmedEnded,
                        fullscreenRequested = requested,
                    )
                ) {
                    currentToggleFullscreen()
                }
            }
        }
        exoPlayer.addListener(listener)
        onDispose { exoPlayer.removeListener(listener) }
    }

    // 慢源首帧等待预算：连得上但迟迟不出首帧且仍有备用线路时主动换源，避免死等 15s 读超时。
    LaunchedEffect(
        exoPlayer,
        playUrl,
        currentPlaybackRevision,
        playback.playWhenReady,
        hasPlaybackReadyForCurrentSource,
    ) {
        if (!shouldScheduleLiveFirstFrameTimeout(
                playUrl = playUrl,
                playWhenReady = playback.playWhenReady,
                hasPlaybackReady = hasPlaybackReadyForCurrentSource,
                hasAlternativeSource = viewModel.hasAlternativeLiveSource(),
            )
        ) {
            return@LaunchedEffect
        }
        kotlinx.coroutines.delay(LIVE_FIRST_FRAME_TIMEOUT_MS)
        if (exoPlayer.playWhenReady &&
            exoPlayer.playbackState != Player.STATE_READY &&
            !exoPlayer.isPlaying &&
            viewModel.hasAlternativeLiveSource()
        ) {
            CrashReporter.markLivePlaybackStage("recover_first_frame_timeout")
            Logger.w(
                "LiveStartup",
                "room=$bilibiliRoomId stage=first_frame_timeout_switch rev=$currentPlaybackRevision timeoutMs=$LIVE_FIRST_FRAME_TIMEOUT_MS"
            )
            viewModel.tryNextUrl()
        }
    }

    // 播放 URL 管理
    LaunchedEffect(siteId, roomId) {
        val savedQuality = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            SettingsManager.getLivePreferredQuality(
                context, com.android.purebilibili.core.util.NetworkUtils.isWifi(context),
            ).first()
        }
        viewModel.loadLiveStream(bilibiliRoomId, qn = savedQuality)
    }
    // 刷新地址即使返回相同 URL，也需要重新 prepare 已失败的播放源。
    LaunchedEffect(exoPlayer, playUrl, successState?.playbackRevision) {
        playback.firstFrameReady = false
        if (!playUrl.isNullOrEmpty()) {
            CrashReporter.markLivePlaybackStage("prepare_media_source")
            try {
                // 交给已配置的 DefaultMediaSourceFactory 按 URL/响应识别 HLS、fMP4 或 FLV；
                // 非 m3u8 地址不再被一律强制标记成 FLV。
                exoPlayer.setMediaItem(MediaItem.fromUri(playUrl))
                exoPlayer.prepare()
                miniPlayerManager.updateMediaMetadata(
                    title = liveTitle.ifBlank { context.getString(R.string.sm_live_status_streaming) },
                    artist = uname.ifBlank { context.getString(R.string.sm_live_generic) },
                    coverUrl = liveCover
                )
                CrashReporter.markLivePlaybackStage("media_source_prepared")
            } catch (e: Exception) {
                Logger.e(TAG, "Play failed", e)
                CrashReporter.markLivePlaybackStage("prepare_media_source_failed")
                CrashReporter.reportLiveError(
                    roomId = bilibiliRoomId,
                    errorType = "media_prepare_failed",
                    errorMessage = e.message ?: "play failed",
                    exception = e
                )
            }
            // 埋点
            AnalyticsHelper.logLivePlay(bilibiliRoomId, title, uname)
        } else {
            exoPlayer.stop()
            exoPlayer.clearMediaItems()
        }
    }
}

@OptIn(UnstableApi::class)
@Composable
private fun LiveRoomViewport(
    controls: LiveRoomControlState,
    playback: LivePlaybackSignals,
    livePlayerBackdrop: PlayerPageBackdropCapture,
    exoPlayer: ExoPlayer,
    playerViewRefState: MutableState<PlayerView?>,
    useTextureSurfaceForLivePlayer: Boolean,
    isLiveAudioOnly: Boolean,
    sharedSurfaceVisible: Boolean,
    isFullscreen: Boolean,
    pipPresentation: Boolean,
    liveLayoutMode: LiveRoomLayoutMode,
    liveCover: String,
) {
    val hingeAdaptiveInfo = LocalAppWindowAdaptiveInfo.current
    // Video View：全屏悬停态收进上半屏，控制条留于下半屏触控区。
    val liveTabletopFullscreen = isFullscreen && !pipPresentation &&
        hingeAdaptiveInfo.posture == AppFoldPosture.Tabletop
    Box(
        modifier = Modifier
            .tabletopUpperViewportLayout(
                enabled = liveTabletopFullscreen,
                adaptiveInfo = hingeAdaptiveInfo,
            )
            .fillMaxSize()
            .clipToBounds()
            .then(livePlayerBackdrop.videoModifier),
        contentAlignment = if (liveLayoutMode == LiveRoomLayoutMode.PortraitVerticalOverlay && !isFullscreen) Alignment.TopCenter else Alignment.Center
    ) {
        PlayerSurfaceGlassLayer(livePlayerBackdrop)
        val viewportAspectRatio = controls.aspectRatio
        val displayVideoSize = remember(playback.videoSize) {
            androidx.media3.common.VideoSize(
                (playback.videoSize.width * playback.videoSize.pixelWidthHeightRatio).roundToInt(),
                playback.videoSize.height,
            )
        }
        val viewportModifier = Modifier
            .graphicsLayer {
                scaleX = controls.scale
                scaleY = controls.scale
                val extra = (controls.scale - 1f).coerceAtLeast(0f) / 2f
                translationX = controls.translation.x.coerceIn(-size.width * extra, size.width * extra)
                translationY = controls.translation.y.coerceIn(-size.height * extra, size.height * extra)
            }
            .playerOutputViewport(viewportAspectRatio, displayVideoSize)

        com.android.purebilibili.core.ui.foldable.ReportActiveFoldableSurfaceView(
            active = !useTextureSurfaceForLivePlayer,
        )
        LivePlayerSurface(
            exoPlayer, useTextureSurfaceForLivePlayer, isLiveAudioOnly, sharedSurfaceVisible,
            viewportAspectRatio.playerResizeMode, playerViewRefState, viewportModifier,
        )
        // 封面常驻就绪，避免侧滑或点击返回隐藏 PlayerView 首帧才异步挂载封面造成闪黑。
        if (liveCover.isNotBlank()) {
            PageAwareAsyncImage(
                model = com.android.purebilibili.core.util.FormatUtils.fixImageUrl(liveCover),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer { alpha = if (!sharedSurfaceVisible) 1f else 0f }
                    .background(Color.Black),
            )
        }
    }
}

@OptIn(UnstableApi::class)
@Composable
private fun LiveRoomDanmakuLayer(
    preferences: LiveRoomPreferences,
    controls: LiveRoomControlState,
    playback: LivePlaybackSignals,
    viewModel: LivePlayerViewModel,
    exoPlayer: ExoPlayer,
    playerViewRefState: State<PlayerView?>,
    livePlayerBackdrop: PlayerPageBackdropCapture,
    sessionKey: String,
    enabled: Boolean,
    isLiveAudioOnly: Boolean,
    sharedSurfaceVisible: Boolean,
    liveLayoutMode: LiveRoomLayoutMode,
    isFullscreen: Boolean,
    pipPresentation: Boolean,
    liveDanmakuVisualWorkActive: () -> Boolean,
    liveVisualWorkActive: Boolean,
    miniPlayerManager: MiniPlayerManager,
    useTextureSurfaceForLivePlayer: Boolean,
    onUserClick: (Long) -> Unit,
    onReport: (LiveDanmakuItem) -> Unit,
) {
    val liveDanmakuLayerEnabled =
        !(pipPresentation && preferences.hideInPip) &&
        shouldRenderLiveDanmakuOverlayForAudioOnly(
            isDanmakuEnabled = enabled,
            isAudioOnly = isLiveAudioOnly,
        )
    val showLiveDanmakuOverlay = sharedSurfaceVisible &&
        (liveLayoutMode != LiveRoomLayoutMode.PortraitVerticalOverlay || isFullscreen || pipPresentation)
    val liveDanmakuInPip = pipPresentation
    if (liveDanmakuLayerEnabled) {
        val liveDanmakuActive = showLiveDanmakuOverlay && (
            (liveDanmakuVisualWorkActive() && !miniPlayerManager.isMiniMode) ||
                (liveDanmakuInPip && !preferences.hideInPip)
            )
        val useIndependentLiveDanmakuSurface = shouldUseIndependentDanmakuSurface(
            useTextureVideoSurface = useTextureSurfaceForLivePlayer,
            anime4kActive = false,
            isInPipMode = liveDanmakuInPip,
        )
        // 隐藏时保留渲染器并暂停，恢复后跟随直播时间；画中画沿用弹幕显示偏好。
        LiveDanmakuOverlay(
            danmakuFlow = viewModel.danmakuFlow,
            sessionKey = sessionKey,
            active = liveDanmakuActive,
            interactionEnabled = controls.danmakuInteractive && liveVisualWorkActive &&
                !liveDanmakuInPip && !miniPlayerManager.isMiniMode,
            onCaptureReady = { controls.captureTap = it },
            onUserClick = onUserClick,
            onReport = onReport,
            isFullscreen = isFullscreen,
            displayArea = preferences.danmaku.displayArea,
            danmakuSettings = preferences.danmaku,
            useIndependentSurface = useIndependentLiveDanmakuSurface,
            surfaceVisible = showLiveDanmakuOverlay,
            targetFrameRate = { view ->
                rememberPlayerDanmakuTargetFrameRateHz(
                    player = exoPlayer,
                    isPlaying = playback.playing && liveDanmakuActive,
                    videoSurfaceView = playerViewRefState.value?.videoSurfaceView,
                    danmakuRenderLoad = view?.danmakuRenderLoad,
                )
            },
            modifier = Modifier.fillMaxSize()
                .then(livePlayerBackdrop.danmakuModifier)
                .graphicsLayer {
                    alpha = if (showLiveDanmakuOverlay) 1f else 0f
                },
        )
    }
}

@OptIn(UnstableApi::class)
@Composable
private fun LiveRoomPlayerFrame(
    controls: LiveRoomControlState,
    panels: LiveRoomPanels,
    liveFreeDragRegion: com.android.purebilibili.navigation3.VideoFreeDragRegionState?,
    background: Color,
    liveDesktopPointerState: com.android.purebilibili.feature.video.ui.section.VideoPlayerDesktopPointerState,
    exoPlayer: ExoPlayer,
    isFullscreen: Boolean,
    pipPresentation: Boolean,
    landscapeInteractionVisible: Boolean,
    transition: Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .onGloballyPositioned { coordinates ->
                liveFreeDragRegion?.playerBottomPx = (coordinates.positionInRoot().y + coordinates.size.height).roundToInt()
            }
            .background(background)
            .withBasicDesktopPlayerPointerInteractions(
                pointerState = liveDesktopPointerState,
                player = exoPlayer,
                isFullscreen = isFullscreen,
                isScreenLocked = controls.locked,
                isInPipMode = pipPresentation,
                controlsVisible = controls.visible,
                hasActiveOverlay = panels.blocksPlayerInput || landscapeInteractionVisible,
                allowSeek = false,
            )
            .then(transition),
        content = content,
    )
}

@OptIn(UnstableApi::class)
@Composable
private fun BoxScope.LivePlaybackStatus(
    exoPlayer: ExoPlayer,
    uiState: LivePlayerState,
    roomColorTokens: LiveBiliPaiRoomColorTokens,
    retry: () -> Unit,
) {
    val successState = uiState as? LivePlayerState.Success
    if (successState?.isAudioOnly == true) {
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .clip(AppShapes.container(ContainerLevel.Pill))
                .background(roomColorTokens.baseBackgroundColor.copy(alpha = 0.46f))
                .padding(
                    horizontal = AppSpacingTokens.Large,
                    vertical = AppSpacingTokens.Medium
                )
        ) {
            AppText(
                text = stringResource(R.string.sm_live_audio_only),
                color = roomColorTokens.inputOverlayColor,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )
        }
    }

    // Loading/Error Indicator
    if (uiState is LivePlayerState.Loading) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            com.android.purebilibili.feature.video.ui.overlay.BiliTvAnimatedBufferingIndicator(tint = AppContentColors.accent())
        }
    } else if (successState != null) {
        com.android.purebilibili.feature.video.ui.overlay.PlayerBufferingIndicator(
            player = exoPlayer, modifier = Modifier.align(Alignment.Center),
        )
    }
    if (uiState is LivePlayerState.Error) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AppText(
                    uiState.message,
                    color = roomColorTokens.inputOverlayColor
                )
                AppButton(onClick = { retry() }) { AppText(stringResource(R.string.common_retry)) }
            }
        }
    }
}

@Composable
private fun LiveRoomSystemBars(
    activity: Activity?,
    isLandscape: Boolean,
    liveLayoutMode: LiveRoomLayoutMode,
    isFullscreen: Boolean,
) {
    // 横屏时隐藏系统栏
    val hideGlobalStatusBar = com.android.purebilibili.core.ui.LocalHideGlobalStatusBar.current
    LaunchedEffect(activity, isLandscape, liveLayoutMode, isFullscreen, hideGlobalStatusBar) {
        val window = activity?.window ?: return@LaunchedEffect
        val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)
        windowInsetsController.isAppearanceLightStatusBars = false
        windowInsetsController.isAppearanceLightNavigationBars = false

        if (
            liveLayoutMode == LiveRoomLayoutMode.LandscapeOverlay ||
            (liveLayoutMode == LiveRoomLayoutMode.PortraitVerticalOverlay && isFullscreen)
        ) {
            // 隐藏状态栏和导航栏
            windowInsetsController.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            windowInsetsController.hide(WindowInsetsCompat.Type.systemBars())
        } else {
            // 恢复显示
            com.android.purebilibili.core.ui.showSystemBarsRespectingGlobalPolicy(
                insetsController = windowInsetsController,
                hideGlobalStatusBar = hideGlobalStatusBar,
            )
        }
    }

    val hideGlobalStatusBarOnExit = com.android.purebilibili.core.ui.LocalHideGlobalStatusBar.current
    //  [修复] 离开直播间时恢复系统栏：横屏沉浸只由上方 LaunchedEffect 的翻转分支解除，
    //  此前 onDispose 不恢复，经小窗/深链等非翻转路径离开会泄漏隐藏的系统栏。
    DisposableEffect(activity, hideGlobalStatusBarOnExit) {
        val roomWindow = activity?.window
        val barController = roomWindow?.let { WindowCompat.getInsetsController(it, it.decorView) }
        val previousLightStatus = barController?.isAppearanceLightStatusBars
        val previousLightNavigation = barController?.isAppearanceLightNavigationBars
        onDispose {
            val exitWindow = activity?.window ?: return@onDispose
            val exitController = WindowCompat.getInsetsController(exitWindow, exitWindow.decorView)
            com.android.purebilibili.core.ui.showSystemBarsRespectingGlobalPolicy(
                insetsController = exitController,
                hideGlobalStatusBar = hideGlobalStatusBarOnExit,
            )
            previousLightStatus?.let { exitController.isAppearanceLightStatusBars = it }
            previousLightNavigation?.let { exitController.isAppearanceLightNavigationBars = it }
        }
    }
}

@Composable
private fun LiveRoomEventEffect(
    viewModel: LivePlayerViewModel,
    panels: LiveRoomPanels,
    showLiveFeedback: (String) -> Unit,
    onLike: (LivePlayerEvent.LikeFeedback) -> Unit,
) {
    val latestFeedback by rememberUpdatedState(showLiveFeedback)
    val latestLike by rememberUpdatedState(onLike)
    LaunchedEffect(viewModel, panels) {
        viewModel.events.collect { event ->
            when (event) {
                is LivePlayerEvent.Toast -> {
                    latestFeedback(event.message)
                }
                is LivePlayerEvent.LikeFeedback -> latestLike(event)
                is LivePlayerEvent.DanmakuSent -> panels.acknowledgeMessage(event.message)
                LivePlayerEvent.EmoticonSent -> {
                    // 表情发送结束同样关闭输入，不能因收起表情面板而重新弹出键盘。
                    panels.closeInput()
                }
            }
        }
    }
}

@OptIn(UnstableApi::class)
@Composable
private fun liveRoomKeyboardModifier(
    preferences: LiveRoomPreferences,
    panels: LiveRoomPanels,
    liveLayoutMode: LiveRoomLayoutMode,
    pipPresentation: Boolean,
<<<<<<< HEAD
<<<<<<< HEAD
=======
    isFullscreen: Boolean,
    isScreenLocked: Boolean,
    onToggleScreenLock: () -> Unit,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    isFullscreen: Boolean,
    isScreenLocked: Boolean,
    onToggleScreenLock: () -> Unit,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    exoPlayer: ExoPlayer,
    toggleFullscreen: () -> Unit,
    toggleLiveDanmaku: () -> Unit,
    captureLiveScreenshot: () -> Unit,
    onLike: (Int) -> Unit,
): Modifier {
    val context = LocalContext.current
    val liveKeyboardFocusRequester = remember { FocusRequester() }
<<<<<<< HEAD
<<<<<<< HEAD
=======
    val latestIsFullscreen by rememberUpdatedState(isFullscreen)
    val latestIsScreenLocked by rememberUpdatedState(isScreenLocked)
    val latestToggleScreenLock by rememberUpdatedState(onToggleScreenLock)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    val latestIsFullscreen by rememberUpdatedState(isFullscreen)
    val latestIsScreenLocked by rememberUpdatedState(isScreenLocked)
    val latestToggleScreenLock by rememberUpdatedState(onToggleScreenLock)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

    LaunchedEffect(preferences.keyboardEnabled, liveLayoutMode) {
        if (preferences.keyboardEnabled) liveKeyboardFocusRequester.requestFocus()
    }

    val liveKeyboardShortcutOverrides = com.android.purebilibili.core.ui.adaptive.LocalKeyboardShortcutOverrides.current
    return if (preferences.keyboardEnabled) {
        Modifier
            .focusRequester(liveKeyboardFocusRequester)
            .focusGroup()
            .onKeyEvent { event ->
                if (panels.blocksPlayerInput) return@onKeyEvent false
                val action = resolvePlayerKeyAction(
                    event = event,
<<<<<<< HEAD
<<<<<<< HEAD
=======
                    isScreenLocked = latestIsScreenLocked,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    isScreenLocked = latestIsScreenLocked,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    isInPipMode = pipPresentation,
                    isTextInputActive = false,
                    overrides = liveKeyboardShortcutOverrides,
                ) ?: return@onKeyEvent false
                when (action) {
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    PlayerKeyAction.ToggleScreenLock -> {
                        if (latestIsFullscreen || latestIsScreenLocked) {
                            latestToggleScreenLock()
                            true
                        } else {
                            false
                        }
                    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    PlayerKeyAction.PlayPause -> {
                        if (exoPlayer.playWhenReady) exoPlayer.pause() else exoPlayer.play()
                        true
                    }
                    PlayerKeyAction.VolumeUp, PlayerKeyAction.VolumeDown -> {
                        val direction = if (action == PlayerKeyAction.VolumeUp) {
                            android.media.AudioManager.ADJUST_RAISE
                        } else {
                            android.media.AudioManager.ADJUST_LOWER
                        }
                        (context.getSystemService(Context.AUDIO_SERVICE) as? android.media.AudioManager)
                            ?.adjustStreamVolume(
                                android.media.AudioManager.STREAM_MUSIC,
                                direction,
                                android.media.AudioManager.FLAG_SHOW_UI,
                            )
                        true
                    }
                    PlayerKeyAction.ToggleMute -> {
                        exoPlayer.volume = if (exoPlayer.volume > 0f) 0f else 1f
                        true
                    }
                    PlayerKeyAction.ToggleFullscreen -> {
                        toggleFullscreen()
                        true
                    }
                    PlayerKeyAction.ToggleDanmaku -> {
                        toggleLiveDanmaku()
                        true
                    }
                    PlayerKeyAction.ToggleLike -> {
                        onLike(1)
                        true
                    }
                    PlayerKeyAction.TakeScreenshot -> {
                        captureLiveScreenshot()
                        true
                    }
                    else -> false
                }
            }
            .focusable()
    } else {
        Modifier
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
