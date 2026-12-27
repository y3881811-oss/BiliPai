package com.android.purebilibili.feature.video.ui.overlay

import com.android.purebilibili.core.ui.components.PageAwareAsyncImage
import android.os.Build
import androidx.compose.foundation.layout.Column
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import coil3.asDrawable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.android.purebilibili.R
import com.android.purebilibili.core.ui.components.AppText
import androidx.compose.ui.res.stringResource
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
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.analytics.AnalyticsListener
import java.util.Locale

internal fun formatPlaybackNetworkSpeed(bytesPerSecond: Long?): String? {
    if (bytesPerSecond == null || bytesPerSecond <= 0L) return null
    val bytesPerKilobyte = 1024.0
    val bytesPerMegabyte = bytesPerKilobyte * 1024.0
    return if (bytesPerSecond < bytesPerMegabyte) {
        val kbPerSecond = bytesPerSecond / bytesPerKilobyte
        if (kbPerSecond < 10.0) {
            String.format(Locale.US, "%.1f KB/s", kbPerSecond)
        } else {
            String.format(Locale.US, "%.0f KB/s", kbPerSecond)
        }
    } else {
        String.format(Locale.US, "%.1f MB/s", bytesPerSecond / bytesPerMegabyte)
    }
}

@Composable
@androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)
internal fun rememberPlaybackNetworkSpeed(player: Player?): Long? {
    var bytesPerSecond by remember(player) { mutableStateOf<Long?>(null) }
    DisposableEffect(player) {
        val exoPlayer = player as? ExoPlayer ?: return@DisposableEffect onDispose {}
        val listener = object : AnalyticsListener {
            override fun onBandwidthEstimate(
                eventTime: AnalyticsListener.EventTime,
                totalLoadTimeMs: Int,
                totalBytesLoaded: Long,
                bitrateEstimate: Long,
            ) {
                if (bitrateEstimate > 0L) {
                    bytesPerSecond = (bitrateEstimate / 8L).coerceAtLeast(1L)
                }
            }
        }
        exoPlayer.addAnalyticsListener(listener)
        onDispose { exoPlayer.removeAnalyticsListener(listener) }
    }
    return bytesPerSecond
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

/** 视频播放共用的小电视动画；仅改变图案和文案，不叠加背景遮罩。 */
@Composable
internal fun BiliTvAnimatedBufferingIndicator(
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = 32.dp,
) {
    val context = LocalContext.current
    val reduceMotion = com.android.purebilibili.core.ui.LocalSystemReduceMotion.current
    val active = com.android.purebilibili.core.ui.rememberVisualWorkActive() && !reduceMotion
    var failed by remember { mutableStateOf(false) }
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.P || reduceMotion || failed) {
        // 静态回退使用独立首帧，避免 painterResource 将动画 WebP 强转为 BitmapDrawable。
        androidx.compose.foundation.Image(
            painter = androidx.compose.ui.res.painterResource(R.drawable.bili_tv_buffering_static),
            contentDescription = stringResource(R.string.w9v_loading),
            contentScale = ContentScale.Fit,
            colorFilter = ColorFilter.tint(tint),
            modifier = modifier.size(size),
        )
        return
    }
    val model = remember(context) {
        coil3.request.ImageRequest.Builder(context)
            .data("android.resource://${context.packageName}/${R.raw.bili_tv_buffering}")
            .memoryCachePolicy(coil3.request.CachePolicy.DISABLED)
            .build()
    }
    var animation by remember(model) { mutableStateOf<android.graphics.drawable.Animatable?>(null) }
    DisposableEffect(animation, active) {
        val current = animation
        if (active) current?.start() else current?.stop()
        onDispose { current?.stop() }
    }
    PageAwareAsyncImage(
        model = model,
        contentDescription = stringResource(R.string.w9v_loading),
        contentScale = ContentScale.Fit,
        colorFilter = ColorFilter.tint(tint),
        modifier = modifier.size(size),
        onSuccess = {
            val drawable = it.result.image.asDrawable(context.resources)
            (drawable as? android.graphics.drawable.AnimatedImageDrawable)?.repeatCount = android.graphics.drawable.AnimatedImageDrawable.REPEAT_INFINITE
            val current = drawable as? android.graphics.drawable.Animatable
            current?.stop()
            animation = current
        },
        onError = { failed = true },
    )
}

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
/** 播放器起播与再缓冲共用同一套小电视动画和文案。 */
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
internal fun formatPlayerLoadingText(
    label: String,
    networkSpeedBytesPerSecond: Long?,
): String {
    val trimmed = label.trim()
    val base = if (trimmed.endsWith("...") || trimmed.endsWith("…")) trimmed else "$trimmed..."
    val speedLabel = formatPlaybackNetworkSpeed(networkSpeedBytesPerSecond) ?: "0.00 KB/s"
    return "$base $speedLabel"
}

/** 播放器起播与再缓冲共用同一套小电视动画和单行网速文案。 */
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
@Composable
internal fun PlayerLoadingIndicator(
    label: String,
    tint: Color,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    networkSpeedBytesPerSecond: Long? = null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    networkSpeedBytesPerSecond: Long? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    networkSpeedBytesPerSecond: Long? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
    modifier: Modifier = Modifier,
    size: Dp = 32.dp,
=======
    networkSpeedBytesPerSecond: Long? = null,
    modifier: Modifier = Modifier,
    size: Dp = 36.dp,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    networkSpeedBytesPerSecond: Long? = null,
    modifier: Modifier = Modifier,
    size: Dp = 36.dp,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    networkSpeedBytesPerSecond: Long? = null,
    modifier: Modifier = Modifier,
    size: Dp = 36.dp,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier,
    ) {
        BiliTvAnimatedBufferingIndicator(tint = tint, size = size)
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        AppText(
            text = label,
            color = Color.White,
            style = MaterialTheme.typography.labelMedium,
        )
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
        formatPlaybackNetworkSpeed(networkSpeedBytesPerSecond)?.let { speedLabel ->
            Spacer(modifier = Modifier.height(2.dp))
            AppText(
                text = speedLabel,
                color = tint,
                style = MaterialTheme.typography.labelSmall,
            )
        }
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        Spacer(modifier = Modifier.height(8.dp))
        AppText(
            text = formatPlayerLoadingText(label, networkSpeedBytesPerSecond),
            color = Color.White,
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 1,
        )
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    }
}

/** 保持既有调用名，内部与起播指示器使用同一套动画和文案。 */
@Composable
internal fun BiliTvBufferingIndicator(
    tint: Color,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
    networkSpeedBytesPerSecond: Long? = null,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
    networkSpeedBytesPerSecond: Long? = null,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    networkSpeedBytesPerSecond: Long? = null,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    networkSpeedBytesPerSecond: Long? = null,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    networkSpeedBytesPerSecond: Long? = null,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    networkSpeedBytesPerSecond: Long? = null,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    modifier: Modifier = Modifier,
    bufferedProvider: () -> Long = { 0L },
) {
    PlayerLoadingIndicator(
        label = stringResource(if (bufferedProvider() > 0L) R.string.w9v_buffering_dots else R.string.w9v_loading_dots),
        tint = tint,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        networkSpeedBytesPerSecond = networkSpeedBytesPerSecond,
>>>>>>> d909775295423adeb5a8805335fa64b64b8cd527
=======
        networkSpeedBytesPerSecond = networkSpeedBytesPerSecond,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        networkSpeedBytesPerSecond = networkSpeedBytesPerSecond,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        networkSpeedBytesPerSecond = networkSpeedBytesPerSecond,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        networkSpeedBytesPerSecond = networkSpeedBytesPerSecond,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        networkSpeedBytesPerSecond = networkSpeedBytesPerSecond,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        modifier = modifier.padding(20.dp),
    )
}

/** 原生播放视图不再自行显示进度环，由同一动画响应真实缓冲状态。 */
@Composable
internal fun PlayerBufferingIndicator(
    player: androidx.media3.common.Player,
    modifier: Modifier = Modifier,
    tint: Color = com.android.purebilibili.core.ui.AppContentColors.accent(),
    size: Dp = 32.dp,
) {
    var buffering by remember(player) {
        mutableStateOf(player.playWhenReady && player.playbackState == androidx.media3.common.Player.STATE_BUFFERING)
    }
    DisposableEffect(player) {
        val listener = object : androidx.media3.common.Player.Listener {
            override fun onEvents(player: androidx.media3.common.Player, events: androidx.media3.common.Player.Events) {
                buffering = player.playWhenReady && player.playbackState == androidx.media3.common.Player.STATE_BUFFERING
            }
        }
        player.addListener(listener)
        onDispose { player.removeListener(listener) }
    }
    if (buffering) BiliTvAnimatedBufferingIndicator(tint = tint, modifier = modifier, size = size)
}
