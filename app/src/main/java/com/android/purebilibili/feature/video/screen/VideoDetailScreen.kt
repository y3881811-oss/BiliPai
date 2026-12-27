package com.android.purebilibili.feature.video.screen

import android.content.pm.PackageManager
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.runtime.DisposableEffect
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.runtime.DisposableEffect
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.media3.exoplayer.ExoPlayer
import com.android.purebilibili.core.lifecycle.PendingResource
import com.android.purebilibili.core.store.SettingsManager
import com.android.purebilibili.core.ui.LocalVisualWorkAllowed
import com.android.purebilibili.data.model.response.BgmInfo
import com.android.purebilibili.feature.video.LocalVideoDetailEntryCover
import com.android.purebilibili.feature.video.rememberVideoDetailEntryCover
import com.android.purebilibili.feature.video.player.MiniPlayerManager
import com.android.purebilibili.feature.video.state.shouldReuseMiniPlayerAtEntry
import com.android.purebilibili.feature.video.ui.components.LocalPlayerPipEntryAction
import com.android.purebilibili.feature.video.ui.components.resolvePlayerPipEntryAction
import com.android.purebilibili.feature.video.viewmodel.VideoPlaybackViewModel

/**
 * Navigation-facing video detail entry point.
 *
 * ViewModel acquisition and the public route contract stay here; screen orchestration lives in
 * [VideoDetailScreenStateHolder], while transition and platform behavior have dedicated owners.
 */
@Composable
internal fun VideoDetailScreen(
    bvid: String,
    cid: Long = 0L,
    coverUrl: String = "",
    title: String = "",
    startInFullscreen: Boolean = false,
    startAudioFromRoute: Boolean = false,
    autoEnterPortraitFromRoute: Boolean = false,
    initialVerticalFromRoute: Boolean = false,
    directPortraitEntryFromRoute: Boolean = false,
    resumePositionMsFromRoute: Long = 0L,
    linkStartPositionMs: Long? = null,
    suppressPortraitAutoEnter: Boolean = false,
    openCommentRootRpidFromRoute: Long = 0L,
    openCommentTargetRpidFromRoute: Long = 0L,
    sourceRouteForSharedElement: String? = null,
    keepLoadedContentForBackPreview: Boolean = false,
    bindLivePlayerForBackPreview: Boolean = keepLoadedContentForBackPreview,
    predictiveBackCancelRecoveryGeneration: Int = 0,
    isReturningFromDetail: Boolean = false,
    isQuickReturningFromDetail: Boolean = false,
    onMarkReturningFromDetail: () -> Unit = {},
    onClearReturningFromDetail: () -> Unit = {},
    transitionEnabled: Boolean = false,
    transitionEnterDurationMillis: Int = 320,
    onBack: () -> Unit,
    onHomeClick: () -> Unit = onBack,
    onNavigateToAudioMode: () -> Unit = {},
    onNavigateToSearch: () -> Unit = {},
    onSearchKeywordClick: (String) -> Unit = {},
    onOpenBilibiliLink: ((String) -> Unit)? = null,
    onRedirectToBangumi: ((String) -> Unit)? = onOpenBilibiliLink,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    onVideoClick: (String, android.os.Bundle?) -> Unit,
=======
    onVideoClick: (bvid: String, options: android.os.Bundle?, onCommitted: () -> Unit) -> Unit,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    onVideoClick: (bvid: String, options: android.os.Bundle?, onCommitted: () -> Unit) -> Unit,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    onVideoClick: (bvid: String, options: android.os.Bundle?, onCommitted: () -> Unit) -> Unit,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    onVideoClick: (bvid: String, options: android.os.Bundle?, onCommitted: () -> Unit) -> Unit,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    onVideoClick: (bvid: String, options: android.os.Bundle?, onCommitted: () -> Unit) -> Unit,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    onVideoClick: (bvid: String, options: android.os.Bundle?, onCommitted: () -> Unit) -> Unit,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    onReplaceVideoDetail: (String, Long, String, Long) -> Boolean = { _, _, _, _ -> false },
    onUpClick: (Long) -> Unit = {},
    onUpClickWithVideo: ((Long, String) -> Unit)? = null,
    miniPlayerManager: MiniPlayerManager? = null,
    isInPipMode: Boolean = false,
    isVisible: Boolean = true,
    isPlaybackSessionActive: Boolean = isVisible,
    isOrientationOwner: Boolean = isVisible && !keepLoadedContentForBackPreview,
    onImmersivePlaybackChanged: (Boolean) -> Unit = {},
    onPlaybackIdentityChanged: (String, Long) -> Unit = { _, _ -> },
    onBgmClick: (BgmInfo) -> Unit = {},
    preparedPlayer: PendingResource<ExoPlayer>? = null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
) {
    val context = LocalContext.current
    val miniPlayerMode by remember(context) {
        SettingsManager.getMiniPlayerMode(context)
    }.collectAsStateWithLifecycle(
        initialValue = remember(context) { SettingsManager.getMiniPlayerModeSync(context) }
    )
    val systemPipSupported = remember(context) {
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.O &&
            context.packageManager.hasSystemFeature(PackageManager.FEATURE_PICTURE_IN_PICTURE)
    }
    val pipEntryAction = remember(miniPlayerMode, systemPipSupported) {
        resolvePlayerPipEntryAction(
            mode = miniPlayerMode,
            systemPipSupported = systemPipSupported,
        )
    }
=======
    sourceClickNs: Long? = null,
) {
    val context = LocalContext.current
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    sourceClickNs: Long? = null,
) {
    val context = LocalContext.current
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    sourceClickNs: Long? = null,
) {
    val context = LocalContext.current
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    sourceClickNs: Long? = null,
) {
    val context = LocalContext.current
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
    val reuseAtEntry = remember(context, bvid, cid) {
        val manager = miniPlayerManager ?: MiniPlayerManager.getInstance(context)
        shouldReuseMiniPlayerAtEntry(
            isMiniPlayerActive = manager.isActive,
            miniPlayerBvid = manager.currentBvid,
            miniPlayerCid = manager.currentCid,
            hasMiniPlayerInstance = manager.player != null,
            requestBvid = bvid,
            requestCid = cid,
        )
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    sourceClickNs: Long? = null,
) {
    val context = LocalContext.current
    // 伴随分屏复用同一宿主做页内切视频时，已挂载的 StateHolder 必须留在树中由 LaunchedEffect(bvid, cid) 接管，
    // 不能因新 bvid 触发入场占位早退而卸载现有播放器与 ViewModel 状态。
    val mountedStateHolderRef = remember(context) { booleanArrayOf(false) }
    val hasMountedStateHolder = mountedStateHolderRef[0]
    val reuseAtEntry = remember(context, bvid, cid, hasMountedStateHolder) {
        hasMountedStateHolder || run {
            val manager = miniPlayerManager ?: MiniPlayerManager.getInstance(context)
            shouldReuseMiniPlayerAtEntry(
                isMiniPlayerActive = manager.isActive,
                miniPlayerBvid = manager.currentBvid,
                miniPlayerCid = manager.currentCid,
                hasMiniPlayerInstance = manager.player != null,
                requestBvid = bvid,
                requestCid = cid,
            )
        }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
    val pending = rememberVideoDetailEntryPlayer(
        context = context,
        bvid = bvid,
        cid = cid,
        preparedPlayer = preparedPlayer,
<<<<<<< HEAD
<<<<<<< HEAD
        reuseAtEntry = reuseAtEntry,
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        reuseAtEntry = shouldSkipVideoDetailEntryPlayerPrepare(
            hasMountedStateHolder = hasMountedStateHolder,
            reuseAtEntry = reuseAtEntry,
        ),
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        canPrepare = isVisible || isPlaybackSessionActive,
    )
    val horizontalAdaptationEnabled = rememberVideoDetailHorizontalAdaptation(context)
    val appOrientationPolicy = com.android.purebilibili.core.util.LocalAppOrientationPolicy.current
    val effectiveHorizontalAdaptation =
        com.android.purebilibili.core.util.resolveEffectiveHorizontalAdaptationEnabled(
            horizontalAdaptationEnabled = horizontalAdaptationEnabled.value,
            appOrientationPolicy = appOrientationPolicy,
        )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    val entryCover = rememberVideoDetailEntryCover(bvid)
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
    val openingSeed = com.android.purebilibili.feature.video.LocalVideoDetailOpeningSeed.current
    val entryCover = rememberVideoDetailEntryCover(
        bvid, sourceClickNs ?: openingSeed?.takeIf { it.bvid == bvid }?.clickNs,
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
    if (!reuseAtEntry && pending == null) {
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    if (
        shouldShowVideoDetailOpeningPreview(
            hasMountedStateHolder = hasMountedStateHolder,
            reuseAtEntry = reuseAtEntry,
            hasPreparedPlayer = pending != null,
        )
    ) {
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        VideoDetailOpeningPreview(
            entryCover = entryCover,
            coverUrl = coverUrl,
            isVertical = initialVerticalFromRoute,
            fullscreen = startInFullscreen || isInPipMode || (
                !suppressPortraitAutoEnter && shouldStartInPortraitFullscreenFromRouteHint(
                    autoEnterPortraitFromRoute = autoEnterPortraitFromRoute,
                    startAudioFromRoute = startAudioFromRoute,
                    initialVerticalFromRoute = initialVerticalFromRoute,
                    directPortraitEntryFromRoute = directPortraitEntryFromRoute,
                )
            ),
            horizontalAdaptationEnabled = effectiveHorizontalAdaptation,
            directPortraitEntry = directPortraitEntryFromRoute,
        )
        return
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
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    DisposableEffect(mountedStateHolderRef) {
        mountedStateHolderRef[0] = true
        onDispose {
            mountedStateHolderRef[0] = false
        }
    }

<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val miniPlayerMode by remember(context) {
        SettingsManager.getMiniPlayerMode(context)
    }.collectAsStateWithLifecycle(
        initialValue = remember(context) { SettingsManager.getMiniPlayerModeSync(context) }
    )
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val effectiveBackgroundPlayback by remember(context) {
        SettingsManager.effectiveBackgroundPlayback(context)
    }.collectAsStateWithLifecycle(
        initialValue = remember(context) {
            !SettingsManager.getStopPlaybackOnExitSync(context) &&
                SettingsManager.getBackgroundPlaybackEnabledSync(context)
        }
    )
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val systemPipSupported = remember(context) {
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.O &&
            context.packageManager.hasSystemFeature(PackageManager.FEATURE_PICTURE_IN_PICTURE)
    }
<<<<<<< HEAD
<<<<<<< HEAD
    val pipEntryAction = remember(miniPlayerMode, systemPipSupported) {
        resolvePlayerPipEntryAction(
            mode = miniPlayerMode,
            systemPipSupported = systemPipSupported,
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
    val pipEntryAction = remember(miniPlayerMode, effectiveBackgroundPlayback, systemPipSupported) {
        resolvePlayerPipEntryAction(
            mode = miniPlayerMode,
            systemPipSupported = systemPipSupported,
            stopPlaybackOnExit = !effectiveBackgroundPlayback,
            backgroundPlaybackEnabled = effectiveBackgroundPlayback,
        )
    }
<<<<<<< HEAD
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    val viewModel: VideoPlaybackViewModel = viewModel()
    val takePreparedPlayer = remember(pending) { pending?.let { it::take } }
    val visualWorkAllowed = LocalVisualWorkAllowed.current && isVisible && !keepLoadedContentForBackPreview
    CompositionLocalProvider(
        LocalVideoDetailEntryCover provides entryCover,
        LocalPlayerPipEntryAction provides pipEntryAction,
        LocalVisualWorkAllowed provides visualWorkAllowed,
    ) {
        ProvideVideoUiWork(viewModel) {
            VideoDetailScreenStateHolder(
                takePreparedPlayer = takePreparedPlayer,
                horizontalAdaptationEnabled = horizontalAdaptationEnabled,
                bvid = bvid,
                cid = cid,
                coverUrl = coverUrl,
                title = title,
                startInFullscreen = startInFullscreen,
                startAudioFromRoute = startAudioFromRoute,
                autoEnterPortraitFromRoute = autoEnterPortraitFromRoute,
                initialVerticalFromRoute = initialVerticalFromRoute,
                directPortraitEntryFromRoute = directPortraitEntryFromRoute,
                resumePositionMsFromRoute = resumePositionMsFromRoute,
                linkStartPositionMs = linkStartPositionMs,
                suppressPortraitAutoEnter = suppressPortraitAutoEnter,
                openCommentRootRpidFromRoute = openCommentRootRpidFromRoute,
                openCommentTargetRpidFromRoute = openCommentTargetRpidFromRoute,
                sourceRouteForSharedElement = sourceRouteForSharedElement,
                keepLoadedContentForBackPreview = keepLoadedContentForBackPreview,
                bindLivePlayerForBackPreview = bindLivePlayerForBackPreview,
                predictiveBackCancelRecoveryGeneration = predictiveBackCancelRecoveryGeneration,
                isReturningFromDetail = isReturningFromDetail,
                isQuickReturningFromDetail = isQuickReturningFromDetail,
                onMarkReturningFromDetail = onMarkReturningFromDetail,
                onClearReturningFromDetail = onClearReturningFromDetail,
                transitionEnabled = transitionEnabled,
                transitionEnterDurationMillis = transitionEnterDurationMillis,
                onBack = onBack,
                onHomeClick = onHomeClick,
                onNavigateToAudioMode = onNavigateToAudioMode,
                onNavigateToSearch = onNavigateToSearch,
                onSearchKeywordClick = onSearchKeywordClick,
                onOpenBilibiliLink = onOpenBilibiliLink,
                onRedirectToBangumi = onRedirectToBangumi,
                onVideoClick = onVideoClick,
                onReplaceVideoDetail = onReplaceVideoDetail,
                onUpClick = onUpClick,
                onUpClickWithVideo = onUpClickWithVideo,
                miniPlayerManager = miniPlayerManager,
                isInPipMode = isInPipMode,
                isVisible = isVisible,
                isPlaybackSessionActive = isPlaybackSessionActive,
                isOrientationOwner = isOrientationOwner,
                onImmersivePlaybackChanged = onImmersivePlaybackChanged,
                onPlaybackIdentityChanged = onPlaybackIdentityChanged,
                viewModel = viewModel,
                onBgmClick = onBgmClick,
            )
        }
    }

    // 小窗在后台构造期间变为可复用时，播放器侧优先接管小窗实例。
    if (pending?.isAvailable == true) SideEffect { pending.dispose() }
}
