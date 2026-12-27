@file:androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)

package com.android.purebilibili.feature.plugin.js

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

import com.android.purebilibili.feature.video.player.basicPlayerKeyboardShortcuts
import com.android.purebilibili.core.ui.AppContentColors

import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import com.android.purebilibili.core.ui.components.appHorizontalScroll as horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.ExperimentalMaterial3Api
import com.android.purebilibili.core.ui.components.AppFilterChip
import com.android.purebilibili.core.ui.components.AppIcon
import com.android.purebilibili.core.ui.components.AppIconButton
import androidx.compose.material3.MaterialTheme
import com.android.purebilibili.core.ui.AppScaffold
import com.android.purebilibili.core.ui.components.AppText
import com.android.purebilibili.core.ui.AppTopBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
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
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import kotlin.math.roundToInt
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
import androidx.media3.common.MediaItem
import androidx.media3.common.MimeTypes
import androidx.media3.common.Player
import androidx.media3.datasource.DefaultDataSource
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import androidx.media3.datasource.DefaultHttpDataSource
=======
import androidx.media3.datasource.okhttp.OkHttpDataSource
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.media3.datasource.okhttp.OkHttpDataSource
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.media3.datasource.okhttp.OkHttpDataSource
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.media3.datasource.okhttp.OkHttpDataSource
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.media3.datasource.okhttp.OkHttpDataSource
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.media3.datasource.okhttp.OkHttpDataSource
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.ui.PlayerView
import com.android.purebilibili.core.plugin.js.BiliPaiJsPluginInstallStore
import com.android.purebilibili.core.plugin.js.BiliPaiJsRuntime
import com.android.purebilibili.core.plugin.js.ExternalMediaLaunchStore
import com.android.purebilibili.core.ui.rememberAppBackIcon
import com.android.purebilibili.core.util.AppFoldPosture
import com.android.purebilibili.core.util.tabletopUpperViewportLayout
import com.android.purebilibili.core.util.LocalAppWindowAdaptiveInfo
import com.android.purebilibili.core.util.layoutHinges
import com.android.purebilibili.danmaku.engine.DanmakuItem
import com.android.purebilibili.danmaku.engine.DanmakuRenderView
import com.android.purebilibili.danmaku.engine.DanmakuRenderConfig
import com.android.purebilibili.danmaku.engine.DanmakuWindow
import com.android.purebilibili.feature.video.danmaku.resolveDanmakuStrokeWidthPx
import com.android.purebilibili.feature.video.danmaku.resolveDanmakuTextSizePx
import com.android.purebilibili.R
import androidx.compose.ui.res.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExternalMediaPlayerScreen(
    launchId: String,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val appWindowAdaptiveInfo = LocalAppWindowAdaptiveInfo.current
    val request = remember(launchId) { ExternalMediaLaunchStore.get(launchId) }
    var selectedIndex by remember(request) { mutableIntStateOf(request?.selectedStreamIndex ?: 0) }
    val stream = request?.streams?.getOrNull(selectedIndex)
    val dataSourceFactory = remember(stream?.headers) {
        DefaultDataSource.Factory(
            context,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            DefaultHttpDataSource.Factory()
=======
            OkHttpDataSource.Factory(com.android.purebilibili.core.network.NetworkModule.externalMediaOkHttpClient)
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            OkHttpDataSource.Factory(com.android.purebilibili.core.network.NetworkModule.externalMediaOkHttpClient)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            OkHttpDataSource.Factory(com.android.purebilibili.core.network.NetworkModule.externalMediaOkHttpClient)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            OkHttpDataSource.Factory(com.android.purebilibili.core.network.NetworkModule.externalMediaOkHttpClient)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            OkHttpDataSource.Factory(com.android.purebilibili.core.network.NetworkModule.externalMediaOkHttpClient)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            OkHttpDataSource.Factory(com.android.purebilibili.core.network.NetworkModule.externalMediaOkHttpClient)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                .setDefaultRequestProperties(stream?.headers.orEmpty())
        )
    }
    val player = remember(context, dataSourceFactory) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        ExoPlayer.Builder(context)
            .setLoadControl(com.android.purebilibili.feature.video.state.createVideoLoadControl(context))
            .setRenderersFactory(
                androidx.media3.exoplayer.DefaultRenderersFactory(context).withAppVideoDecoderPreference(context)
            )
            .setMediaSourceFactory(DefaultMediaSourceFactory(dataSourceFactory))
            .experimentalSetDynamicSchedulingEnabled(true)
            .build().withAppVideoDecoderDiagnostics(context)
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
        val created = ExoPlayer.Builder(context)
            .setLoadControl(com.android.purebilibili.feature.video.state.createVideoLoadControl(context))
            .setRenderersFactory(
                com.android.purebilibili.core.player.createAppAudioRenderersFactory(context)
                    .setExtensionRendererMode(
                        androidx.media3.exoplayer.DefaultRenderersFactory.EXTENSION_RENDERER_MODE_ON
                    )
                    .withAppVideoDecoderPreference(context)
            )
            .setMediaSourceFactory(DefaultMediaSourceFactory(dataSourceFactory))
            .experimentalSetDynamicSchedulingEnabled(true)
            .applyAppPlaybackDefaults(context)
            .build()
            .withAppVideoDecoderDiagnostics(context)
        com.android.purebilibili.core.lifecycle.AbandonableResource(created) { it.release() }
    }.value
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

    val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current
    var resumePlaybackOnForeground by remember { mutableStateOf(false) }
    val danmakuRenderView = remember(context) { DanmakuRenderView(context) }
    DisposableEffect(danmakuRenderView) {
        onDispose {
            danmakuRenderView.releaseRenderer()
        }
    }

    DisposableEffect(player, lifecycleOwner, danmakuRenderView) {
        val observer = androidx.lifecycle.LifecycleEventObserver { _, event ->
            when (event) {
                androidx.lifecycle.Lifecycle.Event.ON_PAUSE -> {
                    resumePlaybackOnForeground = player.playWhenReady
                    player.playWhenReady = false
                    player.pause()
                    danmakuRenderView.engine.pause()
                }
                androidx.lifecycle.Lifecycle.Event.ON_RESUME -> {
                    if (resumePlaybackOnForeground) {
                        resumePlaybackOnForeground = false
                        if (player.playbackState == Player.STATE_IDLE && player.currentMediaItem != null) {
                            player.prepare()
                        }
                        player.playWhenReady = true
                    }
                }
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            player.release()
        }
    }

    val jsStore = remember(context) { BiliPaiJsPluginInstallStore.createDefault(context) }
    val jsRuntime = remember(context) { BiliPaiJsRuntime(context) }
    var danmakuPlugin by remember(request?.danmakuPluginId) {
        mutableStateOf<com.android.purebilibili.core.plugin.js.InstalledBiliPaiJsPlugin?>(null)
    }
    LaunchedEffect(request?.danmakuPluginId) {
        val pluginId = request?.danmakuPluginId
        danmakuPlugin = if (pluginId.isNullOrBlank()) {
            null
        } else {
            kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                jsStore.readInstalled(pluginId)?.takeIf { it.enabled && it.manifest.supportsDanmaku }
            }
        }
    }
    var danmakuEnabled by remember(request?.launchId) { mutableStateOf(true) }
    var danmakuItems by remember(request?.launchId) { mutableStateOf<List<DanmakuItem>>(emptyList()) }
    val systemDensity = context.resources.displayMetrics.density
    val danmakuRenderConfig = remember(systemDensity) {
        // The top bar and stream selector remain visible; this surface is not fullscreen.
        val textSizePx = resolveDanmakuTextSizePx(systemDensity, fontScale = 1f, isFullscreen = false)
        DanmakuRenderConfig(
            textSizePx = textSizePx,
            strokeWidthPx = resolveDanmakuStrokeWidthPx(systemDensity, strokeWidth = 1.5f),
            lineHeightPx = textSizePx * (64f / 48f)
        )
    }

    var externalVideoSurface by remember { mutableStateOf<View?>(null) }
    var externalPlaying by remember { mutableStateOf(player.isPlaying) }
    val externalDanmakuHolding = danmakuEnabled && danmakuItems.isNotEmpty() && externalPlaying
    val externalTargetFrameRateHz = com.android.purebilibili.feature.video.danmaku.rememberPlayerDanmakuTargetFrameRateHz(
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        danmakuRenderLoad = danmakuRenderView.danmakuRenderLoad,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        danmakuRenderLoad = danmakuRenderView.danmakuRenderLoad,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        danmakuRenderLoad = danmakuRenderView.danmakuRenderLoad,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        danmakuRenderLoad = danmakuRenderView.danmakuRenderLoad,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        danmakuRenderLoad = danmakuRenderView.danmakuRenderLoad,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        danmakuRenderLoad = danmakuRenderView.danmakuRenderLoad,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        player = player,
        isPlaying = externalDanmakuHolding,
        videoSurfaceView = externalVideoSurface,
    )
    val externalTargetFrameRateState = rememberUpdatedState(externalTargetFrameRateHz)

    LaunchedEffect(danmakuPlugin, request?.title) {
        val plugin = danmakuPlugin ?: return@LaunchedEffect
        val title = request?.title.orEmpty()
        if (title.isBlank()) return@LaunchedEffect
        jsRuntime.loadDanmuComments(installed = plugin, title = title).onSuccess { comments ->
            danmakuItems = mapJsDanmuCommentsToItems(comments)
        }.onFailure { error ->
            danmakuItems = emptyList()
        }
    }

    LaunchedEffect(danmakuItems, danmakuEnabled, stream?.url) {
        val engine = danmakuRenderView.engine
        if (danmakuEnabled && danmakuItems.isNotEmpty()) {
            engine.replaceWindow(
                DanmakuWindow(anchorSegment = 0, segmentIndices = listOf(0), items = danmakuItems),
                player.currentPosition
            )
            if (player.isPlaying) {
                engine.start(player.currentPosition)
            } else {
                engine.pause()
            }
        } else {
            engine.clear()
        }
    }
    LaunchedEffect(externalTargetFrameRateHz, danmakuEnabled, danmakuItems.isNotEmpty()) {
        val engine = danmakuRenderView.engine
        if (!danmakuEnabled || danmakuItems.isEmpty()) {
            engine.setTargetFrameRateHz(0f)
        } else {
            engine.setTargetFrameRateHz(externalTargetFrameRateHz)
        }
    }

    DisposableEffect(player, danmakuEnabled, danmakuItems.isNotEmpty()) {
        val listener = object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                externalPlaying = isPlaying
                if (!danmakuEnabled || danmakuItems.isEmpty()) return
                if (isPlaying) {
                    danmakuRenderView.engine.start(player.currentPosition)
                    danmakuRenderView.engine.setTargetFrameRateHz(externalTargetFrameRateState.value)
                } else {
                    danmakuRenderView.engine.pause()
                    danmakuRenderView.engine.setTargetFrameRateHz(0f)
                }
            }

            override fun onPositionDiscontinuity(
                oldPosition: Player.PositionInfo,
                newPosition: Player.PositionInfo,
                reason: Int
            ) {
                if (!danmakuEnabled || danmakuItems.isEmpty()) return
                danmakuRenderView.engine.seekTo(newPosition.positionMs)
            }
        }
        player.addListener(listener)
        onDispose {
            player.removeListener(listener)
        }
    }
    LaunchedEffect(stream?.url) {
        val current = stream ?: return@LaunchedEffect
        val mediaItem = MediaItem.Builder()
            .setUri(current.url)
            .setMediaMetadata(
                androidx.media3.common.MediaMetadata.Builder()
                    .setTitle(request?.title.orEmpty())
                    .build()
            )
            .setMimeType(resolveExternalMediaMimeType(current.url, current.contentType))
            .build()
        player.setMediaItem(mediaItem)
        player.prepare()
        player.playWhenReady = true
    }

    AppScaffold(
        topBar = {
            AppTopBar(
                title = request?.title ?: stringResource(R.string.w15_ext_media_title),
                navigationIcon = {
                    AppIconButton(onClick = onBack) {
                        AppIcon(rememberAppBackIcon(), contentDescription = stringResource(R.string.w15_back))
                    }
                }
            )
        }
    ) { padding ->
        if (request == null || request.streams.isEmpty()) {
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                AppText(
                    text = stringResource(R.string.w15_ext_req_expired),
                    color = AppContentColors.secondaryText()
                )
            }
            return@AppScaffold
        }

        // 半开折叠姿态：媒体与线路控件整体收进首个安全区，不跨物理铰链。
        val externalMediaSurface: @Composable () -> Unit = {
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .basicPlayerKeyboardShortcuts(player = player)
                .background(Color.Black)
        ) {
            val isTabletopPosture = appWindowAdaptiveInfo.posture == AppFoldPosture.Tabletop
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
            var videoHostTopInWindowPx by remember { mutableIntStateOf(0) }
>>>>>>> 1df2f37e78d8c64a4238fecf0f6eb38934241d8b
=======
            var videoHostTopInWindowPx by remember { mutableIntStateOf(0) }
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
            var videoHostTopInWindowPx by remember { mutableIntStateOf(0) }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            var videoHostTopInWindowPx by remember { mutableIntStateOf(0) }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            var videoHostTopInWindowPx by remember { mutableIntStateOf(0) }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            var videoHostTopInWindowPx by remember { mutableIntStateOf(0) }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            var videoHostTopInWindowPx by remember { mutableIntStateOf(0) }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                    .tabletopUpperViewportLayout(
                        enabled = isTabletopPosture,
                        adaptiveInfo = appWindowAdaptiveInfo,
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
                    .onGloballyPositioned { coordinates ->
                        val topPx = coordinates.boundsInWindow().top.roundToInt()
                        if (videoHostTopInWindowPx != topPx) {
                            videoHostTopInWindowPx = topPx
                        }
                    }
                    .tabletopUpperViewportLayout(
                        enabled = isTabletopPosture,
                        adaptiveInfo = appWindowAdaptiveInfo,
                        hostTopInWindowPxProvider = { videoHostTopInWindowPx },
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
                    )
            ) {
                com.android.purebilibili.core.ui.foldable.ReportActiveFoldableSurfaceView(active = true)
                AndroidView(
                    modifier = Modifier
                        .fillMaxSize(),
                    factory = { viewContext ->
                        PlayerView(viewContext).apply {
                            this.player = player
                            useController = true
                            layoutParams = ViewGroup.LayoutParams(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                ViewGroup.LayoutParams.MATCH_PARENT
                            )
                        }
                    },
                    update = { view ->
                        view.player = player
                        externalVideoSurface = view.videoSurfaceView
                    }
                )
                if (danmakuEnabled && danmakuItems.isNotEmpty()) {
                    AndroidView(
                        modifier = Modifier
                            .fillMaxSize(),
                        factory = {
                            danmakuRenderView.apply {
                                setRendererTouchable(false)
                                engine.updateConfig(danmakuRenderConfig)
                            }
                        },
                        update = { view ->
                            view.engine.updateConfig(danmakuRenderConfig)
                        }
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    // 线路可能很多：限定在可横向滚动的有界区域，避免撑破矮窗口或安全分区。
                    .horizontalScroll(rememberScrollState())
                    .padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (danmakuPlugin != null) {
                    AppFilterChip(
                        selected = danmakuEnabled,
                        onClick = { danmakuEnabled = !danmakuEnabled },
                        label = { AppText(stringResource(R.string.w15_danmaku)) }
                    )
                }
                request.streams.forEachIndexed { index, mediaStream ->
                    AppFilterChip(
                        selected = index == selectedIndex,
                        onClick = { selectedIndex = index },
                        label = { AppText(mediaStream.title.ifBlank { stringResource(R.string.w15_line_n_fmt, index + 1) }) }
                    )
                }
            }
        }
        }
        val latestExternalMediaSurface = androidx.compose.runtime.rememberUpdatedState(externalMediaSurface)
        val movableExternalMediaSurface = remember {
            androidx.compose.runtime.movableContentOf {
                latestExternalMediaSurface.value()
            }
        }
        // 无二级内容的播放器仅避让物理遮挡铰链；软折痕跨整窗，避免半开下半屏留黑。
        if (appWindowAdaptiveInfo.foldingFeature.layoutHinges().any { it.isOccluding }) {
            com.android.purebilibili.core.ui.adaptive.AppHingePaneLayout(
                modifier = Modifier.fillMaxSize(),
                primaryContent = movableExternalMediaSurface,
            )
        } else {
            movableExternalMediaSurface()
        }
    }
}

private fun resolveExternalMediaMimeType(
    url: String,
    contentType: String?
): String? {
    val declared = contentType?.lowercase()?.takeIf { it.isNotBlank() }
    return when {
        declared?.contains("mpegurl") == true || declared?.contains("hls") == true -> MimeTypes.APPLICATION_M3U8
        url.substringBefore("?").endsWith(".m3u8", ignoreCase = true) -> MimeTypes.APPLICATION_M3U8
        url.substringBefore("?").endsWith(".mp4", ignoreCase = true) -> MimeTypes.VIDEO_MP4
        else -> null
    }
}
